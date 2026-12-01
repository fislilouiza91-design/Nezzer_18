package com.google.android.gms.internal.auth;

import android.net.Uri;
import androidx.annotation.GuardedBy;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @GuardedBy("PhenotypeConstants.class")
    public static final androidx.collection.a f43655a = new androidx.collection.a();

    /* JADX WARN: Multi-variable type inference failed */
    public static synchronized Uri a() {
        androidx.collection.a aVar = f43655a;
        Uri uri = (Uri) aVar.get("com.google.android.gms.auth_account");
        if (uri != null) {
            return uri;
        }
        Uri uri2 = Uri.parse("content://com.google.android.gms.phenotype/".concat(String.valueOf(Uri.encode("com.google.android.gms.auth_account"))));
        aVar.put("com.google.android.gms.auth_account", uri2);
        return uri2;
    }
}
