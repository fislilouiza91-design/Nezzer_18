package androidx.p002lifecycle;

import androidx.annotation.RestrictTo;
import androidx.annotation.WorkerThread;
import androidx.paging.h;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmOverloads;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public abstract class f<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Executor f2900a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final a f2901b = new a(this);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final AtomicBoolean f2902c = new AtomicBoolean(true);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final AtomicBoolean f2903d = new AtomicBoolean(false);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @JvmField
    @NotNull
    public final d f2904e = new d(this, 0);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @JvmField
    @NotNull
    public final e f2905f = new e(this, 0);

    public static final class a extends LiveData<T> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public final /* synthetic */ f<T> f2906l;

        public a(f<T> fVar) {
            this.f2906l = fVar;
        }

        @Override // androidx.p002lifecycle.LiveData
        public final void h() {
            f<T> fVar = this.f2906l;
            fVar.f2900a.execute(fVar.f2904e);
        }
    }

    @JvmOverloads
    public f(@NotNull Executor executor) {
        this.f2900a = executor;
    }

    @WorkerThread
    public abstract h a();
}
