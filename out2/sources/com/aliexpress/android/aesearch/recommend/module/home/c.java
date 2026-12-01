package com.aliexpress.android.aesearch.recommend.module.home;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.List;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final List<kz.b> a;
    public final int b;

    public c(int i, @NotNull List list) {
        this.a = list;
        this.b = i;
    }

    public final int a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "859651373") ? ((Integer) iSurgeon.surgeon$dispatch("859651373", new Object[]{this})).intValue() : this.b;
    }

    @NotNull
    public final List<kz.b> b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1223290548") ? (List) iSurgeon.surgeon$dispatch("-1223290548", new Object[]{this}) : this.a;
    }

    public final boolean equals(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1336348580")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1336348580", new Object[]{this, obj})).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return i.a(this.a, cVar.a) && this.b == cVar.b;
    }

    public final int hashCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1893131245") ? ((Integer) iSurgeon.surgeon$dispatch("-1893131245", new Object[]{this})).intValue() : (this.a.hashCode() * 31) + this.b;
    }

    @NotNull
    public final String toString() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1660424111")) {
            return (String) iSurgeon.surgeon$dispatch("-1660424111", new Object[]{this});
        }
        StringBuilder sb = new StringBuilder("HomeCategoryTabPayload(tabs=");
        sb.append(this.a);
        sb.append(", selectedIndex=");
        return android.taobao.windvane.webview.c.a(sb, this.b, ')');
    }
}
