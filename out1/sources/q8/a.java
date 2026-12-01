package q8;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.alibaba.aliexpress.android.search.core.ahe.rcmd.RcmdAHEViewHolder;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.adapter.base.AbstractANCViewHolder;
import com.aliexpress.anc.adapter.multitype.h;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a extends h<b, RcmdAHEViewHolder> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Context f15423a;

    public a(@NotNull Context context) {
        i.f(context, "context");
        this.f15423a = context;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, Object obj, int i10) {
        AbstractANCViewHolder abstractANCViewHolder = (RcmdAHEViewHolder) viewHolder;
        w8.a<?> aVar = (b) obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-720136129")) {
            iSurgeon.surgeon$dispatch("-720136129", new Object[]{this, abstractANCViewHolder, aVar, Integer.valueOf(i10)});
            return;
        }
        i.f(abstractANCViewHolder, "holder");
        i.f(aVar, "item");
        if (abstractANCViewHolder.itemView instanceof ViewGroup) {
            abstractANCViewHolder.t0(this.f15423a, abstractANCViewHolder.getSectionPosition(), aVar);
        }
    }

    public final RecyclerView.ViewHolder onCreateViewHolder(Context context, LayoutInflater layoutInflater, ViewGroup viewGroup, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1944214261")) {
            return (RcmdAHEViewHolder) iSurgeon.surgeon$dispatch("-1944214261", new Object[]{this, context, layoutInflater, viewGroup, Integer.valueOf(i10)});
        }
        i.f(context, "context");
        i.f(layoutInflater, "inflater");
        i.f(viewGroup, "parent");
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setLayoutParams(new StaggeredGridLayoutManager.LayoutParams(-1, -2));
        return new RcmdAHEViewHolder(frameLayout, null);
    }
}
