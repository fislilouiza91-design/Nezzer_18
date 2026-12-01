package g4;

import android.content.Context;
import android.util.DisplayMetrics;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.AEApp;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static int f13446a = -1;

    public static int a(AEApp aEApp) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1981324409") ? ((Integer) iSurgeon.surgeon$dispatch("1981324409", new Object[]{aEApp, Float.valueOf(32.0f)})).intValue() : (int) (32.0f * aEApp.getResources().getDisplayMetrics().density);
    }

    public static int b(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1053975330")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1053975330", new Object[]{context})).intValue();
        }
        if (f13446a < 0) {
            DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
            f13446a = Math.min(displayMetrics.widthPixels, displayMetrics.heightPixels);
        }
        return f13446a;
    }

    public static int c(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-542077253") ? ((Integer) iSurgeon.surgeon$dispatch("-542077253", new Object[]{context, Float.valueOf(16.0f)})).intValue() : (int) (16.0f * context.getResources().getDisplayMetrics().scaledDensity);
    }
}
