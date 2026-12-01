package com.facebook.result;

import android.content.ComponentName;
import android.os.RemoteException;
import androidx.browser.customtabs.CustomTabsSession;
import androidx.browser.customtabs.c;
import androidx.browser.customtabs.e;
import com.facebook.AuthenticationTokenClaims;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b extends e {

    @Nullable
    public static e.a b;

    @Nullable
    public static CustomTabsSession c;

    @NotNull
    public static final ReentrantLock d = new ReentrantLock();

    public final void a(@NotNull ComponentName componentName, @NotNull e.a aVar) {
        e.a aVar2;
        i.f(componentName, AuthenticationTokenClaims.JSON_KEY_NAME);
        try {
            ((c) aVar).a.warmup(0L);
        } catch (RemoteException unused) {
        }
        b = aVar;
        ReentrantLock reentrantLock = d;
        reentrantLock.lock();
        if (c == null && (aVar2 = b) != null) {
            c = aVar2.b();
        }
        reentrantLock.unlock();
    }

    public final void onServiceDisconnected(@NotNull ComponentName componentName) {
        i.f(componentName, "componentName");
    }
}
