package com.aliexpress.android.aehome.modules.searchBar.ui;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.placeorder.types.DialogData;
import kotlin.Pair;
import kotlin.collections.i0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final gw.a a;

    public e(@NotNull gw.a aVar) {
        this.a = aVar;
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1002451446")) {
            iSurgeon.surgeon$dispatch("1002451446", new Object[]{this, "homeSearch", "index", "aecmd://search/mainSearchDoorV2"});
            return;
        }
        this.a.a("searchbar_fallback", i0.i(new Pair[]{new Pair("from", "homeSearch"), new Pair("osf", "index"), new Pair(DialogData.ActionBtn.ACTION_URL, "aecmd://search/mainSearchDoorV2"), new Pair("impl", "stub")}));
        vw.e eVar = vw.e.a;
        if (eVar.f()) {
            System.out.println((Object) "HomeFlowLog_New: [SearchBar.NativeHost] installNativeBar (stub) from=homeSearch osf=index url=aecmd://search/mainSearchDoorV2");
            if (eVar.g()) {
                eVar.a().add("[SearchBar.NativeHost] installNativeBar (stub) from=homeSearch osf=index url=aecmd://search/mainSearchDoorV2");
            }
        }
    }
}
