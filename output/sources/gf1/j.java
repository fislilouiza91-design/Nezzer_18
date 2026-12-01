package gf1;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import android.text.format.Formatter;
import android.util.DisplayMetrics;
import android.util.Log;
import com.uc.webview.export.extension.UCCore;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f53662a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f53663b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f53664c;

    public static final class a {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final int f53665f;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Context f53666a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final ActivityManager f53667b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final b f53668c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public float f53669d = 2.0f;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final float f53670e;

        static {
            f53665f = Build.VERSION.SDK_INT < 26 ? 4 : 1;
        }

        public a(Context context) {
            this.f53670e = f53665f;
            this.f53666a = context;
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            this.f53667b = activityManager;
            this.f53668c = new b(context.getResources().getDisplayMetrics());
            if (Build.VERSION.SDK_INT < 26 || !activityManager.isLowRamDevice()) {
                return;
            }
            this.f53670e = 0.0f;
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final DisplayMetrics f53671a;

        public b(DisplayMetrics displayMetrics) {
            this.f53671a = displayMetrics;
        }
    }

    public j(a aVar) {
        Context context = aVar.f53666a;
        ActivityManager activityManager = aVar.f53667b;
        int i12 = activityManager.isLowRamDevice() ? UCCore.VERIFY_POLICY_WITH_SHA1 : 4194304;
        this.f53664c = i12;
        int iRound = Math.round(activityManager.getMemoryClass() * 1048576 * (activityManager.isLowRamDevice() ? 0.33f : 0.4f));
        DisplayMetrics displayMetrics = aVar.f53668c.f53671a;
        float f12 = displayMetrics.widthPixels * displayMetrics.heightPixels * 4;
        float f13 = aVar.f53670e;
        int iRound2 = Math.round(f12 * f13);
        int iRound3 = Math.round(f12 * aVar.f53669d);
        int i13 = iRound - i12;
        if (iRound3 + iRound2 <= i13) {
            this.f53663b = iRound3;
            this.f53662a = iRound2;
        } else {
            float f14 = aVar.f53669d;
            float f15 = i13 / (f13 + f14);
            this.f53663b = Math.round(f14 * f15);
            this.f53662a = Math.round(f15 * f13);
        }
        if (Log.isLoggable("MemorySizeCalculator", 3)) {
            Formatter.formatFileSize(context, this.f53663b);
            Formatter.formatFileSize(context, this.f53662a);
            Formatter.formatFileSize(context, i12);
            Formatter.formatFileSize(context, iRound);
            activityManager.getMemoryClass();
            activityManager.isLowRamDevice();
        }
    }
}
