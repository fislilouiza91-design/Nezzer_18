package com.aliexpress.android.aeaicart.viewmodel.floor;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aehome.widget.aheevent.AHEHarnessHomeExpandCouponEventHandler;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class j extends com.aliexpress.android.aeaicart.viewmodel.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public Boolean f;

    @Override // com.aliexpress.android.aeaicart.viewmodel.a
    public final void Z0() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1954983099")) {
            iSurgeon.surgeon$dispatch("-1954983099", new Object[]{this});
            return;
        }
        super.Z0();
        JSONObject fields = getData().getFields();
        if (fields != null) {
            fields.getString("title");
        }
        JSONObject fields2 = getData().getFields();
        this.f = fields2 != null ? Boolean.valueOf(fields2.getBooleanValue(AHEHarnessHomeExpandCouponEventHandler.FIELD_EXPANDED)) : null;
    }

    @Nullable
    public final Boolean b1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1107385819") ? (Boolean) iSurgeon.surgeon$dispatch("1107385819", new Object[]{this}) : this.f;
    }
}
