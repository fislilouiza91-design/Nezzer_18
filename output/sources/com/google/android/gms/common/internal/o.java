package com.google.android.gms.common.internal;

import android.app.Activity;
import android.content.Intent;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class o extends q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Intent f43466a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Activity f43467b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f43468c;

    public o(Intent intent, Activity activity, int i12) {
        this.f43466a = intent;
        this.f43467b = activity;
        this.f43468c = i12;
    }

    @Override // com.google.android.gms.common.internal.q
    public final void a() {
        Intent intent = this.f43466a;
        if (intent != null) {
            this.f43467b.startActivityForResult(intent, this.f43468c);
        }
    }
}
