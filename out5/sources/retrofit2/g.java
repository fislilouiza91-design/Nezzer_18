package retrofit2;

import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.concurrent.CompletableFuture;
import javax.annotation.Nullable;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@IgnoreJRERequirement
public final class g extends retrofit2.c.a {
    public static final g a = new g();

    @IgnoreJRERequirement
    public static final class a<R> implements retrofit2.c<R, CompletableFuture<R>> {
        public final Type a;

        /* JADX INFO: renamed from: retrofit2.g$a$a, reason: collision with other inner class name */
        @IgnoreJRERequirement
        public class C0148a implements d<R> {
            public final b a;

            public C0148a(b bVar) {
                this.a = bVar;
            }

            @Override // retrofit2.d
            public final void a(retrofit2.b<R> bVar, Throwable th) {
                this.a.completeExceptionally(th);
            }

            @Override // retrofit2.d
            public final void b(retrofit2.b<R> bVar, z<R> zVar) {
                boolean zH = zVar.a.h();
                b bVar2 = this.a;
                if (zH) {
                    androidx.work.impl.background.systemjob.k.b(bVar2, zVar.b);
                } else {
                    androidx.work.impl.background.systemjob.l.b(bVar2, new HttpException(zVar));
                }
            }
        }

        public a(Type type) {
            this.a = type;
        }

        @Override // retrofit2.c
        public final Type a() {
            return this.a;
        }

        @Override // retrofit2.c
        public final Object b(q qVar) {
            b bVar = new b(qVar);
            qVar.s(new C0148a(bVar));
            return bVar;
        }
    }

    @IgnoreJRERequirement
    public static final class b<T> extends CompletableFuture<T> {
        public final q a;

        public b(q qVar) {
            this.a = qVar;
        }

        @Override // java.util.concurrent.CompletableFuture, java.util.concurrent.Future
        public final boolean cancel(boolean z) {
            if (z) {
                this.a.cancel();
            }
            return super.cancel(z);
        }
    }

    @IgnoreJRERequirement
    public static final class c<R> implements retrofit2.c<R, CompletableFuture<z<R>>> {
        public final Type a;

        @IgnoreJRERequirement
        public class a implements d<R> {
            public final b a;

            public a(b bVar) {
                this.a = bVar;
            }

            @Override // retrofit2.d
            public final void a(retrofit2.b<R> bVar, Throwable th) {
                this.a.completeExceptionally(th);
            }

            @Override // retrofit2.d
            public final void b(retrofit2.b<R> bVar, z<R> zVar) {
                androidx.work.impl.background.systemjob.m.a(this.a, zVar);
            }
        }

        public c(Type type) {
            this.a = type;
        }

        @Override // retrofit2.c
        public final Type a() {
            return this.a;
        }

        @Override // retrofit2.c
        public final Object b(q qVar) {
            b bVar = new b(qVar);
            qVar.s(new a(bVar));
            return bVar;
        }
    }

    @Override // retrofit2.c.a
    @Nullable
    public final retrofit2.c a(Type type, Annotation[] annotationArr) {
        if (b0.e(type) != e.a()) {
            return null;
        }
        if (!(type instanceof ParameterizedType)) {
            throw new IllegalStateException("CompletableFuture return type must be parameterized as CompletableFuture<Foo> or CompletableFuture<? extends Foo>");
        }
        Type typeD = b0.d(0, (ParameterizedType) type);
        if (b0.e(typeD) != z.class) {
            return new a(typeD);
        }
        if (typeD instanceof ParameterizedType) {
            return new c(b0.d(0, (ParameterizedType) typeD));
        }
        throw new IllegalStateException("Response must be parameterized as Response<Foo> or Response<? extends Foo>");
    }
}
