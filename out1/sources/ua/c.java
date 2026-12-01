package ua;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.aliexpress.android.search.core.tab.TabViewHolder;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.adapter.multitype.BaseViewHolder;
import com.aliexpress.anc.adapter.multitype.h;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c extends h<d, TabViewHolder> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public LinearLayout f16469a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public TabViewHolder f16470b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public d f16471c;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v1, types: [androidx.recyclerview.widget.RecyclerView$ViewHolder, com.alibaba.aliexpress.android.search.core.tab.TabViewHolder, java.lang.Object] */
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, Object obj, int i10) {
        ?? r6 = (TabViewHolder) viewHolder;
        d dVar = (d) obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-683319442")) {
            iSurgeon.surgeon$dispatch("-683319442", new Object[]{this, r6, dVar, Integer.valueOf(i10)});
            return;
        }
        i.f((Object) r6, "holder");
        i.f(dVar, "item");
        if (r6.getBindingAdapter() == null || i.a(this.f16471c, dVar)) {
            return;
        }
        View view = r6.itemView;
        ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
        if (viewGroup != null) {
            viewGroup.removeAllViews();
        }
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(r6.itemView.getContext());
        View view2 = r6.itemView;
        i.d(view2, "null cannot be cast to non-null type android.view.ViewGroup");
        View viewInflate = layoutInflaterFrom.inflate(2131560622, (ViewGroup) view2, false);
        LinearLayout linearLayout = viewInflate instanceof LinearLayout ? (LinearLayout) viewInflate : null;
        View view3 = r6.itemView;
        ViewGroup viewGroup2 = view3 instanceof ViewGroup ? (ViewGroup) view3 : null;
        if (viewGroup2 != null) {
            viewGroup2.addView(linearLayout);
        }
        r6.U();
        r6.S(dVar);
        if (linearLayout != null) {
            linearLayout.addOnLayoutChangeListener(new b(r6, linearLayout));
        }
        this.f16470b = r6;
        this.f16469a = r6.T();
        this.f16471c = dVar;
    }

    public final RecyclerView.ViewHolder onCreateViewHolder(Context context, LayoutInflater layoutInflater, ViewGroup viewGroup, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-252663765")) {
            return (TabViewHolder) iSurgeon.surgeon$dispatch("-252663765", new Object[]{this, context, layoutInflater, viewGroup, Integer.valueOf(i10)});
        }
        i.f(context, "context");
        i.f(layoutInflater, "inflater");
        i.f(viewGroup, "parent");
        return new TabViewHolder(new FrameLayout(viewGroup.getContext()));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void onStickyVHAttached(RecyclerView.ViewHolder viewHolder) {
        BaseViewHolder baseViewHolder = (TabViewHolder) viewHolder;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1018445517")) {
            iSurgeon.surgeon$dispatch("1018445517", new Object[]{this, baseViewHolder});
            return;
        }
        i.f(baseViewHolder, "vh");
        LinearLayout linearLayout = this.f16469a;
        if (linearLayout != null) {
            View view = baseViewHolder.itemView;
            ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
            if (viewGroup == null || linearLayout.getParent() == null) {
                return;
            }
            ViewParent parent = linearLayout.getParent();
            i.d(parent, "null cannot be cast to non-null type android.view.ViewGroup");
            ((ViewGroup) parent).removeView(linearLayout);
            viewGroup.addView(linearLayout);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void onStickyVHDetached(RecyclerView.ViewHolder viewHolder) {
        BaseViewHolder baseViewHolder;
        BaseViewHolder baseViewHolder2 = (TabViewHolder) viewHolder;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-277390657")) {
            iSurgeon.surgeon$dispatch("-277390657", new Object[]{this, baseViewHolder2});
            return;
        }
        i.f(baseViewHolder2, "vh");
        LinearLayout linearLayout = this.f16469a;
        if (linearLayout != null) {
            if (i.a(linearLayout.getParent(), baseViewHolder2.itemView)) {
                View view = baseViewHolder2.itemView;
                i.d(view, "null cannot be cast to non-null type android.view.ViewGroup");
                ((ViewGroup) view).removeView(linearLayout);
            }
            if (linearLayout.getParent() != null || (baseViewHolder = this.f16470b) == null) {
                return;
            }
            View view2 = baseViewHolder.itemView;
            i.d(view2, "null cannot be cast to non-null type android.view.ViewGroup");
            ((ViewGroup) view2).addView(linearLayout);
        }
    }
}
