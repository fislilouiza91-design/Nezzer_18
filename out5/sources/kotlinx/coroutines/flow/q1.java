package kotlinx.coroutines.flow;

import java.util.Arrays;
import kotlin.Result;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.channels.BufferOverflow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nSharedFlow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SharedFlow.kt\nkotlinx/coroutines/flow/SharedFlowImpl\n+ 2 Synchronized.common.kt\nkotlinx/coroutines/internal/Synchronized_commonKt\n+ 3 Synchronized.kt\nkotlinx/coroutines/internal/SynchronizedKt\n+ 4 CoroutineScope.kt\nkotlinx/coroutines/CoroutineScopeKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 AbstractSharedFlow.kt\nkotlinx/coroutines/flow/internal/AbstractSharedFlow\n+ 7 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 8 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,731:1\n28#2,4:732\n28#2,4:738\n28#2,4:760\n28#2,4:767\n28#2,4:779\n28#2,4:793\n28#2,4:807\n20#3:736\n20#3:742\n20#3:764\n20#3:771\n20#3:783\n20#3:797\n20#3:811\n329#4:737\n1#5:743\n94#6,2:744\n96#6,2:747\n98#6:750\n94#6,2:772\n96#6,2:775\n98#6:778\n94#6,2:800\n96#6,2:803\n98#6:806\n13579#7:746\n13580#7:749\n13579#7:774\n13580#7:777\n13579#7:802\n13580#7:805\n314#8,9:751\n323#8,2:765\n314#8,9:784\n323#8,2:798\n*S KotlinDebug\n*F\n+ 1 SharedFlow.kt\nkotlinx/coroutines/flow/SharedFlowImpl\n*L\n351#1:732,4\n391#1:738,4\n485#1:760,4\n506#1:767,4\n626#1:779,4\n661#1:793,4\n689#1:807,4\n351#1:736\n391#1:742\n485#1:764\n506#1:771\n626#1:783\n661#1:797\n689#1:811\n373#1:737\n453#1:744,2\n453#1:747,2\n453#1:750\n529#1:772,2\n529#1:775,2\n529#1:778\n676#1:800,2\n676#1:803,2\n676#1:806\n453#1:746\n453#1:749\n529#1:774\n529#1:777\n676#1:802\n676#1:805\n483#1:751,9\n483#1:765,2\n660#1:784,9\n660#1:798,2\n*E\n"})
public class q1<T> extends kotlinx.coroutines.flow.internal.a<s1> implements k1<T>, c, kotlinx.coroutines.flow.internal.k<T> {
    public final int e;
    public final int f;

    @NotNull
    public final BufferOverflow g;

    @Nullable
    public Object[] h;
    public long i;
    public long j;
    public int k;
    public int l;

    public static final class a implements kotlinx.coroutines.s0 {

        @JvmField
        @NotNull
        public final q1<?> a;

        @JvmField
        public final long b;

        @JvmField
        @Nullable
        public final Object c;

        @JvmField
        @NotNull
        public final kotlinx.coroutines.j d;

        public a(@NotNull q1 q1Var, long j, @Nullable Object obj, @NotNull kotlinx.coroutines.j jVar) {
            this.a = q1Var;
            this.b = j;
            this.c = obj;
            this.d = jVar;
        }

