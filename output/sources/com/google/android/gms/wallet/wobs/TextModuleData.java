package com.google.android.gms.wallet.wobs;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@SafeParcelable.Class(creator = "TextModuleDataCreator")
@SafeParcelable.Reserved({1})
public final class TextModuleData extends AbstractSafeParcelable {
    public static final Parcelable.Creator<TextModuleData> CREATOR = new f();

    @SafeParcelable.Field(id = 2)
    private String zzgc;

    @SafeParcelable.Field(id = 3)
    private String zzgd;

    @SafeParcelable.Constructor
    public TextModuleData(@SafeParcelable.Param(id = 2) String str, @SafeParcelable.Param(id = 3) String str2) {
        this.zzgc = str;
        this.zzgd = str2;
    }

    public final String getBody() {
        return this.zzgd;
    }

    public final String getHeader() {
        return this.zzgc;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i12) {
        int iP = ai1.a.p(parcel, 20293);
        ai1.a.k(parcel, 2, this.zzgc, false);
        ai1.a.k(parcel, 3, this.zzgd, false);
        ai1.a.q(parcel, iP);
    }

    public TextModuleData() {
    }
}
