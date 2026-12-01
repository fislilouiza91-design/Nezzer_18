package z61;

import com.alibaba.sky.auth.user.pojo.LoginConfigs;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.sky.user.ui.fragments.SkyLoginRegisterGuideFragmentV3;
import com.aliexpress.sky.user.ui.passkey.SkyPasskeyCreateAccountFragment;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class m implements zl.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ SkyPasskeyCreateAccountFragment a;

    public m(SkyPasskeyCreateAccountFragment skyPasskeyCreateAccountFragment) {
        this.a = skyPasskeyCreateAccountFragment;
    }

    public final void a(@Nullable LoginConfigs loginConfigs) {
        SkyLoginRegisterGuideFragmentV3.b bVarQ2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-602883485")) {
            iSurgeon.surgeon$dispatch("-602883485", new Object[]{this, loginConfigs});
            return;
        }
        SkyPasskeyCreateAccountFragment skyPasskeyCreateAccountFragment = this.a;
        if (skyPasskeyCreateAccountFragment.isAdded()) {
            if ((loginConfigs != null ? loginConfigs.newbieBenefits : null) != null && (bVarQ2 = skyPasskeyCreateAccountFragment.Q2()) != null) {
                bVarQ2.onLoginConfigUpdated(loginConfigs);
            }
            if (SkyPasskeyCreateAccountFragment.a3(skyPasskeyCreateAccountFragment, loginConfigs)) {
                SkyPasskeyCreateAccountFragment.Z2(skyPasskeyCreateAccountFragment, loginConfigs);
            } else {
                skyPasskeyCreateAccountFragment.h3(loginConfigs);
            }
            SkyPasskeyCreateAccountFragment.c3(skyPasskeyCreateAccountFragment, loginConfigs);
        }
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1442908882")) {
            iSurgeon.surgeon$dispatch("1442908882", new Object[]{this});
        }
    }
}
