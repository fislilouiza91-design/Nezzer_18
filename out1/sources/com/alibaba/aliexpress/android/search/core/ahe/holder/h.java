package com.alibaba.aliexpress.android.search.core.ahe.holder;

import android.content.Context;
import android.util.Log;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.ahe.android.hybridengine.AHERootView;
import com.ahe.android.hybridengine.feature.snapshot.model.AHESnapshotModel;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.ahe.jscore.sdk.module.AHEJSConstants;
import com.alibaba.aliexpress.android.search.core.ahe.srp.AHEListBean;
import com.alibaba.aliexpress.android.search.core.net.bean.BaseSearchBean;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.pojo.IAncItemModel;
import com.aliexpress.component.ahe.snapshot.view.AHESnapshotImageView;
import com.taobao.android.ultron.common.model.IDMComponent;
import com.taobao.android.ultron.datamodel.imp.DMComponent;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@SourceDebugExtension({"SMAP\nMTLSnapShotManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MTLSnapShotManager.kt\ncom/alibaba/aliexpress/android/search/core/ahe/holder/MTLSnapShotManager\n+ 2 SearchFlowLog.kt\ncom/alibaba/aliexpress/android/search/util/log/SearchFlowLog\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,228:1\n24#2,4:229\n1#3:233\n*S KotlinDebug\n*F\n+ 1 MTLSnapShotManager.kt\ncom/alibaba/aliexpress/android/search/core/ahe/holder/MTLSnapShotManager\n*L\n94#1:229,4\n*E\n"})
public final class h {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public FrameLayout f6874a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public w8.a<?> f6875b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public r8.c f6876c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public a f6877d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public nt.c f6878e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f6879f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public b f6880g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    public AHERootView f6881h;

    public final class a implements mt.d {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final FrameLayout f6882a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f6883b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        public AHESnapshotImageView f6884c;

        /* JADX INFO: renamed from: com.alibaba.aliexpress.android.search.core.ahe.holder.h$a$a, reason: collision with other inner class name */
        public static final class C0062a implements ac0.a {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ h f6886a;

            public C0062a(h hVar) {
                this.f6886a = hVar;
            }

            public final void a(@Nullable AHESnapshotModel aHESnapshotModel) {
                ac0.a aVarO;
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1486905275")) {
                    iSurgeon.surgeon$dispatch("1486905275", new Object[]{this, aHESnapshotModel});
                    return;
                }
                nt.c cVar = this.f6886a.f6878e;
                if (cVar == null || (aVarO = cVar.o()) == null) {
                    return;
                }
                aVarO.a(aHESnapshotModel);
            }
        }

        public a(FrameLayout frameLayout) {
            this.f6882a = frameLayout;
        }

