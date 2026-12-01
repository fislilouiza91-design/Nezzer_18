package kotlinx.coroutines;

import com.taobao.tao.util.OssImageUrlStrategy;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.ExperimentalStdlibApi;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class z extends kotlin.coroutines.a implements kotlin.coroutines.f {

    @NotNull
    public static final a b = new a(kotlin.coroutines.f.a.a, new kv1.l<kotlin.coroutines.h.a, z>() { // from class: kotlinx.coroutines.CoroutineDispatcher$Key$1
        @Override // kv1.l
        @Nullable
        public final z invoke(@NotNull kotlin.coroutines.h.a aVar) {
            if (aVar instanceof z) {
                return (z) aVar;
            }
            return null;
        }
    });

    @ExperimentalStdlibApi
    public static final class a extends kotlin.coroutines.b<kotlin.coroutines.f, z> {
    }

    public z() {
        super(kotlin.coroutines.f.a.a);
    }

    @Override // kotlin.coroutines.f
    @NotNull
    public final kotlinx.coroutines.internal.j C(@NotNull ContinuationImpl continuationImpl) {
        return new kotlinx.coroutines.internal.j(this, continuationImpl);
    }

    /* JADX WARN: Type inference failed for: r3v3, types: [kotlin.jvm.internal.Lambda, kv1.l] */
    @Override // kotlin.coroutines.a, kotlin.coroutines.h
    @Nullable
    public final <E extends kotlin.coroutines.h.a> E get(@NotNull kotlin.coroutines.h.b<E> key) {
        E e;
        kotlin.jvm.internal.i.f(key, "key");
        if (!(key instanceof kotlin.coroutines.b)) {
            if (kotlin.coroutines.f.a.a == key) {
                return this;
            }
            return null;
        }
        kotlin.coroutines.b bVar = (kotlin.coroutines.b) key;
        kotlin.coroutines.h.b<?> bVar2 = this.a;
        if ((bVar2 == bVar || bVar.b == bVar2) && (e = (E) bVar.a.invoke(this)) != null) {
            return e;
        }
        return null;
    }

    @Override // kotlin.coroutines.f
    public final void h(@NotNull kotlin.coroutines.e<?> eVar) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        kotlin.jvm.internal.i.d(eVar, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
        kotlinx.coroutines.internal.j jVar = (kotlinx.coroutines.internal.j) eVar;
        do {
            atomicReferenceFieldUpdater = kotlinx.coroutines.internal.j.h;
        } while (atomicReferenceFieldUpdater.get(jVar) == kotlinx.coroutines.internal.k.b);
        Object obj = atomicReferenceFieldUpdater.get(jVar);
        j jVar2 = obj instanceof j ? (j) obj : null;
        if (jVar2 != null) {
            jVar2.n();
        }
    }

    public abstract void j0(@NotNull kotlin.coroutines.h hVar, @NotNull Runnable runnable);

    @InternalCoroutinesApi
    public void k0(@NotNull kotlin.coroutines.h hVar, @NotNull Runnable runnable) {
        j0(hVar, runnable);
    }

    public boolean l0(@NotNull kotlin.coroutines.h hVar) {
        return !(this instanceof e2);
    }

    /* JADX WARN: Type inference failed for: r3v3, types: [kotlin.jvm.internal.Lambda, kv1.l] */
    @Override // kotlin.coroutines.a, kotlin.coroutines.h
    @NotNull
    public final kotlin.coroutines.h minusKey(@NotNull kotlin.coroutines.h.b<?> key) {
        kotlin.jvm.internal.i.f(key, "key");
        if (key instanceof kotlin.coroutines.b) {
            kotlin.coroutines.b bVar = (kotlin.coroutines.b) key;
            kotlin.coroutines.h.b<?> bVar2 = this.a;
            if ((bVar2 == bVar || bVar.b == bVar2) && ((kotlin.coroutines.h.a) bVar.a.invoke(this)) != null) {
                return EmptyCoroutineContext.INSTANCE;
            }
        } else if (kotlin.coroutines.f.a.a == key) {
            return EmptyCoroutineContext.INSTANCE;
        }
        return this;
    }

    @NotNull
    public String toString() {
        return getClass().getSimpleName() + OssImageUrlStrategy.FIRST_LEVEL_CONCAT + g0.a(this);
    }
}
