package com.google.android.gms.wallet;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@SafeParcelable.Class(creator = "CardRequirementsCreator")
public final class CardRequirements extends AbstractSafeParcelable {
    public static final Parcelable.Creator<CardRequirements> CREATOR = new o();

    @SafeParcelable.Field(id = 1)
    ArrayList<Integer> zzao;

    @SafeParcelable.Field(defaultValue = MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES, id = 2)
    boolean zzap;

    @SafeParcelable.Field(id = 3)
    boolean zzaq;

    @SafeParcelable.Field(id = 4)
    int zzar;

    public final class a {
    }

    @SafeParcelable.Constructor
    public CardRequirements(@SafeParcelable.Param(id = 1) ArrayList<Integer> arrayList, @SafeParcelable.Param(id = 2) boolean z12, @SafeParcelable.Param(id = 3) boolean z13, @SafeParcelable.Param(id = 4) int i12) {
        this.zzao = arrayList;
        this.zzap = z12;
        this.zzaq = z13;
        this.zzar = i12;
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
    public final void writeToParcel(Parcel parcel, int i12) {
        int iP = ai1.a.p(parcel, 20293);
        ai1.a.g(parcel, 1, this.zzao);
        boolean z12 = this.zzap;
        ai1.a.r(parcel, 2, 4);
        parcel.writeInt(z12 ? 1 : 0);
        boolean z13 = this.zzaq;
        ai1.a.r(parcel, 3, 4);
        parcel.writeInt(z13 ? 1 : 0);
        int i13 = this.zzar;
        ai1.a.r(parcel, 4, 4);
        parcel.writeInt(i13);
        ai1.a.q(parcel, iP);
    }

    private CardRequirements() {
        this.zzap = true;
    }
}
