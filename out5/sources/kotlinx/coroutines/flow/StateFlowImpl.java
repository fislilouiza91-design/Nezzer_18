package kotlinx.coroutines.flow;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Result;
import kotlin.jvm.Volatile;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.channels.BufferOverflow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nStateFlow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowImpl\n+ 2 Symbol.kt\nkotlinx/coroutines/internal/Symbol\n+ 3 Synchronized.common.kt\nkotlinx/coroutines/internal/Synchronized_commonKt\n+ 4 Synchronized.kt\nkotlinx/coroutines/internal/SynchronizedKt\n+ 5 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 6 CoroutineScope.kt\nkotlinx/coroutines/CoroutineScopeKt\n*L\n1#1,428:1\n18#2:429\n18#2:443\n28#3,4:430\n28#3,4:437\n20#4:434\n20#4:441\n13579#5,2:435\n329#6:442\n*S KotlinDebug\n*F\n+ 1 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowImpl\n*L\n315#1:429\n396#1:443\n324#1:430,4\n352#1:437,4\n324#1:434\n352#1:441\n348#1:435,2\n385#1:442\n*E\n"})
public final class StateFlowImpl<T> extends kotlinx.coroutines.flow.internal.a<y1> implements l1<T>, c, kotlinx.coroutines.flow.internal.k<T> {

    @NotNull
    public static final AtomicReferenceFieldUpdater f = AtomicReferenceFieldUpdater.newUpdater(StateFlowImpl.class, Object.class, "_state");

    @Volatile
    @Nullable
    private volatile Object _state;
    public int e;

    public StateFlowImpl(@NotNull Object obj) {
        this._state = obj;
    }

    @Override // kotlinx.coroutines.flow.k1
    public final boolean a(T t) {
        setValue(t);
        return true;
    }

    @Override // kotlinx.coroutines.flow.internal.k
    @NotNull
    public final c<T> c(@NotNull kotlin.coroutines.h hVar, int i, @NotNull BufferOverflow bufferOverflow) {
        return (((i < 0 || i >= 2) && i != -2) || bufferOverflow != BufferOverflow.DROP_OLDEST) ? r1.c(this, hVar, i, bufferOverflow) : this;
    }

    /* JADX WARN: Code duplicated, block: B:62:0x0116 A[Catch: all -> 0x0041, TryCatch #0 {all -> 0x0041, blocks: (B:14:0x003c, B:37:0x00ab, B:39:0x00b3, B:42:0x00ba, B:43:0x00be, B:45:0x00c1, B:55:0x00e2, B:58:0x00f5, B:59:0x010d, B:65:0x0125, B:68:0x012e, B:62:0x0116, B:64:0x011c, B:47:0x00c7, B:51:0x00ce, B:21:0x005e, B:24:0x0071, B:36:0x009c), top: B:73:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:79:0x011c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code duplicated, block: B:80:? A[LOOP:0: B:59:0x010d->B:80:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:57:0x00f4 -> B:37:0x00ab). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlinx.coroutines.flow.c
    @org.jetbrains.annotations.Nullable
    public final java.lang.Object d(@org.jetbrains.annotations.NotNull kotlinx.coroutines.flow.d<? super T> r14, @org.jetbrains.annotations.NotNull kotlin.coroutines.e<?> r15) {
        /*
            Method dump skipped, instruction units count: 311
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.StateFlowImpl.d(kotlinx.coroutines.flow.d, kotlin.coroutines.e):java.lang.Object");
    }

    @Override // kotlinx.coroutines.flow.d
    @Nullable
    public final Object emit(T t, @NotNull kotlin.coroutines.e<? super kotlin.l> eVar) {
        setValue(t);
        return kotlin.l.a;
    }

    @Override // kotlinx.coroutines.flow.k1
    public final void f() {
        throw new UnsupportedOperationException("MutableStateFlow.resetReplayCache is not supported");
    }

    @Override // kotlinx.coroutines.flow.internal.a
    public final kotlinx.coroutines.flow.internal.c g() {
        return new y1();
    }

    @Override // kotlinx.coroutines.flow.w1
    public final T getValue() {
        kotlinx.coroutines.internal.c0 c0Var = kotlinx.coroutines.flow.internal.n.a;
        T t = (T) f.get(this);
        if (t == c0Var) {
            return null;
        }
        return t;
    }

    @Override // kotlinx.coroutines.flow.internal.a
    public final kotlinx.coroutines.flow.internal.c[] h() {
        return new y1[2];
    }

    @Override // kotlinx.coroutines.flow.l1
    public final void setValue(T t) {
        int i;
        Object obj;
        kotlinx.coroutines.internal.c0 c0Var;
        if (t == null) {
            t = (T) kotlinx.coroutines.flow.internal.n.a;
        }
        synchronized (this) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f;
            if (kotlin.jvm.internal.i.a(atomicReferenceFieldUpdater.get(this), t)) {
                return;
            }
            atomicReferenceFieldUpdater.set(this, t);
            int i2 = this.e;
            if ((i2 & 1) != 0) {
                this.e = i2 + 2;
                return;
            }
            int i3 = i2 + 1;
            this.e = i3;
            Object obj2 = this.a;
            kotlin.l lVar = kotlin.l.a;
            while (true) {
                y1[] y1VarArr = (y1[]) obj2;
                if (y1VarArr != null) {
                    for (y1 y1Var : y1VarArr) {
                        if (y1Var != null) {
                            while (true) {
                                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = y1.a;
                                Object obj3 = atomicReferenceFieldUpdater2.get(y1Var);
                                if (obj3 == null || obj3 == (c0Var = x1.b)) {
                                    break;
                                }
                                kotlinx.coroutines.internal.c0 c0Var2 = x1.a;
                                if (obj3 != c0Var2) {
                                    do {
                                        if (atomicReferenceFieldUpdater2.compareAndSet(y1Var, obj3, c0Var2)) {
                                            ((kotlinx.coroutines.j) obj3).resumeWith(Result.m42constructorimpl(kotlin.l.a));
                                            break;
                                        }
                                    } while (atomicReferenceFieldUpdater2.get(y1Var) == obj3);
                                } else {
                                    do {
                                        if (atomicReferenceFieldUpdater2.compareAndSet(y1Var, obj3, c0Var)) {
                                            break;
                                        }
                                    } while (atomicReferenceFieldUpdater2.get(y1Var) == obj3);
                                }
                            }
                        }
                    }
                }
                synchronized (this) {
                    i = this.e;
                    if (i == i3) {
                        this.e = i3 + 1;
                        return;
                    } else {
                        obj = this.a;
                        kotlin.l lVar2 = kotlin.l.a;
                    }
                }
                obj2 = obj;
                i3 = i;
            }
        }
    }
}
