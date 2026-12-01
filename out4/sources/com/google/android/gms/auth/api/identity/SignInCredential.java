package com.google.android.gms.auth.api.identity;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.fido.fido2.api.common.PublicKeyCredential;
import java.util.Arrays;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@SafeParcelable.Class(creator = "SignInCredentialCreator")
@Deprecated
public final class SignInCredential extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<SignInCredential> CREATOR = new q();

    @SafeParcelable.Field(getter = "getId", id = 1)
    private final String zba;

    @Nullable
    @SafeParcelable.Field(getter = "getDisplayName", id = 2)
    private final String zbb;

    @Nullable
    @SafeParcelable.Field(getter = "getGivenName", id = 3)
    private final String zbc;

    @Nullable
    @SafeParcelable.Field(getter = "getFamilyName", id = 4)
    private final String zbd;

    @Nullable
    @SafeParcelable.Field(getter = "getProfilePictureUri", id = 5)
    private final Uri zbe;

    @Nullable
    @SafeParcelable.Field(getter = "getPassword", id = 6)
    private final String zbf;

    @Nullable
    @SafeParcelable.Field(getter = "getGoogleIdToken", id = 7)
    private final String zbg;

    @Nullable
    @SafeParcelable.Field(getter = "getPhoneNumber", id = 8)
    private final String zbh;

    @Nullable
    @SafeParcelable.Field(getter = "getPublicKeyCredential", id = 9)
    private final PublicKeyCredential zbi;

    @SafeParcelable.Constructor
    public SignInCredential(@SafeParcelable.Param(id = 1) String str, @Nullable @SafeParcelable.Param(id = 2) String str2, @Nullable @SafeParcelable.Param(id = 3) String str3, @Nullable @SafeParcelable.Param(id = 4) String str4, @Nullable @SafeParcelable.Param(id = 5) Uri uri, @Nullable @SafeParcelable.Param(id = 6) String str5, @Nullable @SafeParcelable.Param(id = 7) String str6, @Nullable @SafeParcelable.Param(id = 8) String str7, @Nullable @SafeParcelable.Param(id = 9) PublicKeyCredential publicKeyCredential) {
        com.google.android.gms.common.internal.g.i(str);
        this.zba = str;
        this.zbb = str2;
        this.zbc = str3;
        this.zbd = str4;
        this.zbe = uri;
        this.zbf = str5;
        this.zbg = str6;
        this.zbh = str7;
        this.zbi = publicKeyCredential;
    }

    public boolean equals(@Nullable Object obj) {
        if (!(obj instanceof SignInCredential)) {
            return false;
        }
        SignInCredential signInCredential = (SignInCredential) obj;
        return com.google.android.gms.common.internal.f.a(this.zba, signInCredential.zba) && com.google.android.gms.common.internal.f.a(this.zbb, signInCredential.zbb) && com.google.android.gms.common.internal.f.a(this.zbc, signInCredential.zbc) && com.google.android.gms.common.internal.f.a(this.zbd, signInCredential.zbd) && com.google.android.gms.common.internal.f.a(this.zbe, signInCredential.zbe) && com.google.android.gms.common.internal.f.a(this.zbf, signInCredential.zbf) && com.google.android.gms.common.internal.f.a(this.zbg, signInCredential.zbg) && com.google.android.gms.common.internal.f.a(this.zbh, signInCredential.zbh) && com.google.android.gms.common.internal.f.a(this.zbi, signInCredential.zbi);
    }

    @Nullable
    public String getDisplayName() {
        return this.zbb;
    }

    @Nullable
    public String getFamilyName() {
        return this.zbd;
    }

    @Nullable
    public String getGivenName() {
        return this.zbc;
    }

    @Nullable
    public String getGoogleIdToken() {
        return this.zbg;
    }

    @NonNull
    public String getId() {
        return this.zba;
    }

    @Nullable
    public String getPassword() {
        return this.zbf;
    }

    @Nullable
    @Deprecated
    public String getPhoneNumber() {
        return this.zbh;
    }

    @Nullable
    public Uri getProfilePictureUri() {
        return this.zbe;
    }

    @Nullable
    public PublicKeyCredential getPublicKeyCredential() {
        return this.zbi;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.zba, this.zbb, this.zbc, this.zbd, this.zbe, this.zbf, this.zbg, this.zbh, this.zbi});
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i) {
        int iP = ai1.a.p(parcel, 20293);
        ai1.a.k(parcel, 1, getId(), false);
        ai1.a.k(parcel, 2, getDisplayName(), false);
        ai1.a.k(parcel, 3, getGivenName(), false);
        ai1.a.k(parcel, 4, getFamilyName(), false);
        ai1.a.j(parcel, 5, getProfilePictureUri(), i, false);
        ai1.a.k(parcel, 6, getPassword(), false);
        ai1.a.k(parcel, 7, getGoogleIdToken(), false);
        ai1.a.k(parcel, 8, getPhoneNumber(), false);
        ai1.a.j(parcel, 9, getPublicKeyCredential(), i, false);
        ai1.a.q(parcel, iP);
    }
}
