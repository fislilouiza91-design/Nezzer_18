package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.fido.u2f.api.common.SignResponseData;
import com.google.android.gms.internal.fido.a0;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import java.util.Arrays;
import ki1.x;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@SafeParcelable.Class(creator = "AuthenticatorAssertionResponseCreator")
@SafeParcelable.Reserved({1})
public class AuthenticatorAssertionResponse extends AuthenticatorResponse {

    @NonNull
    public static final Parcelable.Creator<AuthenticatorAssertionResponse> CREATOR = new x();

    @NonNull
    @SafeParcelable.Field(getter = "getKeyHandle", id = 2)
    private final byte[] zza;

    @NonNull
    @SafeParcelable.Field(getter = "getClientDataJSON", id = 3)
    private final byte[] zzb;

    @NonNull
    @SafeParcelable.Field(getter = "getAuthenticatorData", id = 4)
    private final byte[] zzc;

    @NonNull
    @SafeParcelable.Field(getter = "getSignature", id = 5)
    private final byte[] zzd;

    @Nullable
    @SafeParcelable.Field(getter = "getUserHandle", id = 6)
    private final byte[] zze;

    @SafeParcelable.Constructor
    public AuthenticatorAssertionResponse(@NonNull @SafeParcelable.Param(id = 2) byte[] bArr, @NonNull @SafeParcelable.Param(id = 3) byte[] bArr2, @NonNull @SafeParcelable.Param(id = 4) byte[] bArr3, @NonNull @SafeParcelable.Param(id = 5) byte[] bArr4, @Nullable @SafeParcelable.Param(id = 6) byte[] bArr5) {
        com.google.android.gms.common.internal.g.i(bArr);
        this.zza = bArr;
        com.google.android.gms.common.internal.g.i(bArr2);
        this.zzb = bArr2;
        com.google.android.gms.common.internal.g.i(bArr3);
        this.zzc = bArr3;
        com.google.android.gms.common.internal.g.i(bArr4);
        this.zzd = bArr4;
        this.zze = bArr5;
    }

    @NonNull
    public static AuthenticatorAssertionResponse deserializeFromBytes(@NonNull byte[] bArr) {
        return (AuthenticatorAssertionResponse) ai1.b.a(bArr, CREATOR);
    }

    public boolean equals(@NonNull Object obj) {
        if (!(obj instanceof AuthenticatorAssertionResponse)) {
            return false;
        }
        AuthenticatorAssertionResponse authenticatorAssertionResponse = (AuthenticatorAssertionResponse) obj;
        return Arrays.equals(this.zza, authenticatorAssertionResponse.zza) && Arrays.equals(this.zzb, authenticatorAssertionResponse.zzb) && Arrays.equals(this.zzc, authenticatorAssertionResponse.zzc) && Arrays.equals(this.zzd, authenticatorAssertionResponse.zzd) && Arrays.equals(this.zze, authenticatorAssertionResponse.zze);
    }

    @NonNull
    public byte[] getAuthenticatorData() {
        return this.zzc;
    }

    @Override // com.google.android.gms.fido.fido2.api.common.AuthenticatorResponse
    @NonNull
    public byte[] getClientDataJSON() {
        return this.zzb;
    }

    @NonNull
    @Deprecated
    public byte[] getKeyHandle() {
        return this.zza;
    }

    @NonNull
    public byte[] getSignature() {
        return this.zzd;
    }

    @Nullable
    public byte[] getUserHandle() {
        return this.zze;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(Arrays.hashCode(this.zza)), Integer.valueOf(Arrays.hashCode(this.zzb)), Integer.valueOf(Arrays.hashCode(this.zzc)), Integer.valueOf(Arrays.hashCode(this.zzd)), Integer.valueOf(Arrays.hashCode(this.zze))});
    }

    @Override // com.google.android.gms.fido.fido2.api.common.AuthenticatorResponse
    @NonNull
    public byte[] serializeToBytes() {
        return ai1.b.b(this);
    }

    @NonNull
    public String toString() {
        com.google.android.gms.internal.fido.g gVarB = com.google.android.gms.internal.fido.h.b(this);
        com.google.android.gms.internal.fido.x xVar = a0.f43783a;
        byte[] bArr = this.zza;
        gVarB.a(xVar.b(bArr.length, bArr), SignResponseData.JSON_RESPONSE_DATA_KEY_HANDLE);
        byte[] bArr2 = this.zzb;
        gVarB.a(xVar.b(bArr2.length, bArr2), "clientDataJSON");
        byte[] bArr3 = this.zzc;
        gVarB.a(xVar.b(bArr3.length, bArr3), "authenticatorData");
        byte[] bArr4 = this.zzd;
        gVarB.a(xVar.b(bArr4.length, bArr4), ProtocolConst.KEY_SIGNATURE);
        byte[] bArr5 = this.zze;
        if (bArr5 != null) {
            gVarB.a(xVar.b(bArr5.length, bArr5), "userHandle");
        }
        return gVarB.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i12) {
        int iP = ai1.a.p(parcel, 20293);
        ai1.a.b(parcel, 2, getKeyHandle(), false);
        ai1.a.b(parcel, 3, getClientDataJSON(), false);
        ai1.a.b(parcel, 4, getAuthenticatorData(), false);
        ai1.a.b(parcel, 5, getSignature(), false);
        ai1.a.b(parcel, 6, getUserHandle(), false);
        ai1.a.q(parcel, iP);
    }

    @NonNull
    public final JSONObject zza() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("clientDataJSON", ei1.a.a(this.zzb));
            jSONObject.put("authenticatorData", ei1.a.a(this.zzc));
            jSONObject.put(ProtocolConst.KEY_SIGNATURE, ei1.a.a(this.zzd));
            byte[] bArr = this.zze;
            if (bArr == null) {
                return jSONObject;
            }
            jSONObject.put("userHandle", Base64.encodeToString(bArr, 11));
            return jSONObject;
        } catch (JSONException e12) {
            throw new RuntimeException("Error encoding AuthenticatorAssertionResponse to JSON object", e12);
        }
    }
}
