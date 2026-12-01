package com.google.android.gms.auth.api.identity;

import android.accounts.Account;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@SafeParcelable.Class(creator = "AuthorizationRequestCreator")
public class AuthorizationRequest extends AbstractSafeParcelable implements ReflectedParcelable {

    @NonNull
    public static final Parcelable.Creator<AuthorizationRequest> CREATOR = new b();

    @SafeParcelable.Field(getter = "getRequestedScopes", id = 1)
    private final List zba;

    @Nullable
    @SafeParcelable.Field(getter = "getServerClientId", id = 2)
    private final String zbb;

    @SafeParcelable.Field(getter = "isOfflineAccessRequested", id = 3)
    private final boolean zbc;

    @SafeParcelable.Field(getter = "isIdTokenRequested", id = 4)
    private final boolean zbd;

    @Nullable
    @SafeParcelable.Field(getter = "getAccount", id = 5)
    private final Account zbe;

    @Nullable
    @SafeParcelable.Field(getter = "getHostedDomain", id = 6)
    private final String zbf;

    @Nullable
    @SafeParcelable.Field(getter = "getSessionId", id = 7)
    private final String zbg;

    @SafeParcelable.Field(getter = "isForceCodeForRefreshToken", id = 8)
    private final boolean zbh;

    @Nullable
    @SafeParcelable.Field(getter = "getResourceParameters", id = 9)
    private final Bundle zbi;

    @SafeParcelable.Field(defaultValue = "false", getter = "getOptOutIncludingGrantedScopes", id = 10)
    private final boolean zbj;

    public enum ResourceParameter {
        ACCOUNT_SELECTION_TOKEN("account_selection_token"),
        ACCOUNT_SELECTION_STATE("account_selection_state");

        final String zba;

