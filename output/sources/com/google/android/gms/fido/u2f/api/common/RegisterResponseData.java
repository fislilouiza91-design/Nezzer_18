package com.google.android.gms.fido.u2f.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.internal.fido.a0;
import com.google.android.gms.internal.fido.x;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@SafeParcelable.Class(creator = "RegisterResponseDataCreator")
@SafeParcelable.Reserved({1})
@Deprecated
public class RegisterResponseData extends ResponseData {

    @NonNull
    public static final Parcelable.Creator<RegisterResponseData> CREATOR = new i();

    @SafeParcelable.Field(getter = "getRegisterData", id = 2)
    private final byte[] zza;

    @SafeParcelable.Field(getter = "getProtocolVersionAsString", id = 3, type = "java.lang.String")
    private final ProtocolVersion zzb;

    @Nullable
    @SafeParcelable.Field(getter = "getClientDataString", id = 4)
    private final String zzc;

    public RegisterResponseData(@NonNull byte[] bArr) {
        com.google.android.gms.common.internal.g.i(bArr);
        this.zza = bArr;
        this.zzb = ProtocolVersion.V1;
        this.zzc = null;
    }

    public boolean equals(@Nullable Object obj) {
        if (!(obj instanceof RegisterResponseData)) {
            return false;
        }
        RegisterResponseData registerResponseData = (RegisterResponseData) obj;
        return com.google.android.gms.common.internal.f.a(this.zzb, registerResponseData.zzb) && Arrays.equals(this.zza, registerResponseData.zza) && com.google.android.gms.common.internal.f.a(this.zzc, registerResponseData.zzc);
    }

    @NonNull
    public String getClientDataString() {
        return this.zzc;
    }

    @NonNull
    public ProtocolVersion getProtocolVersion() {
        return this.zzb;
    }

    @NonNull
    public byte[] getRegisterData() {
        return this.zza;
    }

    public int getVersionCode() {
        ProtocolVersion protocolVersion = ProtocolVersion.UNKNOWN;
        int iOrdinal = this.zzb.ordinal();
        int i12 = 1;
        if (iOrdinal != 1) {
            i12 = 2;
            if (iOrdinal != 2) {
                return -1;
            }
        }
        return i12;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.zzb, Integer.valueOf(Arrays.hashCode(this.zza)), this.zzc});
    }

    @Override // com.google.android.gms.fido.u2f.api.common.ResponseData
    @NonNull
    public JSONObject toJsonObject() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("registrationData", Base64.encodeToString(this.zza, 11));
            jSONObject.put("version", this.zzb.toString());
            String str = this.zzc;
            if (str == null) {
                return jSONObject;
            }
            jSONObject.put(SignResponseData.JSON_RESPONSE_DATA_CLIENT_DATA, Base64.encodeToString(str.getBytes(), 11));
            return jSONObject;
        } catch (JSONException e12) {
            throw new RuntimeException(e12);
        }
    }

    @NonNull
    public String toString() {
        com.google.android.gms.internal.fido.g gVarB = com.google.android.gms.internal.fido.h.b(this);
        gVarB.a(this.zzb, ProtocolConst.KEY_PROTOCOL_VERSION);
        x xVar = a0.f43783a;
        byte[] bArr = this.zza;
        gVarB.a(xVar.b(bArr.length, bArr), "registerData");
        String str = this.zzc;
        if (str != null) {
            gVarB.a(str, "clientDataString");
        }
        return gVarB.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i12) {
        int iP = ai1.a.p(parcel, 20293);
        ai1.a.b(parcel, 2, getRegisterData(), false);
        ai1.a.k(parcel, 3, this.zzb.toString(), false);
        ai1.a.k(parcel, 4, getClientDataString(), false);
        ai1.a.q(parcel, iP);
    }

    public RegisterResponseData(@NonNull byte[] bArr, @NonNull ProtocolVersion protocolVersion, @Nullable String str) {
        com.google.android.gms.common.internal.g.i(bArr);
        this.zza = bArr;
        com.google.android.gms.common.internal.g.i(protocolVersion);
        this.zzb = protocolVersion;
        com.google.android.gms.common.internal.g.b(protocolVersion != ProtocolVersion.UNKNOWN);
        if (protocolVersion == ProtocolVersion.V1) {
            com.google.android.gms.common.internal.g.b(str == null);
            this.zzc = null;
        } else {
            com.google.android.gms.common.internal.g.i(str);
            this.zzc = str;
        }
    }

    @SafeParcelable.Constructor
    public RegisterResponseData(@SafeParcelable.Param(id = 2) byte[] bArr, @SafeParcelable.Param(id = 3) String str, @Nullable @SafeParcelable.Param(id = 4) String str2) {
        this.zza = bArr;
        try {
            this.zzb = ProtocolVersion.fromString(str);
            this.zzc = str2;
        } catch (ProtocolVersion.UnsupportedProtocolException e12) {
            throw new IllegalArgumentException(e12);
        }
    }
}
