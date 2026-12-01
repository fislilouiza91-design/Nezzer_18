package com.google.android.gms.common.stats;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class c implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iZ = SafeParcelReader.z(parcel);
        String strG = null;
        ArrayList<String> arrayListI = null;
        String strG2 = null;
        String strG3 = null;
        String strG4 = null;
        String strG5 = null;
        long jV = 0;
        long jV2 = 0;
        long jV3 = 0;
        int iT = 0;
        int iT2 = 0;
        int iT3 = 0;
        int iT4 = 0;
        float fQ = BitmapDescriptorFactory.HUE_RED;
        boolean zM = false;
        while (parcel.dataPosition() < iZ) {
            int i = parcel.readInt();
            switch ((char) i) {
                case 1:
                    iT = SafeParcelReader.t(parcel, i);
                    break;
                case 2:
                    jV = SafeParcelReader.v(parcel, i);
                    break;
                case 3:
                case 7:
                case '\t':
                default:
                    SafeParcelReader.y(parcel, i);
                    break;
                case 4:
                    strG = SafeParcelReader.g(parcel, i);
                    break;
                case 5:
                    iT3 = SafeParcelReader.t(parcel, i);
                    break;
                case 6:
                    arrayListI = SafeParcelReader.i(parcel, i);
                    break;
                case '\b':
                    jV2 = SafeParcelReader.v(parcel, i);
                    break;
                case '\n':
                    strG3 = SafeParcelReader.g(parcel, i);
                    break;
                case 11:
                    iT2 = SafeParcelReader.t(parcel, i);
                    break;
                case '\f':
                    strG2 = SafeParcelReader.g(parcel, i);
                    break;
                case '\r':
                    strG4 = SafeParcelReader.g(parcel, i);
                    break;
                case 14:
                    iT4 = SafeParcelReader.t(parcel, i);
                    break;
                case 15:
                    fQ = SafeParcelReader.q(parcel, i);
                    break;
                case 16:
                    jV3 = SafeParcelReader.v(parcel, i);
                    break;
                case 17:
                    strG5 = SafeParcelReader.g(parcel, i);
                    break;
                case 18:
                    zM = SafeParcelReader.m(parcel, i);
                    break;
            }
        }
        SafeParcelReader.l(parcel, iZ);
        return new WakeLockEvent(iT, jV, iT2, strG, iT3, arrayListI, strG2, jV2, iT4, strG3, strG4, fQ, jV3, strG5, zM);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new WakeLockEvent[i];
    }
}
