package com.aliexpress.android.placeorder.types.clearance;

import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AsyncTrigger implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final String ASYNC_TIMING_ON_DIALOG_CLOSE = "ON_DIALOG_CLOSE";

    @Nullable
    public String actionType;

    @Nullable
    public String asyncTiming;
    public boolean enable;

    public boolean isRetainCouponTrigger() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2075281245")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-2075281245", new Object[]{this})).booleanValue();
        }
        return this.enable && ASYNC_TIMING_ON_DIALOG_CLOSE.equals(this.asyncTiming) && this.actionType != null;
    }
}
