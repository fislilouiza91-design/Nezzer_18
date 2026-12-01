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

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Nullable
    public static l0 f46328j;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Handler f46329g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final zzo f46330h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final LinkedHashSet f46331i;

    @VisibleForTesting
    public l0(Context context, zzo zzoVar) {
        super(new z0("SplitInstallListenerRegistry"), new IntentFilter("com.google.android.play.core.splitinstall.receiver.SplitInstallUpdateIntentService"), context);
        this.f46329g = new Handler(Looper.getMainLooper());
        this.f46331i = new LinkedHashSet();
        this.f46330h = zzoVar;
    }

    public static synchronized l0 d(Context context) {
        try {
            if (f46328j == null) {
                f46328j = new l0(context, zzo.INSTANCE);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f46328j;
    }

    public final synchronized void e(f fVar) {
        try {
            Iterator it = new LinkedHashSet(this.f46331i).iterator();
            while (it.hasNext()) {
                ((e) it.next()).a(fVar);
            }
            b(fVar);
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
