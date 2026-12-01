package com.google.android.gms.wallet;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.wallet.wobs.CommonWalletObject;
import com.google.android.gms.wallet.wobs.LabelValueRow;
import com.google.android.gms.wallet.wobs.TextModuleData;
import com.google.android.gms.wallet.wobs.TimeInterval;
import com.google.android.gms.wallet.wobs.UriData;
import com.google.android.gms.wallet.wobs.WalletObjectMessage;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@SafeParcelable.Class(creator = "GiftCardWalletObjectCreator")
@SafeParcelable.Reserved({1})
public final class GiftCardWalletObject extends AbstractSafeParcelable {
    public static final Parcelable.Creator<GiftCardWalletObject> CREATOR = new s();

    @SafeParcelable.Field(id = 4)
    String pin;

    @SafeParcelable.Field(id = 2)
    CommonWalletObject zzbn;

    @SafeParcelable.Field(id = 3)
    String zzbo;

    @SafeParcelable.Field(id = 5)
    @Deprecated
    String zzbp;

    @SafeParcelable.Field(id = 6)
    long zzbq;

    @SafeParcelable.Field(id = 7)
    String zzbr;

    @SafeParcelable.Field(id = 8)
    long zzbs;

    @SafeParcelable.Field(id = 9)
    String zzbt;

    public final class a {
    }

    public GiftCardWalletObject() {
        this.zzbn = CommonWalletObject.this;
    }

    public static a newBuilder() {
        new GiftCardWalletObject();
        a aVar = new a();
        CommonWalletObject.zzg();
        return aVar;
    }

    public final String getBalanceCurrencyCode() {
        return this.zzbr;
    }

    public final long getBalanceMicros() {
        return this.zzbq;
    }

    public final long getBalanceUpdateTime() {
        return this.zzbs;
    }

    public final String getBarcodeAlternateText() {
        return this.zzbn.getBarcodeAlternateText();
    }

    @Deprecated
    public final String getBarcodeLabel() {
        return this.zzbn.getBarcodeLabel();
    }

    public final String getBarcodeType() {
        return this.zzbn.getBarcodeType();
    }

    public final String getBarcodeValue() {
        return this.zzbn.getBarcodeValue();
    }

    @Deprecated
    public final String getCardIdentifier() {
        return this.zzbp;
    }

    public final String getCardNumber() {
        return this.zzbo;
    }

    public final String getClassId() {
        return this.zzbn.getClassId();
    }

    public final String getEventNumber() {
        return this.zzbt;
    }

    public final String getId() {
        return this.zzbn.getId();
    }

    public final ArrayList<UriData> getImageModuleDataMainImageUris() {
        return this.zzbn.getImageModuleDataMainImageUris();
    }

    @Deprecated
    public final String getInfoModuleDataHexBackgroundColor() {
        return this.zzbn.getInfoModuleDataHexBackgroundColor();
    }

    @Deprecated
    public final String getInfoModuleDataHexFontColor() {
        return this.zzbn.getInfoModuleDataHexFontColor();
    }

    public final ArrayList<LabelValueRow> getInfoModuleDataLabelValueRows() {
        return this.zzbn.getInfoModuleDataLabelValueRows();
    }

    public final boolean getInfoModuleDataShowLastUpdateTime() {
        return this.zzbn.getInfoModuleDataShowLastUpdateTime();
    }

    public final String getIssuerName() {
        return this.zzbn.getIssuerName();
    }

    public final ArrayList<UriData> getLinksModuleDataUris() {
        return this.zzbn.getLinksModuleDataUris();
    }

    public final ArrayList<LatLng> getLocations() {
        return this.zzbn.getLocations();
    }

    public final ArrayList<WalletObjectMessage> getMessages() {
        return this.zzbn.getMessages();
    }

    public final String getPin() {
        return this.pin;
    }

    public final int getState() {
        return this.zzbn.getState();
    }

    public final ArrayList<TextModuleData> getTextModulesData() {
        return this.zzbn.getTextModulesData();
    }

    public final String getTitle() {
        return this.zzbn.getName();
    }

    public final TimeInterval getValidTimeInterval() {
        return this.zzbn.getValidTimeInterval();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iP = ai1.a.p(parcel, 20293);
        ai1.a.j(parcel, 2, this.zzbn, i, false);
        ai1.a.k(parcel, 3, this.zzbo, false);
        ai1.a.k(parcel, 4, this.pin, false);
        ai1.a.k(parcel, 5, this.zzbp, false);
        long j = this.zzbq;
        ai1.a.r(parcel, 6, 8);
        parcel.writeLong(j);
        ai1.a.k(parcel, 7, this.zzbr, false);
        long j2 = this.zzbs;
        ai1.a.r(parcel, 8, 8);
        parcel.writeLong(j2);
        ai1.a.k(parcel, 9, this.zzbt, false);
        ai1.a.q(parcel, iP);
    }

    @SafeParcelable.Constructor
    public GiftCardWalletObject(@SafeParcelable.Param(id = 2) CommonWalletObject commonWalletObject, @SafeParcelable.Param(id = 3) String str, @SafeParcelable.Param(id = 4) String str2, @SafeParcelable.Param(id = 5) String str3, @SafeParcelable.Param(id = 6) long j, @SafeParcelable.Param(id = 7) String str4, @SafeParcelable.Param(id = 8) long j2, @SafeParcelable.Param(id = 9) String str5) {
        CommonWalletObject commonWalletObject2 = CommonWalletObject.this;
        this.zzbn = commonWalletObject;
        this.zzbo = str;
        this.pin = str2;
        this.zzbq = j;
        this.zzbr = str4;
        this.zzbs = j2;
        this.zzbt = str5;
        this.zzbp = str3;
    }
}
