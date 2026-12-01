package com.google.android.gms.identity.intents.model;

import ai1.a;
import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@SafeParcelable.Class(creator = "UserAddressCreator")
@SafeParcelable.Reserved({1})
public final class UserAddress extends AbstractSafeParcelable implements ReflectedParcelable {

    @NonNull
    public static final Parcelable.Creator<UserAddress> CREATOR = new zzb();

    @SafeParcelable.Field(id = 2)
    String zza;

    @SafeParcelable.Field(id = 3)
    String zzb;

    @SafeParcelable.Field(id = 4)
    String zzc;

    @SafeParcelable.Field(id = 5)
    String zzd;

    @SafeParcelable.Field(id = 6)
    String zze;

    @SafeParcelable.Field(id = 7)
    String zzf;

    @SafeParcelable.Field(id = 8)
    String zzg;

    @SafeParcelable.Field(id = 9)
    String zzh;

    @SafeParcelable.Field(id = 10)
    String zzi;

    @SafeParcelable.Field(id = 11)
    String zzj;

    @SafeParcelable.Field(id = 12)
    String zzk;

    @SafeParcelable.Field(id = 13)
    String zzl;

    @SafeParcelable.Field(id = 14)
    boolean zzm;

    @SafeParcelable.Field(id = 15)
    String zzn;

    @SafeParcelable.Field(id = 16)
    String zzo;

    public UserAddress() {
    }

    @Nullable
    public static UserAddress fromIntent(@NonNull Intent intent) {
        if (intent == null || !intent.hasExtra("com.google.android.gms.identity.intents.EXTRA_ADDRESS")) {
            return null;
        }
        return (UserAddress) intent.getParcelableExtra("com.google.android.gms.identity.intents.EXTRA_ADDRESS");
    }

    @NonNull
    public String getAddress1() {
        return this.zzb;
    }

    @NonNull
    public String getAddress2() {
        return this.zzc;
    }

    @NonNull
    public String getAddress3() {
        return this.zzd;
    }

    @NonNull
    public String getAddress4() {
        return this.zze;
    }

    @NonNull
    public String getAddress5() {
        return this.zzf;
    }

    @NonNull
    public String getAdministrativeArea() {
        return this.zzg;
    }

    @NonNull
    public String getCompanyName() {
        return this.zzn;
    }

    @NonNull
    public String getCountryCode() {
        return this.zzi;
    }

    @NonNull
    public String getEmailAddress() {
        return this.zzo;
    }

    @NonNull
    public String getLocality() {
        return this.zzh;
    }

    @NonNull
    public String getName() {
        return this.zza;
    }

    @NonNull
    public String getPhoneNumber() {
        return this.zzl;
    }

    @NonNull
    public String getPostalCode() {
        return this.zzj;
    }

    @NonNull
    public String getSortingCode() {
        return this.zzk;
    }

    public boolean isPostBox() {
        return this.zzm;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i12) {
        int iP = a.p(parcel, 20293);
        a.k(parcel, 2, this.zza, false);
        a.k(parcel, 3, this.zzb, false);
        a.k(parcel, 4, this.zzc, false);
        a.k(parcel, 5, this.zzd, false);
        a.k(parcel, 6, this.zze, false);
        a.k(parcel, 7, this.zzf, false);
        a.k(parcel, 8, this.zzg, false);
        a.k(parcel, 9, this.zzh, false);
        a.k(parcel, 10, this.zzi, false);
        a.k(parcel, 11, this.zzj, false);
        a.k(parcel, 12, this.zzk, false);
        a.k(parcel, 13, this.zzl, false);
        boolean z12 = this.zzm;
        a.r(parcel, 14, 4);
        parcel.writeInt(z12 ? 1 : 0);
        a.k(parcel, 15, this.zzn, false);
        a.k(parcel, 16, this.zzo, false);
        a.q(parcel, iP);
    }

    @SafeParcelable.Constructor
    public UserAddress(@SafeParcelable.Param(id = 2) String str, @SafeParcelable.Param(id = 3) String str2, @SafeParcelable.Param(id = 4) String str3, @SafeParcelable.Param(id = 5) String str4, @SafeParcelable.Param(id = 6) String str5, @SafeParcelable.Param(id = 7) String str6, @SafeParcelable.Param(id = 8) String str7, @SafeParcelable.Param(id = 9) String str8, @SafeParcelable.Param(id = 10) String str9, @SafeParcelable.Param(id = 11) String str10, @SafeParcelable.Param(id = 12) String str11, @SafeParcelable.Param(id = 13) String str12, @SafeParcelable.Param(id = 14) boolean z12, @SafeParcelable.Param(id = 15) String str13, @SafeParcelable.Param(id = 16) String str14) {
        this.zza = str;
        this.zzb = str2;
        this.zzc = str3;
        this.zzd = str4;
        this.zze = str5;
        this.zzf = str6;
        this.zzg = str7;
        this.zzh = str8;
        this.zzi = str9;
        this.zzj = str10;
        this.zzk = str11;
        this.zzl = str12;
        this.zzm = z12;
        this.zzn = str13;
        this.zzo = str14;
    }
}
