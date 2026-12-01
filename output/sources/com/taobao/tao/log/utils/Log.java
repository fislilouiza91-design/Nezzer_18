package com.taobao.tao.log.utils;

import android.os.Build;
import android.text.TextUtils;
import com.taobao.ju.track.impl.TrackImpl;
import com.taobao.tao.log.LogLevel;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class Log {

    /* JADX INFO: renamed from: com.taobao.tao.log.utils.Log$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$taobao$tao$log$LogLevel;

        static {
            int[] iArr = new int[LogLevel.values().length];
            $SwitchMap$com$taobao$tao$log$LogLevel = iArr;
            try {
                iArr[LogLevel.D.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$taobao$tao$log$LogLevel[LogLevel.I.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$taobao$tao$log$LogLevel[LogLevel.W.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$taobao$tao$log$LogLevel[LogLevel.E.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$taobao$tao$log$LogLevel[LogLevel.V.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public static void toLogcat(LogLevel logLevel, String str, String str2, String str3) {
        int iD;
        StringBuilder sb2 = new StringBuilder();
        if (str3 == null) {
            str3 = "";
        }
        if (TextUtils.isEmpty(str)) {
            sb2.append(str2);
        } else {
            ah0.a.a(str, TrackImpl.PARAM_INTERNAL_SPM_SPLIT, str2, sb2);
        }
        String string = sb2.toString();
        if (Build.VERSION.SDK_INT >= 30 && string.length() > 100) {
            string = string.substring(0, 100);
        }
        int i12 = AnonymousClass1.$SwitchMap$com$taobao$tao$log$LogLevel[logLevel.ordinal()];
        if (i12 == 1) {
            iD = android.util.Log.d(string, str3);
        } else if (i12 == 2) {
            iD = android.util.Log.i(string, str3);
        } else if (i12 != 3) {
            iD = i12 != 4 ? android.util.Log.v(string, str3) : android.util.Log.e(string, str3);
        } else {
            iD = android.util.Log.w(string, str3);
        }
        if (iD == -100) {
            try {
                android.util.Log.class.getMethod(logLevel.getName().toLowerCase(), String.class, String.class).invoke(null, string, str3);
            } catch (Exception unused) {
            }
        }
    }
}
