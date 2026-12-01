package com.aliexpress.android.placeorder.ui;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.data.Trigger;
import com.aliexpress.android.placeorder.types.DialogData;
import java.util.List;
import kotlin.collections.y;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class f implements d90.e.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ PlaceOrderActivity a;
    public final /* synthetic */ List<DialogData.ActionBtn> b;

    public f(PlaceOrderActivity placeOrderActivity, List<DialogData.ActionBtn> list) {
        this.a = placeOrderActivity;
        this.b = list;
    }

    @Override // d90.e.b
    public final void a(int i, @NotNull d90.e.a aVar) {
        boolean zA = true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1033416934")) {
            iSurgeon.surgeon$dispatch("-1033416934", new Object[]{this, Integer.valueOf(i), aVar});
            return;
        }
        String str = i == 0 ? "SureToLeave_Leave" : "SureToLeave_Stay";
        PlaceOrderActivity placeOrderActivity = this.a;
        PlaceOrderActivity.trackRetainDialog$default(placeOrderActivity, str, null, 2, null);
        List<DialogData.ActionBtn> list = this.b;
        List<DialogData.ActionBtn> list2 = list;
        if (list2 != null && !list2.isEmpty()) {
            DialogData.ActionBtn actionBtn = (DialogData.ActionBtn) y.J(i, list);
            zA = kotlin.jvm.internal.i.a(actionBtn != null ? actionBtn.getActionType() : null, Trigger.ACTION_TYPE_LEAVE);
        } else if (i != 1) {
            zA = false;
        }
        if (zA) {
            placeOrderActivity.finish();
        }
    }
}
