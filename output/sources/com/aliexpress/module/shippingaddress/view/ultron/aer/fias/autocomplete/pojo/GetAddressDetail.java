package com.aliexpress.module.shippingaddress.view.ultron.aer.fias.autocomplete.pojo;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.shippingaddress.view.AutoFindAddressActivity;
import com.huawei.hms.support.feature.result.CommonConstant;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0002\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u0012"}, d2 = {"Lcom/aliexpress/module/shippingaddress/view/ultron/aer/fias/autocomplete/pojo/GetAddressDetail;", "", "addressId", "", "detailAddress", AutoFindAddressActivity.INTENTEXTRA_ZIP, CommonConstant.KEY_COUNTRY_CODE, "divisions", "", "Lcom/aliexpress/module/shippingaddress/view/ultron/aer/fias/autocomplete/pojo/Division;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getAddressId", "()Ljava/lang/String;", "getCountryCode", "getDetailAddress", "getDivisions", "()Ljava/util/List;", "getZip", "module-shipping-address_release"}, k = 1, mv = {1, 4, 2})
public final class GetAddressDetail {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    private final String addressId;

    @NotNull
    private final String countryCode;

    @NotNull
    private final String detailAddress;

    @NotNull
    private final List<Division> divisions;

    @NotNull
    private final String zip;

    public GetAddressDetail(@NotNull String addressId, @NotNull String detailAddress, @NotNull String zip, @NotNull String countryCode, @NotNull List<Division> divisions) {
        i.f(addressId, "addressId");
        i.f(detailAddress, "detailAddress");
        i.f(zip, "zip");
        i.f(countryCode, "countryCode");
        i.f(divisions, "divisions");
        this.addressId = addressId;
        this.detailAddress = detailAddress;
        this.zip = zip;
        this.countryCode = countryCode;
        this.divisions = divisions;
    }

    @NotNull
    public final String getAddressId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1199039573") ? (String) iSurgeon.surgeon$dispatch("1199039573", new Object[]{this}) : this.addressId;
    }

    @NotNull
    public final String getCountryCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1821040137") ? (String) iSurgeon.surgeon$dispatch("1821040137", new Object[]{this}) : this.countryCode;
    }

    @NotNull
    public final String getDetailAddress() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1278266615") ? (String) iSurgeon.surgeon$dispatch("-1278266615", new Object[]{this}) : this.detailAddress;
    }

    @NotNull
    public final List<Division> getDivisions() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "7887027") ? (List) iSurgeon.surgeon$dispatch("7887027", new Object[]{this}) : this.divisions;
    }

    @NotNull
    public final String getZip() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1463031431") ? (String) iSurgeon.surgeon$dispatch("1463031431", new Object[]{this}) : this.zip;
    }
}
