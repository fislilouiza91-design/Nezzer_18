package androidx.emoji2.text;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.core.os.z;
import androidx.p002lifecycle.Lifecycle;
import androidx.p002lifecycle.ProcessLifecycleInitializer;
import androidx.p002lifecycle.x;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class EmojiCompatInitializer implements q2.b<Boolean> {
    private static final long STARTUP_THREAD_CREATION_DELAY_MS = 500;
    private static final String S_INITIALIZER_THREAD_NAME = "EmojiCompatInitializer";

    @RequiresApi(19)
    public static class a extends EmojiCompat.c {
    }

    @RequiresApi(19)
    public static class b implements EmojiCompat.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Context f2318a;

        public b(Context context) {
            this.f2318a = context.getApplicationContext();
        }

        @Override // androidx.emoji2.text.EmojiCompat.f
        public final void a(@NonNull final EmojiCompat.g gVar) {
            final ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new androidx.emoji2.text.a(EmojiCompatInitializer.S_INITIALIZER_THREAD_NAME));
            threadPoolExecutor.allowCoreThreadTimeOut(true);
            threadPoolExecutor.execute(new Runnable() { // from class: androidx.emoji2.text.g
                @Override // java.lang.Runnable
                public final void run() {
                    EmojiCompatInitializer.b bVar = this.f2332a;
                    EmojiCompat.g gVar2 = gVar;
                    ThreadPoolExecutor threadPoolExecutor2 = threadPoolExecutor;
                    bVar.getClass();
                    try {
                        k kVarA = d.a(bVar.f2318a);
                        if (kVarA == null) {
                            throw new RuntimeException("EmojiCompat font provider not available on this device.");
                        }
                        k.b bVar2 = (k.b) kVarA.f2310a;
                        synchronized (bVar2.f2352d) {
                            bVar2.f2354f = threadPoolExecutor2;
                        }
                        kVarA.f2310a.a(new h(gVar2, threadPoolExecutor2));
                    } catch (Throwable th2) {
                        gVar2.a(th2);
                        threadPoolExecutor2.shutdown();
                    }
                }
            });
        }
    }

    public static class c implements Runnable {
        @Override // java.lang.Runnable
        public final void run() {
            try {
                int i10 = z.f1863a;
                z.a.a("EmojiCompat.EmojiCompatInitializer.run");
                if (EmojiCompat.f2298j != null) {
                    EmojiCompat.a().c();
                }
            } finally {
                int i11 = z.f1863a;
                z.a.b();
            }
        }
    }

    @RequiresApi(19)
    public void delayUntilFirstResume(@NonNull Context context) {
        Object objB;
        q2.a aVarC = q2.a.c(context);
        aVarC.getClass();
        synchronized (q2.a.f15390e) {
            try {
                objB = aVarC.f15391a.get(ProcessLifecycleInitializer.class);
                if (objB == null) {
                    objB = aVarC.b(ProcessLifecycleInitializer.class, new HashSet());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        final Lifecycle lifecycle = ((x) objB).getLifecycle();
        lifecycle.a(new androidx.p002lifecycle.i() { // from class: androidx.emoji2.text.EmojiCompatInitializer.1
            @Override // androidx.p002lifecycle.i
            public final /* synthetic */ void onCreate(x xVar) {
            }

            @Override // androidx.p002lifecycle.i
            public final /* synthetic */ void onDestroy(x xVar) {
            }

            @Override // androidx.p002lifecycle.i
            public final /* synthetic */ void onPause(x xVar) {
            }

            @Override // androidx.p002lifecycle.i
            public final void onResume(@NonNull x xVar) {
                EmojiCompatInitializer.this.loadEmojiCompatAfterDelay();
                lifecycle.c(this);
            }

            @Override // androidx.p002lifecycle.i
            public final /* synthetic */ void onStart(x xVar) {
            }

            @Override // androidx.p002lifecycle.i
            public final /* synthetic */ void onStop(x xVar) {
            }
        });
    }

    @Override // q2.b
    @NonNull
    public List<Class<? extends q2.b<?>>> dependencies() {
        return Collections.singletonList(ProcessLifecycleInitializer.class);
    }

    @RequiresApi(19)
    public void loadEmojiCompatAfterDelay() {
        (Build.VERSION.SDK_INT >= 28 ? androidx.emoji2.text.c.a(Looper.getMainLooper()) : new Handler(Looper.getMainLooper())).postDelayed(new c(), STARTUP_THREAD_CREATION_DELAY_MS);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // q2.b
    @NonNull
    public Boolean create(@NonNull Context context) {
        a aVar = new a(new b(context));
        aVar.f2311b = 1;
        if (EmojiCompat.f2298j == null) {
            synchronized (EmojiCompat.f2297i) {
                try {
                    if (EmojiCompat.f2298j == null) {
                        EmojiCompat.f2298j = new EmojiCompat(aVar);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        delayUntilFirstResume(context);
        return Boolean.TRUE;
    }
}
