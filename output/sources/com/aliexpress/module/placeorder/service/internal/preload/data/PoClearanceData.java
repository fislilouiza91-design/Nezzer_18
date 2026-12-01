package com.aliexpress.module.placeorder.service.internal.preload.data;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\t\u0010\nR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/aliexpress/module/placeorder/service/internal/preload/data/PoClearanceData;", "", "<init>", "()V", "Lcom/alibaba/fastjson/JSONObject;", "getClearanceData", "()Lcom/alibaba/fastjson/JSONObject;", "poAddressData", "Lkotlin/l;", "upDatePOClearanceData", "(Lcom/alibaba/fastjson/JSONObject;)V", "Lcom/alibaba/fastjson/JSONObject;", "biz-impl_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class PoClearanceData {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final PoClearanceData INSTANCE = new PoClearanceData();

    @Nullable
    private static JSONObject poAddressData;

    private PoClearanceData() {
    }

    @Nullable
    public final JSONObject getClearanceData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "602574856") ? (JSONObject) iSurgeon.surgeon$dispatch("602574856", new Object[]{this}) : poAddressData;
    }

    public final void upDatePOClearanceData(@Nullable JSONObject poAddressData2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1575938716")) {
            iSurgeon.surgeon$dispatch("1575938716", new Object[]{this, poAddressData2});
        } else {
            if (poAddressData2 == null) {
                return;
            }
            poAddressData = poAddressData2;
        }
    }
}
