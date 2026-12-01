package com.google.android.gms.auth.api.identity;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@SafeParcelable.Class(creator = "BeginSignInRequestCreator")
@Deprecated
public final class BeginSignInRequest extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<BeginSignInRequest> CREATOR = new d();

    @SafeParcelable.Field(getter = "getPasswordRequestOptions", id = 1)
    private final PasswordRequestOptions zba;

    @SafeParcelable.Field(getter = "getGoogleIdTokenRequestOptions", id = 2)
    private final GoogleIdTokenRequestOptions zbb;

    @Nullable
    @SafeParcelable.Field(getter = "getSessionId", id = 3)
    private final String zbc;

    @SafeParcelable.Field(getter = "isAutoSelectEnabled", id = 4)
    private final boolean zbd;

    @SafeParcelable.Field(getter = "getTheme", id = 5)
    private final int zbe;

    @SafeParcelable.Field(getter = "getPasskeysRequestOptions", id = 6)
    private final PasskeysRequestOptions zbf;

    @SafeParcelable.Field(getter = "getPasskeyJsonRequestOptions", id = 7)
    private final PasskeyJsonRequestOptions zbg;

    @SafeParcelable.Field(defaultValue = "false", getter = "getPreferImmediatelyAvailableCredentials", id = 8)
    private final boolean zbh;

    @SafeParcelable.Class(creator = "GoogleIdTokenRequestOptionsCreator")
    @Deprecated
    public static final class GoogleIdTokenRequestOptions extends AbstractSafeParcelable {

        @NonNull
        public static final Parcelable.Creator<GoogleIdTokenRequestOptions> CREATOR = new i();

        @SafeParcelable.Field(getter = "isSupported", id = 1)
        private final boolean zba;

        @Nullable
        @SafeParcelable.Field(getter = "getServerClientId", id = 2)
        private final String zbb;

        @Nullable
        @SafeParcelable.Field(getter = "getNonce", id = 3)
        private final String zbc;

        @SafeParcelable.Field(getter = "filterByAuthorizedAccounts", id = 4)
        private final boolean zbd;

        @Nullable
        @SafeParcelable.Field(getter = "getLinkedServiceId", id = 5)
        private final String zbe;

        @Nullable
        @SafeParcelable.Field(getter = "getIdTokenDepositionScopes", id = 6)
        private final List zbf;

        @SafeParcelable.Field(getter = "requestVerifiedPhoneNumber", id = 7)
        private final boolean zbg;

        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public boolean f43098a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            @Nullable
            public String f43099b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public boolean f43100c;

            @NonNull
            public final GoogleIdTokenRequestOptions a() {
                return new GoogleIdTokenRequestOptions(this.f43098a, this.f43099b, null, this.f43100c, null, null, false);
            }
        }

        @SafeParcelable.Constructor
        public GoogleIdTokenRequestOptions(@SafeParcelable.Param(id = 1) boolean z12, @Nullable @SafeParcelable.Param(id = 2) String str, @Nullable @SafeParcelable.Param(id = 3) String str2, @SafeParcelable.Param(id = 4) boolean z13, @Nullable @SafeParcelable.Param(id = 5) String str3, @Nullable @SafeParcelable.Param(id = 6) List list, @SafeParcelable.Param(id = 7) boolean z14) {
            boolean z15 = true;
            if (z13 && z14) {
                z15 = false;
            }
            com.google.android.gms.common.internal.g.a("filterByAuthorizedAccounts and requestVerifiedPhoneNumber must not both be true; the Verified Phone Number feature only works in sign-ups.", z15);
            this.zba = z12;
            if (z12) {
                com.google.android.gms.common.internal.g.j(str, "serverClientId must be provided if Google ID tokens are requested");
            }
            this.zbb = str;
            this.zbc = str2;
            this.zbd = z13;
            ArrayList arrayList = null;
            if (list != null && !list.isEmpty()) {
                arrayList = new ArrayList(list);
                Collections.sort(arrayList);
            }
            this.zbf = arrayList;
            this.zbe = str3;
            this.zbg = z14;
        }

        @NonNull
        public static a builder() {
            a aVar = new a();
            aVar.f43098a = false;
            aVar.f43099b = null;
            aVar.f43100c = true;
            return aVar;
        }

        public boolean equals(@Nullable Object obj) {
            if (!(obj instanceof GoogleIdTokenRequestOptions)) {
                return false;
            }
            GoogleIdTokenRequestOptions googleIdTokenRequestOptions = (GoogleIdTokenRequestOptions) obj;
            return this.zba == googleIdTokenRequestOptions.zba && com.google.android.gms.common.internal.f.a(this.zbb, googleIdTokenRequestOptions.zbb) && com.google.android.gms.common.internal.f.a(this.zbc, googleIdTokenRequestOptions.zbc) && this.zbd == googleIdTokenRequestOptions.zbd && com.google.android.gms.common.internal.f.a(this.zbe, googleIdTokenRequestOptions.zbe) && com.google.android.gms.common.internal.f.a(this.zbf, googleIdTokenRequestOptions.zbf) && this.zbg == googleIdTokenRequestOptions.zbg;
        }

        public boolean filterByAuthorizedAccounts() {
            return this.zbd;
        }

        @Nullable
        public List<String> getIdTokenDepositionScopes() {
            return this.zbf;
        }

        @Nullable
        public String getLinkedServiceId() {
            return this.zbe;
        }

        @Nullable
        public String getNonce() {
            return this.zbc;
        }

        @Nullable
        public String getServerClientId() {
            return this.zbb;
        }

        public int hashCode() {
            return Arrays.hashCode(new Object[]{Boolean.valueOf(this.zba), this.zbb, this.zbc, Boolean.valueOf(this.zbd), this.zbe, this.zbf, Boolean.valueOf(this.zbg)});
        }

        public boolean isSupported() {
            return this.zba;
        }

        @Deprecated
        public boolean requestVerifiedPhoneNumber() {
            return this.zbg;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(@NonNull Parcel parcel, int i12) {
            int iP = ai1.a.p(parcel, 20293);
            boolean zIsSupported = isSupported();
            ai1.a.r(parcel, 1, 4);
            parcel.writeInt(zIsSupported ? 1 : 0);
            ai1.a.k(parcel, 2, getServerClientId(), false);
            ai1.a.k(parcel, 3, getNonce(), false);
            boolean zFilterByAuthorizedAccounts = filterByAuthorizedAccounts();
            ai1.a.r(parcel, 4, 4);
            parcel.writeInt(zFilterByAuthorizedAccounts ? 1 : 0);
            ai1.a.k(parcel, 5, getLinkedServiceId(), false);
            ai1.a.m(parcel, 6, getIdTokenDepositionScopes());
            boolean zRequestVerifiedPhoneNumber = requestVerifiedPhoneNumber();
            ai1.a.r(parcel, 7, 4);
            parcel.writeInt(zRequestVerifiedPhoneNumber ? 1 : 0);
            ai1.a.q(parcel, iP);
        }
    }

    @SafeParcelable.Class(creator = "PasskeyJsonRequestOptionsCreator")
    @Deprecated
    public static final class PasskeyJsonRequestOptions extends AbstractSafeParcelable {

        @NonNull
        public static final Parcelable.Creator<PasskeyJsonRequestOptions> CREATOR = new j();

        @SafeParcelable.Field(getter = "isSupported", id = 1)
        private final boolean zba;

        @SafeParcelable.Field(getter = "getRequestJson", id = 2)
        private final String zbb;

        public static final class a {
        }

        @SafeParcelable.Constructor
        public PasskeyJsonRequestOptions(@SafeParcelable.Param(id = 1) boolean z12, @SafeParcelable.Param(id = 2) String str) {
            if (z12) {
                com.google.android.gms.common.internal.g.i(str);
            }
            this.zba = z12;
            this.zbb = str;
        }

        @NonNull
        public static a builder() {
            return new a();
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof PasskeyJsonRequestOptions)) {
                return false;
            }
            PasskeyJsonRequestOptions passkeyJsonRequestOptions = (PasskeyJsonRequestOptions) obj;
            return this.zba == passkeyJsonRequestOptions.zba && com.google.android.gms.common.internal.f.a(this.zbb, passkeyJsonRequestOptions.zbb);
        }

        @NonNull
        public String getRequestJson() {
            return this.zbb;
        }

        public int hashCode() {
            return Arrays.hashCode(new Object[]{Boolean.valueOf(this.zba), this.zbb});
        }

        public boolean isSupported() {
            return this.zba;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(@NonNull Parcel parcel, int i12) {
            int iP = ai1.a.p(parcel, 20293);
            boolean zIsSupported = isSupported();
            ai1.a.r(parcel, 1, 4);
            parcel.writeInt(zIsSupported ? 1 : 0);
            ai1.a.k(parcel, 2, getRequestJson(), false);
            ai1.a.q(parcel, iP);
        }
    }

    @SafeParcelable.Class(creator = "PasskeysRequestOptionsCreator")
    @Deprecated
    public static final class PasskeysRequestOptions extends AbstractSafeParcelable {

        @NonNull
        public static final Parcelable.Creator<PasskeysRequestOptions> CREATOR = new k();

        @SafeParcelable.Field(getter = "isSupported", id = 1)
        private final boolean zba;

        @SafeParcelable.Field(getter = "getChallenge", id = 2)
        private final byte[] zbb;

        @SafeParcelable.Field(getter = "getRpId", id = 3)
        private final String zbc;

        public static final class a {
        }

        @SafeParcelable.Constructor
        public PasskeysRequestOptions(@SafeParcelable.Param(id = 1) boolean z12, @SafeParcelable.Param(id = 2) byte[] bArr, @SafeParcelable.Param(id = 3) String str) {
            if (z12) {
                com.google.android.gms.common.internal.g.i(bArr);
                com.google.android.gms.common.internal.g.i(str);
            }
            this.zba = z12;
            this.zbb = bArr;
            this.zbc = str;
        }

        @NonNull
        public static a builder() {
            return new a();
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof PasskeysRequestOptions)) {
                return false;
            }
            PasskeysRequestOptions passkeysRequestOptions = (PasskeysRequestOptions) obj;
            return this.zba == passkeysRequestOptions.zba && Arrays.equals(this.zbb, passkeysRequestOptions.zbb) && Objects.equals(this.zbc, passkeysRequestOptions.zbc);
        }

        @NonNull
        public byte[] getChallenge() {
            return this.zbb;
        }

        @NonNull
        public String getRpId() {
            return this.zbc;
        }

        public int hashCode() {
            return Arrays.hashCode(this.zbb) + (Objects.hash(Boolean.valueOf(this.zba), this.zbc) * 31);
        }

        public boolean isSupported() {
            return this.zba;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(@NonNull Parcel parcel, int i12) {
            int iP = ai1.a.p(parcel, 20293);
            boolean zIsSupported = isSupported();
            ai1.a.r(parcel, 1, 4);
            parcel.writeInt(zIsSupported ? 1 : 0);
            ai1.a.b(parcel, 2, getChallenge(), false);
            ai1.a.k(parcel, 3, getRpId(), false);
            ai1.a.q(parcel, iP);
        }
    }

    @SafeParcelable.Class(creator = "PasswordRequestOptionsCreator")
    @Deprecated
    public static final class PasswordRequestOptions extends AbstractSafeParcelable {

        @NonNull
        public static final Parcelable.Creator<PasswordRequestOptions> CREATOR = new l();

        @SafeParcelable.Field(getter = "isSupported", id = 1)
        private final boolean zba;

        public static final class a {
        }

        @SafeParcelable.Constructor
        public PasswordRequestOptions(@SafeParcelable.Param(id = 1) boolean z12) {
            this.zba = z12;
        }

        @NonNull
        public static a builder() {
            return new a();
        }

        public boolean equals(@Nullable Object obj) {
            return (obj instanceof PasswordRequestOptions) && this.zba == ((PasswordRequestOptions) obj).zba;
        }

        public int hashCode() {
            return Arrays.hashCode(new Object[]{Boolean.valueOf(this.zba)});
        }

        public boolean isSupported() {
            return this.zba;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(@NonNull Parcel parcel, int i12) {
            int iP = ai1.a.p(parcel, 20293);
            boolean zIsSupported = isSupported();
            ai1.a.r(parcel, 1, 4);
            parcel.writeInt(zIsSupported ? 1 : 0);
            ai1.a.q(parcel, iP);
        }
    }

    @Deprecated
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public PasswordRequestOptions f43101a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public GoogleIdTokenRequestOptions f43102b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public PasskeysRequestOptions f43103c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public PasskeyJsonRequestOptions f43104d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f43105e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f43106f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f43107g;
    }

    @SafeParcelable.Constructor
    public BeginSignInRequest(@SafeParcelable.Param(id = 1) PasswordRequestOptions passwordRequestOptions, @SafeParcelable.Param(id = 2) GoogleIdTokenRequestOptions googleIdTokenRequestOptions, @Nullable @SafeParcelable.Param(id = 3) String str, @SafeParcelable.Param(id = 4) boolean z12, @SafeParcelable.Param(id = 5) int i12, @Nullable @SafeParcelable.Param(id = 6) PasskeysRequestOptions passkeysRequestOptions, @Nullable @SafeParcelable.Param(id = 7) PasskeyJsonRequestOptions passkeyJsonRequestOptions, @SafeParcelable.Param(id = 8) boolean z13) {
        com.google.android.gms.common.internal.g.i(passwordRequestOptions);
        this.zba = passwordRequestOptions;
        com.google.android.gms.common.internal.g.i(googleIdTokenRequestOptions);
        this.zbb = googleIdTokenRequestOptions;
        this.zbc = str;
        this.zbd = z12;
        this.zbe = i12;
        if (passkeysRequestOptions == null) {
            PasskeysRequestOptions.builder().getClass();
            passkeysRequestOptions = new PasskeysRequestOptions(false, null, null);
        }
        this.zbf = passkeysRequestOptions;
        if (passkeyJsonRequestOptions == null) {
            PasskeyJsonRequestOptions.builder().getClass();
            passkeyJsonRequestOptions = new PasskeyJsonRequestOptions(false, null);
        }
        this.zbg = passkeyJsonRequestOptions;
        this.zbh = z13;
    }

    @NonNull
    public static a builder() {
        a aVar = new a();
        PasswordRequestOptions.builder().getClass();
        aVar.f43101a = new PasswordRequestOptions(false);
        GoogleIdTokenRequestOptions.a aVarBuilder = GoogleIdTokenRequestOptions.builder();
        aVarBuilder.f43098a = false;
        aVar.f43102b = aVarBuilder.a();
        PasskeysRequestOptions.builder().getClass();
        aVar.f43103c = new PasskeysRequestOptions(false, null, null);
        PasskeyJsonRequestOptions.builder().getClass();
        aVar.f43104d = new PasskeyJsonRequestOptions(false, null);
        return aVar;
    }

    @NonNull
    public static a zba(@NonNull BeginSignInRequest beginSignInRequest) {
        com.google.android.gms.common.internal.g.i(beginSignInRequest);
        a aVarBuilder = builder();
        GoogleIdTokenRequestOptions googleIdTokenRequestOptions = beginSignInRequest.getGoogleIdTokenRequestOptions();
        aVarBuilder.getClass();
        com.google.android.gms.common.internal.g.i(googleIdTokenRequestOptions);
        aVarBuilder.f43102b = googleIdTokenRequestOptions;
        PasswordRequestOptions passwordRequestOptions = beginSignInRequest.getPasswordRequestOptions();
        com.google.android.gms.common.internal.g.i(passwordRequestOptions);
        aVarBuilder.f43101a = passwordRequestOptions;
        PasskeysRequestOptions passkeysRequestOptions = beginSignInRequest.getPasskeysRequestOptions();
        com.google.android.gms.common.internal.g.i(passkeysRequestOptions);
        aVarBuilder.f43103c = passkeysRequestOptions;
        PasskeyJsonRequestOptions passkeyJsonRequestOptions = beginSignInRequest.getPasskeyJsonRequestOptions();
        com.google.android.gms.common.internal.g.i(passkeyJsonRequestOptions);
        aVarBuilder.f43104d = passkeyJsonRequestOptions;
        aVarBuilder.f43105e = beginSignInRequest.zbd;
        aVarBuilder.f43106f = beginSignInRequest.zbe;
        aVarBuilder.f43107g = beginSignInRequest.zbh;
        return aVarBuilder;
    }

    public boolean equals(@Nullable Object obj) {
        if (!(obj instanceof BeginSignInRequest)) {
            return false;
        }
        BeginSignInRequest beginSignInRequest = (BeginSignInRequest) obj;
        return com.google.android.gms.common.internal.f.a(this.zba, beginSignInRequest.zba) && com.google.android.gms.common.internal.f.a(this.zbb, beginSignInRequest.zbb) && com.google.android.gms.common.internal.f.a(this.zbf, beginSignInRequest.zbf) && com.google.android.gms.common.internal.f.a(this.zbg, beginSignInRequest.zbg) && com.google.android.gms.common.internal.f.a(this.zbc, beginSignInRequest.zbc) && this.zbd == beginSignInRequest.zbd && this.zbe == beginSignInRequest.zbe && this.zbh == beginSignInRequest.zbh;
    }

    @NonNull
    public GoogleIdTokenRequestOptions getGoogleIdTokenRequestOptions() {
        return this.zbb;
    }

    @NonNull
    public PasskeyJsonRequestOptions getPasskeyJsonRequestOptions() {
        return this.zbg;
    }

    @NonNull
    public PasskeysRequestOptions getPasskeysRequestOptions() {
        return this.zbf;
    }

    @NonNull
    public PasswordRequestOptions getPasswordRequestOptions() {
        return this.zba;
    }

    public boolean getPreferImmediatelyAvailableCredentials() {
        return this.zbh;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.zba, this.zbb, this.zbf, this.zbg, this.zbc, Boolean.valueOf(this.zbd), Integer.valueOf(this.zbe), Boolean.valueOf(this.zbh)});
    }

    public boolean isAutoSelectEnabled() {
        return this.zbd;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i12) {
        int iP = ai1.a.p(parcel, 20293);
        ai1.a.j(parcel, 1, getPasswordRequestOptions(), i12, false);
        ai1.a.j(parcel, 2, getGoogleIdTokenRequestOptions(), i12, false);
        ai1.a.k(parcel, 3, this.zbc, false);
        boolean zIsAutoSelectEnabled = isAutoSelectEnabled();
        ai1.a.r(parcel, 4, 4);
        parcel.writeInt(zIsAutoSelectEnabled ? 1 : 0);
        int i13 = this.zbe;
        ai1.a.r(parcel, 5, 4);
        parcel.writeInt(i13);
        ai1.a.j(parcel, 6, getPasskeysRequestOptions(), i12, false);
        ai1.a.j(parcel, 7, getPasskeyJsonRequestOptions(), i12, false);
        boolean preferImmediatelyAvailableCredentials = getPreferImmediatelyAvailableCredentials();
        ai1.a.r(parcel, 8, 4);
        parcel.writeInt(preferImmediatelyAvailableCredentials ? 1 : 0);
        ai1.a.q(parcel, iP);
    }
}
