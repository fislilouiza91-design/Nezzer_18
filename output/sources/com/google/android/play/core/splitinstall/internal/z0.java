package com.google.android.play.core.splitinstall.internal;

import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.Nullable;
import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import java.util.IllegalFormatException;
import java.util.Locale;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class z0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f46315a;

    public z0(String str) {
        this.f46315a = androidx.room.j.d(Process.myUid(), "UID: [", Process.myPid(), "]  PID: [", "] ").concat(str);
    }

    public static String f(String str, String str2, @Nullable Object... objArr) {
        if (objArr.length > 0) {
            try {
                str2 = String.format(Locale.US, str2, objArr);
            } catch (IllegalFormatException unused) {
                "Unable to format ".concat(str2);
                str2 = str2 + " [" + TextUtils.join(AVFSCacheConstants.COMMA_SEP, objArr) + "]";
            }
        }
        return com.aliexpress.framework.base.a.a(str, " : ", str2);
    }

    public final void a(String str, @Nullable Object... objArr) {
        if (Log.isLoggable("PlayCore", 3)) {
            f(this.f46315a, str, objArr);
        }
    }

    public final void b(String str, @Nullable Object... objArr) {
        if (Log.isLoggable("PlayCore", 6)) {
            f(this.f46315a, str, objArr);
        }
    }

    public final void c(Exception exc, String str, @Nullable Object... objArr) {
        if (Log.isLoggable("PlayCore", 6)) {
            f(this.f46315a, str, objArr);
        }
    }

    public final void d(String str, @Nullable Object... objArr) {
        if (Log.isLoggable("PlayCore", 4)) {
            f(this.f46315a, str, objArr);
        }
    }

    public final void e(String str, @Nullable Object... objArr) {
        if (Log.isLoggable("PlayCore", 5)) {
            f(this.f46315a, str, objArr);
        }
    }
}
