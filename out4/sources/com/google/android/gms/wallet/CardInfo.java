package com.google.android.gms.wallet;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.identity.intents.model.UserAddress;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@SafeParcelable.Class(creator = "CardInfoCreator")
public final class CardInfo extends AbstractSafeParcelable {
    public static final Parcelable.Creator<CardInfo> CREATOR = new n();

    @SafeParcelable.Field(id = 1)
    private String zzaj;

    @SafeParcelable.Field(id = 2)
    private String zzak;

    @SafeParcelable.Field(id = 3)
    private String zzal;

    @SafeParcelable.Field(id = 4)
    private int zzam;

    @SafeParcelable.Field(id = 5)
    private UserAddress zzan;

    @SafeParcelable.Constructor
    public CardInfo(@SafeParcelable.Param(id = 1) String str, @SafeParcelable.Param(id = 2) String str2, @SafeParcelable.Param(id = 3) String str3, @SafeParcelable.Param(id = 4) int i, @SafeParcelable.Param(id = 5) UserAddress userAddress) {
        this.zzaj = str;
        this.zzak = str2;
        this.zzal = str3;
        this.zzam = i;
        this.zzan = userAddress;
    }

    @Nullable
    public final UserAddress getBillingAddress() {
        return this.zzan;
    }

    public final int getCardClass() {
        int i = this.zzam;
        if (i == 1 || i == 2 || i == 3) {
            return i;
        }
        return 0;
    }

    public final String getCardDescription() {
        return this.zzaj;
    }

    public final String getCardDetails() {
        return this.zzal;
    }

    public final String getCardNetwork() {
        return this.zzak;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iP = ai1.a.p(parcel, 20293);
        ai1.a.k(parcel, 1, this.zzaj, false);
        ai1.a.k(parcel, 2, this.zzak, false);
        ai1.a.k(parcel, 3, this.zzal, false);
        int i2 = this.zzam;
        ai1.a.r(parcel, 4, 4);
        parcel.writeInt(i2);
        ai1.a.j(parcel, 5, this.zzan, i, false);
        ai1.a.q(parcel, iP);
    }

    private CardInfo() {
    }
}
