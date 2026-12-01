package androidx.emoji2.text;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import android.os.Handler;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.annotation.WorkerThread;
import androidx.core.os.z;
import com.aliexpress.module.cart.c4.C4CartChoiceBarView;
import java.nio.MappedByteBuffer;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class k extends EmojiCompat.c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f2348d = new a();

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static class a {
    }

    public static class b implements EmojiCompat.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NonNull
        public final Context f2349a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NonNull
        public final t1.f f2350b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NonNull
        public final a f2351c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @NonNull
        public final Object f2352d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @Nullable
        @GuardedBy("mLock")
        public Handler f2353e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @Nullable
        @GuardedBy("mLock")
        public ThreadPoolExecutor f2354f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @Nullable
        @GuardedBy("mLock")
        public ThreadPoolExecutor f2355g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        @Nullable
        @GuardedBy("mLock")
        public EmojiCompat.g f2356h;

        public b(@NonNull Context context, @NonNull t1.f fVar) {
            a aVar = k.f2348d;
            this.f2352d = new Object();
            androidx.core.util.g.d(context, "Context cannot be null");
            this.f2349a = context.getApplicationContext();
            this.f2350b = fVar;
            this.f2351c = aVar;
        }

        @Override // androidx.emoji2.text.EmojiCompat.f
        @RequiresApi(19)
        public final void a(@NonNull EmojiCompat.g gVar) {
            synchronized (this.f2352d) {
                this.f2356h = gVar;
            }
            c();
        }

        public final void b() {
            synchronized (this.f2352d) {
                try {
                    this.f2356h = null;
                    Handler handler = this.f2353e;
                    if (handler != null) {
                        handler.removeCallbacks(null);
                    }
                    this.f2353e = null;
                    ThreadPoolExecutor threadPoolExecutor = this.f2355g;
                    if (threadPoolExecutor != null) {
                        threadPoolExecutor.shutdown();
                    }
                    this.f2354f = null;
                    this.f2355g = null;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @RequiresApi(19)
        public final void c() {
            synchronized (this.f2352d) {
                try {
                    if (this.f2356h == null) {
                        return;
                    }
                    if (this.f2354f == null) {
                        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new androidx.emoji2.text.a("emojiCompat"));
                        threadPoolExecutor.allowCoreThreadTimeOut(true);
                        this.f2355g = threadPoolExecutor;
                        this.f2354f = threadPoolExecutor;
                    }
                    final int i10 = 0;
                    this.f2354f.execute(new Runnable() { // from class: androidx.emoji2.text.l
                        @Override // java.lang.Runnable
                        public final void run() {
                            switch (i10) {
                                case 0:
                                    k.b bVar = (k.b) this;
                                    synchronized (bVar.f2352d) {
                                        try {
                                            if (bVar.f2356h == null) {
                                                return;
                                            }
                                            try {
                                                t1.m mVarD = bVar.d();
                                                int i11 = mVarD.f15968e;
                                                if (i11 == 2) {
                                                    synchronized (bVar.f2352d) {
                                                    }
                                                }
                                                if (i11 != 0) {
                                                    throw new RuntimeException("fetchFonts result is not OK. (" + i11 + ")");
                                                }
                                                try {
                                                    int i12 = z.f1863a;
                                                    z.a.a("EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface");
                                                    k.a aVar = bVar.f2351c;
                                                    Context context = bVar.f2349a;
                                                    aVar.getClass();
                                                    Typeface typefaceB = o1.e.f14922a.b(context, new t1.m[]{mVarD}, 0);
                                                    MappedByteBuffer mappedByteBufferE = o1.l.e(bVar.f2349a, mVarD.f15964a);
                                                    if (mappedByteBufferE == null || typefaceB == null) {
                                                        throw new RuntimeException("Unable to open file.");
                                                    }
                                                    try {
                                                        z.a.a("EmojiCompat.MetadataRepo.create");
                                                        n nVar = new n(typefaceB, m.a(mappedByteBufferE));
                                                        z.a.b();
                                                        z.a.b();
                                                        synchronized (bVar.f2352d) {
                                                            try {
                                                                EmojiCompat.g gVar = bVar.f2356h;
                                                                if (gVar != null) {
                                                                    gVar.b(nVar);
                                                                }
                                                            } catch (Throwable th2) {
                                                                throw th2;
                                                            }
                                                            break;
                                                        }
                                                        bVar.b();
                                                        return;
                                                    } catch (Throwable th3) {
                                                        int i13 = z.f1863a;
                                                        z.a.b();
                                                        throw th3;
                                                    }
                                                } catch (Throwable th4) {
                                                    int i14 = z.f1863a;
                                                    z.a.b();
                                                    throw th4;
                                                }
                                                break;
                                            } catch (Throwable th5) {
                                                synchronized (bVar.f2352d) {
                                                    try {
                                                        EmojiCompat.g gVar2 = bVar.f2356h;
                                                        if (gVar2 != null) {
                                                            gVar2.a(th5);
                                                        }
                                                        bVar.b();
                                                        return;
                                                    } catch (Throwable th6) {
                                                        throw th6;
                                                    }
                                                }
                                            }
                                        } catch (Throwable th7) {
                                            throw th7;
                                        }
                                    }
                                case 1:
                                    com.aliexpress.android.aesearch.common.ahe.widget.player.b.e((com.aliexpress.android.aesearch.common.ahe.widget.player.b) this);
                                    return;
                                default:
                                    C4CartChoiceBarView.g((C4CartChoiceBarView) this);
                                    return;
                            }
                        }
                    });
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @WorkerThread
        public final t1.m d() {
            try {
                a aVar = this.f2351c;
                Context context = this.f2349a;
                t1.f fVar = this.f2350b;
                aVar.getClass();
                t1.l lVarA = t1.e.a(context, fVar);
                int i10 = lVarA.f15962a;
                if (i10 != 0) {
                    throw new RuntimeException(androidx.core.os.l.c(i10, "fetchFonts failed (", ")"));
                }
                t1.m[] mVarArr = lVarA.f15963b;
                if (mVarArr == null || mVarArr.length == 0) {
                    throw new RuntimeException("fetchFonts failed (empty result)");
                }
                return mVarArr[0];
            } catch (PackageManager.NameNotFoundException e10) {
                throw new RuntimeException("provider not found", e10);
            }
        }
    }
}
