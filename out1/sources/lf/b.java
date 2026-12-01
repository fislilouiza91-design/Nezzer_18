package lf;

import aj1.j;
import com.alibaba.aliexpress.featuremanager.p;
import com.alibaba.aliexpresshd.home.splash.pojo.SplashScreen;
import com.aliexpress.app.AEApp;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final b f14604a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final AtomicReference<a> f14605b = new AtomicReference<>(null);

    public static boolean b() {
        if (!dh0.a.a()) {
            return true;
        }
        p.a aVar = p.f7672n;
        AEApp aEApp = com.aidc.immortal.a.f6247a;
        i.e(aEApp, "getContext()");
        return aVar.a(aEApp).l("push", "push");
    }

    @Nullable
    public final a a() {
        Object obj;
        AtomicReference<a> atomicReference = f14605b;
        a aVar = atomicReference.get();
        if (aVar != null) {
            return aVar;
        }
        if (!b()) {
            return null;
        }
        synchronized (this) {
            try {
                if (atomicReference.get() == null) {
                    try {
                        Object objNewInstance = Class.forName("com.alibaba.aliexpress.feature.push.AEPushWrapperServiceImpl").getConstructor(new Class[0]).newInstance(new Object[0]);
                        if (objNewInstance == null) {
                            throw new NullPointerException("null cannot be cast to non-null type com.alibaba.aliexpress.remote.push.AEPushWrapperService");
                        }
                        obj = Result.constructor-impl((a) objNewInstance);
                        a aVar2 = Result.isSuccess-impl(obj) ? (a) obj : null;
                        Throwable th2 = Result.exceptionOrNull-impl(obj);
                        if (th2 != null) {
                            th2.printStackTrace();
                            HashMap map = new HashMap();
                            map.put("isAab", dh0.a.a() ? "1" : SplashScreen.track.spmD);
                            j.g("AEPushWrapperService_load_failed", map);
                        }
                        if (aVar2 != null) {
                            AtomicReference<a> atomicReference2 = f14605b;
                            while (!atomicReference2.compareAndSet(null, aVar2) && atomicReference2.get() == null) {
                            }
                        }
                    } catch (Throwable th3) {
                        obj = Result.constructor-impl(g.a(th3));
                    }
                }
                l lVar = l.a;
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return f14605b.get();
    }
}
