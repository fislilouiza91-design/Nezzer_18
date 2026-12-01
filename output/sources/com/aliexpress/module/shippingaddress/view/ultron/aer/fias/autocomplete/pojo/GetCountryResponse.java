package com.aliexpress.module.shippingaddress.view.ultron.aer.fias.autocomplete.pojo;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0015\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/aliexpress/module/shippingaddress/view/ultron/aer/fias/autocomplete/pojo/GetCountryResponse;", "", "result", "", "Lcom/aliexpress/module/shippingaddress/view/ultron/aer/fias/autocomplete/pojo/FiasAddressItem;", "(Ljava/util/List;)V", "getResult", "()Ljava/util/List;", "module-shipping-address_release"}, k = 1, mv = {1, 4, 2})
public final class GetCountryResponse {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    private final List<FiasAddressItem> result;

    public GetCountryResponse(@Nullable List<FiasAddressItem> list) {
        this.result = list;
    }

    @Nullable
    public final List<FiasAddressItem> getResult() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-780128318") ? (List) iSurgeon.surgeon$dispatch("-780128318", new Object[]{this}) : this.result;
    }
}
