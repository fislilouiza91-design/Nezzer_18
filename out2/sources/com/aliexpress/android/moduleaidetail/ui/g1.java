package com.aliexpress.android.moduleaidetail.ui;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.google.android.material.tabs.TabLayout;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class g1 extends RecyclerView.OnScrollListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ AIProductDetailFragment a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ View c;

    public g1(AIProductDetailFragment aIProductDetailFragment, Context context, View view) {
        this.a = aIProductDetailFragment;
        this.b = context;
        this.c = view;
    }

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
    public final void onScrolled(@NotNull RecyclerView recyclerView, int i, int i2) {
        TabLayout tabLayout;
        ViewPager viewPagerFindViewById;
        boolean z = true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1240647596")) {
            iSurgeon.surgeon$dispatch("1240647596", new Object[]{this, recyclerView, Integer.valueOf(i), Integer.valueOf(i2)});
            return;
        }
        kotlin.jvm.internal.i.f(recyclerView, "recyclerView");
        int iComputeVerticalScrollOffset = recyclerView.computeVerticalScrollOffset();
        AIProductDetailFragment aIProductDetailFragment = this.a;
        aIProductDetailFragment.u = iComputeVerticalScrollOffset;
        Context context = this.b;
        int i3 = (int) (iComputeVerticalScrollOffset / context.getResources().getDisplayMetrics().density);
        View childAt = recyclerView.getChildAt(0);
        int childAdapterPosition = childAt != null ? recyclerView.getChildAdapterPosition(childAt) : 0;
        d70.a aVar = aIProductDetailFragment.g;
        if (aVar == null) {
            kotlin.jvm.internal.i.o("toolbarViewModel");
            throw null;
        }
        aVar.m(i3, childAdapterPosition == 0);
        if (com.aliexpress.android.moduleaisku.util.z.a.d0() && aIProductDetailFragment.v) {
            z = false;
        }
        if (childAdapterPosition == 0) {
            if (childAt != null && (viewPagerFindViewById = childAt.findViewById(2131368532)) != null) {
                viewPagerFindViewById.setTranslationY((-childAt.getTop()) / 2.0f);
            }
            int i4 = com.aliexpress.service.utils.a.i(context) - (aIProductDetailFragment.H3() + dh0.c0.g(context));
            TabLayout tabLayout2 = aIProductDetailFragment.k;
            if (tabLayout2 != null) {
                tabLayout2.setVisibility((iComputeVerticalScrollOffset <= i4 || !z) ? 8 : 0);
            }
        } else if (z && (tabLayout = aIProductDetailFragment.k) != null) {
            tabLayout.setVisibility(0);
        }
        AIProductDetailFragment.u3(aIProductDetailFragment, this.c, childAdapterPosition);
    }
}
