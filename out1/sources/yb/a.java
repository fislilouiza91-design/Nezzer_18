package yb;

import com.alibaba.arch.e;
import d61.d;
import d61.f;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a extends e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static a f17289c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C0234a f17290d = new C0234a();

    /* JADX INFO: renamed from: yb.a$a, reason: collision with other inner class name */
    public static final class C0234a {
        @NotNull
        public final a a() {
            a aVar;
            a aVar2 = a.f17289c;
            if (aVar2 != null) {
                return aVar2;
            }
            synchronized (this) {
                aVar = a.f17289c;
                if (aVar == null) {
                    d dVarB = d61.e.b();
                    i.b(dVarB, "PriorityThreadPoolFactory.getDefaultThreadPool()");
                    b bVar = new b(dVarB, d.a.c);
                    d dVarB2 = d61.e.b();
                    i.b(dVarB2, "PriorityThreadPoolFactory.getDefaultThreadPool()");
                    aVar = new a(bVar, new b(dVarB2, d.a.d), new e.a());
                    a.f17289c = aVar;
                }
            }
            return aVar;
        }
    }

    public static final class b implements Executor {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final d f17291a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final d.a f17292b;

        /* JADX INFO: renamed from: yb.a$b$a, reason: collision with other inner class name */
        public static final class C0235a<T> implements f.a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ Runnable f17293a;

            public C0235a(Runnable runnable) {
                this.f17293a = runnable;
            }

            public final Object run(f.b bVar) {
                Runnable runnable = this.f17293a;
                if (runnable == null) {
                    return null;
                }
                runnable.run();
                return null;
            }
        }

        public b(@NotNull d dVar, @NotNull d.a aVar) {
            this.f17291a = dVar;
            this.f17292b = aVar;
        }

        @Override // java.util.concurrent.Executor
        public final void execute(@Nullable Runnable runnable) {
            this.f17291a.f(new C0235a(runnable), this.f17292b);
        }
    }
}
