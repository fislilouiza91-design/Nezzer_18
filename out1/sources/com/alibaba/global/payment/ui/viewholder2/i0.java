package com.alibaba.global.payment.ui.viewholder2;

import com.alibaba.global.payment.ui.pojo.RadioSelectList;
import com.alibaba.global.payment.ui.widgets.RadioSelectListView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class i0 implements RadioSelectListView.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.alibaba.global.payment.ui.viewmodel.m0 f11607a;

    public i0(com.alibaba.global.payment.ui.viewmodel.m0 m0Var) {
        this.f11607a = m0Var;
    }

    @Override // com.alibaba.global.payment.ui.widgets.RadioSelectListView.a
    public final void a(@Nullable RadioSelectList.Item item) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-659865512")) {
            iSurgeon.surgeon$dispatch("-659865512", new Object[]{this, item});
            return;
        }
        String str = item.id;
        if (str != null) {
            this.f11607a.Y0(str);
        }
    }
}
