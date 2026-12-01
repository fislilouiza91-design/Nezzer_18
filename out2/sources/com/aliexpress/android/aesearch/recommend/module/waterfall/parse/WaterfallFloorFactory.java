package com.aliexpress.android.aesearch.recommend.module.waterfall.parse;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.recommend.module.waterfall.secondthemetabs.c;
import kotlin.Pair;
import kotlin.collections.i0;
import kotlin.jvm.internal.i;
import kotlin.text.t;
import kv1.a;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import wy.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class WaterfallFloorFactory {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final WaterfallFloorFactory a = new WaterfallFloorFactory();

    @NotNull
    public static final Object b = i0.i(new Pair[]{new Pair("sceondThemeTabs", new a<wx.a>() { // from class: com.aliexpress.android.aesearch.recommend.module.waterfall.parse.WaterfallFloorFactory$creators$1
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final wx.a invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1949792064") ? (wx.a) iSurgeon.surgeon$dispatch("-1949792064", new Object[]{this}) : new c();
        }
    }), new Pair("marketingFloorChoice", new a<wx.a>() { // from class: com.aliexpress.android.aesearch.recommend.module.waterfall.parse.WaterfallFloorFactory$creators$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final wx.a invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1816256193") ? (wx.a) iSurgeon.surgeon$dispatch("1816256193", new Object[]{this}) : new com.aliexpress.android.aesearch.recommend.module.marketingfloor.a();
        }
    })});

    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Object, java.util.Map] */
    @Nullable
    public final wx.a a(@Nullable JSONObject jSONObject, @NotNull String str) {
        wx.a aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1299091810")) {
            return (wx.a) iSurgeon.surgeon$dispatch("-1299091810", new Object[]{this, str, jSONObject});
        }
        i.f(str, "floorKey");
        a aVar2 = (a) b.get(str);
        if (aVar2 != null && (aVar = (wx.a) aVar2.invoke()) != null) {
            return aVar;
        }
        String string = jSONObject.getString("tItemType");
        if (string == null || string.length() == 0 || !t.t(string, "ahe_", false)) {
            return null;
        }
        return new b();
    }
}
