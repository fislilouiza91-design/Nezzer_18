package ki1;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.fido.fido2.api.common.AuthenticatorErrorResponse;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class z implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iZ = SafeParcelReader.z(parcel);
        int iT = 0;
        String strG = null;
        int iT2 = 0;
        while (parcel.dataPosition() < iZ) {
            int i12 = parcel.readInt();
            char c12 = (char) i12;
            if (c12 == 2) {
                iT = SafeParcelReader.t(parcel, i12);
            } else if (c12 == 3) {
                strG = SafeParcelReader.g(parcel, i12);
            } else if (c12 != 4) {
                SafeParcelReader.y(parcel, i12);
            } else {
                iT2 = SafeParcelReader.t(parcel, i12);
            }
        }
        SafeParcelReader.l(parcel, iZ);
        return new AuthenticatorErrorResponse(iT, strG, iT2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i12) {
        return new AuthenticatorErrorResponse[i12];
    }
}
