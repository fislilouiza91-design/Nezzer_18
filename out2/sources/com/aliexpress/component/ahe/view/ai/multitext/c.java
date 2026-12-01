package com.aliexpress.component.ahe.view.ai.multitext;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.AbstractList;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final AbstractList a;
    public final h6.b b;
    public final h6.a c;

    public c() {
    }

    public final h6.b a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "430558629") ? (h6.b) iSurgeon.surgeon$dispatch("430558629", new Object[]{this}) : this.b;
    }

    public final h6.a b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "916484733") ? (h6.a) iSurgeon.surgeon$dispatch("916484733", new Object[]{this}) : this.c;
    }

    public final List<Object> c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-276845752") ? (List) iSurgeon.surgeon$dispatch("-276845752", new Object[]{this}) : this.a;
    }

    public c(AbstractList abstractList, h6.b bVar, h6.a aVar) {
        this.a = abstractList;
        this.b = bVar;
        this.c = aVar;
    }
}
