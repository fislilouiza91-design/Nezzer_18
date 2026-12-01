package com.taobao.android.tcrash.utils;

import android.content.Context;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class EnvUtils {
    private static AtomicBoolean isValidEnv;

    public static boolean isValidPathEnv(Context context) {
        if (isValidEnv == null) {
            isValidEnv = new AtomicBoolean(FileUtils.checkValidAbsPath(context));
        }
        return isValidEnv.get();
    }
}
