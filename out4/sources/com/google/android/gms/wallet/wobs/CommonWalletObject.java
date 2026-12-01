package com.google.android.gms.wallet.wobs;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.annotation.KeepName;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.maps.model.LatLng;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@KeepName
@SafeParcelable.Class(creator = "CommonWalletObjectCreator")
@SafeParcelable.Reserved({1})
public class CommonWalletObject extends AbstractSafeParcelable {
    public static final Parcelable.Creator<CommonWalletObject> CREATOR = new com.google.android.gms.wallet.wobs.a();

    @SafeParcelable.Field(id = 4)
    String name;

    @SafeParcelable.Field(id = 10)
    int state;

    @SafeParcelable.Field(id = 2)
    String zzce;

    @SafeParcelable.Field(id = 5)
    String zzcg;

    @SafeParcelable.Field(id = 6)
    String zzcj;

    @SafeParcelable.Field(id = 7)
    String zzck;

    @SafeParcelable.Field(id = 8)
    String zzcl;

    @SafeParcelable.Field(id = 9)
    @Deprecated
    String zzcm;

    @SafeParcelable.Field(id = 3)
    String zzcn;

    @SafeParcelable.Field(defaultValueUnchecked = "com.google.android.gms.common.util.ArrayUtils.newArrayList()", id = 11)
    ArrayList<WalletObjectMessage> zzco;

    @SafeParcelable.Field(id = 12)
    TimeInterval zzcp;

    @SafeParcelable.Field(defaultValueUnchecked = "com.google.android.gms.common.util.ArrayUtils.newArrayList()", id = 13)
    ArrayList<LatLng> zzcq;

    @SafeParcelable.Field(id = 14)
    @Deprecated
    String zzcr;

    @SafeParcelable.Field(id = 15)
    @Deprecated
    String zzcs;

    @SafeParcelable.Field(defaultValueUnchecked = "com.google.android.gms.common.util.ArrayUtils.newArrayList()", id = 16)
    ArrayList<LabelValueRow> zzct;

    @SafeParcelable.Field(id = 17)
    boolean zzcu;

    @SafeParcelable.Field(defaultValueUnchecked = "com.google.android.gms.common.util.ArrayUtils.newArrayList()", id = 18)
    ArrayList<UriData> zzcv;

    @SafeParcelable.Field(defaultValueUnchecked = "com.google.android.gms.common.util.ArrayUtils.newArrayList()", id = 19)
    ArrayList<TextModuleData> zzcw;

    @SafeParcelable.Field(defaultValueUnchecked = "com.google.android.gms.common.util.ArrayUtils.newArrayList()", id = 20)
    ArrayList<UriData> zzcx;

    public final class a {
        public a() {
        }

        public final void a(String str) {
            CommonWalletObject.this.zzce = str;
        }
    }

    @SafeParcelable.Constructor
    public CommonWalletObject(@SafeParcelable.Param(id = 2) String str, @SafeParcelable.Param(id = 3) String str2, @SafeParcelable.Param(id = 4) String str3, @SafeParcelable.Param(id = 5) String str4, @SafeParcelable.Param(id = 6) String str5, @SafeParcelable.Param(id = 7) String str6, @SafeParcelable.Param(id = 8) String str7, @SafeParcelable.Param(id = 9) String str8, @SafeParcelable.Param(id = 10) int i, @SafeParcelable.Param(id = 11) ArrayList<WalletObjectMessage> arrayList, @SafeParcelable.Param(id = 12) TimeInterval timeInterval, @SafeParcelable.Param(id = 13) ArrayList<LatLng> arrayList2, @SafeParcelable.Param(id = 14) String str9, @SafeParcelable.Param(id = 15) String str10, @SafeParcelable.Param(id = 16) ArrayList<LabelValueRow> arrayList3, @SafeParcelable.Param(id = 17) boolean z, @SafeParcelable.Param(id = 18) ArrayList<UriData> arrayList4, @SafeParcelable.Param(id = 19) ArrayList<TextModuleData> arrayList5, @SafeParcelable.Param(id = 20) ArrayList<UriData> arrayList6) {
        this.zzce = str;
        this.zzcn = str2;
        this.name = str3;
        this.zzcg = str4;
        this.zzcj = str5;
        this.zzck = str6;
        this.zzcl = str7;
        this.zzcm = str8;
        this.state = i;
        this.zzco = arrayList;
        this.zzcp = timeInterval;
        this.zzcq = arrayList2;
        this.zzcr = str9;
        this.zzcs = str10;
        this.zzct = arrayList3;
        this.zzcu = z;
        this.zzcv = arrayList4;
        this.zzcw = arrayList5;
        this.zzcx = arrayList6;
    }

    public static a zzg() {
        return new CommonWalletObject().new a();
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

    public final ArrayList<WalletObjectMessage> getMessages() {
        return this.zzco;
    }

    public final String getName() {
        return this.name;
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
    public void writeToParcel(Parcel parcel, int i) {
        int iP = ai1.a.p(parcel, 20293);
        ai1.a.k(parcel, 2, this.zzce, false);
        ai1.a.k(parcel, 3, this.zzcn, false);
        ai1.a.k(parcel, 4, this.name, false);
        ai1.a.k(parcel, 5, this.zzcg, false);
        ai1.a.k(parcel, 6, this.zzcj, false);
        ai1.a.k(parcel, 7, this.zzck, false);
        ai1.a.k(parcel, 8, this.zzcl, false);
        ai1.a.k(parcel, 9, this.zzcm, false);
        int i2 = this.state;
        ai1.a.r(parcel, 10, 4);
        parcel.writeInt(i2);
        ai1.a.o(parcel, 11, this.zzco, false);
        ai1.a.j(parcel, 12, this.zzcp, i, false);
        ai1.a.o(parcel, 13, this.zzcq, false);
        ai1.a.k(parcel, 14, this.zzcr, false);
        ai1.a.k(parcel, 15, this.zzcs, false);
        ai1.a.o(parcel, 16, this.zzct, false);
        boolean z = this.zzcu;
        ai1.a.r(parcel, 17, 4);
        parcel.writeInt(z ? 1 : 0);
        ai1.a.o(parcel, 18, this.zzcv, false);
        ai1.a.o(parcel, 19, this.zzcw, false);
        ai1.a.o(parcel, 20, this.zzcx, false);
        ai1.a.q(parcel, iP);
    }

    public CommonWalletObject() {
        this.zzco = new ArrayList<>();
        this.zzcq = new ArrayList<>();
        this.zzct = new ArrayList<>();
        this.zzcv = new ArrayList<>();
        this.zzcw = new ArrayList<>();
        this.zzcx = new ArrayList<>();
    }
}
