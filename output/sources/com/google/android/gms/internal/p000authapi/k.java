package com.google.android.gms.internal.p000authapi;

import com.google.android.gms.common.Feature;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Feature f43591a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Feature f43592b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Feature f43593c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Feature f43594d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Feature[] f43595e;

    static {
        Feature feature = new Feature("auth_api_credentials_begin_sign_in", 9L);
        Feature feature2 = new Feature("auth_api_credentials_sign_out", 2L);
        f43591a = feature2;
        Feature feature3 = new Feature("auth_api_credentials_authorize", 1L);
        Feature feature4 = new Feature("auth_api_credentials_revoke_access", 1L);
        Feature feature5 = new Feature("auth_api_credentials_save_password", 4L);
        f43592b = feature5;
        Feature feature6 = new Feature("auth_api_credentials_get_sign_in_intent", 6L);
        f43593c = feature6;
        Feature feature7 = new Feature("auth_api_credentials_save_account_linking_token", 3L);
        Feature feature8 = new Feature("auth_api_credentials_get_phone_number_hint_intent", 3L);
        f43594d = feature8;
        f43595e = new Feature[]{feature, feature2, feature3, feature4, feature5, feature6, feature7, feature8, new Feature("auth_api_credentials_verify_with_google", 1L), new Feature("auth_api_credentials_credential_provider", 1L)};
    }
}
