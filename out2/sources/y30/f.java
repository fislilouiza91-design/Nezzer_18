package y30;

import android.view.View;
import c40.l;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.aliexpress.android.globalhouyiadapter.AEHouyiProcessor;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public boolean a = false;
    public boolean b = false;
    public boolean c = false;

    public static class a {
        public static final f a = new f();
    }

    public static f c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "908679950") ? (f) iSurgeon.surgeon$dispatch("908679950", new Object[0]) : a.a;
    }

    public final boolean a(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "191340065")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("191340065", new Object[]{this, str})).booleanValue();
        }
        try {
            View viewFindViewWithTag = AEHouyiProcessor.s().r().getWindow().getDecorView().findViewWithTag("tag_collect_order_fragment_container");
            if (viewFindViewWithTag == null || viewFindViewWithTag.getVisibility() != 0 || !viewFindViewWithTag.isShown() || !viewFindViewWithTag.isEnabled() || viewFindViewWithTag.getHeight() <= 0 || viewFindViewWithTag.getWidth() <= 0 || viewFindViewWithTag.getAlpha() <= CommonSearchBar.STYLE_ALPHA_TRANSPARENT) {
                if ("floatNotice".equals(str) || "popNotice".equals(str)) {
                    try {
                        View viewFindViewWithTag2 = AEHouyiProcessor.s().r().getWindow().getDecorView().findViewWithTag("tag_dynamic_island");
                        if (viewFindViewWithTag2 != null && viewFindViewWithTag2.getVisibility() == 0 && viewFindViewWithTag2.getHeight() > 0 && viewFindViewWithTag2.getWidth() > 0 && viewFindViewWithTag2.getAlpha() > CommonSearchBar.STYLE_ALPHA_TRANSPARENT) {
                            this.a = true;
                        }
                    } catch (Exception e) {
                        l.a("AEHouyiStateHandler.canPopShow", e);
                    }
                }
                if (!this.c && !this.b) {
                    if (this.a) {
                        return ("floatNotice".equals(str) || "popNotice".equals(str)) ? false : true;
                    }
                    return true;
                }
            }
        } catch (Exception e2) {
            l.a("AEHouyiStateHandler.canPopShow", e2);
        }
        return false;
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1648426319")) {
            iSurgeon.surgeon$dispatch("-1648426319", new Object[]{this});
            return;
        }
        d(false);
        e(false);
        f(false);
        x30.a.h().e();
    }

    public final void d(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-289847374")) {
            iSurgeon.surgeon$dispatch("-289847374", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.a = z;
        }
    }

    public final void e(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-21090237")) {
            iSurgeon.surgeon$dispatch("-21090237", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.b = z;
        }
    }

    public final void f(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-733095623")) {
            iSurgeon.surgeon$dispatch("-733095623", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.c = z;
        }
    }
}
