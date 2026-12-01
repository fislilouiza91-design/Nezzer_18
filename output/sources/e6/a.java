package e6;

import android.graphics.Rect;
import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static boolean a(View view, float f12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "67459987")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("67459987", new Object[]{view, Float.valueOf(f12)})).booleanValue();
        }
        if (view.isShown()) {
            Rect rect = new Rect();
            boolean globalVisibleRect = view.getGlobalVisibleRect(rect);
            int iHeight = globalVisibleRect ? rect.height() : 0;
            int iWidth = globalVisibleRect ? rect.width() : 0;
            int measuredHeight = view.getMeasuredHeight();
            int measuredWidth = view.getMeasuredWidth();
            if ((measuredHeight == 0 ? measuredHeight : iHeight / measuredHeight) >= f12) {
                if ((measuredWidth == 0 ? measuredWidth : iWidth / measuredWidth) >= f12) {
                    return true;
                }
            }
        }
        return false;
    }
}
