package com.google.android.gms.wallet;

import com.google.android.gms.common.Feature;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class p {
    public static final Feature a;
    public static final Feature[] b;

    static {
        Feature feature = new Feature("wallet", 1L);
        Feature feature2 = new Feature("wallet_biometric_auth_keys", 1L);
        Feature feature3 = new Feature("wallet_payment_dynamic_update", 2L);
        a = feature3;
        b = new Feature[]{feature, feature2, feature3};
    }
}
