package c40;

import android.app.Activity;
import android.content.ContextWrapper;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.DisplayCutout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyiadapter.AEHouyiProcessor;
import com.aliexpress.android.globalhouyiadapter.service.LogUtil;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static int a(Activity activity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-357814858")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-357814858", new Object[]{activity})).intValue();
        }
        if (activity == null || activity.isFinishing() || activity.isDestroyed()) {
            return b(com.aidc.immortal.a.a);
        }
        if (Build.VERSION.SDK_INT >= 28) {
            try {
                DisplayCutout displayCutout = activity.getWindow().getDecorView().getRootWindowInsets().getDisplayCutout();
                if (displayCutout != null) {
                    int safeInsetTop = displayCutout.getSafeInsetTop();
                    LogUtil.d("MiscUtil", "top with cutout: " + safeInsetTop, new Object[0]);
                    return safeInsetTop;
                }
            } catch (Exception e) {
                l.a("getSafeStatusBarHeight", e);
                LogUtil.e("MiscUtil", e, new Object[0]);
            }
        }
        return b(activity);
    }

    public static int b(ContextWrapper contextWrapper) {
        int i;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-250679817")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-250679817", new Object[]{contextWrapper})).intValue();
        }
        try {
            Resources system = Resources.getSystem();
            int identifier = system.getIdentifier("status_bar_height", "dimen", "android");
            int dimensionPixelSize = identifier > 0 ? system.getDimensionPixelSize(identifier) : 0;
            LogUtil.d("MiscUtil", "valueWithResId: " + dimensionPixelSize, new Object[0]);
            if (contextWrapper instanceof Activity) {
                Rect rect = new Rect();
                ((Activity) contextWrapper).getWindow().getDecorView().getWindowVisibleDisplayFrame(rect);
                i = rect.top;
            } else {
                i = 0;
            }
            LogUtil.d("MiscUtil", "valueWithDisplayFrame: " + i, new Object[0]);
            if (dimensionPixelSize > 0) {
                return dimensionPixelSize;
            }
            if (i > 0) {
                return i;
            }
            int iA = com.aliexpress.service.utils.a.a(com.aidc.immortal.a.a, 25.0f);
            LogUtil.d("MiscUtil", androidx.appcompat.view.menu.c.a(iA, "defaultMarginTop: "), new Object[0]);
            return iA;
        } catch (Exception e) {
            l.a("getStatusBarHeight", e);
            LogUtil.e("MiscUtil", e, new Object[0]);
        }
    }

    public static void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "767405009")) {
            iSurgeon.surgeon$dispatch("767405009", new Object[]{"ae_global_houyi config update"});
            return;
        }
        try {
            if (!AEHouyiProcessor.H() || TextUtils.isEmpty("ae_global_houyi config update")) {
                return;
            }
            new Handler(Looper.getMainLooper()).post(new d());
        } catch (Throwable th) {
            l.b("showDevToast", th);
            th.printStackTrace();
        }
    }
}
