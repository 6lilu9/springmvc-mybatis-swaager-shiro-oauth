package com.lilu.sleeplogexporter.scheduler;

import android.content.Context;

/**
 * 自动导出调度器（预留）。
 * 第一版不启用自动任务。
 * 后续可接入 WorkManager，按每天 23:00 左右触发导出。
 */
public class AutoExportScheduler {
    public static void scheduleDailyExport(Context context) {
        // TODO: 后续版本接入 WorkManager 周期任务
    }

    public static void cancelDailyExport(Context context) {
        // TODO: 后续版本取消任务
    }
}
