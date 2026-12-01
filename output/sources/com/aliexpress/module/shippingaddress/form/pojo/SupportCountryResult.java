package com.aliexpress.module.shippingaddress.form.pojo;

import com.alibaba.fastjson.annotation.JSONField;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R&\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/aliexpress/module/shippingaddress/form/pojo/SupportCountryResult;", "Ljava/io/Serializable;", "()V", "result", "", "", "getResult", "()Ljava/util/List;", "setResult", "(Ljava/util/List;)V", "module-shipping-address_release"}, k = 1, mv = {1, 4, 2})
public final class SupportCountryResult implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @JSONField(name = "result")
    @Nullable
    private List<String> result;

    @Nullable
    public final List<String> getResult() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1265313045") ? (List) iSurgeon.surgeon$dispatch("1265313045", new Object[]{this}) : this.result;
    }

    public final void setResult(@Nullable List<String> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1182788695")) {
            iSurgeon.surgeon$dispatch("1182788695", new Object[]{this, list});
        } else {
            this.result = list;
        }
    }
}
