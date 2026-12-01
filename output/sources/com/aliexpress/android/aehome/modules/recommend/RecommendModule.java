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
import kotlinx.coroutines.e0;
import kv1.l;
import lz.e;
import lz.f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class RecommendModule extends BaseHomeModule {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public e f17797c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public ANCContainerView f17798d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final com.aliexpress.android.aehome.modules.recommend.a f17799e = new com.aliexpress.android.aehome.modules.recommend.a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final a f17800f = new a();

    public static final class a implements f {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // lz.f
        public final void a(int i12, @NotNull Map<String, ? extends JSONObject> params) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-722927849")) {
                iSurgeon.surgeon$dispatch("-722927849", new Object[]{this, Integer.valueOf(i12), params});
            } else {
                i.f(params, "params");
                RecommendModule.this.k(new fw.b(i12, params, true), "home.page.recommend.subTabRequest");
            }
        }

        @Override // lz.f
        public final void b(int i12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1066670332")) {
                iSurgeon.surgeon$dispatch("-1066670332", new Object[]{this, Integer.valueOf(i12)});
                return;
            }
            RecommendModule recommendModule = RecommendModule.this;
            l<Integer, kotlin.l> lVarS = recommendModule.s();
            if (lVarS != null) {
                lVarS.invoke(Integer.valueOf(i12));
            }
            recommendModule.k(Integer.valueOf(i12), "home.page.recommend.tabSelected");
        }

        @Override // lz.f
        public final void c(int i12, @NotNull Map<String, ? extends JSONObject> params) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-714783871")) {
                iSurgeon.surgeon$dispatch("-714783871", new Object[]{this, Integer.valueOf(i12), params});
            } else {
                i.f(params, "params");
                RecommendModule.this.k(new fw.b(i12, params, false), "home.page.recommend.subTabRequest");
            }
        }

        @Override // lz.f
        public final void d(@NotNull String str, @NotNull st.a<?> delegate) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "188080619")) {
                iSurgeon.surgeon$dispatch("188080619", new Object[]{this, str, delegate});
                return;
            }
            i.f(delegate, "delegate");
            ANCContainerView aNCContainerView = RecommendModule.this.f17798d;
            if (aNCContainerView == null) {
                if (vw.e.f71779a.f()) {
                    System.out.println((Object) d.c("ANC container not available, delegate ", str, " skipped", new StringBuilder("HomeFlowLog_New_RecommendModule: ")));
                    return;
                }
                return;
            }
            aNCContainerView.getAdapterHelper().n(delegate, str);
            vw.e eVar = vw.e.f71779a;
            if (eVar.f()) {
                String strConcat = "Recommend delegate registered: ".concat(str);
                System.out.println((Object) ("HomeFlowLog_New_RecommendModule: " + "Recommend delegate registered: ".concat(str)));
                if (eVar.g()) {
                    eVar.a().add(strConcat);
                }
            }
        }
    }

    public static e.a q(RecommendModule this$0) {
        AEBasicFragment aEBasicFragmentD;
        Context context;
        e eVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "117337498")) {
            return (e.a) iSurgeon.surgeon$dispatch("117337498", new Object[]{this$0});
        }
        i.f(this$0, "this$0");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-2068182023")) {
            return (e.a) iSurgeon2.surgeon$dispatch("-2068182023", new Object[]{this$0});
        }
        c cVarD = this$0.d();
        if (cVarD == null || (aEBasicFragmentD = cVarD.d()) == null || (context = aEBasicFragmentD.getContext()) == null || (eVar = this$0.f17797c) == null) {
            return null;
        }
        return eVar.a(context);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v8, types: [com.aliexpress.android.aehome.modules.recommend.b] */
    @Override // com.aliexpress.android.aehome.modules.base.BaseHomeModule
    public final void g(@NotNull c context) {
        qw.b bVar;
        qw.b bVar2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-782705348")) {
            iSurgeon.surgeon$dispatch("-782705348", new Object[]{this, context});
            return;
        }
        i.f(context, "context");
        vw.e eVar = vw.e.f71779a;
        if (eVar.f()) {
            System.out.println((Object) "HomeFlowLog_New_RecommendModule: onCreate enter");
            if (eVar.g()) {
                eVar.a().add("onCreate enter");
            }
        }
        ANCContainerView aNCContainerView = (ANCContainerView) context.e().findViewById(2131363792);
        this.f17798d = aNCContainerView;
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
        this.f17797c = iRecommendModuleService.createBridge(context.d(), "appJustForYouNew", this.f17800f);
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
                        return RecommendModule.q(this.f17807a);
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

            @Override // kv1.l
            public /* bridge */ /* synthetic */ kotlin.l invoke(Object obj) {
                invoke2(obj);
                return kotlin.l.f58020a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@Nullable Object obj) {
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
        this.f17799e.b();
        this.f17797c = null;
        this.f17798d = null;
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
        boolean z12 = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "324770726")) {
            iSurgeon.surgeon$dispatch("324770726", new Object[]{this, bVar});
            return;
        }
        fw.a aVar = bVar instanceof fw.a ? (fw.a) bVar : null;
        if (aVar == null) {
            return;
        }
        this.f17799e.d(aVar.c());
        e eVar = this.f17797c;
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
            for (int i12 = 0; i12 < size; i12++) {
                JSONObject jSONObject = jSONArrayA.getJSONObject(i12);
                if (jSONObject != null && (string = jSONObject.getString("compName")) != null && string.equals("more_to_love_product_list")) {
                    jSONObject.put("snapshotDataTag", (Object) strB);
                    vw.e eVar2 = vw.e.f71779a;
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
                    z12 = true;
                    break;
                }
            }
        }
        k(Boolean.valueOf(z12), "home.page.recommend.hasCategoryTabModel");
        if (listD.isEmpty()) {
            return;
        }
        k(listD, "home.page.recommend.floorsReady");
        vw.e eVar3 = vw.e.f71779a;
        if (eVar3.f()) {
            String str = "parseFloorData returned " + listD.size() + " floors, hasCategoryTab=" + z12 + ", event published";
            StringBuilder sb2 = new StringBuilder("HomeFlowLog_New_RecommendModule: ");
            sb2.append("parseFloorData returned " + listD.size() + " floors, hasCategoryTab=" + z12 + ", event published");
            System.out.println((Object) sb2.toString());
            if (eVar3.g()) {
                eVar3.a().add(str);
            }
        }
    }

    @Nullable
    public final e r() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1484659750") ? (e) iSurgeon.surgeon$dispatch("1484659750", new Object[]{this}) : this.f17797c;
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
        e eVar = this.f17797c;
        if (eVar == null) {
            if (vw.e.f71779a.f()) {
                System.out.println((Object) "HomeFlowLog_New_RecommendModule: loadCachedFloors: bridge not ready");
                return;
            }
            return;
        }
        vw.e eVar2 = vw.e.f71779a;
        if (eVar2.c() || x40.c.f72747a.i("enableHomeRecommendCacheAsyncLoad", false)) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "607050802")) {
                iSurgeon2.surgeon$dispatch("607050802", new Object[]{this, eVar});
                return;
            }
            e0 e0VarE = e();
            if (e0VarE == null) {
                return;
            }
            kotlinx.coroutines.f.a(e0VarE, null, null, new RecommendModule$loadCachedFloorsAsync$1(this, this.f17799e.a(), eVar, null), 3);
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
            StringBuilder sb2 = new StringBuilder("HomeFlowLog_New_RecommendModule: ");
            sb2.append("loadCachedFloorData returned " + listE.size() + " floors (cache)");
            System.out.println((Object) sb2.toString());
            if (eVar2.g()) {
                eVar2.a().add(str);
            }
        }
    }

    public final void u(int i12, @Nullable JSONObject jSONObject, @Nullable String str, boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1762188240")) {
            iSurgeon.surgeon$dispatch("-1762188240", new Object[]{this, Integer.valueOf(i12), jSONObject, Boolean.valueOf(z12), str});
            return;
        }
        e eVar = this.f17797c;
        if (eVar == null) {
            return;
        }
        eVar.c(i12, jSONObject, str, z12);
        vw.e eVar2 = vw.e.f71779a;
        if (eVar2.f()) {
            StringBuilder sb2 = new StringBuilder("onSubTabResult pos=");
            sb2.append(i12);
            sb2.append(" refresh=");
            sb2.append(z12);
            sb2.append(" hasData=");
            sb2.append(jSONObject != null);
            sb2.append(" err=");
            sb2.append(str);
            String string = sb2.toString();
            StringBuilder sb3 = new StringBuilder("HomeFlowLog_New_RecommendModule: ");
            StringBuilder sb4 = new StringBuilder("onSubTabResult pos=");
            sb4.append(i12);
            sb4.append(" refresh=");
            sb4.append(z12);
            sb4.append(" hasData=");
            sb4.append(jSONObject != null);
            sb4.append(" err=");
            sb4.append(str);
            sb3.append(sb4.toString());
            System.out.println((Object) sb3.toString());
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
        e eVar = this.f17797c;
        if (eVar == null) {
            if (vw.e.f71779a.f()) {
                System.out.println((Object) "HomeFlowLog_New_RecommendModule: preloadSnapshotData: bridge not ready");
                return;
            }
            return;
        }
        eVar.g(fVar);
        vw.e eVar2 = vw.e.f71779a;
        if (eVar2.f()) {
            String strConcat = "preloadSnapshotData invoked, source=".concat(fVar != null ? "precomputed" : "disk");
            StringBuilder sb2 = new StringBuilder("HomeFlowLog_New_RecommendModule: ");
            sb2.append("preloadSnapshotData invoked, source=".concat(fVar != null ? "precomputed" : "disk"));
            System.out.println((Object) sb2.toString());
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
        e eVar = this.f17797c;
        if (eVar == null) {
            if (vw.e.f71779a.f()) {
                System.out.println((Object) "HomeFlowLog_New_RecommendModule: saveSnapshotData: bridge not ready");
                return;
            }
            return;
        }
        eVar.f();
        vw.e eVar2 = vw.e.f71779a;
        if (eVar2.f()) {
            System.out.println((Object) "HomeFlowLog_New_RecommendModule: saveSnapshotData invoked");
            if (eVar2.g()) {
                eVar2.a().add("saveSnapshotData invoked");
            }
        }
    }
}
