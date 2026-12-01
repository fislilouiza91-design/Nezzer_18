package ib;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.alibaba.aliexpress.android.search.image.waterfall.ImageSearchAHEViewHolder;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.adapter.base.AbstractANCViewHolder;
import com.aliexpress.anc.adapter.multitype.h;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import t8.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a extends h<b, ImageSearchAHEViewHolder> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Context f14034a;

    public a(@NotNull Context context) {
        this.f14034a = context;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, Object obj, int i10) {
        AbstractANCViewHolder abstractANCViewHolder = (ImageSearchAHEViewHolder) viewHolder;
        w8.a<?> aVar = (b) obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-350703854")) {
            iSurgeon.surgeon$dispatch("-350703854", new Object[]{this, abstractANCViewHolder, aVar, Integer.valueOf(i10)});
            return;
        }
        i.f(abstractANCViewHolder, "holder");
        i.f(aVar, "item");
        if (abstractANCViewHolder.itemView instanceof ViewGroup) {
            abstractANCViewHolder.t0(this.f14034a, abstractANCViewHolder.getSectionPosition(), aVar);
        }
    }

    public final RecyclerView.ViewHolder onCreateViewHolder(Context context, LayoutInflater layoutInflater, ViewGroup viewGroup, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-699167687")) {
            return (ImageSearchAHEViewHolder) iSurgeon.surgeon$dispatch("-699167687", new Object[]{this, context, layoutInflater, viewGroup, Integer.valueOf(i10)});
        }
        i.f(context, "context");
        i.f(layoutInflater, "inflater");
        i.f(viewGroup, "parent");
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setLayoutParams(new StaggeredGridLayoutManager.LayoutParams(-1, -2));
        return new ImageSearchAHEViewHolder(frameLayout);
    }
}
