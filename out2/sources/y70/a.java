package y70;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.order.ui.widget.tip.OrderActionTipScheduler;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static final boolean a(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1693934862")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1693934862", new Object[]{view})).booleanValue();
        }
        if (view.isAttachedToWindow() && view.getVisibility() == 0 && view.getHeight() > 0) {
            Rect rect = new Rect();
            if (view.getGlobalVisibleRect(rect) && d(rect.height(), view.getHeight())) {
                return true;
            }
        }
        return false;
    }

    public static final int b(int i, int i2, int i3, int i4, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "908167398")) {
            return ((Integer) iSurgeon.surgeon$dispatch("908167398", new Object[]{Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Boolean.valueOf(z), Integer.valueOf(i4)})).intValue();
        }
        return z ? (i3 - i) - i4 : i2 - i4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void c(ViewGroup viewGroup, ArrayList arrayList) {
        OrderActionTipScheduler.a aVarPendingTip;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2088100973")) {
            iSurgeon.surgeon$dispatch("-2088100973", new Object[]{viewGroup, arrayList});
            return;
        }
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt.getVisibility() == 0) {
                if ((childAt instanceof OrderActionTipScheduler.b) && (aVarPendingTip = ((OrderActionTipScheduler.b) childAt).pendingTip()) != null) {
                    arrayList.add(aVarPendingTip);
                }
                if (childAt instanceof ViewGroup) {
                    c((ViewGroup) childAt, arrayList);
                }
            }
        }
    }

    public static final boolean d(int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-466724317")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-466724317", new Object[]{Integer.valueOf(i), Integer.valueOf(i2)})).booleanValue();
        }
        return i2 > 0 && i * 2 >= i2;
    }
}
