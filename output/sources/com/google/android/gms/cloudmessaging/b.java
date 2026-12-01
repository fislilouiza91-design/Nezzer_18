package com.google.android.gms.cloudmessaging;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b implements Parcelable.Creator<CloudMessage> {
    @Override // android.os.Parcelable.Creator
    public final CloudMessage createFromParcel(Parcel parcel) {
        int iZ = SafeParcelReader.z(parcel);
        Intent intent = null;
        while (parcel.dataPosition() < iZ) {
            int i12 = parcel.readInt();
            if (((char) i12) != 1) {
                SafeParcelReader.y(parcel, i12);
            } else {
                intent = (Intent) SafeParcelReader.f(parcel, i12, Intent.CREATOR);
            }
        }
        SafeParcelReader.l(parcel, iZ);
        return new CloudMessage(intent);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ CloudMessage[] newArray(int i12) {
        return new CloudMessage[i12];
    }
}
