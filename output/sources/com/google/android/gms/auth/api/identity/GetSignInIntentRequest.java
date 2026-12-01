package com.google.android.gms.auth.api.identity;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.Arrays;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@SafeParcelable.Class(creator = "GetSignInIntentRequestCreator")
@Deprecated
public class GetSignInIntentRequest extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<GetSignInIntentRequest> CREATOR = new h();

    @SafeParcelable.Field(getter = "getServerClientId", id = 1)
    private final String zba;

    @Nullable
    @SafeParcelable.Field(getter = "getHostedDomainFilter", id = 2)
    private final String zbb;

    @Nullable
    @SafeParcelable.Field(getter = "getSessionId", id = 3)
    private final String zbc;

    @Nullable
    @SafeParcelable.Field(getter = "getNonce", id = 4)
    private final String zbd;

    @SafeParcelable.Field(getter = "requestVerifiedPhoneNumber", id = 5)
    private final boolean zbe;

    @SafeParcelable.Field(getter = "getTheme", id = 6)
    private final int zbf;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f43108a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        public String f43109b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        public String f43110c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f43111d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f43112e;
    }

    @SafeParcelable.Constructor
    public GetSignInIntentRequest(@SafeParcelable.Param(id = 1) String str, @Nullable @SafeParcelable.Param(id = 2) String str2, @Nullable @SafeParcelable.Param(id = 3) String str3, @Nullable @SafeParcelable.Param(id = 4) String str4, @SafeParcelable.Param(id = 5) boolean z12, @SafeParcelable.Param(id = 6) int i12) {
        com.google.android.gms.common.internal.g.i(str);
        this.zba = str;
        this.zbb = str2;
        this.zbc = str3;
        this.zbd = str4;
        this.zbe = z12;
        this.zbf = i12;
    }

    @NonNull
    public static a builder() {
        return new a();
    }

    @NonNull
    public static a zba(@NonNull GetSignInIntentRequest getSignInIntentRequest) {
        com.google.android.gms.common.internal.g.i(getSignInIntentRequest);
        a aVarBuilder = builder();
        String serverClientId = getSignInIntentRequest.getServerClientId();
        aVarBuilder.getClass();
        com.google.android.gms.common.internal.g.i(serverClientId);
        aVarBuilder.f43108a = serverClientId;
        aVarBuilder.f43110c = getSignInIntentRequest.getNonce();
        aVarBuilder.f43109b = getSignInIntentRequest.getHostedDomainFilter();
        aVarBuilder.f43111d = getSignInIntentRequest.zbe;
        aVarBuilder.f43112e = getSignInIntentRequest.zbf;
        return aVarBuilder;
    }

    public boolean equals(@Nullable Object obj) {
        if (!(obj instanceof GetSignInIntentRequest)) {
            return false;
        }
        GetSignInIntentRequest getSignInIntentRequest = (GetSignInIntentRequest) obj;
        return com.google.android.gms.common.internal.f.a(this.zba, getSignInIntentRequest.zba) && com.google.android.gms.common.internal.f.a(this.zbd, getSignInIntentRequest.zbd) && com.google.android.gms.common.internal.f.a(this.zbb, getSignInIntentRequest.zbb) && com.google.android.gms.common.internal.f.a(Boolean.valueOf(this.zbe), Boolean.valueOf(getSignInIntentRequest.zbe)) && this.zbf == getSignInIntentRequest.zbf;
    }

    @Nullable
    public String getHostedDomainFilter() {
        return this.zbb;
    }

    @Nullable
    public String getNonce() {
        return this.zbd;
    }

    @NonNull
    public String getServerClientId() {
        return this.zba;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.zba, this.zbb, this.zbd, Boolean.valueOf(this.zbe), Integer.valueOf(this.zbf)});
    }

    @Deprecated
    public boolean requestVerifiedPhoneNumber() {
        return this.zbe;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i12) {
        int iP = ai1.a.p(parcel, 20293);
        ai1.a.k(parcel, 1, getServerClientId(), false);
        ai1.a.k(parcel, 2, getHostedDomainFilter(), false);
        ai1.a.k(parcel, 3, this.zbc, false);
        ai1.a.k(parcel, 4, getNonce(), false);
        boolean zRequestVerifiedPhoneNumber = requestVerifiedPhoneNumber();
        ai1.a.r(parcel, 5, 4);
        parcel.writeInt(zRequestVerifiedPhoneNumber ? 1 : 0);
        int i13 = this.zbf;
        ai1.a.r(parcel, 6, 4);
        parcel.writeInt(i13);
        ai1.a.q(parcel, iP);
    }
}
