package com.aliexpress.android.aehome.modules.searchBar;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import vw.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final c a = new c();

    public final void a(@NotNull gw.b.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1495412888")) {
            iSurgeon.surgeon$dispatch("1495412888", new Object[]{this, aVar});
            return;
        }
        i.f(aVar, "event");
        e eVar = e.a;
        if (eVar.f()) {
            String str = "[SearchBar.UTReplay] exposure (stub) id=" + aVar.c() + " arg1=" + aVar.a() + " args=" + aVar.b();
            StringBuilder sb = new StringBuilder("HomeFlowLog_New: ");
            sb.append("[SearchBar.UTReplay] exposure (stub) id=" + aVar.c() + " arg1=" + aVar.a() + " args=" + aVar.b());
            System.out.println((Object) sb.toString());
            if (eVar.g()) {
                eVar.a().add(str);
            }
        }
    }
}
