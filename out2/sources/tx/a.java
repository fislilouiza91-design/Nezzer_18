package tx;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.adapter.multitype.h;
import com.aliexpress.android.aesearch.common.floor.antiaddiction.ViewMoreFloorViewHolder;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a extends h<b, ViewMoreFloorViewHolder> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final Lambda a;

    public a(@NotNull kv1.a<l> aVar) {
        this.a = (Lambda) aVar;
    }

    @Override // com.aliexpress.anc.adapter.multitype.c
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, Object obj, int i) {
        ViewMoreFloorViewHolder viewMoreFloorViewHolder = (ViewMoreFloorViewHolder) viewHolder;
        b bVar = (b) obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-140040228")) {
            iSurgeon.surgeon$dispatch("-140040228", new Object[]{this, viewMoreFloorViewHolder, bVar, Integer.valueOf(i)});
        } else {
            i.f(viewMoreFloorViewHolder, "holder");
            i.f(bVar, "item");
        }
    }

    @Override // com.aliexpress.anc.adapter.multitype.c
    public final RecyclerView.ViewHolder onCreateViewHolder(Context context, LayoutInflater layoutInflater, ViewGroup viewGroup, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "797870816")) {
            return (ViewMoreFloorViewHolder) iSurgeon.surgeon$dispatch("797870816", new Object[]{this, context, layoutInflater, viewGroup, Integer.valueOf(i)});
        }
        i.f(context, "context");
        i.f(layoutInflater, "inflater");
        i.f(viewGroup, "parent");
        View viewInflate = layoutInflater.inflate(2131559283, viewGroup, false);
        i.e(viewInflate, "view");
        return new ViewMoreFloorViewHolder(viewInflate, this.a);
    }
}
