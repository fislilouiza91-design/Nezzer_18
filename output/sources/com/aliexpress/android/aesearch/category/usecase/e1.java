package com.aliexpress.android.aesearch.category.usecase;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e1 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f18566a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f18567b;

    public e1(int i12, int i13) {
        this.f18566a = i12;
        this.f18567b = i13;
    }

    public final int a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1872296317") ? ((Integer) iSurgeon.surgeon$dispatch("-1872296317", new Object[]{this})).intValue() : this.f18566a;
    }

    public final int b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1151394224") ? ((Integer) iSurgeon.surgeon$dispatch("1151394224", new Object[]{this})).intValue() : this.f18567b;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "102977611")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("102977611", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e1)) {
            return false;
        }
        e1 e1Var = (e1) obj;
        return this.f18566a == e1Var.f18566a && this.f18567b == e1Var.f18567b;
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "876034562") ? ((Integer) iSurgeon.surgeon$dispatch("876034562", new Object[]{this})).intValue() : (this.f18566a * 31) + this.f18567b;
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "9014850")) {
            return (String) iSurgeon.surgeon$dispatch("9014850", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder("PanelPosition(startMargin=");
        sb2.append(this.f18566a);
        sb2.append(", topMargin=");
        return android.taobao.windvane.webview.c.a(sb2, this.f18567b, ')');
    }
}
