package com.aliexpress.android.placeorder.ui.floors.pickuptime;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.aliexpress.aeui.iconfont.AEIconFontView;
import com.alibaba.fastjson.JSON;
import com.alibaba.felin.core.popup.a;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.aliexpress.android.placeorder.types.PickupTimeData;
import com.aliexpress.component.ahe.view.ai.AHEAIRatingWidgetNode;
import com.aliexpress.service.nav.Nav;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import q80.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aliexpress/android/placeorder/ui/floors/pickuptime/PickupTimeHolder;", "Lcom/aliexpress/anc/core/container/vh/ANCHolder;", "Lq80/c;", "harness-placeorder_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class PickupTimeHolder extends ANCHolder<c> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final TextView a;

    @NotNull
    public final ImageView b;

    @NotNull
    public final TextView c;

    @NotNull
    public final AEIconFontView d;

    @NotNull
    public final View e;

    public PickupTimeHolder(@NotNull View view) {
        super(view);
        View viewFindViewById = view.findViewById(2131365432);
        i.e(viewFindViewById, "itemView.findViewById(R.id.pickup_time_title)");
        this.a = (TextView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(2131365428);
        i.e(viewFindViewById2, "itemView.findViewById(R.id.pickup_time_add_icon)");
        this.b = (ImageView) viewFindViewById2;
        View viewFindViewById3 = view.findViewById(2131365431);
        i.e(viewFindViewById3, "itemView.findViewById(R.id.pickup_time_text)");
        this.c = (TextView) viewFindViewById3;
        AEIconFontView aEIconFontViewFindViewById = view.findViewById(2131365429);
        i.e(aEIconFontViewFindViewById, "itemView.findViewById(R.id.pickup_time_arrow)");
        this.d = aEIconFontViewFindViewById;
        View viewFindViewById4 = view.findViewById(2131365430);
        i.e(viewFindViewById4, "itemView.findViewById(R.id.pickup_time_row)");
        this.e = viewFindViewById4;
    }

    public static void S(PickupTimeHolder pickupTimeHolder, String str, c cVar, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-777821233")) {
            iSurgeon.surgeon$dispatch("-777821233", new Object[]{pickupTimeHolder, str, cVar, view});
            return;
        }
        Bundle bundleA = androidx.recyclerview.widget.c.a("schema", str);
        bundleA.putSerializable("floatFragJson", JSON.toJSONString(cVar != null ? cVar.a1() : null));
        Nav.d(((RecyclerView.ViewHolder) pickupTimeHolder).itemView.getContext()).C(bundleA).z(str);
    }

    public final void T(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1709009189")) {
            iSurgeon.surgeon$dispatch("1709009189", new Object[]{this, Integer.valueOf(i)});
            return;
        }
        int i2 = (int) ((i * a.c(((RecyclerView.ViewHolder) this).itemView).density) + 0.5f);
        View view = this.e;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        LinearLayout.LayoutParams layoutParams2 = layoutParams instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 != null) {
            layoutParams2.topMargin = i2;
            view.setLayoutParams(layoutParams2);
        }
    }

    @Override // com.aliexpress.anc.core.container.vh.ANCHolder
    public final void onBind(dt.a aVar) {
        c cVar = (c) aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1804086536")) {
            iSurgeon.surgeon$dispatch("1804086536", new Object[]{this, cVar});
            return;
        }
        PickupTimeData pickupTimeDataA1 = cVar != null ? cVar.a1() : null;
        ImageView imageView = this.b;
        imageView.setVisibility(8);
        AEIconFontView aEIconFontView = this.d;
        aEIconFontView.setVisibility(8);
        TextView textView = this.c;
        textView.setTextColor(AHEAIRatingWidgetNode.DEFAULT_FILLED_COLOR);
        textView.setText((CharSequence) null);
        ((RecyclerView.ViewHolder) this).itemView.setOnClickListener(null);
        this.a.setText(pickupTimeDataA1 != null ? pickupTimeDataA1.getTitle() : null);
        String pickupTime = pickupTimeDataA1 != null ? pickupTimeDataA1.getPickupTime() : null;
        String addTimeTip = pickupTimeDataA1 != null ? pickupTimeDataA1.getAddTimeTip() : null;
        if (pickupTime != null && !w.E(pickupTime)) {
            T(10);
            textView.setText(pickupTime);
            textView.setTextColor(Color.parseColor("#000000"));
            aEIconFontView.setVisibility(0);
            aEIconFontView.setText(com.aliexpress.service.utils.a.p(((RecyclerView.ViewHolder) this).itemView.getContext()) ? ((RecyclerView.ViewHolder) this).itemView.getContext().getString(2131888415) : ((RecyclerView.ViewHolder) this).itemView.getContext().getString(2131888419));
        } else if (addTimeTip != null && !w.E(addTimeTip)) {
            T(4);
            imageView.setVisibility(0);
            textView.setText(addTimeTip);
            textView.setTextColor(Color.parseColor("#3170EE"));
        }
        String selectTimeUrl = pickupTimeDataA1 != null ? pickupTimeDataA1.getSelectTimeUrl() : null;
        if (selectTimeUrl == null || w.E(selectTimeUrl)) {
            return;
        }
        ((RecyclerView.ViewHolder) this).itemView.setOnClickListener(new com.aliexpress.module.cart.manage.a(2, this, selectTimeUrl, cVar));
    }
}
