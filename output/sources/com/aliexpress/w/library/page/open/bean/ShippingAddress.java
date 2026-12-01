package com.aliexpress.w.library.page.open.bean;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.io.Serializable;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0017\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001c\u0010\f\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\bR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\bR\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0006\"\u0004\b\u0014\u0010\bR\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0006\"\u0004\b\u0017\u0010\bR\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0006\"\u0004\b\u001a\u0010\b¨\u0006\u001b"}, d2 = {"Lcom/aliexpress/w/library/page/open/bean/ShippingAddress;", "Ljava/io/Serializable;", "()V", "addressLine1", "", "getAddressLine1", "()Ljava/lang/String;", "setAddressLine1", "(Ljava/lang/String;)V", "addressLine2", "getAddressLine2", "setAddressLine2", "contactName", "getContactName", "setContactName", "country", "getCountry", "setCountry", FirebaseAnalytics.Param.LOCATION, "getLocation", "setLocation", "userAddressId", "getUserAddressId", "setUserAddressId", "zipCode", "getZipCode", "setZipCode", "module-w_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ShippingAddress implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    private String addressLine1;

    @Nullable
    private String addressLine2;

    @Nullable
    private String contactName;

    @Nullable
    private String country;

    @Nullable
    private String location;

    @Nullable
    private String userAddressId;

    @Nullable
    private String zipCode;

    @Nullable
    public final String getAddressLine1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-4641677") ? (String) iSurgeon.surgeon$dispatch("-4641677", new Object[]{this}) : this.addressLine1;
    }

    @Nullable
    public final String getAddressLine2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "206709236") ? (String) iSurgeon.surgeon$dispatch("206709236", new Object[]{this}) : this.addressLine2;
    }

    @Nullable
    public final String getContactName() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1246865609") ? (String) iSurgeon.surgeon$dispatch("-1246865609", new Object[]{this}) : this.contactName;
    }

    @Nullable
    public final String getCountry() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1402236670") ? (String) iSurgeon.surgeon$dispatch("-1402236670", new Object[]{this}) : this.country;
    }

    @Nullable
    public final String getLocation() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2065812095") ? (String) iSurgeon.surgeon$dispatch("2065812095", new Object[]{this}) : this.location;
    }

    @Nullable
    public final String getUserAddressId() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1156797872") ? (String) iSurgeon.surgeon$dispatch("-1156797872", new Object[]{this}) : this.userAddressId;
    }

    @Nullable
    public final String getZipCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "338443802") ? (String) iSurgeon.surgeon$dispatch("338443802", new Object[]{this}) : this.zipCode;
    }

    public final void setAddressLine1(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "253989067")) {
            iSurgeon.surgeon$dispatch("253989067", new Object[]{this, str});
        } else {
            this.addressLine1 = str;
        }
    }

    public final void setAddressLine2(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1784067222")) {
            iSurgeon.surgeon$dispatch("-1784067222", new Object[]{this, str});
        } else {
            this.addressLine2 = str;
        }
    }

    public final void setContactName(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1996887839")) {
            iSurgeon.surgeon$dispatch("1996887839", new Object[]{this, str});
        } else {
            this.contactName = str;
        }
    }

    public final void setCountry(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2135917388")) {
            iSurgeon.surgeon$dispatch("-2135917388", new Object[]{this, str});
        } else {
            this.country = str;
        }
    }

    public final void setLocation(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-266662337")) {
            iSurgeon.surgeon$dispatch("-266662337", new Object[]{this, str});
        } else {
            this.location = str;
        }
    }

    public final void setUserAddressId(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "925307942")) {
            iSurgeon.surgeon$dispatch("925307942", new Object[]{this, str});
        } else {
            this.userAddressId = str;
        }
    }

    public final void setZipCode(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "285569692")) {
            iSurgeon.surgeon$dispatch("285569692", new Object[]{this, str});
        } else {
            this.zipCode = str;
        }
    }
}
