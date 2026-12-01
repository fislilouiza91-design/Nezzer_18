package com.aliexpress.android.aesearch.srp.module.searchbar;

import android.app.Activity;
import android.content.Context;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c implements b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ j00.d a;
    public final /* synthetic */ SearchBarModule b;

    public c(j00.d dVar, SearchBarModule searchBarModule) {
        this.a = dVar;
        this.b = searchBarModule;
    }

    @Override // com.aliexpress.android.aesearch.srp.module.searchbar.b
    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "359502946")) {
            iSurgeon.surgeon$dispatch("359502946", new Object[]{this});
            return;
        }
        Context context = this.a.d().getContext();
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity != null) {
            activity.finish();
        }
    }

    @Override // com.aliexpress.android.aesearch.srp.module.searchbar.b
    public final void b(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1394914026")) {
            iSurgeon.surgeon$dispatch("1394914026", new Object[]{this, str});
            return;
        }
        i.f(str, "osf");
        Context context = this.a.d().getContext();
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity == null) {
            return;
        }
        ke.i.F("ProductList", "PhotoSearchClk", SearchBarModule.k.a(str, false));
        SearchBarModule searchBarModule = this.b;
        f fVar = searchBarModule.f;
        if (fVar == null) {
            i.o("viewModel");
            throw null;
        }
        fVar.U0();
        SearchBarModule.s(searchBarModule, activity, str);
    }

    @Override // com.aliexpress.android.aesearch.srp.module.searchbar.b
    public final void d(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1499766031")) {
            iSurgeon.surgeon$dispatch("1499766031", new Object[]{this, str});
            return;
        }
        i.f(str, "currentQuery");
        Context context = this.a.d().getContext();
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity == null || activity.isFinishing()) {
            return;
        }
        SearchBarModule searchBarModule = this.b;
        ke.i.F("Page_ProductList", "Search_Bar_Click", SearchBarModule.k.a(searchBarModule.g.get("osf"), true));
        SearchBarModule.t(searchBarModule, activity, str);
    }
}
