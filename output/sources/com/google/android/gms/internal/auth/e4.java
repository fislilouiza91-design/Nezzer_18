package com.google.android.gms.internal.auth;

import android.util.Base64;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class e4 implements d4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final n0 f43631a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final l0 f43632b;

    static {
        o0 o0Var = new o0(i0.a(), true, true);
        new m0(o0Var, "getTokenRefactor__account_data_service_sample_percentage", Double.valueOf(0.0d));
        o0Var.b("getTokenRefactor__account_data_service_tokenAPI_usable", true);
        o0Var.a(20L, "getTokenRefactor__account_manager_timeout_seconds");
        o0Var.a(0L, "getTokenRefactor__android_id_shift");
        try {
            f43631a = new n0(o0Var, "getTokenRefactor__blocked_packages", y3.i(Base64.decode("ChNjb20uYW5kcm9pZC52ZW5kaW5nCiBjb20uZ29vZ2xlLmFuZHJvaWQuYXBwcy5tZWV0aW5ncwohY29tLmdvb2dsZS5hbmRyb2lkLmFwcHMubWVzc2FnaW5n", 3)));
            o0Var.b("getTokenRefactor__chimera_get_token_evolved", true);
            o0Var.a(20L, "getTokenRefactor__clear_token_timeout_seconds");
            o0Var.a(20L, "getTokenRefactor__default_task_timeout_seconds");
            o0Var.b("getTokenRefactor__gaul_accounts_api_evolved", false);
            f43632b = o0Var.b("getTokenRefactor__gaul_token_api_evolved", false);
            o0Var.a(120L, "getTokenRefactor__get_token_timeout_seconds");
            o0Var.b("getTokenRefactor__gms_account_authenticator_evolved", true);
            new m0(o0Var, "getTokenRefactor__gms_account_authenticator_sample_percentage", Double.valueOf(0.0d));
        } catch (Exception e12) {
            throw new AssertionError(e12);
        }
    }

    @Override // com.google.android.gms.internal.auth.d4
    public final y3 zza() {
        return (y3) f43631a.b();
    }

    @Override // com.google.android.gms.internal.auth.d4
    public final boolean zzc() {
        return ((Boolean) f43632b.b()).booleanValue();
    }
}
