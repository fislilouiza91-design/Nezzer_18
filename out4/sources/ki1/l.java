package ki1;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialRpEntity;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class l implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iZ = SafeParcelReader.z(parcel);
        String strG = null;
        String strG2 = null;
        String strG3 = null;
        while (parcel.dataPosition() < iZ) {
            int i = parcel.readInt();
            char c = (char) i;
            if (c == 2) {
                strG = SafeParcelReader.g(parcel, i);
            } else if (c == 3) {
                strG2 = SafeParcelReader.g(parcel, i);
            } else if (c != 4) {
                SafeParcelReader.y(parcel, i);
            } else {
                strG3 = SafeParcelReader.g(parcel, i);
            }
        }
        SafeParcelReader.l(parcel, iZ);
        return new PublicKeyCredentialRpEntity(strG, strG2, strG3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new PublicKeyCredentialRpEntity[i];
    }
}
