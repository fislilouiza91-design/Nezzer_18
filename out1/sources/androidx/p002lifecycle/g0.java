package androidx.p002lifecycle;

import ax1.b;
import kotlin.coroutines.h;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.i;
import kotlinx.coroutines.internal.u;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.s1;
import kotlinx.coroutines.z;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class g0 extends z {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @JvmField
    @NotNull
    public final k f2909c = new k();

    public final void j0(@NotNull h hVar, @NotNull Runnable runnable) {
        i.f(hVar, "context");
        i.f(runnable, "block");
        k kVar = this.f2909c;
        kVar.getClass();
        b bVar = q0.a;
        s1 s1VarM0 = u.a.m0();
        if (!s1VarM0.l0(hVar)) {
            if (!(kVar.f2927b || !kVar.f2926a)) {
                if (!kVar.f2929d.offer(runnable)) {
                    throw new IllegalStateException("cannot enqueue any more runnables");
                }
                kVar.a();
                return;
            }
        }
        s1VarM0.j0(hVar, new j(kVar, runnable, 0));
    }

    public final boolean l0(@NotNull h hVar) {
        i.f(hVar, "context");
        b bVar = q0.a;
        if (u.a.m0().l0(hVar)) {
            return true;
        }
        k kVar = this.f2909c;
        return !(kVar.f2927b || !kVar.f2926a);
    }
}
