package com.lilu.sleeplogexporter;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.lilu.sleeplogexporter.auth.HealthAuthManager;
import com.lilu.sleeplogexporter.data.SleepRepository;
import com.lilu.sleeplogexporter.export.FileExportManager;
import com.lilu.sleeplogexporter.export.SleepJsonExporter;
import com.lilu.sleeplogexporter.model.SleepRecordModel;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {
    private TextView tvStatus;
    private TextView tvExportPath;
    private ArrayAdapter<String> adapter;
    private final List<SleepRecordModel> currentRecords = new ArrayList<>();
    private String currentRange = "last_1_day";

    private HealthAuthManager authManager;
    private SleepRepository sleepRepository;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvStatus = findViewById(R.id.tvStatus);
        tvExportPath = findViewById(R.id.tvExportPath);
        ListView listView = findViewById(R.id.listSleepRecords);
        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, new ArrayList<>());
        listView.setAdapter(adapter);

        authManager = new HealthAuthManager(this);
        sleepRepository = new SleepRepository(this);

        Button btnAuth = findViewById(R.id.btnAuth);
        Button btnLast1Day = findViewById(R.id.btnLast1Day);
        Button btnLast7Days = findViewById(R.id.btnLast7Days);
        Button btnExport = findViewById(R.id.btnExportJson);

        btnAuth.setOnClickListener(v -> authManager.checkOrRequestAuth(success -> {
            tvStatus.setText(success ? "授权成功" : "授权失败，请检查账号登录与权限");
        }));

        btnLast1Day.setOnClickListener(v -> loadSleepData(1));
        btnLast7Days.setOnClickListener(v -> loadSleepData(7));

        btnExport.setOnClickListener(v -> {
            if (currentRecords.isEmpty()) {
                toast("暂无数据可导出");
                return;
            }
            String fileName = SleepJsonExporter.buildFileName(currentRange);
            String json = SleepJsonExporter.buildSleepJson(currentRecords, currentRange);
            FileExportManager.ExportResult result = FileExportManager.writeJson(this, fileName, json);
            if (result.success) {
                tvExportPath.setText("导出成功：" + result.filePath);
                tvStatus.setText("导出完成");
            } else {
                tvStatus.setText("导出失败：" + result.message);
            }
        });
    }

    private void loadSleepData(int days) {
        currentRange = days == 7 ? "last_7_days" : "last_1_day";
        tvStatus.setText("正在读取最近 " + days + " 天睡眠记录...");
        sleepRepository.queryRecentSleep(days, new SleepRepository.SleepQueryCallback() {
            @Override
            public void onSuccess(List<SleepRecordModel> records) {
                currentRecords.clear();
                currentRecords.addAll(records);
                refreshList(records);
                if (records.isEmpty()) {
                    tvStatus.setText("无睡眠数据");
                } else {
                    tvStatus.setText("读取成功，共 " + records.size() + " 条");
                }
            }

            @Override
            public void onError(String errorMsg) {
                tvStatus.setText("读取失败：" + errorMsg);
            }
        });
    }

    private void refreshList(List<SleepRecordModel> records) {
        List<String> lines = new ArrayList<>();
        for (SleepRecordModel r : records) {
            lines.add("日期: " + r.date + "\n入睡: " + r.sleepStart + "\n出睡: " + r.sleepEnd
                    + "\n时长(分钟): " + r.durationMinutes + "\n原始开始: " + r.rawStartTime
                    + "\n原始结束: " + r.rawEndTime);
        }
        adapter.clear();
        adapter.addAll(lines);
        adapter.notifyDataSetChanged();
    }

    private void toast(String msg) {
        Toast.makeText(this, msg, Toast.LENGTH_SHORT).show();
    }
}
