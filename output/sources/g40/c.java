package g40;

import android.view.MotionEvent;
import com.alibaba.felin.core.scrollviewplus.TouchInterceptionFrameLayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyiadapter.service.LogUtil;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c implements TouchInterceptionFrameLayout.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f53373a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g f53374b;

    public c(g gVar) {
        this.f53374b = gVar;
    }

    public final void a(MotionEvent motionEvent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1177212630")) {
            iSurgeon.surgeon$dispatch("-1177212630", new Object[]{this, motionEvent});
        } else {
            LogUtil.d("Message", "onDownMotionEvent", new Object[0]);
        }
    }

    public final void b(MotionEvent motionEvent, float f12, float f13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1278683929")) {
            iSurgeon.surgeon$dispatch("1278683929", new Object[]{this, motionEvent, Float.valueOf(f12), Float.valueOf(f13)});
            return;
        }
        LogUtil.d("Message", "onMoveMotionEvent, diffY: " + f13 + ", sentDismissMsg: " + this.f53373a, new Object[0]);
        if (f13 < 0.0f) {
            float fAbs = Math.abs(f13);
            g gVar = this.f53374b;
            if (fAbs <= gVar.f53385j || this.f53373a) {
                return;
            }
            this.f53373a = true;
            gVar.h(0);
            b40.f.f(gVar.f53377b, "Event_Popnotice_Close_Click", null);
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

    public final boolean d(MotionEvent motionEvent, boolean z12, float f12, float f13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1379890923")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1379890923", new Object[]{this, motionEvent, Boolean.valueOf(z12), Float.valueOf(f12), Float.valueOf(f13)})).booleanValue();
        }
        return z12 && f13 < 0.0f && Math.abs(f13) > ((float) this.f53374b.f53385j);
    }
}
