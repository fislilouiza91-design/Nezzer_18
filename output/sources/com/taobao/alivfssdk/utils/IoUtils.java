package com.taobao.alivfssdk.utils;

import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class IoUtils {
    public static void ensureDirectory(File file) throws IOException {
        if (file == null) {
            throw new IllegalStateException("Failed to get external storage files directory");
        }
        if (!file.exists()) {
            if (file.mkdirs()) {
                return;
            }
            throw new IOException("Couldn't create directory " + file.getPath());
        }
        if (file.isDirectory()) {
            return;
        }
        throw new IllegalStateException(file.getAbsolutePath() + " already exists and is not a directory");
    }
}
