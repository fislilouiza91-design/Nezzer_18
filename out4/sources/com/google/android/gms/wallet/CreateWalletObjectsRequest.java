package com.google.android.gms.wallet;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@SafeParcelable.Class(creator = "CreateWalletObjectsRequestCreator")
@SafeParcelable.Reserved({1})
public final class CreateWalletObjectsRequest extends AbstractSafeParcelable {
    public static final Parcelable.Creator<CreateWalletObjectsRequest> CREATOR = new q();
    public static final int REQUEST_IMMEDIATE_SAVE = 1;
    public static final int SHOW_SAVE_PROMPT = 0;

    @SafeParcelable.Field(id = 2)
    LoyaltyWalletObject zzat;

    @SafeParcelable.Field(id = 3)
    OfferWalletObject zzau;

    @SafeParcelable.Field(id = 4)
    GiftCardWalletObject zzav;

    @SafeParcelable.Field(id = 5)
    int zzaw;

    @Retention(RetentionPolicy.SOURCE)
    public @interface CreateMode {
    }

    public final class a {
    }

    @SafeParcelable.Constructor
    public CreateWalletObjectsRequest(@SafeParcelable.Param(id = 2) LoyaltyWalletObject loyaltyWalletObject, @SafeParcelable.Param(id = 3) OfferWalletObject offerWalletObject, @SafeParcelable.Param(id = 4) GiftCardWalletObject giftCardWalletObject, @SafeParcelable.Param(id = 5) int i) {
        this.zzat = loyaltyWalletObject;
        this.zzau = offerWalletObject;
        this.zzav = giftCardWalletObject;
        this.zzaw = i;
    }

    public static a newBuilder() {
        new CreateWalletObjectsRequest();
        return new a();
    }

    public final int getCreateMode() {
        return this.zzaw;
    }

    public final GiftCardWalletObject getGiftCardWalletObject() {
        return this.zzav;
    }

    public final LoyaltyWalletObject getLoyaltyWalletObject() {
        return this.zzat;
    }

    public final OfferWalletObject getOfferWalletObject() {
        return this.zzau;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iP = ai1.a.p(parcel, 20293);
        ai1.a.j(parcel, 2, this.zzat, i, false);
        ai1.a.j(parcel, 3, this.zzau, i, false);
        ai1.a.j(parcel, 4, this.zzav, i, false);
        int i2 = this.zzaw;
        ai1.a.r(parcel, 5, 4);
        parcel.writeInt(i2);
        ai1.a.q(parcel, iP);
    }

    public CreateWalletObjectsRequest() {
    }

    @Deprecated
    public CreateWalletObjectsRequest(LoyaltyWalletObject loyaltyWalletObject) {
        this.zzat = loyaltyWalletObject;
    }

    @Deprecated
    public CreateWalletObjectsRequest(OfferWalletObject offerWalletObject) {
        this.zzau = offerWalletObject;
    }

    @Deprecated
    public CreateWalletObjectsRequest(GiftCardWalletObject giftCardWalletObject) {
        this.zzav = giftCardWalletObject;
    }
}
