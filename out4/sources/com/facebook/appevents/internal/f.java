package com.facebook.appevents.internal;

import android.app.Activity;
import android.os.Build;
import android.view.View;
import android.view.Window;
import com.taobao.android.tcrash.config.Constants;
import java.util.Arrays;
import kotlin.jvm.JvmStatic;
import kotlin.text.t;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class f {
    public static final /* synthetic */ int a = 0;

    static {
        new f();
    }

    @JvmStatic
    @NotNull
    public static final String a(@NotNull byte[] bArr) {
        StringBuffer stringBuffer = new StringBuffer();
        int length = bArr.length;
        int i = 0;
        while (i < length) {
            byte b = bArr[i];
            i++;
            stringBuffer.append(String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b)}, 1)));
        }
        String string = stringBuffer.toString();
        kotlin.jvm.internal.i.e(string, "sb.toString()");
        return string;
    }

    @JvmStatic
    @Nullable
    public static final View b(@Nullable Activity activity) {
        if (dh1.a.b(f.class) || activity == null) {
            return null;
        }
        try {
            Window window = activity.getWindow();
            if (window == null) {
                return null;
            }
            return window.getDecorView().getRootView();
        } catch (Exception unused) {
            return null;
        } catch (Throwable th) {
            dh1.a.a(f.class, th);
            return null;
        }
    }

    @JvmStatic
    public static final boolean c() {
        String str = Build.FINGERPRINT;
        kotlin.jvm.internal.i.e(str, Constants.FINGERPRINT);
        if (t.t(str, "generic", false) || t.t(str, "unknown", false)) {
            return true;
        }
        String str2 = Build.MODEL;
        kotlin.jvm.internal.i.e(str2, "MODEL");
        if (w.u(str2, "google_sdk", false) || w.u(str2, "Emulator", false) || w.u(str2, "Android SDK built for x86", false)) {
            return true;
        }
        String str3 = Build.MANUFACTURER;
        kotlin.jvm.internal.i.e(str3, "MANUFACTURER");
        if (w.u(str3, "Genymotion", false)) {
            return true;
        }
        String str4 = Build.BRAND;
        kotlin.jvm.internal.i.e(str4, Constants.BRAND);
        if (t.t(str4, "generic", false)) {
            String str5 = Build.DEVICE;
            kotlin.jvm.internal.i.e(str5, "DEVICE");
            if (t.t(str5, "generic", false)) {
                return true;
            }
        }
        return "google_sdk".equals(Build.PRODUCT);
    }
}
