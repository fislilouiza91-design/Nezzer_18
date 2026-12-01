package androidx.p002lifecycle;

import androidx.p003savedstate.b;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/lifecycle/SavedStateHandleController;", "Landroidx/lifecycle/v;", "lifecycle-viewmodel-savedstate_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSavedStateHandleController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SavedStateHandleController.kt\nandroidx/lifecycle/SavedStateHandleController\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,41:1\n1#2:42\n*E\n"})
public final class SavedStateHandleController implements v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f2861a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final o0 f2862b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f2863c;

    public SavedStateHandleController(@NotNull String str, @NotNull o0 o0Var) {
        this.f2861a = str;
        this.f2862b = o0Var;
    }

    public final void a(@NotNull Lifecycle lifecycle, @NotNull b bVar) {
        i.f(bVar, "registry");
        i.f(lifecycle, "lifecycle");
        if (this.f2863c) {
            throw new IllegalStateException("Already attached to lifecycleOwner");
        }
        this.f2863c = true;
        lifecycle.a(this);
        bVar.c(this.f2861a, this.f2862b.f2937e);
    }

    @Override // androidx.p002lifecycle.v
    public final void r(@NotNull x xVar, @NotNull Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            this.f2863c = false;
            xVar.getLifecycle().c(this);
        }
    }
}
