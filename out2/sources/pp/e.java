package pp;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.utils.TaskUtil;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e implements cr.d.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1911603819")) {
            iSurgeon.surgeon$dispatch("-1911603819", new Object[0]);
        } else {
            com.aliexpress.adc.prefetch.html.j.a.f();
        }
    }

    @Override // cr.d.a
    public final void a(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1907227958")) {
            iSurgeon.surgeon$dispatch("1907227958", new Object[]{this, Boolean.valueOf(z)});
        } else {
            TaskUtil.h(new com.aliexpress.module.addon.anc.biz.components.recommend.b(2), "Adc#initCdnPrefetch");
        }
    }
}
