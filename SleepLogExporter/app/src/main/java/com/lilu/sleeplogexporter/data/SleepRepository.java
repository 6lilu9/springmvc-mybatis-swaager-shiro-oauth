package com.lilu.sleeplogexporter.data;

import android.content.Context;

import com.lilu.sleeplogexporter.model.SleepRecordModel;
import com.lilu.sleeplogexporter.util.TimeUtils;

import java.util.ArrayList;
import java.util.List;

/**
 * 睡眠数据仓库。
 * 第一版：保留华为 Health Service Kit 接口接入点，并返回安全兜底数据结构。
 */
public class SleepRepository {
    private final Context context;

    public interface SleepQueryCallback {
        void onSuccess(List<SleepRecordModel> records);

        void onError(String errorMsg);
    }

    public SleepRepository(Context context) {
        this.context = context;
    }

    public void queryRecentSleep(int days, SleepQueryCallback callback) {
        try {
            // TODO: 需要以当前华为官方文档为准：
            // 1) 构建睡眠数据读取请求（最近 days 天）
            // 2) 调用 Health Service Kit 历史数据读取 API
            // 3) 映射为 SleepRecordModel
            List<SleepRecordModel> safeResult = new ArrayList<>();
            callback.onSuccess(safeResult);
        } catch (Exception e) {
            callback.onError("读取异常: " + e.getMessage());
        }
    }

    public static SleepRecordModel mockRecord(long startMillis, long endMillis) {
        SleepRecordModel model = new SleepRecordModel();
        model.date = TimeUtils.toDate(startMillis);
        model.sleepStart = TimeUtils.toDateTime(startMillis);
        model.sleepEnd = TimeUtils.toDateTime(endMillis);
        model.durationMinutes = (int) ((endMillis - startMillis) / 60000L);
        model.rawStartTime = model.sleepStart;
        model.rawEndTime = model.sleepEnd;
        model.sourceType = "sleep_record";
        model.note = "";
        return model;
    }
}
