package com.aliexpress.android.aesearch.srp.parse;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.srp.module.appbar.aifilter.e;
import com.aliexpress.android.aesearch.srp.module.appbar.categoryfilter.d;
import com.aliexpress.android.aesearch.srp.module.appbar.filter.g;
import com.aliexpress.android.aesearch.srp.module.appbar.smartnav.c;
import com.aliexpress.android.aesearch.srp.module.feedback.j;
import kotlin.Pair;
import kotlin.collections.i0;
import kotlin.jvm.internal.i;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import t00.a;
import wx.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class FloorViewModelFactory {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final FloorViewModelFactory a = new FloorViewModelFactory();

    @NotNull
    public static final Object b = i0.i(new Pair[]{new Pair("searchTips", new l<JSONObject, b>() { // from class: com.aliexpress.android.aesearch.srp.parse.FloorViewModelFactory$creators$1
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final b invoke(@NotNull JSONObject jSONObject) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1494547533")) {
                return (b) iSurgeon.surgeon$dispatch("-1494547533", new Object[]{this, jSONObject});
            }
            i.f(jSONObject, "<anonymous parameter 0>");
            return new com.aliexpress.android.aesearch.srp.module.appbar.suggestbar.b();
        }
    }), new Pair("direct", new l<JSONObject, b>() { // from class: com.aliexpress.android.aesearch.srp.parse.FloorViewModelFactory$creators$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final b invoke(@NotNull JSONObject jSONObject) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-417994124")) {
                return (b) iSurgeon.surgeon$dispatch("-417994124", new Object[]{this, jSONObject});
            }
            i.f(jSONObject, "<anonymous parameter 0>");
            return new a();
        }
    }), new Pair("searchRapidFilters", new l<JSONObject, b>() { // from class: com.aliexpress.android.aesearch.srp.parse.FloorViewModelFactory$creators$3
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final b invoke(@NotNull JSONObject jSONObject) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "658559285")) {
                return (b) iSurgeon.surgeon$dispatch("658559285", new Object[]{this, jSONObject});
            }
            i.f(jSONObject, "<anonymous parameter 0>");
            return new g();
        }
    }), new Pair("deepInsight", new l<JSONObject, b>() { // from class: com.aliexpress.android.aesearch.srp.parse.FloorViewModelFactory$creators$4
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final b invoke(@NotNull JSONObject jSONObject) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1735112694")) {
                return (b) iSurgeon.surgeon$dispatch("1735112694", new Object[]{this, jSONObject});
            }
            i.f(jSONObject, "<anonymous parameter 0>");
            return new e();
        }
    }), new Pair("sortBar", new l<JSONObject, b>() { // from class: com.aliexpress.android.aesearch.srp.parse.FloorViewModelFactory$creators$5
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final b invoke(@NotNull JSONObject jSONObject) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1483301193")) {
                return (b) iSurgeon.surgeon$dispatch("-1483301193", new Object[]{this, jSONObject});
            }
            i.f(jSONObject, "<anonymous parameter 0>");
            return new com.aliexpress.android.aesearch.srp.module.appbar.sortbar.b();
        }
    }), new Pair("bigSaleBanner", new l<JSONObject, b>() { // from class: com.aliexpress.android.aesearch.srp.parse.FloorViewModelFactory$creators$6
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final b invoke(@NotNull JSONObject jSONObject) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-406747784")) {
                return (b) iSurgeon.surgeon$dispatch("-406747784", new Object[]{this, jSONObject});
            }
            i.f(jSONObject, "<anonymous parameter 0>");
            return new com.aliexpress.android.aesearch.srp.module.appbar.banner.a();
        }
    }), new Pair("userFeedBack", new l<JSONObject, b>() { // from class: com.aliexpress.android.aesearch.srp.parse.FloorViewModelFactory$creators$7
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final b invoke(@NotNull JSONObject jSONObject) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "669805625")) {
                return (b) iSurgeon.surgeon$dispatch("669805625", new Object[]{this, jSONObject});
            }
            i.f(jSONObject, "<anonymous parameter 0>");
            return new j();
        }
    }), new Pair("searchPopup", new l<JSONObject, b>() { // from class: com.aliexpress.android.aesearch.srp.parse.FloorViewModelFactory$creators$8
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final b invoke(@NotNull JSONObject jSONObject) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1746359034")) {
                return (b) iSurgeon.surgeon$dispatch("1746359034", new Object[]{this, jSONObject});
            }
            i.f(jSONObject, "<anonymous parameter 0>");
            return new p00.e();
        }
    }), new Pair("popx", new l<JSONObject, b>() { // from class: com.aliexpress.android.aesearch.srp.parse.FloorViewModelFactory$creators$9
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final b invoke(@NotNull JSONObject jSONObject) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1472054853")) {
                return (b) iSurgeon.surgeon$dispatch("-1472054853", new Object[]{this, jSONObject});
            }
            i.f(jSONObject, "<anonymous parameter 0>");
            return new com.aliexpress.android.aesearch.srp.module.popx.a();
        }
    }), new Pair("fastCategory", new l<JSONObject, b>() { // from class: com.aliexpress.android.aesearch.srp.parse.FloorViewModelFactory$creators$10
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final b invoke(@NotNull JSONObject jSONObject) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "800318463")) {
                return (b) iSurgeon.surgeon$dispatch("800318463", new Object[]{this, jSONObject});
            }
            i.f(jSONObject, "<anonymous parameter 0>");
            return new d();
        }
    }), new Pair("smartNav", new l<JSONObject, b>() { // from class: com.aliexpress.android.aesearch.srp.parse.FloorViewModelFactory$creators$11
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final b invoke(@NotNull JSONObject jSONObject) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1876871872")) {
                return (b) iSurgeon.surgeon$dispatch("1876871872", new Object[]{this, jSONObject});
            }
            i.f(jSONObject, "<anonymous parameter 0>");
            return new c();
        }
    }), new Pair("normalStoreChoice", new l<JSONObject, b>() { // from class: com.aliexpress.android.aesearch.srp.parse.FloorViewModelFactory$creators$12
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final b invoke(@NotNull JSONObject jSONObject) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1341542015")) {
                return (b) iSurgeon.surgeon$dispatch("-1341542015", new Object[]{this, jSONObject});
            }
            i.f(jSONObject, "<anonymous parameter 0>");
            return new k00.a();
        }
    })});

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.Map] */
    @Nullable
    public final wx.a a(@NotNull JSONObject jSONObject, @NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-877803801")) {
            return (wx.a) iSurgeon.surgeon$dispatch("-877803801", new Object[]{this, str, jSONObject});
        }
        l lVar = (l) b.get(str);
        b bVar = lVar != null ? (b) lVar.invoke(jSONObject) : null;
        if (bVar instanceof wx.a) {
            return (wx.a) bVar;
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, java.util.Map] */
    @Nullable
    public final b b(@NotNull JSONObject jSONObject, @NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-500727091")) {
            return (b) iSurgeon.surgeon$dispatch("-500727091", new Object[]{this, str, jSONObject});
        }
        i.f(str, "viewTypeId");
        l lVar = (l) b.get(str);
        if (lVar != null) {
            return (b) lVar.invoke(jSONObject);
        }
        return null;
    }
}
