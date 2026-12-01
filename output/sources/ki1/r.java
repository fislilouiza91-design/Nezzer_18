package ki1;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.fido.fido2.api.common.UvmEntry;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class r implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iZ = SafeParcelReader.z(parcel);
        int iT = 0;
        short s12 = 0;
        short s13 = 0;
        while (parcel.dataPosition() < iZ) {
            int i12 = parcel.readInt();
            char c12 = (char) i12;
            if (c12 == 1) {
                iT = SafeParcelReader.t(parcel, i12);
            } else if (c12 == 2) {
                SafeParcelReader.B(parcel, i12, 4);
                s12 = (short) parcel.readInt();
            } else if (c12 != 3) {
                SafeParcelReader.y(parcel, i12);
            } else {
                SafeParcelReader.B(parcel, i12, 4);
                s13 = (short) parcel.readInt();
            }
        }
        SafeParcelReader.l(parcel, iZ);
        return new UvmEntry(iT, s12, s13);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i12) {
        return new UvmEntry[i12];
    }
}
