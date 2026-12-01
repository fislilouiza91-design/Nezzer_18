package com.aliexpress.w.library.page.open.vm;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.d0;
import androidx.lifecycle.e0;
import androidx.lifecycle.u0;
import androidx.lifecycle.v0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.w.library.page.open.bean.OpenWalletData;
import com.aliexpress.w.library.page.open.rep.OpenWalletBindPhoneRepository;
import java.util.Map;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class j extends v0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final OpenWalletBindPhoneRepository a;

    @NotNull
    public final e0<Map<String, String>> b;

    @NotNull
    public final d0 c;

    public j(@NotNull OpenWalletBindPhoneRepository openWalletBindPhoneRepository) {
        this.a = openWalletBindPhoneRepository;
        e0<Map<String, String>> e0Var = new e0<>();
        this.b = e0Var;
        this.c = u0.c(e0Var, new h1.a() { // from class: com.aliexpress.w.library.page.open.vm.i
            public final Object apply(Object obj) {
                return j.N0(this.a, (Map) obj);
            }
        });
    }

    public static LiveData N0(j jVar, Map map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-249317816")) {
            return (LiveData) iSurgeon.surgeon$dispatch("-249317816", new Object[]{jVar, map});
        }
        kotlin.jvm.internal.i.f(jVar, "this$0");
        kotlin.jvm.internal.i.e(map, "it");
        return jVar.a.b(map);
    }

    @NotNull
    public final LiveData<com.alibaba.arch.i<OpenWalletData>> O0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1495059974") ? (LiveData) iSurgeon.surgeon$dispatch("1495059974", new Object[]{this}) : this.c;
    }

    @NotNull
    public final e0<Map<String, String>> P0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-210308794") ? (e0) iSurgeon.surgeon$dispatch("-210308794", new Object[]{this}) : this.b;
    }
}
