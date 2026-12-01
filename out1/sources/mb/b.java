package mb;

import com.alibaba.aliexpress.android.search.core.ahe.srp.AHEListBean;
import com.alibaba.aliexpress.android.search.core.compliance.RcmdBottomComplianceBean;
import com.alibaba.aliexpress.android.search.core.header.ahe.AHEModsBean;
import com.alibaba.aliexpress.android.search.core.tab.RcmdTabBean;
import com.alibaba.aliexpress.android.search.core.title.RcmdTitleBean;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b extends ga.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(@NotNull l8.a aVar) {
        super(aVar);
        i.f(aVar, "searchAdapter");
    }

    @Override // ga.b
    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-550689358")) {
            iSurgeon.surgeon$dispatch("-550689358", new Object[]{this});
            return;
        }
        g(AHEListBean.class, AHEListBean.TYPE_NAME);
        g(RcmdTabBean.class, RcmdTabBean.TYPE_NAME);
        g(RcmdBottomComplianceBean.class, RcmdBottomComplianceBean.TYPE_NAME);
        g(RcmdTitleBean.class, RcmdTitleBean.TYPE_NAME);
        g(AHEModsBean.class, AHEModsBean.TYPE_NAME);
    }
}
