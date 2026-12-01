package cv1;

import io.reactivex.annotations.NonNull;
import java.util.concurrent.Callable;
import uu1.r;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class a {

    @NonNull
    public static final r a;

    @NonNull
    public static final r b;

    @NonNull
    public static final r c;

    /* JADX INFO: renamed from: cv1.a$a, reason: collision with other inner class name */
    public static final class C0064a {
        public static final io.reactivex.internal.schedulers.a a = new io.reactivex.internal.schedulers.a();
    }

    public static final class b implements Callable<r> {
        @Override // java.util.concurrent.Callable
        public final r call() throws Exception {
            return C0064a.a;
        }
    }

    public static final class c implements Callable<r> {
        @Override // java.util.concurrent.Callable
        public final r call() throws Exception {
            return d.a;
        }
    }

    public static final class d {
        public static final io.reactivex.internal.schedulers.c a = new io.reactivex.internal.schedulers.c();
    }

    public static final class e {
        public static final io.reactivex.internal.schedulers.d a = new io.reactivex.internal.schedulers.d();
    }

    public static final class f implements Callable<r> {
        @Override // java.util.concurrent.Callable
        public final r call() throws Exception {
            return e.a;
        }
    }

    public static final class g {
        public static final io.reactivex.internal.schedulers.g a = new io.reactivex.internal.schedulers.g();
    }

    public static final class h implements Callable<r> {
        @Override // java.util.concurrent.Callable
        public final r call() throws Exception {
            return g.a;
        }
    }

    static {
        bv1.a.a(new h());
        a = bv1.a.a(new b());
        b = bv1.a.a(new c());
        int i = io.reactivex.internal.schedulers.h.b;
        c = bv1.a.a(new f());
    }
}
