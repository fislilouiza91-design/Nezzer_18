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
            int i = parcel.readInt();
            char c = (char) i;
            if (c == 1) {
                iT = SafeParcelReader.t(parcel, i);
            } else if (c == 2) {
                iT2 = SafeParcelReader.t(parcel, i);
            } else if (c == 3) {
                lW = SafeParcelReader.w(parcel, i);
            } else if (c == 4) {
                lW2 = SafeParcelReader.w(parcel, i);
            } else if (c != 5) {
                SafeParcelReader.y(parcel, i);
            } else {
                iT3 = SafeParcelReader.t(parcel, i);
            }
        }
        SafeParcelReader.l(parcel, iZ);
        return new ModuleInstallStatusUpdate(iT, iT2, lW, lW2, iT3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new ModuleInstallStatusUpdate[i];
    }
}
