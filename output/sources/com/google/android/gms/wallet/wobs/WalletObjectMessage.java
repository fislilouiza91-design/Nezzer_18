package com.google.android.gms.wallet.wobs;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@SafeParcelable.Class(creator = "WalletObjectMessageCreator")
@SafeParcelable.Reserved({1})
public final class WalletObjectMessage extends AbstractSafeParcelable {
    public static final Parcelable.Creator<WalletObjectMessage> CREATOR = new i();

    @SafeParcelable.Field(id = 2)
    String zzgc;

    @SafeParcelable.Field(id = 3)
    String zzgd;

    @SafeParcelable.Field(id = 4)
    TimeInterval zzgh;

    @SafeParcelable.Field(id = 5)
    @Deprecated
    UriData zzgi;

    @SafeParcelable.Field(id = 6)
    @Deprecated
    UriData zzgj;

    public final class a {
    }

    @SafeParcelable.Constructor
    public WalletObjectMessage(@SafeParcelable.Param(id = 2) String str, @SafeParcelable.Param(id = 3) String str2, @SafeParcelable.Param(id = 4) TimeInterval timeInterval, @SafeParcelable.Param(id = 5) UriData uriData, @SafeParcelable.Param(id = 6) UriData uriData2) {
        this.zzgc = str;
        this.zzgd = str2;
        this.zzgh = timeInterval;
        this.zzgi = uriData;
        this.zzgj = uriData2;
    }

    public static a newBuilder() {
        new WalletObjectMessage();
        return new a();
    }

    @Deprecated
    public final UriData getActionUri() {
        return this.zzgi;
    }

    public final String getBody() {
        return this.zzgd;
    }

    public final TimeInterval getDisplayInterval() {
        return this.zzgh;
    }

    public final String getHeader() {
        return this.zzgc;
    }

    @Deprecated
    public final UriData getImageUri() {
        return this.zzgj;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i12) {
        int iP = ai1.a.p(parcel, 20293);
        ai1.a.k(parcel, 2, this.zzgc, false);
        ai1.a.k(parcel, 3, this.zzgd, false);
        ai1.a.j(parcel, 4, this.zzgh, i12, false);
        ai1.a.j(parcel, 5, this.zzgi, i12, false);
        ai1.a.j(parcel, 6, this.zzgj, i12, false);
        ai1.a.q(parcel, iP);
    }

    public WalletObjectMessage() {
    }
}
