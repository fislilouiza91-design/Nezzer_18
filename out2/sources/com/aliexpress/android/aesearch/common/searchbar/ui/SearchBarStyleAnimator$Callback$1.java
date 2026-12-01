package com.aliexpress.android.aesearch.common.searchbar.ui;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.common.searchbar.types.SearchBoxStyle;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.i;
import kv1.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/aliexpress/android/aesearch/common/searchbar/types/SearchBoxStyle;", "it", "Lkotlin/l;", "invoke", "(Lcom/aliexpress/android/aesearch/common/searchbar/types/SearchBoxStyle;)V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
public final class SearchBarStyleAnimator$Callback$1 extends Lambda implements l<SearchBoxStyle, kotlin.l> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final SearchBarStyleAnimator$Callback$1 INSTANCE = new SearchBarStyleAnimator$Callback$1();

    public SearchBarStyleAnimator$Callback$1() {
        super(1);
    }

    public final void invoke(@NotNull SearchBoxStyle searchBoxStyle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1275389570")) {
            iSurgeon.surgeon$dispatch("-1275389570", new Object[]{this, searchBoxStyle});
        } else {
            i.f(searchBoxStyle, "it");
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((SearchBoxStyle) obj);
        return kotlin.l.a;
    }
}
