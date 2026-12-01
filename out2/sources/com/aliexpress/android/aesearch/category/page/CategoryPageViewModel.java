package com.aliexpress.android.aesearch.category.page;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.e0;
import androidx.lifecycle.v0;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.category.types.CategoryLoadStatus;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/aliexpress/android/aesearch/category/page/CategoryPageViewModel;", "Landroidx/lifecycle/v0;", "<init>", "()V", "harness-ae-category_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class CategoryPageViewModel extends v0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final e0<hx.i> a = new e0<>(new hx.i(0));

    @NotNull
    public final e0<hx.n> b;

    @NotNull
    public final e0 c;

    @NotNull
    public final e0<hx.n> d;

    @NotNull
    public final e0 e;

    @NotNull
    public final e0<hx.n> f;

    @NotNull
    public final e0 g;

    @Nullable
    public a h;
    public boolean i;
    public boolean j;
    public boolean k;
    public boolean l;
    public boolean m;
    public boolean n;
    public boolean o;

    @Nullable
    public hx.b p;

    @Nullable
    public JSONObject q;

    public CategoryPageViewModel() {
        e0<hx.n> e0Var = new e0<>();
        this.b = e0Var;
        this.c = e0Var;
        e0<hx.n> e0Var2 = new e0<>();
        this.d = e0Var2;
        this.e = e0Var2;
        e0<hx.n> e0Var3 = new e0<>();
        this.f = e0Var3;
        this.g = e0Var3;
    }

    public static final void N0(CategoryPageViewModel categoryPageViewModel, String str) {
        boolean z = false;
        categoryPageViewModel.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1329005918")) {
            iSurgeon.surgeon$dispatch("-1329005918", new Object[]{categoryPageViewModel, str});
            return;
        }
        if (categoryPageViewModel.k) {
            hx.b bVar = categoryPageViewModel.p;
            if (!categoryPageViewModel.m || bVar == null) {
                return;
            }
            bVar.q(categoryPageViewModel.q);
            bVar.o(!categoryPageViewModel.n);
            if (categoryPageViewModel.n && categoryPageViewModel.q == null) {
                z = true;
            }
            bVar.p(z);
            bVar.r("3");
            boolean z2 = categoryPageViewModel.o;
            categoryPageViewModel.o = true;
            hx.n nVar = new hx.n(bVar, str);
            if (z2 || categoryPageViewModel.j || categoryPageViewModel.i) {
                categoryPageViewModel.f.m(nVar);
                return;
            }
            categoryPageViewModel.d.m(nVar);
            e0<hx.i> e0Var = categoryPageViewModel.a;
            hx.i iVar = (hx.i) e0Var.d();
            e0Var.m(iVar != null ? hx.i.a(iVar, CategoryLoadStatus.LOADED, 13) : null);
        }
    }

    public static final void O0(CategoryPageViewModel categoryPageViewModel) {
        categoryPageViewModel.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1355565502")) {
            iSurgeon.surgeon$dispatch("-1355565502", new Object[]{categoryPageViewModel});
            return;
        }
        if (categoryPageViewModel.k && categoryPageViewModel.l && !categoryPageViewModel.j) {
            e0<hx.i> e0Var = categoryPageViewModel.a;
            hx.i iVar = (hx.i) e0Var.d();
            e0Var.m(iVar != null ? hx.i.a(iVar, CategoryLoadStatus.ERROR, 29) : null);
        }
    }

    public static final void P0(CategoryPageViewModel categoryPageViewModel, hx.b bVar, String str) {
        categoryPageViewModel.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1999164576")) {
            iSurgeon.surgeon$dispatch("-1999164576", new Object[]{categoryPageViewModel, bVar, str});
            return;
        }
        bVar.r("2");
        categoryPageViewModel.b.m(new hx.n(bVar, str));
        e0<hx.i> e0Var = categoryPageViewModel.a;
        hx.i iVar = (hx.i) e0Var.d();
        e0Var.m(iVar != null ? hx.i.a(iVar, CategoryLoadStatus.LOADED, 13) : null);
    }

    public final void S0(@NotNull a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-686088261")) {
            iSurgeon.surgeon$dispatch("-686088261", new Object[]{this, aVar});
        } else {
            kotlin.jvm.internal.i.f(aVar, "loader");
            this.h = aVar;
        }
    }

    @NotNull
    public final LiveData<hx.n> T0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2087488883") ? (LiveData) iSurgeon.surgeon$dispatch("2087488883", new Object[]{this}) : this.c;
    }

    @NotNull
    public final LiveData<hx.n> U0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-327309178") ? (LiveData) iSurgeon.surgeon$dispatch("-327309178", new Object[]{this}) : this.g;
    }

    @NotNull
    public final LiveData<hx.n> V0() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1769844999") ? (LiveData) iSurgeon.surgeon$dispatch("1769844999", new Object[]{this}) : this.e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v1, types: [com.aliexpress.android.aesearch.category.page.CategoryPageViewModel$startRequest$3] */
    /* JADX WARN: Type inference failed for: r14v1, types: [com.aliexpress.android.aesearch.category.page.CategoryPageViewModel$startRequest$1] */
    /* JADX WARN: Type inference failed for: r8v0, types: [com.aliexpress.android.aesearch.category.page.CategoryPageViewModel$startRequest$2] */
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
    public final void W0(@NotNull String str, @NotNull final String str2, @Nullable String str3, @NotNull Map map, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-305319982")) {
            iSurgeon.surgeon$dispatch("-305319982", new Object[]{this, str, str2, Boolean.valueOf(z), map, str3});
            return;
        }
        kotlin.jvm.internal.i.f(str, "pageKey");
        kotlin.jvm.internal.i.f(str2, "selectedTab");
        kotlin.jvm.internal.i.f(map, "extraParams");
        a aVar = this.h;
        if (aVar == 0) {
            return;
        }
        this.i = z;
        this.m = false;
        this.n = false;
        this.o = false;
        this.j = false;
        this.k = false;
        this.l = false;
        this.p = null;
        this.q = null;
        if (z) {
            this.k = true;
        } else {
            aVar.c(str, str2, new kv1.l<hx.b, kotlin.l>() { // from class: com.aliexpress.android.aesearch.category.page.CategoryPageViewModel$startRequest$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((hx.b) obj);
                    return kotlin.l.a;
                }

                public final void invoke(@Nullable hx.b bVar) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "1338772354")) {
                        iSurgeon2.surgeon$dispatch("1338772354", new Object[]{this, bVar});
                        return;
                    }
                    if (bVar != null) {
                        CategoryPageViewModel categoryPageViewModel = this.this$0;
                        categoryPageViewModel.j = true;
                        CategoryPageViewModel.P0(categoryPageViewModel, bVar, str2);
                    }
                    CategoryPageViewModel categoryPageViewModel2 = this.this$0;
                    categoryPageViewModel2.k = true;
                    CategoryPageViewModel.N0(categoryPageViewModel2, str2);
                    CategoryPageViewModel.O0(this.this$0);
                }
            });
        }
        aVar.b(str, str2, map, str3, new kv1.l<hx.b, kotlin.l>() { // from class: com.aliexpress.android.aesearch.category.page.CategoryPageViewModel$startRequest$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((hx.b) obj);
                return kotlin.l.a;
            }

            public final void invoke(@Nullable hx.b bVar) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1458892227")) {
                    iSurgeon2.surgeon$dispatch("1458892227", new Object[]{this, bVar});
                    return;
                }
                if (bVar == null) {
                    CategoryPageViewModel categoryPageViewModel = this.this$0;
                    categoryPageViewModel.l = true;
                    CategoryPageViewModel.O0(categoryPageViewModel);
                } else {
                    CategoryPageViewModel categoryPageViewModel2 = this.this$0;
                    categoryPageViewModel2.p = bVar;
                    categoryPageViewModel2.m = true;
                    CategoryPageViewModel.N0(categoryPageViewModel2, str2);
                }
            }
        });
        aVar.a(str2, new kv1.l<JSONObject, kotlin.l>() { // from class: com.aliexpress.android.aesearch.category.page.CategoryPageViewModel$startRequest$3
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((JSONObject) obj);
                return kotlin.l.a;
            }

            public final void invoke(@Nullable JSONObject jSONObject) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1082584112")) {
                    iSurgeon2.surgeon$dispatch("-1082584112", new Object[]{this, jSONObject});
                    return;
                }
                CategoryPageViewModel categoryPageViewModel = this.this$0;
                categoryPageViewModel.q = jSONObject;
                categoryPageViewModel.n = true;
                CategoryPageViewModel.N0(categoryPageViewModel, str2);
            }
        });
    }
}
