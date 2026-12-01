package com.aliexpress.android.placeorder.ui.half;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.e0;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.ANCContainerView;
import com.aliexpress.anc.core.container.pojo.IAncItemModel;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class q implements com.aliexpress.anc.core.container.vm.o {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final e0<List<IAncItemModel>> a = new e0<>();

    @NotNull
    public final e0<List<IAncItemModel>> b = new e0<>();

    @NotNull
    public final e0<List<IAncItemModel>> c = new e0<>();

    @NotNull
    public final e0<com.alibaba.arch.h> d = new e0<>();

    @NotNull
    public final e0 e = new e0();

    @NotNull
    public final e0 f;

    @NotNull
    public final e0 g;

    @NotNull
    public final e0 h;

    @NotNull
    public final e0 i;

    public q() {
        Boolean bool = Boolean.FALSE;
        this.f = new e0(bool);
        this.g = new e0(bool);
        new e0();
        this.h = new e0();
        this.i = new e0();
    }

    @Override // com.aliexpress.anc.core.container.vm.o
    public final void A(@Nullable com.aliexpress.anc.core.container.l.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-486461509")) {
            iSurgeon.surgeon$dispatch("-486461509", new Object[]{this, aVar});
        }
    }

    @Override // com.aliexpress.anc.core.container.vm.o
    @NotNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final e0<List<IAncItemModel>> H() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1986513151") ? (e0) iSurgeon.surgeon$dispatch("-1986513151", new Object[]{this}) : this.c;
    }

    @Override // com.aliexpress.anc.core.container.vm.o
    @NotNull
    public final LiveData<Boolean> b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-604408028") ? (LiveData) iSurgeon.surgeon$dispatch("-604408028", new Object[]{this}) : this.f;
    }

    @Override // com.aliexpress.anc.core.container.vm.o
    @NotNull
    public final LiveData<com.alibaba.arch.h> c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2056537891") ? (LiveData) iSurgeon.surgeon$dispatch("-2056537891", new Object[]{this}) : this.e;
    }

    @Override // com.aliexpress.anc.core.container.vm.o
    @NotNull
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public final e0<List<IAncItemModel>> L() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1020061445") ? (e0) iSurgeon.surgeon$dispatch("-1020061445", new Object[]{this}) : this.a;
    }

    @Override // com.aliexpress.anc.core.container.vm.o
    @NotNull
    public final LiveData<List<List<IAncItemModel>>> g0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1649184078") ? (LiveData) iSurgeon.surgeon$dispatch("-1649184078", new Object[]{this}) : this.h;
    }

    @Override // com.aliexpress.anc.core.container.vm.o
    public final LiveData getState() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1848333954") ? (e0) iSurgeon.surgeon$dispatch("1848333954", new Object[]{this}) : this.d;
    }

    @Override // com.aliexpress.anc.core.container.vm.o
    @NotNull
    public final LiveData<Boolean> h() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1375536108") ? (LiveData) iSurgeon.surgeon$dispatch("1375536108", new Object[]{this}) : this.g;
    }

    @Override // com.aliexpress.anc.core.container.vm.o
    @NotNull
    public final LiveData<JSONObject> i() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "207941452") ? (LiveData) iSurgeon.surgeon$dispatch("207941452", new Object[]{this}) : this.i;
    }

    @Override // com.aliexpress.anc.core.container.vm.o
    public final void l0(@Nullable ANCContainerView.i iVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1417157995")) {
            iSurgeon.surgeon$dispatch("1417157995", new Object[]{this, iVar});
        }
    }

    @Override // com.aliexpress.anc.core.container.vm.o
    public final LiveData n() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "777732815") ? (e0) iSurgeon.surgeon$dispatch("777732815", new Object[]{this}) : this.b;
    }
}
