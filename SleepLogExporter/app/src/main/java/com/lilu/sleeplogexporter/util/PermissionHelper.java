package com.lilu.sleeplogexporter.util;

import android.app.Activity;

/**
 * 第一版使用应用专属外部目录导出，不需要存储危险权限。
 * 如果后续切换公共目录，再补充 READ/WRITE 或 MediaStore 流程。
 */
public class PermissionHelper {
    public static boolean ensureBasicPermissions(Activity activity) {
        return true;
    }
}
