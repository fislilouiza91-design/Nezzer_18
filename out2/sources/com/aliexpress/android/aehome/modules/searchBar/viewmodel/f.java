package com.aliexpress.android.aehome.modules.searchBar.viewmodel;

import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aehome.modules.searchBar.types.RefreshReason;
import java.util.Map;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final hw.c a;

    @NotNull
    public final com.aliexpress.android.aehome.modules.searchBar.ui.c b;

    @NotNull
    public final g c;

    @NotNull
    public final a d;

    @NotNull
    public final e e;

    @NotNull
    public final c f;

    @NotNull
    public final AHETemplateItem g;

    @Nullable
    public volatile RefreshReason h;

    public f(@NotNull hw.c cVar, @NotNull com.aliexpress.android.aehome.modules.searchBar.ui.c cVar2, @NotNull g gVar, @NotNull a aVar, @NotNull e eVar, @NotNull c cVar3, @NotNull AHETemplateItem aHETemplateItem) {
        i.f(aHETemplateItem, "defaultTemplate");
        this.a = cVar;
        this.b = cVar2;
        this.c = gVar;
        this.d = aVar;
        this.e = eVar;
        this.f = cVar3;
        this.g = aHETemplateItem;
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1421590155")) {
            iSurgeon.surgeon$dispatch("-1421590155", new Object[]{this});
        } else {
            this.b.c();
        }
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1459665959")) {
            iSurgeon.surgeon$dispatch("-1459665959", new Object[]{this});
            return;
        }
        RefreshReason refreshReason = this.h;
        if (refreshReason == null) {
            return;
        }
        this.h = null;
        d(refreshReason);
    }

    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "31354320")) {
            iSurgeon.surgeon$dispatch("31354320", new Object[]{this});
        } else {
            this.b.b();
        }
    }

    public final void d(@NotNull RefreshReason refreshReason) {
        AHETemplateItem aHETemplateItemI;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-515394329")) {
            iSurgeon.surgeon$dispatch("-515394329", new Object[]{this, refreshReason});
            return;
        }
        i.f(refreshReason, "reason");
        iw.c cVarH = this.a.h();
        if (cVarH == null || (aHETemplateItemI = cVarH.i()) == null) {
            aHETemplateItemI = this.g;
        }
        String str = aHETemplateItemI.templateUrl;
        AHETemplateItem aHETemplateItemE = this.b.e(aHETemplateItemI);
        if (aHETemplateItemE == null) {
            this.h = refreshReason;
            this.b.d(aHETemplateItemI);
            this.f.a("searchbar_templateNotReady");
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1876482175")) {
            iSurgeon2.surgeon$dispatch("1876482175", new Object[]{this, refreshReason, aHETemplateItemE, str});
            return;
        }
        Map<String, ? extends Object> mapB = this.a.b(refreshReason);
        c cVar = this.f;
        cVar.a("searchbar_renderStart");
        try {
            this.b.g(aHETemplateItemE, mapB);
            cVar.a("searchbar_renderSuccess");
            this.c.a();
            this.e.a();
        } catch (Throwable th) {
            cVar.a("searchbar_renderError");
            this.d.a(th);
        }
    }
}
