package com.aliexpress.android.placeorder.ui.floors.emptytip;

import android.view.View;
import android.widget.TextView;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.component.ahe.pojo.AEDetailRichTextBannerItem;
import dt.a;
import jt.b;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aliexpress/android/placeorder/ui/floors/emptytip/EmptyTipHolder;", "Lcom/aliexpress/anc/core/container/vh/ANCHolder;", "Ljt/b;", "harness-placeorder_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class EmptyTipHolder extends ANCHolder<b> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final RemoteImageView a;

    @NotNull
    public final TextView b;

    @NotNull
    public final TextView c;

    public EmptyTipHolder(@NotNull View view) {
        super(view);
        RemoteImageView remoteImageViewFindViewById = view.findViewById(2131363242);
        i.e(remoteImageViewFindViewById, "itemView.findViewById(R.id.empty_tip_image)");
        this.a = remoteImageViewFindViewById;
        View viewFindViewById = view.findViewById(2131363244);
        i.e(viewFindViewById, "itemView.findViewById(R.id.empty_tip_text)");
        this.b = (TextView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(2131363243);
        i.e(viewFindViewById2, "itemView.findViewById(R.id.empty_tip_sub_text)");
        this.c = (TextView) viewFindViewById2;
    }

    @Override // com.aliexpress.anc.core.container.vh.ANCHolder
    public final void onBind(a aVar) {
        IGalaxyComponent data;
        b bVar = (b) aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "907674397")) {
            iSurgeon.surgeon$dispatch("907674397", new Object[]{this, bVar});
            return;
        }
        JSONObject fields = (bVar == null || (data = bVar.getData()) == null) ? null : data.getFields();
        String string = fields != null ? fields.getString("imageUrl") : null;
        RemoteImageView remoteImageView = this.a;
        if (string == null || string.length() == 0) {
            remoteImageView.setImageResource(2131232266);
        } else {
            remoteImageView.load(string);
        }
        String string2 = fields != null ? fields.getString(AEDetailRichTextBannerItem.TYPE_TEXT) : null;
        TextView textView = this.b;
        if (string2 == null || string2.length() == 0) {
            textView.setText(2131887835);
        } else {
            textView.setText(string2);
        }
        String string3 = fields != null ? fields.getString("subText") : null;
        TextView textView2 = this.c;
        if (string3 == null || string3.length() == 0) {
            textView2.setVisibility(8);
        } else {
            textView2.setText(string3);
            textView2.setVisibility(0);
        }
    }
}
