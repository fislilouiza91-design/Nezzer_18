package wu1;

import android.os.Handler;
import android.os.Looper;
import ar1.e;
import java.util.concurrent.Callable;
import uu1.r;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final r f72510a = e.a(new CallableC1046a());

    /* JADX INFO: renamed from: wu1.a$a, reason: collision with other inner class name */
    public static class CallableC1046a implements Callable<r> {
        @Override // java.util.concurrent.Callable
        public final r call() throws Exception {
            return b.f72511a;
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final wu1.b f72511a = new wu1.b(new Handler(Looper.getMainLooper()));
    }
}
