package p10;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.adapter.multitype.h;
import com.aliexpress.android.aesearch.srp.module.waterfall.noresult.NoResultFloorViewHolder;
import kotlin.jvm.internal.i;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a extends h<b, NoResultFloorViewHolder> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // com.aliexpress.anc.adapter.multitype.c
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, Object obj, int i) {
        NoResultFloorViewHolder noResultFloorViewHolder = (NoResultFloorViewHolder) viewHolder;
        b bVar = (b) obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1330681297")) {
            iSurgeon.surgeon$dispatch("-1330681297", new Object[]{this, noResultFloorViewHolder, bVar, Integer.valueOf(i)});
            return;
        }
        i.f(noResultFloorViewHolder, "holder");
        i.f(bVar, "item");
        noResultFloorViewHolder.bind(bVar, i, null);
    }

    @Override // com.aliexpress.anc.adapter.multitype.c
    public final RecyclerView.ViewHolder onCreateViewHolder(Context context, LayoutInflater layoutInflater, ViewGroup viewGroup, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1692926281")) {
            return (NoResultFloorViewHolder) iSurgeon.surgeon$dispatch("-1692926281", new Object[]{this, context, layoutInflater, viewGroup, Integer.valueOf(i)});
        }
        i.f(context, "context");
        i.f(layoutInflater, "inflater");
        i.f(viewGroup, "parent");
        View viewInflate = layoutInflater.inflate(2131559270, viewGroup, false);
        i.e(viewInflate, "view");
        return new NoResultFloorViewHolder(viewInflate);
    }
}
