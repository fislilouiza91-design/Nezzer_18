package com.aliexpress.android.placeorder.types.half;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.placeorder.types.ordertotal.DialogData;
import com.aliexpress.android.placeorder.types.ordertotal.PriceItem;
import com.aliexpress.android.placeorder.types.ordertotal.UtParams;
import com.lazada.msg.ui.component.quickreplypanel.beans.QuickReplyInfo;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003R*\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR$\u0010\r\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R$\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006\u001c"}, d2 = {"Lcom/aliexpress/android/placeorder/types/half/SemiTotalFloorData;", "Ljava/io/Serializable;", "<init>", "()V", "", "Lcom/aliexpress/android/placeorder/types/ordertotal/PriceItem;", "priceList", "Ljava/util/List;", "getPriceList", "()Ljava/util/List;", "setPriceList", "(Ljava/util/List;)V", "Lcom/aliexpress/android/placeorder/types/ordertotal/UtParams;", "utParams", "Lcom/aliexpress/android/placeorder/types/ordertotal/UtParams;", "getUtParams", "()Lcom/aliexpress/android/placeorder/types/ordertotal/UtParams;", "setUtParams", "(Lcom/aliexpress/android/placeorder/types/ordertotal/UtParams;)V", "Lcom/aliexpress/android/placeorder/types/ordertotal/DialogData;", QuickReplyInfo.ACTION_TYPE_DIALOG, "Lcom/aliexpress/android/placeorder/types/ordertotal/DialogData;", "getDialog", "()Lcom/aliexpress/android/placeorder/types/ordertotal/DialogData;", "setDialog", "(Lcom/aliexpress/android/placeorder/types/ordertotal/DialogData;)V", "Companion", "a", "harness-placeorder_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class SemiTotalFloorData implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    @NotNull
    public static final String COMP_NAME = "aeg_detail_semi_order_total_std";

    @Nullable
    private DialogData dialog;

    @Nullable
    private List<? extends PriceItem> priceList;

    @Nullable
    private UtParams utParams;

    @Nullable
    public final DialogData getDialog() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "907440842") ? (DialogData) iSurgeon.surgeon$dispatch("907440842", new Object[]{this}) : this.dialog;
    }

    @Nullable
    public final List<PriceItem> getPriceList() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "738192641") ? (List) iSurgeon.surgeon$dispatch("738192641", new Object[]{this}) : this.priceList;
    }

    @Nullable
    public final UtParams getUtParams() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "423405594") ? (UtParams) iSurgeon.surgeon$dispatch("423405594", new Object[]{this}) : this.utParams;
    }

    public final void setDialog(@Nullable DialogData dialogData) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-771709220")) {
            iSurgeon.surgeon$dispatch("-771709220", new Object[]{this, dialogData});
        } else {
            this.dialog = dialogData;
        }
    }

    public final void setPriceList(@Nullable List<? extends PriceItem> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "698428547")) {
            iSurgeon.surgeon$dispatch("698428547", new Object[]{this, list});
        } else {
            this.priceList = list;
        }
    }

    public final void setUtParams(@Nullable UtParams utParams) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-9681338")) {
            iSurgeon.surgeon$dispatch("-9681338", new Object[]{this, utParams});
        } else {
            this.utParams = utParams;
        }
    }
}
