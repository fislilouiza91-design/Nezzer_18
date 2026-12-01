package kotlinx.coroutines.selects;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.PublishedApi;
import kotlin.collections.y;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmName;
import kotlin.jvm.Volatile;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.internal.a0;
import kotlinx.coroutines.internal.c0;
import kotlinx.coroutines.s0;
import kv1.p;
import kv1.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@PublishedApi
@SourceDebugExtension({"SMAP\nSelect.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Select.kt\nkotlinx/coroutines/selects/SelectImplementation\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n+ 5 CompletionHandler.kt\nkotlinx/coroutines/CompletionHandlerKt\n+ 6 StackTraceRecovery.kt\nkotlinx/coroutines/internal/StackTraceRecoveryKt\n*L\n1#1,873:1\n1#2:874\n2624#3,3:875\n1855#3,2:888\n1855#3,2:896\n1855#3,2:898\n314#4,9:878\n323#4,2:890\n19#5:887\n153#6,4:892\n*S KotlinDebug\n*F\n+ 1 Select.kt\nkotlinx/coroutines/selects/SelectImplementation\n*L\n505#1:875,3\n569#1:888,2\n726#1:896,2\n751#1:898,2\n545#1:878,9\n545#1:890,2\n561#1:887\n711#1:892,4\n*E\n"})
public class h<R> extends kotlinx.coroutines.h implements j<R> {

    @NotNull
    public static final AtomicReferenceFieldUpdater f = AtomicReferenceFieldUpdater.newUpdater(h.class, Object.class, "state");

    @NotNull
    public final kotlin.coroutines.h a;

    @Nullable
    public Object c;

    @Volatile
    @Nullable
    private volatile Object state = SelectKt.b;

    @Nullable
    public ArrayList b = new ArrayList(2);
    public int d = -1;

    @Nullable
    public Object e = SelectKt.e;

    @SourceDebugExtension({"SMAP\nSelect.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Select.kt\nkotlinx/coroutines/selects/SelectImplementation$ClauseData\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,873:1\n1#2:874\n*E\n"})
    public final class a {

        @JvmField
        @NotNull
        public final Object a;

        @NotNull
        public final q<Object, i<?>, Object, kotlin.l> b;

        @NotNull
        public final q<Object, Object, Object, Object> c;

        @Nullable
        public final c0 d;

        @NotNull
        public final kotlin.c e;

        @JvmField
        @Nullable
        public final q<i<?>, Object, Object, kv1.l<Throwable, kotlin.l>> f;

        @JvmField
        @Nullable
        public Object g;

        @JvmField
        public int h = -1;

        public a(@NotNull Object obj, @NotNull q qVar, @Nullable q qVar2, @NotNull c0 c0Var, @Nullable kotlin.c cVar, q qVar3) {
            this.a = obj;
            this.b = qVar;
            this.c = qVar2;
            this.d = c0Var;
            this.e = cVar;
            this.f = qVar3;
        }

        public final void a() {
            Object obj = this.g;
            if (obj instanceof a0) {
                ((a0) obj).g(this.h, h.this.a);
                return;
            }
            s0 s0Var = obj instanceof s0 ? (s0) obj : null;
            if (s0Var != null) {
                s0Var.dispose();
            }
        }
    }

    public h(@NotNull kotlin.coroutines.h hVar) {
        this.a = hVar;
    }

    @Override // kotlinx.coroutines.h2
    public final void a(@NotNull a0<?> a0Var, int i) {
        this.c = a0Var;
        this.d = i;
    }

    @Override // kotlinx.coroutines.selects.i
    public final void b(@Nullable Object obj) {
        this.e = obj;
    }

    @Override // kotlinx.coroutines.selects.i
    public final void c(@NotNull s0 s0Var) {
        this.c = s0Var;
    }

    @Override // kotlinx.coroutines.selects.i
    public final boolean d(@NotNull Object obj, @Nullable Object obj2) {
        return l(obj, obj2) == 0;
    }

