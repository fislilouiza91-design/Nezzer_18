package com.google.android.gms.common.data;

import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iZ = SafeParcelReader.z(parcel);
        int iT = 0;
        ParcelFileDescriptor parcelFileDescriptor = null;
        int iT2 = 0;
        while (parcel.dataPosition() < iZ) {
            int i12 = parcel.readInt();
            char c12 = (char) i12;
            if (c12 == 1) {
                iT = SafeParcelReader.t(parcel, i12);
            } else if (c12 == 2) {
                parcelFileDescriptor = (ParcelFileDescriptor) SafeParcelReader.f(parcel, i12, ParcelFileDescriptor.CREATOR);
            } else if (c12 != 3) {
                SafeParcelReader.y(parcel, i12);
            } else {
                iT2 = SafeParcelReader.t(parcel, i12);
            }
        }
        SafeParcelReader.l(parcel, iZ);
        return new BitmapTeleporter(iT, parcelFileDescriptor, iT2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i12) {
        return new BitmapTeleporter[i12];
    }
}
