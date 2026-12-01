package com.aliexpress.android.aesearch.common.searchbar.service;

import android.app.Application;
import android.content.Context;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.service.searchbar.ISearchBarModuleService;
import com.aliexpress.android.aesearch.service.searchbar.SearchBarOptions;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ)\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/aliexpress/android/aesearch/common/searchbar/service/SearchBarModuleServiceImpl;", "Lcom/aliexpress/android/aesearch/service/searchbar/ISearchBarModuleService;", "<init>", "()V", "Landroid/app/Application;", "application", "Lkotlin/l;", "init", "(Landroid/app/Application;)V", "Landroid/content/Context;", "context", "Lcom/aliexpress/android/aesearch/service/searchbar/SearchBarOptions;", "options", "Lmz/b;", "hostCallback", "Lmz/a;", "createSearchBar", "(Landroid/content/Context;Lcom/aliexpress/android/aesearch/service/searchbar/SearchBarOptions;Lmz/b;)Lmz/a;", "harness-ae-search-common_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class SearchBarModuleServiceImpl extends ISearchBarModuleService {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // com.aliexpress.android.aesearch.service.searchbar.ISearchBarModuleService
    @NotNull
    public mz.a createSearchBar(@NotNull Context context, @NotNull SearchBarOptions options, @Nullable mz.b hostCallback) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1445228957")) {
            return (mz.a) iSurgeon.surgeon$dispatch("-1445228957", new Object[]{this, context, options, hostCallback});
        }
        i.f(context, "context");
        i.f(options, "options");
        return new SearchBarViewImpl(context, options, hostCallback);
    }

    public void init(@NotNull Application application) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "46739540")) {
            iSurgeon.surgeon$dispatch("46739540", new Object[]{this, application});
        } else {
            i.f(application, "application");
        }
    }
}
