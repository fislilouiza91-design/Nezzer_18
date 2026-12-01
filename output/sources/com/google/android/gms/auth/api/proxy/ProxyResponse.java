package com.google.android.gms.auth.api.proxy;

import android.app.PendingIntent;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdkWithMembers;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@ShowFirstParty
@KeepForSdkWithMembers
@SafeParcelable.Class(creator = "ProxyResponseCreator")
public class ProxyResponse extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<ProxyResponse> CREATOR = new b();
    public static final int STATUS_CODE_NO_CONNECTION = -1;

    @NonNull
    @SafeParcelable.Field(id = 5)
    public final byte[] body;

    @SafeParcelable.Field(id = 1)
    public final int googlePlayServicesStatusCode;

    @NonNull
    @SafeParcelable.Field(id = 2)
    public final PendingIntent recoveryAction;

    @SafeParcelable.Field(id = 3)
    public final int statusCode;

    @SafeParcelable.VersionField(id = 1000)
    final int zza;

    @SafeParcelable.Field(id = 4)
    final Bundle zzb;

    @SafeParcelable.Constructor
    public ProxyResponse(@SafeParcelable.Param(id = 1000) int i12, @SafeParcelable.Param(id = 1) int i13, @SafeParcelable.Param(id = 2) PendingIntent pendingIntent, @SafeParcelable.Param(id = 3) int i14, @SafeParcelable.Param(id = 4) Bundle bundle, @SafeParcelable.Param(id = 5) byte[] bArr) {
        this.zza = i12;
        this.googlePlayServicesStatusCode = i13;
        this.statusCode = i14;
        this.zzb = bundle;
        this.body = bArr;
        this.recoveryAction = pendingIntent;
    }

    @NonNull
    public static ProxyResponse createErrorProxyResponse(int i12, @NonNull PendingIntent pendingIntent, int i13, @NonNull Map<String, String> map, @NonNull byte[] bArr) {
        return new ProxyResponse(1, i12, pendingIntent, i13, zza(map), bArr);
    }

    private static Bundle zza(Map map) {
        Bundle bundle = new Bundle();
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                bundle.putString((String) entry.getKey(), (String) entry.getValue());
            }
        }
        return bundle;
    }

    @NonNull
    public Map<String, String> getHeaders() {
        if (this.zzb == null) {
            return Collections.EMPTY_MAP;
        }
        HashMap map = new HashMap();
        for (String str : this.zzb.keySet()) {
            map.put(str, this.zzb.getString(str));
        }
        return map;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i12) {
        int iP = ai1.a.p(parcel, 20293);
        int i13 = this.googlePlayServicesStatusCode;
        ai1.a.r(parcel, 1, 4);
        parcel.writeInt(i13);
        ai1.a.j(parcel, 2, this.recoveryAction, i12, false);
        int i14 = this.statusCode;
        ai1.a.r(parcel, 3, 4);
        parcel.writeInt(i14);
        ai1.a.a(parcel, 4, this.zzb, false);
        ai1.a.b(parcel, 5, this.body, false);
        int i15 = this.zza;
        ai1.a.r(parcel, 1000, 4);
        parcel.writeInt(i15);
        ai1.a.q(parcel, iP);
    }

    public ProxyResponse(int i12, @NonNull PendingIntent pendingIntent, int i13, @NonNull Bundle bundle, @NonNull byte[] bArr) {
        this(1, i12, pendingIntent, i13, bundle, bArr);
    }

    public ProxyResponse(int i12, @NonNull Map<String, String> map, @NonNull byte[] bArr) {
        this(1, 0, null, i12, zza(map), bArr);
    }
}
