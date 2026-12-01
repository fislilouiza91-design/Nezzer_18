package va;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.aliexpress.android.search.core.title.RcmdTitleViewHolder;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.adapter.multitype.h;
import kotlin.jvm.internal.i;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a extends h<b, RcmdTitleViewHolder> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX WARN: Multi-variable type inference failed */
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, Object obj, int i10) {
        RcmdTitleViewHolder rcmdTitleViewHolder = (RcmdTitleViewHolder) viewHolder;
        b bVar = (b) obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-36292935")) {
            iSurgeon.surgeon$dispatch("-36292935", new Object[]{this, rcmdTitleViewHolder, bVar, Integer.valueOf(i10)});
            return;
        }
        i.f(rcmdTitleViewHolder, "holder");
        i.f(bVar, "item");
        rcmdTitleViewHolder.bind(bVar, i10, null);
    }

    public final RecyclerView.ViewHolder onCreateViewHolder(Context context, LayoutInflater layoutInflater, ViewGroup viewGroup, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "779194004")) {
            return (RcmdTitleViewHolder) iSurgeon.surgeon$dispatch("779194004", new Object[]{this, context, layoutInflater, viewGroup, Integer.valueOf(i10)});
        }
        i.f(context, "context");
        i.f(layoutInflater, "inflater");
        i.f(viewGroup, "parent");
        View viewInflate = layoutInflater.inflate(2131558760, viewGroup, false);
        i.e(viewInflate, "inflater.inflate(R.layou…cmd_title, parent, false)");
        return new RcmdTitleViewHolder(viewInflate);
    }
}
