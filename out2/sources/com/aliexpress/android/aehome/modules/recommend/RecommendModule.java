package com.aliexpress.android.aehome.modules.recommend;

import android.content.Context;
import android.taobao.windvane.jsbridge.api.d;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.ANCContainerView;
import com.aliexpress.anc.core.container.pojo.IAncItemModel;
import com.aliexpress.android.aehome.modules.base.BaseHomeModule;
import com.aliexpress.android.aehome.modules.base.c;
import com.aliexpress.android.aesearch.service.recommend.IRecommendModuleService;
import com.aliexpress.framework.base.AEBasicFragment;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.i;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.e0;
import kotlinx.coroutines.z;
import kv1.l;
import lz.e;
import lz.f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class RecommendModule extends BaseHomeModule {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public e c;

    @Nullable
    public ANCContainerView d;

    @NotNull
    public final com.aliexpress.android.aehome.modules.recommend.a e = new com.aliexpress.android.aehome.modules.recommend.a();

    @NotNull
    public final a f = new a();

    public static final class a implements f {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // lz.f
        public final void a(int i, @NotNull Map<String, ? extends JSONObject> map) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-722927849")) {
                iSurgeon.surgeon$dispatch("-722927849", new Object[]{this, Integer.valueOf(i), map});
            } else {
                i.f(map, "params");
                RecommendModule.this.k(new fw.b(i, map, true), "home.page.recommend.subTabRequest");
            }
        }

        @Override // lz.f
        public final void b(int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1066670332")) {
                iSurgeon.surgeon$dispatch("-1066670332", new Object[]{this, Integer.valueOf(i)});
                return;
            }
            RecommendModule recommendModule = RecommendModule.this;
            l<Integer, kotlin.l> lVarS = recommendModule.s();
            if (lVarS != null) {
                lVarS.invoke(Integer.valueOf(i));
            }
            recommendModule.k(Integer.valueOf(i), "home.page.recommend.tabSelected");
        }

        @Override // lz.f
        public final void c(int i, @NotNull Map<String, ? extends JSONObject> map) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-714783871")) {
                iSurgeon.surgeon$dispatch("-714783871", new Object[]{this, Integer.valueOf(i), map});
            } else {
                i.f(map, "params");
                RecommendModule.this.k(new fw.b(i, map, false), "home.page.recommend.subTabRequest");
            }
        }

        @Override // lz.f
        public final void d(@NotNull String str, @NotNull st.a<?> aVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "188080619")) {
                iSurgeon.surgeon$dispatch("188080619", new Object[]{this, str, aVar});
                return;
            }
            i.f(aVar, "delegate");
            ANCContainerView aNCContainerView = RecommendModule.this.d;
            if (aNCContainerView == null) {
                if (vw.e.a.f()) {
                    System.out.println((Object) d.c("ANC container not available, delegate ", str, " skipped", new StringBuilder("HomeFlowLog_New_RecommendModule: ")));
                    return;
                }
                return;
            }
            aNCContainerView.getAdapterHelper().n(aVar, str);
            vw.e eVar = vw.e.a;
            if (eVar.f()) {
                String strConcat = "Recommend delegate registered: ".concat(str);
                System.out.println((Object) ("HomeFlowLog_New_RecommendModule: " + "Recommend delegate registered: ".concat(str)));
                if (eVar.g()) {
                    eVar.a().add(strConcat);
                }
            }
        }
    }

    public static e.a q(RecommendModule recommendModule) {
        AEBasicFragment aEBasicFragmentD;
        Context context;
        e eVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "117337498")) {
            return (e.a) iSurgeon.surgeon$dispatch("117337498", new Object[]{recommendModule});
        }
        i.f(recommendModule, "this$0");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-2068182023")) {
            return (e.a) iSurgeon2.surgeon$dispatch("-2068182023", new Object[]{recommendModule});
        }
        c cVarD = recommendModule.d();
        if (cVarD == null || (aEBasicFragmentD = cVarD.d()) == null || (context = aEBasicFragmentD.getContext()) == null || (eVar = recommendModule.c) == null) {
            return null;
        }
        return eVar.a(context);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v8, types: [com.aliexpress.android.aehome.modules.recommend.b] */
    @Override // com.aliexpress.android.aehome.modules.base.BaseHomeModule
    public final void g(@NotNull c cVar) {
        qw.b bVar;
        qw.b bVar2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-782705348")) {
            iSurgeon.surgeon$dispatch("-782705348", new Object[]{this, cVar});
            return;
        }
        i.f(cVar, "context");
        vw.e eVar = vw.e.a;
        if (eVar.f()) {
            System.out.println((Object) "HomeFlowLog_New_RecommendModule: onCreate enter");
            if (eVar.g()) {
                eVar.a().add("onCreate enter");
            }
        }
        ANCContainerView aNCContainerView = (ANCContainerView) cVar.e().findViewById(2131363792);
        this.d = aNCContainerView;
        if (aNCContainerView == null && eVar.f()) {
            System.out.println((Object) "HomeFlowLog_New_RecommendModule: ANC container not found in rootView, delegate registration will be skipped");
        }
        IRecommendModuleService iRecommendModuleService = (IRecommendModuleService) com.alibaba.droid.ripper.c.getServiceInstance(IRecommendModuleService.class);
        if (iRecommendModuleService == null) {
            if (eVar.f()) {
                System.out.println((Object) "HomeFlowLog_New_RecommendModule: IRecommendModuleService not registered, recommend module degraded");
                return;
            }
            return;
        }
        this.c = iRecommendModuleService.createBridge(cVar.d(), "appJustForYouNew", this.f);
        if (eVar.f()) {
            System.out.println((Object) "HomeFlowLog_New_RecommendModule: createBridge completed");
            if (eVar.g()) {
                eVar.a().add("createBridge completed");
            }
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1257997942")) {
            iSurgeon2.surgeon$dispatch("1257997942", new Object[]{this});
        } else {
            c cVarD = d();
            bVar = 0;
            qw.a aVarF = cVarD != null ? cVarD.f() : null;
            if (aVarF instanceof qw.b) {
                bVar2 = (qw.b) aVarF;
            }
            if (bVar != 0) {
                bVar = bVar2;
                bVar.b(new qw.c() { // from class: com.aliexpress.android.aehome.modules.recommend.b
                    @Override // qw.c
                    public final e.a a() {
                        return RecommendModule.q(this.a);
                    }
                });
            }
        }
        bVar = bVar2;
        o("home.page.recommend.saveSnapshot", new l<Object, kotlin.l>() { // from class: com.aliexpress.android.aehome.modules.recommend.RecommendModule$onCreate$5
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m229invoke(obj);
                return kotlin.l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m229invoke(@Nullable Object obj) {
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "-1331633462")) {
                    iSurgeon3.surgeon$dispatch("-1331633462", new Object[]{this, obj});
                } else {
                    this.this$0.w();
                }
            }
        });
    }

    @Override // com.aliexpress.android.aehome.modules.base.BaseHomeModule
    public final void h() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1423958435")) {
            iSurgeon.surgeon$dispatch("-1423958435", new Object[]{this});
            return;
        }
        this.e.b();
        this.c = null;
        this.d = null;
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
    @Override // com.aliexpress.android.aehome.modules.base.BaseHomeModule
    public final void m(@Nullable com.aliexpress.android.aehome.modules.base.b bVar) {
        String string;
        boolean z = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "324770726")) {
            iSurgeon.surgeon$dispatch("324770726", new Object[]{this, bVar});
            return;
        }
        fw.a aVar = bVar instanceof fw.a ? (fw.a) bVar : null;
        if (aVar == null) {
            return;
        }
        this.e.d(aVar.c());
        e eVar = this.c;
        if (eVar == null) {
            return;
        }
        JSONArray jSONArrayA = aVar.a();
        String strB = aVar.b();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-182875313")) {
            iSurgeon2.surgeon$dispatch("-182875313", new Object[]{this, jSONArrayA, strB});
        } else if (strB != null && strB.length() != 0) {
            int size = jSONArrayA.size();
            for (int i = 0; i < size; i++) {
                JSONObject jSONObject = jSONArrayA.getJSONObject(i);
                if (jSONObject != null && (string = jSONObject.getString("compName")) != null && string.equals("more_to_love_product_list")) {
                    jSONObject.put("snapshotDataTag", strB);
                    vw.e eVar2 = vw.e.a;
                    if (!eVar2.f()) {
                        break;
                    }
                    System.out.println((Object) "HomeFlowLog_New_RecommendModule: snapshotDataTag injected into more_to_love_product_list");
                    if (!eVar2.g()) {
                        break;
                    }
                    eVar2.a().add("snapshotDataTag injected into more_to_love_product_list");
                    break;
                }
            }
        }
        List<IAncItemModel> listD = eVar.d(jSONArrayA);
        List<IAncItemModel> list = listD;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (i.a(((IAncItemModel) it.next()).getViewTypeId(), "recommendTab")) {
                    z = true;
                    break;
                }
            }
        }
        k(Boolean.valueOf(z), "home.page.recommend.hasCategoryTabModel");
        if (listD.isEmpty()) {
            return;
        }
        k(listD, "home.page.recommend.floorsReady");
        vw.e eVar3 = vw.e.a;
        if (eVar3.f()) {
            String str = "parseFloorData returned " + listD.size() + " floors, hasCategoryTab=" + z + ", event published";
            StringBuilder sb = new StringBuilder("HomeFlowLog_New_RecommendModule: ");
            sb.append("parseFloorData returned " + listD.size() + " floors, hasCategoryTab=" + z + ", event published");
            System.out.println((Object) sb.toString());
            if (eVar3.g()) {
                eVar3.a().add(str);
            }
        }
    }

    @Nullable
    public final e r() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1484659750") ? (e) iSurgeon.surgeon$dispatch("1484659750", new Object[]{this}) : this.c;
    }

    @Nullable
    public final l<Integer, kotlin.l> s() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "948909101")) {
            return (l) iSurgeon.surgeon$dispatch("948909101", new Object[]{this});
        }
        return null;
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
    public final void t() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1908958173")) {
            iSurgeon.surgeon$dispatch("-1908958173", new Object[]{this});
            return;
        }
        e eVar = this.c;
        if (eVar == null) {
            if (vw.e.a.f()) {
                System.out.println((Object) "HomeFlowLog_New_RecommendModule: loadCachedFloors: bridge not ready");
                return;
            }
            return;
        }
        vw.e eVar2 = vw.e.a;
        if (eVar2.c() || x40.c.a.i("enableHomeRecommendCacheAsyncLoad", false)) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "607050802")) {
                iSurgeon2.surgeon$dispatch("607050802", new Object[]{this, eVar});
                return;
            }
            e0 e0VarE = e();
            if (e0VarE == null) {
                return;
            }
            kotlinx.coroutines.f.a(e0VarE, (z) null, (CoroutineStart) null, new RecommendModule$loadCachedFloorsAsync$1(this, this.e.a(), eVar, null), 3);
            return;
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "1513671221")) {
            iSurgeon3.surgeon$dispatch("1513671221", new Object[]{this, eVar});
            return;
        }
        List<IAncItemModel> listE = eVar.e();
        if (listE.isEmpty()) {
            if (eVar2.f()) {
                System.out.println((Object) "HomeFlowLog_New_RecommendModule: loadCachedFloorData returned empty, no cached floors");
                if (eVar2.g()) {
                    eVar2.a().add("loadCachedFloorData returned empty, no cached floors");
                    return;
                }
                return;
            }
            return;
        }
        k(listE, "home.page.recommend.cachedFloorsReady");
        if (eVar2.f()) {
            String str = "loadCachedFloorData returned " + listE.size() + " floors (cache)";
            StringBuilder sb = new StringBuilder("HomeFlowLog_New_RecommendModule: ");
            sb.append("loadCachedFloorData returned " + listE.size() + " floors (cache)");
            System.out.println((Object) sb.toString());
            if (eVar2.g()) {
                eVar2.a().add(str);
            }
        }
    }

    public final void u(int i, @Nullable JSONObject jSONObject, @Nullable String str, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1762188240")) {
            iSurgeon.surgeon$dispatch("-1762188240", new Object[]{this, Integer.valueOf(i), jSONObject, Boolean.valueOf(z), str});
            return;
        }
        e eVar = this.c;
        if (eVar == null) {
            return;
        }
        eVar.c(i, jSONObject, str, z);
        vw.e eVar2 = vw.e.a;
        if (eVar2.f()) {
            StringBuilder sb = new StringBuilder("onSubTabResult pos=");
            sb.append(i);
            sb.append(" refresh=");
            sb.append(z);
            sb.append(" hasData=");
            sb.append(jSONObject != null);
            sb.append(" err=");
            sb.append(str);
            String string = sb.toString();
            StringBuilder sb2 = new StringBuilder("HomeFlowLog_New_RecommendModule: ");
            StringBuilder sb3 = new StringBuilder("onSubTabResult pos=");
            sb3.append(i);
            sb3.append(" refresh=");
            sb3.append(z);
            sb3.append(" hasData=");
            sb3.append(jSONObject != null);
            sb3.append(" err=");
            sb3.append(str);
            sb2.append(sb3.toString());
            System.out.println((Object) sb2.toString());
            if (eVar2.g()) {
                eVar2.a().add(string);
            }
        }
    }

    public final void v(@Nullable nt.f fVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1345476131")) {
            iSurgeon.surgeon$dispatch("-1345476131", new Object[]{this, fVar});
            return;
        }
        e eVar = this.c;
        if (eVar == null) {
            if (vw.e.a.f()) {
                System.out.println((Object) "HomeFlowLog_New_RecommendModule: preloadSnapshotData: bridge not ready");
                return;
            }
            return;
        }
        eVar.g(fVar);
        vw.e eVar2 = vw.e.a;
        if (eVar2.f()) {
            String strConcat = "preloadSnapshotData invoked, source=".concat(fVar != null ? "precomputed" : "disk");
            StringBuilder sb = new StringBuilder("HomeFlowLog_New_RecommendModule: ");
            sb.append("preloadSnapshotData invoked, source=".concat(fVar != null ? "precomputed" : "disk"));
            System.out.println((Object) sb.toString());
            if (eVar2.g()) {
                eVar2.a().add(strConcat);
            }
        }
    }

    public final void w() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1561520807")) {
            iSurgeon.surgeon$dispatch("1561520807", new Object[]{this});
            return;
        }
        e eVar = this.c;
        if (eVar == null) {
            if (vw.e.a.f()) {
                System.out.println((Object) "HomeFlowLog_New_RecommendModule: saveSnapshotData: bridge not ready");
                return;
            }
            return;
        }
        eVar.f();
        vw.e eVar2 = vw.e.a;
        if (eVar2.f()) {
            System.out.println((Object) "HomeFlowLog_New_RecommendModule: saveSnapshotData invoked");
            if (eVar2.g()) {
                eVar2.a().add("saveSnapshotData invoked");
            }
        }
    }
}
