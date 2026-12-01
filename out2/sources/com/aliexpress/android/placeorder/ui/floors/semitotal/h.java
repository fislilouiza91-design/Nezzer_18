package com.aliexpress.android.placeorder.ui.floors.semitotal;

import android.content.Intent;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.android.placeorder.types.PageConfig;
import com.aliexpress.android.placeorder.types.half.SemiSummaryData;
import com.aliexpress.android.placeorder.types.half.SemiTotalFloorData;
import com.aliexpress.android.placeorder.types.ordertotal.ContentData;
import com.aliexpress.android.placeorder.types.ordertotal.CssStyle;
import com.aliexpress.android.placeorder.types.ordertotal.DialogData;
import com.aliexpress.android.placeorder.types.ordertotal.PriceItem;
import com.aliexpress.android.placeorder.types.ordertotal.TitleData;
import com.aliexpress.android.placeorder.types.ordertotal.UtParams;
import com.aliexpress.android.placeorder.usecase.floors.SemiTotalArrowMode;
import com.aliexpress.android.placeorder.usecase.floors.o;
import com.aliexpress.android.placeorder.usecase.floors.p;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.collections.EmptyList;
import kotlin.l;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class h extends com.aliexpress.android.placeorder.viewmodel.i {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final p d;

    @Nullable
    public final SemiTotalFloorData e;

    @Nullable
    public final JSONArray f;
    public boolean g;

    @Nullable
    public String h;

    @Nullable
    public Integer i;

    @Nullable
    public SemiSummaryData.SummaryLine j;

    @Nullable
    public com.aliexpress.android.placeorder.usecase.half.i k;
    public boolean l;

    public h(IGalaxyComponent iGalaxyComponent) {
        Object obj;
        String jSONString;
        Object obj2;
        JSONArray jSONArray;
        Object obj3;
        p pVar = new p();
        super(iGalaxyComponent);
        this.d = pVar;
        try {
            obj = Result.constructor-impl(getData().getFields());
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        JSONObject jSONObject = (JSONObject) (Result.isFailure-impl(obj) ? null : obj);
        if (jSONObject != null) {
            try {
                jSONString = jSONObject.toJSONString();
            } catch (Throwable th2) {
                obj2 = Result.constructor-impl(kotlin.g.a(th2));
            }
        } else {
            jSONString = null;
        }
        obj2 = Result.constructor-impl(jSONString == null ? null : (SemiTotalFloorData) JSON.parseObject(jSONString, SemiTotalFloorData.class));
        this.e = (SemiTotalFloorData) (Result.isFailure-impl(obj2) ? null : obj2);
        if (jSONObject != null) {
            try {
                jSONArray = jSONObject.getJSONArray("priceList");
            } catch (Throwable th3) {
                obj3 = Result.constructor-impl(kotlin.g.a(th3));
            }
        } else {
            jSONArray = null;
        }
        obj3 = Result.constructor-impl(jSONArray);
        this.f = (JSONArray) (Result.isFailure-impl(obj3) ? null : obj3);
    }

    @Override // com.aliexpress.android.placeorder.viewmodel.i, e80.b
    public final boolean G0(@NotNull e80.a aVar) {
        final SemiSummaryData.SummaryLine summaryLine;
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1939700850")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1939700850", new Object[]{this, aVar})).booleanValue();
        }
        kotlin.jvm.internal.i.f(aVar, "event");
        str = null;
        str = null;
        final String str = null;
        if (!(aVar instanceof e80.a.j)) {
            if (!(aVar instanceof e80.a.C0106a)) {
                return false;
            }
            e80.a.C0106a c0106a = (e80.a.C0106a) aVar;
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-358509512")) {
                return ((Boolean) iSurgeon2.surgeon$dispatch("-358509512", new Object[]{this, c0106a})).booleanValue();
            }
            if (c0106a.c() == -1) {
                int iB = c0106a.b();
                Integer num = this.i;
                if (num != null && iB == num.intValue() && (summaryLine = this.j) != null) {
                    Object objA = c0106a.a();
                    Intent intent = objA instanceof Intent ? (Intent) objA : null;
                    if (intent != null) {
                        JSONObject serializableExtra = intent.getSerializableExtra("floatFragJson");
                        JSONObject jSONObject = serializableExtra instanceof JSONObject ? serializableExtra : null;
                        if (jSONObject != null) {
                            this.i = null;
                            this.j = null;
                            SemiSummaryData.LineBlock lineBlock = summaryLine.content;
                            if (lineBlock != null) {
                                lineBlock.selectedPromotionInfo = jSONObject;
                            }
                            P0("summary.selected", new kv1.a<l>() { // from class: com.aliexpress.android.placeorder.ui.floors.semitotal.SemiOrderTotalViewModel$handleJumpResult$1
                                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                }

                                public /* bridge */ /* synthetic */ Object invoke() {
                                    m888invoke();
                                    return l.a;
                                }

                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                public final void m888invoke() {
                                    ISurgeon iSurgeon3 = $surgeonFlag;
                                    if (InstrumentAPI.support(iSurgeon3, "1663265962")) {
                                        iSurgeon3.surgeon$dispatch("1663265962", new Object[]{this});
                                    } else {
                                        this.this$0.getData().writeFields("summaryLine", JSON.toJSON(summaryLine));
                                    }
                                }
                            });
                            return true;
                        }
                    }
                }
            }
            return false;
        }
        e80.a.j jVar = (e80.a.j) aVar;
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-1866198741")) {
            return ((Boolean) iSurgeon3.surgeon$dispatch("-1866198741", new Object[]{this, jVar})).booleanValue();
        }
        Object objA2 = jVar.a();
        Map map = objA2 instanceof Map ? (Map) objA2 : null;
        String strC = jVar.c();
        int iHashCode = strC.hashCode();
        if (iHashCode != -1852742982) {
            if (iHashCode != -978566633) {
                if (iHashCode == -807570185 && strC.equals("tax_dialog_event")) {
                    Object objA3 = jVar.a();
                    ISurgeon iSurgeon4 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon4, "-334306018")) {
                        return ((Boolean) iSurgeon4.surgeon$dispatch("-334306018", new Object[]{this, objA3})).booleanValue();
                    }
                    Boolean bool = objA3 instanceof Boolean ? (Boolean) objA3 : null;
                    if (bool != null) {
                        d80.h hVarU0 = U0();
                        if (hVarU0 == null) {
                            return true;
                        }
                        hVarU0.f0(bool);
                        return true;
                    }
                }
            } else if (strC.equals("semiSummaryPromoApply")) {
                ISurgeon iSurgeon5 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon5, "339301998")) {
                    return ((Boolean) iSurgeon5.surgeon$dispatch("339301998", new Object[]{this, map})).booleanValue();
                }
                if (map != null && map.containsKey("promotionInfo")) {
                    Object obj = map.get("promotionInfo");
                    final String string2 = obj != null ? obj.toString() : null;
                    if (string2 == null) {
                        string2 = InitSecurityBridge.BLANK_STRING;
                    }
                    Object obj2 = map.get("actionType");
                    if (obj2 != null && (string = obj2.toString()) != null && !w.E(string)) {
                        str = string;
                    }
                    P0("summary.selected", new kv1.a<l>() { // from class: com.aliexpress.android.placeorder.ui.floors.semitotal.SemiOrderTotalViewModel$handlePromoApply$1
                        private static transient /* synthetic */ ISurgeon $surgeonFlag;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        public /* bridge */ /* synthetic */ Object invoke() {
                            m889invoke();
                            return l.a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m889invoke() {
                            ISurgeon iSurgeon6 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon6, "-1504738442")) {
                                iSurgeon6.surgeon$dispatch("-1504738442", new Object[]{this});
                                return;
                            }
                            this.this$0.getData().writeFields("promotionInfo", string2);
                            if (str != null) {
                                this.this$0.getData().writeFields("actionType", str);
                            }
                        }
                    });
                    return true;
                }
            }
        } else if (strC.equals("semiSummaryLineJump")) {
            ISurgeon iSurgeon6 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon6, "865751811")) {
                return ((Boolean) iSurgeon6.surgeon$dispatch("865751811", new Object[]{this, map})).booleanValue();
            }
            Object obj3 = map != null ? map.get("requestCode") : null;
            Integer num2 = obj3 instanceof Integer ? (Integer) obj3 : null;
            Object obj4 = map != null ? map.get("summaryLine") : null;
            SemiSummaryData.SummaryLine summaryLine2 = obj4 instanceof SemiSummaryData.SummaryLine ? (SemiSummaryData.SummaryLine) obj4 : null;
            if (num2 != null && summaryLine2 != null) {
                this.i = num2;
                this.j = summaryLine2;
                return true;
            }
        }
        return false;
    }

    @Override // com.aliexpress.android.placeorder.viewmodel.i
    public final void W0(@NotNull com.aliexpress.android.placeorder.viewmodel.g gVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-91199941")) {
            iSurgeon.surgeon$dispatch("-91199941", new Object[]{this, gVar});
            return;
        }
        DialogData dialogDataB = i.b(this);
        if (dialogDataB != null) {
            gVar.a().Z(dialogDataB);
        }
    }

    @Override // com.aliexpress.android.placeorder.viewmodel.i
    @NotNull
    public final d80.c Y0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1189006477") ? (d80.c) iSurgeon.surgeon$dispatch("1189006477", new Object[]{this}) : Z0(true);
    }

    @Override // com.aliexpress.android.placeorder.viewmodel.i
    @NotNull
    public final d80.c Z0(boolean z) {
        PageConfig pageConfigC;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-39417719")) {
            return (d80.c) iSurgeon.surgeon$dispatch("-39417719", new Object[]{this, Boolean.valueOf(z)});
        }
        com.aliexpress.android.placeorder.usecase.half.h hVar = com.aliexpress.android.placeorder.usecase.half.h.a;
        com.aliexpress.android.placeorder.viewmodel.g gVarT0 = T0();
        boolean zA = hVar.a((gVarT0 == null || (pageConfigC = gVarT0.c()) == null) ? null : pageConfigC.getNeedCheckUSTax());
        com.aliexpress.android.placeorder.usecase.half.i iVar = this.k;
        if (zA) {
            d80.h hVarU0 = U0();
            if (hVar.b(iVar, hVarU0 != null ? hVarU0.x() : null)) {
                if (z && iVar != null) {
                    i.e(this, iVar);
                }
                return new d80.c.a("SEMI_TAX_NOT_AGREE");
            }
        }
        return d80.c.b.a;
    }

    @NotNull
    public final SemiTotalArrowMode a1(@NotNull PriceItem priceItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-514898211") ? (SemiTotalArrowMode) iSurgeon.surgeon$dispatch("-514898211", new Object[]{this, priceItem}) : this.d.f(priceItem, i1());
    }

    @NotNull
    public final Map<String, String> b1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1524792024") ? (Map) iSurgeon.surgeon$dispatch("1524792024", new Object[]{this}) : this.d.a(n1());
    }

    @Nullable
    public final o c1(@NotNull PriceItem priceItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1626327830")) {
            return (o) iSurgeon.surgeon$dispatch("1626327830", new Object[]{this, priceItem});
        }
        ContentData contentData = priceItem.content;
        return this.d.g(contentData != null ? contentData.schema : null, contentData != null ? contentData.data : null);
    }

    @NotNull
    public final Map<String, String> d1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2013098035") ? (Map) iSurgeon.surgeon$dispatch("2013098035", new Object[]{this}) : this.d.b(n1());
    }

    @Nullable
    public final String e1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-567832853") ? (String) iSurgeon.surgeon$dispatch("-567832853", new Object[]{this}) : this.d.c(n1());
    }

    public final boolean f1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-799353956") ? ((Boolean) iSurgeon.surgeon$dispatch("-799353956", new Object[]{this})).booleanValue() : this.g;
    }

    @Nullable
    public final SemiTotalFloorData g1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "197452102") ? (SemiTotalFloorData) iSurgeon.surgeon$dispatch("197452102", new Object[]{this}) : this.e;
    }

    @Nullable
    public final String h1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-108974381") ? (String) iSurgeon.surgeon$dispatch("-108974381", new Object[]{this}) : this.h;
    }

    @NotNull
    public final List<PriceItem> i1() {
        List<PriceItem> priceList;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1786493039")) {
            return (List) iSurgeon.surgeon$dispatch("-1786493039", new Object[]{this});
        }
        SemiTotalFloorData semiTotalFloorData = this.e;
        return (semiTotalFloorData == null || (priceList = semiTotalFloorData.getPriceList()) == null) ? EmptyList.INSTANCE : priceList;
    }

    public final boolean j1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1048713864") ? ((Boolean) iSurgeon.surgeon$dispatch("-1048713864", new Object[]{this})).booleanValue() : this.l;
    }

    @NotNull
    public final p m1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1552982176") ? (p) iSurgeon.surgeon$dispatch("1552982176", new Object[]{this}) : this.d;
    }

    @Nullable
    public final UtParams n1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1979768495")) {
            return (UtParams) iSurgeon.surgeon$dispatch("1979768495", new Object[]{this});
        }
        SemiTotalFloorData semiTotalFloorData = this.e;
        if (semiTotalFloorData != null) {
            return semiTotalFloorData.getUtParams();
        }
        return null;
    }

    @Nullable
    public final String o1(@NotNull PriceItem priceItem) {
        Object obj;
        JSONArray jSONArray;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "544521910")) {
            return (String) iSurgeon.surgeon$dispatch("544521910", new Object[]{this, priceItem});
        }
        try {
            int iIndexOf = i1().indexOf(priceItem);
            obj = Result.constructor-impl((iIndexOf < 0 || (jSONArray = this.f) == null || (jSONObject = jSONArray.getJSONObject(iIndexOf)) == null || (jSONObject2 = jSONObject.getJSONObject("title")) == null) ? null : jSONObject2.getString("titlePrevious"));
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        return (String) (Result.isFailure-impl(obj) ? null : obj);
    }

    @NotNull
    public final CssStyle p1(@NotNull PriceItem priceItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1392235788")) {
            return (CssStyle) iSurgeon.surgeon$dispatch("1392235788", new Object[]{this, priceItem});
        }
        ContentData contentData = priceItem.content;
        return this.d.h(contentData != null ? contentData.style : null, priceItem.cssStyle);
    }

    @NotNull
    public final CssStyle q1(@NotNull PriceItem priceItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1844353387")) {
            return (CssStyle) iSurgeon.surgeon$dispatch("1844353387", new Object[]{this, priceItem});
        }
        TitleData titleData = priceItem.title;
        return this.d.h(titleData != null ? titleData.style : null, priceItem.cssStyle);
    }

    public final void r1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "59108168")) {
            iSurgeon.surgeon$dispatch("59108168", new Object[]{this, Boolean.TRUE});
        } else {
            this.g = true;
        }
    }

    public final void s1(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-152719253")) {
            iSurgeon.surgeon$dispatch("-152719253", new Object[]{this, str});
        } else {
            this.h = str;
        }
    }

    public final void t1(@Nullable com.aliexpress.android.placeorder.usecase.half.i iVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1391195080")) {
            iSurgeon.surgeon$dispatch("1391195080", new Object[]{this, iVar});
        } else {
            this.k = iVar;
        }
    }

    public final void u1() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1036827308")) {
            iSurgeon.surgeon$dispatch("-1036827308", new Object[]{this, Boolean.TRUE});
        } else {
            this.l = true;
        }
    }

    @Nullable
    public final o v1(@NotNull PriceItem priceItem) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1829421451")) {
            return (o) iSurgeon.surgeon$dispatch("-1829421451", new Object[]{this, priceItem});
        }
        TitleData titleData = priceItem.title;
        return this.d.g(titleData != null ? titleData.schema : null, titleData != null ? titleData.data : null);
    }
}
