package com.aliexpress.android.aesearch.common.searchbar.viewmodel;

import com.alibaba.aliexpress.android.search.nav.SearchActivity;
import com.alibaba.fastjson.JSON;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.common.searchbar.repo.b;
import com.aliexpress.android.aesearch.common.searchbar.service.SearchBarViewImpl;
import com.aliexpress.android.aesearch.common.searchbar.types.SearchBarTextMode;
import com.aliexpress.android.aesearch.common.searchbar.ui.a;
import com.aliexpress.android.aesearch.service.searchbar.SearchBarOptions;
import com.alipay.alipaysecuritysdk.rds.constant.DictionaryKeys;
import com.huawei.hms.actions.SearchIntents;
import com.taobao.ju.track.constants.Constants;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;
import gy.c;
import gy.g;
import gy.k;
import gy.l;
import hy.d;
import hy.e;
import hy.h;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.EmptyList;
import kotlin.collections.y;
import kotlin.jvm.internal.i;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class CommonSearchBarViewModel {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final SearchBarOptions f18889a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final b f18890b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final a f18891c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final com.aliexpress.android.aesearch.common.searchbar.ui.b f18892d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final e f18893e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final d f18894f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final h f18895g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final com.aliexpress.android.aesearch.common.searchbar.ui.e f18896h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    public SearchBarViewImpl.AnonymousClass2 f18897i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Nullable
    public com.aliexpress.android.aesearch.common.searchbar.service.a f18898j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    public gy.h f18899k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f18900l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @Nullable
    public g f18901m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @NotNull
    public List<l> f18902n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f18903o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f18904p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f18905q;

    public CommonSearchBarViewModel(SearchBarOptions searchBarOptions, b bVar, a aVar, com.aliexpress.android.aesearch.common.searchbar.ui.b bVar2, com.aliexpress.android.aesearch.common.searchbar.ui.e eVar) {
        e eVar2 = new e();
        d dVar = new d();
        h hVar = new h();
        this.f18889a = searchBarOptions;
        this.f18890b = bVar;
        this.f18891c = aVar;
        this.f18892d = bVar2;
        this.f18893e = eVar2;
        this.f18894f = dVar;
        this.f18895g = hVar;
        this.f18896h = eVar;
        this.f18902n = EmptyList.INSTANCE;
    }

    public static final void a(CommonSearchBarViewModel commonSearchBarViewModel, g gVar) {
        commonSearchBarViewModel.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1904457347")) {
            iSurgeon.surgeon$dispatch("1904457347", new Object[]{commonSearchBarViewModel, gVar});
            return;
        }
        if (commonSearchBarViewModel.f18900l) {
            return;
        }
        List<l> listA = commonSearchBarViewModel.f18895g.a(gVar);
        if (listA.isEmpty()) {
            return;
        }
        commonSearchBarViewModel.f18901m = gVar;
        commonSearchBarViewModel.f18902n = listA;
        commonSearchBarViewModel.f18903o = 0;
        commonSearchBarViewModel.x(0, true, false);
        commonSearchBarViewModel.z();
    }

    public static final void b(CommonSearchBarViewModel commonSearchBarViewModel) {
        commonSearchBarViewModel.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1725346744")) {
            iSurgeon.surgeon$dispatch("1725346744", new Object[]{commonSearchBarViewModel});
            return;
        }
        if (commonSearchBarViewModel.f18900l || !commonSearchBarViewModel.f18904p) {
            return;
        }
        int iC = commonSearchBarViewModel.f18895g.c(commonSearchBarViewModel.f18903o, commonSearchBarViewModel.f18902n.size());
        commonSearchBarViewModel.f18903o = iC;
        commonSearchBarViewModel.x(iC, false, true);
        commonSearchBarViewModel.t();
    }

    public final Map<String, String> c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-916870814")) {
            return (Map) iSurgeon.surgeon$dispatch("-916870814", new Object[]{this});
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        SearchBarOptions searchBarOptions = this.f18889a;
        if (!w.E(searchBarOptions.g())) {
            linkedHashMap.put("osf", searchBarOptions.g());
        }
        linkedHashMap.putAll(searchBarOptions.a());
        return linkedHashMap;
    }

    public final Map<String, Object> d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-946495919")) {
            return (Map) iSurgeon.surgeon$dispatch("-946495919", new Object[]{this});
        }
        Map<String, String> mapC = c();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(SearchActivity.KEY_BACK_RELOAD_HINT, Boolean.FALSE);
        String str = mapC.get("osf");
        if (str != null) {
            linkedHashMap.put("osf", str);
        }
        String str2 = mapC.get("selectedSwitches");
        if (str2 != null) {
            linkedHashMap.put("selectedSwitches", str2);
        }
        linkedHashMap.put("index", "0");
        linkedHashMap.put("commonTransferData", JSON.toJSONString(mapC));
        return linkedHashMap;
    }

    public final LinkedHashMap<String, String> e(String str, boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1152132638")) {
            return (LinkedHashMap) iSurgeon.surgeon$dispatch("-1152132638", new Object[]{this, str, Boolean.valueOf(z12)});
        }
        LinkedHashMap<String, String> linkedHashMap = new LinkedHashMap<>();
        SearchBarOptions searchBarOptions = this.f18889a;
        if (searchBarOptions.j().length() > 0) {
            linkedHashMap.put(Constants.PARAM_OUTER_SPM_CNT, searchBarOptions.j());
        }
        linkedHashMap.put("spmc", str);
        if (z12 && !w.E(searchBarOptions.g())) {
            linkedHashMap.put("osf", searchBarOptions.g());
        }
        return linkedHashMap;
    }

    public final void f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "524970508")) {
            iSurgeon.surgeon$dispatch("524970508", new Object[]{this});
            return;
        }
        this.f18900l = true;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1656885840")) {
            iSurgeon2.surgeon$dispatch("1656885840", new Object[]{this});
        } else {
            this.f18904p = false;
            this.f18896h.b();
        }
    }

    public final void g(gy.h hVar) {
        k kVarE;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1765137889")) {
            iSurgeon.surgeon$dispatch("-1765137889", new Object[]{this, hVar});
            return;
        }
        if (hVar.f() || (kVarE = hVar.e()) == null) {
            return;
        }
        LinkedHashMap<String, String> linkedHashMapE = e("shading", false);
        Map<String, String> mapB = kVarE.b();
        if (mapB != null) {
            linkedHashMapE.putAll(mapB);
        }
        Map<String, Object> mapC = kVarE.c();
        if (mapC != null) {
            p(linkedHashMapE, mapC);
        }
        linkedHashMapE.put("fromMemoryCache", hVar.a() ? MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES : "false");
        linkedHashMapE.put("fromCache", "false");
        this.f18892d.b(this.f18889a.h(), "Shading_Keyword_Show", linkedHashMapE);
    }

    public final void h() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1036058940")) {
            iSurgeon.surgeon$dispatch("-1036058940", new Object[]{this});
            return;
        }
        com.aliexpress.android.aesearch.common.searchbar.service.a aVar = this.f18898j;
        if (aVar == null || !aVar.a()) {
            this.f18891c.a();
        }
    }

    public final void i() {
        Map<String, String> linkedHashMap;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-887756030")) {
            iSurgeon.surgeon$dispatch("-887756030", new Object[]{this});
            return;
        }
        SearchBarOptions searchBarOptions = this.f18889a;
        String strH = searchBarOptions.h();
        ISurgeon iSurgeon2 = $surgeonFlag;
        this.f18892d.a(strH, "PhotoSearchClk", InstrumentAPI.support(iSurgeon2, "-1914533350") ? (Map) iSurgeon2.surgeon$dispatch("-1914533350", new Object[]{this}) : e("searchbar", false));
        com.aliexpress.android.aesearch.common.searchbar.service.a aVar = this.f18898j;
        if (aVar == null || !aVar.b()) {
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-620116177")) {
                linkedHashMap = (Map) iSurgeon3.surgeon$dispatch("-620116177", new Object[]{this});
            } else {
                linkedHashMap = new LinkedHashMap<>();
                linkedHashMap.put("photoSource", searchBarOptions.i());
                if (!w.E(searchBarOptions.g())) {
                    linkedHashMap.put("osf", searchBarOptions.g());
                }
            }
            this.f18891c.c(linkedHashMap);
        }
    }

    public final void j() {
        k kVarE;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2010999577")) {
            iSurgeon.surgeon$dispatch("-2010999577", new Object[]{this});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-648287104")) {
            iSurgeon2.surgeon$dispatch("-648287104", new Object[]{this});
        } else {
            LinkedHashMap<String, String> linkedHashMapE = e("searchbar", true);
            gy.h hVar = this.f18899k;
            if (hVar != null && (kVarE = hVar.e()) != null) {
                Map<String, String> mapA = kVarE.a();
                if (mapA != null) {
                    linkedHashMapE.putAll(mapA);
                }
                Map<String, Object> mapC = kVarE.c();
                if (mapC != null) {
                    p(linkedHashMapE, mapC);
                }
            }
            this.f18892d.a(this.f18889a.h(), "Search_Bar_Click", linkedHashMapE);
        }
        com.aliexpress.android.aesearch.common.searchbar.service.a aVar = this.f18898j;
        if (aVar == null || !aVar.c()) {
            this.f18891c.e(d());
        }
    }

    public final void k() {
        Map<String, String> linkedHashMap;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "833011780")) {
            iSurgeon.surgeon$dispatch("833011780", new Object[]{this});
            return;
        }
        com.aliexpress.android.aesearch.common.searchbar.service.a aVar = this.f18898j;
        if (aVar == null || !aVar.d()) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-737029510")) {
                linkedHashMap = (Map) iSurgeon2.surgeon$dispatch("-737029510", new Object[]{this});
            } else {
                linkedHashMap = new LinkedHashMap<>();
                SearchBarOptions searchBarOptions = this.f18889a;
                if (searchBarOptions.j().length() > 0) {
                    linkedHashMap.put(Constants.PARAM_OUTER_SPM_CNT, searchBarOptions.j());
                }
                if (searchBarOptions.h().length() > 0) {
                    linkedHashMap.put(DictionaryKeys.V2_PAGENAME, searchBarOptions.h());
                }
            }
            this.f18891c.b(linkedHashMap);
        }
    }

    public final void l() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1484493718")) {
            iSurgeon.surgeon$dispatch("1484493718", new Object[]{this});
            return;
        }
        this.f18905q = false;
        r();
        s();
        q();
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
    public final void m() {
        Map<String, Object> mapC;
        Map<String, String> mapA;
        Map<String, String> map;
        String strC;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1814472059")) {
            iSurgeon.surgeon$dispatch("-1814472059", new Object[]{this});
            return;
        }
        gy.h hVar = this.f18899k;
        String str = null;
        if (hVar != null && (strC = hVar.c()) != null && !w.E(strC)) {
            str = strC;
        }
        gy.h hVar2 = this.f18899k;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1081246689")) {
            iSurgeon2.surgeon$dispatch("1081246689", new Object[]{this, hVar2, str});
        } else {
            LinkedHashMap<String, String> linkedHashMapE = e("searchbtn", true);
            com.aliexpress.android.aesearch.common.searchbar.ui.b bVar = this.f18892d;
            if (hVar2 != null && str != null) {
                k kVarE = hVar2.e();
                if (kVarE != null && (mapA = kVarE.a()) != null) {
                    linkedHashMapE.putAll(mapA);
                }
                linkedHashMapE.put("clickKw", str);
                k kVarE2 = hVar2.e();
                if (kVarE2 != null && (mapC = kVarE2.c()) != null) {
                    p(linkedHashMapE, mapC);
                    String jSONString = JSON.toJSONString(mapC);
                    i.e(jSONString, "toJSONString(ut)");
                    bVar.c(jSONString);
                }
            }
            bVar.a(this.f18889a.h(), "Search_Icon_Click", linkedHashMapE);
        }
        com.aliexpress.android.aesearch.common.searchbar.service.a aVar = this.f18898j;
        if (aVar == null || !aVar.e(str)) {
            a aVar2 = this.f18891c;
            if (str == null) {
                aVar2.e(d());
                return;
            }
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "1150513748")) {
                map = (Map) iSurgeon3.surgeon$dispatch("1150513748", new Object[]{this, str});
            } else {
                LinkedHashMap linkedHashMapD = ag0.i.d("KEYWORD_SHADING", str, SearchIntents.EXTRA_QUERY, str);
                linkedHashMapD.putAll(c());
                map = linkedHashMapD;
            }
            aVar2.d(map);
        }
    }

    public final void n() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1143328861")) {
            iSurgeon.surgeon$dispatch("-1143328861", new Object[]{this});
        } else {
            if (this.f18900l || !this.f18905q) {
                return;
            }
            this.f18905q = false;
            s();
        }
    }

    public final void o() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2054125155")) {
            iSurgeon.surgeon$dispatch("2054125155", new Object[]{this});
            return;
        }
        this.f18905q = true;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1656885840")) {
            iSurgeon2.surgeon$dispatch("1656885840", new Object[]{this});
        } else {
            this.f18904p = false;
            this.f18896h.b();
        }
    }

    public final void p(LinkedHashMap linkedHashMap, Map map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1088783424")) {
            iSurgeon.surgeon$dispatch("1088783424", new Object[]{this, linkedHashMap, map});
            return;
        }
        String jSONString = JSON.toJSONString(map);
        i.e(jSONString, "toJSONString(utLogMap)");
        linkedHashMap.put("utLogMap", jSONString);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v8, types: [com.aliexpress.android.aesearch.common.searchbar.viewmodel.CommonSearchBarViewModel$requestShadingIfNeeded$1] */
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
    public final void q() {
        String strK;
        boolean zBooleanValue = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1547106057")) {
            iSurgeon.surgeon$dispatch("-1547106057", new Object[]{this});
            return;
        }
        if (this.f18900l) {
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        boolean zSupport = InstrumentAPI.support(iSurgeon2, "-1658457894");
        SearchBarOptions searchBarOptions = this.f18889a;
        if (zSupport) {
            zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("-1658457894", new Object[]{this})).booleanValue();
        } else if (searchBarOptions.f() && (((strK = searchBarOptions.k()) == null || w.E(strK)) && c.a(searchBarOptions.m()) == SearchBarTextMode.SHADING)) {
            zBooleanValue = true;
        }
        if (zBooleanValue) {
            this.f18894f.b(searchBarOptions.g(), searchBarOptions.a(), new kv1.l<g, kotlin.l>() { // from class: com.aliexpress.android.aesearch.common.searchbar.viewmodel.CommonSearchBarViewModel$requestShadingIfNeeded$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(1);
                }

                @Override // kv1.l
                public /* bridge */ /* synthetic */ kotlin.l invoke(g gVar) {
                    invoke2(gVar);
                    return kotlin.l.f58020a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull g data) {
                    ISurgeon iSurgeon3 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon3, "1291829203")) {
                        iSurgeon3.surgeon$dispatch("1291829203", new Object[]{this, data});
                    } else {
                        i.f(data, "data");
                        CommonSearchBarViewModel.a(this.this$0, data);
                    }
                }
            });
        }
    }

    public final void r() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1712131957")) {
            iSurgeon.surgeon$dispatch("1712131957", new Object[]{this});
            return;
        }
        SearchBarOptions searchBarOptions = this.f18889a;
        gy.h hVarA = this.f18893e.a(new gy.d(c.a(searchBarOptions.m()), searchBarOptions.k(), searchBarOptions.f(), 56), this.f18890b);
        if (hVarA == null || this.f18900l) {
            return;
        }
        this.f18899k = hVarA;
        SearchBarViewImpl.AnonymousClass2 anonymousClass2 = this.f18897i;
        if (anonymousClass2 != null) {
            anonymousClass2.mo0invoke(hVarA, Boolean.FALSE);
        }
        g(hVarA);
    }

    public final void s() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-904549961")) {
            iSurgeon.surgeon$dispatch("-904549961", new Object[]{this});
        } else {
            if (this.f18902n.isEmpty()) {
                return;
            }
            this.f18903o = 0;
            x(0, true, false);
            z();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [com.aliexpress.android.aesearch.common.searchbar.viewmodel.CommonSearchBarViewModel$scheduleNextSwitch$1] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void t() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "815792966")) {
            iSurgeon.surgeon$dispatch("815792966", new Object[]{this});
        } else {
            this.f18896h.c(this.f18895g.b(this.f18901m), new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.aesearch.common.searchbar.viewmodel.CommonSearchBarViewModel$scheduleNextSwitch$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(0);
                }

                @Override // kv1.a
                public /* bridge */ /* synthetic */ kotlin.l invoke() {
                    invoke2();
                    return kotlin.l.f58020a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-1959460547")) {
                        iSurgeon2.surgeon$dispatch("-1959460547", new Object[]{this});
                    } else {
                        CommonSearchBarViewModel.b(this.this$0);
                    }
                }
            });
        }
    }

    public final void u(@Nullable com.aliexpress.android.aesearch.common.searchbar.service.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1955853554")) {
            iSurgeon.surgeon$dispatch("1955853554", new Object[]{this, aVar});
        } else {
            this.f18898j = aVar;
        }
    }

    public final void v(@Nullable SearchBarViewImpl.AnonymousClass3 anonymousClass3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-920680642")) {
            iSurgeon.surgeon$dispatch("-920680642", new Object[]{this, anonymousClass3});
        }
    }

    public final void w(@Nullable SearchBarViewImpl.AnonymousClass2 anonymousClass2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1054229961")) {
            iSurgeon.surgeon$dispatch("-1054229961", new Object[]{this, anonymousClass2});
        } else {
            this.f18897i = anonymousClass2;
        }
    }

    public final void x(int i12, boolean z12, boolean z13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1326785562")) {
            iSurgeon.surgeon$dispatch("-1326785562", new Object[]{this, Integer.valueOf(i12), Boolean.valueOf(z12), Boolean.valueOf(z13)});
            return;
        }
        l lVar = (l) y.J(i12, this.f18902n);
        if (lVar == null) {
            return;
        }
        gy.h hVarA = gy.i.a(lVar, lVar.b());
        gy.h hVar = this.f18899k;
        boolean z14 = hVar != null && i.a(hVar.d(), hVarA.d()) && i.a(hVar.c(), hVarA.c());
        this.f18899k = hVarA;
        if (z12 && z14) {
            return;
        }
        SearchBarViewImpl.AnonymousClass2 anonymousClass2 = this.f18897i;
        if (anonymousClass2 != null) {
            anonymousClass2.mo0invoke(hVarA, Boolean.valueOf(z13));
        }
        g(hVarA);
    }

    public final void y() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-123335452")) {
            iSurgeon.surgeon$dispatch("-123335452", new Object[]{this});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-2002754745")) {
            iSurgeon2.surgeon$dispatch("-2002754745", new Object[]{this});
        } else if (!this.f18900l) {
            this.f18892d.b(this.f18889a.h(), "Search_Bar_Exposure", e("searchbar", true));
        }
        r();
        q();
    }

    public final void z() {
        boolean z12 = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1840088988")) {
            iSurgeon.surgeon$dispatch("-1840088988", new Object[]{this});
            return;
        }
        this.f18896h.b();
        if (!this.f18905q && this.f18895g.d(this.f18901m)) {
            z12 = true;
        }
        this.f18904p = z12;
        if (z12) {
            t();
        }
    }
}
