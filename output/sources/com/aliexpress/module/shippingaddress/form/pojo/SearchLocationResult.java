package com.aliexpress.module.shippingaddress.form.pojo;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\u0005¢\u0006\u0002\u0010\u0002R0\u0010\u0003\u001a\u0018\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Lcom/aliexpress/module/shippingaddress/form/pojo/SearchLocationResult;", "Ljava/io/Serializable;", "()V", "data", "", "", "", "getData", "()Ljava/util/List;", "setData", "(Ljava/util/List;)V", "Companion", "module-shipping-address_release"}, k = 1, mv = {1, 4, 2})
public final class SearchLocationResult implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    @NotNull
    public static final String KEY_DATA = "data";

    @Nullable
    private List<? extends Map<String, String>> data;

    @Nullable
    public final List<Map<String, String>> getData() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1742359828") ? (List) iSurgeon.surgeon$dispatch("-1742359828", new Object[]{this}) : this.data;
    }

    public final void setData(@Nullable List<? extends Map<String, String>> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1568319072")) {
            iSurgeon.surgeon$dispatch("1568319072", new Object[]{this, list});
        } else {
            this.data = list;
        }
    }
}
