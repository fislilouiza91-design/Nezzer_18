package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.fido.common.Transport;
import com.google.android.gms.fido.u2f.api.common.SignResponseData;
import com.google.android.gms.internal.fido.a0;
import com.google.android.gms.internal.fido.d0;
import com.google.android.gms.internal.fido.n0;
import com.google.android.gms.internal.fido.o0;
import com.google.android.gms.internal.fido.q0;
import com.google.android.gms.internal.fido.r0;
import com.google.android.gms.internal.fido.s0;
import com.google.android.gms.internal.fido.t0;
import com.google.android.gms.internal.fido.v0;
import com.google.android.gms.internal.fido.x;
import com.google.android.gms.internal.fido.zzbg;
import com.google.android.gms.internal.fido.zzcz;
import com.google.android.gms.internal.fido.zzdl;
import com.google.android.gms.internal.fido.zzdq;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Arrays;
import ki1.y;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@SafeParcelable.Class(creator = "AuthenticatorAttestationResponseCreator")
@SafeParcelable.Reserved({1})
public class AuthenticatorAttestationResponse extends AuthenticatorResponse {

    @NonNull
    public static final Parcelable.Creator<AuthenticatorAttestationResponse> CREATOR = new y();

    @NonNull
    @SafeParcelable.Field(getter = "getKeyHandle", id = 2)
    private final byte[] zza;

    @NonNull
    @SafeParcelable.Field(getter = "getClientDataJSON", id = 3)
    private final byte[] zzb;

    @NonNull
    @SafeParcelable.Field(getter = "getAttestationObject", id = 4)
    private final byte[] zzc;

    @NonNull
    @SafeParcelable.Field(getter = "getTransports", id = 5)
    private final String[] zzd;

    @SafeParcelable.Constructor
    public AuthenticatorAttestationResponse(@NonNull @SafeParcelable.Param(id = 2) byte[] bArr, @NonNull @SafeParcelable.Param(id = 3) byte[] bArr2, @NonNull @SafeParcelable.Param(id = 4) byte[] bArr3, @NonNull @SafeParcelable.Param(id = 5) String[] strArr) {
        com.google.android.gms.common.internal.g.i(bArr);
        this.zza = bArr;
        com.google.android.gms.common.internal.g.i(bArr2);
        this.zzb = bArr2;
        com.google.android.gms.common.internal.g.i(bArr3);
        this.zzc = bArr3;
        com.google.android.gms.common.internal.g.i(strArr);
        this.zzd = strArr;
    }

    @NonNull
    public static AuthenticatorAttestationResponse deserializeFromBytes(@NonNull byte[] bArr) {
        return (AuthenticatorAttestationResponse) ai1.b.a(bArr, CREATOR);
    }

    public boolean equals(@NonNull Object obj) {
        if (!(obj instanceof AuthenticatorAttestationResponse)) {
            return false;
        }
        AuthenticatorAttestationResponse authenticatorAttestationResponse = (AuthenticatorAttestationResponse) obj;
        return Arrays.equals(this.zza, authenticatorAttestationResponse.zza) && Arrays.equals(this.zzb, authenticatorAttestationResponse.zzb) && Arrays.equals(this.zzc, authenticatorAttestationResponse.zzc);
    }

