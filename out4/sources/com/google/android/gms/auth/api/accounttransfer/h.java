package com.google.android.gms.auth.api.accounttransfer;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.HashSet;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class h implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iZ = SafeParcelReader.z(parcel);
        HashSet hashSet = new HashSet();
        int iT = 0;
        String strG = null;
        byte[] bArrC = null;
        PendingIntent pendingIntent = null;
        DeviceMetaData deviceMetaData = null;
        int iT2 = 0;
        while (parcel.dataPosition() < iZ) {
            int i = parcel.readInt();
            switch ((char) i) {
                case 1:
                    iT = SafeParcelReader.t(parcel, i);
                    hashSet.add(1);
                    break;
                case 2:
                    strG = SafeParcelReader.g(parcel, i);
                    hashSet.add(2);
                    break;
                case 3:
                    iT2 = SafeParcelReader.t(parcel, i);
                    hashSet.add(3);
                    break;
                case 4:
                    bArrC = SafeParcelReader.c(parcel, i);
                    hashSet.add(4);
                    break;
                case 5:
                    pendingIntent = (PendingIntent) SafeParcelReader.f(parcel, i, PendingIntent.CREATOR);
                    hashSet.add(5);
                    break;
                case 6:
                    deviceMetaData = (DeviceMetaData) SafeParcelReader.f(parcel, i, DeviceMetaData.CREATOR);
                    hashSet.add(6);
                    break;
                default:
                    SafeParcelReader.y(parcel, i);
                    break;
            }
        }
        if (parcel.dataPosition() == iZ) {
            return new zzw(hashSet, iT, strG, iT2, bArrC, pendingIntent, deviceMetaData);
        }
        throw new SafeParcelReader.ParseException(androidx.appcompat.view.menu.c.a(iZ, "Overread allowed size end="), parcel);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new zzw[i];
    }
}
