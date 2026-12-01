package s61;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.sky.user.ui.fragments.SkyLoginRegisterGuideFragmentV3;
import com.aliexpress.sky.user.ui.relocate.CountryConfirmBottomDialog;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class k implements CountryConfirmBottomDialog.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ SkyLoginRegisterGuideFragmentV3 a;

    public k(SkyLoginRegisterGuideFragmentV3 skyLoginRegisterGuideFragmentV3) {
        this.a = skyLoginRegisterGuideFragmentV3;
    }

    @Override // com.aliexpress.sky.user.ui.relocate.CountryConfirmBottomDialog.b
    public final void a(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-276907692")) {
            iSurgeon.surgeon$dispatch("-276907692", new Object[]{this, str});
        } else {
            SkyLoginRegisterGuideFragmentV3 skyLoginRegisterGuideFragmentV3 = this.a;
            SkyLoginRegisterGuideFragmentV3.e3(skyLoginRegisterGuideFragmentV3, str, skyLoginRegisterGuideFragmentV3.getSelectedCountryCode(), tg0.e.q().n(skyLoginRegisterGuideFragmentV3.getContext(), str));
        }
    }
}
