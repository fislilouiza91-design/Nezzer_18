package com.aliexpress.w.library.page.open.vm;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.d0;
import androidx.lifecycle.e0;
import androidx.lifecycle.u0;
import androidx.lifecycle.v0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.w.library.page.open.bean.OpenWalletData;
import com.aliexpress.w.library.page.open.rep.OpenWalletResultRepository;
import java.util.Map;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class p extends v0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final OpenWalletResultRepository a;

    @NotNull
    public final e0<Map<String, String>> b;

    @NotNull
    public final d0 c;

    public p(@NotNull OpenWalletResultRepository openWalletResultRepository) {
        this.a = openWalletResultRepository;
        e0<Map<String, String>> e0Var = new e0<>();
        this.b = e0Var;
        this.c = u0.c(e0Var, new h1.a() { // from class: com.aliexpress.w.library.page.open.vm.o
            public final Object apply(Object obj) {
                return p.N0(this.a, (Map) obj);
            }
        });
    }

    public static LiveData N0(p pVar, Map map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1314210396")) {
            return (LiveData) iSurgeon.surgeon$dispatch("-1314210396", new Object[]{pVar, map});
        }
        kotlin.jvm.internal.i.f(pVar, "this$0");
        kotlin.jvm.internal.i.e(map, "it");
        return pVar.a.b(map);
    }

    @NotNull
    public final e0<Map<String, String>> O0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "180396441") ? (e0) iSurgeon.surgeon$dispatch("180396441", new Object[]{this}) : this.b;
    }

    @NotNull
    public final LiveData<com.alibaba.arch.i<OpenWalletData>> P0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2113694832") ? (LiveData) iSurgeon.surgeon$dispatch("-2113694832", new Object[]{this}) : this.c;
    }
}
