package com.google.android.gms.maps.model;

import ai1.a;
import android.content.Context;
import android.content.res.Resources;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import ei1.f;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@SafeParcelable.Class(creator = "MapStyleOptionsCreator")
@SafeParcelable.Reserved({1})
public final class MapStyleOptions extends AbstractSafeParcelable {
    public static final Parcelable.Creator<MapStyleOptions> CREATOR = new zzg();
    private static final String TAG = "MapStyleOptions";

    @SafeParcelable.Field(getter = "getJson", id = 2)
    private String zzdl;

    @SafeParcelable.Constructor
    public MapStyleOptions(@SafeParcelable.Param(id = 2) String str) {
        this.zzdl = str;
    }

    public static MapStyleOptions loadRawResourceStyle(Context context, int i12) throws Resources.NotFoundException {
        InputStream inputStreamOpenRawResource = context.getResources().openRawResource(i12);
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[1024];
            while (true) {
                try {
                    int i13 = inputStreamOpenRawResource.read(bArr, 0, 1024);
                    if (i13 == -1) {
                        f.a(inputStreamOpenRawResource);
                        f.a(byteArrayOutputStream);
                        return new MapStyleOptions(new String(byteArrayOutputStream.toByteArray(), "UTF-8"));
                    }
                    byteArrayOutputStream.write(bArr, 0, i13);
                } catch (Throwable th2) {
                    f.a(inputStreamOpenRawResource);
                    f.a(byteArrayOutputStream);
                    throw th2;
                }
            }
        } catch (IOException e12) {
            String strValueOf = String.valueOf(e12);
            StringBuilder sb2 = new StringBuilder(strValueOf.length() + 37);
            sb2.append("Failed to read resource ");
            sb2.append(i12);
            sb2.append(": ");
            sb2.append(strValueOf);
            throw new Resources.NotFoundException(sb2.toString());
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i12) {
        int iP = a.p(parcel, 20293);
        a.k(parcel, 2, this.zzdl, false);
        a.q(parcel, iP);
    }
}
