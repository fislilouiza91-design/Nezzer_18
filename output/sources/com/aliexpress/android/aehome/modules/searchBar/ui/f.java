package com.aliexpress.android.aehome.modules.searchBar.ui;

import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class f {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @JvmField
    @NotNull
    public static final AHETemplateItem f17862c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final e f17863a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final com.aliexpress.android.aehome.modules.searchBar.viewmodel.b f17864b;

    static {
        AHETemplateItem aHETemplateItem = new AHETemplateItem();
        aHETemplateItem.name = "ae_home_searchbar_v4_us";
        aHETemplateItem.version = 11510L;
        aHETemplateItem.templateUrl = "https://assets.aliexpress-media.com/g/code/npm/@ali/ahe-card-ae_home_searchbar_v4_us/1.15.1/ahe.ae_home_searchbar_v4_us.11501.zip";
        f17862c = aHETemplateItem;
    }

    public f(@NotNull hw.c cVar, @NotNull com.aliexpress.android.aehome.modules.searchBar.viewmodel.d dVar, @NotNull e eVar, @NotNull com.aliexpress.android.aehome.modules.searchBar.viewmodel.b bVar) {
        this.f17863a = eVar;
        this.f17864b = bVar;
    }

    public final void a(@NotNull Throwable th2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1335448556")) {
            iSurgeon.surgeon$dispatch("1335448556", new Object[]{this, th2});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-806418326")) {
            iSurgeon2.surgeon$dispatch("-806418326", new Object[]{this});
        } else {
            this.f17864b.a();
            this.f17863a.a();
        }
    }
}
