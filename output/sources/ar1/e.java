package ar1;

import io.reactivex.internal.util.ExceptionHelper;
import java.util.concurrent.Callable;
import uu1.r;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f5137a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f5138b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static boolean f5139c = false;

    public static r a(Callable callable) {
        try {
            r rVar = (r) callable.call();
            if (rVar != null) {
                return rVar;
            }
            throw new NullPointerException("Scheduler Callable returned null");
        } catch (Throwable th2) {
            throw ExceptionHelper.d(th2);
        }
    }

    public static void b(r rVar) {
        if (rVar == null) {
            throw new NullPointerException("scheduler == null");
        }
    }

    public static int c(int i12) {
        int[] iArr = {1, 2, 3, 4, 5, 6};
        for (int i13 = 0; i13 < 6; i13++) {
            int i14 = iArr[i13];
            int i15 = i14 - 1;
            if (i14 == 0) {
                throw null;
            }
            if (i15 == i12) {
                return i14;
            }
        }
        return 1;
    }
}
