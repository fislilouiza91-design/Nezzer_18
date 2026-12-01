package z8;

import com.alibaba.aliexpress.android.search.core.dsa.DSAPopupActivityV2;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import ke.i;
import kotlin.text.t;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ DSAPopupActivityV2 f17432a;

    public a(DSAPopupActivityV2 dSAPopupActivityV2) {
        this.f17432a = dSAPopupActivityV2;
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1144396219")) {
            iSurgeon.surgeon$dispatch("-1144396219", new Object[]{this});
            return;
        }
        DSAPopupActivityV2 dSAPopupActivityV2 = this.f17432a;
        if (dSAPopupActivityV2.f6961f.get("pageName") != null && t.m(dSAPopupActivityV2.f6962g, "Product_Ad_tag", false)) {
            i.F((String) dSAPopupActivityV2.f6961f.get("pageName"), "Product_Ad_tag_LinkClick_Event", dSAPopupActivityV2.f6961f);
        }
        dSAPopupActivityV2.finish();
    }
}
