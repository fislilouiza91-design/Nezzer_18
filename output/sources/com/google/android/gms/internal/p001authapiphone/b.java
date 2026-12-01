package com.google.android.gms.internal.p001authapiphone;

import com.google.android.gms.common.Feature;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Feature f43573a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Feature[] f43574b;

    static {
        Feature feature = new Feature("sms_code_autofill", 2L);
        Feature feature2 = new Feature("sms_code_browser", 2L);
        Feature feature3 = new Feature("sms_retrieve", 1L);
        f43573a = feature3;
        f43574b = new Feature[]{feature, feature2, feature3, new Feature("user_consent", 3L)};
    }
}
