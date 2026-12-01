package com.aliexpress.module.shippingaddress.view.ultron.aer.fias.autocomplete.pojo;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0014\u0010\u0006\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0018\u00010\u0007¢\u0006\u0002\u0010\tR\u001f\u0010\u0006\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/aliexpress/module/shippingaddress/view/ultron/aer/fias/autocomplete/pojo/DivisionResponse;", "", "success", "", "msg", "", "data", "", "Lcom/aliexpress/module/shippingaddress/view/ultron/aer/fias/autocomplete/pojo/Division;", "(ZLjava/lang/String;Ljava/util/List;)V", "getData", "()Ljava/util/List;", "getMsg", "()Ljava/lang/String;", "getSuccess", "()Z", "module-shipping-address_release"}, k = 1, mv = {1, 4, 2})
public final class DivisionResponse {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    private final List<List<Division>> data;

    @Nullable
    private final String msg;
    private final boolean success;

    /* JADX WARN: Multi-variable type inference failed */
    public DivisionResponse(boolean z12, @Nullable String str, @Nullable List<? extends List<Division>> list) {
        this.success = z12;
        this.msg = str;
        this.data = list;
    }

    @Nullable
    public final List<List<Division>> getData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-965917150") ? (List) iSurgeon.surgeon$dispatch("-965917150", new Object[]{this}) : this.data;
    }

    @Nullable
    public final String getMsg() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1663575866") ? (String) iSurgeon.surgeon$dispatch("-1663575866", new Object[]{this}) : this.msg;
    }

    public final boolean getSuccess() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-182378404") ? ((Boolean) iSurgeon.surgeon$dispatch("-182378404", new Object[]{this})).booleanValue() : this.success;
    }
}
