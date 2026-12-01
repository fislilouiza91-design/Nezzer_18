package com.google.android.gms.wallet;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@SafeParcelable.Class(creator = "IsReadyToPayRequestCreator")
@SafeParcelable.Reserved({1})
public final class IsReadyToPayRequest extends AbstractSafeParcelable {
    public static final Parcelable.Creator<IsReadyToPayRequest> CREATOR = new u();

    @SafeParcelable.Field(id = 2)
    ArrayList<Integer> zzao;

    @SafeParcelable.Field(id = 4)
    private String zzby;

    @SafeParcelable.Field(id = 5)
    private String zzbz;

    @SafeParcelable.Field(id = 6)
    ArrayList<Integer> zzca;

    @SafeParcelable.Field(id = 7)
    boolean zzcb;

    @SafeParcelable.Field(id = 8)
    private String zzcc;

    @Deprecated
    public final class a {
        public a() {
        }
    }

    public IsReadyToPayRequest() {
    }

    public static IsReadyToPayRequest fromJson(String str) {
        a aVarNewBuilder = newBuilder();
        com.google.android.gms.common.internal.g.j(str, "isReadyToPayRequestJson cannot be null!");
        IsReadyToPayRequest isReadyToPayRequest = IsReadyToPayRequest.this;
        isReadyToPayRequest.zzcc = str;
        return isReadyToPayRequest;
    }

    @Deprecated
    public static a newBuilder() {
        return new IsReadyToPayRequest().new a();
    }

    @Deprecated
    public final ArrayList<Integer> getAllowedCardNetworks() {
        return this.zzao;
    }

    @Deprecated
    public final ArrayList<Integer> getAllowedPaymentMethods() {
        return this.zzca;
    }

    @Deprecated
    public final boolean isExistingPaymentMethodRequired() {
        return this.zzcb;
    }

    public final String toJson() {
        return this.zzcc;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i12) {
        int iP = ai1.a.p(parcel, 20293);
        ai1.a.g(parcel, 2, this.zzao);
        ai1.a.k(parcel, 4, this.zzby, false);
        ai1.a.k(parcel, 5, this.zzbz, false);
        ai1.a.g(parcel, 6, this.zzca);
        boolean z12 = this.zzcb;
        ai1.a.r(parcel, 7, 4);
        parcel.writeInt(z12 ? 1 : 0);
        ai1.a.k(parcel, 8, this.zzcc, false);
        ai1.a.q(parcel, iP);
    }

    @SafeParcelable.Constructor
    public IsReadyToPayRequest(@SafeParcelable.Param(id = 2) ArrayList<Integer> arrayList, @SafeParcelable.Param(id = 4) String str, @SafeParcelable.Param(id = 5) String str2, @SafeParcelable.Param(id = 6) ArrayList<Integer> arrayList2, @SafeParcelable.Param(id = 7) boolean z12, @SafeParcelable.Param(id = 8) String str3) {
        this.zzao = arrayList;
        this.zzby = str;
        this.zzbz = str2;
        this.zzca = arrayList2;
        this.zzcb = z12;
        this.zzcc = str3;
    }
}
