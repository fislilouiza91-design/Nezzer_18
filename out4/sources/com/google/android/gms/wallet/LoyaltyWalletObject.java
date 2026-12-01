package com.google.android.gms.wallet;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.wallet.wobs.LabelValueRow;
import com.google.android.gms.wallet.wobs.LoyaltyPoints;
import com.google.android.gms.wallet.wobs.TextModuleData;
import com.google.android.gms.wallet.wobs.TimeInterval;
import com.google.android.gms.wallet.wobs.UriData;
import com.google.android.gms.wallet.wobs.WalletObjectMessage;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@SafeParcelable.Class(creator = "LoyaltyWalletObjectCreator")
@SafeParcelable.Reserved({1})
public final class LoyaltyWalletObject extends AbstractSafeParcelable {
    public static final Parcelable.Creator<LoyaltyWalletObject> CREATOR = new v();

    @SafeParcelable.Field(id = 12)
    int state;

    @SafeParcelable.Field(id = 2)
    String zzce;

    @SafeParcelable.Field(id = 3)
    String zzcf;

    @SafeParcelable.Field(id = 4)
    String zzcg;

    @SafeParcelable.Field(id = 5)
    String zzch;

    @SafeParcelable.Field(id = 6)
    String zzci;

    @SafeParcelable.Field(id = 7)
    String zzcj;

    @SafeParcelable.Field(id = 8)
    String zzck;

    @SafeParcelable.Field(id = 9)
    String zzcl;

    @SafeParcelable.Field(id = 10)
    @Deprecated
    String zzcm;

    @SafeParcelable.Field(id = 11)
    String zzcn;

    @SafeParcelable.Field(defaultValueUnchecked = "com.google.android.gms.common.util.ArrayUtils.newArrayList()", id = 13)
    ArrayList<WalletObjectMessage> zzco;

    @SafeParcelable.Field(id = 14)
    TimeInterval zzcp;

    @SafeParcelable.Field(defaultValueUnchecked = "com.google.android.gms.common.util.ArrayUtils.newArrayList()", id = 15)
    ArrayList<LatLng> zzcq;

    @SafeParcelable.Field(id = 16)
    @Deprecated
    String zzcr;

    @SafeParcelable.Field(id = 17)
    @Deprecated
    String zzcs;

    @SafeParcelable.Field(defaultValueUnchecked = "com.google.android.gms.common.util.ArrayUtils.newArrayList()", id = 18)
    ArrayList<LabelValueRow> zzct;

    @SafeParcelable.Field(id = 19)
    boolean zzcu;

    @SafeParcelable.Field(defaultValueUnchecked = "com.google.android.gms.common.util.ArrayUtils.newArrayList()", id = 20)
    ArrayList<UriData> zzcv;

    @SafeParcelable.Field(defaultValueUnchecked = "com.google.android.gms.common.util.ArrayUtils.newArrayList()", id = 21)
    ArrayList<TextModuleData> zzcw;

    @SafeParcelable.Field(defaultValueUnchecked = "com.google.android.gms.common.util.ArrayUtils.newArrayList()", id = 22)
    ArrayList<UriData> zzcx;

    @SafeParcelable.Field(id = 23)
    LoyaltyPoints zzcy;

    public final class a {
    }

    @SafeParcelable.Constructor
    public LoyaltyWalletObject(@SafeParcelable.Param(id = 2) String str, @SafeParcelable.Param(id = 3) String str2, @SafeParcelable.Param(id = 4) String str3, @SafeParcelable.Param(id = 5) String str4, @SafeParcelable.Param(id = 6) String str5, @SafeParcelable.Param(id = 7) String str6, @SafeParcelable.Param(id = 8) String str7, @SafeParcelable.Param(id = 9) String str8, @SafeParcelable.Param(id = 10) String str9, @SafeParcelable.Param(id = 11) String str10, @SafeParcelable.Param(id = 12) int i, @SafeParcelable.Param(id = 13) ArrayList<WalletObjectMessage> arrayList, @SafeParcelable.Param(id = 14) TimeInterval timeInterval, @SafeParcelable.Param(id = 15) ArrayList<LatLng> arrayList2, @SafeParcelable.Param(id = 16) String str11, @SafeParcelable.Param(id = 17) String str12, @SafeParcelable.Param(id = 18) ArrayList<LabelValueRow> arrayList3, @SafeParcelable.Param(id = 19) boolean z, @SafeParcelable.Param(id = 20) ArrayList<UriData> arrayList4, @SafeParcelable.Param(id = 21) ArrayList<TextModuleData> arrayList5, @SafeParcelable.Param(id = 22) ArrayList<UriData> arrayList6, @SafeParcelable.Param(id = 23) LoyaltyPoints loyaltyPoints) {
        this.zzce = str;
        this.zzcf = str2;
        this.zzcg = str3;
        this.zzch = str4;
        this.zzci = str5;
        this.zzcj = str6;
        this.zzck = str7;
        this.zzcl = str8;
        this.zzcm = str9;
        this.zzcn = str10;
        this.state = i;
        this.zzco = arrayList;
        this.zzcp = timeInterval;
        this.zzcq = arrayList2;
        this.zzcr = str11;
        this.zzcs = str12;
        this.zzct = arrayList3;
        this.zzcu = z;
        this.zzcv = arrayList4;
        this.zzcw = arrayList5;
        this.zzcx = arrayList6;
        this.zzcy = loyaltyPoints;
    }

