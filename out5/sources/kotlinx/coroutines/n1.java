package kotlinx.coroutines;

import com.taobao.tao.util.OssImageUrlStrategy;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.Volatile;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.internal.LockFreeLinkedListNode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Deprecated(level = DeprecationLevel.ERROR, message = "This is internal API and may be removed in the future releases")
@SourceDebugExtension({"SMAP\nJobSupport.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JobSupport.kt\nkotlinx/coroutines/JobSupport\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Synchronized.common.kt\nkotlinx/coroutines/internal/Synchronized_commonKt\n+ 4 Synchronized.kt\nkotlinx/coroutines/internal/SynchronizedKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 6 Concurrent.kt\nkotlinx/coroutines/internal/ConcurrentKt\n+ 7 StackTraceRecovery.kt\nkotlinx/coroutines/internal/StackTraceRecoveryKt\n+ 8 Exceptions.kt\nkotlinx/coroutines/ExceptionsKt\n+ 9 LockFreeLinkedList.kt\nkotlinx/coroutines/internal/LockFreeLinkedListHead\n+ 10 CompletionHandler.common.kt\nkotlinx/coroutines/CompletionHandler_commonKt\n+ 11 CompletionHandler.kt\nkotlinx/coroutines/CompletionHandlerKt\n+ 12 LockFreeLinkedList.kt\nkotlinx/coroutines/internal/LockFreeLinkedListNode\n+ 13 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,1454:1\n706#1,2:1461\n367#1,2:1471\n369#1,4:1476\n373#1,4:1482\n377#1,2:1489\n367#1,2:1491\n369#1,4:1496\n373#1,4:1502\n377#1,2:1509\n178#1,2:1518\n707#1:1520\n178#1,2:1521\n178#1,2:1540\n178#1,2:1555\n706#1,2:1557\n706#1,2:1559\n178#1,2:1561\n706#1,2:1563\n178#1,2:1565\n178#1,2:1572\n178#1,2:1574\n1#2:1455\n1#2:1480\n1#2:1500\n28#3,4:1456\n28#3,4:1523\n28#3,4:1567\n28#3,4:1576\n20#4:1460\n20#4:1527\n20#4:1571\n20#4:1580\n288#5,2:1463\n288#5,2:1465\n19#6:1467\n163#7:1468\n163#7:1469\n153#7,4:1583\n75#8:1470\n75#8:1481\n75#8:1501\n75#8:1514\n341#9,3:1473\n344#9,3:1486\n341#9,3:1493\n344#9,3:1506\n341#9,3:1511\n344#9,3:1515\n47#10:1528\n22#11:1529\n22#11:1530\n13#11:1551\n13#11:1554\n13#11:1581\n13#11:1582\n13#11:1587\n13#11:1588\n134#12:1531\n73#12,3:1532\n135#12,5:1535\n314#13,9:1542\n323#13,2:1552\n*S KotlinDebug\n*F\n+ 1 JobSupport.kt\nkotlinx/coroutines/JobSupport\n*L\n250#1:1461,2\n332#1:1471,2\n332#1:1476,4\n332#1:1482,4\n332#1:1489,2\n364#1:1491,2\n364#1:1496,4\n364#1:1502,4\n364#1:1509,2\n381#1:1518,2\n426#1:1520\n461#1:1521,2\n553#1:1540,2\n594#1:1555,2\n621#1:1557,2\n630#1:1559,2\n694#1:1561,2\n723#1:1563,2\n736#1:1565,2\n809#1:1572,2\n831#1:1574,2\n332#1:1480\n364#1:1500\n213#1:1456,4\n478#1:1523,4\n739#1:1567,4\n884#1:1576,4\n213#1:1460\n478#1:1527\n739#1:1571\n884#1:1580\n261#1:1463,2\n265#1:1465,2\n273#1:1467\n279#1:1468\n281#1:1469\n1218#1:1583,4\n284#1:1470\n332#1:1481\n364#1:1501\n372#1:1514\n332#1:1473,3\n332#1:1486,3\n364#1:1493,3\n364#1:1506,3\n368#1:1511,3\n368#1:1515,3\n483#1:1528\n495#1:1529\n505#1:1530\n561#1:1551\n577#1:1554\n924#1:1581\n974#1:1582\n1237#1:1587\n1259#1:1588\n526#1:1531\n526#1:1532,3\n526#1:1535,5\n559#1:1542,9\n559#1:1552,2\n*E\n"})
public class n1 implements i1, w1 {

    @NotNull
    public static final AtomicReferenceFieldUpdater a = AtomicReferenceFieldUpdater.newUpdater(n1.class, Object.class, "_state");

    @NotNull
    public static final AtomicReferenceFieldUpdater b = AtomicReferenceFieldUpdater.newUpdater(n1.class, Object.class, "_parentHandle");

    @Volatile
    @Nullable
    private volatile Object _parentHandle;

    @Volatile
    @Nullable
    private volatile Object _state;

    public static final class a extends m1 {

        @NotNull
        public final n1 e;

        @NotNull
        public final b f;

        @NotNull
        public final p g;

        @Nullable
        public final Object h;

        public a(@NotNull n1 n1Var, @NotNull b bVar, @NotNull p pVar, @Nullable Object obj) {
            this.e = n1Var;
            this.f = bVar;
            this.g = pVar;
            this.h = obj;
        }

