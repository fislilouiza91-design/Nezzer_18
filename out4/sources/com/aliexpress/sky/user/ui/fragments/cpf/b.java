package com.aliexpress.sky.user.ui.fragments.cpf;

import com.alibaba.sky.auth.user.pojo.UserInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import dm.j;
import java.io.Serializable;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import zl.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b implements c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ SkyCpfVerifyFragment a;

    public b(SkyCpfVerifyFragment skyCpfVerifyFragment) {
        this.a = skyCpfVerifyFragment;
    }

    public final void a(@NotNull Serializable serializable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-287329609")) {
            iSurgeon.surgeon$dispatch("-287329609", new Object[]{this, 1099, "", serializable});
        } else {
            i.f(serializable, "userData");
            this.a.Z2(String.valueOf(1099), "");
        }
    }

    public final void b(@NotNull UserInfo userInfo, @NotNull Serializable serializable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-344926611")) {
            iSurgeon.surgeon$dispatch("-344926611", new Object[]{this, userInfo, serializable});
            return;
        }
        i.f(serializable, "userData");
        userInfo.isRegister = true;
        ql.a.e().y(userInfo);
        SkyCpfVerifyFragment skyCpfVerifyFragment = this.a;
        skyCpfVerifyFragment.d3(userInfo);
        try {
            skyCpfVerifyFragment.r = ql.a.e().g();
            skyCpfVerifyFragment.f3();
        } catch (Exception e) {
            skyCpfVerifyFragment.Z2(null, skyCpfVerifyFragment.getResources().getString(2131886159));
            j.a("SkyCpfVerifyFragment_DoEmailRegister_Error", e);
        }
    }
}
