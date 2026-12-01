package com.google.android.gms.internal.auth;

import android.os.Parcelable;
import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a extends com.google.android.gms.common.api.d {
    public static final com.google.android.gms.common.api.a k = new com.google.android.gms.common.api.a("GoogleAuthService.API", new i4(), new com.google.android.gms.common.api.a.g());
    public static final bi1.a l = new bi1.a("Auth", "GoogleAuthServiceClient");

    public static void c(Status status, Parcelable parcelable, xi1.h hVar) {
        if (com.google.android.gms.common.api.internal.p.b(status, parcelable, hVar)) {
            return;
        }
        l.a("The task is already complete.", new Object[0]);
    }
}