        @Override // kotlinx.coroutines.s0
        public final void dispose() {
            q1<?> q1Var = this.a;
            synchronized (q1Var) {
                if (this.b < q1Var.p()) {
                    return;
                }
                Object[] objArr = q1Var.h;
                kotlin.jvm.internal.i.c(objArr);
                long j = this.b;
                if (objArr[((int) j) & (objArr.length - 1)] != this) {
                    return;
                }
                r1.b(objArr, j, r1.a);
                q1Var.k();
                kotlin.l lVar = kotlin.l.a;
            }
        }
    }

    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[BufferOverflow.values().length];
            try {
                iArr[BufferOverflow.SUSPEND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[BufferOverflow.DROP_LATEST.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[BufferOverflow.DROP_OLDEST.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    public q1(int i, int i2, @NotNull BufferOverflow bufferOverflow) {
        this.e = i;
        this.f = i2;
        this.g = bufferOverflow;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0090, code lost:
    
        if (((kotlinx.coroutines.flow.z1) r9).c(r0) == r1) goto L53;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static kotlin.coroutines.intrinsics.CoroutineSingletons l(kotlinx.coroutines.flow.q1 r8, kotlinx.coroutines.flow.d r9, kotlin.coroutines.e r10) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 232
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.q1.l(kotlinx.coroutines.flow.q1, kotlinx.coroutines.flow.d, kotlin.coroutines.e):kotlin.coroutines.intrinsics.CoroutineSingletons");
    }

    @Override // kotlinx.coroutines.flow.k1
    public final boolean a(T t) {
        int i;
        boolean z;
        kotlin.coroutines.e<kotlin.l>[] eVarArrO = kotlinx.coroutines.flow.internal.b.a;
        synchronized (this) {
            if (r(t)) {
                eVarArrO = o(eVarArrO);
                z = true;
            } else {
                z = false;
            }
        }
        for (kotlin.coroutines.e<kotlin.l> eVar : eVarArrO) {
            if (eVar != null) {
                eVar.resumeWith(Result.m42constructorimpl(kotlin.l.a));
            }
        }
        return z;
    }

    @Override // kotlinx.coroutines.flow.internal.k
    @NotNull
    public final c<T> c(@NotNull kotlin.coroutines.h hVar, int i, @NotNull BufferOverflow bufferOverflow) {
        return r1.c(this, hVar, i, bufferOverflow);
    }

    @Override // kotlinx.coroutines.flow.c
    @Nullable
    public final Object d(@NotNull d<? super T> dVar, @NotNull kotlin.coroutines.e<?> eVar) {
        return l(this, dVar, eVar);
    }

    @Override // kotlinx.coroutines.flow.d
    @Nullable
    public final Object emit(T t, @NotNull kotlin.coroutines.e<? super kotlin.l> eVar) throws Throwable {
        Throwable th;
        kotlin.coroutines.e<kotlin.l>[] eVarArrO;
        a aVar;
        if (a(t)) {
            return kotlin.l.a;
        }
        kotlinx.coroutines.j jVar = new kotlinx.coroutines.j(1, IntrinsicsKt__IntrinsicsJvmKt.c(eVar));
        jVar.r();
        kotlin.coroutines.e<kotlin.l>[] eVarArrO2 = kotlinx.coroutines.flow.internal.b.a;
        synchronized (this) {
            try {
                if (r(t)) {
                    try {
                        jVar.resumeWith(Result.m42constructorimpl(kotlin.l.a));
                        eVarArrO = o(eVarArrO2);
                        aVar = null;
                    } catch (Throwable th2) {
                        th = th2;
                        throw th;
                    }
                } else {
                    try {
                        a aVar2 = new a(this, p() + ((long) (this.k + this.l)), t, jVar);
                        n(aVar2);
                        this.l++;
                        if (this.f == 0) {
                            eVarArrO2 = o(eVarArrO2);
                        }
                        eVarArrO = eVarArrO2;
                        aVar = aVar2;
                    } catch (Throwable th3) {
                        th = th3;
                        th = th;
                        throw th;
                    }
                }
                if (aVar != null) {
                    jVar.t(new kotlinx.coroutines.t0(aVar));
                }
                for (kotlin.coroutines.e<kotlin.l> eVar2 : eVarArrO) {
                    if (eVar2 != null) {
                        eVar2.resumeWith(Result.m42constructorimpl(kotlin.l.a));
                    }
                }
                Object objP = jVar.p();
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (objP != coroutineSingletons) {
                    objP = kotlin.l.a;
                }
                return objP == coroutineSingletons ? objP : kotlin.l.a;
            } catch (Throwable th4) {
                th = th4;
            }
        }
    }

    @Override // kotlinx.coroutines.flow.k1
    public final void f() throws Throwable {
        synchronized (this) {
            try {
                try {
                    u(p() + ((long) this.k), this.j, p() + ((long) this.k), p() + ((long) this.k) + ((long) this.l));
                    kotlin.l lVar = kotlin.l.a;
                } catch (Throwable th) {
                    th = th;
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
    }

    @Override // kotlinx.coroutines.flow.internal.a
    public final kotlinx.coroutines.flow.internal.c g() {
        return new s1();
    }

    @Override // kotlinx.coroutines.flow.internal.a
    public final kotlinx.coroutines.flow.internal.c[] h() {
        return new s1[2];
    }

    public final Object j(s1 s1Var, kotlin.coroutines.e<? super kotlin.l> eVar) {
        kotlinx.coroutines.j jVar = new kotlinx.coroutines.j(1, IntrinsicsKt__IntrinsicsJvmKt.c(eVar));
        jVar.r();
        synchronized (this) {
            if (s(s1Var) < 0) {
                s1Var.b = jVar;
            } else {
                jVar.resumeWith(Result.m42constructorimpl(kotlin.l.a));
            }
            kotlin.l lVar = kotlin.l.a;
        }
        Object objP = jVar.p();
        return objP == CoroutineSingletons.COROUTINE_SUSPENDED ? objP : kotlin.l.a;
    }

    public final void k() {
        if (this.f != 0 || this.l > 1) {
            Object[] objArr = this.h;
            kotlin.jvm.internal.i.c(objArr);
            while (this.l > 0) {
                long jP = p();
                int i = this.k;
                int i2 = this.l;
                if (objArr[(objArr.length - 1) & ((int) ((jP + ((long) (i + i2))) - 1))] != r1.a) {
                    return;
                }
                this.l = i2 - 1;
                r1.b(objArr, p() + ((long) (this.k + this.l)), null);
            }
        }
    }

    public final void m() {
        Object[] objArr;
        Object[] objArr2 = this.h;
        kotlin.jvm.internal.i.c(objArr2);
        r1.b(objArr2, p(), null);
        this.k--;
        long jP = p() + 1;
        if (this.i < jP) {
            this.i = jP;
        }
        if (this.j < jP) {
            if (this.b != 0 && (objArr = this.a) != null) {
                for (Object obj : objArr) {
                    if (obj != null) {
                        s1 s1Var = (s1) obj;
                        long j = s1Var.a;
                        if (j >= 0 && j < jP) {
                            s1Var.a = jP;
                        }
                    }
                }
            }
            this.j = jP;
        }
    }

    public final void n(Object obj) {
        int i = this.k + this.l;
        Object[] objArrQ = this.h;
        if (objArrQ == null) {
            objArrQ = q(0, 2, null);
        } else if (i >= objArrQ.length) {
            objArrQ = q(i, objArrQ.length * 2, objArrQ);
        }
        r1.b(objArrQ, p() + ((long) i), obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [kotlin.coroutines.e<kotlin.l>[]] */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v10 */
    /* JADX WARN: Type inference failed for: r12v3, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r12v9 */
    /* JADX WARN: Type inference failed for: r6v2 */
    public final kotlin.coroutines.e<kotlin.l>[] o(kotlin.coroutines.e<kotlin.l>[] eVarArr) {
        Object[] objArr;
        s1 s1Var;
        kotlinx.coroutines.j jVar;
        int length = eVarArr.length;
        if (this.b != 0 && (objArr = this.a) != null) {
            int length2 = objArr.length;
            int i = 0;
            while (i < length2) {
                Object obj = objArr[i];
                if (obj == null || (jVar = (s1Var = (s1) obj).b) == null || s(s1Var) < 0) {
                    eVarArr = eVarArr;
                } else {
                    if (length >= eVarArr.length) {
                        eVarArr = eVarArr;
                        eVarArr = eVarArr;
                        Object[] objArrCopyOf = Arrays.copyOf((Object[]) eVarArr, Math.max(2, eVarArr.length * 2));
                        kotlin.jvm.internal.i.e(objArrCopyOf, "copyOf(this, newSize)");
                        eVarArr = objArrCopyOf;
                    }
                    eVarArr = eVarArr;
                    eVarArr = eVarArr;
                    ((kotlin.coroutines.e[]) eVarArr)[length] = jVar;
                    s1Var.b = null;
                    length++;
                }
                i++;
                eVarArr = eVarArr;
            }
            eVarArr = eVarArr;
        }
        return (kotlin.coroutines.e[]) eVarArr;
    }

    public final long p() {
        return Math.min(this.j, this.i);
    }

    public final Object[] q(int i, int i2, Object[] objArr) {
        if (i2 <= 0) {
            throw new IllegalStateException("Buffer size overflow");
        }
        Object[] objArr2 = new Object[i2];
        this.h = objArr2;
        if (objArr != null) {
            long jP = p();
            for (int i3 = 0; i3 < i; i3++) {
                long j = ((long) i3) + jP;
                r1.b(objArr2, j, objArr[((int) j) & (objArr.length - 1)]);
            }
        }
        return objArr2;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0042  */
    /* JADX WARN: Code duplicated, block: B:24:0x004c  */
    /* JADX WARN: Code duplicated, block: B:27:0x005d  */
    public final boolean r(T t) {
        int i;
        long jP;
        long j;
        int i2 = this.b;
        int i3 = this.e;
        if (i2 != 0) {
            int i4 = this.k;
            int i5 = this.f;
            if (i4 < i5 || this.j > this.i) {
                n(t);
                i = this.k + 1;
                this.k = i;
                if (i > i5) {
                    m();
                }
                jP = p() + ((long) this.k);
                j = this.i;
                if (((int) (jP - j)) > i3) {
                    u(1 + j, this.j, p() + ((long) this.k), p() + ((long) this.k) + ((long) this.l));
                }
            } else {
                int i6 = b.a[this.g.ordinal()];
                if (i6 == 1) {
                    return false;
                }
                if (i6 != 2) {
                    n(t);
                    i = this.k + 1;
                    this.k = i;
                    if (i > i5) {
                        m();
                    }
                    jP = p() + ((long) this.k);
                    j = this.i;
                    if (((int) (jP - j)) > i3) {
                        u(1 + j, this.j, p() + ((long) this.k), p() + ((long) this.k) + ((long) this.l));
                    }
                }
            }
        } else if (i3 != 0) {
            n(t);
            int i7 = this.k + 1;
            this.k = i7;
            if (i7 > i3) {
                m();
            }
            this.j = p() + ((long) this.k);
            return true;
        }
        return true;
    }

    public final long s(s1 s1Var) {
        long j = s1Var.a;
        if (j < p() + ((long) this.k)) {
            return j;
        }
        if (this.f <= 0 && j <= p() && this.l != 0) {
            return j;
        }
        return -1L;
    }

    public final Object t(s1 s1Var) {
        Object obj;
        kotlin.coroutines.e<kotlin.l>[] eVarArrV = kotlinx.coroutines.flow.internal.b.a;
        synchronized (this) {
            try {
                long jS = s(s1Var);
                if (jS < 0) {
                    obj = r1.a;
                } else {
                    long j = s1Var.a;
                    Object[] objArr = this.h;
                    kotlin.jvm.internal.i.c(objArr);
                    Object obj2 = objArr[((int) jS) & (objArr.length - 1)];
                    if (obj2 instanceof a) {
                        obj2 = ((a) obj2).c;
                    }
                    s1Var.a = jS + 1;
                    Object obj3 = obj2;
                    eVarArrV = v(j);
                    obj = obj3;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        for (kotlin.coroutines.e<kotlin.l> eVar : eVarArrV) {
            if (eVar != null) {
                eVar.resumeWith(Result.m42constructorimpl(kotlin.l.a));
            }
        }
        return obj;
    }

    public final void u(long j, long j2, long j3, long j4) {
        long jMin = Math.min(j2, j);
        for (long jP = p(); jP < jMin; jP++) {
            Object[] objArr = this.h;
            kotlin.jvm.internal.i.c(objArr);
            r1.b(objArr, jP, null);
        }
        this.i = j;
        this.j = j2;
        this.k = (int) (j3 - jMin);
        this.l = (int) (j4 - j3);
    }

    @NotNull
    public final kotlin.coroutines.e<kotlin.l>[] v(long j) {
        long j2;
        long j3;
        kotlin.coroutines.e<kotlin.l>[] eVarArr;
        kotlin.coroutines.e<kotlin.l>[] eVarArr2;
        Object[] objArr;
        long j4 = this.j;
        kotlin.coroutines.e<kotlin.l>[] eVarArr3 = kotlinx.coroutines.flow.internal.b.a;
        if (j <= j4) {
            long jP = p();
            long j5 = ((long) this.k) + jP;
            int i = this.f;
            if (i == 0 && this.l > 0) {
                j5++;
            }
            int i2 = 0;
            if (this.b != 0 && (objArr = this.a) != null) {
                for (Object obj : objArr) {
                    if (obj != null) {
                        long j6 = ((s1) obj).a;
                        if (j6 >= 0 && j6 < j5) {
                            j5 = j6;
                        }
                    }
                }
            }
            if (j5 > this.j) {
                long jP2 = p() + ((long) this.k);
                int iMin = this.b > 0 ? Math.min(this.l, i - ((int) (jP2 - j5))) : this.l;
                long j7 = ((long) this.l) + jP2;
                kotlinx.coroutines.internal.c0 c0Var = r1.a;
                if (iMin > 0) {
                    kotlin.coroutines.e<kotlin.l>[] eVarArr4 = new kotlin.coroutines.e[iMin];
                    j3 = 1;
                    Object[] objArr2 = this.h;
                    kotlin.jvm.internal.i.c(objArr2);
                    long j8 = jP2;
                    while (true) {
                        if (jP2 >= j7) {
                            eVarArr2 = eVarArr4;
                            j2 = j5;
                            break;
                        }
                        eVarArr2 = eVarArr4;
                        Object obj2 = objArr2[(objArr2.length - 1) & ((int) jP2)];
                        if (obj2 != c0Var) {
                            kotlin.jvm.internal.i.d(obj2, "null cannot be cast to non-null type kotlinx.coroutines.flow.SharedFlowImpl.Emitter");
                            a aVar = (a) obj2;
                            int i3 = i2 + 1;
                            j2 = j5;
                            eVarArr2[i2] = aVar.d;
                            r1.b(objArr2, jP2, c0Var);
                            r1.b(objArr2, j8, aVar.c);
                            j8++;
                            if (i3 >= iMin) {
                                break;
                            }
                            i2 = i3;
                        } else {
                            j2 = j5;
                        }
                        jP2++;
                        eVarArr4 = eVarArr2;
                        j5 = j2;
                    }
                    jP2 = j8;
                    eVarArr = eVarArr2;
                } else {
                    j2 = j5;
                    j3 = 1;
                    eVarArr = eVarArr3;
                }
                int i4 = (int) (jP2 - jP);
                long j9 = this.b == 0 ? jP2 : j2;
                long jMax = Math.max(this.i, jP2 - ((long) Math.min(this.e, i4)));
                if (i == 0 && jMax < j7) {
                    Object[] objArr3 = this.h;
                    kotlin.jvm.internal.i.c(objArr3);
                    if (kotlin.jvm.internal.i.a(objArr3[((int) jMax) & (objArr3.length - 1)], c0Var)) {
                        jP2 += j3;
                        jMax += j3;
                    }
                }
                u(jMax, j9, jP2, j7);
                k();
                return eVarArr.length == 0 ? eVarArr : o(eVarArr);
            }
        }
        return eVarArr3;
    }
}
