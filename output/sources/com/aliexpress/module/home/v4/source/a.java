package com.aliexpress.module.home.v4.source;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.pojo.IAncItemModel;
import java.util.List;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public List<? extends List<? extends IAncItemModel>> f31841a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public List<? extends IAncItemModel> f31842b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f31843c = true;

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2137056855")) {
            iSurgeon.surgeon$dispatch("2137056855", new Object[]{this});
            return;
        }
        this.f31841a = null;
        this.f31842b = null;
        this.f31843c = true;
    }

    @Nullable
    public final List<IAncItemModel> b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "341890591") ? (List) iSurgeon.surgeon$dispatch("341890591", new Object[]{this}) : this.f31842b;
    }

    @Nullable
    public final List<List<IAncItemModel>> c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1220742577") ? (List) iSurgeon.surgeon$dispatch("-1220742577", new Object[]{this}) : this.f31841a;
    }

    public final boolean d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1698316124") ? ((Boolean) iSurgeon.surgeon$dispatch("1698316124", new Object[]{this})).booleanValue() : this.f31843c;
    }

    public final void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-359918910")) {
            iSurgeon.surgeon$dispatch("-359918910", new Object[]{this, Boolean.FALSE});
        } else {
            this.f31843c = false;
        }
    }

    public final void f(@Nullable List<? extends IAncItemModel> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "614269221")) {
            iSurgeon.surgeon$dispatch("614269221", new Object[]{this, list});
        } else {
            this.f31842b = list;
        }
    }

    public final void g(@Nullable List<? extends List<? extends IAncItemModel>> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1999045877")) {
            iSurgeon.surgeon$dispatch("1999045877", new Object[]{this, list});
        } else {
            this.f31841a = list;
        }
    }
}
