package com.alibaba.aliexpress.gundam.ocean;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d implements Comparable<d> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f7787a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f7788b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f7789c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f7790d;

    public d(String str, String str2, int i10, String str3) {
        this.f7790d = false;
        this.f7787a = str;
        this.f7788b = str2;
        this.f7789c = i10;
        if ("accs".equals(str3)) {
            this.f7790d = true;
        } else {
            this.f7790d = false;
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(d dVar) {
        d dVar2 = dVar;
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2075319809") ? ((Integer) iSurgeon.surgeon$dispatch("-2075319809", new Object[]{this, dVar2})).intValue() : dVar2.f7789c - this.f7789c;
    }

    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1789219519")) {
            return (String) iSurgeon.surgeon$dispatch("-1789219519", new Object[]{this});
        }
        return this.f7787a + ":" + this.f7790d;
    }
}
