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

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final hw.c f17881a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final com.aliexpress.android.aehome.modules.searchBar.ui.c f17882b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final g f17883c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final a f17884d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final e f17885e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final c f17886f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final AHETemplateItem f17887g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    public volatile RefreshReason f17888h;

    public f(@NotNull hw.c cVar, @NotNull com.aliexpress.android.aehome.modules.searchBar.ui.c cVar2, @NotNull g gVar, @NotNull a aVar, @NotNull e eVar, @NotNull c cVar3, @NotNull AHETemplateItem defaultTemplate) {
        i.f(defaultTemplate, "defaultTemplate");
        this.f17881a = cVar;
        this.f17882b = cVar2;
        this.f17883c = gVar;
        this.f17884d = aVar;
        this.f17885e = eVar;
        this.f17886f = cVar3;
        this.f17887g = defaultTemplate;
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1421590155")) {
            iSurgeon.surgeon$dispatch("-1421590155", new Object[]{this});
        } else {
            this.f17882b.c();
        }
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1459665959")) {
            iSurgeon.surgeon$dispatch("-1459665959", new Object[]{this});
            return;
        }
        RefreshReason refreshReason = this.f17888h;
        if (refreshReason == null) {
            return;
        }
        this.f17888h = null;
        d(refreshReason);
    }

    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "31354320")) {
            iSurgeon.surgeon$dispatch("31354320", new Object[]{this});
        } else {
            this.f17882b.b();
        }
    }

    public final void d(@NotNull RefreshReason reason) {
        AHETemplateItem aHETemplateItemI;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-515394329")) {
            iSurgeon.surgeon$dispatch("-515394329", new Object[]{this, reason});
            return;
        }
        i.f(reason, "reason");
        iw.c cVarH = this.f17881a.h();
        if (cVarH == null || (aHETemplateItemI = cVarH.i()) == null) {
            aHETemplateItemI = this.f17887g;
        }
        String str = aHETemplateItemI.templateUrl;
        AHETemplateItem aHETemplateItemE = this.f17882b.e(aHETemplateItemI);
        if (aHETemplateItemE == null) {
            this.f17888h = reason;
            this.f17882b.d(aHETemplateItemI);
            this.f17886f.a("searchbar_templateNotReady");
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1876482175")) {
            iSurgeon2.surgeon$dispatch("1876482175", new Object[]{this, reason, aHETemplateItemE, str});
            return;
        }
        Map<String, ? extends Object> mapB = this.f17881a.b(reason);
        c cVar = this.f17886f;
        cVar.a("searchbar_renderStart");
        try {
            this.f17882b.g(aHETemplateItemE, mapB);
            cVar.a("searchbar_renderSuccess");
            this.f17883c.a();
            this.f17885e.a();
        } catch (Throwable th2) {
            cVar.a("searchbar_renderError");
            this.f17884d.a(th2);
        }
    }
}
