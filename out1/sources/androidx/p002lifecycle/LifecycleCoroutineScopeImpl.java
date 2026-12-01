package androidx.p002lifecycle;

import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.coroutines.h;
import kotlin.jvm.internal.i;
import kotlinx.coroutines.l1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Landroidx/lifecycle/LifecycleCoroutineScopeImpl;", "Landroidx/lifecycle/t;", "Landroidx/lifecycle/v;", "lifecycle-common"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class LifecycleCoroutineScopeImpl extends t implements v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Lifecycle f2827a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final h f2828b;

    public LifecycleCoroutineScopeImpl(@NotNull Lifecycle lifecycle, @NotNull h hVar) {
        i.f(hVar, "coroutineContext");
        this.f2827a = lifecycle;
        this.f2828b = hVar;
        if (lifecycle.b() == Lifecycle.State.DESTROYED) {
            l1.b(hVar, (CancellationException) null);
        }
    }

    @Override // androidx.p002lifecycle.t
    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final Lifecycle getF2827a() {
        return this.f2827a;
    }

    @Override // androidx.p002lifecycle.v
    public final void r(@NotNull x xVar, @NotNull Lifecycle.Event event) {
        Lifecycle lifecycle = this.f2827a;
        if (lifecycle.b().compareTo(Lifecycle.State.DESTROYED) <= 0) {
            lifecycle.c(this);
            l1.b(this.f2828b, (CancellationException) null);
        }
    }

    @NotNull
    /* JADX INFO: renamed from: z, reason: from getter */
    public final h getF2828b() {
        return this.f2828b;
    }
}
