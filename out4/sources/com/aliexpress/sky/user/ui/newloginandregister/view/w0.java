package com.aliexpress.sky.user.ui.newloginandregister.view;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.sky.user.pojo.CountryInfo;
import com.aliexpress.sky.user.ui.relocate.CountryConfirmBottomDialog;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class w0 implements CountryConfirmBottomDialog.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ CountryInfo a;
    public final /* synthetic */ SkyLoginOrRegisterFragment b;

    public w0(CountryInfo countryInfo, SkyLoginOrRegisterFragment skyLoginOrRegisterFragment) {
        this.a = countryInfo;
        this.b = skyLoginOrRegisterFragment;
    }

    @Override // com.aliexpress.sky.user.ui.relocate.CountryConfirmBottomDialog.b
    public final void a(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1008344470")) {
            iSurgeon.surgeon$dispatch("-1008344470", new Object[]{this, str});
            return;
        }
        yl.i1 i1VarA = yl.i1.b.a();
        if (i1VarA != null) {
            String str2 = this.a.countryCode;
            kotlin.jvm.internal.i.e(str2, "countryItem.countryCode");
            i1VarA.f(str2);
        }
        tg0.e eVarQ = tg0.e.q();
        SkyLoginOrRegisterFragment skyLoginOrRegisterFragment = this.b;
        SkyLoginOrRegisterFragment.m3(skyLoginOrRegisterFragment, str, eVarQ.n(skyLoginOrRegisterFragment.getContext(), str));
    }
}