    public static a newBuilder() {
        new LoyaltyWalletObject();
        return new a();
    }

    public final String getAccountId() {
        return this.zzcf;
    }

    public final String getAccountName() {
        return this.zzci;
    }

    public final String getBarcodeAlternateText() {
        return this.zzcj;
    }

    @Deprecated
    public final String getBarcodeLabel() {
        return this.zzcm;
    }

    public final String getBarcodeType() {
        return this.zzck;
    }

    public final String getBarcodeValue() {
        return this.zzcl;
    }

    public final String getClassId() {
        return this.zzcn;
    }

    public final String getId() {
        return this.zzce;
    }

    public final ArrayList<UriData> getImageModuleDataMainImageUris() {
        return this.zzcv;
    }

    @Deprecated
    public final String getInfoModuleDataHexBackgroundColor() {
        return this.zzcs;
    }

    @Deprecated
    public final String getInfoModuleDataHexFontColor() {
        return this.zzcr;
    }

    public final ArrayList<LabelValueRow> getInfoModuleDataLabelValueRows() {
        return this.zzct;
    }

    public final boolean getInfoModuleDataShowLastUpdateTime() {
        return this.zzcu;
    }

    public final String getIssuerName() {
        return this.zzcg;
    }

    public final ArrayList<UriData> getLinksModuleDataUris() {
        return this.zzcx;
    }

    public final ArrayList<LatLng> getLocations() {
        return this.zzcq;
    }

    public final LoyaltyPoints getLoyaltyPoints() {
        return this.zzcy;
    }

    public final ArrayList<WalletObjectMessage> getMessages() {
        return this.zzco;
    }

    public final String getProgramName() {
        return this.zzch;
    }

    public final int getState() {
        return this.state;
    }

    public final ArrayList<TextModuleData> getTextModulesData() {
        return this.zzcw;
    }

    public final TimeInterval getValidTimeInterval() {
        return this.zzcp;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iP = ai1.a.p(parcel, 20293);
        ai1.a.k(parcel, 2, this.zzce, false);
        ai1.a.k(parcel, 3, this.zzcf, false);
        ai1.a.k(parcel, 4, this.zzcg, false);
        ai1.a.k(parcel, 5, this.zzch, false);
        ai1.a.k(parcel, 6, this.zzci, false);
        ai1.a.k(parcel, 7, this.zzcj, false);
        ai1.a.k(parcel, 8, this.zzck, false);
        ai1.a.k(parcel, 9, this.zzcl, false);
        ai1.a.k(parcel, 10, this.zzcm, false);
        ai1.a.k(parcel, 11, this.zzcn, false);
        int i2 = this.state;
        ai1.a.r(parcel, 12, 4);
        parcel.writeInt(i2);
        ai1.a.o(parcel, 13, this.zzco, false);
        ai1.a.j(parcel, 14, this.zzcp, i, false);
        ai1.a.o(parcel, 15, this.zzcq, false);
        ai1.a.k(parcel, 16, this.zzcr, false);
        ai1.a.k(parcel, 17, this.zzcs, false);
        ai1.a.o(parcel, 18, this.zzct, false);
        boolean z = this.zzcu;
        ai1.a.r(parcel, 19, 4);
        parcel.writeInt(z ? 1 : 0);
        ai1.a.o(parcel, 20, this.zzcv, false);
        ai1.a.o(parcel, 21, this.zzcw, false);
        ai1.a.o(parcel, 22, this.zzcx, false);
        ai1.a.j(parcel, 23, this.zzcy, i, false);
        ai1.a.q(parcel, iP);
    }

    public LoyaltyWalletObject() {
        this.zzco = new ArrayList<>();
        this.zzcq = new ArrayList<>();
        this.zzct = new ArrayList<>();
        this.zzcv = new ArrayList<>();
        this.zzcw = new ArrayList<>();
        this.zzcx = new ArrayList<>();
    }
}