        @Override // kotlinx.coroutines.v
        public final void h(@Nullable Throwable th) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = n1.a;
            n1 n1Var = this.e;
            n1Var.getClass();
            p pVarV = n1.V(this.g);
            b bVar = this.f;
            Object obj = this.h;
            if (pVarV != null) {
                while (pVarV.e.k((1 & 1) == 0, (1 & 2) != 0, new a(n1Var, bVar, pVarV, obj)) == u1.a) {
                    pVarV = n1.V(pVarV);
                    if (pVarV == null) {
                    }
                }
                return;
            }
            n1Var.u(n1Var.K(bVar, obj));
        }

        @Override // kv1.l
        public final /* bridge */ /* synthetic */ kotlin.l invoke(Throwable th) {
            h(th);
            return kotlin.l.a;
        }
    }

    @SourceDebugExtension({"SMAP\nJobSupport.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JobSupport.kt\nkotlinx/coroutines/JobSupport$Finishing\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1454:1\n1#2:1455\n*E\n"})
    public static final class b implements d1 {

        @NotNull
        public static final AtomicIntegerFieldUpdater b = AtomicIntegerFieldUpdater.newUpdater(b.class, "_isCompleting");

        @NotNull
        public static final AtomicReferenceFieldUpdater c = AtomicReferenceFieldUpdater.newUpdater(b.class, Object.class, "_rootCause");

        @NotNull
        public static final AtomicReferenceFieldUpdater d = AtomicReferenceFieldUpdater.newUpdater(b.class, Object.class, "_exceptionsHolder");

        @Volatile
        @Nullable
        private volatile Object _exceptionsHolder;

        @Volatile
        private volatile int _isCompleting = 0;

        @Volatile
        @Nullable
        private volatile Object _rootCause;

        @NotNull
        public final t1 a;

        public b(@NotNull t1 t1Var, @Nullable Throwable th) {
            this.a = t1Var;
            this._rootCause = th;
        }

        public final void a(@NotNull Throwable th) {
            Throwable thC = c();
            if (thC == null) {
                c.set(this, th);
                return;
            }
            if (th == thC) {
                return;
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = d;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == null) {
                atomicReferenceFieldUpdater.set(this, th);
                return;
            }
            if (!(obj instanceof Throwable)) {
                if (obj instanceof ArrayList) {
                    ((ArrayList) obj).add(th);
                    return;
                } else {
                    throw new IllegalStateException(("State is " + obj).toString());
                }
            }
            if (th == obj) {
                return;
            }
            ArrayList arrayList = new ArrayList(4);
            arrayList.add(obj);
            arrayList.add(th);
            atomicReferenceFieldUpdater.set(this, arrayList);
        }

        @Override // kotlinx.coroutines.d1
        @NotNull
        public final t1 b() {
            return this.a;
        }

        @Nullable
        public final Throwable c() {
            return (Throwable) c.get(this);
        }

        public final boolean d() {
            return c() != null;
        }

        public final boolean e() {
            return b.get(this) != 0;
        }

        @NotNull
        public final ArrayList f(@Nullable Throwable th) {
            ArrayList arrayList;
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = d;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == null) {
                arrayList = new ArrayList(4);
            } else if (obj instanceof Throwable) {
                ArrayList arrayList2 = new ArrayList(4);
                arrayList2.add(obj);
                arrayList = arrayList2;
            } else {
                if (!(obj instanceof ArrayList)) {
                    throw new IllegalStateException(("State is " + obj).toString());
                }
                arrayList = (ArrayList) obj;
            }
            Throwable thC = c();
            if (thC != null) {
                arrayList.add(0, thC);
            }
            if (th != null && !th.equals(thC)) {
                arrayList.add(th);
            }
            atomicReferenceFieldUpdater.set(this, p1.e);
            return arrayList;
        }

        @Override // kotlinx.coroutines.d1
        public final boolean isActive() {
            return c() == null;
        }

        @NotNull
        public final String toString() {
            return "Finishing[cancelling=" + d() + ", completing=" + e() + ", rootCause=" + c() + ", exceptions=" + d.get(this) + ", list=" + this.a + ']';
        }
    }

    public final class c extends m1 {

        @NotNull
        public final kotlinx.coroutines.selects.i<?> e;

        public c(kotlinx.coroutines.selects.i<?> iVar) {
            this.e = iVar;
        }

        @Override // kotlinx.coroutines.v
        public final void h(@Nullable Throwable th) {
            n1 n1Var = n1.this;
            Object objP = n1Var.P();
            if (!(objP instanceof t)) {
                objP = p1.a(objP);
            }
            this.e.d(n1Var, objP);
        }

        @Override // kv1.l
        public final /* bridge */ /* synthetic */ kotlin.l invoke(Throwable th) {
            h(th);
            return kotlin.l.a;
        }
    }

    public final class d extends m1 {

        @NotNull
        public final kotlinx.coroutines.selects.i<?> e;

        public d(kotlinx.coroutines.selects.i<?> iVar) {
            this.e = iVar;
        }

        @Override // kotlinx.coroutines.v
        public final void h(@Nullable Throwable th) {
            this.e.d(n1.this, kotlin.l.a);
        }

        @Override // kv1.l
        public final /* bridge */ /* synthetic */ kotlin.l invoke(Throwable th) {
            h(th);
            return kotlin.l.a;
        }
    }

    public n1(boolean z) {
        this._state = z ? p1.g : p1.f;
    }

    public static p V(LockFreeLinkedListNode lockFreeLinkedListNode) {
        while (lockFreeLinkedListNode.g()) {
            LockFreeLinkedListNode lockFreeLinkedListNodeC = lockFreeLinkedListNode.c();
            if (lockFreeLinkedListNodeC == null) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = LockFreeLinkedListNode.b;
                Object obj = atomicReferenceFieldUpdater.get(lockFreeLinkedListNode);
                while (true) {
                    lockFreeLinkedListNode = (LockFreeLinkedListNode) obj;
                    if (!lockFreeLinkedListNode.g()) {
                        break;
                    }
                    obj = atomicReferenceFieldUpdater.get(lockFreeLinkedListNode);
                }
            } else {
                lockFreeLinkedListNode = lockFreeLinkedListNodeC;
            }
        }
        while (true) {
            lockFreeLinkedListNode = lockFreeLinkedListNode.f();
            if (!lockFreeLinkedListNode.g()) {
                if (lockFreeLinkedListNode instanceof p) {
                    return (p) lockFreeLinkedListNode;
                }
                if (lockFreeLinkedListNode instanceof t1) {
                    return null;
                }
            }
        }
    }

    public static String c0(Object obj) {
        if (!(obj instanceof b)) {
            if (obj instanceof d1) {
                return ((d1) obj).isActive() ? "Active" : "New";
            }
            return obj instanceof t ? "Cancelled" : "Completed";
        }
        b bVar = (b) obj;
        if (bVar.d()) {
            return "Cancelling";
        }
        return bVar.e() ? "Completing" : "Active";
    }

    public final boolean B(Throwable th) {
        if (!T()) {
            boolean z = th instanceof CancellationException;
            o oVar = (o) b.get(this);
            if (oVar == null || oVar == u1.a) {
                return z;
            }
            return oVar.a(th) || z;
        }
        return true;
    }

    @NotNull
    public String D() {
        return "Job was cancelled";
    }

    @Override // kotlinx.coroutines.w1
    @NotNull
    public final CancellationException F() {
        Throwable thC;
        Object objP = P();
        if (objP instanceof b) {
            thC = ((b) objP).c();
        } else if (objP instanceof t) {
            thC = ((t) objP).a;
        } else {
            if (objP instanceof d1) {
                throw new IllegalStateException(("Cannot be cancelling child in this state: " + objP).toString());
            }
            thC = null;
        }
        CancellationException cancellationException = thC instanceof CancellationException ? (CancellationException) thC : null;
        return cancellationException == null ? new JobCancellationException("Parent job is ".concat(c0(objP)), thC, this) : cancellationException;
    }

    public boolean H(@NotNull Throwable th) {
        if (th instanceof CancellationException) {
            return true;
        }
        return w(th) && M();
    }

    public final void I(d1 d1Var, Object obj) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = b;
        o oVar = (o) atomicReferenceFieldUpdater.get(this);
        if (oVar != null) {
            oVar.dispose();
            atomicReferenceFieldUpdater.set(this, u1.a);
        }
        CompletionHandlerException completionHandlerException = null;
        t tVar = obj instanceof t ? (t) obj : null;
        Throwable th = tVar != null ? tVar.a : null;
        if (d1Var instanceof m1) {
            try {
                ((m1) d1Var).h(th);
                return;
            } catch (Throwable th2) {
                R(new CompletionHandlerException("Exception in completion handler " + d1Var + " for " + this, th2));
                return;
            }
        }
        t1 t1VarB = d1Var.b();
        if (t1VarB != null) {
            Object objE = t1VarB.e();
            kotlin.jvm.internal.i.d(objE, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
            for (LockFreeLinkedListNode lockFreeLinkedListNodeF = (LockFreeLinkedListNode) objE; !lockFreeLinkedListNodeF.equals(t1VarB); lockFreeLinkedListNodeF = lockFreeLinkedListNodeF.f()) {
                if (lockFreeLinkedListNodeF instanceof m1) {
                    m1 m1Var = (m1) lockFreeLinkedListNodeF;
                    try {
                        m1Var.h(th);
                    } catch (Throwable th3) {
                        if (completionHandlerException != null) {
                            kotlin.b.a(completionHandlerException, th3);
                        } else {
                            completionHandlerException = new CompletionHandlerException("Exception in completion handler " + m1Var + " for " + this, th3);
                            kotlin.l lVar = kotlin.l.a;
                        }
                    }
                }
            }
            if (completionHandlerException != null) {
                R(completionHandlerException);
            }
        }
    }

    public final Throwable J(Object obj) {
        if (obj == null ? true : obj instanceof Throwable) {
            Throwable th = (Throwable) obj;
            return th == null ? new JobCancellationException(D(), null, this) : th;
        }
        kotlin.jvm.internal.i.d(obj, "null cannot be cast to non-null type kotlinx.coroutines.ParentJob");
        return ((w1) obj).F();
    }

    public final Object K(b bVar, Object obj) {
        boolean zD;
        Throwable thL;
        t tVar = obj instanceof t ? (t) obj : null;
        Throwable th = tVar != null ? tVar.a : null;
        synchronized (bVar) {
            zD = bVar.d();
            ArrayList<Throwable> arrayListF = bVar.f(th);
            thL = L(bVar, arrayListF);
            if (thL != null && arrayListF.size() > 1) {
                Set setNewSetFromMap = Collections.newSetFromMap(new IdentityHashMap(arrayListF.size()));
                for (Throwable th2 : arrayListF) {
                    if (th2 != thL && th2 != thL && !(th2 instanceof CancellationException) && setNewSetFromMap.add(th2)) {
                        kotlin.b.a(thL, th2);
                    }
                }
            }
        }
        if (thL != null && thL != th) {
            obj = new t(false, thL);
        }
        if (thL != null && (B(thL) || Q(thL))) {
            kotlin.jvm.internal.i.d(obj, "null cannot be cast to non-null type kotlinx.coroutines.CompletedExceptionally");
            t.b.compareAndSet((t) obj, 0, 1);
        }
        if (!zD) {
            X(thL);
        }
        Y(obj);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = a;
        Object e1Var = obj instanceof d1 ? new e1((d1) obj) : obj;
        while (!atomicReferenceFieldUpdater.compareAndSet(this, bVar, e1Var) && atomicReferenceFieldUpdater.get(this) == bVar) {
        }
        I(bVar, obj);
        return obj;
    }

    public final Throwable L(b bVar, ArrayList arrayList) {
        Object next;
        Object obj = null;
        if (arrayList.isEmpty()) {
            if (bVar.d()) {
                return new JobCancellationException(D(), null, this);
            }
            return null;
        }
        Iterator it = arrayList.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((Throwable) next) instanceof CancellationException);
        Throwable th = (Throwable) next;
        if (th != null) {
            return th;
        }
        Throwable th2 = (Throwable) arrayList.get(0);
        if (th2 instanceof TimeoutCancellationException) {
            for (Object obj2 : arrayList) {
                Throwable th3 = (Throwable) obj2;
                if (th3 != th2 && (th3 instanceof TimeoutCancellationException)) {
                    obj = obj2;
                    break;
                }
            }
            Throwable th4 = (Throwable) obj;
            if (th4 != null) {
                return th4;
            }
        }
        return th2;
    }

    public boolean M() {
        return true;
    }

    public boolean N() {
        return false;
    }

    public final t1 O(d1 d1Var) {
        t1 t1VarB = d1Var.b();
        if (t1VarB != null) {
            return t1VarB;
        }
        if (d1Var instanceof u0) {
            return new t1();
        }
        if (d1Var instanceof m1) {
            a0((m1) d1Var);
            return null;
        }
        throw new IllegalStateException(("State should have list: " + d1Var).toString());
    }

    @Nullable
    public final Object P() {
        while (true) {
            Object obj = a.get(this);
            if (!(obj instanceof kotlinx.coroutines.internal.w)) {
                return obj;
            }
            ((kotlinx.coroutines.internal.w) obj).a(this);
        }
    }

    public boolean Q(@NotNull Throwable th) {
        return false;
    }

    public final void S(@Nullable i1 i1Var) {
        u1 u1Var = u1.a;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = b;
        if (i1Var == null) {
            atomicReferenceFieldUpdater.set(this, u1Var);
            return;
        }
        i1Var.start();
        o oVarS = i1Var.s(this);
        atomicReferenceFieldUpdater.set(this, oVarS);
        if (P() instanceof d1) {
            return;
        }
        oVarS.dispose();
        atomicReferenceFieldUpdater.set(this, u1Var);
    }

    public boolean T() {
        return this instanceof kotlinx.coroutines.d;
    }

    @Nullable
    public final Object U(@Nullable Object obj) {
        Object objD0;
        do {
            objD0 = d0(P(), obj);
            if (objD0 == p1.a) {
                String str = "Job " + this + " is already complete or completing, but is being completed with " + obj;
                t tVar = obj instanceof t ? (t) obj : null;
                throw new IllegalStateException(str, tVar != null ? tVar.a : null);
            }
        } while (objD0 == p1.c);
        return objD0;
    }

    public final void W(t1 t1Var, Throwable th) {
        X(th);
        Object objE = t1Var.e();
        kotlin.jvm.internal.i.d(objE, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
        CompletionHandlerException completionHandlerException = null;
        for (LockFreeLinkedListNode lockFreeLinkedListNodeF = (LockFreeLinkedListNode) objE; !lockFreeLinkedListNodeF.equals(t1Var); lockFreeLinkedListNodeF = lockFreeLinkedListNodeF.f()) {
            if (lockFreeLinkedListNodeF instanceof j1) {
                m1 m1Var = (m1) lockFreeLinkedListNodeF;
                try {
                    m1Var.h(th);
                } catch (Throwable th2) {
                    if (completionHandlerException != null) {
                        kotlin.b.a(completionHandlerException, th2);
                    } else {
                        completionHandlerException = new CompletionHandlerException("Exception in completion handler " + m1Var + " for " + this, th2);
                        kotlin.l lVar = kotlin.l.a;
                    }
                }
            }
        }
        if (completionHandlerException != null) {
            R(completionHandlerException);
        }
        B(th);
    }

    public void X(@Nullable Throwable th) {
    }

    public void Y(@Nullable Object obj) {
    }

    public void Z() {
    }

    public final void a0(m1 m1Var) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        t1 t1Var = new t1();
        m1Var.getClass();
        LockFreeLinkedListNode.b.lazySet(t1Var, m1Var);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = LockFreeLinkedListNode.a;
        atomicReferenceFieldUpdater2.lazySet(t1Var, m1Var);
        loop0: while (m1Var.e() == m1Var) {
            do {
                if (atomicReferenceFieldUpdater2.compareAndSet(m1Var, m1Var, t1Var)) {
                    t1Var.d(m1Var);
                    break loop0;
                }
            } while (atomicReferenceFieldUpdater2.get(m1Var) == m1Var);
        }
        LockFreeLinkedListNode lockFreeLinkedListNodeF = m1Var.f();
        do {
            atomicReferenceFieldUpdater = a;
            if (atomicReferenceFieldUpdater.compareAndSet(this, m1Var, lockFreeLinkedListNodeF)) {
                return;
            }
        } while (atomicReferenceFieldUpdater.get(this) == m1Var);
    }

    public final int b0(Object obj) {
        boolean z = obj instanceof u0;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = a;
        if (z) {
            if (((u0) obj).a) {
                return 0;
            }
            u0 u0Var = p1.g;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, u0Var)) {
                if (atomicReferenceFieldUpdater.get(this) != obj) {
                    return -1;
                }
            }
            Z();
            return 1;
        }
        if (!(obj instanceof c1)) {
            return 0;
        }
        t1 t1Var = ((c1) obj).a;
        while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, t1Var)) {
            if (atomicReferenceFieldUpdater.get(this) != obj) {
                return -1;
            }
        }
        Z();
        return 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5, types: [T, java.lang.Throwable] */
    public final Object d0(Object obj, Object obj2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        if (!(obj instanceof d1)) {
            return p1.a;
        }
        p pVarV = null;
        if (((obj instanceof u0) || (obj instanceof m1)) && !(obj instanceof p) && !(obj2 instanceof t)) {
            d1 d1Var = (d1) obj;
            Object e1Var = obj2 instanceof d1 ? new e1((d1) obj2) : obj2;
            do {
                atomicReferenceFieldUpdater = a;
                if (atomicReferenceFieldUpdater.compareAndSet(this, d1Var, e1Var)) {
                    X(null);
                    Y(obj2);
                    I(d1Var, obj2);
                    return obj2;
                }
            } while (atomicReferenceFieldUpdater.get(this) == d1Var);
            return p1.c;
        }
        d1 d1Var2 = (d1) obj;
        t1 t1VarO = O(d1Var2);
        if (t1VarO == null) {
            return p1.c;
        }
        b bVar = d1Var2 instanceof b ? (b) d1Var2 : null;
        if (bVar == null) {
            bVar = new b(t1VarO, null);
        }
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        synchronized (bVar) {
            if (bVar.e()) {
                return p1.a;
            }
            b.b.set(bVar, 1);
            if (bVar != d1Var2) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = a;
                while (!atomicReferenceFieldUpdater2.compareAndSet(this, d1Var2, bVar)) {
                    if (atomicReferenceFieldUpdater2.get(this) != d1Var2) {
                        return p1.c;
                    }
                }
            }
            boolean zD = bVar.d();
            t tVar = obj2 instanceof t ? (t) obj2 : null;
            if (tVar != null) {
                bVar.a(tVar.a);
            }
            ?? C = !zD ? bVar.c() : 0;
            ref$ObjectRef.element = C;
            kotlin.l lVar = kotlin.l.a;
            if (C != 0) {
                W(t1VarO, C);
            }
            p pVar = d1Var2 instanceof p ? (p) d1Var2 : null;
            if (pVar == null) {
                t1 t1VarB = d1Var2.b();
                if (t1VarB != null) {
                    pVarV = V(t1VarB);
                }
            } else {
                pVarV = pVar;
            }
            if (pVarV != null) {
                while (pVarV.e.k((1 & 1) == 0, (1 & 2) != 0, new a(this, bVar, pVarV, obj2)) == u1.a) {
                    pVarV = V(pVarV);
                    if (pVarV == null) {
                    }
                }
                return p1.b;
            }
            return K(bVar, obj2);
        }
    }

    @Override // kotlinx.coroutines.i1, kotlinx.coroutines.channels.p
    public void f(@Nullable CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new JobCancellationException(D(), null, this);
        }
        x(cancellationException);
    }

    @Override // kotlinx.coroutines.i1
    public final boolean f0() {
        Object objP = P();
        if (objP instanceof t) {
            return true;
        }
        return (objP instanceof b) && ((b) objP).d();
    }

    @Override // kotlin.coroutines.h
    public final <R> R fold(R r, @NotNull kv1.p<? super R, ? super kotlin.coroutines.h.a, ? extends R> operation) {
        kotlin.jvm.internal.i.f(operation, "operation");
        return operation.invoke(r, this);
    }

    @Override // kotlin.coroutines.h
    @Nullable
    public final <E extends kotlin.coroutines.h.a> E get(@NotNull kotlin.coroutines.h.b<E> key) {
        kotlin.jvm.internal.i.f(key, "key");
        if (kotlin.jvm.internal.i.a(i1.b.a, key)) {
            return this;
        }
        return null;
    }

    @Override // kotlin.coroutines.h.a
    @NotNull
    public final kotlin.coroutines.h.b<?> getKey() {
        return i1.b.a;
    }

    @Override // kotlinx.coroutines.i1
    @Nullable
    public final i1 getParent() {
        o oVar = (o) b.get(this);
        if (oVar != null) {
            return oVar.getParent();
        }
        return null;
    }

    @Override // kotlinx.coroutines.i1
    public boolean isActive() {
        Object objP = P();
        return (objP instanceof d1) && ((d1) objP).isActive();
    }

    /* JADX WARN: Code duplicated, block: B:109:0x0027 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:76:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:98:0x00bb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:99:0x00c9 A[EDGE_INSN: B:99:0x00c9->B:78:0x00c9 BREAK  A[LOOP:0: B:18:0x0027->B:108:0x0027], SYNTHETIC] */
    @Override // kotlinx.coroutines.i1
    @NotNull
    public final s0 k(boolean z, boolean z2, @NotNull kv1.l<? super Throwable, kotlin.l> lVar) {
        m1 h1Var;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        Throwable thC;
        if (z) {
            h1Var = lVar instanceof j1 ? (j1) lVar : null;
            if (h1Var == null) {
                h1Var = new g1(lVar);
            }
        } else {
            h1Var = lVar instanceof m1 ? (m1) lVar : null;
            if (h1Var == null) {
                h1Var = new h1(lVar);
            }
        }
        h1Var.d = this;
        loop0: while (true) {
            Object objP = P();
            if (objP instanceof u0) {
                u0 u0Var = (u0) objP;
                if (u0Var.a) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = a;
                    while (!atomicReferenceFieldUpdater2.compareAndSet(this, objP, h1Var)) {
                        if (atomicReferenceFieldUpdater2.get(this) != objP) {
                        }
                    }
                    break loop0;
                }
                t1 t1Var = new t1();
                d1 c1Var = u0Var.a ? t1Var : new c1(t1Var);
                do {
                    atomicReferenceFieldUpdater = a;
                    if (atomicReferenceFieldUpdater.compareAndSet(this, u0Var, c1Var)) {
                        break;
                    }
                } while (atomicReferenceFieldUpdater.get(this) == u0Var);
            } else {
                if (!(objP instanceof d1)) {
                    if (z2) {
                        t tVar = objP instanceof t ? (t) objP : null;
                        lVar.invoke(tVar != null ? tVar.a : null);
                    }
                    return u1.a;
                }
                t1 t1VarB = ((d1) objP).b();
                if (t1VarB == null) {
                    kotlin.jvm.internal.i.d(objP, "null cannot be cast to non-null type kotlinx.coroutines.JobNode");
                    a0((m1) objP);
                } else {
                    s0 s0Var = u1.a;
                    if (z && (objP instanceof b)) {
                        synchronized (objP) {
                            try {
                                thC = ((b) objP).c();
                                if (thC == null || ((lVar instanceof p) && !((b) objP).e())) {
                                    if (t((d1) objP, t1VarB, h1Var)) {
                                        if (thC == null) {
                                            return h1Var;
                                        }
                                        s0Var = h1Var;
                                    }
                                }
                                kotlin.l lVar2 = kotlin.l.a;
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        if (thC != null) {
                            if (z2) {
                                lVar.invoke(thC);
                            }
                            return s0Var;
                        }
                        if (t((d1) objP, t1VarB, h1Var)) {
                            break;
                            break;
                        }
                    } else {
                        thC = null;
                        if (thC != null) {
                            if (z2) {
                                lVar.invoke(thC);
                            }
                            return s0Var;
                        }
                        if (t((d1) objP, t1VarB, h1Var)) {
                            break;
                        }
                    }
                }
            }
        }
        return h1Var;
    }

    @Override // kotlin.coroutines.h
    @NotNull
    public final kotlin.coroutines.h minusKey(@NotNull kotlin.coroutines.h.b<?> bVar) {
        return kotlin.coroutines.h.a.C0085a.a(this, bVar);
    }

    @Override // kotlinx.coroutines.i1
    @Nullable
    public final Object n(@NotNull ContinuationImpl continuationImpl) {
        Object objP;
        do {
            objP = P();
            if (!(objP instanceof d1)) {
                l1.c(continuationImpl.getContext());
                return kotlin.l.a;
            }
        } while (b0(objP) < 0);
        j jVar = new j(1, IntrinsicsKt__IntrinsicsJvmKt.c(continuationImpl));
        jVar.r();
        jVar.t(new t0(k(false, true, new x1(jVar))));
        Object objP2 = jVar.p();
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (objP2 != coroutineSingletons) {
            objP2 = kotlin.l.a;
        }
        return objP2 == coroutineSingletons ? objP2 : kotlin.l.a;
    }

    @Override // kotlin.coroutines.h
    @NotNull
    public final kotlin.coroutines.h plus(@NotNull kotlin.coroutines.h hVar) {
        return kotlin.coroutines.h.a.C0085a.b(hVar, this);
    }

    @Override // kotlinx.coroutines.i1
    @NotNull
    public final CancellationException r() {
        CancellationException jobCancellationException;
        Object objP = P();
        if (!(objP instanceof b)) {
            if (objP instanceof d1) {
                throw new IllegalStateException(("Job is still new or active: " + this).toString());
            }
            if (!(objP instanceof t)) {
                return new JobCancellationException(getClass().getSimpleName().concat(" has completed normally"), null, this);
            }
            Throwable th = ((t) objP).a;
            jobCancellationException = th instanceof CancellationException ? (CancellationException) th : null;
            return jobCancellationException == null ? new JobCancellationException(D(), th, this) : jobCancellationException;
        }
        Throwable thC = ((b) objP).c();
        if (thC == null) {
            throw new IllegalStateException(("Job is still new or active: " + this).toString());
        }
        String strConcat = getClass().getSimpleName().concat(" is cancelling");
        jobCancellationException = thC instanceof CancellationException ? (CancellationException) thC : null;
        if (jobCancellationException == null) {
            if (strConcat == null) {
                strConcat = D();
            }
            jobCancellationException = new JobCancellationException(strConcat, thC, this);
        }
        return jobCancellationException;
    }

    @Override // kotlinx.coroutines.i1
    @NotNull
    public final o s(@NotNull n1 n1Var) {
        return (o) k((1 & 1) == 0, (1 & 2) != 0, new p(n1Var));
    }

    @Override // kotlinx.coroutines.i1
    public final boolean start() {
        int iB0;
        do {
            iB0 = b0(P());
            if (iB0 == 0) {
                return false;
            }
        } while (iB0 != 1);
        return true;
    }

    public final boolean t(d1 d1Var, t1 t1Var, m1 m1Var) {
        char c2;
        o1 o1Var = new o1(m1Var, this, d1Var);
        do {
            LockFreeLinkedListNode lockFreeLinkedListNodeC = t1Var.c();
            if (lockFreeLinkedListNodeC == null) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = LockFreeLinkedListNode.b;
                Object obj = atomicReferenceFieldUpdater.get(t1Var);
                while (true) {
                    lockFreeLinkedListNodeC = (LockFreeLinkedListNode) obj;
                    if (!lockFreeLinkedListNodeC.g()) {
                        break;
                    }
                    obj = atomicReferenceFieldUpdater.get(lockFreeLinkedListNodeC);
                }
            }
            LockFreeLinkedListNode.b.lazySet(m1Var, lockFreeLinkedListNodeC);
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = LockFreeLinkedListNode.a;
            atomicReferenceFieldUpdater2.lazySet(m1Var, t1Var);
            o1Var.c = t1Var;
            while (true) {
                if (atomicReferenceFieldUpdater2.compareAndSet(lockFreeLinkedListNodeC, t1Var, o1Var)) {
                    if (o1Var.a(lockFreeLinkedListNodeC) != null) {
                        c2 = 2;
                        break;
                    }
                    c2 = 1;
                    break;
                }
                if (atomicReferenceFieldUpdater2.get(lockFreeLinkedListNodeC) != t1Var) {
                    c2 = 0;
                    break;
                }
            }
            if (c2 == 1) {
                return true;
            }
        } while (c2 != 2);
        return false;
    }

    @NotNull
    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName() + '{' + c0(P()) + '}');
        sb.append(OssImageUrlStrategy.FIRST_LEVEL_CONCAT);
        sb.append(g0.a(this));
        return sb.toString();
    }

    public void u(@Nullable Object obj) {
    }

    public void v(@Nullable Object obj) {
        u(obj);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0040 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:101:? A[LOOP:2: B:59:0x00b6->B:101:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:18:0x003a A[PHI: r0
      0x003a: PHI (r0v1 java.lang.Object) = (r0v0 java.lang.Object), (r0v12 java.lang.Object) binds: [B:3:0x0008, B:16:0x0036] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:20:0x003e  */
    /* JADX WARN: Code duplicated, block: B:26:0x0059  */
    /* JADX WARN: Code duplicated, block: B:27:0x005b  */
    /* JADX WARN: Code duplicated, block: B:29:0x005e A[Catch: all -> 0x0076, TRY_LEAVE, TryCatch #0 {all -> 0x0076, blocks: (B:24:0x0049, B:29:0x005e, B:32:0x0064, B:40:0x007e, B:36:0x0071, B:39:0x0078), top: B:84:0x0049 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x0064 A[Catch: all -> 0x0076, TRY_ENTER, TryCatch #0 {all -> 0x0076, blocks: (B:24:0x0049, B:29:0x005e, B:32:0x0064, B:40:0x007e, B:36:0x0071, B:39:0x0078), top: B:84:0x0049 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x006f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:36:0x0071 A[Catch: all -> 0x0076, TryCatch #0 {all -> 0x0076, blocks: (B:24:0x0049, B:29:0x005e, B:32:0x0064, B:40:0x007e, B:36:0x0071, B:39:0x0078), top: B:84:0x0049 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x0087  */
    /* JADX WARN: Code duplicated, block: B:45:0x008b  */
    /* JADX WARN: Code duplicated, block: B:49:0x0097  */
    /* JADX WARN: Code duplicated, block: B:51:0x009b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:52:0x009d  */
    /* JADX WARN: Code duplicated, block: B:62:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:67:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:81:0x0109 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:82:0x010a  */
    /* JADX WARN: Code duplicated, block: B:84:0x0049 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:89:0x00f7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:90:0x00cc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:91:0x0048 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:92:0x00b1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:93:0x00be A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:94:0x00df A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:95:0x00dd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:96:0x00aa A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:98:0x0040 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:99:0x0040 A[SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:20:0x003e, please report this as an issue */
    public final boolean w(@Nullable Object obj) {
        Throwable thJ;
        Object objP;
        b bVar;
        boolean z;
        Throwable thC;
        kotlinx.coroutines.internal.c0 c0Var;
        d1 d1Var;
        t1 t1VarO;
        b bVar2;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        Object objD0;
        Object objD1 = p1.a;
        if (N()) {
            do {
                Object objP2 = P();
                if (!(objP2 instanceof d1) || ((objP2 instanceof b) && ((b) objP2).e())) {
                    objD1 = p1.a;
                    break;
                }
                objD1 = d0(objP2, new t(false, J(obj)));
            } while (objD1 == p1.c);
            if (objD1 != p1.b) {
                if (objD1 == p1.a) {
                    thJ = null;
                    loop1: while (true) {
                        objP = P();
                        if (objP instanceof b) {
                            synchronized (objP) {
                                try {
                                    bVar = (b) objP;
                                    bVar.getClass();
                                    if (b.d.get(bVar) == p1.e) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    if (z) {
                                        c0Var = p1.d;
                                    } else {
                                        boolean zD = ((b) objP).d();
                                        if (obj == null || !zD) {
                                            if (thJ == null) {
                                                thJ = J(obj);
                                            }
                                            ((b) objP).a(thJ);
                                        }
                                        thC = zD ? null : ((b) objP).c();
                                        if (thC != null) {
                                            W(((b) objP).a, thC);
                                        }
                                        c0Var = p1.a;
                                    }
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                        } else if (objP instanceof d1) {
                            if (thJ == null) {
                                thJ = J(obj);
                            }
                            d1Var = (d1) objP;
                            if (d1Var.isActive()) {
                                t1VarO = O(d1Var);
                                if (t1VarO == null) {
                                    continue;
                                } else {
                                    bVar2 = new b(t1VarO, thJ);
                                    while (true) {
                                        atomicReferenceFieldUpdater = a;
                                        if (atomicReferenceFieldUpdater.compareAndSet(this, d1Var, bVar2)) {
                                            W(t1VarO, thJ);
                                            c0Var = p1.a;
                                        } else if (atomicReferenceFieldUpdater.get(this) != d1Var) {
                                        }
                                    }
                                }
                            } else {
                                objD0 = d0(objP, new t(false, thJ));
                                if (objD0 != p1.a) {
                                    throw new IllegalStateException(("Cannot happen in " + objP).toString());
                                }
                                if (objD0 != p1.c) {
                                    objD1 = objD0;
                                    break;
                                }
                            }
                        } else {
                            c0Var = p1.d;
                        }
                        objD1 = c0Var;
                        break;
                    }
                }
                if (objD1 != p1.a && objD1 != p1.b) {
                    if (objD1 == p1.d) {
                        return false;
                    }
                    u(objD1);
                    return true;
                }
            }
        } else {
            if (objD1 == p1.a) {
                thJ = null;
                loop1: while (true) {
                    objP = P();
                    if (objP instanceof b) {
                        synchronized (objP) {
                            bVar = (b) objP;
                            bVar.getClass();
                            if (b.d.get(bVar) == p1.e) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (z) {
                                c0Var = p1.d;
                            } else {
                                boolean zD2 = ((b) objP).d();
                                if (obj == null) {
                                    if (thJ == null) {
                                        thJ = J(obj);
                                    }
                                    ((b) objP).a(thJ);
                                } else {
                                    if (thJ == null) {
                                        thJ = J(obj);
                                    }
                                    ((b) objP).a(thJ);
                                }
                                if (zD2) {
                                }
                                if (thC != null) {
                                    W(((b) objP).a, thC);
                                }
                                c0Var = p1.a;
                            }
                        }
                    } else if (objP instanceof d1) {
                        if (thJ == null) {
                            thJ = J(obj);
                        }
                        d1Var = (d1) objP;
                        if (d1Var.isActive()) {
                            t1VarO = O(d1Var);
                            if (t1VarO == null) {
                                continue;
                            } else {
                                bVar2 = new b(t1VarO, thJ);
                                while (true) {
                                    atomicReferenceFieldUpdater = a;
                                    if (atomicReferenceFieldUpdater.compareAndSet(this, d1Var, bVar2)) {
                                        W(t1VarO, thJ);
                                        c0Var = p1.a;
                                    } else if (atomicReferenceFieldUpdater.get(this) != d1Var) {
                                    }
                                }
                            }
                        } else {
                            objD0 = d0(objP, new t(false, thJ));
                            if (objD0 != p1.a) {
                                throw new IllegalStateException(("Cannot happen in " + objP).toString());
                            }
                            if (objD0 != p1.c) {
                                objD1 = objD0;
                                break;
                            }
                        }
                    } else {
                        c0Var = p1.d;
                    }
                    objD1 = c0Var;
                    break;
                }
            }
            if (objD1 != p1.a) {
                if (objD1 == p1.d) {
                    return false;
                }
                u(objD1);
                return true;
            }
        }
        return true;
    }

    public void x(@NotNull CancellationException cancellationException) {
        w(cancellationException);
    }

    @Override // kotlinx.coroutines.i1
    @NotNull
    public final s0 y(@NotNull kv1.l<? super Throwable, kotlin.l> lVar) {
        return k(false, true, lVar);
    }

    public void R(@NotNull CompletionHandlerException completionHandlerException) {
        throw completionHandlerException;
    }
}