    @NonNull
    public byte[] getAttestationObject() {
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
    public String[] getTransports() {
        return this.zzd;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(Arrays.hashCode(this.zza)), Integer.valueOf(Arrays.hashCode(this.zzb)), Integer.valueOf(Arrays.hashCode(this.zzc))});
    }

    @Override // com.google.android.gms.fido.fido2.api.common.AuthenticatorResponse
    @NonNull
    public byte[] serializeToBytes() {
        return ai1.b.b(this);
    }

    @NonNull
    public String toString() {
        com.google.android.gms.internal.fido.g gVarB = com.google.android.gms.internal.fido.h.b(this);
        x xVar = a0.a;
        byte[] bArr = this.zza;
        gVarB.a(xVar.b(bArr.length, bArr), SignResponseData.JSON_RESPONSE_DATA_KEY_HANDLE);
        byte[] bArr2 = this.zzb;
        gVarB.a(xVar.b(bArr2.length, bArr2), "clientDataJSON");
        byte[] bArr3 = this.zzc;
        gVarB.a(xVar.b(bArr3.length, bArr3), "attestationObject");
        gVarB.a(Arrays.toString(this.zzd), "transports");
        return gVarB.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i) {
        int iP = ai1.a.p(parcel, 20293);
        ai1.a.b(parcel, 2, getKeyHandle(), false);
        ai1.a.b(parcel, 3, getClientDataJSON(), false);
        ai1.a.b(parcel, 4, getAttestationObject(), false);
        ai1.a.l(parcel, 5, getTransports(), false);
        ai1.a.q(parcel, iP);
    }

    /* JADX WARN: Code duplicated, block: B:45:0x0132 A[Catch: JSONException -> 0x001f, zzdq -> 0x019b, TRY_LEAVE, TryCatch #6 {zzdq -> 0x019b, blocks: (B:36:0x00fa, B:43:0x0121, B:45:0x0132, B:50:0x0147, B:53:0x0163, B:55:0x0179, B:57:0x017f, B:60:0x019e, B:61:0x01a3, B:62:0x01a4, B:63:0x01a9, B:68:0x01b4, B:70:0x01c1, B:72:0x01cf, B:73:0x01e5, B:74:0x01ea, B:75:0x01eb, B:76:0x01f0, B:81:0x0211, B:82:0x0216), top: B:124:0x00fa, outer: #9 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:66:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:70:0x01c1 A[Catch: JSONException -> 0x001f, zzdq -> 0x019b, TryCatch #6 {zzdq -> 0x019b, blocks: (B:36:0x00fa, B:43:0x0121, B:45:0x0132, B:50:0x0147, B:53:0x0163, B:55:0x0179, B:57:0x017f, B:60:0x019e, B:61:0x01a3, B:62:0x01a4, B:63:0x01a9, B:68:0x01b4, B:70:0x01c1, B:72:0x01cf, B:73:0x01e5, B:74:0x01ea, B:75:0x01eb, B:76:0x01f0, B:81:0x0211, B:82:0x0216), top: B:124:0x00fa, outer: #9 }] */
    /* JADX WARN: Code duplicated, block: B:72:0x01cf A[Catch: JSONException -> 0x001f, zzdq -> 0x019b, TryCatch #6 {zzdq -> 0x019b, blocks: (B:36:0x00fa, B:43:0x0121, B:45:0x0132, B:50:0x0147, B:53:0x0163, B:55:0x0179, B:57:0x017f, B:60:0x019e, B:61:0x01a3, B:62:0x01a4, B:63:0x01a9, B:68:0x01b4, B:70:0x01c1, B:72:0x01cf, B:73:0x01e5, B:74:0x01ea, B:75:0x01eb, B:76:0x01f0, B:81:0x0211, B:82:0x0216), top: B:124:0x00fa, outer: #9 }] */
    /* JADX WARN: Code duplicated, block: B:73:0x01e5 A[Catch: JSONException -> 0x001f, zzdq -> 0x019b, TryCatch #6 {zzdq -> 0x019b, blocks: (B:36:0x00fa, B:43:0x0121, B:45:0x0132, B:50:0x0147, B:53:0x0163, B:55:0x0179, B:57:0x017f, B:60:0x019e, B:61:0x01a3, B:62:0x01a4, B:63:0x01a9, B:68:0x01b4, B:70:0x01c1, B:72:0x01cf, B:73:0x01e5, B:74:0x01ea, B:75:0x01eb, B:76:0x01f0, B:81:0x0211, B:82:0x0216), top: B:124:0x00fa, outer: #9 }] */
    /* JADX WARN: Code duplicated, block: B:75:0x01eb A[Catch: JSONException -> 0x001f, zzdq -> 0x019b, TryCatch #6 {zzdq -> 0x019b, blocks: (B:36:0x00fa, B:43:0x0121, B:45:0x0132, B:50:0x0147, B:53:0x0163, B:55:0x0179, B:57:0x017f, B:60:0x019e, B:61:0x01a3, B:62:0x01a4, B:63:0x01a9, B:68:0x01b4, B:70:0x01c1, B:72:0x01cf, B:73:0x01e5, B:74:0x01ea, B:75:0x01eb, B:76:0x01f0, B:81:0x0211, B:82:0x0216), top: B:124:0x00fa, outer: #9 }] */
    /* JADX WARN: Code duplicated, block: B:81:0x0211 A[Catch: JSONException -> 0x001f, zzdq -> 0x019b, TRY_ENTER, TryCatch #6 {zzdq -> 0x019b, blocks: (B:36:0x00fa, B:43:0x0121, B:45:0x0132, B:50:0x0147, B:53:0x0163, B:55:0x0179, B:57:0x017f, B:60:0x019e, B:61:0x01a3, B:62:0x01a4, B:63:0x01a9, B:68:0x01b4, B:70:0x01c1, B:72:0x01cf, B:73:0x01e5, B:74:0x01ea, B:75:0x01eb, B:76:0x01f0, B:81:0x0211, B:82:0x0216), top: B:124:0x00fa, outer: #9 }] */
    @NonNull
    public final JSONObject zza() {
        long j;
        s0 s0Var;
        s0 s0Var2;
        zzcz zzczVar;
        try {
            JSONObject jSONObject = new JSONObject();
            byte[] bArr = this.zzb;
            if (bArr != null) {
                jSONObject.put("clientDataJSON", Base64.encodeToString(bArr, 11));
            }
            byte[] bArr2 = this.zzc;
            if (bArr2 != null) {
                jSONObject.put("attestationObject", Base64.encodeToString(bArr2, 11));
            }
            JSONArray jSONArray = new JSONArray();
            int i = 0;
            while (true) {
                String[] strArr = this.zzd;
                if (i >= strArr.length) {
                    break;
                }
                if (strArr[i].equals(Transport.HYBRID.toString())) {
                    jSONArray.put(i, "hybrid");
                } else {
                    jSONArray.put(i, this.zzd[i]);
                }
                i++;
            }
            jSONObject.put("transports", jSONArray);
            try {
                try {
                    s0 s0Var3 = (s0) ((q0) s0.i(this.zzc).b(q0.class)).b.get(new r0("authData"));
                    if (s0Var3 == null) {
                        throw new IllegalArgumentException("attestation object missing authData");
                    }
                    zzcz zzczVar2 = ((n0) s0Var3.b(n0.class)).a;
                    ByteBuffer byteBufferZzi = zzczVar2.zzi();
                    try {
                        byteBufferZzi.position(byteBufferZzi.position() + 32);
                        if ((byteBufferZzi.get() & 64) == 0) {
                            throw new IllegalArgumentException("authData does not include credential data");
                        }
                        byteBufferZzi.position(byteBufferZzi.position() + 4);
                        byteBufferZzi.position(byteBufferZzi.position() + 16);
                        byteBufferZzi.position(byteBufferZzi.position() + byteBufferZzi.getShort());
                        try {
                            try {
                                v0 v0Var = new v0(zzczVar2.zzg(byteBufferZzi.position(), zzczVar2.zzd()).zzh());
                                try {
                                    s0 s0VarA = t0.a(v0Var);
                                    try {
                                        v0Var.close();
                                    } catch (IOException unused) {
                                    }
                                    zzbg zzbgVar = ((q0) s0VarA.b(q0.class)).b;
                                    s0 s0Var4 = (s0) zzbgVar.get(new o0(3L));
                                    s0 s0Var5 = (s0) zzbgVar.get(new o0(1L));
                                    if (s0Var4 == null || s0Var5 == null) {
                                        throw new IllegalArgumentException("COSE key missing required fields");
                                    }
                                    try {
                                        long j2 = ((o0) s0Var4.b(o0.class)).a;
                                        long j3 = ((o0) s0Var5.b(o0.class)).a;
                                        byte[] bArrG = null;
                                        if (j3 == 1) {
                                            j = j3;
                                            s0Var = (s0) zzbgVar.get(new o0(-1L));
                                            if (s0Var != null) {
                                                throw new IllegalArgumentException("COSE key missing required fields");
                                            }
                                            long j4 = ((o0) s0Var.b(o0.class)).a;
                                            if (j != 2 && j4 == 1) {
                                                s0 s0Var6 = (s0) zzbgVar.get(new o0(-2L));
                                                s0 s0Var7 = (s0) zzbgVar.get(new o0(-3L));
                                                if (s0Var6 == null || s0Var7 == null) {
                                                    throw new IllegalArgumentException("COSE key missing required fields");
                                                }
                                                zzcz zzczVar3 = ((n0) s0Var6.b(n0.class)).a;
                                                zzcz zzczVar4 = ((n0) s0Var7.b(n0.class)).a;
                                                if (zzczVar3.zzd() != 32 || zzczVar4.zzd() != 32) {
                                                    throw new IllegalArgumentException("COSE coordinates are the wrong size");
                                                }
                                                bArrG = d0.g(Base64.decode("MFkwEwYHKoZIzj0CAQYIKoZIzj0DAQcDQgAE", 0), zzczVar3.zzm(), zzczVar4.zzm());
                                            } else if (j == 1 && j4 == 6) {
                                                s0Var2 = (s0) zzbgVar.get(new o0(-2L));
                                                if (s0Var2 == null) {
                                                    throw new IllegalArgumentException("COSE key missing required fields");
                                                }
                                                zzczVar = ((n0) s0Var2.b(n0.class)).a;
                                                if (zzczVar.zzd() != 32) {
                                                    throw new IllegalArgumentException("COSE coordinates are the wrong size");
                                                }
                                                bArrG = d0.g(Base64.decode("MCowBQYDK2VwAyEA", 0), zzczVar.zzm());
                                            }
                                        } else if (j3 == 2) {
                                            j3 = 2;
                                            j = j3;
                                            s0Var = (s0) zzbgVar.get(new o0(-1L));
                                            if (s0Var != null) {
                                                throw new IllegalArgumentException("COSE key missing required fields");
                                            }
                                            long j5 = ((o0) s0Var.b(o0.class)).a;
                                            if (j != 2) {
                                                if (j == 1) {
                                                    s0Var2 = (s0) zzbgVar.get(new o0(-2L));
                                                    if (s0Var2 == null) {
                                                        throw new IllegalArgumentException("COSE key missing required fields");
                                                    }
                                                    zzczVar = ((n0) s0Var2.b(n0.class)).a;
                                                    if (zzczVar.zzd() != 32) {
                                                        throw new IllegalArgumentException("COSE coordinates are the wrong size");
                                                    }
                                                    bArrG = d0.g(Base64.decode("MCowBQYDK2VwAyEA", 0), zzczVar.zzm());
                                                }
                                            } else if (j == 1) {
                                                s0Var2 = (s0) zzbgVar.get(new o0(-2L));
                                                if (s0Var2 == null) {
                                                    throw new IllegalArgumentException("COSE key missing required fields");
                                                }
                                                zzczVar = ((n0) s0Var2.b(n0.class)).a;
                                                if (zzczVar.zzd() != 32) {
                                                    throw new IllegalArgumentException("COSE coordinates are the wrong size");
                                                }
                                                bArrG = d0.g(Base64.decode("MCowBQYDK2VwAyEA", 0), zzczVar.zzm());
                                            }
                                        }
                                        byte[] bArr3 = bArrG;
                                        jSONObject.put("authenticatorData", ei1.a.a(zzczVar2.zzm()));
                                        jSONObject.put("publicKeyAlgorithm", j2);
                                        if (bArr3 != null) {
                                            jSONObject.put("publicKey", Base64.encodeToString(bArr3, 11));
                                        }
                                        return jSONObject;
                                    } catch (zzdq e) {
                                        throw new IllegalArgumentException("COSE key ill-formed", e);
                                    }
                                } catch (Throwable th) {
                                    try {
                                        v0Var.close();
                                    } catch (IOException unused2) {
                                    }
                                    throw th;
                                }
                            } catch (zzdl e2) {
                                e = e2;
                                throw new IllegalArgumentException("failed to parse COSE key", e);
                            }
                        } catch (zzdq e3) {
                            e = e3;
                            throw new IllegalArgumentException("failed to parse COSE key", e);
                        }
                    } catch (IllegalArgumentException e4) {
                        throw new IllegalArgumentException("ill-formed authenticator data", e4);
                    }
                } catch (zzdq e5) {
                    throw new IllegalArgumentException("authData value has wrong type", e5);
                }
            } catch (zzdl e6) {
                e = e6;
                throw new IllegalArgumentException("failed to parse attestation object", e);
            } catch (zzdq e7) {
                e = e7;
                throw new IllegalArgumentException("failed to parse attestation object", e);
            }
        } catch (JSONException e8) {
            throw new RuntimeException("Error encoding AuthenticatorAttestationResponse to JSON object", e8);
        }
    }
}
