package com.google.android.gms.auth.api.identity;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@SafeParcelable.Class(creator = "AuthorizationResultCreator")
public final class AuthorizationResult extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<AuthorizationResult> CREATOR = new c();

    @Nullable
    @SafeParcelable.Field(getter = "getServerAuthCode", id = 1)
    private final String zba;

    @Nullable
    @SafeParcelable.Field(getter = "getAccessToken", id = 2)
    private final String zbb;

    @Nullable
    @SafeParcelable.Field(getter = "getIdToken", id = 3)
    private final String zbc;

    @SafeParcelable.Field(getter = "getGrantedScopes", id = 4)
    private final List zbd;

    @Nullable
    @SafeParcelable.Field(getter = "toGoogleSignInAccount", id = 5)
    private final GoogleSignInAccount zbe;

    @Nullable
    @SafeParcelable.Field(getter = "getPendingIntent", id = 6)
    private final PendingIntent zbf;

    @SafeParcelable.Constructor
    public AuthorizationResult(@Nullable @SafeParcelable.Param(id = 1) String str, @Nullable @SafeParcelable.Param(id = 2) String str2, @Nullable @SafeParcelable.Param(id = 3) String str3, @NonNull @SafeParcelable.Param(id = 4) List<String> list, @Nullable @SafeParcelable.Param(id = 5) GoogleSignInAccount googleSignInAccount, @Nullable @SafeParcelable.Param(id = 6) PendingIntent pendingIntent) {
        this.zba = str;
        this.zbb = str2;
        this.zbc = str3;
        com.google.android.gms.common.internal.g.i(list);
        this.zbd = list;
        this.zbf = pendingIntent;
        this.zbe = googleSignInAccount;
    }

    public boolean equals(@Nullable Object obj) {
        if (!(obj instanceof AuthorizationResult)) {
            return false;
        }
        AuthorizationResult authorizationResult = (AuthorizationResult) obj;
        return com.google.android.gms.common.internal.f.a(this.zba, authorizationResult.zba) && com.google.android.gms.common.internal.f.a(this.zbb, authorizationResult.zbb) && com.google.android.gms.common.internal.f.a(this.zbc, authorizationResult.zbc) && com.google.android.gms.common.internal.f.a(this.zbd, authorizationResult.zbd) && com.google.android.gms.common.internal.f.a(this.zbf, authorizationResult.zbf) && com.google.android.gms.common.internal.f.a(this.zbe, authorizationResult.zbe);
    }

    @Nullable
    public String getAccessToken() {
        return this.zbb;
    }

    @NonNull
    public List<String> getGrantedScopes() {
        return this.zbd;
    }

    @Nullable
    public PendingIntent getPendingIntent() {
        return this.zbf;
    }

    @Nullable
    public String getServerAuthCode() {
        return this.zba;
    }

    public boolean hasResolution() {
        return this.zbf != null;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.zba, this.zbb, this.zbc, this.zbd, this.zbf, this.zbe});
    }

    @Nullable
    public GoogleSignInAccount toGoogleSignInAccount() {
        return this.zbe;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i) {
        int iP = ai1.a.p(parcel, 20293);
        ai1.a.k(parcel, 1, getServerAuthCode(), false);
        ai1.a.k(parcel, 2, getAccessToken(), false);
        ai1.a.k(parcel, 3, this.zbc, false);
        ai1.a.m(parcel, 4, getGrantedScopes());
        ai1.a.j(parcel, 5, toGoogleSignInAccount(), i, false);
        ai1.a.j(parcel, 6, getPendingIntent(), i, false);
        ai1.a.q(parcel, iP);
    }
}
