package com.aliexpress.sky.user.ui.newloginandregister.view;

import com.alibaba.sky.auth.user.pojo.LoginConfigs;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.sky.user.ui.SkyShellActivity;
import com.aliexpress.sky.user.widgets.SkyEditTextForEmailOrPhone;
import kotlin.Result;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class z0 implements zl.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ SkyLoginOrRegisterFragment a;

    public z0(SkyLoginOrRegisterFragment skyLoginOrRegisterFragment) {
        this.a = skyLoginOrRegisterFragment;
    }

    public final void a(@Nullable LoginConfigs loginConfigs) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "938499468")) {
            iSurgeon.surgeon$dispatch("938499468", new Object[]{this, loginConfigs});
            return;
        }
        SkyLoginOrRegisterFragment skyLoginOrRegisterFragment = this.a;
        if (skyLoginOrRegisterFragment.isAdded()) {
            SkyEditTextForEmailOrPhone skyEditTextForEmailOrPhone = skyLoginOrRegisterFragment.S;
            if (skyEditTextForEmailOrPhone != null) {
                skyEditTextForEmailOrPhone.setText("");
            }
            skyLoginOrRegisterFragment.C3(loginConfigs);
            try {
                SkyShellActivity activity = skyLoginOrRegisterFragment.getActivity();
                kotlin.l lVar = null;
                SkyShellActivity skyShellActivity = activity instanceof SkyShellActivity ? activity : null;
                if (skyShellActivity != null) {
                    skyShellActivity.refreshLoginConfig(loginConfigs);
                    lVar = kotlin.l.a;
                }
                Result.constructor-impl(lVar);
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
            }
            SkyLoginOrRegisterFragment.l3(skyLoginOrRegisterFragment, loginConfigs);
        }
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1343030267")) {
            iSurgeon.surgeon$dispatch("1343030267", new Object[]{this});
        }
    }
}
