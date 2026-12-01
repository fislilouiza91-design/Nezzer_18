package retrofit2;

import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.concurrent.Executor;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class l extends c.a {

    @Nullable
    public final Executor a;

    public static final class a<T> implements b<T> {
        public final Executor a;
        public final b<T> b;

        /* JADX INFO: renamed from: retrofit2.l$a$a, reason: collision with other inner class name */
        public class C0149a implements d<T> {
            public final /* synthetic */ d a;

            public C0149a(d dVar) {
                this.a = dVar;
            }

            @Override // retrofit2.d
            public final void a(b<T> bVar, final Throwable th) {
                Executor executor = a.this.a;
                final d dVar = this.a;
                executor.execute(new Runnable() { // from class: retrofit2.k
                    @Override // java.lang.Runnable
                    public final void run() {
                        dVar.a(l.a.this, th);
                    }
                });
            }

            @Override // retrofit2.d
            public final void b(b<T> bVar, final z<T> zVar) {
                Executor executor = a.this.a;
                final d dVar = this.a;
                executor.execute(new Runnable() { // from class: retrofit2.j
                    @Override // java.lang.Runnable
                    public final void run() {
                        l.a aVar = l.a.this;
                        boolean zIsCanceled = aVar.b.isCanceled();
                        d dVar2 = dVar;
                        if (zIsCanceled) {
                            dVar2.a(aVar, new IOException("Canceled"));
                        } else {
                            dVar2.b(aVar, zVar);
                        }
                    }
                });
            }
        }

        public a(Executor executor, b<T> bVar) {
            this.a = executor;
            this.b = bVar;
        }

        @Override // retrofit2.b
        public final void cancel() {
            this.b.cancel();
        }

        @Override // retrofit2.b
        public final z<T> execute() throws IOException {
            return this.b.execute();
        }

        @Override // retrofit2.b
        public final okhttp3.y h() {
            return this.b.h();
        }

        @Override // retrofit2.b
        public final boolean isCanceled() {
            return this.b.isCanceled();
        }

        @Override // retrofit2.b
        public final void s(d<T> dVar) {
            this.b.s(new C0149a(dVar));
        }

        @Override // retrofit2.b
        public final b<T> clone() {
            return new a(this.a, this.b.clone());
        }
    }

    public l(@Nullable Executor executor) {
        this.a = executor;
    }

    @Override // retrofit2.c.a
    @Nullable
    public final c a(Type type, Annotation[] annotationArr) {
        if (b0.e(type) != b.class) {
            return null;
        }
        if (type instanceof ParameterizedType) {
            return new i(b0.d(0, (ParameterizedType) type), b0.h(annotationArr, SkipCallbackExecutor.class) ? null : this.a);
        }
        throw new IllegalArgumentException("Call return type must be parameterized as Call<Foo> or Call<? extends Foo>");
    }
}
