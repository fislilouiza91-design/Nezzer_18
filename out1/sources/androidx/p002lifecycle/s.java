package androidx.p002lifecycle;

import androidx.annotation.MainThread;
import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kotlinx.coroutines.i1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@MainThread
@SourceDebugExtension({"SMAP\nLifecycleController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LifecycleController.kt\nandroidx/lifecycle/LifecycleController\n*L\n1#1,70:1\n57#1,3:71\n57#1,3:74\n*S KotlinDebug\n*F\n+ 1 LifecycleController.kt\nandroidx/lifecycle/LifecycleController\n*L\n49#1:71,3\n36#1:74,3\n*E\n"})
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Lifecycle f2952a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Lifecycle.State f2953b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final k f2954c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final r f2955d;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [androidx.lifecycle.r, androidx.lifecycle.w] */
    public s(@NotNull Lifecycle lifecycle, @NotNull Lifecycle.State state, @NotNull k kVar, @NotNull final i1 i1Var) {
        i.f(lifecycle, "lifecycle");
        i.f(state, "minState");
        i.f(kVar, "dispatchQueue");
        this.f2952a = lifecycle;
        this.f2953b = state;
        this.f2954c = kVar;
        ?? r6 = new v() { // from class: androidx.lifecycle.r
            @Override // androidx.p002lifecycle.v
            public final void r(x xVar, Lifecycle.Event event) {
                s sVar = this.f2950a;
                i.f(sVar, "this$0");
                i1 i1Var2 = i1Var;
                if (xVar.getLifecycle().b() == Lifecycle.State.DESTROYED) {
                    i1Var2.f((CancellationException) null);
                    sVar.a();
                    return;
                }
                int iCompareTo = xVar.getLifecycle().b().compareTo(sVar.f2953b);
                k kVar2 = sVar.f2954c;
                if (iCompareTo < 0) {
                    kVar2.f2926a = true;
                } else if (kVar2.f2926a) {
                    if (kVar2.f2927b) {
                        throw new IllegalStateException("Cannot resume a finished dispatcher");
                    }
                    kVar2.f2926a = false;
                    kVar2.a();
                }
            }
        };
        this.f2955d = r6;
        if (lifecycle.b() != Lifecycle.State.DESTROYED) {
            lifecycle.a(r6);
        } else {
            i1Var.f((CancellationException) null);
            a();
        }
    }

    @MainThread
    public final void a() {
        this.f2952a.c(this.f2955d);
        k kVar = this.f2954c;
        kVar.f2927b = true;
        kVar.a();
    }
}
