package com.google.android.gms.internal.auth;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b4 implements a4 {
    public static final l0 a;

    static {
        o0 o0Var = new o0(i0.a(), true, true);
        a = o0Var.b("Aang__create_auth_exception_with_pending_intent", false);
        o0Var.b("Aang__enable_add_account_restrictions", false);
        o0Var.b("Aang__log_missing_gaia_id_event", true);
        o0Var.b("Aang__log_obfuscated_gaiaid_status", true);
        o0Var.b("Aang__switch_clear_token_to_aang", false);
    }

    @Override // com.google.android.gms.internal.auth.a4
    public final boolean zza() {
        return ((Boolean) a.b()).booleanValue();
    }
}
