package com.google.android.gms.auth.api.signin.internal;

import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.internal.h0;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class i extends com.google.android.gms.common.api.internal.d {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(h0 h0Var) {
        super(h0Var);
        com.google.android.gms.common.api.a<GoogleSignInOptions> aVar = yh1.a.f74257a;
        com.google.android.gms.common.internal.g.j(h0Var, "GoogleApiClient must not be null");
        com.google.android.gms.common.internal.g.j(aVar, "Api must not be null");
    }
}
