package com.aliexpress.android.placeorder.types.half;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.shippingaddress.view.AutoFindAddressActivity;
import com.huawei.hms.support.feature.result.CommonConstant;
import java.io.Serializable;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b,\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001c\u0010\f\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\bR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\bR\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0006\"\u0004\b\u0014\u0010\bR\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0006\"\u0004\b\u0017\u0010\bR\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0006\"\u0004\b\u001a\u0010\bR\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0006\"\u0004\b\u001d\u0010\bR\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0006\"\u0004\b \u0010\bR\u001c\u0010!\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0006\"\u0004\b#\u0010\bR\u001c\u0010$\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u0006\"\u0004\b&\u0010\bR\u001c\u0010'\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u0006\"\u0004\b)\u0010\bR\u001c\u0010*\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\u0006\"\u0004\b,\u0010\bR\u001c\u0010-\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010\u0006\"\u0004\b/\u0010\b¨\u00060"}, d2 = {"Lcom/aliexpress/android/placeorder/types/half/SemiAddressItem;", "Ljava/io/Serializable;", "()V", "addressId", "", "getAddressId", "()Ljava/lang/String;", "setAddressId", "(Ljava/lang/String;)V", "addressType", "getAddressType", "setAddressType", "city", "getCity", "setCity", "clickUrl", "getClickUrl", "setClickUrl", "companyName", "getCompanyName", "setCompanyName", "contactPerson", "getContactPerson", "setContactPerson", "country", "getCountry", "setCountry", CommonConstant.KEY_COUNTRY_CODE, "getCountryCode", "setCountryCode", "detailAddress", "getDetailAddress", "setDetailAddress", "divisionName", "getDivisionName", "setDivisionName", "id", "getId", "setId", "spareDetailAddress", "getSpareDetailAddress", "setSpareDetailAddress", "state", "getState", "setState", AutoFindAddressActivity.INTENTEXTRA_ZIP, "getZip", "setZip", "harness-placeorder_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class SemiAddressItem implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    private String addressId;

    @Nullable
    private String addressType;

    @Nullable
    private String city;

    @Nullable
    private String clickUrl;

    @Nullable
    private String companyName;

    @Nullable
    private String contactPerson;

    @Nullable
    private String country;

    @Nullable
    private String countryCode;

    @Nullable
    private String detailAddress;

    @Nullable
    private String divisionName;

    @Nullable
    private String id;

    @Nullable
    private String spareDetailAddress;

    @Nullable
    private String state;

    @Nullable
    private String zip;

    @Nullable
    public final String getAddressId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1341213407") ? (String) iSurgeon.surgeon$dispatch("-1341213407", new Object[]{this}) : this.addressId;
    }

    @Nullable
    public final String getAddressType() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1538289408") ? (String) iSurgeon.surgeon$dispatch("1538289408", new Object[]{this}) : this.addressType;
    }

    @Nullable
    public final String getCity() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1257332049") ? (String) iSurgeon.surgeon$dispatch("-1257332049", new Object[]{this}) : this.city;
    }

    @Nullable
    public final String getClickUrl() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1643960715") ? (String) iSurgeon.surgeon$dispatch("1643960715", new Object[]{this}) : this.clickUrl;
    }

    @Nullable
    public final String getCompanyName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-646423206") ? (String) iSurgeon.surgeon$dispatch("-646423206", new Object[]{this}) : this.companyName;
    }

    @Nullable
    public final String getContactPerson() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2126121465") ? (String) iSurgeon.surgeon$dispatch("-2126121465", new Object[]{this}) : this.contactPerson;
    }

    @Nullable
    public final String getCountry() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1382623032") ? (String) iSurgeon.surgeon$dispatch("-1382623032", new Object[]{this}) : this.country;
    }

    @Nullable
    public final String getCountryCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "179350485") ? (String) iSurgeon.surgeon$dispatch("179350485", new Object[]{this}) : this.countryCode;
    }

    @Nullable
    public final String getDetailAddress() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1605942741") ? (String) iSurgeon.surgeon$dispatch("1605942741", new Object[]{this}) : this.detailAddress;
    }

    @Nullable
    public final String getDivisionName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-189986660") ? (String) iSurgeon.surgeon$dispatch("-189986660", new Object[]{this}) : this.divisionName;
    }

    @Nullable
    public final String getId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-703739745") ? (String) iSurgeon.surgeon$dispatch("-703739745", new Object[]{this}) : this.id;
    }

    @Nullable
    public final String getSpareDetailAddress() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-985757744") ? (String) iSurgeon.surgeon$dispatch("-985757744", new Object[]{this}) : this.spareDetailAddress;
    }

    @Nullable
    public final String getState() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1202022403") ? (String) iSurgeon.surgeon$dispatch("1202022403", new Object[]{this}) : this.state;
    }

    @Nullable
    public final String getZip() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1782214739") ? (String) iSurgeon.surgeon$dispatch("1782214739", new Object[]{this}) : this.zip;
    }

    public final void setAddressId(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-593147531")) {
            iSurgeon.surgeon$dispatch("-593147531", new Object[]{this, str});
        } else {
            this.addressId = str;
        }
    }

    public final void setAddressType(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1857619850")) {
            iSurgeon.surgeon$dispatch("-1857619850", new Object[]{this, str});
        } else {
            this.addressType = str;
        }
    }

    public final void setCity(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-615344625")) {
            iSurgeon.surgeon$dispatch("-615344625", new Object[]{this, str});
        } else {
            this.city = str;
        }
    }

    public final void setClickUrl(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-459153229")) {
            iSurgeon.surgeon$dispatch("-459153229", new Object[]{this, str});
        } else {
            this.clickUrl = str;
        }
    }

    public final void setCompanyName(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-864234148")) {
            iSurgeon.surgeon$dispatch("-864234148", new Object[]{this, str});
        } else {
            this.companyName = str;
        }
    }

    public final void setContactPerson(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "941047631")) {
            iSurgeon.surgeon$dispatch("941047631", new Object[]{this, str});
        } else {
            this.contactPerson = str;
        }
    }

    public final void setCountry(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1527894610")) {
            iSurgeon.surgeon$dispatch("-1527894610", new Object[]{this, str});
        } else {
            this.country = str;
        }
    }

    public final void setCountryCode(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1035053503")) {
            iSurgeon.surgeon$dispatch("-1035053503", new Object[]{this, str});
        } else {
            this.countryCode = str;
        }
    }

    public final void setDetailAddress(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "670921025")) {
            iSurgeon.surgeon$dispatch("670921025", new Object[]{this, str});
        } else {
            this.detailAddress = str;
        }
    }

    public final void setDivisionName(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1196738110")) {
            iSurgeon.surgeon$dispatch("-1196738110", new Object[]{this, str});
        } else {
            this.divisionName = str;
        }
    }

    public final void setId(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1499743457")) {
            iSurgeon.surgeon$dispatch("-1499743457", new Object[]{this, str});
        } else {
            this.id = str;
        }
    }

    public final void setSpareDetailAddress(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-535725554")) {
            iSurgeon.surgeon$dispatch("-535725554", new Object[]{this, str});
        } else {
            this.spareDetailAddress = str;
        }
    }

    public final void setState(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1099356371")) {
            iSurgeon.surgeon$dispatch("1099356371", new Object[]{this, str});
        } else {
            this.state = str;
        }
    }

    public final void setZip(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "832630147")) {
            iSurgeon.surgeon$dispatch("832630147", new Object[]{this, str});
        } else {
            this.zip = str;
        }
    }
}
