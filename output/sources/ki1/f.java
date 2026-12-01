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
                int i12 = parcel.readInt();
                if (((char) i12) != 1) {
                    SafeParcelReader.y(parcel, i12);
                } else {
                    int iX = SafeParcelReader.x(parcel, i12);
                    int iDataPosition = parcel.dataPosition();
                    if (iX == 0) {
                        break;
                    }
                    int i13 = parcel.readInt();
                    byte[][] bArr2 = new byte[i13][];
                    for (int i14 = 0; i14 < i13; i14++) {
                        bArr2[i14] = parcel.createByteArray();
                    }
                    parcel.setDataPosition(iDataPosition + iX);
                    bArr = bArr2;
                }
            }
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i12) {
        return new zzai[i12];
    }
}
