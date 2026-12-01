package com.aliexpress.component.ahe.view.ai.multitext;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.AbstractList;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractList f25592a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final h6.b f25593b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final h6.a f25594c;

    public c() {
    }

    public final h6.b a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "430558629") ? (h6.b) iSurgeon.surgeon$dispatch("430558629", new Object[]{this}) : this.f25593b;
    }

    public final h6.a b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "916484733") ? (h6.a) iSurgeon.surgeon$dispatch("916484733", new Object[]{this}) : this.f25594c;
    }

    public final List<Object> c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-276845752") ? (List) iSurgeon.surgeon$dispatch("-276845752", new Object[]{this}) : this.f25592a;
    }

    public c(AbstractList abstractList, h6.b bVar, h6.a aVar) {
        this.f25592a = abstractList;
        this.f25593b = bVar;
        this.f25594c = aVar;
    }
}
