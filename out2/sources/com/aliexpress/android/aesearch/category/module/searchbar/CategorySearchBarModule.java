package com.aliexpress.android.aesearch.category.module.searchbar;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.view.ViewGroup;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.service.searchbar.ISearchBarModuleService;
import com.aliexpress.android.aesearch.service.searchbar.SearchBarOptions;
import ey.b;
import ey.c;
import kotlin.Pair;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class CategorySearchBarModule extends b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final kv1.a<SearchBarOptions> c;

    @Nullable
    public mz.a d;

    public static final class a implements mz.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ Context a;

        public a(Context context) {
            this.a = context;
        }

        @Override // mz.b
        public final boolean a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "563156051")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("563156051", new Object[]{this})).booleanValue();
            }
            Context context = this.a;
            Activity activity = context instanceof Activity ? (Activity) context : null;
            if (activity != null) {
                activity.finish();
            }
            return true;
        }

        @Override // mz.b
        public final boolean b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1025525027") ? ((Boolean) iSurgeon.surgeon$dispatch("-1025525027", new Object[]{this})).booleanValue() : mz.b.a.c(this);
        }

        @Override // mz.b
        public final boolean c(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-675041506") ? ((Boolean) iSurgeon.surgeon$dispatch("-675041506", new Object[]{this, str})).booleanValue() : mz.b.a.d(this, str);
        }

        @Override // mz.b
        public final boolean d() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1341989952") ? ((Boolean) iSurgeon.surgeon$dispatch("-1341989952", new Object[]{this, null})).booleanValue() : mz.b.a.b(this);
        }

        @Override // mz.b
        public final boolean e() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1640445487") ? ((Boolean) iSurgeon.surgeon$dispatch("-1640445487", new Object[]{this})).booleanValue() : mz.b.a.a(this);
        }
    }

    public CategorySearchBarModule() {
        this(new kv1.a<SearchBarOptions>() { // from class: com.aliexpress.android.aesearch.category.module.searchbar.CategorySearchBarModule.1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final SearchBarOptions m344invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "2106958065") ? (SearchBarOptions) iSurgeon.surgeon$dispatch("2106958065", new Object[]{this}) : com.aliexpress.android.aesearch.category.module.searchbar.a.a.b(false);
            }
        });
    }

    /* JADX WARN: Type inference failed for: r5v4, types: [com.aliexpress.android.aesearch.category.module.searchbar.CategorySearchBarModule$onCreate$1] */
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
    public final void d(@NotNull c cVar) {
        int dimensionPixelSize;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "250730448")) {
            iSurgeon.surgeon$dispatch("250730448", new Object[]{this, cVar});
            return;
        }
        ViewGroup viewGroup = (ViewGroup) new iy.a(cVar.d()).b(2131362675);
        if (viewGroup == null) {
            return;
        }
        viewGroup.removeAllViews();
        ISearchBarModuleService iSearchBarModuleService = (ISearchBarModuleService) com.alibaba.droid.ripper.c.getServiceInstance(ISearchBarModuleService.class);
        if (iSearchBarModuleService == null) {
            return;
        }
        SearchBarOptions searchBarOptions = (SearchBarOptions) this.c.invoke();
        Context context = cVar.d().getContext();
        i.e(context, "hostContext");
        mz.a aVarCreateSearchBar = iSearchBarModuleService.createSearchBar(context, searchBarOptions, new a(context));
        this.d = aVarCreateSearchBar;
        k(new kv1.a<l>() { // from class: com.aliexpress.android.aesearch.category.module.searchbar.CategorySearchBarModule$onCreate$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m345invoke();
                return l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m345invoke() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1332958672")) {
                    iSurgeon2.surgeon$dispatch("-1332958672", new Object[]{this});
                } else {
                    this.this$0.m();
                }
            }
        });
        viewGroup.addView(aVarCreateSearchBar.getView());
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1537429887")) {
            iSurgeon2.surgeon$dispatch("-1537429887", new Object[]{this, cVar, viewGroup});
            return;
        }
        float f = viewGroup.getResources().getDisplayMetrics().density;
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "1669595660")) {
            dimensionPixelSize = ((Integer) iSurgeon3.surgeon$dispatch("1669595660", new Object[]{this, cVar})).intValue();
        } else {
            Resources resources = cVar.d().getResources();
            int identifier = resources.getIdentifier("status_bar_height", "dimen", "android");
            dimensionPixelSize = identifier > 0 ? resources.getDimensionPixelSize(identifier) : 0;
        }
        ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
        layoutParams.height = ((int) (48 * f)) + dimensionPixelSize;
        viewGroup.setLayoutParams(layoutParams);
        Pair<Integer, Integer> pairA = com.aliexpress.android.aesearch.category.module.searchbar.a.a.a(viewGroup.getLayoutDirection() == 1);
        viewGroup.setPadding((int) (((Number) pairA.component1()).intValue() * f), dimensionPixelSize, (int) (((Number) pairA.component2()).intValue() * f), (int) (4 * f));
    }

    @Override // ey.b
    public final void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-191100517")) {
            iSurgeon.surgeon$dispatch("-191100517", new Object[]{this});
            return;
        }
        mz.a aVar = this.d;
        if (aVar != null) {
            aVar.destroy();
        }
        this.d = null;
    }

    @Override // ey.b
    public final void f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "51808799")) {
            iSurgeon.surgeon$dispatch("51808799", new Object[]{this});
            return;
        }
        mz.a aVar = this.d;
        if (aVar != null) {
            aVar.onPause();
        }
    }

    @Override // ey.b
    public final void g() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1041108024")) {
            iSurgeon.surgeon$dispatch("-1041108024", new Object[]{this});
            return;
        }
        mz.a aVar = this.d;
        if (aVar != null) {
            aVar.onResume();
        }
    }

    public final void m() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1623354437")) {
            iSurgeon.surgeon$dispatch("1623354437", new Object[]{this});
            return;
        }
        mz.a aVar = this.d;
        if (aVar != null) {
            aVar.b();
        }
    }

    public CategorySearchBarModule(@NotNull kv1.a<SearchBarOptions> aVar) {
        i.f(aVar, "optionsFactory");
        this.c = aVar;
    }
}
