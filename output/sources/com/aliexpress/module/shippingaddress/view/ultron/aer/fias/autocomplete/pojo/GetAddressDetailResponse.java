package com.aliexpress.module.shippingaddress.view.ultron.aer.fias.autocomplete.pojo;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/aliexpress/module/shippingaddress/view/ultron/aer/fias/autocomplete/pojo/GetAddressDetailResponse;", "", "success", "", "msg", "", "data", "Lcom/aliexpress/module/shippingaddress/view/ultron/aer/fias/autocomplete/pojo/GetAddressDetail;", "(ZLjava/lang/String;Lcom/aliexpress/module/shippingaddress/view/ultron/aer/fias/autocomplete/pojo/GetAddressDetail;)V", "getData", "()Lcom/aliexpress/module/shippingaddress/view/ultron/aer/fias/autocomplete/pojo/GetAddressDetail;", "getMsg", "()Ljava/lang/String;", "getSuccess", "()Z", "module-shipping-address_release"}, k = 1, mv = {1, 4, 2})
public final class GetAddressDetailResponse {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    private final GetAddressDetail data;

    @Nullable
    private final String msg;
    private final boolean success;

    public GetAddressDetailResponse(boolean z12, @Nullable String str, @Nullable GetAddressDetail getAddressDetail) {
        this.success = z12;
        this.msg = str;
        this.data = getAddressDetail;
    }

    @Nullable
    public final GetAddressDetail getData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-230776742") ? (GetAddressDetail) iSurgeon.surgeon$dispatch("-230776742", new Object[]{this}) : this.data;
    }

    @Nullable
    public final String getMsg() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "717693896") ? (String) iSurgeon.surgeon$dispatch("717693896", new Object[]{this}) : this.msg;
    }

    public final boolean getSuccess() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2014701030") ? ((Boolean) iSurgeon.surgeon$dispatch("-2014701030", new Object[]{this})).booleanValue() : this.success;
    }
}
