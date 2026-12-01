package ci1;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.common.moduleinstall.ModuleInstallStatusUpdate;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class f implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iZ = SafeParcelReader.z(parcel);
        Long lW = null;
        Long lW2 = null;
        int iT = 0;
        int iT2 = 0;
        int iT3 = 0;
        while (parcel.dataPosition() < iZ) {
            int i12 = parcel.readInt();
            char c12 = (char) i12;
            if (c12 == 1) {
                iT = SafeParcelReader.t(parcel, i12);
            } else if (c12 == 2) {
                iT2 = SafeParcelReader.t(parcel, i12);
            } else if (c12 == 3) {
                lW = SafeParcelReader.w(parcel, i12);
            } else if (c12 == 4) {
                lW2 = SafeParcelReader.w(parcel, i12);
            } else if (c12 != 5) {
                SafeParcelReader.y(parcel, i12);
            } else {
                iT3 = SafeParcelReader.t(parcel, i12);
            }
        }
        SafeParcelReader.l(parcel, iZ);
        return new ModuleInstallStatusUpdate(iT, iT2, lW, lW2, iT3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i12) {
        return new ModuleInstallStatusUpdate[i12];
    }
}
