package defpackage;

import androidx.p002lifecycle.C0250e0;
import androidx.p002lifecycle.f0;
import androidx.p002lifecycle.x;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@SourceDebugExtension({"SMAP\nSingleLiveEvent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SingleLiveEvent.kt\nSingleLiveEvent\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,39:1\n1#2:40\n*E\n"})
public final class e<T> extends C0250e0<T> {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @Nullable
    public f0<T> f12964l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @NotNull
    public final AtomicBoolean f12965m = new AtomicBoolean(false);

    @Override // androidx.p002lifecycle.LiveData
    public final void f(@NotNull x xVar, @NotNull final f0<? super T> f0Var) {
        i.f(xVar, "owner");
        i.f(f0Var, "observer");
        f0<T> f0Var2 = this.f12964l;
        if (f0Var2 != null) {
            k(f0Var2);
        }
        f0<T> f0Var3 = new f0() { // from class: c
            @Override // androidx.p002lifecycle.f0
            public final void onChanged(Object obj) {
                e eVar = this.f4570a;
                i.f(eVar, "this$0");
                f0 f0Var4 = f0Var;
                i.f(f0Var4, "$observer");
                if (eVar.f12965m.compareAndSet(true, false)) {
                    f0Var4.onChanged(obj);
                }
            }
        };
        this.f12964l = f0Var3;
        super.f(xVar, f0Var3);
    }

    @Override // androidx.p002lifecycle.LiveData
    public final void g(@NotNull final f0<? super T> f0Var) {
        i.f(f0Var, "observer");
        f0<T> f0Var2 = this.f12964l;
        if (f0Var2 != null) {
            k(f0Var2);
        }
        f0<T> f0Var3 = new f0() { // from class: d
            @Override // androidx.p002lifecycle.f0
            public final void onChanged(Object obj) {
                e eVar = this.f12678a;
                i.f(eVar, "this$0");
                f0 f0Var4 = f0Var;
                i.f(f0Var4, "$observer");
                if (eVar.f12965m.compareAndSet(true, false)) {
                    f0Var4.onChanged(obj);
                }
            }
        };
        this.f12964l = f0Var3;
        super.g(f0Var3);
    }

    @Override // androidx.p002lifecycle.LiveData
    public final void m(@Nullable T t7) {
        this.f12965m.set(true);
        super.m(t7);
    }
}
