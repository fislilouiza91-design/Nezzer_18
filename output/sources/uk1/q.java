package uk1;

import android.content.Context;
import com.google.android.gms.common.annotation.KeepForSdk;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@KeepForSdk
public final class q {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static q f70744c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Boolean f70745a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Boolean f70746b;

    @KeepForSdk
    public static synchronized q a() {
        try {
            if (f70744c == null) {
                q qVar = new q();
                qVar.f70745a = null;
                qVar.f70746b = null;
                f70744c = qVar;
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f70744c;
    }

    public final boolean b(Context context) {
        if (this.f70746b == null) {
            this.f70746b = Boolean.valueOf(context.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") == 0);
        }
        this.f70745a.booleanValue();
        return this.f70746b.booleanValue();
    }

    public final boolean c(Context context) {
        if (this.f70745a == null) {
            this.f70745a = Boolean.valueOf(context.checkCallingOrSelfPermission("android.permission.WAKE_LOCK") == 0);
        }
        this.f70745a.booleanValue();
        return this.f70745a.booleanValue();
    }
}
