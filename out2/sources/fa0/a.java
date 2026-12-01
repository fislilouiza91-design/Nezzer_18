package fa0;

import android.os.Handler;
import android.os.Looper;
import d61.d;
import d61.f;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {

    @NotNull
    public static final C0114a c = new C0114a();

    @Nullable
    public static a d;

    @NotNull
    public final c a;

    @NotNull
    public final b b;

    /* JADX INFO: renamed from: fa0.a$a, reason: collision with other inner class name */
    public static final class C0114a {
    }

    public static final class b implements Executor {

        @NotNull
        public final Handler a = new Handler(Looper.getMainLooper());

        @Override // java.util.concurrent.Executor
        public final void execute(@NotNull Runnable runnable) {
            i.f(runnable, "command");
            this.a.post(runnable);
        }
    }

    public static final class c implements Executor {

        @NotNull
        public final d a;

        @NotNull
        public final d.a b;

        /* JADX INFO: renamed from: fa0.a$c$a, reason: collision with other inner class name */
        public static final class C0115a<T> implements f.a {
            public final /* synthetic */ Runnable a;

            public C0115a(Runnable runnable) {
                this.a = runnable;
            }

            public final Object run(f.b bVar) {
                Runnable runnable = this.a;
                if (runnable == null) {
                    return null;
                }
                runnable.run();
                return null;
            }
        }

        public c(@NotNull d dVar, @NotNull d.a aVar) {
            this.a = dVar;
            this.b = aVar;
        }

        @Override // java.util.concurrent.Executor
        public final void execute(@Nullable Runnable runnable) {
            this.a.f(new C0115a(runnable), this.b);
        }
    }

    public a(c cVar, c cVar2, b bVar) {
        this.a = cVar;
        this.b = bVar;
    }
}
