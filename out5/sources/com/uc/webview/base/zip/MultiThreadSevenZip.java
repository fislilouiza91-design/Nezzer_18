package com.uc.webview.base.zip;

import ag0.i;
import android.content.Context;
import android.text.TextUtils;
import com.uc.webview.base.Log;
import com.uc.webview.base.annotations.Interface;
import com.uc.webview.base.cyclone.Z7Dec;
import com.uc.webview.base.io.h;
import java.io.File;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Interface
public final class MultiThreadSevenZip {
    public static final int SZ_ERROR_LIBC_ENOSPC = 28;
    public static final int SZ_OK = 0;
    private static final String TAG = "7zmt";
    private static volatile boolean sNativeReady = false;
    private final String mCheckFile;

    public MultiThreadSevenZip() {
        this(null);
    }

    private void checkFileIfNeed(int i, String str) {
        if (i == 0) {
            try {
                if (TextUtils.isEmpty(this.mCheckFile)) {
                    return;
                }
                File file = new File(this.mCheckFile);
                if (file.exists() && file.length() > 0) {
                    return;
                }
                StringBuilder sb = new StringBuilder();
                sb.append("dec failed:\n");
                h.a(sb, new File(str), "  ", false);
                Log.w(TAG, sb.toString());
            } catch (Throwable th) {
                Log.w(TAG, "maybe dec failed", th);
            }
        }
    }

    public int deccompress(Context context, String str, String str2) {
        return deccompress(context, str, str2, "");
    }

    public MultiThreadSevenZip(String str) {
        this.mCheckFile = str;
    }

    public int deccompress(Context context, String str, String str2, String str3) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        int iDec = Z7Dec.dec(str, str2);
        StringBuilder sbC = i.c("dec7z file:", str, ", out:", str2, ", ret:");
        sbC.append(iDec);
        sbC.append(", cost:");
        sbC.append(System.currentTimeMillis() - jCurrentTimeMillis);
        Log.d(TAG, sbC.toString());
        checkFileIfNeed(iDec, str2);
        return iDec;
    }
}
