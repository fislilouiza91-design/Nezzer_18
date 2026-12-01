package com.aliexpress.android.placeorder.ui.floors.divider;

import android.view.View;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import dt.a;
import jt.b;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aliexpress/android/placeorder/ui/floors/divider/DividerRainbowLineHolder;", "Lcom/aliexpress/anc/core/container/vh/ANCHolder;", "Ljt/b;", "harness-placeorder_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class DividerRainbowLineHolder extends ANCHolder<b> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final RemoteImageView a;

    public DividerRainbowLineHolder(@NotNull View view) {
        super(view);
        RemoteImageView remoteImageViewFindViewById = view.findViewById(2131363145);
        i.e(remoteImageViewFindViewById, "itemView.findViewById(R.id.divider_rainbow_image)");
        this.a = remoteImageViewFindViewById;
    }

    @Override // com.aliexpress.anc.core.container.vh.ANCHolder
    public final void onBind(a aVar) {
        IGalaxyComponent data;
        JSONObject fields;
        b bVar = (b) aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1095123335")) {
            iSurgeon.surgeon$dispatch("-1095123335", new Object[]{this, bVar});
            return;
        }
        String string = (bVar == null || (data = bVar.getData()) == null || (fields = data.getFields()) == null) ? null : fields.getString("rainbowUrl");
        RemoteImageView remoteImageView = this.a;
        if (string == null || string.length() == 0) {
            remoteImageView.setVisibility(4);
        } else {
            remoteImageView.setVisibility(0);
            remoteImageView.load(string);
        }
    }
}
