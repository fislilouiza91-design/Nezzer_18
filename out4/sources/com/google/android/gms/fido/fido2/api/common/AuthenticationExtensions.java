package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.Arrays;
import ki1.t;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@SafeParcelable.Class(creator = "AuthenticationExtensionsCreator")
@SafeParcelable.Reserved({1})
public class AuthenticationExtensions extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<AuthenticationExtensions> CREATOR = new t();

    @Nullable
    @SafeParcelable.Field(getter = "getFidoAppIdExtension", id = 2)
    private final FidoAppIdExtension zza;

    @Nullable
    @SafeParcelable.Field(getter = "getCableAuthenticationExtension", id = 3)
    private final zzs zzb;

    @Nullable
    @SafeParcelable.Field(getter = "getUserVerificationMethodExtension", id = 4)
    private final UserVerificationMethodExtension zzc;

    @Nullable
    @SafeParcelable.Field(getter = "getGoogleMultiAssertionExtension", id = 5)
    private final zzz zzd;

    @Nullable
    @SafeParcelable.Field(getter = "getGoogleSessionIdExtension", id = 6)
    private final zzab zze;

    @Nullable
    @SafeParcelable.Field(getter = "getGoogleSilentVerificationExtension", id = 7)
    private final zzad zzf;

    @Nullable
    @SafeParcelable.Field(getter = "getDevicePublicKeyExtension", id = 8)
    private final zzu zzg;

    @Nullable
    @SafeParcelable.Field(getter = "getGoogleTunnelServerIdExtension", id = 9)
    private final zzag zzh;

    @Nullable
    @SafeParcelable.Field(getter = "getGoogleThirdPartyPaymentExtension", id = 10)
    private final GoogleThirdPartyPaymentExtension zzi;

    @Nullable
    @SafeParcelable.Field(getter = "getPrfExtension", id = 11)
    private final zzai zzj;

    @SafeParcelable.Constructor
    public AuthenticationExtensions(@Nullable @SafeParcelable.Param(id = 2) FidoAppIdExtension fidoAppIdExtension, @Nullable @SafeParcelable.Param(id = 3) zzs zzsVar, @Nullable @SafeParcelable.Param(id = 4) UserVerificationMethodExtension userVerificationMethodExtension, @Nullable @SafeParcelable.Param(id = 5) zzz zzzVar, @Nullable @SafeParcelable.Param(id = 6) zzab zzabVar, @Nullable @SafeParcelable.Param(id = 7) zzad zzadVar, @Nullable @SafeParcelable.Param(id = 8) zzu zzuVar, @Nullable @SafeParcelable.Param(id = 9) zzag zzagVar, @Nullable @SafeParcelable.Param(id = 10) GoogleThirdPartyPaymentExtension googleThirdPartyPaymentExtension, @Nullable @SafeParcelable.Param(id = 11) zzai zzaiVar) {
        this.zza = fidoAppIdExtension;
        this.zzc = userVerificationMethodExtension;
        this.zzb = zzsVar;
        this.zzd = zzzVar;
        this.zze = zzabVar;
        this.zzf = zzadVar;
        this.zzg = zzuVar;
        this.zzh = zzagVar;
        this.zzi = googleThirdPartyPaymentExtension;
        this.zzj = zzaiVar;
    }

    public boolean equals(@NonNull Object obj) {
        if (!(obj instanceof AuthenticationExtensions)) {
            return false;
        }
        AuthenticationExtensions authenticationExtensions = (AuthenticationExtensions) obj;
        return com.google.android.gms.common.internal.f.a(this.zza, authenticationExtensions.zza) && com.google.android.gms.common.internal.f.a(this.zzb, authenticationExtensions.zzb) && com.google.android.gms.common.internal.f.a(this.zzc, authenticationExtensions.zzc) && com.google.android.gms.common.internal.f.a(this.zzd, authenticationExtensions.zzd) && com.google.android.gms.common.internal.f.a(this.zze, authenticationExtensions.zze) && com.google.android.gms.common.internal.f.a(this.zzf, authenticationExtensions.zzf) && com.google.android.gms.common.internal.f.a(this.zzg, authenticationExtensions.zzg) && com.google.android.gms.common.internal.f.a(this.zzh, authenticationExtensions.zzh) && com.google.android.gms.common.internal.f.a(this.zzi, authenticationExtensions.zzi) && com.google.android.gms.common.internal.f.a(this.zzj, authenticationExtensions.zzj);
    }

    @Nullable
    public FidoAppIdExtension getFidoAppIdExtension() {
        return this.zza;
    }

    @Nullable
    public UserVerificationMethodExtension getUserVerificationMethodExtension() {
        return this.zzc;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.zza, this.zzb, this.zzc, this.zzd, this.zze, this.zzf, this.zzg, this.zzh, this.zzi, this.zzj});
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i) {
        int iP = ai1.a.p(parcel, 20293);
        ai1.a.j(parcel, 2, getFidoAppIdExtension(), i, false);
        ai1.a.j(parcel, 3, this.zzb, i, false);
        ai1.a.j(parcel, 4, getUserVerificationMethodExtension(), i, false);
        ai1.a.j(parcel, 5, this.zzd, i, false);
        ai1.a.j(parcel, 6, this.zze, i, false);
        ai1.a.j(parcel, 7, this.zzf, i, false);
        ai1.a.j(parcel, 8, this.zzg, i, false);
        ai1.a.j(parcel, 9, this.zzh, i, false);
        ai1.a.j(parcel, 10, this.zzi, i, false);
        ai1.a.j(parcel, 11, this.zzj, i, false);
        ai1.a.q(parcel, iP);
    }

    @Nullable
    public final zzs zza() {
        return this.zzb;
    }

    @Nullable
    public final zzu zzb() {
        return this.zzg;
    }

    @Nullable
    public final zzz zzc() {
        return this.zzd;
    }

    @Nullable
    public final zzab zzd() {
        return this.zze;
    }

    @Nullable
    public final zzad zze() {
        return this.zzf;
    }

    @Nullable
    public final GoogleThirdPartyPaymentExtension zzf() {
        return this.zzi;
    }

    @Nullable
    public final zzag zzg() {
        return this.zzh;
    }

    @Nullable
    public final zzai zzh() {
        return this.zzj;
    }
}
