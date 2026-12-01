package com.aliexpress.android.aehome.modules.searchBar;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import vw.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final c f17832a = new c();

    public final void a(@NotNull gw.b.a event) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1495412888")) {
            iSurgeon.surgeon$dispatch("1495412888", new Object[]{this, event});
            return;
        }
        i.f(event, "event");
        e eVar = e.f71779a;
        if (eVar.f()) {
            String str = "[SearchBar.UTReplay] exposure (stub) id=" + event.c() + " arg1=" + event.a() + " args=" + event.b();
            StringBuilder sb2 = new StringBuilder("HomeFlowLog_New: ");
            sb2.append("[SearchBar.UTReplay] exposure (stub) id=" + event.c() + " arg1=" + event.a() + " args=" + event.b());
            System.out.println((Object) sb2.toString());
            if (eVar.g()) {
                eVar.a().add(str);
            }
        }
    }
}
