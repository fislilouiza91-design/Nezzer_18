package l6;

import android.graphics.Rect;
import android.view.View;
import com.ahe.android.hybridengine.monitor.AHEAppMonitor;
import com.ahe.jscore.sdk.module.AHEJSConstants;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static boolean a(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1860882988")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1860882988", new Object[]{view, Float.valueOf(0.1f)})).booleanValue();
        }
        if (view.isShown()) {
            Rect rect = new Rect();
            boolean globalVisibleRect = view.getGlobalVisibleRect(rect);
            int iHeight = globalVisibleRect ? rect.height() : 0;
            int iWidth = globalVisibleRect ? rect.width() : 0;
            int measuredHeight = view.getMeasuredHeight();
            int measuredWidth = view.getMeasuredWidth();
            if ((measuredHeight == 0 ? measuredHeight : iHeight / measuredHeight) <= 0.1f) {
                if ((measuredWidth == 0 ? measuredWidth : iWidth / measuredWidth) <= 0.1f) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean b(View view, float f10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-150617934")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-150617934", new Object[]{view, Float.valueOf(f10)})).booleanValue();
        }
        if (view != null && view.isShown()) {
            Rect rect = new Rect();
            boolean globalVisibleRect = view.getGlobalVisibleRect(rect);
            int iHeight = globalVisibleRect ? rect.height() : 0;
            int iWidth = globalVisibleRect ? rect.width() : 0;
            int measuredHeight = view.getMeasuredHeight();
            int measuredWidth = view.getMeasuredWidth();
            if ((measuredHeight == 0 ? measuredHeight : iHeight / measuredHeight) >= f10) {
                if ((measuredWidth == 0 ? measuredWidth : iWidth / measuredWidth) >= f10) {
                    return true;
                }
            }
        }
        return false;
    }

    public static void c(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1234298863")) {
            iSurgeon.surgeon$dispatch("-1234298863", new Object[]{str});
        } else {
            AHEAppMonitor.k("AEHybridX", null, AHEJSConstants.MODULE_NATIVE, "native_crash", 210006, str);
        }
    }
}
