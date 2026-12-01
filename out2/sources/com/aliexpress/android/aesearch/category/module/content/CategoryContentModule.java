package com.aliexpress.android.aesearch.category.module.content;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.z0;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.category.usecase.CategoryEventCoordinator;
import com.aliexpress.android.aesearch.category.usecase.t0;
import com.aliexpress.android.aesearch.category.usecase.w0;
import kotlinx.coroutines.e0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class CategoryContentModule extends ey.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final boolean c;

    @Nullable
    public ViewPager2 d;

    @Nullable
    public a e;
    public int f = -1;

    @Nullable
    public cx.c g;

    @Nullable
    public CategoryEventCoordinator h;

    public static final class a extends ViewPager2.i {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        public final void c(int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2123662730")) {
                iSurgeon.surgeon$dispatch("-2123662730", new Object[]{this, Integer.valueOf(i)});
            } else {
                CategoryContentModule.o(CategoryContentModule.this, i);
            }
        }
    }

    public CategoryContentModule(boolean z) {
        this.c = z;
    }

    public static void m(CategoryContentModule categoryContentModule, String str, JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2122938394")) {
            iSurgeon.surgeon$dispatch("-2122938394", new Object[]{categoryContentModule, str, jSONObject});
            return;
        }
        kotlin.jvm.internal.i.f(categoryContentModule, "this$0");
        kotlin.jvm.internal.i.f(str, "name");
        categoryContentModule.i(jSONObject, str);
    }

    public static void n(CategoryContentModule categoryContentModule, JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1050355498")) {
            iSurgeon.surgeon$dispatch("-1050355498", new Object[]{categoryContentModule, jSONObject});
            return;
        }
        kotlin.jvm.internal.i.f(categoryContentModule, "this$0");
        if (jSONObject != null) {
            categoryContentModule.i(new xw.e(jSONObject), "category_promise_update");
        }
    }

    public static final void o(CategoryContentModule categoryContentModule, int i) {
        categoryContentModule.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1895661008")) {
            iSurgeon.surgeon$dispatch("1895661008", new Object[]{categoryContentModule, Integer.valueOf(i)});
        } else {
            if (i == categoryContentModule.f) {
                return;
            }
            categoryContentModule.f = i;
            categoryContentModule.i(new xw.c(i), "category_page_selected");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [com.aliexpress.android.aesearch.category.module.content.CategoryContentModule$assembleEventCoordinator$effects$1] */
    /* JADX WARN: Type inference failed for: r5v3, types: [com.aliexpress.android.aesearch.category.module.content.CategoryContentModule$onCreate$1] */
    /* JADX WARN: Type inference failed for: r9v0, types: [com.aliexpress.android.aesearch.category.module.content.CategoryContentModule$assembleFilterModule$panel$1] */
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
    @Override // ey.b
    public final void d(@NotNull ey.c cVar) {
        cx.c cVar2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "760279636")) {
            iSurgeon.surgeon$dispatch("760279636", new Object[]{this, cVar});
            return;
        }
        final f fVar = (f) new z0(cVar.c()).a(f.class);
        fVar.f1(new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.aesearch.category.module.content.CategoryContentModule$onCreate$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m303invoke();
                return kotlin.l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m303invoke() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "951931692")) {
                    iSurgeon2.surgeon$dispatch("951931692", new Object[]{this});
                } else {
                    this.this$0.i(null, "category_child_pull_refresh");
                }
            }
        });
        fVar.d1(cVar.a());
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "704083450")) {
            cVar2 = (cx.c) iSurgeon2.surgeon$dispatch("704083450", new Object[]{this, cVar, fVar});
        } else {
            fVar.g1(new d(this));
            yw.a aVar = new yw.a(new com.aliexpress.android.aesearch.category.usecase.e(new c(this)));
            fVar.e1(aVar);
            cVar2 = new cx.c(cVar.c().getActivity(), cVar.a(), aVar, new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.aesearch.category.module.content.CategoryContentModule$assembleFilterModule$panel$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m302invoke();
                    return kotlin.l.a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m302invoke() {
                    ISurgeon iSurgeon3 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon3, "241644017")) {
                        iSurgeon3.surgeon$dispatch("241644017", new Object[]{this});
                    } else {
                        fVar.Y0();
                    }
                }
            });
            this.g = cVar2;
        }
        cx.c cVar3 = cVar2;
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "1137832024")) {
            iSurgeon3.surgeon$dispatch("1137832024", new Object[]{this, cVar, fVar, cVar3});
        } else {
            e0 e0VarC = c();
            if (e0VarC != null) {
                Context activity = cVar.c().getActivity();
                if (activity == null) {
                    activity = cVar.d().getContext();
                }
                Context context = activity;
                kotlin.jvm.internal.i.e(context, "hostContext");
                CategoryEventCoordinator categoryEventCoordinator = new CategoryEventCoordinator(cVar.b(), e0VarC, new t0(), new com.aliexpress.android.aesearch.category.usecase.z0(), new CategoryEventEffectsImpl(context, cVar.a(), cVar3, fVar, new kv1.a<Integer>() { // from class: com.aliexpress.android.aesearch.category.module.content.CategoryContentModule$assembleEventCoordinator$effects$1
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    {
                        super(0);
                    }

                    @NotNull
                    /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
                    public final Integer m301invoke() {
                        ISurgeon iSurgeon4 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon4, "1606687528")) {
                            return (Integer) iSurgeon4.surgeon$dispatch("1606687528", new Object[]{this});
                        }
                        ViewPager2 viewPager2 = this.this$0.d;
                        return Integer.valueOf(viewPager2 != null ? viewPager2.getCurrentItem() : 0);
                    }
                }, cVar.b()));
                categoryEventCoordinator.j();
                this.h = categoryEventCoordinator;
            }
        }
        ViewGroup viewGroup = (ViewGroup) new iy.a(cVar.d()).b(2131362648);
        if (viewGroup == null) {
            return;
        }
        View viewInflate = LayoutInflater.from(cVar.d().getContext()).inflate(2131560098, viewGroup, false);
        viewGroup.removeAllViews();
        viewGroup.addView(viewInflate);
        final e eVar = new e(cVar.c(), this.c);
        kotlin.jvm.internal.i.e(viewInflate, "view");
        ViewPager2 viewPager2B = new iy.a(viewInflate).b(2131362649);
        if (viewPager2B != null) {
            viewPager2B.setAdapter(eVar);
            viewPager2B.setUserInputEnabled(false);
            viewPager2B.setOffscreenPageLimit(3);
            a aVar2 = new a();
            viewPager2B.registerOnPageChangeCallback(aVar2);
            this.e = aVar2;
        } else {
            viewPager2B = null;
        }
        this.d = viewPager2B;
        l("category_tabs_ready", new kv1.l<xw.h, kotlin.l>() { // from class: com.aliexpress.android.aesearch.category.module.content.CategoryContentModule$onCreate$3
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((xw.h) obj);
                return kotlin.l.a;
            }

            public final void invoke(@Nullable xw.h hVar) {
                hx.n nVarA;
                ISurgeon iSurgeon4 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon4, "-1758996528")) {
                    iSurgeon4.surgeon$dispatch("-1758996528", new Object[]{this, hVar});
                    return;
                }
                if (hVar == null || (nVarA = hVar.a()) == null) {
                    return;
                }
                e eVar2 = eVar;
                f fVar2 = fVar;
                eVar2.x(nVarA.b().e().size());
                fVar2.Z0(nVarA);
            }
        });
        l("category_tab_selected", new kv1.l<xw.g, kotlin.l>() { // from class: com.aliexpress.android.aesearch.category.module.content.CategoryContentModule$onCreate$4
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((xw.g) obj);
                return kotlin.l.a;
            }

            public final void invoke(@Nullable xw.g gVar) {
                ISurgeon iSurgeon4 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon4, "-1910338404")) {
                    iSurgeon4.surgeon$dispatch("-1910338404", new Object[]{this, gVar});
                    return;
                }
                if (gVar != null) {
                    f fVar2 = fVar;
                    CategoryContentModule categoryContentModule = this;
                    w0.a(fVar2.X0());
                    ViewPager2 viewPager2 = categoryContentModule.d;
                    if (viewPager2 != null) {
                        viewPager2.setCurrentItem(gVar.a(), false);
                    }
                }
            }
        });
        fVar.U0().f(cVar.c(), new b(this, 0));
    }

    @Override // ey.b
    public final void e() {
        ViewPager2 viewPager2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "890465943")) {
            iSurgeon.surgeon$dispatch("890465943", new Object[]{this});
            return;
        }
        CategoryEventCoordinator categoryEventCoordinator = this.h;
        if (categoryEventCoordinator != null) {
            categoryEventCoordinator.k();
        }
        this.h = null;
        a aVar = this.e;
        if (aVar != null && (viewPager2 = this.d) != null) {
            viewPager2.unregisterOnPageChangeCallback(aVar);
        }
        this.e = null;
        ViewPager2 viewPager3 = this.d;
        if (viewPager3 != null) {
            viewPager3.setAdapter((RecyclerView.Adapter) null);
        }
        this.d = null;
        cx.c cVar = this.g;
        if (cVar != null) {
            cVar.e();
        }
        this.g = null;
    }
}
