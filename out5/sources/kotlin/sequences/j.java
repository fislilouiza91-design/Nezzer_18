package kotlin.sequences;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.Result;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class j<T> extends k<T> implements Iterator<T>, kotlin.coroutines.e<kotlin.l>, lv1.a {
    public int a;

    @Nullable
    public T b;

    @Nullable
    public Iterator<? extends T> c;

    @Nullable
    public kotlin.coroutines.e<? super kotlin.l> d;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.sequences.k
    @Nullable
    public final CoroutineSingletons d(Object obj, @NotNull kotlin.coroutines.e frame) {
        this.b = obj;
        this.a = 3;
        this.d = frame;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.jvm.internal.i.f(frame, "frame");
        return coroutineSingletons;
    }

    @Override // kotlin.sequences.k
    @Nullable
    public final Object f(@NotNull Iterator it, @NotNull RestrictedSuspendLambda restrictedSuspendLambda) {
        if (!it.hasNext()) {
            return kotlin.l.a;
        }
        this.c = it;
        this.a = 2;
        this.d = restrictedSuspendLambda;
        return CoroutineSingletons.COROUTINE_SUSPENDED;
    }

    @Override // kotlin.coroutines.e
    @NotNull
    public final kotlin.coroutines.h getContext() {
        return EmptyCoroutineContext.INSTANCE;
    }

    public final RuntimeException h() {
        int i = this.a;
        if (i == 4) {
            return new NoSuchElementException();
        }
        if (i == 5) {
            return new IllegalStateException("Iterator has failed.");
        }
        return new IllegalStateException("Unexpected state of the iterator: " + this.a);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        while (true) {
            int i = this.a;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2 || i == 3) {
                        return true;
                    }
                    if (i == 4) {
                        return false;
                    }
                    throw h();
                }
                Iterator<? extends T> it = this.c;
                kotlin.jvm.internal.i.c(it);
                if (it.hasNext()) {
                    this.a = 2;
                    return true;
                }
                this.c = null;
            }
            this.a = 5;
            kotlin.coroutines.e<? super kotlin.l> eVar = this.d;
            kotlin.jvm.internal.i.c(eVar);
            this.d = null;
            eVar.resumeWith(Result.m42constructorimpl(kotlin.l.a));
        }
    }

    @Override // java.util.Iterator
    public final T next() {
        int i = this.a;
        if (i == 0 || i == 1) {
            if (hasNext()) {
                return next();
            }
            throw new NoSuchElementException();
        }
        if (i == 2) {
            this.a = 1;
            Iterator<? extends T> it = this.c;
            kotlin.jvm.internal.i.c(it);
            return it.next();
        }
        if (i != 3) {
            throw h();
        }
        this.a = 0;
        T t = this.b;
        this.b = null;
        return t;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // kotlin.coroutines.e
    public final void resumeWith(@NotNull Object obj) throws Throwable {
        kotlin.g.b(obj);
        this.a = 4;
    }
}
