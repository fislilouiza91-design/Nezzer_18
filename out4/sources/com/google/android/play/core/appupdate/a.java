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

    @NonNull
    public final String a;
    public final int b;

    @UpdateAvailability
    public final int c;

    @InstallStatus
    public final int d;
    public final int e;

    @Nullable
    public final PendingIntent f;

    @Nullable
    public final PendingIntent g;
    public boolean h = false;

    public a(@NonNull String str, int i, @UpdateAvailability int i2, @InstallStatus int i3, int i4, long j, long j2, @Nullable PendingIntent pendingIntent, @Nullable PendingIntent pendingIntent2, @Nullable PendingIntent pendingIntent3, @Nullable PendingIntent pendingIntent4, HashMap map) {
        this.a = str;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = i4;
        this.f = pendingIntent;
        this.g = pendingIntent2;
    }

    public final boolean a(@AppUpdateType int i) {
        byte b = (byte) (((byte) 1) | 2);
        if (b == 3) {
            return b(new q(i)) != null;
        }
        StringBuilder sb = new StringBuilder();
        if ((b & 1) == 0) {
            sb.append(" appUpdateType");
        }
        if ((b & 2) == 0) {
            sb.append(" allowAssetPackDeletion");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }

    @Nullable
    public final PendingIntent b(q qVar) {
        PendingIntent pendingIntent;
        int i = qVar.a;
        if (i == 0) {
            PendingIntent pendingIntent2 = this.g;
            if (pendingIntent2 != null) {
                return pendingIntent2;
            }
            return null;
        }
        if (i != 1 || (pendingIntent = this.f) == null) {
            return null;
        }
        return pendingIntent;
    }
}
