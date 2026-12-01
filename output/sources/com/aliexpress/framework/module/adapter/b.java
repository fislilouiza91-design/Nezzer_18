package com.aliexpress.framework.module.adapter;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import f41.i;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class b implements d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i f27598a;

    public b(i iVar) {
        this.f27598a = iVar;
    }

    @Override // com.aliexpress.framework.module.adapter.d
    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "86683825")) {
            iSurgeon.surgeon$dispatch("86683825", new Object[]{this});
        } else {
            this.f27598a.q(1);
        }
    }

    @Override // com.aliexpress.framework.module.adapter.d
    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-211831667")) {
            iSurgeon.surgeon$dispatch("-211831667", new Object[]{this});
        } else {
            this.f27598a.q(4);
        }
    }

    @Override // com.aliexpress.framework.module.adapter.d
    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1746534228")) {
            iSurgeon.surgeon$dispatch("-1746534228", new Object[]{this});
        } else {
            this.f27598a.q(2);
        }
    }
}
