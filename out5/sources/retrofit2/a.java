package retrofit2;

import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import javax.annotation.Nullable;
import okhttp3.c0;
import okhttp3.e0;
import okhttp3.f0;
import retrofit2.http.Streaming;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class a extends h.a {
    public boolean a;

    /* JADX INFO: renamed from: retrofit2.a$a, reason: collision with other inner class name */
    public static final class C0147a implements h<e0, e0> {
        public static final C0147a a = new C0147a();

        @Override // retrofit2.h
        public final e0 a(e0 e0Var) throws IOException {
            e0 e0Var2 = e0Var;
            try {
                gz1.g gVar = new gz1.g();
                e0Var2.n().V(gVar);
                okhttp3.v vVarI = e0Var2.i();
                long jH = e0Var2.h();
                e0.b.getClass();
                return new f0(gVar, vVarI, jH);
            } finally {
                e0Var2.close();
            }
        }
    }

    public static final class b implements h<c0, c0> {
        public static final b a = new b();

        @Override // retrofit2.h
        public final c0 a(c0 c0Var) throws IOException {
            return c0Var;
        }
    }

    public static final class c implements h<e0, e0> {
        public static final c a = new c();

        @Override // retrofit2.h
        public final e0 a(e0 e0Var) throws IOException {
            return e0Var;
        }
    }

    public static final class d implements h<Object, String> {
        public static final d a = new d();

        @Override // retrofit2.h
        public final String a(Object obj) throws IOException {
            return obj.toString();
        }
    }

    public static final class e implements h<e0, kotlin.l> {
        public static final e a = new e();

        @Override // retrofit2.h
        public final kotlin.l a(e0 e0Var) throws IOException {
            e0Var.close();
            return kotlin.l.a;
        }
    }

    public static final class f implements h<e0, Void> {
        public static final f a = new f();

        @Override // retrofit2.h
        public final Void a(e0 e0Var) throws IOException {
            e0Var.close();
            return null;
        }
    }

    @Override // retrofit2.h.a
    @Nullable
    public final h a(Type type) {
        if (c0.class.isAssignableFrom(b0.e(type))) {
            return b.a;
        }
        return null;
    }

    @Override // retrofit2.h.a
    @Nullable
    public final h<e0, ?> b(Type type, Annotation[] annotationArr, Retrofit retrofit) {
        if (type == e0.class) {
            return b0.h(annotationArr, Streaming.class) ? c.a : C0147a.a;
        }
        if (type == Void.class) {
            return f.a;
        }
        if (!this.a || type != kotlin.l.class) {
            return null;
        }
        try {
            return e.a;
        } catch (NoClassDefFoundError unused) {
            this.a = false;
            return null;
        }
    }
}