        ResourceParameter(String str) {
            this.zba = str;
        }
    }

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public List f43095a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        public String f43096b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        public Bundle f43097c;
    }

    @SafeParcelable.Constructor
    public AuthorizationRequest(@SafeParcelable.Param(id = 1) List list, @Nullable @SafeParcelable.Param(id = 2) String str, @SafeParcelable.Param(id = 3) boolean z12, @SafeParcelable.Param(id = 4) boolean z13, @Nullable @SafeParcelable.Param(id = 5) Account account, @Nullable @SafeParcelable.Param(id = 6) String str2, @Nullable @SafeParcelable.Param(id = 7) String str3, @SafeParcelable.Param(id = 8) boolean z14, @Nullable @SafeParcelable.Param(id = 9) Bundle bundle, @SafeParcelable.Param(id = 10) boolean z15) {
        boolean z16 = false;
        if (list != null && !list.isEmpty()) {
            z16 = true;
        }
        com.google.android.gms.common.internal.g.a("requestedScopes cannot be null or empty", z16);
        this.zba = list;
        this.zbb = str;
        this.zbc = z12;
        this.zbd = z13;
        this.zbe = account;
        this.zbf = str2;
        this.zbg = str3;
        this.zbh = z14;
        this.zbi = bundle;
        this.zbj = z15;
    }

    @NonNull
    public static a builder() {
        return new a();
    }

    @NonNull
    public static a zba(@NonNull AuthorizationRequest authorizationRequest) {
        ResourceParameter resourceParameter;
        com.google.android.gms.common.internal.g.i(authorizationRequest);
        a aVarBuilder = builder();
        List<Scope> requestedScopes = authorizationRequest.getRequestedScopes();
        aVarBuilder.getClass();
        com.google.android.gms.common.internal.g.a("requestedScopes cannot be null or empty", (requestedScopes == null || requestedScopes.isEmpty()) ? false : true);
        aVarBuilder.f43095a = requestedScopes;
        Bundle resourceParameters = authorizationRequest.getResourceParameters();
        if (resourceParameters != null) {
            for (String str : resourceParameters.keySet()) {
                String string = resourceParameters.getString(str);
                ResourceParameter[] resourceParameterArrValues = ResourceParameter.values();
                int length = resourceParameterArrValues.length;
                int i12 = 0;
                while (true) {
                    if (i12 >= length) {
                        resourceParameter = null;
                        break;
                    }
                    resourceParameter = resourceParameterArrValues[i12];
                    if (resourceParameter.zba.equals(str)) {
                        break;
                    }
                    i12++;
                }
                if (string != null && resourceParameter != null) {
                    if (aVarBuilder.f43097c == null) {
                        aVarBuilder.f43097c = new Bundle();
                    }
                    aVarBuilder.f43097c.putString(resourceParameter.zba, string);
                }
            }
        }
        authorizationRequest.isForceCodeForRefreshToken();
        String hostedDomain = authorizationRequest.getHostedDomain();
        authorizationRequest.getAccount();
        String serverClientId = authorizationRequest.getServerClientId();
        if (hostedDomain != null) {
            com.google.android.gms.common.internal.g.e(hostedDomain);
        }
        if (authorizationRequest.zbd && serverClientId != null) {
            String str2 = aVarBuilder.f43096b;
            com.google.android.gms.common.internal.g.a("two different server client ids provided", str2 == null || str2.equals(serverClientId));
            aVarBuilder.f43096b = serverClientId;
        }
        if (authorizationRequest.isOfflineAccessRequested() && serverClientId != null) {
            String str3 = aVarBuilder.f43096b;
            com.google.android.gms.common.internal.g.a("two different server client ids provided", str3 == null || str3.equals(serverClientId));
            aVarBuilder.f43096b = serverClientId;
        }
        return aVarBuilder;
    }

    public boolean equals(@Nullable Object obj) {
        if (!(obj instanceof AuthorizationRequest)) {
            return false;
        }
        AuthorizationRequest authorizationRequest = (AuthorizationRequest) obj;
        if (this.zba.size() == authorizationRequest.zba.size() && this.zba.containsAll(authorizationRequest.zba)) {
            Bundle bundle = authorizationRequest.zbi;
            Bundle bundle2 = this.zbi;
            if (bundle2 == null) {
                if (bundle == null) {
                    bundle = null;
                }
                return false;
            }
            if (bundle2 == null || bundle != null) {
                if (bundle2 != null) {
                    if (bundle2.size() != bundle.size()) {
                        return false;
                    }
                    for (String str : this.zbi.keySet()) {
                        if (!com.google.android.gms.common.internal.f.a(this.zbi.getString(str), bundle.getString(str))) {
                            return false;
                        }
                    }
                }
                if (this.zbc == authorizationRequest.zbc && this.zbh == authorizationRequest.zbh && this.zbd == authorizationRequest.zbd && this.zbj == authorizationRequest.zbj && com.google.android.gms.common.internal.f.a(this.zbb, authorizationRequest.zbb) && com.google.android.gms.common.internal.f.a(this.zbe, authorizationRequest.zbe) && com.google.android.gms.common.internal.f.a(this.zbf, authorizationRequest.zbf) && com.google.android.gms.common.internal.f.a(this.zbg, authorizationRequest.zbg)) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    @Nullable
    public Account getAccount() {
        return this.zbe;
    }

    @Nullable
    public String getHostedDomain() {
        return this.zbf;
    }

    public boolean getOptOutIncludingGrantedScopes() {
        return this.zbj;
    }

    @NonNull
    public List<Scope> getRequestedScopes() {
        return this.zba;
    }

    @Nullable
    public String getResourceParameter(@NonNull ResourceParameter resourceParameter) {
        Bundle bundle = this.zbi;
        if (bundle == null) {
            return null;
        }
        return bundle.getString(resourceParameter.zba);
    }

    @Nullable
    public Bundle getResourceParameters() {
        return this.zbi;
    }

    @Nullable
    public String getServerClientId() {
        return this.zbb;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.zba, this.zbb, Boolean.valueOf(this.zbc), Boolean.valueOf(this.zbh), Boolean.valueOf(this.zbd), this.zbe, this.zbf, this.zbg, this.zbi, Boolean.valueOf(this.zbj)});
    }

    public boolean isForceCodeForRefreshToken() {
        return this.zbh;
    }

    public boolean isOfflineAccessRequested() {
        return this.zbc;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i12) {
        int iP = ai1.a.p(parcel, 20293);
        ai1.a.o(parcel, 1, getRequestedScopes(), false);
        ai1.a.k(parcel, 2, getServerClientId(), false);
        boolean zIsOfflineAccessRequested = isOfflineAccessRequested();
        ai1.a.r(parcel, 3, 4);
        parcel.writeInt(zIsOfflineAccessRequested ? 1 : 0);
        boolean z12 = this.zbd;
        ai1.a.r(parcel, 4, 4);
        parcel.writeInt(z12 ? 1 : 0);
        ai1.a.j(parcel, 5, getAccount(), i12, false);
        ai1.a.k(parcel, 6, getHostedDomain(), false);
        ai1.a.k(parcel, 7, this.zbg, false);
        boolean zIsForceCodeForRefreshToken = isForceCodeForRefreshToken();
        ai1.a.r(parcel, 8, 4);
        parcel.writeInt(zIsForceCodeForRefreshToken ? 1 : 0);
        ai1.a.a(parcel, 9, getResourceParameters(), false);
        boolean optOutIncludingGrantedScopes = getOptOutIncludingGrantedScopes();
        ai1.a.r(parcel, 10, 4);
        parcel.writeInt(optOutIncludingGrantedScopes ? 1 : 0);
        ai1.a.q(parcel, iP);
    }
}
