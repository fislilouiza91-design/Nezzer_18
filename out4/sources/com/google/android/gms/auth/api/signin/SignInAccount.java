package com.google.android.gms.auth.api.signin;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@SafeParcelable.Class(creator = "SignInAccountCreator")
@SafeParcelable.Reserved({1})
public class SignInAccount extends AbstractSafeParcelable implements ReflectedParcelable {

    @NonNull
    public static final Parcelable.Creator<SignInAccount> CREATOR = new h();

    @SafeParcelable.Field(defaultValue = "", id = 4)
    @Deprecated
    final String zba;

    @SafeParcelable.Field(defaultValue = "", id = 8)
    @Deprecated
    final String zbb;

    @SafeParcelable.Field(getter = "getGoogleSignInAccount", id = 7)
    private final GoogleSignInAccount zbc;

    @SafeParcelable.Constructor
    public SignInAccount(@SafeParcelable.Param(id = 4) String str, @SafeParcelable.Param(id = 7) GoogleSignInAccount googleSignInAccount, @SafeParcelable.Param(id = 8) String str2) {
        this.zbc = googleSignInAccount;
        com.google.android.gms.common.internal.g.f(str, "8.3 and 8.4 SDKs require non-null email");
        this.zba = str;
        com.google.android.gms.common.internal.g.f(str2, "8.3 and 8.4 SDKs require non-null userId");
        this.zbb = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i) {
        String str = this.zba;
        int iP = ai1.a.p(parcel, 20293);
        ai1.a.k(parcel, 4, str, false);
        ai1.a.j(parcel, 7, this.zbc, i, false);
        ai1.a.k(parcel, 8, this.zbb, false);
        ai1.a.q(parcel, iP);
    }

    @Nullable
    public final GoogleSignInAccount zba() {
        return this.zbc;
    }
}
