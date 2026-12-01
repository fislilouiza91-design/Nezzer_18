package ki1;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.fido.fido2.api.common.AuthenticationExtensionsCredPropsOutputs;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class u implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iZ = SafeParcelReader.z(parcel);
        boolean zM = false;
        while (parcel.dataPosition() < iZ) {
            int i12 = parcel.readInt();
            if (((char) i12) != 1) {
                SafeParcelReader.y(parcel, i12);
            } else {
                zM = SafeParcelReader.m(parcel, i12);
            }
        }
        SafeParcelReader.l(parcel, iZ);
        return new AuthenticationExtensionsCredPropsOutputs(zM);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i12) {
        return new AuthenticationExtensionsCredPropsOutputs[i12];
    }
}
