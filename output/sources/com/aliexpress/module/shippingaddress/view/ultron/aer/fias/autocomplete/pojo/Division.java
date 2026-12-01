package com.aliexpress.module.shippingaddress.view.ultron.aer.fias.autocomplete.pojo;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/aliexpress/module/shippingaddress/view/ultron/aer/fias/autocomplete/pojo/Division;", "", "name", "", "type", "Lcom/aliexpress/module/shippingaddress/view/ultron/aer/fias/autocomplete/pojo/FiasLevel;", "divisionId", "(Ljava/lang/String;Lcom/aliexpress/module/shippingaddress/view/ultron/aer/fias/autocomplete/pojo/FiasLevel;Ljava/lang/String;)V", "getDivisionId", "()Ljava/lang/String;", "getName", "getType", "()Lcom/aliexpress/module/shippingaddress/view/ultron/aer/fias/autocomplete/pojo/FiasLevel;", "module-shipping-address_release"}, k = 1, mv = {1, 4, 2})
public final class Division {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    private final String divisionId;

    @NotNull
    private final String name;

    @NotNull
    private final FiasLevel type;

    public Division(@NotNull String name, @NotNull FiasLevel type, @NotNull String divisionId) {
        i.f(name, "name");
        i.f(type, "type");
        i.f(divisionId, "divisionId");
        this.name = name;
        this.type = type;
        this.divisionId = divisionId;
    }

    @NotNull
    public final String getDivisionId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "673077050") ? (String) iSurgeon.surgeon$dispatch("673077050", new Object[]{this}) : this.divisionId;
    }

    @NotNull
    public final String getName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1326931747") ? (String) iSurgeon.surgeon$dispatch("-1326931747", new Object[]{this}) : this.name;
    }

    @NotNull
    public final FiasLevel getType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1153535089") ? (FiasLevel) iSurgeon.surgeon$dispatch("1153535089", new Object[]{this}) : this.type;
    }
}
