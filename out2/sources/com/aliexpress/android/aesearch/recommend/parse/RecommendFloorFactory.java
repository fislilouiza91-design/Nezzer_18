package com.aliexpress.android.aesearch.recommend.parse;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.recommend.module.pager.d;
import com.aliexpress.android.aesearch.recommend.module.tabbar.h;
import kotlin.Pair;
import kotlin.collections.i0;
import kv1.a;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class RecommendFloorFactory {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final RecommendFloorFactory a = new RecommendFloorFactory();

    @NotNull
    public static final Object b = i0.i(new Pair[]{new Pair("more_to_love_tab", new a<wx.a>() { // from class: com.aliexpress.android.aesearch.recommend.parse.RecommendFloorFactory$creators$1
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final wx.a invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1134203268") ? (wx.a) iSurgeon.surgeon$dispatch("1134203268", new Object[]{this}) : new h();
        }
    }), new Pair("more_to_love_product_list", new a<wx.a>() { // from class: com.aliexpress.android.aesearch.recommend.parse.RecommendFloorFactory$creators$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final wx.a invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "605284229") ? (wx.a) iSurgeon.surgeon$dispatch("605284229", new Object[]{this}) : new d();
        }
    })});

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.Map] */
    @Nullable
    public final wx.a a(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1475418120")) {
            return (wx.a) iSurgeon.surgeon$dispatch("-1475418120", new Object[]{this, str});
        }
        a aVar = (a) b.get(str);
        if (aVar != null) {
            return (wx.a) aVar.invoke();
        }
        return null;
    }
}
