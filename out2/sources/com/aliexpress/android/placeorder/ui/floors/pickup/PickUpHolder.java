package com.aliexpress.android.placeorder.ui.floors.pickup;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.a;
import com.alibaba.aliexpress.aeui.iconfont.AEIconFontView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.aliexpress.android.moduleaisku.ui.l;
import com.aliexpress.android.placeorder.types.PickUpPointData;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import p80.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aliexpress/android/placeorder/ui/floors/pickup/PickUpHolder;", "Lcom/aliexpress/anc/core/container/vh/ANCHolder;", "Lp80/c;", "harness-placeorder_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class PickUpHolder extends ANCHolder<c> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final TextView a;

    @NotNull
    public final TextView b;

    @NotNull
    public final TextView c;

    @NotNull
    public final AEIconFontView d;

    @NotNull
    public final TextView e;

    public PickUpHolder(@NotNull View view) {
        super(view);
        View viewFindViewById = view.findViewById(2131365410);
        i.e(viewFindViewById, "itemView.findViewById(R.id.pick_up_prefix)");
        this.a = (TextView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(2131365409);
        i.e(viewFindViewById2, "itemView.findViewById(R.id.pick_up_name)");
        this.b = (TextView) viewFindViewById2;
        View viewFindViewById3 = view.findViewById(2131365405);
        i.e(viewFindViewById3, "itemView.findViewById(R.id.pick_up_address_text)");
        this.c = (TextView) viewFindViewById3;
        AEIconFontView aEIconFontViewFindViewById = view.findViewById(2131365406);
        i.e(aEIconFontViewFindViewById, "itemView.findViewById(R.id.pick_up_arrow_change)");
        this.d = aEIconFontViewFindViewById;
        View viewFindViewById4 = view.findViewById(2131365408);
        i.e(viewFindViewById4, "itemView.findViewById(R.id.pick_up_desc)");
        this.e = (TextView) viewFindViewById4;
    }

    public static void S(PickUpHolder pickUpHolder, String str, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "485448964")) {
            iSurgeon.surgeon$dispatch("485448964", new Object[]{pickUpHolder, str, view});
        } else {
            a.c(((RecyclerView.ViewHolder) pickUpHolder).itemView, str);
        }
    }

    @Override // com.aliexpress.anc.core.container.vh.ANCHolder
    public final void onBind(dt.a aVar) {
        c cVar = (c) aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-742398840")) {
            iSurgeon.surgeon$dispatch("-742398840", new Object[]{this, cVar});
            return;
        }
        PickUpPointData pickUpPointDataA1 = cVar != null ? cVar.a1() : null;
        TextView textView = this.a;
        textView.setVisibility(8);
        TextView textView2 = this.b;
        textView2.setVisibility(8);
        TextView textView3 = this.c;
        textView3.setVisibility(8);
        AEIconFontView aEIconFontView = this.d;
        aEIconFontView.setVisibility(8);
        TextView textView4 = this.e;
        textView4.setVisibility(8);
        ((RecyclerView.ViewHolder) this).itemView.setOnClickListener(null);
        String pointPrefix = pickUpPointDataA1 != null ? pickUpPointDataA1.getPointPrefix() : null;
        if (pointPrefix != null && !w.E(pointPrefix)) {
            textView.setText(pickUpPointDataA1 != null ? pickUpPointDataA1.getPointPrefix() : null);
            textView.setVisibility(0);
        }
        String pointName = pickUpPointDataA1 != null ? pickUpPointDataA1.getPointName() : null;
        if (pointName != null && !w.E(pointName)) {
            textView2.setText(pickUpPointDataA1 != null ? pickUpPointDataA1.getPointName() : null);
            textView2.setVisibility(0);
        }
        String pointAddress = pickUpPointDataA1 != null ? pickUpPointDataA1.getPointAddress() : null;
        if (pointAddress != null && !w.E(pointAddress)) {
            textView3.setText(pickUpPointDataA1 != null ? pickUpPointDataA1.getPointAddress() : null);
            textView3.setVisibility(0);
        }
        String selectPointUrl = pickUpPointDataA1 != null ? pickUpPointDataA1.getSelectPointUrl() : null;
        if (selectPointUrl != null && !w.E(selectPointUrl)) {
            aEIconFontView.setVisibility(0);
            aEIconFontView.setText(com.aliexpress.service.utils.a.p(((RecyclerView.ViewHolder) this).itemView.getContext()) ? ((RecyclerView.ViewHolder) this).itemView.getContext().getString(2131888415) : ((RecyclerView.ViewHolder) this).itemView.getContext().getString(2131888419));
            ((RecyclerView.ViewHolder) this).itemView.setOnClickListener(new l(this, selectPointUrl, 2));
        }
        String hitHomeDeliveryText = pickUpPointDataA1 != null ? pickUpPointDataA1.getHitHomeDeliveryText() : null;
        if (hitHomeDeliveryText == null || w.E(hitHomeDeliveryText)) {
            return;
        }
        textView4.setText(hitHomeDeliveryText);
        textView4.setVisibility(0);
        textView.setVisibility(8);
        textView2.setVisibility(8);
        aEIconFontView.setVisibility(8);
        ((RecyclerView.ViewHolder) this).itemView.setOnClickListener(null);
    }
}
