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

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final C0531a f52733c = new C0531a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public static a f52734d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final c f52735a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final b f52736b;

    /* JADX INFO: renamed from: fa0.a$a, reason: collision with other inner class name */
    public static final class C0531a {
    }

    public static final class b implements Executor {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final Handler f52737a = new Handler(Looper.getMainLooper());

        @Override // java.util.concurrent.Executor
        public final void execute(@NotNull Runnable command) {
            i.f(command, "command");
            this.f52737a.post(command);
        }
    }

    public static final class c implements Executor {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final d f52738a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public final d.a f52739b;

        /* JADX INFO: renamed from: fa0.a$c$a, reason: collision with other inner class name */
        public static final class C0532a<T> implements f.a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ Runnable f52740a;

            public C0532a(Runnable runnable) {
                this.f52740a = runnable;
            }

            @Override // d61.f.a
            public final Object run(f.b bVar) {
                Runnable runnable = this.f52740a;
                if (runnable == null) {
                    return null;
                }
                runnable.run();
                return null;
            }
        }

        public c(@NotNull d dVar, @NotNull d.a aVar) {
            this.f52738a = dVar;
            this.f52739b = aVar;
        }

        @Override // java.util.concurrent.Executor
        public final void execute(@Nullable Runnable runnable) {
            this.f52738a.f(new C0532a(runnable), this.f52739b);
        }
    }

    public a(c cVar, c cVar2, b bVar) {
        this.f52735a = cVar;
        this.f52736b = bVar;
    }
}
