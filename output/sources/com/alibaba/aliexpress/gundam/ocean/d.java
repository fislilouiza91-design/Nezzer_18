package com.alibaba.aliexpress.gundam.ocean;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.analysis.v3.Constants;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d implements Comparable<d> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f9892a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f9893b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f9894c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f9895d;

    public d(String str, String str2, int i12, String str3) {
        this.f9895d = false;
        this.f9892a = str;
        this.f9893b = str2;
        this.f9894c = i12;
        if ("accs".equals(str3)) {
            this.f9895d = true;
        } else {
            this.f9895d = false;
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(d dVar) {
        d dVar2 = dVar;
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2075319809") ? ((Integer) iSurgeon.surgeon$dispatch("-2075319809", new Object[]{this, dVar2})).intValue() : dVar2.f9894c - this.f9894c;
    }

    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1789219519")) {
            return (String) iSurgeon.surgeon$dispatch("-1789219519", new Object[]{this});
        }
        return this.f9892a + Constants.Symbol.COLON + this.f9895d;
    }
}
