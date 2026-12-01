package kotlinx.coroutines.internal;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.Volatile;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class r<E> {

    @NotNull
    public static final AtomicReferenceFieldUpdater a = AtomicReferenceFieldUpdater.newUpdater(r.class, Object.class, "_cur");

    @Volatile
    @Nullable
    private volatile Object _cur = new s(8, false);

    public final boolean a(@NotNull Runnable runnable) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = a;
            s sVar = (s) atomicReferenceFieldUpdater.get(this);
            int iA = sVar.a(runnable);
            if (iA == 0) {
                return true;
            }
            if (iA == 1) {
                s<E> sVarC = sVar.c();
                while (!atomicReferenceFieldUpdater.compareAndSet(this, sVar, sVarC) && atomicReferenceFieldUpdater.get(this) == sVar) {
                }
            } else if (iA == 2) {
                return false;
            }
        }
    }

    public final void b() {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = a;
            s sVar = (s) atomicReferenceFieldUpdater.get(this);
            if (sVar.b()) {
                return;
            }
            s<E> sVarC = sVar.c();
            while (!atomicReferenceFieldUpdater.compareAndSet(this, sVar, sVarC) && atomicReferenceFieldUpdater.get(this) == sVar) {
            }
        }
    }

    public final int c() {
        s sVar = (s) a.get(this);
        sVar.getClass();
        long j = s.f.get(sVar);
        return 1073741823 & (((int) ((j & 1152921503533105152L) >> 30)) - ((int) (1073741823 & j)));
    }

    @Nullable
    public final E d() {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = a;
            s sVar = (s) atomicReferenceFieldUpdater.get(this);
            E e = (E) sVar.d();
            if (e != s.g) {
                return e;
            }
            s<E> sVarC = sVar.c();
            while (!atomicReferenceFieldUpdater.compareAndSet(this, sVar, sVarC) && atomicReferenceFieldUpdater.get(this) == sVar) {
            }
        }
    }
}
