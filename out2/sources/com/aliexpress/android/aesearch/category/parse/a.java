package com.aliexpress.android.aesearch.category.parse;

import ax.d;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.category.usecase.x0;
import com.aliexpress.android.globalhouyiadapter.service.IGlobalHouyiService;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import fx.c;
import fx.e;
import fx.f;
import fx.g;
import fx.h;
import hx.m;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.collections.d0;
import kotlin.collections.s;
import kotlin.jvm.internal.i;
import kotlin.ranges.IntRange;
import kotlin.text.t;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final C0040a h = new C0040a();

    @NotNull
    public final e a;

    @NotNull
    public final x0 b;

    @NotNull
    public final l<g, kotlin.l> c;

    @NotNull
    public final c d;

    @NotNull
    public final mx.c e;

    @NotNull
    public final l<String, kotlin.l> f;

    @Nullable
    public g g;

    /* JADX INFO: renamed from: com.aliexpress.android.aesearch.category.parse.a$a, reason: collision with other inner class name */
    public static final class C0040a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public static final e a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1387020257")) {
                return (e) iSurgeon.surgeon$dispatch("-1387020257", new Object[]{a.h});
            }
            e eVar = new e(null);
            eVar.a("dx_category_more", new kv1.a<wx.a>() { // from class: com.aliexpress.android.aesearch.category.parse.CategoryPageParseUseCase$Companion$defaultFactory$1$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @NotNull
                public final wx.a invoke() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    return InstrumentAPI.support(iSurgeon2, "-843803716") ? (wx.a) iSurgeon2.surgeon$dispatch("-843803716", new Object[]{this}) : new com.aliexpress.android.aesearch.category.module.content.floor.lv3.c(0);
                }
            });
            eVar.a("nt_category_filter_tab", new kv1.a<wx.a>() { // from class: com.aliexpress.android.aesearch.category.parse.CategoryPageParseUseCase$Companion$defaultFactory$1$2
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @NotNull
                public final wx.a invoke() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    return InstrumentAPI.support(iSurgeon2, "-1372722755") ? (wx.a) iSurgeon2.surgeon$dispatch("-1372722755", new Object[]{this}) : new com.aliexpress.android.aesearch.category.module.content.floor.filter.e(0);
                }
            });
            eVar.a("ahe_mods", new kv1.a<wx.a>() { // from class: com.aliexpress.android.aesearch.category.parse.CategoryPageParseUseCase$Companion$defaultFactory$1$3
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @NotNull
                public final wx.a invoke() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    return InstrumentAPI.support(iSurgeon2, "-1901641794") ? (wx.a) iSurgeon2.surgeon$dispatch("-1901641794", new Object[]{this}) : new d(0);
                }
            });
            return eVar;
        }
    }

    public a() {
        this(null, 63);
    }

    public static g h(a aVar, JSONObject jSONObject) {
        l<String, kotlin.l> lVar = aVar.f;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1800320494")) {
            return (g) iSurgeon.surgeon$dispatch("-1800320494", new Object[]{aVar, jSONObject, false, false, InitSecurityBridge.BLANK_STRING, InitSecurityBridge.BLANK_STRING});
        }
        g gVar = new g(32255, jSONObject);
        gVar.h();
        gVar.l();
        gVar.g(InitSecurityBridge.BLANK_STRING);
        gVar.n(InitSecurityBridge.BLANK_STRING);
        try {
            JSONObject jSONObjectF = aVar.f(jSONObject);
            if (jSONObjectF != null) {
                aVar.i(jSONObjectF, gVar);
            }
            gVar.i(aVar.b(jSONObject, jSONObjectF));
            h hVarD = gVar.d();
            if ((hVarD != null ? hVarD.a() : null) == CategoryParseErrorType.EMPTY_DATA) {
                lVar.invoke("响应为空");
            }
        } catch (Throwable th) {
            gVar.i(new h(CategoryParseErrorType.PARSE_ERROR, th.getMessage(), 4));
            lVar.invoke("解析异常");
        }
        gVar.q(aVar.g);
        aVar.g = gVar;
        aVar.c.invoke(gVar);
        return gVar;
    }

    public final void a(JSONObject jSONObject, g gVar, String str) {
        JSONArray jSONArray;
        fy.a aVarE;
        Map<String, AHETemplateItem> mapA;
        AHETemplateItem aHETemplateItem;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1362243394")) {
            iSurgeon.surgeon$dispatch("1362243394", new Object[]{this, str, jSONObject, gVar});
            return;
        }
        if (jSONObject == null || (jSONArray = jSONObject.getJSONArray("items")) == null || jSONArray.isEmpty()) {
            return;
        }
        if (jSONObject.getJSONObject(AHEWrapperView.TEMPLATE) == null && (aVarE = gVar.e()) != null && (mapA = aVarE.a()) != null && (aHETemplateItem = mapA.get("nt_category_filter_tab")) != null) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("name", aHETemplateItem.name);
            jSONObject2.put("templateUrl", aHETemplateItem.templateUrl);
            jSONObject2.put("version", Long.valueOf(aHETemplateItem.version));
            jSONObject.put(AHEWrapperView.TEMPLATE, jSONObject2);
        }
        wx.a aVarB = this.a.b("nt_category_filter_tab");
        aVarB.F0(gVar.e());
        aVarB.C(jSONObject);
        gVar.a(str, aVarB);
    }

    public final h b(JSONObject jSONObject, JSONObject jSONObject2) {
        String string;
        boolean zBooleanValue = true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "396619410")) {
            return (h) iSurgeon.surgeon$dispatch("396619410", new Object[]{this, jSONObject, jSONObject2, Boolean.FALSE});
        }
        if (jSONObject == null || jSONObject2 == null) {
            return new h(CategoryParseErrorType.EMPTY_DATA, null, 6);
        }
        if ("false".equalsIgnoreCase(jSONObject2.getString("success")) || !((string = jSONObject2.getString("requestErrorMsg")) == null || string.length() == 0)) {
            return new h(CategoryParseErrorType.NETWORK_ERROR, jSONObject2.getString("requestErrorMsg"), 4);
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "953332979")) {
            zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("953332979", new Object[]{this, jSONObject2})).booleanValue();
        } else {
            JSONObject jSONObject3 = jSONObject2.getJSONObject("mods");
            boolean z = (jSONObject3 == null || jSONObject3.isEmpty()) ? false : true;
            JSONArray jSONArray = jSONObject2.getJSONArray("modules");
            boolean z2 = (jSONArray == null || jSONArray.isEmpty()) ? false : true;
            if (!z && !z2 && !g(jSONObject2.getJSONObject("fountainTabs")) && !g(jSONObject2.getJSONObject("categoryFilterTabs"))) {
                zBooleanValue = false;
            }
        }
        if (zBooleanValue) {
            return null;
        }
        return new h(CategoryParseErrorType.EMPTY_DATA, null, 6);
    }

    public final void c(JSONArray jSONArray, String str, JSONObject jSONObject, g gVar) {
        JSONObject jSONObject2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "441010286")) {
            iSurgeon.surgeon$dispatch("441010286", new Object[]{this, jSONArray, str, jSONObject, gVar});
            return;
        }
        if (jSONArray == null || jSONArray.isEmpty()) {
            return;
        }
        int size = jSONArray.size();
        for (int i = 0; i < size; i++) {
            String string = jSONArray.getString(i);
            if (string != null && (jSONObject2 = jSONObject.getJSONObject(string)) != null) {
                try {
                    e(str, string, jSONObject2, gVar);
                    Result.constructor-impl(kotlin.l.a);
                } catch (Throwable th) {
                    Result.constructor-impl(kotlin.g.a(th));
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0068  */
    public final void d(JSONObject jSONObject, g gVar) {
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "605996057")) {
            iSurgeon.surgeon$dispatch("605996057", new Object[]{this, jSONObject, gVar});
            return;
        }
        String string = jSONObject.getString("type");
        String str2 = InitSecurityBridge.BLANK_STRING;
        if (string == null) {
            string = InitSecurityBridge.BLANK_STRING;
        }
        String string2 = jSONObject.getString("floorName");
        if (string2 == null) {
            string2 = InitSecurityBridge.BLANK_STRING;
        }
        JSONObject jSONObject2 = jSONObject.getJSONObject(AHEWrapperView.DATA);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1088899449")) {
            str = (String) iSurgeon2.surgeon$dispatch("1088899449", new Object[]{this, string, string2, jSONObject2});
        } else if (string.equals(IGlobalHouyiService.Constant.TYPE_AHE) && string2.equals("lv1BannerLaunch")) {
            str = "topStickyHeader";
        } else {
            if (string.equals(IGlobalHouyiService.Constant.TYPE_AHE)) {
                if ("true".equals(jSONObject2 != null ? jSONObject2.getString("isStickyTop") : null)) {
                    str = "topStickyHeader";
                } else {
                    str = "floor";
                }
            } else {
                str = (string.equals("native") && string2.equals("lv3Recommend")) ? "halfStickyHeader" : null;
            }
        }
        if (str == null) {
            return;
        }
        String string3 = jSONObject.getString("tItemType");
        if (string3 != null) {
            str2 = string3;
        }
        if (t.t(str2, "ahe_", false)) {
            str2 = "ahe_mods";
        }
        wx.a aVarB = this.a.b(str2);
        aVarB.F0(gVar.e());
        if (jSONObject2 != null) {
            jSONObject = jSONObject2;
        }
        aVarB.C(jSONObject);
        gVar.a(str, aVarB);
    }

    public final void e(String str, String str2, JSONObject jSONObject, g gVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "435308637")) {
            iSurgeon.surgeon$dispatch("435308637", new Object[]{this, str, str2, jSONObject, gVar});
            return;
        }
        int iHashCode = str2.hashCode();
        String str3 = InitSecurityBridge.BLANK_STRING;
        String str4 = "ahe_mods";
        e eVar = this.a;
        if (iHashCode != -1952351182) {
            if (iHashCode != -1241880847) {
                if (iHashCode == 1894836916 && str2.equals("categoryFilterTabs")) {
                    a(jSONObject.getJSONObject(AHEWrapperView.DATA), gVar, str);
                    return;
                }
            } else if (str2.equals("categoryLv3Recommend")) {
                wx.a aVarB = eVar.b("dx_category_more");
                aVarB.F0(gVar.e());
                JSONObject jSONObject2 = jSONObject.getJSONObject(AHEWrapperView.DATA);
                if (jSONObject2 != null) {
                    jSONObject = jSONObject2;
                }
                aVarB.C(jSONObject);
                gVar.a(str, aVarB);
                return;
            }
        } else if (str2.equals("ahe_mods")) {
            String string = jSONObject.getString("tItemType");
            if (string != null) {
                str3 = string;
            }
            j(jSONObject, gVar, str3);
            wx.a aVarB2 = eVar.b("ahe_mods");
            aVarB2.F0(gVar.e());
            aVarB2.C(jSONObject);
            gVar.a(str, aVarB2);
            return;
        }
        String string2 = jSONObject.getString("tItemType");
        if (string2 != null) {
            str3 = string2;
        }
        if (t.t(str3, "ahe_", false)) {
            j(jSONObject, gVar, str3);
        } else {
            str4 = str3;
        }
        wx.a aVarB3 = eVar.b(str4);
        aVarB3.F0(gVar.e());
        aVarB3.C(jSONObject);
        gVar.a(str, aVarB3);
    }

    public final JSONObject f(JSONObject jSONObject) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-632716435")) {
            return (JSONObject) iSurgeon.surgeon$dispatch("-632716435", new Object[]{this, jSONObject});
        }
        if (jSONObject == null) {
            return null;
        }
        Object obj2 = jSONObject.get(AHEWrapperView.DATA);
        if (obj2 instanceof JSONObject) {
            return (JSONObject) obj2;
        }
        if (!(obj2 instanceof String)) {
            return jSONObject;
        }
        try {
            obj = Result.constructor-impl(JSON.parseObject((String) obj2));
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        return (JSONObject) (Result.isFailure-impl(obj) ? null : obj);
    }

    public final boolean g(JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1728672222")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1728672222", new Object[]{this, jSONObject})).booleanValue();
        }
        JSONArray jSONArray = jSONObject != null ? jSONObject.getJSONArray("items") : null;
        return (jSONArray == null || jSONArray.isEmpty()) ? false : true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r12v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r12v5, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void i(JSONObject jSONObject, g gVar) {
        ?? A;
        JSONObject jSONObject2;
        JSONObject jSONObject3;
        JSONArray jSONArray;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "862277511")) {
            iSurgeon.surgeon$dispatch("862277511", new Object[]{this, jSONObject, gVar});
            return;
        }
        fx.a.b bVarA = fx.a.a.a(jSONObject.getJSONArray("templateList"));
        gVar.m(f.a.a(jSONObject, bVarA.b()));
        if (!bVarA.a().isEmpty()) {
            this.d.a(bVarA.a());
        }
        JSONObject jSONObject4 = jSONObject.getJSONObject("mods");
        JSONObject jSONObject5 = jSONObject.getJSONObject("displayLayout");
        ISurgeon iSurgeon2 = $surgeonFlag;
        hx.l lVar = null;
        if (InstrumentAPI.support(iSurgeon2, "1664386491") ? ((Boolean) iSurgeon2.surgeon$dispatch("1664386491", new Object[]{this, jSONObject4, jSONObject5})).booleanValue() : (jSONObject4 == null || jSONObject5 == null) ? false : true) {
            if (jSONObject4 == null || (jSONObject3 = jSONObject4.getJSONObject("popx")) == null || (jSONObject2 = jSONObject3.getJSONObject(AHEWrapperView.DATA)) == null || (jSONArray = jSONObject2.getJSONArray("activities")) == null || jSONArray.isEmpty()) {
                jSONObject2 = null;
            }
            gVar.o(jSONObject2);
            if ((jSONObject4 != null ? jSONObject4.getJSONObject("couponFloor") : null) != null) {
                this.e.b();
            }
            i.c(jSONObject4);
            i.c(jSONObject5);
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "1249075071")) {
                iSurgeon3.surgeon$dispatch("1249075071", new Object[]{this, jSONObject4, jSONObject5, gVar});
            } else {
                c(jSONObject5.getJSONArray("stickTopHeader"), "topStickyHeader", jSONObject4, gVar);
                c(jSONObject5.getJSONArray("halfStickyHeader"), "halfStickyHeader", jSONObject4, gVar);
                c(jSONObject5.getJSONArray("listHeader"), "floor", jSONObject4, gVar);
            }
        } else {
            ISurgeon iSurgeon4 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon4, "1053291574")) {
                iSurgeon4.surgeon$dispatch("1053291574", new Object[]{this, jSONObject, gVar});
            } else {
                JSONArray jSONArray2 = jSONObject.getJSONArray("modules");
                if (jSONArray2 != null) {
                    int size = jSONArray2.size();
                    for (int i = 0; i < size; i++) {
                        JSONObject jSONObject6 = jSONArray2.getJSONObject(i);
                        if (jSONObject6 != null) {
                            try {
                                d(jSONObject6, gVar);
                                Result.constructor-impl(kotlin.l.a);
                            } catch (Throwable th) {
                                Result.constructor-impl(kotlin.g.a(th));
                            }
                        }
                    }
                    a(jSONObject.getJSONObject("categoryFilterTabs"), gVar, "floor");
                }
            }
        }
        JSONObject jSONObject7 = jSONObject.getJSONObject("fountainTabs");
        ISurgeon iSurgeon5 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon5, "-133434465")) {
            lVar = (hx.l) iSurgeon5.surgeon$dispatch("-133434465", new Object[]{this, jSONObject7, "nt_category_tab"});
        } else {
            List<m> listA = this.b.a(jSONObject7 != null ? jSONObject7.getJSONArray("items") : null);
            if (!listA.isEmpty()) {
                String string = jSONObject7 != null ? jSONObject7.getString("selectedTab") : null;
                if (string == null) {
                    string = InitSecurityBridge.BLANK_STRING;
                }
                lVar = new hx.l(listA, string);
            }
        }
        gVar.r(lVar);
        gVar.k(jSONObject.getJSONObject("searchPromiseDTO"));
        JSONArray jSONArray3 = jSONObject.getJSONArray("layoutInfo");
        if (jSONArray3 == null || jSONArray3.isEmpty()) {
            A = ww.a.a.a();
        } else {
            IntRange intRangeE = kotlin.ranges.h.e(0, jSONArray3.size());
            ArrayList arrayList = new ArrayList();
            Iterator it = intRangeE.iterator();
            while (it.hasNext()) {
                String string2 = jSONArray3.getString(((d0) it).c());
                if (string2 != null) {
                    arrayList.add(string2);
                }
            }
            A = new ArrayList(s.m(arrayList));
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                A.add(ww.a.a.b((String) it2.next()));
            }
        }
        gVar.j(A);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x006d  */
    public final void j(JSONObject jSONObject, g gVar, String str) {
        Map<String, AHETemplateItem> mapA;
        boolean zBooleanValue = true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "590737779")) {
            ((Boolean) iSurgeon.surgeon$dispatch("590737779", new Object[]{this, jSONObject, str, gVar})).getClass();
            return;
        }
        JSONObject jSONObject2 = jSONObject.getJSONObject(AHEWrapperView.TEMPLATE);
        ISurgeon iSurgeon2 = $surgeonFlag;
        AHETemplateItem aHETemplateItem = null;
        if (InstrumentAPI.support(iSurgeon2, "1700291986")) {
            zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("1700291986", new Object[]{this, jSONObject2})).booleanValue();
        } else {
            String string = jSONObject2 != null ? jSONObject2.getString("name") : null;
            if (string == null || string.length() == 0) {
                zBooleanValue = false;
            } else {
                String string2 = jSONObject2 != null ? jSONObject2.getString("templateUrl") : null;
                if (string2 == null || string2.length() == 0) {
                    zBooleanValue = false;
                }
            }
        }
        if (zBooleanValue) {
            return;
        }
        fy.a aVarE = gVar.e();
        if (aVarE != null && (mapA = aVarE.a()) != null) {
            aHETemplateItem = mapA.get(str);
        }
        if (aHETemplateItem == null) {
            this.f.invoke("AHE_TEMPLATE_NULL: ".concat(str));
            return;
        }
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("name", aHETemplateItem.name);
        jSONObject3.put("templateUrl", aHETemplateItem.templateUrl);
        jSONObject3.put("version", Long.valueOf(aHETemplateItem.version));
        jSONObject.put(AHEWrapperView.TEMPLATE, jSONObject3);
    }

    public a(c cVar, int i) {
        e eVarA = C0040a.a();
        x0 x0Var = new x0();
        CategoryPageParseUseCase$1 categoryPageParseUseCase$1 = new l<g, kotlin.l>() { // from class: com.aliexpress.android.aesearch.category.parse.CategoryPageParseUseCase$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public final void invoke(@NotNull g gVar) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1338280292")) {
                    iSurgeon.surgeon$dispatch("-1338280292", new Object[]{this, gVar});
                } else {
                    i.f(gVar, "it");
                }
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((g) obj);
                return kotlin.l.a;
            }
        };
        cVar = (i & 8) != 0 ? c.a.a.b() : cVar;
        mx.c cVar2 = new mx.c(null);
        CategoryPageParseUseCase$2 categoryPageParseUseCase$2 = new l<String, kotlin.l>() { // from class: com.aliexpress.android.aesearch.category.parse.CategoryPageParseUseCase$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((String) obj);
                return kotlin.l.a;
            }

            public final void invoke(@NotNull String str) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-354771424")) {
                    iSurgeon.surgeon$dispatch("-354771424", new Object[]{this, str});
                } else {
                    i.f(str, "message");
                    qx.a.a.a("Page_Category_MainPage", "30001", str, com.alibaba.global.payment.cards.d.a("scene", "category"));
                }
            }
        };
        i.f(eVarA, "factory");
        i.f(categoryPageParseUseCase$1, "resultSink");
        i.f(cVar, "templateSeam");
        i.f(categoryPageParseUseCase$2, "exceptionReporter");
        this.a = eVarA;
        this.b = x0Var;
        this.c = categoryPageParseUseCase$1;
        this.d = cVar;
        this.e = cVar2;
        this.f = categoryPageParseUseCase$2;
    }
}
