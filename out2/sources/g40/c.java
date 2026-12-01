package g40;

import android.view.MotionEvent;
import com.alibaba.felin.core.scrollviewplus.TouchInterceptionFrameLayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.aliexpress.android.globalhouyiadapter.service.LogUtil;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c implements TouchInterceptionFrameLayout.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public boolean a = false;
    public final /* synthetic */ g b;

    public c(g gVar) {
        this.b = gVar;
    }

    public final void a(MotionEvent motionEvent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1177212630")) {
            iSurgeon.surgeon$dispatch("-1177212630", new Object[]{this, motionEvent});
        } else {
            LogUtil.d("Message", "onDownMotionEvent", new Object[0]);
        }
    }

    public final void b(MotionEvent motionEvent, float f, float f2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1278683929")) {
            iSurgeon.surgeon$dispatch("1278683929", new Object[]{this, motionEvent, Float.valueOf(f), Float.valueOf(f2)});
            return;
        }
        LogUtil.d("Message", "onMoveMotionEvent, diffY: " + f2 + ", sentDismissMsg: " + this.a, new Object[0]);
        if (f2 < CommonSearchBar.STYLE_ALPHA_TRANSPARENT) {
            float fAbs = Math.abs(f2);
            g gVar = this.b;
            if (fAbs <= gVar.j || this.a) {
                return;
            }
            this.a = true;
            gVar.h(0);
            b40.f.f(gVar.b, "Event_Popnotice_Close_Click", null);
            LogUtil.d("Message", "onMoveMotionEvent, popNoticeCloseClick", new Object[0]);
        }
    }

    public final void c(MotionEvent motionEvent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1221021952")) {
            iSurgeon.surgeon$dispatch("-1221021952", new Object[]{this, motionEvent});
        } else {
            LogUtil.d("Message", "onUpOrCancelMotionEvent", new Object[0]);
        }
    }

    public final boolean d(MotionEvent motionEvent, boolean z, float f, float f2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1379890923")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1379890923", new Object[]{this, motionEvent, Boolean.valueOf(z), Float.valueOf(f), Float.valueOf(f2)})).booleanValue();
        }
        return z && f2 < CommonSearchBar.STYLE_ALPHA_TRANSPARENT && Math.abs(f2) > ((float) this.b.j);
    }
}
