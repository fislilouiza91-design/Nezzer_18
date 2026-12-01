package com.aliexpress.android.aesearch.srp.module.aipanel;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import androidx.lifecycle.z0;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.srp.page.SearchPageViewModel;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.i;
import kotlin.l;
import kotlinx.coroutines.e0;
import kotlinx.coroutines.flow.FlowKt__TransformKt$filterNotNull$;
import kotlinx.coroutines.flow.FlowKt__TransformKt$onEach$;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class AiGuidePanelModule extends j00.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final String c = "deepInsight";
    public AiGuidePanelViewModel d;
    public SearchPageViewModel e;

    @Nullable
    public AiGuidePanelView f;

    @Nullable
    public LinearLayout g;

    @Nullable
    public String h;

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
    public static final void p(AiGuidePanelModule aiGuidePanelModule, String str) {
        aiGuidePanelModule.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1096638312")) {
            iSurgeon.surgeon$dispatch("1096638312", new Object[]{aiGuidePanelModule, str});
            return;
        }
        AiGuidePanelViewModel aiGuidePanelViewModel = aiGuidePanelModule.d;
        if (aiGuidePanelViewModel == null) {
            i.o("viewModel");
            throw null;
        }
        g gVarG1 = aiGuidePanelViewModel.g1(str);
        if (!(gVarG1 instanceof g.b)) {
            if (gVarG1 instanceof g.a) {
                g.a aVar = (g.a) gVarG1;
                ke.i.E("Page_ProductList", "Page_DeepInsight_AIfilter_clk", "a1z65.productlist.aifilter.keywords", aVar.a());
                String str2 = aiGuidePanelModule.h;
                aiGuidePanelModule.h = null;
                AiGuidePanelView aiGuidePanelView = aiGuidePanelModule.f;
                if (aiGuidePanelView != null) {
                    aiGuidePanelView.updateKeywordSelection(null, str2);
                }
                aVar.b().h(AHEWrapperView.MODULE_NAME, "ChangeFromAIRapid");
                aiGuidePanelModule.k(aVar.b(), "event_page_refresh");
                aiGuidePanelModule.k(null, "event_ai_guide_term_sync");
                aiGuidePanelModule.k(new i10.a(InitSecurityBridge.BLANK_STRING), "ai_query_update");
                AiGuidePanelViewModel aiGuidePanelViewModel2 = aiGuidePanelModule.d;
                if (aiGuidePanelViewModel2 != null) {
                    aiGuidePanelViewModel2.U0(null);
                    return;
                } else {
                    i.o("viewModel");
                    throw null;
                }
            }
            return;
        }
        g.b bVar = (g.b) gVarG1;
        Map<String, String> mapB = bVar.b();
        if (mapB != null) {
            ke.i.E("Page_ProductList", "Page_DeepInsight_AIfilter_clk", "a1z65.productlist.aifilter.keywords", mapB);
        }
        ke.i.E("Page_ProductList", "Page_DeepInsight_AIfilter_clk", "a1z65.productlist.aifilter.keywords", bVar.a());
        String str3 = aiGuidePanelModule.h;
        aiGuidePanelModule.h = bVar.d();
        AiGuidePanelView aiGuidePanelView2 = aiGuidePanelModule.f;
        if (aiGuidePanelView2 != null) {
            aiGuidePanelView2.updateKeywordSelection(bVar.d(), str3);
        }
        z10.i iVarC = bVar.c();
        if (iVarC != null) {
            iVarC.h(AHEWrapperView.MODULE_NAME, "ChangeFromAIRapid");
            aiGuidePanelModule.k(iVarC, "event_page_refresh");
        }
        aiGuidePanelModule.k(bVar.d(), "event_ai_guide_term_sync");
        AiGuidePanelViewModel aiGuidePanelViewModel3 = aiGuidePanelModule.d;
        if (aiGuidePanelViewModel3 == null) {
            i.o("viewModel");
            throw null;
        }
        aiGuidePanelModule.k(new i10.a(aiGuidePanelViewModel3.Y0(bVar.d())), "ai_query_update");
        AiGuidePanelViewModel aiGuidePanelViewModel4 = aiGuidePanelModule.d;
        if (aiGuidePanelViewModel4 != null) {
            aiGuidePanelViewModel4.U0(null);
        } else {
            i.o("viewModel");
            throw null;
        }
    }

    public static final void q(final AiGuidePanelModule aiGuidePanelModule, f.b bVar, j00.d dVar) {
        final AiGuidePanelView aiGuidePanelView;
        aiGuidePanelModule.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-765543199")) {
            iSurgeon.surgeon$dispatch("-765543199", new Object[]{aiGuidePanelModule, bVar, dVar});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1217789623")) {
            aiGuidePanelView = (AiGuidePanelView) iSurgeon2.surgeon$dispatch("-1217789623", new Object[]{aiGuidePanelModule, dVar});
        } else {
            AiGuidePanelView aiGuidePanelView2 = aiGuidePanelModule.f;
            if (aiGuidePanelView2 == null) {
                Context context = dVar.d().getContext();
                i.e(context, "context.rootView.context");
                aiGuidePanelView2 = new AiGuidePanelView(context, null, 2, null);
                LinearLayout linearLayout = aiGuidePanelModule.g;
                if (linearLayout != null) {
                    linearLayout.addView(aiGuidePanelView2, 1);
                }
                AiGuidePanelViewModel aiGuidePanelViewModel = aiGuidePanelModule.d;
                if (aiGuidePanelViewModel == null) {
                    i.o("viewModel");
                    throw null;
                }
                aiGuidePanelView2.bind(aiGuidePanelViewModel, new kv1.a<l>() { // from class: com.aliexpress.android.aesearch.srp.module.aipanel.AiGuidePanelModule$ensurePanelView$2$1
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    {
                        super(0);
                    }

                    public /* bridge */ /* synthetic */ Object invoke() {
                        m478invoke();
                        return l.a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m478invoke() {
                        ISurgeon iSurgeon3 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon3, "91589899")) {
                            iSurgeon3.surgeon$dispatch("91589899", new Object[]{this});
                            return;
                        }
                        AiGuidePanelViewModel aiGuidePanelViewModel2 = this.this$0.d;
                        if (aiGuidePanelViewModel2 != null) {
                            aiGuidePanelViewModel2.U0(null);
                        } else {
                            i.o("viewModel");
                            throw null;
                        }
                    }
                }, new kv1.l<String, l>() { // from class: com.aliexpress.android.aesearch.srp.module.aipanel.AiGuidePanelModule$ensurePanelView$2$2
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    {
                        super(1);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((String) obj);
                        return l.a;
                    }

                    public final void invoke(@NotNull String str) {
                        ISurgeon iSurgeon3 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon3, "-1546627660")) {
                            iSurgeon3.surgeon$dispatch("-1546627660", new Object[]{this, str});
                        } else {
                            i.f(str, "term");
                            AiGuidePanelModule.p(this.this$0, str);
                        }
                    }
                }, new kv1.l<String, l>() { // from class: com.aliexpress.android.aesearch.srp.module.aipanel.AiGuidePanelModule$ensurePanelView$2$3
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    {
                        super(1);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((String) obj);
                        return l.a;
                    }

                    public final void invoke(@NotNull String str) {
                        ISurgeon iSurgeon3 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon3, "-1535311533")) {
                            iSurgeon3.surgeon$dispatch("-1535311533", new Object[]{this, str});
                            return;
                        }
                        i.f(str, "term");
                        AiGuidePanelViewModel aiGuidePanelViewModel2 = this.this$0.d;
                        if (aiGuidePanelViewModel2 != null) {
                            ke.i.e("Page_ProductList", "Page_DeepInsight_AIfilter_exp", "a1z65.productlist.aifilter.keywords", aiGuidePanelViewModel2.T0(str));
                        } else {
                            i.o("viewModel");
                            throw null;
                        }
                    }
                });
                AiGuidePanelViewModel aiGuidePanelViewModel2 = aiGuidePanelModule.d;
                if (aiGuidePanelViewModel2 == null) {
                    i.o("viewModel");
                    throw null;
                }
                aiGuidePanelView2.loadAiLogo(aiGuidePanelViewModel2.W0());
                aiGuidePanelModule.f = aiGuidePanelView2;
            }
            aiGuidePanelView = aiGuidePanelView2;
        }
        AiGuidePanelViewModel aiGuidePanelViewModel3 = aiGuidePanelModule.d;
        if (aiGuidePanelViewModel3 == null) {
            i.o("viewModel");
            throw null;
        }
        qz.c cVarX0 = aiGuidePanelViewModel3.X0();
        if (cVarX0 == null) {
            return;
        }
        AiGuidePanelViewModel aiGuidePanelViewModel4 = aiGuidePanelModule.d;
        if (aiGuidePanelViewModel4 == null) {
            i.o("viewModel");
            throw null;
        }
        int iA1 = aiGuidePanelViewModel4.a1();
        String strA = bVar.a();
        if (strA != null) {
            AiGuidePanelViewModel aiGuidePanelViewModel5 = aiGuidePanelModule.d;
            if (aiGuidePanelViewModel5 == null) {
                i.o("viewModel");
                throw null;
            }
            ke.i.E("Page_ProductList", "Page_DeepInsight_entry_clk", "a1z65.productlist.aifilter.entry", aiGuidePanelViewModel5.P0(strA));
        }
        if (!bVar.b()) {
            aiGuidePanelView.playCollapseAnimation(iA1, new kv1.a<l>() { // from class: com.aliexpress.android.aesearch.srp.module.aipanel.AiGuidePanelModule$handleTogglePanel$4
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m481invoke();
                    return l.a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m481invoke() {
                    ISurgeon iSurgeon3 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon3, "-1994184775")) {
                        iSurgeon3.surgeon$dispatch("-1994184775", new Object[]{this});
                        return;
                    }
                    AiGuidePanelViewModel aiGuidePanelViewModel6 = this.this$0.d;
                    if (aiGuidePanelViewModel6 == null) {
                        i.o("viewModel");
                        throw null;
                    }
                    aiGuidePanelViewModel6.f1();
                    this.this$0.k(Boolean.TRUE, "event_ai_panel_state_changed");
                }
            }, new kv1.a<l>() { // from class: com.aliexpress.android.aesearch.srp.module.aipanel.AiGuidePanelModule$handleTogglePanel$5
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m482invoke();
                    return l.a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m482invoke() {
                    ISurgeon iSurgeon3 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon3, "-1865102056")) {
                        iSurgeon3.surgeon$dispatch("-1865102056", new Object[]{this});
                        return;
                    }
                    AiGuidePanelViewModel aiGuidePanelViewModel6 = this.this$0.d;
                    if (aiGuidePanelViewModel6 == null) {
                        i.o("viewModel");
                        throw null;
                    }
                    aiGuidePanelViewModel6.e1(false);
                    this.this$0.k(l.a, "event_ai_panel_collapsed");
                }
            });
            return;
        }
        AiGuidePanelViewModel aiGuidePanelViewModel6 = aiGuidePanelModule.d;
        if (aiGuidePanelViewModel6 == null) {
            i.o("viewModel");
            throw null;
        }
        if (!aiGuidePanelViewModel6.V0()) {
            AiGuidePanelViewModel aiGuidePanelViewModel7 = aiGuidePanelModule.d;
            if (aiGuidePanelViewModel7 == null) {
                i.o("viewModel");
                throw null;
            }
            ke.i.e("Page_ProductList", "Page_DeepInsight_main_exp", "a1z65.productlist.aifilter.content", aiGuidePanelViewModel7.S0());
        }
        AiGuidePanelViewModel aiGuidePanelViewModel8 = aiGuidePanelModule.d;
        if (aiGuidePanelViewModel8 == null) {
            i.o("viewModel");
            throw null;
        }
        if (aiGuidePanelViewModel8.d1()) {
            aiGuidePanelView.showBackground();
        }
        List<qz.a> listB = cVarX0.b();
        AiGuidePanelViewModel aiGuidePanelViewModel9 = aiGuidePanelModule.d;
        if (aiGuidePanelViewModel9 == null) {
            i.o("viewModel");
            throw null;
        }
        aiGuidePanelView.loadContentBlocks(listB, aiGuidePanelViewModel9.Z0());
        aiGuidePanelView.playExpandAnimation(iA1, new kv1.a<l>() { // from class: com.aliexpress.android.aesearch.srp.module.aipanel.AiGuidePanelModule$handleTogglePanel$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m479invoke();
                return l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m479invoke() {
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "2042617083")) {
                    iSurgeon3.surgeon$dispatch("2042617083", new Object[]{this});
                    return;
                }
                AiGuidePanelViewModel aiGuidePanelViewModel10 = this.this$0.d;
                if (aiGuidePanelViewModel10 == null) {
                    i.o("viewModel");
                    throw null;
                }
                aiGuidePanelViewModel10.f1();
                aiGuidePanelView.showBackground();
                this.this$0.k(Boolean.FALSE, "event_ai_panel_state_changed");
            }
        }, new kv1.a<l>() { // from class: com.aliexpress.android.aesearch.srp.module.aipanel.AiGuidePanelModule$handleTogglePanel$3
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m480invoke();
                return l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m480invoke() {
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "-2123267494")) {
                    iSurgeon3.surgeon$dispatch("-2123267494", new Object[]{this});
                    return;
                }
                AiGuidePanelViewModel aiGuidePanelViewModel10 = this.this$0.d;
                if (aiGuidePanelViewModel10 != null) {
                    aiGuidePanelViewModel10.e1(true);
                } else {
                    i.o("viewModel");
                    throw null;
                }
            }
        });
    }

    @Override // j00.c
    @NotNull
    public final String e() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1815743787") ? (String) iSurgeon.surgeon$dispatch("1815743787", new Object[]{this}) : this.c;
    }

    @Override // j00.c
    public final void f(@NotNull j00.d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1762451487")) {
            iSurgeon.surgeon$dispatch("-1762451487", new Object[]{this, dVar});
            return;
        }
        this.d = (AiGuidePanelViewModel) new z0(dVar.c(), new AiGuidePanelViewModel.a()).a(AiGuidePanelViewModel.class);
        this.e = (SearchPageViewModel) new z0(dVar.c()).a(SearchPageViewModel.class);
        this.g = (LinearLayout) new iy.a(dVar.d()).b(2131364588);
        o("event_ai_panel_open_request", new kv1.l<String, l>() { // from class: com.aliexpress.android.aesearch.srp.module.aipanel.AiGuidePanelModule$onCreate$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((String) obj);
                return l.a;
            }

            public final void invoke(@Nullable String str) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1182414423")) {
                    iSurgeon2.surgeon$dispatch("-1182414423", new Object[]{this, str});
                    return;
                }
                AiGuidePanelViewModel aiGuidePanelViewModel = this.this$0.d;
                if (aiGuidePanelViewModel != null) {
                    aiGuidePanelViewModel.U0(str);
                } else {
                    i.o("viewModel");
                    throw null;
                }
            }
        });
        o("event_ai_guide_term_sync", new kv1.l<String, l>() { // from class: com.aliexpress.android.aesearch.srp.module.aipanel.AiGuidePanelModule$onCreate$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((String) obj);
                return l.a;
            }

            public final void invoke(@Nullable String str) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1171098296")) {
                    iSurgeon2.surgeon$dispatch("-1171098296", new Object[]{this, str});
                    return;
                }
                AiGuidePanelViewModel aiGuidePanelViewModel = this.this$0.d;
                if (aiGuidePanelViewModel != null) {
                    aiGuidePanelViewModel.j1(str);
                } else {
                    i.o("viewModel");
                    throw null;
                }
            }
        });
        AiGuidePanelViewModel aiGuidePanelViewModel = this.d;
        if (aiGuidePanelViewModel == null) {
            i.o("viewModel");
            throw null;
        }
        FlowKt__TransformKt$onEach$.inlined.unsafeTransform.1 r5 = new FlowKt__TransformKt$onEach$.inlined.unsafeTransform.1(new FlowKt__TransformKt$filterNotNull$.inlined.unsafeTransform.1(aiGuidePanelViewModel.b1()), new AiGuidePanelModule$onCreate$3(this, dVar, null));
        e0 e0VarD = d();
        i.c(e0VarD);
        kotlinx.coroutines.flow.e.d(r5, e0VarD);
    }

    @Override // j00.c
    public final void g() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1436063734")) {
            iSurgeon.surgeon$dispatch("-1436063734", new Object[]{this});
            return;
        }
        AiGuidePanelView aiGuidePanelView = this.f;
        if (aiGuidePanelView != null) {
            aiGuidePanelView.cancelAnimations();
        }
        this.f = null;
        this.g = null;
    }

    @Override // j00.c
    public final void m(@Nullable wx.b bVar) {
        JSONObject jSONObjectY0;
        j00.d dVarC;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-903951956")) {
            iSurgeon.surgeon$dispatch("-903951956", new Object[]{this, bVar});
            return;
        }
        com.aliexpress.android.aesearch.srp.module.appbar.aifilter.e eVar = bVar instanceof com.aliexpress.android.aesearch.srp.module.appbar.aifilter.e ? (com.aliexpress.android.aesearch.srp.module.appbar.aifilter.e) bVar : null;
        if (eVar == null || (jSONObjectY0 = eVar.y0()) == null) {
            return;
        }
        AiGuidePanelViewModel aiGuidePanelViewModel = this.d;
        if (aiGuidePanelViewModel == null) {
            i.o("viewModel");
            throw null;
        }
        qz.c cVarH1 = aiGuidePanelViewModel.h1(jSONObjectY0);
        if (cVarH1 == null || !cVarH1.e() || (dVarC = c()) == null) {
            return;
        }
        View viewB = new iy.a(dVarC.d()).b(2131366230);
        int height = viewB != null ? viewB.getHeight() : 0;
        int i = dVarC.d().getContext().getResources().getDisplayMetrics().heightPixels;
        AiGuidePanelViewModel aiGuidePanelViewModel2 = this.d;
        if (aiGuidePanelViewModel2 == null) {
            i.o("viewModel");
            throw null;
        }
        SearchPageViewModel searchPageViewModel = this.e;
        if (searchPageViewModel == null) {
            i.o("pageViewModel");
            throw null;
        }
        String strN1 = searchPageViewModel.n1();
        SearchPageViewModel searchPageViewModel2 = this.e;
        if (searchPageViewModel2 == null) {
            i.o("pageViewModel");
            throw null;
        }
        aiGuidePanelViewModel2.c1(cVarH1, eVar, strN1, searchPageViewModel2.a1(), height, i);
        AiGuidePanelViewModel aiGuidePanelViewModel3 = this.d;
        if (aiGuidePanelViewModel3 == null) {
            i.o("viewModel");
            throw null;
        }
        aiGuidePanelViewModel3.m1();
        if (cVarH1.d()) {
            AiGuidePanelViewModel aiGuidePanelViewModel4 = this.d;
            if (aiGuidePanelViewModel4 != null) {
                aiGuidePanelViewModel4.i1();
            } else {
                i.o("viewModel");
                throw null;
            }
        }
    }
}
