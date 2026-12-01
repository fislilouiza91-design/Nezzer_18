package com.aliexpress.w.library.page.open.vm;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.d0;
import androidx.lifecycle.e0;
import androidx.lifecycle.u0;
import androidx.lifecycle.v0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.w.library.page.open.bean.OpenWalletData;
import com.aliexpress.w.library.page.open.rep.OpenWalletCPFRepository;
import java.util.Map;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class l extends v0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final OpenWalletCPFRepository a;

    @NotNull
    public final e0<Map<String, String>> b;

    @NotNull
    public final d0 c;

    public l(@NotNull OpenWalletCPFRepository openWalletCPFRepository) {
        this.a = openWalletCPFRepository;
        e0<Map<String, String>> e0Var = new e0<>();
        this.b = e0Var;
        this.c = u0.c(e0Var, new h1.a() { // from class: com.aliexpress.w.library.page.open.vm.k
            public final Object apply(Object obj) {
                return l.N0(this.a, (Map) obj);
            }
        });
    }

    public static LiveData N0(l lVar, Map map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "174962101")) {
            return (LiveData) iSurgeon.surgeon$dispatch("174962101", new Object[]{lVar, map});
        }
        kotlin.jvm.internal.i.f(lVar, "this$0");
        kotlin.jvm.internal.i.e(map, "it");
        return lVar.a.b(map);
    }

    @NotNull
    public final e0<Map<String, String>> O0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1736353734") ? (e0) iSurgeon.surgeon$dispatch("1736353734", new Object[]{this}) : this.b;
    }

    @NotNull
    public final LiveData<com.alibaba.arch.i<OpenWalletData>> P0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1786407997") ? (LiveData) iSurgeon.surgeon$dispatch("-1786407997", new Object[]{this}) : this.c;
    }
}
