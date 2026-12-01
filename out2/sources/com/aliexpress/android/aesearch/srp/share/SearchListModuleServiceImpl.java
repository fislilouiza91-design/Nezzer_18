package com.aliexpress.android.aesearch.srp.share;

import android.app.Application;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.adc.manifest.ManifestProperty;
import com.aliexpress.android.aesearch.service.searchlist.ISearchListModuleService;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.framework.base.AEBasicFragment;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.i0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J#\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/aliexpress/android/aesearch/srp/share/SearchListModuleServiceImpl;", "Lcom/aliexpress/android/aesearch/service/searchlist/ISearchListModuleService;", "<init>", "()V", "Landroid/app/Application;", "application", "Lkotlin/l;", "init", "(Landroid/app/Application;)V", "Lcom/aliexpress/framework/base/AEBasicFragment;", "fragment", "Lnz/b;", ManifestProperty.FetchType.CONFIG, "Lnz/c;", "hostCallback", "Lnz/a;", "createBridge", "(Lcom/aliexpress/framework/base/AEBasicFragment;Lnz/b;Lnz/c;)Lnz/a;", InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING, "buildInitialRequestParams", "(Lnz/b;)Ljava/util/Map;", "harness-ae-search_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class SearchListModuleServiceImpl extends ISearchListModuleService {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // com.aliexpress.android.aesearch.service.searchlist.ISearchListModuleService
    @NotNull
    public Map<String, String> buildInitialRequestParams(@NotNull nz.b config) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "561328745")) {
            return (Map) iSurgeon.surgeon$dispatch("561328745", new Object[]{this, config});
        }
        kotlin.jvm.internal.i.f(config, ManifestProperty.FetchType.CONFIG);
        return new b20.b(null).a(config, 1, i0.e(), i0.e());
    }

    @Override // com.aliexpress.android.aesearch.service.searchlist.ISearchListModuleService
    @NotNull
    public nz.a createBridge(@NotNull AEBasicFragment fragment, @NotNull nz.b config, @NotNull nz.c hostCallback) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1629271077")) {
            return (nz.a) iSurgeon.surgeon$dispatch("1629271077", new Object[]{this, fragment, config, hostCallback});
        }
        kotlin.jvm.internal.i.f(fragment, "fragment");
        kotlin.jvm.internal.i.f(config, ManifestProperty.FetchType.CONFIG);
        kotlin.jvm.internal.i.f(hostCallback, "hostCallback");
        return new SearchListCoordinator(fragment, config, hostCallback);
    }

    public void init(@NotNull Application application) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-219475154")) {
            iSurgeon.surgeon$dispatch("-219475154", new Object[]{this, application});
        } else {
            kotlin.jvm.internal.i.f(application, "application");
        }
    }
}
