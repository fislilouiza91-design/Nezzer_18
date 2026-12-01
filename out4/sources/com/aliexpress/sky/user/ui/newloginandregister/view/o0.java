package com.aliexpress.sky.user.ui.newloginandregister.view;

import android.widget.TextView;
import com.alibaba.sky.auth.user.pojo.RegisterValidatorCheckResult;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class o0 implements zl.j<RegisterValidatorCheckResult> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ SkyLoginOrRegisterFragment a;

    public o0(SkyLoginOrRegisterFragment skyLoginOrRegisterFragment) {
        this.a = skyLoginOrRegisterFragment;
    }

    public static void a(SkyLoginOrRegisterFragment skyLoginOrRegisterFragment) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-777805371")) {
            iSurgeon.surgeon$dispatch("-777805371", new Object[]{skyLoginOrRegisterFragment});
            return;
        }
        com.aliexpress.sky.user.util.c0.e(skyLoginOrRegisterFragment.getPage(), "AEMember_register_email_register_clk_success", null);
        if (skyLoginOrRegisterFragment.isAdded()) {
            TextView textView = skyLoginOrRegisterFragment.a1;
            if (textView != null) {
                textView.setVisibility(8);
            }
            skyLoginOrRegisterFragment.P3();
        }
    }

    public static void b(int i, SkyLoginOrRegisterFragment skyLoginOrRegisterFragment, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "159469943")) {
            iSurgeon.surgeon$dispatch("159469943", new Object[]{Integer.valueOf(i), str, skyLoginOrRegisterFragment});
            return;
        }
        HashMap map = new HashMap();
        map.put("errCode", String.valueOf(i));
        if (str != null) {
            map.put("errMsg", str);
        }
        com.aliexpress.sky.user.util.c0.e(skyLoginOrRegisterFragment.getPage(), "AEMember_register_email_register_clk_failed", null);
        if (skyLoginOrRegisterFragment.isAdded()) {
            if (com.aliexpress.service.utils.x.c(str)) {
                str = skyLoginOrRegisterFragment.getString(2131890993);
            }
            skyLoginOrRegisterFragment.T3(true);
            skyLoginOrRegisterFragment.b4(str, true, true);
        }
    }

    public final void onFailed(int i, @Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "901610602")) {
            iSurgeon.surgeon$dispatch("901610602", new Object[]{this, Integer.valueOf(i), str});
        } else {
            SkyLoginOrRegisterFragment skyLoginOrRegisterFragment = this.a;
            skyLoginOrRegisterFragment.u.post(new n0(i, skyLoginOrRegisterFragment, str));
        }
    }

    public final void onSuccess(Object obj) {
        RegisterValidatorCheckResult registerValidatorCheckResult = (RegisterValidatorCheckResult) obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1334240709")) {
            iSurgeon.surgeon$dispatch("1334240709", new Object[]{this, registerValidatorCheckResult});
        } else {
            SkyLoginOrRegisterFragment skyLoginOrRegisterFragment = this.a;
            skyLoginOrRegisterFragment.u.post(new com.alibaba.aliexpresshd.home.ui.u(skyLoginOrRegisterFragment, 5));
        }
    }
}
