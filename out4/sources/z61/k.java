package z61;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.sky.user.ui.passkey.SkyPasskeyCreateAccountFragment;
import com.aliexpress.sky.user.ui.relocate.CountryConfirmBottomDialog;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class k implements CountryConfirmBottomDialog.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ SkyPasskeyCreateAccountFragment a;

    public k(SkyPasskeyCreateAccountFragment skyPasskeyCreateAccountFragment) {
        this.a = skyPasskeyCreateAccountFragment;
    }

    @Override // com.aliexpress.sky.user.ui.relocate.CountryConfirmBottomDialog.b
    public final void a(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-748793387")) {
            iSurgeon.surgeon$dispatch("-748793387", new Object[]{this, str});
        } else {
            SkyPasskeyCreateAccountFragment skyPasskeyCreateAccountFragment = this.a;
            SkyPasskeyCreateAccountFragment.d3(skyPasskeyCreateAccountFragment, str, skyPasskeyCreateAccountFragment.getSelectedCountryCode(), tg0.e.q().n(skyPasskeyCreateAccountFragment.getContext(), str));
        }
    }
}
