package com.aliexpress.global.arch.material.enhanced.internal;

import android.annotation.SuppressLint;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@SuppressLint({"RestrictedApi"})
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f27736a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f27737b;

    public e(int i12, int i13) {
        this.f27736a = i12;
        this.f27737b = i13;
    }

    public final boolean equals(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1902782880")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1902782880", new Object[]{this, obj})).booleanValue();
        }
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (obj instanceof e) {
            e eVar = (e) obj;
            if (this.f27736a == eVar.f27736a && this.f27737b == eVar.f27737b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1774017879")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1774017879", new Object[]{this})).intValue();
        }
        int i12 = this.f27736a;
        return ((i12 >>> 16) | (i12 << 16)) ^ this.f27737b;
    }

    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-31596659")) {
            return (String) iSurgeon.surgeon$dispatch("-31596659", new Object[]{this});
        }
        return this.f27736a + "x" + this.f27737b;
    }
}
