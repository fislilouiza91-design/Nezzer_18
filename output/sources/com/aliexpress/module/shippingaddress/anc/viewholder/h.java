package com.aliexpress.module.shippingaddress.anc.viewholder;

import android.widget.CompoundButton;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.shippingaddress.form.component.vm.m;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class h implements CompoundButton.OnCheckedChangeListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m f35922a;

    public h(m mVar) {
        this.f35922a = mVar;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z12) {
        Map<String, Object> mapN1;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1416741436")) {
            iSurgeon.surgeon$dispatch("-1416741436", new Object[]{this, compoundButton, Boolean.valueOf(z12)});
            return;
        }
        m mVar = this.f35922a;
        if (mVar == null || (mapN1 = mVar.n1()) == null) {
            return;
        }
        mapN1.put("user_agree", Boolean.valueOf(z12));
    }
}
