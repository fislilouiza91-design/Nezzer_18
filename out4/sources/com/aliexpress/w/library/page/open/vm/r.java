package com.aliexpress.w.library.page.open.vm;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.d0;
import androidx.lifecycle.e0;
import androidx.lifecycle.u0;
import androidx.lifecycle.v0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.w.library.page.open.bean.OpenWalletData;
import com.aliexpress.w.library.page.open.rep.OpenWalletValuePageRepository;
import java.util.Map;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class r extends v0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final OpenWalletValuePageRepository a;

    @NotNull
    public final e0<Map<String, String>> b;

    @NotNull
    public final d0 c;

    public r(@NotNull OpenWalletValuePageRepository openWalletValuePageRepository) {
        this.a = openWalletValuePageRepository;
        e0<Map<String, String>> e0Var = new e0<>();
        this.b = e0Var;
        this.c = u0.c(e0Var, new h1.a() { // from class: com.aliexpress.w.library.page.open.vm.q
            public final Object apply(Object obj) {
                return r.N0(this.a, (Map) obj);
            }
        });
    }

    public static LiveData N0(r rVar, Map map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "603194233")) {
            return (LiveData) iSurgeon.surgeon$dispatch("603194233", new Object[]{rVar, map});
        }
        kotlin.jvm.internal.i.f(rVar, "this$0");
        kotlin.jvm.internal.i.e(map, "it");
        return rVar.a.b(map);
    }

    @NotNull
    public final e0<Map<String, String>> O0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1719922847") ? (e0) iSurgeon.surgeon$dispatch("-1719922847", new Object[]{this}) : this.b;
    }

    @NotNull
    public final LiveData<com.alibaba.arch.i<OpenWalletData>> P0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "180309192") ? (LiveData) iSurgeon.surgeon$dispatch("180309192", new Object[]{this}) : this.c;
    }
}
