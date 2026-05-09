package com.lilu.sleeplogexporter.export;

import android.content.Context;

import java.io.File;
import java.io.FileOutputStream;
import java.nio.charset.StandardCharsets;

public class FileExportManager {
    public static class ExportResult {
        public boolean success;
        public String filePath;
        public String message;
    }

    public static ExportResult writeJson(Context context, String fileName, String json) {
        ExportResult result = new ExportResult();
        try {
            File dir = new File(context.getExternalFilesDir(null), "sleep_export");
            if (!dir.exists() && !dir.mkdirs()) {
                throw new IllegalStateException("目录创建失败");
            }
            File file = new File(dir, fileName);
            try (FileOutputStream fos = new FileOutputStream(file)) {
                fos.write(json.getBytes(StandardCharsets.UTF_8));
                fos.flush();
            }
            result.success = true;
            result.filePath = file.getAbsolutePath();
            result.message = "ok";
            return result;
        } catch (Exception e) {
            result.success = false;
            result.message = e.getMessage();
            result.filePath = "";
            return result;
        }
    }
}
