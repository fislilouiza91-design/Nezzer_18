package com.google.android.gms.auth.api.signin;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class d implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iZ = SafeParcelReader.z(parcel);
        String strG = null;
        String strG2 = null;
        String strG3 = null;
        String strG4 = null;
        Uri uri = null;
        String strG5 = null;
        String strG6 = null;
        ArrayList arrayListK = null;
        String strG7 = null;
        String strG8 = null;
        long jV = 0;
        int iT = 0;
        while (parcel.dataPosition() < iZ) {
            int i = parcel.readInt();
            switch ((char) i) {
                case 1:
                    iT = SafeParcelReader.t(parcel, i);
                    break;
                case 2:
                    strG = SafeParcelReader.g(parcel, i);
                    break;
                case 3:
                    strG2 = SafeParcelReader.g(parcel, i);
                    break;
                case 4:
                    strG3 = SafeParcelReader.g(parcel, i);
                    break;
                case 5:
                    strG4 = SafeParcelReader.g(parcel, i);
                    break;
                case 6:
                    uri = (Uri) SafeParcelReader.f(parcel, i, Uri.CREATOR);
                    break;
                case 7:
                    strG5 = SafeParcelReader.g(parcel, i);
                    break;
                case '\b':
                    jV = SafeParcelReader.v(parcel, i);
                    break;
                case '\t':
                    strG6 = SafeParcelReader.g(parcel, i);
                    break;
                case '\n':
                    arrayListK = SafeParcelReader.k(parcel, i, Scope.CREATOR);
                    break;
                case 11:
                    strG7 = SafeParcelReader.g(parcel, i);
                    break;
                case '\f':
                    strG8 = SafeParcelReader.g(parcel, i);
                    break;
                default:
                    SafeParcelReader.y(parcel, i);
                    break;
            }
        }
        SafeParcelReader.l(parcel, iZ);
        return new GoogleSignInAccount(iT, strG, strG2, strG3, strG4, uri, strG5, jV, strG6, arrayListK, strG7, strG8);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new GoogleSignInAccount[i];
    }
}
