package com.aliexpress.android.aesearch.srp.module.buildin;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.z0;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.srp.module.buildin.types.BuildInFilterRefreshType;
import com.aliexpress.android.aesearch.srp.module.buildin.types.BuildInFilterType;
import com.aliexpress.android.aesearch.srp.page.SearchPageViewModel;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import com.aliexpress.framework.base.AEBasicFragment;
import com.aliexpress.service.nav.Nav;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Result;
import kotlin.collections.y;
import kotlin.l;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class BuildInFilterModule extends j00.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public e d;

    @Nullable
    public b e;
    public g f;
    public SearchPageViewModel g;

    @Nullable
    public kv1.a<l> h;

    @NotNull
    public final String c = "searchRefineFilters";

    @NotNull
    public final ArrayList i = new ArrayList();

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[BuildInFilterType.values().length];
            iArr[BuildInFilterType.MAIN_FILTER.ordinal()] = 1;
            iArr[BuildInFilterType.DROPDOWN.ordinal()] = 2;
            a = iArr;
        }
    }

    public static void p(BuildInFilterModule buildInFilterModule, Context context, String str, JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-39107105")) {
            iSurgeon.surgeon$dispatch("-39107105", new Object[]{buildInFilterModule, context, str, jSONObject});
            return;
        }
        kotlin.jvm.internal.i.f(buildInFilterModule, "this$0");
        int iHashCode = str.hashCode();
        if (iHashCode == -1372834830) {
            if (str.equals(FilterSearchRapidProperty.ACTION_CLOSE)) {
                v(buildInFilterModule);
                return;
            }
            return;
        }
        if (iHashCode == 1075544034) {
            if (str.equals(FilterSearchRapidProperty.ACTION_REFRESH)) {
                buildInFilterModule.w(jSONObject);
            }
        } else if (iHashCode == 1137362825 && str.equals(FilterSearchRapidProperty.ACTION_JUMP_LINK)) {
            String string = jSONObject != null ? jSONObject.getString(DialogData.ActionBtn.ACTION_URL) : null;
            if (string == null) {
                return;
            }
            g gVar = buildInFilterModule.f;
            if (gVar == null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
            gVar.e1(true);
            v(buildInFilterModule);
            Nav.d(context).z(string);
        }
    }

    public static final void q(BuildInFilterModule buildInFilterModule, kv1.l lVar) {
        buildInFilterModule.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1310975345")) {
            iSurgeon.surgeon$dispatch("-1310975345", new Object[]{buildInFilterModule, lVar});
            return;
        }
        buildInFilterModule.i.add(lVar);
        g gVar = buildInFilterModule.f;
        if (gVar == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        n00.b bVarW0 = gVar.W0();
        if (bVarW0 != null) {
            lVar.invoke(bVarW0);
        }
    }

    public static final void r(BuildInFilterModule buildInFilterModule, n00.b bVar) {
        buildInFilterModule.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1446178039")) {
            iSurgeon.surgeon$dispatch("1446178039", new Object[]{buildInFilterModule, bVar});
            return;
        }
        g gVar = buildInFilterModule.f;
        if (gVar == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        gVar.d1(bVar);
        Iterator it = y.i0(buildInFilterModule.i).iterator();
        while (it.hasNext()) {
            ((kv1.l) it.next()).invoke(bVar);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v3, types: [com.aliexpress.android.aesearch.srp.module.buildin.BuildInFilterModule$openWebView$1] */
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
    public static final void s(final BuildInFilterModule buildInFilterModule, n00.a aVar) {
        Object obj;
        String str;
        String string;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        Object obj2;
        buildInFilterModule.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-191863022")) {
            iSurgeon.surgeon$dispatch("-191863022", new Object[]{buildInFilterModule, aVar});
            return;
        }
        final e eVar = buildInFilterModule.d;
        if (eVar != null && eVar.g()) {
            g gVar = buildInFilterModule.f;
            if (gVar == null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
            gVar.c1(true);
            buildInFilterModule.h = aVar.e();
            if (!aVar.a().isEmpty()) {
                g gVar2 = buildInFilterModule.f;
                if (gVar2 == null) {
                    kotlin.jvm.internal.i.o("viewModel");
                    throw null;
                }
                gVar2.a1(aVar.a());
            }
            String strH = aVar.h();
            if (strH != null) {
                g gVar3 = buildInFilterModule.f;
                if (gVar3 == null) {
                    kotlin.jvm.internal.i.o("viewModel");
                    throw null;
                }
                gVar3.f1(strH);
            }
            int i = a.a[aVar.g().ordinal()];
            if (i == 1) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "2109859743")) {
                    iSurgeon2.surgeon$dispatch("2109859743", new Object[]{buildInFilterModule, aVar, eVar});
                    return;
                }
                g gVar4 = buildInFilterModule.f;
                if (gVar4 == null) {
                    kotlin.jvm.internal.i.o("viewModel");
                    throw null;
                }
                String strY0 = gVar4.Y0();
                if (strY0 == null || w.E(strY0)) {
                    eVar.m();
                    return;
                }
                eVar.n(aVar.b() + aVar.c(), aVar.b(), true);
                eVar.l();
                g gVar5 = buildInFilterModule.f;
                if (gVar5 == 0) {
                    kotlin.jvm.internal.i.o("viewModel");
                    throw null;
                }
                SearchPageViewModel searchPageViewModel = buildInFilterModule.g;
                if (searchPageViewModel == null) {
                    kotlin.jvm.internal.i.o("pageViewModel");
                    throw null;
                }
                gVar5.T0(searchPageViewModel.p1(), new kv1.l<n00.b, l>() { // from class: com.aliexpress.android.aesearch.srp.module.buildin.BuildInFilterModule$openWebView$1
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj3) {
                        invoke((n00.b) obj3);
                        return l.a;
                    }

                    public final void invoke(@NotNull n00.b bVar) {
                        ISurgeon iSurgeon3 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon3, "-716535050")) {
                            iSurgeon3.surgeon$dispatch("-716535050", new Object[]{this, bVar});
                            return;
                        }
                        kotlin.jvm.internal.i.f(bVar, "result");
                        if (eVar.g()) {
                            BuildInFilterModule.r(buildInFilterModule, bVar);
                        }
                    }
                });
                eVar.i(aVar.c(), aVar.b(), strY0);
                return;
            }
            if (i != 2) {
                return;
            }
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "60272890")) {
                iSurgeon3.surgeon$dispatch("60272890", new Object[]{buildInFilterModule, aVar, eVar});
                return;
            }
            eVar.n(aVar.b() + aVar.c(), aVar.b(), false);
            Object objD = aVar.d();
            if (objD == null) {
                eVar.m();
                return;
            }
            Object objF = aVar.f();
            ISurgeon iSurgeon4 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon4, "259855993")) {
                str = (String) iSurgeon4.surgeon$dispatch("259855993", new Object[]{buildInFilterModule, objF});
            } else {
                try {
                    JSONObject jSONObject3 = objF instanceof JSONObject ? (JSONObject) objF : null;
                    if (jSONObject3 == null || (jSONObject = jSONObject3.getJSONObject("style")) == null || (string = jSONObject.getString("tItemType")) == null || w.E(string)) {
                        string = null;
                    }
                    obj = Result.constructor-impl(string);
                } catch (Throwable th) {
                    obj = Result.constructor-impl(kotlin.g.a(th));
                }
                if (Result.isFailure-impl(obj)) {
                    obj = null;
                }
                str = (String) obj;
            }
            if (str == null) {
                eVar.m();
                return;
            }
            g gVar6 = buildInFilterModule.f;
            if (gVar6 == null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
            AHETemplateItem aHETemplateItem = gVar6.U0().get(str);
            if (aHETemplateItem == null) {
                eVar.m();
                return;
            }
            ISurgeon iSurgeon5 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon5, "459321030")) {
                jSONObject2 = (JSONObject) iSurgeon5.surgeon$dispatch("459321030", new Object[]{buildInFilterModule, aVar, objD});
            } else {
                if (!(objD instanceof d00.a) || (jSONObject2 = ((d00.a) objD).e()) == null) {
                    jSONObject2 = new JSONObject();
                }
                Object objF2 = aVar.f();
                JSONObject jSONObject4 = objF2 instanceof JSONObject ? (JSONObject) objF2 : null;
                if (jSONObject4 != null && (obj2 = jSONObject4.get("trace")) != null) {
                    jSONObject2.put("globalTrace", obj2);
                }
            }
            eVar.h(aHETemplateItem, jSONObject2);
        }
    }

    public static final void t(BuildInFilterModule buildInFilterModule) {
        buildInFilterModule.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "256410903")) {
            iSurgeon.surgeon$dispatch("256410903", new Object[]{buildInFilterModule});
            return;
        }
        e eVar = buildInFilterModule.d;
        if (eVar != null) {
            eVar.k();
        }
    }

    public static /* synthetic */ void v(BuildInFilterModule buildInFilterModule) {
        buildInFilterModule.u(BuildInFilterRefreshType.FILTER_ONLY);
    }

    @Override // j00.c
    @NotNull
    public final String e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "55548863") ? (String) iSurgeon.surgeon$dispatch("55548863", new Object[]{this}) : this.c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [com.aliexpress.android.aesearch.srp.module.buildin.BuildInFilterModule$onCreate$view$1] */
    /* JADX WARN: Type inference failed for: r11v0, types: [com.aliexpress.android.aesearch.srp.module.buildin.BuildInFilterModule$onCreate$view$2] */
    /* JADX WARN: Type inference failed for: r8v2, types: [com.aliexpress.android.aesearch.srp.module.buildin.BuildInFilterModule$onCreate$jsBridge$1] */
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
    @Override // j00.c
    public final void f(@NotNull final j00.d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1518860339")) {
            iSurgeon.surgeon$dispatch("-1518860339", new Object[]{this, dVar});
            return;
        }
        this.f = (g) new z0(dVar.c(), new g.a()).a(g.class);
        this.g = (SearchPageViewModel) new z0(dVar.c()).a(SearchPageViewModel.class);
        View viewD = dVar.d();
        ViewGroup viewGroup = viewD instanceof ViewGroup ? (ViewGroup) viewD : null;
        if (viewGroup == null) {
            return;
        }
        final Context context = viewGroup.getContext();
        kotlin.jvm.internal.i.e(context, "rootContainer.context");
        ISurgeon iSurgeon2 = $surgeonFlag;
        j jVar = new j(InstrumentAPI.support(iSurgeon2, "1373207223") ? (i) iSurgeon2.surgeon$dispatch("1373207223", new Object[]{this, context}) : new i() { // from class: com.aliexpress.android.aesearch.srp.module.buildin.c
            @Override // com.aliexpress.android.aesearch.srp.module.buildin.i
            public final void a(JSONObject jSONObject, String str) {
                BuildInFilterModule.p(this.a, context, str, jSONObject);
            }
        });
        Context context2 = viewGroup.getContext();
        kotlin.jvm.internal.i.e(context2, "rootContainer.context");
        this.d = new e(context2, viewGroup, dVar.a(), new kv1.a<Boolean>() { // from class: com.aliexpress.android.aesearch.srp.module.buildin.BuildInFilterModule$onCreate$view$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final Boolean m518invoke() {
                boolean z = false;
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "-1556174009")) {
                    return (Boolean) iSurgeon3.surgeon$dispatch("-1556174009", new Object[]{this});
                }
                AEBasicFragment aEBasicFragmentC = dVar.c();
                if (aEBasicFragmentC.isAdded() && !aEBasicFragmentC.isDetached()) {
                    z = true;
                }
                return Boolean.valueOf(z);
            }
        }, new kv1.a<l>() { // from class: com.aliexpress.android.aesearch.srp.module.buildin.BuildInFilterModule$onCreate$view$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m519invoke();
                return l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m519invoke() {
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "-1472397911")) {
                    iSurgeon3.surgeon$dispatch("-1472397911", new Object[]{this});
                } else {
                    BuildInFilterModule.v(this.this$0);
                }
            }
        }, jVar);
        g gVar = this.f;
        if (gVar == 0) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        b bVarS0 = gVar.S0(new kv1.a<String>() { // from class: com.aliexpress.android.aesearch.srp.module.buildin.BuildInFilterModule$onCreate$jsBridge$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            @Nullable
            public final String invoke() {
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "-245885853")) {
                    return (String) iSurgeon3.surgeon$dispatch("-245885853", new Object[]{this});
                }
                g gVar2 = this.this$0.f;
                if (gVar2 != null) {
                    return gVar2.V0();
                }
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
        }, new BuildInFilterModule$onCreate$jsBridge$2(this), new BuildInFilterModule$onCreate$jsBridge$3(this), new BuildInFilterModule$onCreate$jsBridge$4(this), new BuildInFilterModule$onCreate$jsBridge$5(this));
        this.e = bVarS0;
        bVarS0.b();
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-1566604018")) {
            iSurgeon3.surgeon$dispatch("-1566604018", new Object[]{this});
            return;
        }
        o("event_build_in_filter_open", new kv1.l<n00.a, l>() { // from class: com.aliexpress.android.aesearch.srp.module.buildin.BuildInFilterModule$subscribeEvents$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((n00.a) obj);
                return l.a;
            }

            public final void invoke(@Nullable n00.a aVar) {
                ISurgeon iSurgeon4 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon4, "-167807388")) {
                    iSurgeon4.surgeon$dispatch("-167807388", new Object[]{this, aVar});
                } else {
                    if (aVar == null) {
                        return;
                    }
                    BuildInFilterModule.s(this.this$0, aVar);
                }
            }
        });
        n("event_build_in_filter_close", new kv1.a<l>() { // from class: com.aliexpress.android.aesearch.srp.module.buildin.BuildInFilterModule$subscribeEvents$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m520invoke();
                return l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m520invoke() {
                ISurgeon iSurgeon4 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon4, "-1922432908")) {
                    iSurgeon4.surgeon$dispatch("-1922432908", new Object[]{this});
                } else {
                    BuildInFilterModule.v(this.this$0);
                }
            }
        });
        n("event_close_filter_window", new kv1.a<l>() { // from class: com.aliexpress.android.aesearch.srp.module.buildin.BuildInFilterModule$subscribeEvents$3
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m521invoke();
                return l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m521invoke() {
                ISurgeon iSurgeon4 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon4, "-1793350189")) {
                    iSurgeon4.surgeon$dispatch("-1793350189", new Object[]{this});
                } else {
                    BuildInFilterModule.v(this.this$0);
                }
            }
        });
        o("event_category_attr_id_updated", new kv1.l<String, l>() { // from class: com.aliexpress.android.aesearch.srp.module.buildin.BuildInFilterModule$subscribeEvents$4
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((String) obj);
                return l.a;
            }

            public final void invoke(@Nullable String str) {
                ISurgeon iSurgeon4 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon4, "2084359292")) {
                    iSurgeon4.surgeon$dispatch("2084359292", new Object[]{this, str});
                    return;
                }
                g gVar2 = this.this$0.f;
                if (gVar2 == null) {
                    kotlin.jvm.internal.i.o("viewModel");
                    throw null;
                }
                if (str == null || w.E(str)) {
                    str = null;
                }
                gVar2.b1(str);
            }
        });
    }

    @Override // j00.c
    public final void g() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1129356042")) {
            iSurgeon.surgeon$dispatch("-1129356042", new Object[]{this});
            return;
        }
        b bVar = this.e;
        if (bVar != null) {
            bVar.d();
        }
        this.e = null;
        this.d = null;
        this.i.clear();
        g gVar = this.f;
        if (gVar == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        gVar.d1(null);
        this.h = null;
    }

    @Override // j00.c
    public final void i() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-794279667")) {
            iSurgeon.surgeon$dispatch("-794279667", new Object[]{this});
            return;
        }
        g gVar = this.f;
        if (gVar == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        if (((f) gVar.X0().getValue()).b()) {
            g gVar2 = this.f;
            if (gVar2 == null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
            gVar2.e1(false);
            k(null, "event_page_refresh");
        }
    }

    public final void u(BuildInFilterRefreshType buildInFilterRefreshType) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-811637677")) {
            iSurgeon.surgeon$dispatch("-811637677", new Object[]{this, buildInFilterRefreshType});
            return;
        }
        g gVar = this.f;
        if (gVar == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        if (gVar.Z0()) {
            g gVar2 = this.f;
            if (gVar2 == null) {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
            gVar2.c1(false);
            if (buildInFilterRefreshType == BuildInFilterRefreshType.FULL_PAGE) {
                k(null, "event_page_refresh");
            }
            kv1.a<l> aVar = this.h;
            if (aVar != null) {
                aVar.invoke();
            }
            this.h = null;
            e eVar = this.d;
            if (eVar != null) {
                eVar.f();
            }
            this.i.clear();
            g gVar3 = this.f;
            if (gVar3 != null) {
                gVar3.d1(null);
            } else {
                kotlin.jvm.internal.i.o("viewModel");
                throw null;
            }
        }
    }

    public final void w(JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-769342328")) {
            iSurgeon.surgeon$dispatch("-769342328", new Object[]{this, jSONObject});
            return;
        }
        g gVar = this.f;
        if (gVar == null) {
            kotlin.jvm.internal.i.o("viewModel");
            throw null;
        }
        o00.a.C0172a c0172aP0 = gVar.P0(jSONObject);
        if (c0172aP0 == null) {
            return;
        }
        z10.i iVarA = c0172aP0.a();
        if (iVarA != null) {
            iVarA.h(AHEWrapperView.MODULE_NAME, "ChangeFromJson");
        }
        k(c0172aP0.a(), "event_page_refresh");
        k(null, "event_filter_applied");
        if (c0172aP0.c()) {
            v(this);
        }
    }
}
