package com.lilu.sleeplogexporter.export;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.lilu.sleeplogexporter.model.SleepRecordModel;
import com.lilu.sleeplogexporter.util.TimeUtils;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SleepJsonExporter {
    public static String buildSleepJson(List<SleepRecordModel> records, String range) {
        Map<String, Object> root = new HashMap<>();
        root.put("source", "HealthServiceKit");
        root.put("appName", "SleepLogExporter");
        root.put("exportTime", TimeUtils.nowDateTime());
        root.put("range", range);
        root.put("records", records);
        Gson gson = new GsonBuilder().setPrettyPrinting().create();
        return gson.toJson(root);
    }

    public static String buildFileName(String range) {
        String date = TimeUtils.todayDate();
        if ("last_7_days".equals(range)) {
            return "sleep_" + date + "_last7days.json";
        }
        return "sleep_" + date + ".json";
    }
}
