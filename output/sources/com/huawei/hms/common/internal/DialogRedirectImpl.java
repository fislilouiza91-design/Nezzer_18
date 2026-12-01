package com.huawei.hms.common.internal;

import android.app.Activity;
import android.content.Intent;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class DialogRedirectImpl extends DialogRedirect {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Activity f46991a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f46992b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Intent f46993c;

    public DialogRedirectImpl(Intent intent, Activity activity, int i12) {
        this.f46993c = intent;
        this.f46991a = activity;
        this.f46992b = i12;
    }

    @Override // com.huawei.hms.common.internal.DialogRedirect
    public final void redirect() {
        Intent intent = this.f46993c;
        if (intent != null) {
            this.f46991a.startActivityForResult(intent, this.f46992b);
        }
    }
}
