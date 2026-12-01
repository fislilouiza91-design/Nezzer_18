package v61;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.sky.user.ui.fragments.SkyBusinessFragment;
import com.aliexpress.sky.user.ui.fragments.relogin.SkyReloginPassFragment;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class k implements SkyBusinessFragment.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ String a;
    public final /* synthetic */ SkyReloginPassFragment b;

    public k(SkyReloginPassFragment skyReloginPassFragment, String str) {
        this.b = skyReloginPassFragment;
        this.a = str;
    }

    @Override // com.aliexpress.sky.user.ui.fragments.SkyBusinessFragment.b
    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1902452736")) {
            iSurgeon.surgeon$dispatch("-1902452736", new Object[]{this});
        } else {
            this.b.H2(this.a);
        }
    }

    @Override // com.aliexpress.sky.user.ui.fragments.SkyBusinessFragment.b
    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1896738884")) {
            iSurgeon.surgeon$dispatch("1896738884", new Object[]{this});
        }
    }
}
