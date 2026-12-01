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

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public String f24152c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f24150a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final LinkedHashSet f24151b = new LinkedHashSet();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final LinkedHashMap f24153d = new LinkedHashMap();

    public final boolean a() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "766230354") ? ((Boolean) iSurgeon.surgeon$dispatch("766230354", new Object[]{this})).booleanValue() : this.f24150a;
    }

    @NotNull
    public final Set<String> b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1201759546") ? (Set) iSurgeon.surgeon$dispatch("1201759546", new Object[]{this}) : this.f24151b;
    }

    @Nullable
    public final String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1692375236") ? (String) iSurgeon.surgeon$dispatch("1692375236", new Object[]{this}) : this.f24152c;
    }

    @NotNull
    public final Map<String, String> d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "834169531") ? (Map) iSurgeon.surgeon$dispatch("834169531", new Object[]{this}) : this.f24153d;
    }

    public final void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1315387875")) {
            iSurgeon.surgeon$dispatch("-1315387875", new Object[]{this});
            return;
        }
        this.f24150a = true;
        this.f24151b.clear();
        this.f24152c = null;
        this.f24153d.clear();
    }

    public final void f(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "35654738")) {
            iSurgeon.surgeon$dispatch("35654738", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.f24150a = z12;
        }
    }

    public final void g(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1041696922")) {
            iSurgeon.surgeon$dispatch("1041696922", new Object[]{this, str});
        } else {
            this.f24152c = str;
        }
    }
}
