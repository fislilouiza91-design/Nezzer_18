package com.aliexpress.module.shippingaddress.pojo;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001\tB\u0005¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Lcom/aliexpress/module/shippingaddress/pojo/PPAddressSubmitResult;", "Ljava/io/Serializable;", "()V", "newAddress", "Lcom/aliexpress/module/shippingaddress/pojo/PPAddressSubmitResult$NewAddress;", "getNewAddress", "()Lcom/aliexpress/module/shippingaddress/pojo/PPAddressSubmitResult$NewAddress;", "setNewAddress", "(Lcom/aliexpress/module/shippingaddress/pojo/PPAddressSubmitResult$NewAddress;)V", "NewAddress", "module-shipping-address_release"}, k = 1, mv = {1, 4, 2})
public final class PPAddressSubmitResult implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    private NewAddress newAddress;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/aliexpress/module/shippingaddress/pojo/PPAddressSubmitResult$NewAddress;", "Ljava/io/Serializable;", "()V", "id", "", "getId", "()Ljava/lang/String;", "setId", "(Ljava/lang/String;)V", "module-shipping-address_release"}, k = 1, mv = {1, 4, 2})
    public static final class NewAddress implements Serializable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Nullable
        private String id;

        @Nullable
        public final String getId() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1415926579") ? (String) iSurgeon.surgeon$dispatch("-1415926579", new Object[]{this}) : this.id;
        }

        public final void setId(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2102698831")) {
                iSurgeon.surgeon$dispatch("-2102698831", new Object[]{this, str});
            } else {
                this.id = str;
            }
        }
    }

    @Nullable
    public final NewAddress getNewAddress() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2073234474") ? (NewAddress) iSurgeon.surgeon$dispatch("2073234474", new Object[]{this}) : this.newAddress;
    }

    public final void setNewAddress(@Nullable NewAddress newAddress) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1974129958")) {
            iSurgeon.surgeon$dispatch("-1974129958", new Object[]{this, newAddress});
        } else {
            this.newAddress = newAddress;
        }
    }
}
