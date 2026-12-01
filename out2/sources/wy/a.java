package wy;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.ahe.android.hybridengine.x0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.aliexpress.android.aesearch.recommend.module.waterfall.ahe.RcmdAHEFloorHolder;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a extends st.a<b> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public final x0 a;

    @Nullable
    public View b;

    @Nullable
    public ANCHolder c;

    @Nullable
    public b d;

    /* JADX INFO: renamed from: wy.a$a, reason: collision with other inner class name */
    public static final class ViewOnLayoutChangeListenerC0227a implements View.OnLayoutChangeListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final /* synthetic */ ANCHolder<b> a;
        public final /* synthetic */ a b;

        public ViewOnLayoutChangeListenerC0227a(ANCHolder<b> aNCHolder, a aVar) {
            this.a = aNCHolder;
            this.b = aVar;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(@Nullable View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            ANCHolder<b> aNCHolder = this.a;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "809961954")) {
                iSurgeon.surgeon$dispatch("809961954", new Object[]{this, view, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5), Integer.valueOf(i6), Integer.valueOf(i7), Integer.valueOf(i8)});
                return;
            }
            try {
                ViewGroup.LayoutParams layoutParams = ((RecyclerView.ViewHolder) aNCHolder).itemView.getLayoutParams();
                a aVar = this.b;
                if (layoutParams != null) {
                    View view2 = ((RecyclerView.ViewHolder) aNCHolder).itemView;
                    ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
                    View view3 = aVar.b;
                    layoutParams2.height = view3 != null ? view3.getMeasuredHeight() : 0;
                    view2.setLayoutParams(layoutParams2);
                }
                View view4 = aVar.b;
                if (view4 != null) {
                    view4.removeOnLayoutChangeListener(this);
                }
            } catch (Exception unused) {
            }
        }
    }

    public a(@Nullable x0 x0Var) {
        this.a = x0Var;
    }

    @Override // st.a
    @NotNull
    public final ANCHolder<b> create(@NotNull ViewGroup viewGroup) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1619913978")) {
            return (ANCHolder) iSurgeon.surgeon$dispatch("-1619913978", new Object[]{this, viewGroup});
        }
        i.f(viewGroup, "parent");
        FrameLayout frameLayout = new FrameLayout(viewGroup.getContext());
        frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        return new RcmdAHEFloorHolder(frameLayout, this.a);
    }

    @Override // com.aliexpress.anc.adapter.multitype.c
    public final void onStickyVHAttached(RecyclerView.ViewHolder viewHolder) {
        ANCHolder aNCHolder = (ANCHolder) viewHolder;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "145851415")) {
            iSurgeon.surgeon$dispatch("145851415", new Object[]{this, aNCHolder});
            return;
        }
        i.f(aNCHolder, "vh");
        View view = this.b;
        if (view != null) {
            View view2 = ((RecyclerView.ViewHolder) aNCHolder).itemView;
            ViewGroup viewGroup = view2 instanceof ViewGroup ? (ViewGroup) view2 : null;
            if (viewGroup == null || view.getParent() == null) {
                return;
            }
            ViewParent parent = view.getParent();
            i.d(parent, "null cannot be cast to non-null type android.view.ViewGroup");
            ((ViewGroup) parent).removeView(view);
            viewGroup.addView(view);
        }
    }

    @Override // com.aliexpress.anc.adapter.multitype.c
    public final void onStickyVHDetached(RecyclerView.ViewHolder viewHolder) {
        ANCHolder aNCHolder;
        ANCHolder aNCHolder2 = (ANCHolder) viewHolder;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-118583415")) {
            iSurgeon.surgeon$dispatch("-118583415", new Object[]{this, aNCHolder2});
            return;
        }
        i.f(aNCHolder2, "vh");
        View view = this.b;
        if (view != null) {
            if (i.a(view.getParent(), ((RecyclerView.ViewHolder) aNCHolder2).itemView)) {
                View view2 = ((RecyclerView.ViewHolder) aNCHolder2).itemView;
                i.d(view2, "null cannot be cast to non-null type android.view.ViewGroup");
                ((ViewGroup) view2).removeView(view);
            }
            if (view.getParent() != null || (aNCHolder = this.c) == null) {
                return;
            }
            View view3 = ((RecyclerView.ViewHolder) aNCHolder).itemView;
            i.d(view3, "null cannot be cast to non-null type android.view.ViewGroup");
            ((ViewGroup) view3).addView(view);
        }
    }

    @Override // st.a
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(@NotNull ANCHolder<b> aNCHolder, @NotNull b bVar, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1471334288")) {
            iSurgeon.surgeon$dispatch("-1471334288", new Object[]{this, aNCHolder, bVar, Integer.valueOf(i)});
            return;
        }
        i.f(aNCHolder, "holder");
        i.f(bVar, "item");
        if (bVar.getStickyInfo() == null) {
            aNCHolder.onBind(bVar);
            return;
        }
        if (aNCHolder.getBindingAdapter() == null || i.a(this.d, bVar)) {
            return;
        }
        aNCHolder.onBind(bVar);
        this.c = aNCHolder;
        View view = ((RecyclerView.ViewHolder) aNCHolder).itemView;
        ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
        View childAt = viewGroup != null ? viewGroup.getChildAt(0) : null;
        this.b = childAt;
        if (childAt != null) {
            childAt.addOnLayoutChangeListener(new ViewOnLayoutChangeListenerC0227a(aNCHolder, this));
        }
        this.d = bVar;
    }
}
