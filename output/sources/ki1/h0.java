package ki1;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.fido.fido2.api.common.FidoCredentialDetails;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class h0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iZ = SafeParcelReader.z(parcel);
        long jV = 0;
        String strG = null;
        String strG2 = null;
        byte[] bArrC = null;
        byte[] bArrC2 = null;
        boolean zM = false;
        boolean zM2 = false;
        while (parcel.dataPosition() < iZ) {
            int i12 = parcel.readInt();
            switch ((char) i12) {
                case 1:
                    strG = SafeParcelReader.g(parcel, i12);
                    break;
                case 2:
                    strG2 = SafeParcelReader.g(parcel, i12);
                    break;
                case 3:
                    bArrC = SafeParcelReader.c(parcel, i12);
                    break;
                case 4:
                    bArrC2 = SafeParcelReader.c(parcel, i12);
                    break;
                case 5:
                    zM = SafeParcelReader.m(parcel, i12);
                    break;
                case 6:
                    zM2 = SafeParcelReader.m(parcel, i12);
                    break;
                case 7:
                    jV = SafeParcelReader.v(parcel, i12);
                    break;
                default:
                    SafeParcelReader.y(parcel, i12);
                    break;
            }
        }
        SafeParcelReader.l(parcel, iZ);
        return new FidoCredentialDetails(strG, strG2, bArrC, bArrC2, zM, zM2, jV);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i12) {
        return new FidoCredentialDetails[i12];
    }
}
