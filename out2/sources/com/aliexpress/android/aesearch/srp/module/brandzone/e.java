package com.aliexpress.android.aesearch.srp.module.brandzone;

import androidx.lifecycle.e0;
import androidx.lifecycle.v0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/aliexpress/android/aesearch/srp/module/brandzone/e;", "Landroidx/lifecycle/v0;", "harness-ae-search_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class e extends v0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final l00.a a;

    @NotNull
    public final e0<d> b;

    public e() {
        this(0);
    }

    @NotNull
    public final e0<d> N0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "827801882") ? (e0) iSurgeon.surgeon$dispatch("827801882", new Object[]{this}) : this.b;
    }

    public final void O0(@Nullable k00.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-212203182")) {
            iSurgeon.surgeon$dispatch("-212203182", new Object[]{this, aVar});
            return;
        }
        boolean zD = this.a.d(aVar);
        String str = InitSecurityBridge.BLANK_STRING;
        if (zD) {
            String strA = aVar != null ? aVar.a() : null;
            if (strA != null) {
                str = strA;
            }
        }
        d dVar = new d(zD, str);
        e0<d> e0Var = this.b;
        if (i.a(e0Var.d(), dVar)) {
            return;
        }
        e0Var.m(dVar);
    }

    public e(int i) {
        this.a = new l00.a();
        this.b = new e0<>();
    }
}
