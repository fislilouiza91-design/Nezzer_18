package v61;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.sky.user.ui.fragments.SkyBusinessFragment;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class j implements SkyBusinessFragment.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // com.aliexpress.sky.user.ui.fragments.SkyBusinessFragment.b
    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1835445983")) {
            iSurgeon.surgeon$dispatch("-1835445983", new Object[]{this});
        }
    }

    @Override // com.aliexpress.sky.user.ui.fragments.SkyBusinessFragment.b
    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1963745637")) {
            iSurgeon.surgeon$dispatch("1963745637", new Object[]{this});
        }
    }
}
