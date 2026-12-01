package com.google.android.play.core.appupdate;

import android.app.PendingIntent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.play.core.install.model.AppUpdateType;
import com.google.android.play.core.install.model.InstallStatus;
import com.google.android.play.core.install.model.UpdateAvailability;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final String f46153a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f46154b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @UpdateAvailability
    public final int f46155c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @InstallStatus
    public final int f46156d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f46157e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public final PendingIntent f46158f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public final PendingIntent f46159g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f46160h = false;

    public a(@NonNull String str, int i12, @UpdateAvailability int i13, @InstallStatus int i14, int i15, long j12, long j13, @Nullable PendingIntent pendingIntent, @Nullable PendingIntent pendingIntent2, @Nullable PendingIntent pendingIntent3, @Nullable PendingIntent pendingIntent4, HashMap map) {
        this.f46153a = str;
        this.f46154b = i12;
        this.f46155c = i13;
        this.f46156d = i14;
        this.f46157e = i15;
        this.f46158f = pendingIntent;
        this.f46159g = pendingIntent2;
    }

    public final boolean a(@AppUpdateType int i12) {
        byte b12 = (byte) (((byte) 1) | 2);
        if (b12 == 3) {
            return b(new q(i12)) != null;
        }
        StringBuilder sb2 = new StringBuilder();
        if ((b12 & 1) == 0) {
            sb2.append(" appUpdateType");
        }
        if ((b12 & 2) == 0) {
            sb2.append(" allowAssetPackDeletion");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb2.toString()));
    }

    @Nullable
    public final PendingIntent b(q qVar) {
        PendingIntent pendingIntent;
        int i12 = qVar.f46188a;
        if (i12 == 0) {
            PendingIntent pendingIntent2 = this.f46159g;
            if (pendingIntent2 != null) {
                return pendingIntent2;
            }
            return null;
        }
        if (i12 != 1 || (pendingIntent = this.f46158f) == null) {
            return null;
        }
        return pendingIntent;
    }
}
