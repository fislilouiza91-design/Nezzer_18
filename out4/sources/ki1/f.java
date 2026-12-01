package ki1;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.fido.fido2.api.common.zzai;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class f implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iZ = SafeParcelReader.z(parcel);
        while (true) {
            byte[][] bArr = null;
            while (true) {
                if (parcel.dataPosition() >= iZ) {
                    SafeParcelReader.l(parcel, iZ);
                    return new zzai(bArr);
                }
                int i = parcel.readInt();
                if (((char) i) != 1) {
                    SafeParcelReader.y(parcel, i);
                } else {
                    int iX = SafeParcelReader.x(parcel, i);
                    int iDataPosition = parcel.dataPosition();
                    if (iX == 0) {
                        break;
                    }
                    int i2 = parcel.readInt();
                    byte[][] bArr2 = new byte[i2][];
                    for (int i3 = 0; i3 < i2; i3++) {
                        bArr2[i3] = parcel.createByteArray();
                    }
                    parcel.setDataPosition(iDataPosition + iX);
                    bArr = bArr2;
                }
            }
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new zzai[i];
    }
}
