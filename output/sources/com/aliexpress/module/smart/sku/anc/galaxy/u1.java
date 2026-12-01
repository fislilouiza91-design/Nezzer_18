package com.aliexpress.module.smart.sku.anc.galaxy;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class u1<T> implements androidx.p004lifecycle.f0<Integer> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ androidx.p004lifecycle.d0 f37777a;

    public u1(androidx.p004lifecycle.d0 d0Var) {
        this.f37777a = d0Var;
    }

    @Override // androidx.p004lifecycle.f0
    public final void onChanged(Integer num) {
        Integer num2 = num;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1595058587")) {
            iSurgeon.surgeon$dispatch("1595058587", new Object[]{this, num2});
            return;
        }
        if (num2.intValue() > 0) {
            androidx.p004lifecycle.d0 d0Var = this.f37777a;
            Integer num3 = (Integer) d0Var.d();
            if (num2.intValue() <= 0 || num3 == null || num3.intValue() <= num2.intValue()) {
                return;
            }
            d0Var.m(num2);
        }
    }
}
