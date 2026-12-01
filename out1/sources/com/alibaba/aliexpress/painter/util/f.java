package com.alibaba.aliexpress.painter.util;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f7976a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f7977b;

    public static f a(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "822282214")) {
            return (f) iSurgeon.surgeon$dispatch("822282214", new Object[]{str});
        }
        f fVar = new f();
        fVar.f7977b = 0;
        fVar.f7976a = str;
        return fVar;
    }

    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-692665470") ? (String) iSurgeon.surgeon$dispatch("-692665470", new Object[]{this}) : this.f7976a;
    }

    public final int c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1802800123") ? ((Integer) iSurgeon.surgeon$dispatch("1802800123", new Object[]{this})).intValue() : this.f7977b;
    }

    public final f d(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-760942273")) {
            return (f) iSurgeon.surgeon$dispatch("-760942273", new Object[]{this, Integer.valueOf(i10)});
        }
        this.f7977b = i10;
        return this;
    }

    public final boolean equals(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "865086567")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("865086567", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        return obj != null && f.class == obj.getClass() && this.f7977b == ((f) obj).f7977b;
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1521995294") ? ((Integer) iSurgeon.surgeon$dispatch("1521995294", new Object[]{this})).intValue() : this.f7977b;
    }
}
