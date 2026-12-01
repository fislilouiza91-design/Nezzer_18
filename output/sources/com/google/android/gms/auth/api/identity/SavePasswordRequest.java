package com.google.android.gms.auth.api.identity;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.Arrays;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@SafeParcelable.Class(creator = "SavePasswordRequestCreator")
@Deprecated
public class SavePasswordRequest extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<SavePasswordRequest> CREATOR = new o();

    @SafeParcelable.Field(getter = "getSignInPassword", id = 1)
    private final SignInPassword zba;

    @Nullable
    @SafeParcelable.Field(getter = "getSessionId", id = 2)
    private final String zbb;

    @SafeParcelable.Field(getter = "getTheme", id = 3)
    private final int zbc;

    @Deprecated
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public SignInPassword f43114a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        public String f43115b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f43116c;
    }

    @SafeParcelable.Constructor
    public SavePasswordRequest(@SafeParcelable.Param(id = 1) SignInPassword signInPassword, @Nullable @SafeParcelable.Param(id = 2) String str, @SafeParcelable.Param(id = 3) int i12) {
        com.google.android.gms.common.internal.g.i(signInPassword);
        this.zba = signInPassword;
        this.zbb = str;
        this.zbc = i12;
    }

    @NonNull
    public static a builder() {
        return new a();
    }

    @NonNull
    public static a zba(@NonNull SavePasswordRequest savePasswordRequest) {
        com.google.android.gms.common.internal.g.i(savePasswordRequest);
        a aVarBuilder = builder();
        aVarBuilder.f43114a = savePasswordRequest.getSignInPassword();
        aVarBuilder.f43116c = savePasswordRequest.zbc;
        String str = savePasswordRequest.zbb;
        if (str != null) {
            aVarBuilder.f43115b = str;
        }
        return aVarBuilder;
    }

    public boolean equals(@Nullable Object obj) {
        if (!(obj instanceof SavePasswordRequest)) {
            return false;
        }
        SavePasswordRequest savePasswordRequest = (SavePasswordRequest) obj;
        return com.google.android.gms.common.internal.f.a(this.zba, savePasswordRequest.zba) && com.google.android.gms.common.internal.f.a(this.zbb, savePasswordRequest.zbb) && this.zbc == savePasswordRequest.zbc;
    }

    @NonNull
    public SignInPassword getSignInPassword() {
        return this.zba;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.zba, this.zbb});
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i12) {
        int iP = ai1.a.p(parcel, 20293);
        ai1.a.j(parcel, 1, getSignInPassword(), i12, false);
        ai1.a.k(parcel, 2, this.zbb, false);
        int i13 = this.zbc;
        ai1.a.r(parcel, 3, 4);
        parcel.writeInt(i13);
        ai1.a.q(parcel, iP);
    }
}
