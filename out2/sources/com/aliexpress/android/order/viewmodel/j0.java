package com.aliexpress.android.order.viewmodel;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class j0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public String c;
    public boolean a = true;

    @NotNull
    public final LinkedHashSet b = new LinkedHashSet();

    @NotNull
    public final LinkedHashMap d = new LinkedHashMap();

    public final boolean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "766230354") ? ((Boolean) iSurgeon.surgeon$dispatch("766230354", new Object[]{this})).booleanValue() : this.a;
    }

    @NotNull
    public final Set<String> b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1201759546") ? (Set) iSurgeon.surgeon$dispatch("1201759546", new Object[]{this}) : this.b;
    }

    @Nullable
    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1692375236") ? (String) iSurgeon.surgeon$dispatch("1692375236", new Object[]{this}) : this.c;
    }

    @NotNull
    public final Map<String, String> d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "834169531") ? (Map) iSurgeon.surgeon$dispatch("834169531", new Object[]{this}) : this.d;
    }

    public final void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1315387875")) {
            iSurgeon.surgeon$dispatch("-1315387875", new Object[]{this});
            return;
        }
        this.a = true;
        this.b.clear();
        this.c = null;
        this.d.clear();
    }

    public final void f(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "35654738")) {
            iSurgeon.surgeon$dispatch("35654738", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.a = z;
        }
    }

    public final void g(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1041696922")) {
            iSurgeon.surgeon$dispatch("1041696922", new Object[]{this, str});
        } else {
            this.c = str;
        }
    }
}
