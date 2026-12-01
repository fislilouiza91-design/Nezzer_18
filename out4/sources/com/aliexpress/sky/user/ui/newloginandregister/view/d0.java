package com.aliexpress.sky.user.ui.newloginandregister.view;

import android.widget.TextView;
import com.alibaba.sky.auth.user.pojo.CheckIfAccountExistResult;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.controller.AppController;
import com.aliexpress.adc.manifest.ManifestManager;
import com.taobao.android.abilitykit.ability.pop.model.AKPopBackgroundMode;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class d0 implements zl.j<CheckIfAccountExistResult> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ SkyLoginOrRegisterFragment a;

    public d0(SkyLoginOrRegisterFragment skyLoginOrRegisterFragment) {
        this.a = skyLoginOrRegisterFragment;
    }

    public static void a(SkyLoginOrRegisterFragment skyLoginOrRegisterFragment, CheckIfAccountExistResult checkIfAccountExistResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1147359453")) {
            iSurgeon.surgeon$dispatch("1147359453", new Object[]{skyLoginOrRegisterFragment, checkIfAccountExistResult});
            return;
        }
        com.aliexpress.sky.user.util.c0.e(skyLoginOrRegisterFragment.getPage(), "AEMember_register_signin_continue_success", null);
        if (skyLoginOrRegisterFragment.isAdded()) {
            TextView textView = skyLoginOrRegisterFragment.a1;
            if (textView != null) {
                textView.setVisibility(8);
            }
            if (!"REGISTER".equals(checkIfAccountExistResult != null ? checkIfAccountExistResult.getReturnObject() : null)) {
                skyLoginOrRegisterFragment.L3(false);
            } else {
                if (skyLoginOrRegisterFragment.I3(AKPopBackgroundMode.NORMAL)) {
                    return;
                }
                skyLoginOrRegisterFragment.n3("REGISTER");
                skyLoginOrRegisterFragment.O3();
            }
        }
    }

    public static void b(int i, SkyLoginOrRegisterFragment skyLoginOrRegisterFragment, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1462722085")) {
            iSurgeon.surgeon$dispatch("-1462722085", new Object[]{skyLoginOrRegisterFragment, Integer.valueOf(i), str});
        } else {
            skyLoginOrRegisterFragment.u3(i, str);
        }
    }

    public final void onFailed(final int i, @Nullable final String str) {
        final int i2 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1824882508")) {
            iSurgeon.surgeon$dispatch("-1824882508", new Object[]{this, Integer.valueOf(i), str});
        } else {
            final SkyLoginOrRegisterFragment skyLoginOrRegisterFragment = this.a;
            skyLoginOrRegisterFragment.u.post(new Runnable() { // from class: com.aliexpress.sky.user.ui.newloginandregister.view.c0
                @Override // java.lang.Runnable
                public final void run() {
                    switch (i2) {
                        case 0:
                            d0.b(i, (SkyLoginOrRegisterFragment) skyLoginOrRegisterFragment, (String) str);
                            break;
                        default:
                            ManifestManager.b((ManifestManager) skyLoginOrRegisterFragment, i, (AppController.a) str);
                            break;
                    }
                }
            });
        }
    }

    public final void onSuccess(Object obj) {
        CheckIfAccountExistResult checkIfAccountExistResult = (CheckIfAccountExistResult) obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1378465075")) {
            iSurgeon.surgeon$dispatch("1378465075", new Object[]{this, checkIfAccountExistResult});
        } else {
            SkyLoginOrRegisterFragment skyLoginOrRegisterFragment = this.a;
            skyLoginOrRegisterFragment.u.post(new com.aliexpress.adc.prefetch.html.a(skyLoginOrRegisterFragment, checkIfAccountExistResult, 2));
        }
    }
}
