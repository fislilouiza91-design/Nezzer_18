package kotlinx.coroutines.sync;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.coroutines.h;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.Volatile;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.InternalCoroutinesApi;
import kotlinx.coroutines.g0;
import kotlinx.coroutines.h2;
import kotlinx.coroutines.internal.a0;
import kotlinx.coroutines.internal.c0;
import kotlinx.coroutines.j;
import kotlinx.coroutines.s0;
import kotlinx.coroutines.selects.i;
import kv1.l;
import kv1.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nMutex.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Mutex.kt\nkotlinx/coroutines/sync/MutexImpl\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,310:1\n332#2,12:311\n1#3:323\n*S KotlinDebug\n*F\n+ 1 Mutex.kt\nkotlinx/coroutines/sync/MutexImpl\n*L\n175#1:311,12\n*E\n"})
public final class b extends SemaphoreImpl implements kotlinx.coroutines.sync.a {

    @NotNull
    public static final AtomicReferenceFieldUpdater h = AtomicReferenceFieldUpdater.newUpdater(b.class, Object.class, "owner");

    @Volatile
    @Nullable
    private volatile Object owner = c.a;

    @NotNull
    public final q<i<?>, Object, Object, l<Throwable, kotlin.l>> g = new q<i<?>, Object, Object, l<? super Throwable, ? extends kotlin.l>>() { // from class: kotlinx.coroutines.sync.MutexImpl$onSelectCancellationUnlockConstructor$1
        {
            super(3);
        }

        @Override // kv1.q
        @NotNull
        public final l<Throwable, kotlin.l> invoke(@NotNull i<?> iVar, @Nullable final Object obj, @Nullable Object obj2) {
            final b bVar = this.this$0;
            return new l<Throwable, kotlin.l>() { // from class: kotlinx.coroutines.sync.MutexImpl$onSelectCancellationUnlockConstructor$1.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kv1.l
                public /* bridge */ /* synthetic */ kotlin.l invoke(Throwable th) {
                    invoke2(th);
                    return kotlin.l.a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull Throwable th) {
                    bVar.b(obj);
                }
            };
        }
    };

    @SourceDebugExtension({"SMAP\nMutex.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Mutex.kt\nkotlinx/coroutines/sync/MutexImpl$CancellableContinuationWithOwner\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,310:1\n1#2:311\n*E\n"})
    public final class a implements kotlinx.coroutines.i<kotlin.l>, h2 {

        @JvmField
        @NotNull
        public final j<kotlin.l> a;

        public a(j jVar) {
            this.a = jVar;
        }

        @Override // kotlinx.coroutines.h2
        public final void a(@NotNull a0<?> a0Var, int i) {
            this.a.a(a0Var, i);
        }

        @Override // kotlinx.coroutines.i
        public final boolean c(@Nullable Throwable th) {
            return this.a.c(th);
        }

        @Override // kotlinx.coroutines.i
        public final c0 e(Object obj, l lVar) {
            final b bVar = b.this;
            l<Throwable, kotlin.l> lVar2 = new l<Throwable, kotlin.l>() { // from class: kotlinx.coroutines.sync.MutexImpl$CancellableContinuationWithOwner$tryResume$token$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kv1.l
                public /* bridge */ /* synthetic */ kotlin.l invoke(Throwable th) {
                    invoke2(th);
                    return kotlin.l.a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull Throwable th) {
                    b bVar2 = bVar;
                    b.a aVar = this;
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = b.h;
                    aVar.getClass();
                    atomicReferenceFieldUpdater.set(bVar2, null);
                    b bVar3 = bVar;
                    this.getClass();
                    bVar3.b(null);
                }
            };
            c0 c0VarB = this.a.B((kotlin.l) obj, lVar2);
            if (c0VarB != null) {
                b.h.set(bVar, null);
            }
            return c0VarB;
        }

        @Override // kotlinx.coroutines.i
        public final void g(kotlin.l lVar, l lVar2) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = b.h;
            final b bVar = b.this;
            atomicReferenceFieldUpdater.set(bVar, null);
            l<Throwable, kotlin.l> lVar3 = new l<Throwable, kotlin.l>() { // from class: kotlinx.coroutines.sync.MutexImpl$CancellableContinuationWithOwner$resume$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kv1.l
                public /* bridge */ /* synthetic */ kotlin.l invoke(Throwable th) {
                    invoke2(th);
                    return kotlin.l.a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull Throwable th) {
                    b bVar2 = bVar;
                    this.getClass();
                    bVar2.b(null);
                }
            };
            this.a.g(lVar, lVar3);
        }

        @Override // kotlin.coroutines.e
        @NotNull
        public final h getContext() {
            return this.a.e;
        }

        @Override // kotlinx.coroutines.i
        public final boolean isActive() {
            return this.a.isActive();
        }