    @Override // kotlinx.coroutines.h
    public final void e(@Nullable Throwable th) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == SelectKt.c) {
                return;
            }
            c0 c0Var = SelectKt.d;
            do {
                if (atomicReferenceFieldUpdater.compareAndSet(this, obj, c0Var)) {
                    ArrayList arrayList = this.b;
                    if (arrayList == null) {
                        return;
                    }
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        ((a) it.next()).a();
                    }
                    this.e = SelectKt.e;
                    this.b = null;
                    return;
                }
            } while (atomicReferenceFieldUpdater.get(this) == obj);
        }
    }

    public final Object f(ContinuationImpl continuationImpl) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f;
        Object obj = atomicReferenceFieldUpdater.get(this);
        kotlin.jvm.internal.i.d(obj, "null cannot be cast to non-null type kotlinx.coroutines.selects.SelectImplementation.ClauseData<R of kotlinx.coroutines.selects.SelectImplementation>");
        a aVar = (a) obj;
        Object obj2 = this.e;
        ArrayList<a> arrayList = this.b;
        if (arrayList != null) {
            for (a aVar2 : arrayList) {
                if (aVar2 != aVar) {
                    aVar2.a();
                }
            }
            atomicReferenceFieldUpdater.set(this, SelectKt.c);
            this.e = SelectKt.e;
            this.b = null;
        }
        Object objInvoke = aVar.c.invoke(aVar.a, aVar.d, obj2);
        aVar.getClass();
        c0 c0Var = SelectKt.f;
        kotlin.c cVar = aVar.e;
        return aVar.d == c0Var ? ((kv1.l) cVar).invoke(continuationImpl) : ((p) cVar).invoke(objInvoke, continuationImpl);
    }

    @PublishedApi
    @Nullable
    public Object g(@NotNull kotlin.coroutines.e<? super R> eVar) {
        return f.get(this) instanceof a ? f((ContinuationImpl) eVar) : h((ContinuationImpl) eVar);
    }

    @Override // kotlinx.coroutines.selects.i
    @NotNull
    public final kotlin.coroutines.h getContext() {
        return this.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object h(ContinuationImpl continuationImpl) throws Throwable {
        SelectImplementation$doSelectSuspend$1 selectImplementation$doSelectSuspend$1;
        h<R> hVar;
        if (continuationImpl instanceof SelectImplementation$doSelectSuspend$1) {
            selectImplementation$doSelectSuspend$1 = (SelectImplementation$doSelectSuspend$1) continuationImpl;
            int i = selectImplementation$doSelectSuspend$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                selectImplementation$doSelectSuspend$1.label = i - Integer.MIN_VALUE;
            } else {
                selectImplementation$doSelectSuspend$1 = new SelectImplementation$doSelectSuspend$1(this, continuationImpl);
            }
        } else {
            selectImplementation$doSelectSuspend$1 = new SelectImplementation$doSelectSuspend$1(this, continuationImpl);
        }
        Object obj = selectImplementation$doSelectSuspend$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = selectImplementation$doSelectSuspend$1.label;
        if (i2 == 0) {
            kotlin.g.b(obj);
            selectImplementation$doSelectSuspend$1.L$0 = this;
            selectImplementation$doSelectSuspend$1.label = 1;
            kotlinx.coroutines.j jVar = new kotlinx.coroutines.j(1, IntrinsicsKt__IntrinsicsJvmKt.c(selectImplementation$doSelectSuspend$1));
            jVar.r();
            loop0: while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f;
                Object obj2 = atomicReferenceFieldUpdater.get(this);
                c0 c0Var = SelectKt.b;
                if (obj2 == c0Var) {
                    do {
                        if (atomicReferenceFieldUpdater.compareAndSet(this, obj2, jVar)) {
                            jVar.t(this);
                            break loop0;
                        }
                    } while (atomicReferenceFieldUpdater.get(this) == obj2);
                } else {
                    if (!(obj2 instanceof List)) {
                        if (!(obj2 instanceof a)) {
                            throw new IllegalStateException(("unexpected state: " + obj2).toString());
                        }
                        kotlin.l lVar = kotlin.l.a;
                        a aVar = (a) obj2;
                        Object obj3 = this.e;
                        q<i<?>, Object, Object, kv1.l<Throwable, kotlin.l>> qVar = aVar.f;
                        jVar.g(lVar, qVar != null ? qVar.invoke(this, aVar.d, obj3) : null);
                        break;
                    }
                    do {
                        if (atomicReferenceFieldUpdater.compareAndSet(this, obj2, c0Var)) {
                            Iterator it = ((Iterable) obj2).iterator();
                            while (it.hasNext()) {
                                h<R>.a aVarI = i(it.next());
                                kotlin.jvm.internal.i.c(aVarI);
                                aVarI.g = null;
                                aVarI.h = -1;
                                k(aVarI, true);
                            }
                            break;
                        }
                    } while (atomicReferenceFieldUpdater.get(this) == obj2);
                }
            }
            Object objP = jVar.p();
            if (objP != CoroutineSingletons.COROUTINE_SUSPENDED) {
                objP = kotlin.l.a;
            }
            if (objP != coroutineSingletons) {
                hVar = this;
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.g.b(obj);
            return obj;
        }
        hVar = (h) selectImplementation$doSelectSuspend$1.L$0;
        kotlin.g.b(obj);
        selectImplementation$doSelectSuspend$1.L$0 = null;
        selectImplementation$doSelectSuspend$1.label = 2;
        Object objF = hVar.f(selectImplementation$doSelectSuspend$1);
        return objF == coroutineSingletons ? coroutineSingletons : objF;
    }

    public final h<R>.a i(Object obj) {
        ArrayList arrayList = this.b;
        Object obj2 = null;
        if (arrayList == null) {
            return null;
        }
        for (Object obj3 : arrayList) {
            if (((a) obj3).a == obj) {
                obj2 = obj3;
                break;
            }
        }
        h<R>.a aVar = (a) obj2;
        if (aVar != null) {
            return aVar;
        }
        throw new IllegalStateException(("Clause with object " + obj + " is not found").toString());
    }

    @Override // kv1.l
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        e((Throwable) obj);
        return kotlin.l.a;
    }

    public <Q> void j(@NotNull e eVar, @NotNull p<? super Q, ? super kotlin.coroutines.e<? super R>, ? extends Object> pVar) {
        k(new a(eVar.d(), eVar.a(), eVar.c(), null, pVar, eVar.b()), false);
    }

    @JvmName(name = "register")
    public final void k(@NotNull h<R>.a aVar, boolean z) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f;
        if (atomicReferenceFieldUpdater.get(this) instanceof a) {
            return;
        }
        Object obj = aVar.a;
        if (!z) {
            ArrayList arrayList = this.b;
            kotlin.jvm.internal.i.c(arrayList);
            if (!arrayList.isEmpty()) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    if (((a) it.next()).a == obj) {
                        throw new IllegalStateException(com.alibaba.fastjson.serializer.a.c(obj, "Cannot use select clauses on the same object: ").toString());
                    }
                }
            }
        }
        aVar.b.invoke(obj, this, aVar.d);
        if (this.e != SelectKt.e) {
            atomicReferenceFieldUpdater.set(this, aVar);
            return;
        }
        if (!z) {
            ArrayList arrayList2 = this.b;
            kotlin.jvm.internal.i.c(arrayList2);
            arrayList2.add(aVar);
        }
        aVar.g = this.c;
        aVar.h = this.d;
        this.c = null;
        this.d = -1;
    }

    public final int l(Object obj, Object obj2) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f;
            Object obj3 = atomicReferenceFieldUpdater.get(this);
            boolean z = false;
            if (obj3 instanceof kotlinx.coroutines.i) {
                h<R>.a aVarI = i(obj);
                if (aVarI != null) {
                    q<i<?>, Object, Object, kv1.l<Throwable, kotlin.l>> qVar = aVarI.f;
                    kv1.l<Throwable, kotlin.l> lVarInvoke = qVar != null ? qVar.invoke(this, aVarI.d, obj2) : null;
                    do {
                        if (atomicReferenceFieldUpdater.compareAndSet(this, obj3, aVarI)) {
                            kotlinx.coroutines.i iVar = (kotlinx.coroutines.i) obj3;
                            this.e = obj2;
                            q<Object, Object, Object, Object> qVar2 = SelectKt.a;
                            c0 c0VarE = iVar.e(kotlin.l.a, lVarInvoke);
                            if (c0VarE == null) {
                                this.e = null;
                                return 2;
                            }
                            iVar.q(c0VarE);
                            return 0;
                        }
                    } while (atomicReferenceFieldUpdater.get(this) == obj3);
                } else {
                    continue;
                }
            } else {
                if (kotlin.jvm.internal.i.a(obj3, SelectKt.c) ? true : obj3 instanceof a) {
                    return 3;
                }
                if (kotlin.jvm.internal.i.a(obj3, SelectKt.d)) {
                    return 2;
                }
                if (kotlin.jvm.internal.i.a(obj3, SelectKt.b)) {
                    List listB = kotlin.collections.q.b(obj);
                    do {
                        if (atomicReferenceFieldUpdater.compareAndSet(this, obj3, listB)) {
                            z = true;
                            break;
                        }
                    } while (atomicReferenceFieldUpdater.get(this) == obj3);
                    if (z) {
                        return 1;
                    }
                } else {
                    if (!(obj3 instanceof List)) {
                        throw new IllegalStateException(("Unexpected state: " + obj3).toString());
                    }
                    ArrayList arrayListW = y.W((Collection) obj3, obj);
                    do {
                        if (atomicReferenceFieldUpdater.compareAndSet(this, obj3, arrayListW)) {
                            z = true;
                            break;
                        }
                    } while (atomicReferenceFieldUpdater.get(this) == obj3);
                    if (z) {
                        return 1;
                    }
                }
            }
        }
    }
}
