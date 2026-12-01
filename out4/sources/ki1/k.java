package ki1;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.fido.fido2.api.common.AuthenticationExtensions;
import com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialDescriptor;
import com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialRequestOptions;
import com.google.android.gms.fido.fido2.api.common.TokenBinding;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class k implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iZ = SafeParcelReader.z(parcel);
        byte[] bArrC = null;
        Double dP = null;
        String strG = null;
        ArrayList arrayListK = null;
        Integer numU = null;
        TokenBinding tokenBinding = null;
        String strG2 = null;
        AuthenticationExtensions authenticationExtensions = null;
        Long lW = null;
        while (parcel.dataPosition() < iZ) {
            int i = parcel.readInt();
            switch ((char) i) {
                case 2:
                    bArrC = SafeParcelReader.c(parcel, i);
                    break;
                case 3:
                    dP = SafeParcelReader.p(parcel, i);
                    break;
                case 4:
                    strG = SafeParcelReader.g(parcel, i);
                    break;
                case 5:
                    arrayListK = SafeParcelReader.k(parcel, i, PublicKeyCredentialDescriptor.CREATOR);
                    break;
                case 6:
                    numU = SafeParcelReader.u(parcel, i);
                    break;
                case 7:
                    tokenBinding = (TokenBinding) SafeParcelReader.f(parcel, i, TokenBinding.CREATOR);
                    break;
                case '\b':
                    strG2 = SafeParcelReader.g(parcel, i);
                    break;
                case '\t':
                    authenticationExtensions = (AuthenticationExtensions) SafeParcelReader.f(parcel, i, AuthenticationExtensions.CREATOR);
                    break;
                case '\n':
                    lW = SafeParcelReader.w(parcel, i);
                    break;
                default:
                    SafeParcelReader.y(parcel, i);
                    break;
            }
        }
        SafeParcelReader.l(parcel, iZ);
        return new PublicKeyCredentialRequestOptions(bArrC, dP, strG, arrayListK, numU, tokenBinding, strG2, authenticationExtensions, lW);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new PublicKeyCredentialRequestOptions[i];
    }
}
