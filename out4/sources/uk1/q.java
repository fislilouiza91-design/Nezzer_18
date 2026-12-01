package uk1;

import android.content.Context;
import com.google.android.gms.common.annotation.KeepForSdk;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@KeepForSdk
public final class q {
    public static q c;
    public Boolean a;
    public Boolean b;

    @KeepForSdk
    public static synchronized q a() {
        try {
            if (c == null) {
                q qVar = new q();
                qVar.a = null;
                qVar.b = null;
                c = qVar;
            }
        } catch (Throwable th) {
            throw th;
        }
        return c;
    }

    public final boolean b(Context context) {
        if (this.b == null) {
            this.b = Boolean.valueOf(context.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") == 0);
        }
        this.a.booleanValue();
        return this.b.booleanValue();
    }

    public final boolean c(Context context) {
        if (this.a == null) {
            this.a = Boolean.valueOf(context.checkCallingOrSelfPermission("android.permission.WAKE_LOCK") == 0);
        }
        this.a.booleanValue();
        return this.a.booleanValue();
    }
}
