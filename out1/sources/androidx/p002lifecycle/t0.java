package androidx.p002lifecycle;

import android.os.Handler;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class t0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final z f2958a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Handler f2959b = new Handler();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public a f2960c;

    public static final class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final z f2961a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public final Lifecycle.Event f2962b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f2963c;

        public a(@NotNull z zVar, @NotNull Lifecycle.Event event) {
            i.f(zVar, "registry");
            i.f(event, "event");
            this.f2961a = zVar;
            this.f2962b = event;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.f2963c) {
                return;
            }
            this.f2961a.f(this.f2962b);
            this.f2963c = true;
        }
    }

    public t0(@NotNull LifecycleService lifecycleService) {
        this.f2958a = new z(lifecycleService);
    }

    public final void a(Lifecycle.Event event) {
        a aVar = this.f2960c;
        if (aVar != null) {
            aVar.run();
        }
        a aVar2 = new a(this.f2958a, event);
        this.f2960c = aVar2;
        this.f2959b.postAtFrontOfQueue(aVar2);
    }
}
