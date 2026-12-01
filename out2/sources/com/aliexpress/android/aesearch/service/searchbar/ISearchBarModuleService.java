package com.aliexpress.android.aesearch.service.searchbar;

import android.content.Context;
import com.alibaba.droid.ripper.c;
import kotlin.Metadata;
import mz.a;
import mz.b;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bH&¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/aliexpress/android/aesearch/service/searchbar/ISearchBarModuleService;", "Lcom/alibaba/droid/ripper/c;", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/aliexpress/android/aesearch/service/searchbar/SearchBarOptions;", "options", "Lmz/b;", "hostCallback", "Lmz/a;", "createSearchBar", "(Landroid/content/Context;Lcom/aliexpress/android/aesearch/service/searchbar/SearchBarOptions;Lmz/b;)Lmz/a;", "harness-ae-search-service_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public abstract class ISearchBarModuleService extends c {
    public static /* synthetic */ a createSearchBar$default(ISearchBarModuleService iSearchBarModuleService, Context context, SearchBarOptions searchBarOptions, b bVar, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createSearchBar");
        }
        if ((i & 4) != 0) {
            bVar = null;
        }
        return iSearchBarModuleService.createSearchBar(context, searchBarOptions, bVar);
    }

    @NotNull
    public abstract a createSearchBar(@NotNull Context context, @NotNull SearchBarOptions options, @Nullable b hostCallback);
}
