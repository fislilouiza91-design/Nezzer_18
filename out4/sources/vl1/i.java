package vl1;

import android.os.Looper;
import com.google.android.gms.measurement.internal.m6;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class i {
    public static <TResult> TResult a(f<TResult> fVar) throws ExecutionException, InterruptedException {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            throw new IllegalStateException("await must not be called on the UI thread");
        }
        if (fVar.c()) {
            if (fVar.d()) {
                return fVar.b();
            }
            throw new ExecutionException(fVar.a());
        }
        wl1.h.a aVar = new wl1.h.a();
        wl1.g gVar = (wl1.g) fVar;
        h hVar = h.c;
        gVar.e(new wl1.f(hVar.b, aVar));
        gVar.e(new wl1.e(hVar.b, aVar));
        aVar.a.await();
        if (fVar.d()) {
            return fVar.b();
        }
        throw new ExecutionException(fVar.a());
    }

    public static wl1.g b(Callable callable) {
        ThreadPoolExecutor threadPoolExecutor = h.c.a;
        g gVar = new g();
        try {
            threadPoolExecutor.execute(new m6(gVar, callable, 2));
        } catch (Exception e) {
            gVar.a(e);
        }
        return gVar.a;
    }
}
