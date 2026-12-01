package ki1;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.fido.fido2.api.common.AuthenticatorSelectionCriteria;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iZ = SafeParcelReader.z(parcel);
        String strG = null;
        Boolean boolValueOf = null;
        String strG2 = null;
        String strG3 = null;
        while (parcel.dataPosition() < iZ) {
            int i12 = parcel.readInt();
            char c12 = (char) i12;
            if (c12 == 2) {
                strG = SafeParcelReader.g(parcel, i12);
            } else if (c12 == 3) {
                int iX = SafeParcelReader.x(parcel, i12);
                if (iX == 0) {
                    boolValueOf = null;
                } else {
                    SafeParcelReader.A(parcel, iX, 4);
                    boolValueOf = Boolean.valueOf(parcel.readInt() != 0);
                }
            } else if (c12 == 4) {
                strG2 = SafeParcelReader.g(parcel, i12);
            } else if (c12 != 5) {
                SafeParcelReader.y(parcel, i12);
            } else {
                strG3 = SafeParcelReader.g(parcel, i12);
            }
        }
        SafeParcelReader.l(parcel, iZ);
        return new AuthenticatorSelectionCriteria(strG, boolValueOf, strG2, strG3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i12) {
        return new AuthenticatorSelectionCriteria[i12];
    }
}
