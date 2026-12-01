package com.aliexpress.w.library.page.open.vm;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.d0;
import androidx.lifecycle.e0;
import androidx.lifecycle.u0;
import androidx.lifecycle.v0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.w.library.page.open.bean.OpenWalletData;
import com.aliexpress.w.library.page.open.rep.OpenWalletStartRepository;
import java.util.Map;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class n extends v0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final OpenWalletStartRepository a;

    @NotNull
    public final e0<OpenWalletData> b = new e0<>();

    @NotNull
    public final e0<String> c = new e0<>();

    @NotNull
    public final e0<Map<String, String>> d;

    @NotNull
    public final d0 e;

    public n(@NotNull OpenWalletStartRepository openWalletStartRepository) {
        this.a = openWalletStartRepository;
        e0<Map<String, String>> e0Var = new e0<>();
        this.d = e0Var;
        this.e = u0.c(e0Var, new h1.a() { // from class: com.aliexpress.w.library.page.open.vm.m
            public final Object apply(Object obj) {
                return n.N0(this.a, (Map) obj);
            }
        });
    }

    public static LiveData N0(n nVar, Map map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1900977534")) {
            return (LiveData) iSurgeon.surgeon$dispatch("-1900977534", new Object[]{nVar, map});
        }
        kotlin.jvm.internal.i.f(nVar, "this$0");
        kotlin.jvm.internal.i.e(map, "it");
        return nVar.a.b(map);
    }

    @NotNull
    public final e0<OpenWalletData> O0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1692597570") ? (e0) iSurgeon.surgeon$dispatch("1692597570", new Object[]{this}) : this.b;
    }

    @NotNull
    public final LiveData<com.alibaba.arch.i<OpenWalletData>> P0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-359839760") ? (LiveData) iSurgeon.surgeon$dispatch("-359839760", new Object[]{this}) : this.e;
    }

    @NotNull
    public final e0<String> S0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1258024902") ? (e0) iSurgeon.surgeon$dispatch("1258024902", new Object[]{this}) : this.c;
    }

    @NotNull
    public final e0<Map<String, String>> T0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2133405888") ? (e0) iSurgeon.surgeon$dispatch("2133405888", new Object[]{this}) : this.d;
    }

    public final void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1721714159")) {
            iSurgeon.surgeon$dispatch("1721714159", new Object[]{this});
            return;
        }
        e0<Map<String, String>> e0Var = this.d;
        if (e0Var.d() != null) {
            e0Var.m(e0Var.d());
        }
    }
}
