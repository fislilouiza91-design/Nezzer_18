package com.google.android.play.core.splitinstall;

import android.content.Context;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.play.core.splitinstall.internal.x0;
import com.google.android.play.core.splitinstall.internal.z0;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class l0 extends x0 {

    @Nullable
    public static l0 j;
    public final Handler g;
    public final zzo h;
    public final LinkedHashSet i;

    @VisibleForTesting
    public l0(Context context, zzo zzoVar) {
        super(new z0("SplitInstallListenerRegistry"), new IntentFilter("com.google.android.play.core.splitinstall.receiver.SplitInstallUpdateIntentService"), context);
        this.g = new Handler(Looper.getMainLooper());
        this.i = new LinkedHashSet();
        this.h = zzoVar;
    }

    public static synchronized l0 d(Context context) {
        try {
            if (j == null) {
                j = new l0(context, zzo.INSTANCE);
            }
        } catch (Throwable th) {
            throw th;
        }
        return j;
    }

    public final synchronized void e(f fVar) {
        try {
            Iterator it = new LinkedHashSet(this.i).iterator();
            while (it.hasNext()) {
                ((e) it.next()).a(fVar);
            }
            b(fVar);
        } catch (Throwable th) {
            throw th;
        }
    }
}
