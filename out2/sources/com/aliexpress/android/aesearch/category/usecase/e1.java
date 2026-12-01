package com.aliexpress.android.aesearch.category.usecase;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e1 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final int a;
    public final int b;

    public e1(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final int a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1872296317") ? ((Integer) iSurgeon.surgeon$dispatch("-1872296317", new Object[]{this})).intValue() : this.a;
    }

    public final int b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1151394224") ? ((Integer) iSurgeon.surgeon$dispatch("1151394224", new Object[]{this})).intValue() : this.b;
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
        return this.a == e1Var.a && this.b == e1Var.b;
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "876034562") ? ((Integer) iSurgeon.surgeon$dispatch("876034562", new Object[]{this})).intValue() : (this.a * 31) + this.b;
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "9014850")) {
            return (String) iSurgeon.surgeon$dispatch("9014850", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("PanelPosition(startMargin=");
        sb.append(this.a);
        sb.append(", topMargin=");
        return android.taobao.windvane.webview.c.a(sb, this.b, ')');
    }
}
