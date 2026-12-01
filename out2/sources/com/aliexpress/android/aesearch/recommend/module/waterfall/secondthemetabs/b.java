package com.aliexpress.android.aesearch.recommend.module.waterfall.secondthemetabs;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.z0;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.aliexpress.android.aesearch.recommend.module.waterfall.RcmdTabPageFragment;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.framework.base.AEBasicFragment;
import java.util.List;
import ke.g;
import ke.i;
import kotlin.collections.y;
import kotlin.e;
import kotlin.f;
import kotlin.l;
import kotlin.text.w;
import kv1.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b extends st.a<c> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final RcmdTabPageFragment a;
    public final int b;

    @NotNull
    public final dz.a c;

    @Nullable
    public SecondThemeTabBarView d;

    @Nullable
    public ANCHolder e;

    @Nullable
    public c f;

    @NotNull
    public final e g;

    public static final class a implements View.OnLayoutChangeListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ ANCHolder<c> a;
        public final /* synthetic */ SecondThemeTabBarView b;

        public a(ANCHolder<c> aNCHolder, SecondThemeTabBarView secondThemeTabBarView) {
            this.a = aNCHolder;
            this.b = secondThemeTabBarView;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(@Nullable View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            ANCHolder<c> aNCHolder = this.a;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1395347125")) {
                iSurgeon.surgeon$dispatch("1395347125", new Object[]{this, view, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5), Integer.valueOf(i6), Integer.valueOf(i7), Integer.valueOf(i8)});
                return;
            }
            try {
                ViewGroup.LayoutParams layoutParams = ((RecyclerView.ViewHolder) aNCHolder).itemView.getLayoutParams();
                SecondThemeTabBarView secondThemeTabBarView = this.b;
                if (layoutParams != null) {
                    View view2 = ((RecyclerView.ViewHolder) aNCHolder).itemView;
                    ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
                    layoutParams2.height = secondThemeTabBarView.getMeasuredHeight();
                    view2.setLayoutParams(layoutParams2);
                }
                if (secondThemeTabBarView != null) {
                    secondThemeTabBarView.removeOnLayoutChangeListener(this);
                }
            } catch (Exception unused) {
            }
        }
    }

    public b(RcmdTabPageFragment rcmdTabPageFragment, int i) {
        dz.a aVar = new dz.a();
        this.a = rcmdTabPageFragment;
        this.b = i;
        this.c = aVar;
        this.g = f.b(new kv1.a<String>() { // from class: com.aliexpress.android.aesearch.recommend.module.waterfall.secondthemetabs.SecondThemeTabsFloorDelegate$spmCntPrefix$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            @NotNull
            public final String invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "613100480") ? (String) iSurgeon.surgeon$dispatch("613100480", new Object[]{this}) : b.s(this.this$0);
            }
        });
    }

    public static final String s(b bVar) {
        ke.f fVarA;
        g spmTracker;
        bVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "834420323")) {
            return (String) iSurgeon.surgeon$dispatch("834420323", new Object[]{bVar});
        }
        try {
            AEBasicFragment parentFragment = bVar.a.getParentFragment();
            AEBasicFragment aEBasicFragment = parentFragment instanceof AEBasicFragment ? parentFragment : null;
            if (aEBasicFragment != null && (fVarA = g.a(aEBasicFragment)) != null && (spmTracker = fVarA.getSpmTracker()) != null) {
                String strC = spmTracker.c();
                if (strC == null) {
                    strC = InitSecurityBridge.BLANK_STRING;
                }
                List listM = w.M(strC, new String[]{"."}, 0, 6);
                if (listM.size() >= 2) {
                    return ((String) listM.get(0)) + '.' + ((String) listM.get(1));
                }
            }
        } catch (Exception unused) {
        }
        return InitSecurityBridge.BLANK_STRING;
    }

    public static final void t(b bVar, c cVar, int i) {
        bVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1826708737")) {
            iSurgeon.surgeon$dispatch("-1826708737", new Object[]{bVar, cVar, Integer.valueOf(i)});
            return;
        }
        cz.a aVar = (cz.a) y.J(i, cVar.W0());
        if (aVar == null) {
            return;
        }
        String strU = bVar.u(i);
        kz.b bVarW = bVar.w();
        String strG = bVarW != null ? bVarW.g() : null;
        if (strG == null) {
            strG = InitSecurityBridge.BLANK_STRING;
        }
        i.E(bVar.v(), "category_subtab_click", strU, bVar.c.a(aVar, strG));
    }

    @Override // st.a
    public final ANCHolder create(ViewGroup viewGroup) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2083088653")) {
            return (SecondThemeTabsFloorHolder) iSurgeon.surgeon$dispatch("2083088653", new Object[]{this, viewGroup});
        }
        kotlin.jvm.internal.i.f(viewGroup, "parent");
        return new SecondThemeTabsFloorHolder(new FrameLayout(viewGroup.getContext()));
    }

    @Override // com.aliexpress.anc.adapter.multitype.c
    public final void onStickyVHAttached(RecyclerView.ViewHolder viewHolder) {
        ANCHolder aNCHolder = (ANCHolder) viewHolder;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1529156311")) {
            iSurgeon.surgeon$dispatch("-1529156311", new Object[]{this, aNCHolder});
            return;
        }
        kotlin.jvm.internal.i.f(aNCHolder, "vh");
        SecondThemeTabBarView secondThemeTabBarView = this.d;
        if (secondThemeTabBarView != null) {
            View view = ((RecyclerView.ViewHolder) aNCHolder).itemView;
            ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
            if (viewGroup == null || secondThemeTabBarView.getParent() == null) {
                return;
            }
            ViewParent parent = secondThemeTabBarView.getParent();
            kotlin.jvm.internal.i.d(parent, "null cannot be cast to non-null type android.view.ViewGroup");
            ((ViewGroup) parent).removeView(secondThemeTabBarView);
            viewGroup.addView(secondThemeTabBarView);
        }
    }

    @Override // com.aliexpress.anc.adapter.multitype.c
    public final void onStickyVHDetached(RecyclerView.ViewHolder viewHolder) {
        ANCHolder aNCHolder;
        ANCHolder aNCHolder2 = (ANCHolder) viewHolder;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1793591141")) {
            iSurgeon.surgeon$dispatch("-1793591141", new Object[]{this, aNCHolder2});
            return;
        }
        kotlin.jvm.internal.i.f(aNCHolder2, "vh");
        SecondThemeTabBarView secondThemeTabBarView = this.d;
        if (secondThemeTabBarView != null) {
            if (kotlin.jvm.internal.i.a(secondThemeTabBarView.getParent(), ((RecyclerView.ViewHolder) aNCHolder2).itemView)) {
                View view = ((RecyclerView.ViewHolder) aNCHolder2).itemView;
                kotlin.jvm.internal.i.d(view, "null cannot be cast to non-null type android.view.ViewGroup");
                ((ViewGroup) view).removeView(secondThemeTabBarView);
            }
            if (secondThemeTabBarView.getParent() != null || (aNCHolder = this.e) == null) {
                return;
            }
            View view2 = ((RecyclerView.ViewHolder) aNCHolder).itemView;
            kotlin.jvm.internal.i.d(view2, "null cannot be cast to non-null type android.view.ViewGroup");
            ((ViewGroup) view2).addView(secondThemeTabBarView);
        }
    }

    public final String u(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-882745939")) {
            return (String) iSurgeon.surgeon$dispatch("-882745939", new Object[]{this, Integer.valueOf(i)});
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        String str = InstrumentAPI.support(iSurgeon2, "-1864926390") ? (String) iSurgeon2.surgeon$dispatch("-1864926390", new Object[]{this}) : (String) this.g.getValue();
        if (str.length() == 0) {
            str = "a1z65.home";
        }
        return str + ".recommendsubtab." + i;
    }

    public final String v() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "45900793")) {
            return (String) iSurgeon.surgeon$dispatch("45900793", new Object[]{this});
        }
        ke.f parentFragment = this.a.getParentFragment();
        ke.f fVar = parentFragment instanceof ke.f ? parentFragment : null;
        String page = fVar != null ? fVar.getPage() : null;
        return page == null ? InitSecurityBridge.BLANK_STRING : page;
    }

    public final kz.b w() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1169366471")) {
            return (kz.b) iSurgeon.surgeon$dispatch("1169366471", new Object[]{this});
        }
        Fragment parentFragment = this.a.getParentFragment();
        if (parentFragment != null) {
            return (kz.b) y.J(this.b, (List) ((com.aliexpress.android.aesearch.recommend.page.b) new z0(parentFragment).a(com.aliexpress.android.aesearch.recommend.page.b.class)).n1().getValue());
        }
        return null;
    }

    @Override // st.a
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(@NotNull ANCHolder<c> aNCHolder, @NotNull final c cVar, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-705942992")) {
            iSurgeon.surgeon$dispatch("-705942992", new Object[]{this, aNCHolder, cVar, Integer.valueOf(i)});
            return;
        }
        kotlin.jvm.internal.i.f(aNCHolder, "holder");
        kotlin.jvm.internal.i.f(cVar, "item");
        if (aNCHolder.getBindingAdapter() != null) {
            if (cVar.W0().isEmpty()) {
                View view = ((RecyclerView.ViewHolder) aNCHolder).itemView;
                ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
                if (viewGroup != null) {
                    viewGroup.removeAllViews();
                }
                ViewGroup.LayoutParams layoutParams = ((RecyclerView.ViewHolder) aNCHolder).itemView.getLayoutParams();
                if (layoutParams != null) {
                    layoutParams.height = 1;
                    ((RecyclerView.ViewHolder) aNCHolder).itemView.setLayoutParams(layoutParams);
                }
                this.f = null;
                this.d = null;
                this.e = null;
                return;
            }
            if (kotlin.jvm.internal.i.a(this.f, cVar)) {
                return;
            }
            ((RecyclerView.ViewHolder) aNCHolder).itemView.setVisibility(0);
            View view2 = ((RecyclerView.ViewHolder) aNCHolder).itemView;
            ViewGroup viewGroup2 = view2 instanceof ViewGroup ? (ViewGroup) view2 : null;
            if (viewGroup2 != null) {
                viewGroup2.removeAllViews();
            }
            Context context = ((RecyclerView.ViewHolder) aNCHolder).itemView.getContext();
            kotlin.jvm.internal.i.e(context, "holder.itemView.context");
            SecondThemeTabBarView secondThemeTabBarView = new SecondThemeTabBarView(context, null, 0, 6, null);
            secondThemeTabBarView.setLayoutParams(new RecyclerView.LayoutParams(-1, -2));
            View view3 = ((RecyclerView.ViewHolder) aNCHolder).itemView;
            ViewGroup viewGroup3 = view3 instanceof ViewGroup ? (ViewGroup) view3 : null;
            if (viewGroup3 != null) {
                viewGroup3.addView(secondThemeTabBarView);
            }
            aNCHolder.onBind(cVar);
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "912342684")) {
                iSurgeon2.surgeon$dispatch("912342684", new Object[]{this, secondThemeTabBarView, cVar});
            } else {
                secondThemeTabBarView.setOnTabExpose(new p<cz.a, Integer, l>() { // from class: com.aliexpress.android.aesearch.recommend.module.waterfall.secondthemetabs.SecondThemeTabsFloorDelegate$wireTracking$1
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    {
                        super(2);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((cz.a) obj, ((Number) obj2).intValue());
                        return l.a;
                    }

                    public final void invoke(@NotNull cz.a aVar, int i2) {
                        ISurgeon iSurgeon3 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon3, "-2077573712")) {
                            iSurgeon3.surgeon$dispatch("-2077573712", new Object[]{this, aVar, Integer.valueOf(i2)});
                            return;
                        }
                        kotlin.jvm.internal.i.f(aVar, "subTab");
                        String strU = this.this$0.u(i2);
                        b bVar = this.this$0;
                        dz.a aVar2 = bVar.c;
                        kz.b bVarW = bVar.w();
                        String strG = bVarW != null ? bVarW.g() : null;
                        if (strG == null) {
                            strG = InitSecurityBridge.BLANK_STRING;
                        }
                        i.e(this.this$0.v(), "category_subtab_expose", strU, aVar2.c(aVar, strG));
                    }
                });
                final kv1.l<Integer, l> onTabClick = secondThemeTabBarView.getOnTabClick();
                secondThemeTabBarView.setOnTabClick(new kv1.l<Integer, l>() { // from class: com.aliexpress.android.aesearch.recommend.module.waterfall.secondthemetabs.SecondThemeTabsFloorDelegate$wireTracking$2
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke(((Number) obj).intValue());
                        return l.a;
                    }

                    public final void invoke(int i2) {
                        ISurgeon iSurgeon3 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon3, "-1237184204")) {
                            iSurgeon3.surgeon$dispatch("-1237184204", new Object[]{this, Integer.valueOf(i2)});
                            return;
                        }
                        b.t(this.this$0, cVar, i2);
                        kv1.l<Integer, l> lVar = onTabClick;
                        if (lVar != null) {
                            lVar.invoke(Integer.valueOf(i2));
                        }
                    }
                });
            }
            secondThemeTabBarView.addOnLayoutChangeListener(new a(aNCHolder, secondThemeTabBarView));
            this.e = aNCHolder;
            this.d = secondThemeTabBarView;
            this.f = cVar;
        }
    }
}
