package com.google.android.gms.measurement.internal;

import android.app.Service;
import android.content.Context;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@VisibleForTesting
public final class n9 {
    public final Context a;

    @VisibleForTesting
    public n9(Service service) {
        com.google.android.gms.common.internal.g.i(service);
        Context applicationContext = service.getApplicationContext();
        com.google.android.gms.common.internal.g.i(applicationContext);
        this.a = applicationContext;
    }
}