        public static void a(AHESnapshotImageView aHESnapshotImageView, a aVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2114127902")) {
                iSurgeon.surgeon$dispatch("-2114127902", new Object[]{aHESnapshotImageView, aVar});
                return;
            }
            kotlin.jvm.internal.i.f(aHESnapshotImageView, "$it");
            kotlin.jvm.internal.i.f(aVar, "this$0");
            if (aHESnapshotImageView.getParent() != null) {
                aVar.f6882a.removeView(aHESnapshotImageView);
                aVar.f6884c = null;
            }
        }

        public final boolean g() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "554684965")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("554684965", new Object[]{this})).booleanValue();
            }
            nt.c cVar = h.this.f6878e;
            if (cVar != null) {
                return cVar.g();
            }
            return false;
        }

        public final void h(boolean z10) {
            AHESnapshotImageView aHESnapshotImageView;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1922553261")) {
                iSurgeon.surgeon$dispatch("1922553261", new Object[]{this, Boolean.valueOf(z10)});
            } else {
                if (!z10 || (aHESnapshotImageView = this.f6884c) == null) {
                    return;
                }
                aHESnapshotImageView.onAppear();
            }
        }

        public final void i(@NotNull ViewGroup viewGroup, @NotNull JSONObject jSONObject) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1628982410")) {
                iSurgeon.surgeon$dispatch("1628982410", new Object[]{this, viewGroup, jSONObject});
                return;
            }
            kotlin.jvm.internal.i.f(viewGroup, "root");
            if (this.f6884c == null) {
                FrameLayout frameLayout = this.f6882a;
                frameLayout.removeAllViews();
                Context context = frameLayout.getContext();
                kotlin.jvm.internal.i.e(context, "itemView.context");
                AHESnapshotImageView aHESnapshotImageView = new AHESnapshotImageView(context);
                this.f6884c = aHESnapshotImageView;
                h hVar = h.this;
                nt.c cVar = hVar.f6878e;
                aHESnapshotImageView.setActionInterface(cVar != null ? cVar.l() : null);
                AHESnapshotImageView aHESnapshotImageView2 = this.f6884c;
                kotlin.jvm.internal.i.c(aHESnapshotImageView2);
                nt.c cVar2 = hVar.f6878e;
                aHESnapshotImageView2.setDisplayListener(cVar2 != null ? cVar2.o() : null);
                frameLayout.addView(this.f6884c);
                AHESnapshotImageView aHESnapshotImageView3 = this.f6884c;
                kotlin.jvm.internal.i.c(aHESnapshotImageView3);
                aHESnapshotImageView3.setDisplayListener(new C0062a(hVar));
            }
            AHESnapshotImageView aHESnapshotImageView4 = this.f6884c;
            kotlin.jvm.internal.i.c(aHESnapshotImageView4);
            aHESnapshotImageView4.setImageModel(jSONObject);
        }

        public final boolean isSnapShot() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "828550558")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("828550558", new Object[]{this})).booleanValue();
            }
            return this.f6883b && g();
        }

        public final void j(boolean z10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1980216136")) {
                iSurgeon.surgeon$dispatch("-1980216136", new Object[]{this, Boolean.valueOf(z10)});
            } else {
                this.f6883b = z10;
            }
        }

        public final void k() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1366287755")) {
                iSurgeon.surgeon$dispatch("-1366287755", new Object[]{this});
            }
        }

        public final void l() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1583422237")) {
                iSurgeon.surgeon$dispatch("1583422237", new Object[]{this});
                return;
            }
            AHESnapshotImageView aHESnapshotImageView = this.f6884c;
            if (aHESnapshotImageView != null) {
                aHESnapshotImageView.onAppear();
            }
        }

        public final void m() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1283505998")) {
                iSurgeon.surgeon$dispatch("1283505998", new Object[]{this});
                return;
            }
            AHESnapshotImageView aHESnapshotImageView = this.f6884c;
            if (aHESnapshotImageView != null) {
                this.f6882a.post(new g(aHESnapshotImageView, this, 0));
            }
        }
    }

    @SourceDebugExtension({"SMAP\nMTLSnapShotManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MTLSnapShotManager.kt\ncom/alibaba/aliexpress/android/search/core/ahe/holder/MTLSnapShotManager$SnapshotInterfaceImpl\n+ 2 SearchFlowLog.kt\ncom/alibaba/aliexpress/android/search/util/log/SearchFlowLog\n*L\n1#1,228:1\n24#2,4:229\n24#2,4:233\n*S KotlinDebug\n*F\n+ 1 MTLSnapShotManager.kt\ncom/alibaba/aliexpress/android/search/core/ahe/holder/MTLSnapShotManager$SnapshotInterfaceImpl\n*L\n137#1:229,4\n151#1:233,4\n*E\n"})
    public class b implements x4.c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final IAncItemModel f6887a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ h f6888b;

        public b(@NotNull h hVar, IAncItemModel iAncItemModel) {
            AHEListBean aHEListBeanN0;
            kotlin.jvm.internal.i.f(iAncItemModel, "model");
            this.f6888b = hVar;
            this.f6887a = iAncItemModel;
            r8.c cVar = hVar.f6876c;
            if (cVar == null || (aHEListBeanN0 = cVar.N0()) == null) {
                return;
            }
            aHEListBeanN0.getProductId();
        }

        @Override // x4.c
        @NotNull
        public final String a() {
            AHETemplateItem aHETemplateItem;
            String str;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-302382658")) {
                return (String) iSurgeon.surgeon$dispatch("-302382658", new Object[]{this});
            }
            StringBuilder sb2 = new StringBuilder();
            h hVar = this.f6888b;
            AHERootView aHERootView = hVar.f6881h;
            sb2.append((aHERootView == null || (aHETemplateItem = aHERootView.getAHETemplateItem()) == null || (str = aHETemplateItem.name) == null) ? null : str.toString());
            sb2.append('_');
            sb2.append(hVar.d());
            return sb2.toString();
        }

        /* JADX WARN: Code duplicated, block: B:23:0x004b  */
        @Override // x4.c
        public final boolean b() {
            boolean z10;
            boolean z11 = false;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "326522431")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("326522431", new Object[]{this})).booleanValue();
            }
            h hVar = this.f6888b;
            w8.a<?> aVarC = hVar.c();
            w9.b searchResult = aVarC != null ? aVarC.getSearchResult() : null;
            ia.d dVar = searchResult instanceof ia.d ? (ia.d) searchResult : null;
            if (dVar != null ? dVar.k() : false) {
                z10 = false;
            } else {
                nt.c cVar = hVar.f6878e;
                if (cVar != null ? cVar.Q1(this.f6887a) : false) {
                    z10 = true;
                } else {
                    z10 = false;
                }
            }
            if (z10) {
                if ((dVar != null && dVar.a() == 0) && hVar.d() < 6 && za.a.f17434a.p()) {
                    z11 = true;
                }
            }
            if (!tb.a.f16105a.a() && !Log.isLoggable("SearchFlowLog", 2)) {
                return z11;
            }
            hVar.d();
            return z11;
        }

        @Override // x4.c
        public final void c() {
            AHETemplateItem aHETemplateItem;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1809851609")) {
                iSurgeon.surgeon$dispatch("-1809851609", new Object[]{this});
                return;
            }
            h hVar = this.f6888b;
            hVar.f6877d.m();
            nt.e eVar = nt.e.a;
            AHERootView aHERootView = hVar.f6881h;
            String str = (aHERootView == null || (aHETemplateItem = aHERootView.getAHETemplateItem()) == null) ? null : aHETemplateItem.name;
            if (str == null) {
                str = CodeInputView.EMPTY_TEXT;
            }
            eVar.j(1, str);
        }

        @Override // x4.c
        public final void d(@Nullable JSONObject jSONObject, boolean z10) {
            AHETemplateItem aHETemplateItem;
            AHETemplateItem aHETemplateItem2;
            String str;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1324011366")) {
                iSurgeon.surgeon$dispatch("1324011366", new Object[]{this, jSONObject, Boolean.valueOf(z10)});
                return;
            }
            boolean zA = tb.a.f16105a.a();
            h hVar = this.f6888b;
            if (zA || Log.isLoggable("SearchFlowLog", 2)) {
                hVar.d();
                Objects.toString(hVar.f6876c);
            }
            Object data = this.f6887a.getData();
            String str2 = null;
            IDMComponent iDMComponent = data instanceof IDMComponent ? (IDMComponent) data : null;
            JSONObject data2 = iDMComponent != null ? iDMComponent.getData() : null;
            String str3 = CodeInputView.EMPTY_TEXT;
            if (jSONObject != null) {
                StringBuilder sb2 = new StringBuilder();
                AHERootView aHERootView = hVar.f6881h;
                sb2.append((aHERootView == null || (aHETemplateItem2 = aHERootView.getAHETemplateItem()) == null || (str = aHETemplateItem2.name) == null) ? null : str.toString());
                sb2.append('_');
                sb2.append(hVar.d());
                jSONObject.put("id", sb2.toString());
                String string = data2 != null ? data2.getString("floor_version") : null;
                if (string == null) {
                    string = CodeInputView.EMPTY_TEXT;
                }
                jSONObject.put("floor_version", string);
                r8.c cVar = hVar.f6876c;
                BaseSearchBean bean = cVar != null ? cVar.getBean() : null;
                AHEListBean aHEListBean = bean instanceof AHEListBean ? (AHEListBean) bean : null;
                jSONObject.put("floorName", aHEListBean != null ? aHEListBean.getTemplateName() : null);
                jSONObject.put("isAHESP", Boolean.TRUE);
            }
            if (jSONObject != null && data2 != null) {
                data2.putAll(jSONObject);
            }
            if (jSONObject != null) {
                r8.c cVar2 = hVar.f6876c;
                BaseSearchBean bean2 = cVar2 != null ? cVar2.getBean() : null;
                AHEListBean aHEListBean2 = bean2 instanceof AHEListBean ? (AHEListBean) bean2 : null;
                jSONObject.put("productId", (Object) (aHEListBean2 != null ? aHEListBean2.getProductId() : null));
            }
            nt.c cVar3 = hVar.f6878e;
            if (cVar3 != null) {
                cVar3.c1(jSONObject, z10, hVar.d());
            }
            nt.e eVar = nt.e.a;
            AHERootView aHERootView2 = hVar.f6881h;
            if (aHERootView2 != null && (aHETemplateItem = aHERootView2.getAHETemplateItem()) != null) {
                str2 = aHETemplateItem.name;
            }
            if (str2 != null) {
                str3 = str2;
            }
            eVar.j(2, str3);
        }
    }

    public final void a(@Nullable AHERootView aHERootView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "319065387")) {
            iSurgeon.surgeon$dispatch("319065387", new Object[]{this, aHERootView});
        } else {
            this.f6881h = aHERootView;
        }
    }

    /* JADX WARN: Code duplicated, block: B:57:0x00fd  */
    public final boolean b() {
        boolean zBooleanValue;
        JSONObject data;
        JSONObject data2;
        JSONObject data3;
        AHEListBean aHEListBeanN0;
        JSONObject model;
        AHEListBean aHEListBeanN1;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1017666218")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1017666218", new Object[]{this})).booleanValue();
        }
        r8.c cVar = this.f6876c;
        if (cVar == null) {
            return false;
        }
        Object data4 = cVar.getData();
        if ((data4 instanceof IDMComponent ? (IDMComponent) data4 : null) == null) {
            JSONObject jSONObject = new JSONObject();
            StringBuilder sb2 = new StringBuilder();
            r8.c cVar2 = this.f6876c;
            sb2.append((cVar2 == null || (aHEListBeanN1 = cVar2.N0()) == null) ? null : aHEListBeanN1.getTemplateName());
            sb2.append('_');
            sb2.append(this.f6879f);
            jSONObject.put("id", (Object) sb2.toString());
            r8.c cVar3 = this.f6876c;
            jSONObject.put("p4p", (cVar3 == null || (aHEListBeanN0 = cVar3.N0()) == null || (model = aHEListBeanN0.getModel()) == null) ? null : model.getJSONObject("p4p"));
            DMComponent dMComponent = new DMComponent(jSONObject, AHEJSConstants.MODULE_AHE, new JSONObject(), (Map) null);
            r8.c cVar4 = this.f6876c;
            if (cVar4 != null) {
                cVar4.S0(dMComponent);
            }
        }
        r8.c cVar5 = this.f6876c;
        kotlin.jvm.internal.i.c(cVar5);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "524063141")) {
            zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("524063141", new Object[]{this, cVar5})).booleanValue();
        } else if (this.f6881h == null) {
            Object data5 = cVar5.getData();
            DMComponent dMComponent2 = data5 instanceof DMComponent ? (DMComponent) data5 : null;
            if ((dMComponent2 == null || (data2 = dMComponent2.getData()) == null) ? false : kotlin.jvm.internal.i.a(data2.getBoolean("isAHESP"), Boolean.TRUE)) {
                Object data6 = cVar5.getData();
                DMComponent dMComponent3 = data6 instanceof DMComponent ? (DMComponent) data6 : null;
                if ((dMComponent3 == null || (data = dMComponent3.getData()) == null) ? false : kotlin.jvm.internal.i.a(data.getBoolean("isSPBind"), Boolean.TRUE)) {
                    zBooleanValue = false;
                } else {
                    zBooleanValue = true;
                }
            } else {
                zBooleanValue = false;
            }
        } else {
            zBooleanValue = false;
        }
        if (!zBooleanValue) {
            r8.c cVar6 = this.f6876c;
            Object data7 = cVar6 != null ? cVar6.getData() : null;
            DMComponent dMComponent4 = data7 instanceof DMComponent ? (DMComponent) data7 : null;
            data3 = dMComponent4 != null ? dMComponent4.getData() : null;
            if (data3 == null) {
                data3 = new JSONObject();
            }
            data3.put("isBind", Boolean.TRUE);
            return false;
        }
        a aVar = this.f6877d;
        aVar.j(true);
        r8.c cVar7 = this.f6876c;
        Object data8 = cVar7 != null ? cVar7.getData() : null;
        DMComponent dMComponent5 = data8 instanceof DMComponent ? (DMComponent) data8 : null;
        data3 = dMComponent5 != null ? dMComponent5.getData() : null;
        if (data3 == null) {
            data3 = new JSONObject();
        }
        aVar.i(this.f6874a, data3);
        data3.put("isSPBind", Boolean.TRUE);
        aVar.l();
        if (!tb.a.f16105a.a() && !Log.isLoggable("SearchFlowLog", 2)) {
            return true;
        }
        data3.getString(AHESnapshotModel.KEY_FILE_PATH);
        return true;
    }

    @Nullable
    public final w8.a<?> c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1358790056") ? (w8.a) iSurgeon.surgeon$dispatch("1358790056", new Object[]{this}) : this.f6875b;
    }

    public final int d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "95667360") ? ((Integer) iSurgeon.surgeon$dispatch("95667360", new Object[]{this})).intValue() : this.f6879f;
    }

    @Nullable
    public final b e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1311774591")) {
            return (b) iSurgeon.surgeon$dispatch("1311774591", new Object[]{this});
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-450798057") ? ((Boolean) iSurgeon2.surgeon$dispatch("-450798057", new Object[]{this})).booleanValue() : true) {
            r8.c cVar = this.f6876c;
            this.f6880g = cVar != null ? new b(this, cVar) : null;
        }
        return this.f6880g;
    }

    public final void f(@Nullable nt.c cVar, @NotNull w8.a<?> aVar, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1294744774")) {
            iSurgeon.surgeon$dispatch("1294744774", new Object[]{this, cVar, aVar, Integer.valueOf(i10)});
            return;
        }
        kotlin.jvm.internal.i.f(aVar, "item");
        this.f6878e = cVar;
        this.f6879f = i10;
        this.f6875b = aVar;
        this.f6876c = aVar instanceof r8.c ? (r8.c) aVar : null;
        AHEListBean aHEListBeanN0 = aVar.N0();
        if (aHEListBeanN0 != null) {
            aHEListBeanN0.getProductId();
        }
    }
}
