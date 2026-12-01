package com.google.android.gms.wallet;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@SafeParcelable.Class(creator = "InstrumentInfoCreator")
@SafeParcelable.Reserved({1})
public final class InstrumentInfo extends AbstractSafeParcelable {
    public static final int CARD_CLASS_CREDIT = 1;
    public static final int CARD_CLASS_DEBIT = 2;
    public static final int CARD_CLASS_PREPAID = 3;
    public static final int CARD_CLASS_UNKNOWN = 0;
    public static final Parcelable.Creator<InstrumentInfo> CREATOR = new t();

    @SafeParcelable.Field(getter = "getCardClass", id = 4)
    private int zzam;

    @SafeParcelable.Field(getter = "getInstrumentType", id = 2)
    private String zzbw;

    @SafeParcelable.Field(getter = "getInstrumentDetails", id = 3)
    private String zzbx;

    @Retention(RetentionPolicy.SOURCE)
    public @interface CardClass {
    }

    @SafeParcelable.Constructor
    public InstrumentInfo(@SafeParcelable.Param(id = 2) String str, @SafeParcelable.Param(id = 3) String str2, @SafeParcelable.Param(id = 4) int i12) {
        this.zzbw = str;
        this.zzbx = str2;
        this.zzam = i12;
    }

    public final int getCardClass() {
        int i12 = this.zzam;
        if (i12 == 1 || i12 == 2 || i12 == 3) {
            return i12;
        }
        return 0;
    }

    public final String getInstrumentDetails() {
        return this.zzbx;
    }

    public final String getInstrumentType() {
        return this.zzbw;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i12) {
        int iP = ai1.a.p(parcel, 20293);
        ai1.a.k(parcel, 2, getInstrumentType(), false);
        ai1.a.k(parcel, 3, getInstrumentDetails(), false);
        int cardClass = getCardClass();
        ai1.a.r(parcel, 4, 4);
        parcel.writeInt(cardClass);
        ai1.a.q(parcel, iP);
    }

    private InstrumentInfo() {
    }
}
