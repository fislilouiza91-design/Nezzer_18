package j50;

import android.text.TextUtils;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.category.module.ahe.CategoryAheDispatchEventHandler;
import com.aliexpress.android.moduleaidetail.ui.AIProductDetailFragment;
import com.aliexpress.android.moduleaidetail.viewmodel.AIProductDetailViewModel;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import com.taobao.android.ultron.common.model.IDMComponent;
import com.taobao.android.ultron.common.model.IDMEvent;
import com.taobao.orange.OrangeConfig;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kb0.c;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.h0;
import kotlin.collections.i0;
import kotlin.collections.s;
import kotlin.collections.y;
import kotlin.g;
import kotlin.jvm.internal.Lambda;
import kotlin.l;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tg0.e;
import y50.i;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a implements oe0.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final C0146a g = new C0146a();

    @Nullable
    public final Lambda a;

    @NotNull
    public final LinkedHashSet b;

    @NotNull
    public final LinkedHashSet c;

    @NotNull
    public final LinkedHashSet d;

    @NotNull
    public final c e;

    @Nullable
    public AIProductDetailFragment f;

    /* JADX INFO: renamed from: j50.a$a, reason: collision with other inner class name */
    public static final class C0146a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final Map<String, String> a(@Nullable AIProductDetailViewModel aIProductDetailViewModel) {
            String strD0;
            JSONObject jSONObject;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1365885350")) {
                return (Map) iSurgeon.surgeon$dispatch("1365885350", new Object[]{this, aIProductDetailViewModel});
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (aIProductDetailViewModel == null) {
                return linkedHashMap;
            }
            linkedHashMap.put("productid", aIProductDetailViewModel.F2());
            c60.c cVarU = aIProductDetailViewModel.X2().u();
            linkedHashMap.put("skuid", cVarU != null ? cVarU.f() : null);
            i iVarN2 = aIProductDetailViewModel.N2();
            linkedHashMap.put("sourceType", iVarN2 != null ? iVarN2.W() : null);
            i iVarN3 = aIProductDetailViewModel.N2();
            linkedHashMap.put("sourceChannel", iVarN3 != null ? iVarN3.i() : null);
            JSONObject jSONObject2 = (JSONObject) aIProductDetailViewModel.r2().d();
            linkedHashMap.put("buriedData", jSONObject2 != null ? jSONObject2.getString("buriedData") : null);
            JSONObject jSONObject3 = (JSONObject) aIProductDetailViewModel.r2().d();
            linkedHashMap.put("topCategoryId", (jSONObject3 == null || (jSONObject = jSONObject3.getJSONObject("itemInfo")) == null) ? null : jSONObject.getString("topCategoryId"));
            linkedHashMap.put("spm-pre", aIProductDetailViewModel.a3());
            linkedHashMap.put("spm-url", aIProductDetailViewModel.b3());
            i iVarN4 = aIProductDetailViewModel.N2();
            if (iVarN4 != null && (strD0 = iVarN4.d0()) != null) {
                linkedHashMap.put("trackParams", strD0);
            }
            i iVarN5 = aIProductDetailViewModel.N2();
            linkedHashMap.put("pdp_src", iVarN5 != null ? iVarN5.F() : null);
            return linkedHashMap;
        }
    }

    public a() {
        this(null);
    }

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
    public static void b(a aVar, String str, String str2, String str3, Map map, Boolean bool, int i) {
        if ((i & 4) != 0) {
            str3 = "0";
        }
        if ((i & 8) != 0) {
            map = null;
        }
        if ((i & 16) != 0) {
            bool = Boolean.TRUE;
        }
        aVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1765309161")) {
            iSurgeon.surgeon$dispatch("-1765309161", new Object[]{aVar, str, str2, str3, map, bool});
            return;
        }
        kotlin.jvm.internal.i.f(str, CategoryAheDispatchEventHandler.KEY_EVENT_NAME);
        kotlin.jvm.internal.i.f(str2, "spmC");
        kotlin.jvm.internal.i.f(str3, "spmD");
        if (x50.a.a.b()) {
            try {
                if (!TextUtils.isEmpty(str)) {
                    boolean zEquals = bool.equals(Boolean.TRUE);
                    LinkedHashSet linkedHashSet = aVar.b;
                    if (!zEquals || !linkedHashSet.contains(str)) {
                        ke.i.e("Page_Detail", str, "a1z65.detail." + str2 + '.' + str3, aVar.e(map));
                        if (str.length() > 0) {
                            linkedHashSet.add(str);
                        }
                    }
                }
                Result.constructor-impl(l.a);
            } catch (Throwable th) {
                Result.constructor-impl(g.a(th));
            }
        }
    }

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
    public static void f(a aVar, String str, String str2, String str3, Map map, int i) {
        if ((i & 4) != 0) {
            str3 = "0";
        }
        if ((i & 8) != 0) {
            map = null;
        }
        aVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "434027996")) {
            iSurgeon.surgeon$dispatch("434027996", new Object[]{aVar, str, str2, str3, map, false});
            return;
        }
        LinkedHashSet linkedHashSet = aVar.d;
        try {
            ke.i.E("Page_Detail", str, "a1z65.detail." + str2 + '.' + str3, aVar.e(map));
            if (str.length() > 0) {
                linkedHashSet.add(str);
            }
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }

    public final void a(@Nullable IDMComponent iDMComponent, boolean z) {
        List<IDMEvent> list;
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1950147946")) {
            iSurgeon.surgeon$dispatch("-1950147946", new Object[]{this, Boolean.valueOf(z), iDMComponent});
            return;
        }
        if (x50.a.a.b()) {
            l lVar = null;
            if (iDMComponent != null) {
                try {
                    Map eventMap = iDMComponent.getEventMap();
                    if (eventMap != null && (list = (List) eventMap.get("exposure")) != null) {
                        for (IDMEvent iDMEvent : list) {
                            JSONObject fields = iDMEvent != null ? iDMEvent.getFields() : null;
                            if (fields != null && (string = fields.getString(CategoryAheDispatchEventHandler.KEY_EVENT_NAME)) != null) {
                                LinkedHashSet linkedHashSet = this.c;
                                if (!linkedHashSet.contains(string)) {
                                    JSONObject jSONObject = fields.getJSONObject("params");
                                    ArrayList arrayList = new ArrayList();
                                    if (jSONObject != null) {
                                        Set setKeySet = jSONObject.keySet();
                                        kotlin.jvm.internal.i.e(setKeySet, "json.keys");
                                        int iA = h0.a(s.m(setKeySet));
                                        if (iA < 16) {
                                            iA = 16;
                                        }
                                        LinkedHashMap linkedHashMap = new LinkedHashMap(iA);
                                        for (Object obj : setKeySet) {
                                            linkedHashMap.put(obj, jSONObject.getString((String) obj));
                                        }
                                        arrayList.add(linkedHashMap);
                                    }
                                    AIProductDetailFragment aIProductDetailFragment = this.f;
                                    if (aIProductDetailFragment != null) {
                                        JSONObject data = iDMComponent.getData();
                                        Pair<String, String> pairG = g(data != null ? data.getString("spmc") : null);
                                        if (pairG != null) {
                                            arrayList.add(h0.b(new Pair("spm-cnt", aIProductDetailFragment.getSpmTracker().d((String) pairG.component1(), (String) pairG.component2()))));
                                        }
                                    }
                                    h(fields);
                                    linkedHashSet.add(string);
                                    String config = OrangeConfig.getInstance().getConfig("detail_track", "use_commit_exposure", "true");
                                    if (config == null || !Boolean.parseBoolean(config)) {
                                        String string2 = jSONObject != null ? jSONObject.getString("uniqueId") : null;
                                        if (string2 == null) {
                                            string2 = string;
                                        }
                                        d(string, string2, arrayList, z);
                                    } else {
                                        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                                        Iterator it = arrayList.iterator();
                                        while (it.hasNext()) {
                                            linkedHashMap2.putAll((Map) it.next());
                                        }
                                        Map<String, String> mapE = e(linkedHashMap2);
                                        if (mapE != null) {
                                            linkedHashMap2.putAll(mapE);
                                        }
                                        ke.i.f("Page_Detail", string, linkedHashMap2);
                                    }
                                }
                            }
                        }
                        lVar = l.a;
                    }
                } catch (Throwable th) {
                    Result.constructor-impl(g.a(th));
                    return;
                }
            }
            Result.constructor-impl(lVar);
        }
    }

    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "834076714")) {
            iSurgeon.surgeon$dispatch("834076714", new Object[]{this, "Page_Detail_ItemDescription_Exposure", null, Boolean.TRUE});
            return;
        }
        if (x50.a.a.b()) {
            try {
                if (!TextUtils.isEmpty("Page_Detail_ItemDescription_Exposure")) {
                    ke.i.e("Page_Detail", "Page_Detail_ItemDescription_Exposure", (String) null, e(null));
                }
                Result.constructor-impl(l.a);
            } catch (Throwable th) {
                Result.constructor-impl(g.a(th));
            }
        }
    }

    public final void d(@NotNull String str, @Nullable String str2, @Nullable ArrayList arrayList, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1720659046")) {
            iSurgeon.surgeon$dispatch("-1720659046", new Object[]{this, str, arrayList, Boolean.valueOf(z), str2});
            return;
        }
        if (x50.a.a.b()) {
            c cVar = this.e;
            if (!cVar.a().containsKey(str)) {
                cVar.e(str, str);
            }
            ArrayList arrayList2 = new ArrayList(s.m(arrayList));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Map map = (Map) it.next();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry entry : map.entrySet()) {
                    if (((String) entry.getValue()) != null) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
                arrayList2.add(linkedHashMap);
            }
            cVar.b(str, str2, arrayList2, z);
        }
    }

    public final Map<String, String> e(Map<String, String> map) {
        Map<String, String> map2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2058915926")) {
            return (Map) iSurgeon.surgeon$dispatch("2058915926", new Object[]{this, map});
        }
        Lambda lambda = this.a;
        if (lambda == null || (map2 = (Map) lambda.invoke()) == null) {
            return map;
        }
        if (map == null) {
            return map2;
        }
        HashMap map3 = new HashMap(map2);
        map3.putAll(map);
        return map3;
    }

    public final Pair<String, String> g(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2024902014")) {
            return (Pair) iSurgeon.surgeon$dispatch("2024902014", new Object[]{this, str});
        }
        if (str != null) {
            List listM = w.M(str, new String[]{"."}, 0, 6);
            int size = listM.size();
            if (size == 1) {
                return new Pair<>(y.G(listM), (Object) null);
            }
            if (size == 2) {
                return new Pair<>(listM.get(0), listM.get(1));
            }
        }
        return null;
    }

    public final void h(JSONObject jSONObject) {
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "843719300")) {
            iSurgeon.surgeon$dispatch("843719300", new Object[]{this, jSONObject});
            return;
        }
        JSONObject jSONObject2 = jSONObject.getJSONObject("params");
        if (jSONObject2 == null || !kotlin.jvm.internal.i.a(jSONObject2.getString("needMonitor"), "true") || (string = jSONObject2.getString("monitorName")) == null) {
            return;
        }
        ke.i.u("GOPDetailCompExp", i0.i(new Pair[]{new Pair(AHEWrapperView.MODULE_NAME, string), new Pair("aeCountry", e.q().g())}));
    }

    public final void i(@Nullable AIProductDetailFragment aIProductDetailFragment) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "976930348")) {
            iSurgeon.surgeon$dispatch("976930348", new Object[]{this, aIProductDetailFragment});
        } else {
            this.f = aIProductDetailFragment;
        }
    }

    public a(@Nullable kv1.a<? extends Map<String, String>> aVar) {
        this.a = (Lambda) aVar;
        this.b = new LinkedHashSet();
        this.c = new LinkedHashSet();
        this.d = new LinkedHashSet();
        this.e = new c("Page_Detail");
    }
}
