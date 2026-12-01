package s61;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.sky.user.ui.fragments.SkyLoginRegisterGuideBaseFragment;
import com.aliexpress.sky.user.ui.fragments.SkyLoginRegisterGuideFragmentV3;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static SkyLoginRegisterGuideBaseFragment a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-437342877") ? (SkyLoginRegisterGuideBaseFragment) iSurgeon.surgeon$dispatch("-437342877", new Object[]{Boolean.TRUE}) : new SkyLoginRegisterGuideFragmentV3();
    }
}
