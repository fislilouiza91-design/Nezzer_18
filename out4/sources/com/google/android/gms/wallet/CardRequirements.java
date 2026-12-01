package com.google.android.gms.wallet;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@SafeParcelable.Class(creator = "CardRequirementsCreator")
public final class CardRequirements extends AbstractSafeParcelable {
    public static final Parcelable.Creator<CardRequirements> CREATOR = new o();

    @SafeParcelable.Field(id = 1)
    ArrayList<Integer> zzao;

    @SafeParcelable.Field(defaultValue = "true", id = 2)
    boolean zzap;

    @SafeParcelable.Field(id = 3)
    boolean zzaq;

    @SafeParcelable.Field(id = 4)
    int zzar;

    public final class a {
    }

    @SafeParcelable.Constructor
    public CardRequirements(@SafeParcelable.Param(id = 1) ArrayList<Integer> arrayList, @SafeParcelable.Param(id = 2) boolean z, @SafeParcelable.Param(id = 3) boolean z2, @SafeParcelable.Param(id = 4) int i) {
        this.zzao = arrayList;
        this.zzap = z;
        this.zzaq = z2;
        this.zzar = i;
    }

    public static a newBuilder() {
        new CardRequirements();
        return new a();
    }

    public final boolean allowPrepaidCards() {
        return this.zzap;
    }

    @Nullable
    public final ArrayList<Integer> getAllowedCardNetworks() {
        return this.zzao;
    }

    public final int getBillingAddressFormat() {
        return this.zzar;
    }

    public final boolean isBillingAddressRequired() {
        return this.zzaq;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iP = ai1.a.p(parcel, 20293);
        ai1.a.g(parcel, 1, this.zzao);
        boolean z = this.zzap;
        ai1.a.r(parcel, 2, 4);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = this.zzaq;
        ai1.a.r(parcel, 3, 4);
        parcel.writeInt(z2 ? 1 : 0);
        int i2 = this.zzar;
        ai1.a.r(parcel, 4, 4);
        parcel.writeInt(i2);
        ai1.a.q(parcel, iP);
    }

    private CardRequirements() {
        this.zzap = true;
    }
}
