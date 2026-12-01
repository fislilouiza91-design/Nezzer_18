package com.aliexpress.module.shippingaddress.view.ultron.aer.fias.autocomplete.pojo;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.huawei.hms.support.feature.result.CommonConstant;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\nJ\u0006\u0010\u0013\u001a\u00020\u0014R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\f¨\u0006\u0015"}, d2 = {"Lcom/aliexpress/module/shippingaddress/view/ultron/aer/fias/autocomplete/pojo/AddressAutoComplete;", "", CommonConstant.KEY_COUNTRY_CODE, "", "addressId", "address", "title", "token", "addressLevel", "Lcom/aliexpress/module/shippingaddress/view/ultron/aer/fias/autocomplete/pojo/AddressLevel;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/aliexpress/module/shippingaddress/view/ultron/aer/fias/autocomplete/pojo/AddressLevel;)V", "getAddress", "()Ljava/lang/String;", "getAddressId", "getAddressLevel", "()Lcom/aliexpress/module/shippingaddress/view/ultron/aer/fias/autocomplete/pojo/AddressLevel;", "getCountryCode", "getTitle", "getToken", "isFullAddressItem", "", "module-shipping-address_release"}, k = 1, mv = {1, 4, 2})
public final class AddressAutoComplete {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    private final String address;

    @NotNull
    private final String addressId;

    @Nullable
    private final AddressLevel addressLevel;

    @NotNull
    private final String countryCode;

    @Nullable
    private final String title;

    @NotNull
    private final String token;

    public AddressAutoComplete(@NotNull String countryCode, @NotNull String addressId, @NotNull String address, @Nullable String str, @NotNull String token, @Nullable AddressLevel addressLevel) {
        i.f(countryCode, "countryCode");
        i.f(addressId, "addressId");
        i.f(address, "address");
        i.f(token, "token");
        this.countryCode = countryCode;
        this.addressId = addressId;
        this.address = address;
        this.title = str;
        this.token = token;
        this.addressLevel = addressLevel;
    }

    @NotNull
    public final String getAddress() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1389074235") ? (String) iSurgeon.surgeon$dispatch("-1389074235", new Object[]{this}) : this.address;
    }

    @NotNull
    public final String getAddressId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "823963648") ? (String) iSurgeon.surgeon$dispatch("823963648", new Object[]{this}) : this.addressId;
    }

    @Nullable
    public final AddressLevel getAddressLevel() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1320393923") ? (AddressLevel) iSurgeon.surgeon$dispatch("-1320393923", new Object[]{this}) : this.addressLevel;
    }

    @NotNull
    public final String getCountryCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2144638220") ? (String) iSurgeon.surgeon$dispatch("-2144638220", new Object[]{this}) : this.countryCode;
    }

    @Nullable
    public final String getTitle() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1593221463") ? (String) iSurgeon.surgeon$dispatch("-1593221463", new Object[]{this}) : this.title;
    }

    @NotNull
    public final String getToken() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1324557366") ? (String) iSurgeon.surgeon$dispatch("-1324557366", new Object[]{this}) : this.token;
    }

    public final boolean isFullAddressItem() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "693880167")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("693880167", new Object[]{this})).booleanValue();
        }
        return this.addressLevel == AddressLevel.STREET_NO;
    }

    public /* synthetic */ AddressAutoComplete(String str, String str2, String str3, String str4, String str5, AddressLevel addressLevel, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, str5, (i12 & 32) != 0 ? null : addressLevel);
    }
}