        @Override // kotlinx.coroutines.i
        @InternalCoroutinesApi
        public final void q(@NotNull Object obj) {
            this.a.q(obj);
        }

        @Override // kotlin.coroutines.e
        public final void resumeWith(@NotNull Object obj) {
            this.a.resumeWith(obj);
        }
    }

    /* JADX INFO: renamed from: kotlinx.coroutines.sync.b$b, reason: collision with other inner class name */
    @SourceDebugExtension({"SMAP\nMutex.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Mutex.kt\nkotlinx/coroutines/sync/MutexImpl$SelectInstanceWithOwner\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,310:1\n1#2:311\n*E\n"})
    public final class C0115b<Q> implements kotlinx.coroutines.selects.j<Q> {

        @JvmField
        @NotNull
        public final kotlinx.coroutines.selects.j<Q> a;

        @JvmField
        @Nullable
        public final Object b;

        public C0115b(@Nullable kotlinx.coroutines.selects.j<Q> jVar, Object obj) {
            this.a = jVar;
            this.b = obj;
        }

        @Override // kotlinx.coroutines.h2
        public final void a(@NotNull a0<?> a0Var, int i) {
            this.a.a(a0Var, i);
        }

        @Override // kotlinx.coroutines.selects.i
        public final void b(@Nullable Object obj) {
            b.h.set(b.this, this.b);
            this.a.b(obj);
        }

        @Override // kotlinx.coroutines.selects.i
        public final void c(@NotNull s0 s0Var) {
            this.a.c(s0Var);
        }

        @Override // kotlinx.coroutines.selects.i
        public final boolean d(@NotNull Object obj, @Nullable Object obj2) {
            boolean zD = this.a.d(obj, obj2);
            if (zD) {
                b.h.set(b.this, this.b);
            }
            return zD;
        }

        @Override // kotlinx.coroutines.selects.i
        @NotNull
        public final h getContext() {
            return this.a.getContext();
        }
    }

    @Override // kotlinx.coroutines.sync.a
    @Nullable
    public final Object a(@NotNull kotlin.coroutines.e eVar) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i;
        char c;
        while (true) {
            atomicIntegerFieldUpdater = SemaphoreImpl.f;
            int i2 = atomicIntegerFieldUpdater.get(this);
            if (i2 > 1) {
                do {
                    i = atomicIntegerFieldUpdater.get(this);
                    if (i <= 1) {
                        break;
                    }
                } while (!atomicIntegerFieldUpdater.compareAndSet(this, i, 1));
            } else {
                if (i2 <= 0) {
                    c = 1;
                    break;
                }
                if (atomicIntegerFieldUpdater.compareAndSet(this, i2, i2 - 1)) {
                    h.set(this, null);
                    c = 0;
                    break;
                }
            }
        }
        if (c == 0) {
            return kotlin.l.a;
        }
        if (c != 1) {
            if (c != 2) {
                throw new IllegalStateException("unexpected");
            }
            throw new IllegalStateException("This mutex is already locked by the specified owner: null".toString());
        }
        j jVarA = kotlinx.coroutines.l.a(IntrinsicsKt__IntrinsicsJvmKt.c(eVar));
        try {
            a aVar = new a(jVarA);
            while (true) {
                int andDecrement = atomicIntegerFieldUpdater.getAndDecrement(this);
                if (andDecrement <= 1) {
                    if (andDecrement > 0) {
                        aVar.g(kotlin.l.a, this.a);
                        break;
                    }
                    if (c(aVar)) {
                        break;
                    }
                }
            }
            Object objP = jVarA.p();
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (objP != coroutineSingletons) {
                objP = kotlin.l.a;
            }
            return objP == coroutineSingletons ? objP : kotlin.l.a;
        } catch (Throwable th) {
            jVarA.x();
            throw th;
        }
    }

    @Override // kotlinx.coroutines.sync.a
    public final void b(@Nullable Object obj) {
        while (Math.max(SemaphoreImpl.f.get(this), 0) == 0) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = h;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            c0 c0Var = c.a;
            if (obj2 != c0Var) {
                if (obj2 != obj && obj != null) {
                    throw new IllegalStateException(("This mutex is locked by " + obj2 + ", but " + obj + " is expected").toString());
                }
                do {
                    if (atomicReferenceFieldUpdater.compareAndSet(this, obj2, c0Var)) {
                        release();
                        return;
                    }
                } while (atomicReferenceFieldUpdater.get(this) == obj2);
            }
        }
        throw new IllegalStateException("This mutex is not locked");
    }

    @NotNull
    public final String toString() {
        StringBuilder sb = new StringBuilder("Mutex@");
        sb.append(g0.a(this));
        sb.append("[isLocked=");
        sb.append(Math.max(SemaphoreImpl.f.get(this), 0) == 0);
        sb.append(",owner=");
        sb.append(h.get(this));
        sb.append(']');
        return sb.toString();
    }
}
