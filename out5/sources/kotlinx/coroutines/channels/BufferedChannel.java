package kotlinx.coroutines.channels;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Result;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.Volatile;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.w;
import kotlinx.coroutines.h2;
import kotlinx.coroutines.internal.StackTraceRecoveryKt;
import kotlinx.coroutines.internal.a0;
import kotlinx.coroutines.internal.b0;
import kotlinx.coroutines.internal.c0;
import kotlinx.coroutines.selects.SelectKt;
import kotlinx.coroutines.selects.TrySelectDetailedResult;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nBufferedChannel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BufferedChannel.kt\nkotlinx/coroutines/channels/BufferedChannel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 BufferedChannel.kt\nkotlinx/coroutines/channels/BufferedChannelKt\n+ 4 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n+ 5 DispatchedTask.kt\nkotlinx/coroutines/DispatchedTaskKt\n+ 6 StackTraceRecovery.kt\nkotlinx/coroutines/internal/StackTraceRecoveryKt\n+ 7 BufferedChannel.kt\nkotlinx/coroutines/channels/BufferedChannel$sendImpl$1\n+ 8 BufferedChannel.kt\nkotlinx/coroutines/channels/BufferedChannel$receiveImpl$1\n+ 9 InlineList.kt\nkotlinx/coroutines/internal/InlineList\n+ 10 ConcurrentLinkedList.kt\nkotlinx/coroutines/internal/ConcurrentLinkedListKt\n+ 11 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,3055:1\n273#1,6:3058\n280#1,68:3065\n374#1,18:3156\n244#1:3174\n269#1,10:3175\n280#1,48:3186\n395#1:3234\n334#1,14:3235\n399#1,3:3250\n244#1:3263\n269#1,10:3264\n280#1,68:3275\n244#1:3353\n269#1,10:3354\n280#1,68:3365\n244#1:3437\n269#1,10:3438\n280#1,68:3449\n886#1,52:3519\n964#1,8:3575\n858#1:3583\n882#1,33:3584\n974#1:3617\n916#1,14:3618\n935#1,3:3633\n979#1,6:3636\n886#1,52:3650\n964#1,8:3706\n858#1:3714\n882#1,33:3715\n974#1:3748\n916#1,14:3749\n935#1,3:3764\n979#1,6:3767\n858#1:3782\n882#1,48:3783\n935#1,3:3832\n858#1:3835\n882#1,48:3836\n935#1,3:3885\n244#1:3897\n269#1,10:3898\n280#1,68:3909\n858#1:3978\n882#1,48:3979\n935#1,3:4028\n1#2:3056\n3038#3:3057\n3038#3:3064\n3038#3:3185\n3038#3:3274\n3038#3:3364\n3038#3:3436\n3038#3:3448\n3038#3:3518\n3038#3:3781\n3038#3:3888\n3038#3:3889\n3052#3:3890\n3052#3:3891\n3051#3:3892\n3051#3:3893\n3051#3:3894\n3052#3:3895\n3051#3:3896\n3038#3:3908\n3039#3:4031\n3038#3:4032\n3038#3:4033\n3038#3:4034\n3039#3:4035\n3038#3:4036\n3039#3:4059\n3038#3:4060\n3038#3:4061\n3039#3:4062\n3038#3:4112\n3039#3:4113\n3039#3:4114\n3039#3:4132\n3039#3:4133\n314#4,9:3133\n323#4,2:3150\n332#4,4:3152\n336#4,8:3253\n314#4,9:3344\n323#4,2:3434\n332#4,4:3571\n336#4,8:3642\n332#4,4:3702\n336#4,8:3773\n220#5:3142\n221#5:3145\n220#5:3146\n221#5:3149\n61#6,2:3143\n61#6,2:3147\n61#6,2:3261\n269#7:3249\n269#7:3343\n269#7:3433\n269#7:3517\n269#7:3977\n882#8:3632\n882#8:3763\n882#8:3831\n882#8:3884\n882#8:4027\n37#9,11:4037\n37#9,11:4048\n72#10,3:4063\n46#10,8:4066\n72#10,3:4074\n46#10,8:4077\n46#10,8:4085\n72#10,3:4093\n46#10,8:4096\n46#10,8:4104\n766#11:4115\n857#11,2:4116\n2310#11,14:4118\n766#11:4134\n857#11,2:4135\n2310#11,14:4137\n766#11:4151\n857#11,2:4152\n2310#11,14:4154\n*S KotlinDebug\n*F\n+ 1 BufferedChannel.kt\nkotlinx/coroutines/channels/BufferedChannel\n*L\n113#1:3058,6\n113#1:3065,68\n154#1:3156,18\n154#1:3174\n154#1:3175,10\n154#1:3186,48\n154#1:3234\n154#1:3235,14\n154#1:3250,3\n194#1:3263\n194#1:3264,10\n194#1:3275,68\n225#1:3353\n225#1:3354,10\n225#1:3365,68\n391#1:3437\n391#1:3438,10\n391#1:3449,68\n667#1:3519,52\n696#1:3575,8\n696#1:3583\n696#1:3584,33\n696#1:3617\n696#1:3618,14\n696#1:3633,3\n696#1:3636,6\n732#1:3650,52\n748#1:3706,8\n748#1:3714\n748#1:3715,33\n748#1:3748\n748#1:3749,14\n748#1:3764,3\n748#1:3767,6\n781#1:3782\n781#1:3783,48\n781#1:3832,3\n971#1:3835\n971#1:3836,48\n971#1:3885,3\n1464#1:3897\n1464#1:3898,10\n1464#1:3909,68\n1512#1:3978\n1512#1:3979,48\n1512#1:4028,3\n70#1:3057\n113#1:3064\n154#1:3185\n194#1:3274\n225#1:3364\n278#1:3436\n391#1:3448\n606#1:3518\n771#1:3781\n1007#1:3888\n1056#1:3889\n1374#1:3890\n1376#1:3891\n1406#1:3892\n1416#1:3893\n1425#1:3894\n1426#1:3895\n1433#1:3896\n1464#1:3908\n1865#1:4031\n1867#1:4032\n1869#1:4033\n1882#1:4034\n1893#1:4035\n1894#1:4036\n2196#1:4059\n2209#1:4060\n2219#1:4061\n2222#1:4062\n2539#1:4112\n2541#1:4113\n2566#1:4114\n2628#1:4132\n2629#1:4133\n134#1:3133,9\n134#1:3150,2\n153#1:3152,4\n153#1:3253,8\n221#1:3344,9\n221#1:3434,2\n695#1:3571,4\n695#1:3642,8\n746#1:3702,4\n746#1:3773,8\n138#1:3142\n138#1:3145\n141#1:3146\n141#1:3149\n138#1:3143,2\n141#1:3147,2\n183#1:3261,2\n154#1:3249\n194#1:3343\n225#1:3433\n391#1:3517\n1464#1:3977\n696#1:3632\n748#1:3763\n781#1:3831\n971#1:3884\n1512#1:4027\n2098#1:4037,11\n2153#1:4048,11\n2361#1:4063,3\n2361#1:4066,8\n2416#1:4074,3\n2416#1:4077,8\n2435#1:4085,8\n2465#1:4093,3\n2465#1:4096,8\n2526#1:4104,8\n2575#1:4115\n2575#1:4116,2\n2576#1:4118,14\n2640#1:4134\n2640#1:4135,2\n2641#1:4137,14\n2681#1:4151\n2681#1:4152,2\n2682#1:4154,14\n*E\n"})
public class BufferedChannel<E> implements c<E> {

    @NotNull
    public static final AtomicLongFieldUpdater c = AtomicLongFieldUpdater.newUpdater(BufferedChannel.class, "sendersAndCloseStatus");

    @NotNull
    public static final AtomicLongFieldUpdater d = AtomicLongFieldUpdater.newUpdater(BufferedChannel.class, "receivers");

    @NotNull
    public static final AtomicLongFieldUpdater e = AtomicLongFieldUpdater.newUpdater(BufferedChannel.class, "bufferEnd");

    @NotNull
    public static final AtomicLongFieldUpdater f = AtomicLongFieldUpdater.newUpdater(BufferedChannel.class, "completedExpandBuffersAndPauseFlag");

    @NotNull
    public static final AtomicReferenceFieldUpdater g = AtomicReferenceFieldUpdater.newUpdater(BufferedChannel.class, Object.class, "sendSegment");

    @NotNull
    public static final AtomicReferenceFieldUpdater h = AtomicReferenceFieldUpdater.newUpdater(BufferedChannel.class, Object.class, "receiveSegment");

    @NotNull
    public static final AtomicReferenceFieldUpdater i = AtomicReferenceFieldUpdater.newUpdater(BufferedChannel.class, Object.class, "bufferEndSegment");

    @NotNull
    public static final AtomicReferenceFieldUpdater j = AtomicReferenceFieldUpdater.newUpdater(BufferedChannel.class, Object.class, "_closeCause");

    @NotNull
    public static final AtomicReferenceFieldUpdater k = AtomicReferenceFieldUpdater.newUpdater(BufferedChannel.class, Object.class, "closeHandler");

    @Volatile
    @Nullable
    private volatile Object _closeCause;
    public final int a;

    @Nullable
    public final kv1.q<kotlinx.coroutines.selects.i<?>, Object, Object, kv1.l<Throwable, kotlin.l>> b;

    @Volatile
    private volatile long bufferEnd;

    @Volatile
    @Nullable
    private volatile Object bufferEndSegment;

    @Volatile
    @Nullable
    private volatile Object closeHandler;

    @Volatile
    private volatile long completedExpandBuffersAndPauseFlag;

    @Volatile
    @Nullable
    private volatile Object receiveSegment;

    @Volatile
    private volatile long receivers;

    @Volatile
    @Nullable
    private volatile Object sendSegment;

    @Volatile
    private volatile long sendersAndCloseStatus;

    @SourceDebugExtension({"SMAP\nBufferedChannel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BufferedChannel.kt\nkotlinx/coroutines/channels/BufferedChannel$BufferedChannelIterator\n+ 2 BufferedChannel.kt\nkotlinx/coroutines/channels/BufferedChannel\n+ 3 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n+ 4 BufferedChannel.kt\nkotlinx/coroutines/channels/BufferedChannel$receiveImpl$1\n+ 5 StackTraceRecovery.kt\nkotlinx/coroutines/internal/StackTraceRecoveryKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,3055:1\n886#2,52:3056\n964#2,8:3112\n858#2:3120\n882#2,33:3121\n974#2:3154\n916#2,14:3155\n935#2,3:3170\n979#2,6:3173\n332#3,4:3108\n336#3,8:3179\n882#4:3169\n61#5,2:3187\n61#5,2:3190\n1#6:3189\n*S KotlinDebug\n*F\n+ 1 BufferedChannel.kt\nkotlinx/coroutines/channels/BufferedChannel$BufferedChannelIterator\n*L\n1590#1:3056,52\n1627#1:3112,8\n1627#1:3120\n1627#1:3121,33\n1627#1:3154\n1627#1:3155,14\n1627#1:3170,3\n1627#1:3173,6\n1625#1:3108,4\n1625#1:3179,8\n1627#1:3169\n1663#1:3187,2\n1708#1:3190,2\n*E\n"})
    public final class a implements e<E>, h2 {

        @Nullable
        public Object a = kotlinx.coroutines.channels.b.p;

        @Nullable
        public kotlinx.coroutines.j<? super Boolean> b;

        public a() {
        }

        @Override // kotlinx.coroutines.h2
        public final void a(@NotNull a0<?> a0Var, int i) {
            kotlinx.coroutines.j<? super Boolean> jVar = this.b;
            if (jVar != null) {
                jVar.a(a0Var, i);
            }
        }

        @Override // kotlinx.coroutines.channels.e
        @Nullable
        public final Object b(@NotNull kotlin.coroutines.e<? super Boolean> eVar) throws Throwable {
            h<E> hVarU;
            Boolean bool;
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = BufferedChannel.h;
            BufferedChannel<E> bufferedChannel = BufferedChannel.this;
            h<E> hVar = (h) atomicReferenceFieldUpdater.get(bufferedChannel);
            while (!bufferedChannel.B()) {
                long andIncrement = BufferedChannel.d.getAndIncrement(bufferedChannel);
                long j = kotlinx.coroutines.channels.b.b;
                long j2 = andIncrement / j;
                int i = (int) (andIncrement % j);
                if (hVar.c != j2) {
                    hVarU = bufferedChannel.u(j2, hVar);
                    if (hVarU == null) {
                        continue;
                    }
                } else {
                    hVarU = hVar;
                }
                Object objO = bufferedChannel.O(hVarU, i, null, andIncrement);
                BufferedChannel<E> bufferedChannel2 = bufferedChannel;
                c0 c0Var = kotlinx.coroutines.channels.b.m;
                if (objO == c0Var) {
                    throw new IllegalStateException("unreachable");
                }
                c0 c0Var2 = kotlinx.coroutines.channels.b.o;
                if (objO != c0Var2) {
                    if (objO != kotlinx.coroutines.channels.b.n) {
                        hVarU.a();
                        this.a = objO;
                        return Boolean.TRUE;
                    }
                    BufferedChannel<E> bufferedChannel3 = BufferedChannel.this;
                    kotlinx.coroutines.j<? super Boolean> jVarA = kotlinx.coroutines.l.a(IntrinsicsKt__IntrinsicsJvmKt.c(eVar));
                    try {
                        this.b = jVarA;
                        Object objO2 = bufferedChannel3.O(hVarU, i, this, andIncrement);
                        if (objO2 != c0Var) {
                            if (objO2 == c0Var2) {
                                if (andIncrement < bufferedChannel3.y()) {
                                    hVarU.a();
                                }
                                h<E> hVar2 = (h) BufferedChannel.h.get(bufferedChannel3);
                                while (true) {
                                    if (bufferedChannel3.B()) {
                                        kotlinx.coroutines.j<? super Boolean> jVar = this.b;
                                        kotlin.jvm.internal.i.c(jVar);
                                        this.b = null;
                                        this.a = kotlinx.coroutines.channels.b.l;
                                        Throwable thV = bufferedChannel2.v();
                                        if (thV != null) {
                                            jVar.resumeWith(Result.m42constructorimpl(kotlin.g.a(thV)));
                                            break;
                                        }
                                        jVar.resumeWith(Result.m42constructorimpl(Boolean.FALSE));
                                        break;
                                    }
                                    long andIncrement2 = BufferedChannel.d.getAndIncrement(bufferedChannel3);
                                    long j3 = kotlinx.coroutines.channels.b.b;
                                    long j4 = andIncrement2 / j3;
                                    int i2 = (int) (andIncrement2 % j3);
                                    if (hVar2.c != j4) {
                                        h<E> hVarU2 = bufferedChannel3.u(j4, hVar2);
                                        if (hVarU2 != null) {
                                            hVar2 = hVarU2;
                                        }
                                    }
                                    Object objO3 = bufferedChannel3.O(hVar2, i2, this, andIncrement2);
                                    if (objO3 == kotlinx.coroutines.channels.b.m) {
                                        a(hVar2, i2);
                                        break;
                                    }
                                    if (objO3 == kotlinx.coroutines.channels.b.o) {
                                        if (andIncrement2 < bufferedChannel3.y()) {
                                            hVar2.a();
                                        }
                                    } else {
                                        if (objO3 == kotlinx.coroutines.channels.b.n) {
                                            throw new IllegalStateException("unexpected");
                                        }
                                        hVar2.a();
                                        this.a = objO3;
                                        this.b = null;
                                        bool = Boolean.TRUE;
                                    }
                                }
                            } else {
                                hVarU.a();
                                this.a = objO2;
                                this.b = null;
                                bool = Boolean.TRUE;
                            }
                            jVarA.g(bool, null);
                            break;
                        }
                        a(hVarU, i);
                        Object objP = jVarA.p();
                        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                        return objP;
                    } catch (Throwable th) {
                        jVarA.x();
                        throw th;
                    }
                }
                if (andIncrement < bufferedChannel2.y()) {
                    hVarU.a();
                }
                hVar = hVarU;
                bufferedChannel = bufferedChannel2;
            }
            this.a = kotlinx.coroutines.channels.b.l;
            Throwable thV2 = bufferedChannel.v();
            if (thV2 == null) {
                return Boolean.FALSE;
            }
            throw StackTraceRecoveryKt.recoverStackTrace(thV2);
        }

        @Override // kotlinx.coroutines.channels.e
        public final E next() throws Throwable {
            E e = (E) this.a;
            c0 c0Var = kotlinx.coroutines.channels.b.p;
            if (e == c0Var) {
                throw new IllegalStateException("`hasNext()` has not been invoked");
            }
            this.a = c0Var;
            if (e != kotlinx.coroutines.channels.b.l) {
                return e;
            }
            AtomicLongFieldUpdater atomicLongFieldUpdater = BufferedChannel.c;
            throw StackTraceRecoveryKt.recoverStackTrace(BufferedChannel.this.w());
        }
    }

    public static final class b implements h2 {

        @NotNull
        public final kotlinx.coroutines.j a;
        public final /* synthetic */ kotlinx.coroutines.j<Boolean> b;

        public b(@NotNull kotlinx.coroutines.j jVar) {
            this.a = jVar;
            this.b = jVar;
        }

        @Override // kotlinx.coroutines.h2
        public final void a(@NotNull a0<?> a0Var, int i) {
            this.b.a(a0Var, i);
        }
    }

    public BufferedChannel(int i2) {
        this.a = i2;
        if (i2 < 0) {
            throw new IllegalArgumentException(androidx.core.os.l.c(i2, "Invalid channel capacity: ", ", should be >=0").toString());
        }
        h<Object> hVar = kotlinx.coroutines.channels.b.a;
        this.bufferEnd = i2 != 0 ? i2 != Integer.MAX_VALUE ? i2 : Long.MAX_VALUE : 0L;
        this.completedExpandBuffersAndPauseFlag = e.get(this);
        h<Object> hVar2 = new h<>(0L, null, this, 3);
        this.sendSegment = hVar2;
        this.receiveSegment = hVar2;
        if (E()) {
            hVar2 = kotlinx.coroutines.channels.b.a;
            kotlin.jvm.internal.i.d(hVar2, "null cannot be cast to non-null type kotlinx.coroutines.channels.ChannelSegment<E of kotlinx.coroutines.channels.BufferedChannel>");
        }
        this.bufferEndSegment = hVar2;
        this.b = null;
        this._closeCause = kotlinx.coroutines.channels.b.s;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public static Object H(BufferedChannel bufferedChannel, ContinuationImpl continuationImpl) throws Throwable {
        BufferedChannel$receiveCatching$1 bufferedChannel$receiveCatching$1;
        h<E> hVar;
        if (continuationImpl instanceof BufferedChannel$receiveCatching$1) {
            bufferedChannel$receiveCatching$1 = (BufferedChannel$receiveCatching$1) continuationImpl;
            int i2 = bufferedChannel$receiveCatching$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                bufferedChannel$receiveCatching$1.label = i2 - Integer.MIN_VALUE;
            } else {
                bufferedChannel$receiveCatching$1 = new BufferedChannel$receiveCatching$1(bufferedChannel, continuationImpl);
            }
        } else {
            bufferedChannel$receiveCatching$1 = new BufferedChannel$receiveCatching$1(bufferedChannel, continuationImpl);
        }
        BufferedChannel$receiveCatching$1 bufferedChannel$receiveCatching$2 = bufferedChannel$receiveCatching$1;
        Object obj = bufferedChannel$receiveCatching$2.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = bufferedChannel$receiveCatching$2.label;
        if (i3 != 0) {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.g.b(obj);
            return ((g) obj).a;
        }
        kotlin.g.b(obj);
        h<E> hVar2 = (h) h.get(bufferedChannel);
        while (!bufferedChannel.B()) {
            long andIncrement = d.getAndIncrement(bufferedChannel);
            long j2 = kotlinx.coroutines.channels.b.b;
            long j3 = andIncrement / j2;
            int i4 = (int) (andIncrement % j2);
            if (hVar2.c != j3) {
                h<E> hVarU = bufferedChannel.u(j3, hVar2);
                if (hVarU == null) {
                    continue;
                } else {
                    hVar = hVarU;
                }
            } else {
                hVar = hVar2;
            }
            BufferedChannel bufferedChannel2 = bufferedChannel;
            Object objO = bufferedChannel2.O(hVar, i4, null, andIncrement);
            if (objO == kotlinx.coroutines.channels.b.m) {
                throw new IllegalStateException("unexpected");
            }
            if (objO != kotlinx.coroutines.channels.b.o) {
                if (objO != kotlinx.coroutines.channels.b.n) {
                    hVar.a();
                    return objO;
                }
                bufferedChannel$receiveCatching$2.label = 1;
                Object objI = bufferedChannel2.I(hVar, i4, andIncrement, bufferedChannel$receiveCatching$2);
                return objI == coroutineSingletons ? coroutineSingletons : objI;
            }
            if (andIncrement < bufferedChannel2.y()) {
                hVar.a();
            }
            bufferedChannel = bufferedChannel2;
            hVar2 = hVar;
        }
        return new g.a(bufferedChannel.v());
    }

    public static final h c(BufferedChannel bufferedChannel, long j2, h hVar) {
        Object objA;
        BufferedChannel bufferedChannel2;
        bufferedChannel.getClass();
        h<Object> hVar2 = kotlinx.coroutines.channels.b.a;
        BufferedChannelKt$createSegmentFunction$1 bufferedChannelKt$createSegmentFunction$1 = BufferedChannelKt$createSegmentFunction$1.INSTANCE;
        loop0: while (true) {
            objA = kotlinx.coroutines.internal.d.a(hVar, j2, bufferedChannelKt$createSegmentFunction$1);
            if (!b0.b(objA)) {
                a0 a0VarA = b0.a(objA);
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = g;
                    a0 a0Var = (a0) atomicReferenceFieldUpdater.get(bufferedChannel);
                    if (a0Var.c >= a0VarA.c) {
                        break loop0;
                    }
                    if (!a0VarA.i()) {
                        break;
                    }
                    do {
                        if (atomicReferenceFieldUpdater.compareAndSet(bufferedChannel, a0Var, a0VarA)) {
                            if (!a0Var.e()) {
                                break loop0;
                            }
                            a0Var.d();
                            break loop0;
                        }
                    } while (atomicReferenceFieldUpdater.get(bufferedChannel) == a0Var);
                    if (a0VarA.e()) {
                        a0VarA.d();
                    }
                }
            } else {
                break;
            }
        }
        boolean zB = b0.b(objA);
        AtomicLongFieldUpdater atomicLongFieldUpdater = d;
        if (zB) {
            bufferedChannel.C();
            if (hVar.c * ((long) kotlinx.coroutines.channels.b.b) < atomicLongFieldUpdater.get(bufferedChannel)) {
                hVar.a();
                return null;
            }
        } else {
            h hVar3 = (h) b0.a(objA);
            long j3 = hVar3.c;
            if (j3 <= j2) {
                return hVar3;
            }
            long j4 = ((long) kotlinx.coroutines.channels.b.b) * j3;
            while (true) {
                AtomicLongFieldUpdater atomicLongFieldUpdater2 = c;
                long j5 = atomicLongFieldUpdater2.get(bufferedChannel);
                long j6 = 1152921504606846975L & j5;
                if (j6 >= j4) {
                    bufferedChannel2 = bufferedChannel;
                    break;
                }
                bufferedChannel2 = bufferedChannel;
                if (atomicLongFieldUpdater2.compareAndSet(bufferedChannel2, j5, j6 + (((long) ((int) (j5 >> 60))) << 60))) {
                    break;
                }
                bufferedChannel = bufferedChannel2;
            }
            if (j3 * ((long) kotlinx.coroutines.channels.b.b) < atomicLongFieldUpdater.get(bufferedChannel2)) {
                hVar3.a();
            }
        }
        return null;
    }

    public static final void e(BufferedChannel bufferedChannel, Object obj, kotlinx.coroutines.j jVar) {
        bufferedChannel.getClass();
        jVar.resumeWith(Result.m42constructorimpl(kotlin.g.a(bufferedChannel.x())));
    }

    public static final void g(BufferedChannel bufferedChannel, h2 h2Var, h hVar, int i2) {
        bufferedChannel.getClass();
        h2Var.a(hVar, i2 + kotlinx.coroutines.channels.b.b);
    }

    public static final void h(BufferedChannel bufferedChannel, kotlinx.coroutines.selects.i iVar) {
        h<E> hVar;
        bufferedChannel.getClass();
        h<E> hVar2 = (h) h.get(bufferedChannel);
        while (!bufferedChannel.B()) {
            long andIncrement = d.getAndIncrement(bufferedChannel);
            long j2 = kotlinx.coroutines.channels.b.b;
            long j3 = andIncrement / j2;
            int i2 = (int) (andIncrement % j2);
            if (hVar2.c != j3) {
                h<E> hVarU = bufferedChannel.u(j3, hVar2);
                if (hVarU == null) {
                    continue;
                } else {
                    hVar = hVarU;
                }
            } else {
                hVar = hVar2;
            }
            kotlinx.coroutines.selects.i iVar2 = iVar;
            BufferedChannel bufferedChannel2 = bufferedChannel;
            Object objO = bufferedChannel2.O(hVar, i2, iVar2, andIncrement);
            hVar2 = hVar;
            if (objO == kotlinx.coroutines.channels.b.m) {
                h2 h2Var = iVar2 instanceof h2 ? (h2) iVar2 : null;
                if (h2Var != null) {
                    h2Var.a(hVar2, i2);
                    return;
                }
                return;
            }
            if (objO != kotlinx.coroutines.channels.b.o) {
                if (objO == kotlinx.coroutines.channels.b.n) {
                    throw new IllegalStateException("unexpected");
                }
                hVar2.a();
                iVar2.b(objO);
                return;
            }
            if (andIncrement < bufferedChannel2.y()) {
                hVar2.a();
            }
            bufferedChannel = bufferedChannel2;
            iVar = iVar2;
        }
        iVar.b(kotlinx.coroutines.channels.b.l);
    }

    public static final int i(BufferedChannel bufferedChannel, h hVar, int i2, Object obj, long j2, Object obj2, boolean z) {
        bufferedChannel.getClass();
        hVar.m(i2, obj);
        if (z) {
            return bufferedChannel.P(hVar, i2, obj, j2, obj2, z);
        }
        Object objK = hVar.k(i2);
        if (objK == null) {
            if (bufferedChannel.k(j2)) {
                if (hVar.j(i2, null, kotlinx.coroutines.channels.b.d)) {
                    return 1;
                }
            } else {
                if (obj2 == null) {
                    return 3;
                }
                if (hVar.j(i2, null, obj2)) {
                    return 2;
                }
            }
        } else if (objK instanceof h2) {
            hVar.m(i2, null);
            if (bufferedChannel.M(objK, obj)) {
                hVar.n(i2, kotlinx.coroutines.channels.b.i);
                return 0;
            }
            c0 c0Var = kotlinx.coroutines.channels.b.k;
            if (hVar.f.getAndSet((i2 * 2) + 1, c0Var) == c0Var) {
                return 5;
            }
            hVar.l(i2, true);
            return 5;
        }
        return bufferedChannel.P(hVar, i2, obj, j2, obj2, z);
    }

    public static void z(BufferedChannel bufferedChannel) {
        bufferedChannel.getClass();
        AtomicLongFieldUpdater atomicLongFieldUpdater = f;
        if ((atomicLongFieldUpdater.addAndGet(bufferedChannel, 1L) & 4611686018427387904L) != 0) {
            while ((atomicLongFieldUpdater.get(bufferedChannel) & 4611686018427387904L) != 0) {
            }
        }
    }

    public final boolean A(long j2, boolean z) {
        int i2 = (int) (j2 >> 60);
        if (i2 == 0 || i2 == 1) {
            return false;
        }
        AtomicLongFieldUpdater atomicLongFieldUpdater = d;
        if (i2 == 2) {
            r(j2 & 1152921504606846975L);
            if (z) {
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = h;
                    h<E> hVarU = (h) atomicReferenceFieldUpdater.get(this);
                    long j3 = atomicLongFieldUpdater.get(this);
                    if (y() <= j3) {
                        break;
                    }
                    long j4 = kotlinx.coroutines.channels.b.b;
                    long j5 = j3 / j4;
                    if (hVarU.c != j5 && (hVarU = u(j5, hVarU)) == null) {
                        if (((h) atomicReferenceFieldUpdater.get(this)).c < j5) {
                            break;
                        }
                    } else {
                        hVarU.a();
                        int i3 = (int) (j3 % j4);
                        while (true) {
                            Object objK = hVarU.k(i3);
                            if (objK != null && objK != kotlinx.coroutines.channels.b.e) {
                                if (objK != kotlinx.coroutines.channels.b.d && (objK == kotlinx.coroutines.channels.b.j || objK == kotlinx.coroutines.channels.b.l || objK == kotlinx.coroutines.channels.b.i || objK == kotlinx.coroutines.channels.b.h || (objK != kotlinx.coroutines.channels.b.g && (objK == kotlinx.coroutines.channels.b.f || j3 != atomicLongFieldUpdater.get(this))))) {
                                    break;
                                    break;
                                    break;
                                    break;
                                    break;
                                    break;
                                }
                                return false;
                            }
                            if (hVarU.j(i3, objK, kotlinx.coroutines.channels.b.h)) {
                                t();
                                break;
                            }
                        }
                        d.compareAndSet(this, j3, j3 + 1);
                    }
                }
            }
        } else {
            if (i2 != 3) {
                throw new IllegalStateException(androidx.appcompat.view.menu.c.a(i2, "unexpected close status: ").toString());
            }
            h<E> hVarR = r(j2 & 1152921504606846975L);
            Object objA = null;
            loop0: do {
                for (int i4 = kotlinx.coroutines.channels.b.b - 1; -1 < i4; i4--) {
                    long j6 = (hVarR.c * ((long) kotlinx.coroutines.channels.b.b)) + ((long) i4);
                    while (true) {
                        Object objK2 = hVarR.k(i4);
                        if (objK2 == kotlinx.coroutines.channels.b.i) {
                            break loop0;
                        }
                        if (objK2 != kotlinx.coroutines.channels.b.d) {
                            if (objK2 != kotlinx.coroutines.channels.b.e && objK2 != null) {
                                if (!(objK2 instanceof h2) && !(objK2 instanceof s)) {
                                    c0 c0Var = kotlinx.coroutines.channels.b.g;
                                    if (objK2 == c0Var || objK2 == kotlinx.coroutines.channels.b.f) {
                                        break loop0;
                                    }
                                    if (objK2 != c0Var) {
                                        break;
                                    }
                                } else {
                                    if (j6 < atomicLongFieldUpdater.get(this)) {
                                        break loop0;
                                    }
                                    h2 h2Var = objK2 instanceof s ? ((s) objK2).a : (h2) objK2;
                                    if (hVarR.j(i4, objK2, kotlinx.coroutines.channels.b.l)) {
                                        objA = kotlinx.coroutines.internal.n.a(objA, h2Var);
                                        hVarR.m(i4, null);
                                        hVarR.h();
                                        break;
                                    }
                                }
                            } else {
                                if (hVarR.j(i4, objK2, kotlinx.coroutines.channels.b.l)) {
                                    hVarR.h();
                                    break;
                                }
                            }
                        } else {
                            if (j6 < atomicLongFieldUpdater.get(this)) {
                                break loop0;
                            }
                            if (hVarR.j(i4, objK2, kotlinx.coroutines.channels.b.l)) {
                                hVarR.m(i4, null);
                                hVarR.h();
                                break;
                            }
                        }
                    }
                }
                hVarR = (h) ((kotlinx.coroutines.internal.e) kotlinx.coroutines.internal.e.b.get(hVarR));
            } while (hVarR != null);
            if (objA != null) {
                if (objA instanceof ArrayList) {
                    ArrayList arrayList = (ArrayList) objA;
                    for (int size = arrayList.size() - 1; -1 < size; size--) {
                        K((h2) arrayList.get(size), false);
                    }
                } else {
                    K((h2) objA, false);
                }
            }
        }
        return true;
    }

    public final boolean B() {
        return A(c.get(this), true);
    }

    public void C() {
        A(c.get(this), false);
    }

    public boolean D() {
        return false;
    }

    public final boolean E() {
        long j2 = e.get(this);
        return j2 == 0 || j2 == Long.MAX_VALUE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void F(long j2, h<E> hVar) {
        h<E> hVar2;
        h<E> hVar3;
        while (hVar.c < j2 && (hVar3 = (h) hVar.b()) != null) {
            hVar = hVar3;
        }
        while (true) {
            if (!hVar.c() || (hVar2 = (h) hVar.b()) == null) {
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = i;
                    a0 a0Var = (a0) atomicReferenceFieldUpdater.get(this);
                    if (a0Var.c >= hVar.c) {
                        return;
                    }
                    if (!hVar.i()) {
                        break;
                    }
                    do {
                        if (atomicReferenceFieldUpdater.compareAndSet(this, a0Var, hVar)) {
                            if (a0Var.e()) {
                                a0Var.d();
                                return;
                            }
                            return;
                        }
                    } while (atomicReferenceFieldUpdater.get(this) == a0Var);
                    if (hVar.e()) {
                        hVar.d();
                    }
                }
            } else {
                hVar = hVar2;
            }
        }
    }

    public final Object G(E e2, kotlin.coroutines.e<? super kotlin.l> eVar) {
        kotlinx.coroutines.j jVar = new kotlinx.coroutines.j(1, IntrinsicsKt__IntrinsicsJvmKt.c(eVar));
        jVar.r();
        jVar.resumeWith(Result.m42constructorimpl(kotlin.g.a(x())));
        Object objP = jVar.p();
        return objP == CoroutineSingletons.COROUTINE_SUSPENDED ? objP : kotlin.l.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object I(h hVar, int i2, long j2, ContinuationImpl continuationImpl) throws Throwable {
        BufferedChannel$receiveCatchingOnNoWaiterSuspend$1 bufferedChannel$receiveCatchingOnNoWaiterSuspend$1;
        h<E> hVar2;
        if (continuationImpl instanceof BufferedChannel$receiveCatchingOnNoWaiterSuspend$1) {
            bufferedChannel$receiveCatchingOnNoWaiterSuspend$1 = (BufferedChannel$receiveCatchingOnNoWaiterSuspend$1) continuationImpl;
            int i3 = bufferedChannel$receiveCatchingOnNoWaiterSuspend$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                bufferedChannel$receiveCatchingOnNoWaiterSuspend$1.label = i3 - Integer.MIN_VALUE;
            } else {
                bufferedChannel$receiveCatchingOnNoWaiterSuspend$1 = new BufferedChannel$receiveCatchingOnNoWaiterSuspend$1(this, continuationImpl);
            }
        } else {
            bufferedChannel$receiveCatchingOnNoWaiterSuspend$1 = new BufferedChannel$receiveCatchingOnNoWaiterSuspend$1(this, continuationImpl);
        }
        Object objP = bufferedChannel$receiveCatchingOnNoWaiterSuspend$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i4 = bufferedChannel$receiveCatchingOnNoWaiterSuspend$1.label;
        if (i4 == 0) {
            kotlin.g.b(objP);
            bufferedChannel$receiveCatchingOnNoWaiterSuspend$1.L$0 = this;
            bufferedChannel$receiveCatchingOnNoWaiterSuspend$1.L$1 = hVar;
            bufferedChannel$receiveCatchingOnNoWaiterSuspend$1.I$0 = i2;
            bufferedChannel$receiveCatchingOnNoWaiterSuspend$1.J$0 = j2;
            bufferedChannel$receiveCatchingOnNoWaiterSuspend$1.label = 1;
            kotlinx.coroutines.j jVarA = kotlinx.coroutines.l.a(IntrinsicsKt__IntrinsicsJvmKt.c(bufferedChannel$receiveCatchingOnNoWaiterSuspend$1));
            try {
                o oVar = new o(jVarA);
                Object objO = O(hVar, i2, oVar, j2);
                if (objO == kotlinx.coroutines.channels.b.m) {
                    oVar.a(hVar, i2);
                } else if (objO == kotlinx.coroutines.channels.b.o) {
                    if (j2 < y()) {
                        hVar.a();
                    }
                    h<E> hVar3 = (h) h.get(this);
                    while (true) {
                        if (B()) {
                            jVarA.resumeWith(Result.m42constructorimpl(new g(new g.a(v()))));
                            break;
                        }
                        long andIncrement = d.getAndIncrement(this);
                        long j3 = kotlinx.coroutines.channels.b.b;
                        long j4 = andIncrement / j3;
                        int i5 = (int) (andIncrement % j3);
                        if (hVar3.c != j4) {
                            h<E> hVarU = u(j4, hVar3);
                            if (hVarU != null) {
                                hVar2 = hVarU;
                            }
                        } else {
                            hVar2 = hVar3;
                        }
                        Object objO2 = O(hVar2, i5, oVar, andIncrement);
                        h<E> hVar4 = hVar2;
                        if (objO2 == kotlinx.coroutines.channels.b.m) {
                            oVar.a(hVar4, i5);
                            break;
                        }
                        if (objO2 != kotlinx.coroutines.channels.b.o) {
                            if (objO2 == kotlinx.coroutines.channels.b.n) {
                                throw new IllegalStateException("unexpected");
                            }
                            hVar4.a();
                            jVarA.g(new g(objO2), null);
                            break;
                        }
                        if (andIncrement < y()) {
                            hVar4.a();
                        }
                        hVar3 = hVar4;
                    }
                } else {
                    hVar.a();
                    jVarA.g(new g(objO), null);
                }
                objP = jVarA.p();
                CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (objP == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } catch (Throwable th) {
                jVarA.x();
                throw th;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.g.b(objP);
        }
        return ((g) objP).a;
    }

    public void J(@NotNull kotlinx.coroutines.selects.i<?> iVar, @Nullable Object obj) {
        h hVar;
        h hVar2 = (h) g.get(this);
        while (true) {
            long andIncrement = c.getAndIncrement(this);
            long j2 = andIncrement & 1152921504606846975L;
            boolean zA = A(andIncrement, false);
            long j3 = kotlinx.coroutines.channels.b.b;
            long j4 = j2 / j3;
            int i2 = (int) (j2 % j3);
            if (hVar2.c != j4) {
                h hVarC = c(this, j4, hVar2);
                if (hVarC != null) {
                    hVar = hVarC;
                } else if (zA) {
                    iVar.b(kotlinx.coroutines.channels.b.l);
                    return;
                }
            } else {
                hVar = hVar2;
            }
            kotlinx.coroutines.selects.i<?> iVar2 = iVar;
            Object obj2 = obj;
            int i3 = i(this, hVar, i2, obj2, j2, iVar2, zA);
            hVar2 = hVar;
            if (i3 == 0) {
                hVar2.a();
            } else if (i3 != 1) {
                if (i3 == 2) {
                    if (zA) {
                        hVar2.h();
                        iVar2.b(kotlinx.coroutines.channels.b.l);
                        return;
                    } else {
                        h2 h2Var = iVar2 instanceof h2 ? (h2) iVar2 : null;
                        if (h2Var != null) {
                            g(this, h2Var, hVar2, i2);
                            return;
                        }
                        return;
                    }
                }
                if (i3 == 3) {
                    throw new IllegalStateException("unexpected");
                }
                if (i3 == 4) {
                    if (j2 < d.get(this)) {
                        hVar2.a();
                    }
                    iVar2.b(kotlinx.coroutines.channels.b.l);
                    return;
                } else {
                    if (i3 == 5) {
                        hVar2.a();
                    }
                    obj = obj2;
                    iVar = iVar2;
                }
            }
            iVar2.b(kotlin.l.a);
            return;
        }
    }

    public final void K(h2 h2Var, boolean z) {
        if (h2Var instanceof b) {
            ((b) h2Var).a.resumeWith(Result.m42constructorimpl(Boolean.FALSE));
            return;
        }
        if (h2Var instanceof kotlinx.coroutines.i) {
            ((kotlin.coroutines.e) h2Var).resumeWith(Result.m42constructorimpl(kotlin.g.a(z ? w() : x())));
            return;
        }
        if (h2Var instanceof o) {
            ((o) h2Var).a.resumeWith(Result.m42constructorimpl(new g(new g.a(v()))));
            return;
        }
        if (!(h2Var instanceof a)) {
            if (h2Var instanceof kotlinx.coroutines.selects.i) {
                ((kotlinx.coroutines.selects.i) h2Var).d(this, kotlinx.coroutines.channels.b.l);
                return;
            } else {
                throw new IllegalStateException(("Unexpected waiter: " + h2Var).toString());
            }
        }
        a aVar = (a) h2Var;
        kotlinx.coroutines.j<? super Boolean> jVar = aVar.b;
        kotlin.jvm.internal.i.c(jVar);
        aVar.b = null;
        aVar.a = kotlinx.coroutines.channels.b.l;
        Throwable thV = BufferedChannel.this.v();
        if (thV == null) {
            jVar.resumeWith(Result.m42constructorimpl(Boolean.FALSE));
        } else {
            jVar.resumeWith(Result.m42constructorimpl(kotlin.g.a(thV)));
        }
    }

    @Nullable
    public Object L(E e2, @NotNull kotlin.coroutines.e<? super Boolean> eVar) {
        h hVar;
        kotlinx.coroutines.j jVar = new kotlinx.coroutines.j(1, IntrinsicsKt__IntrinsicsJvmKt.c(eVar));
        jVar.r();
        b bVar = new b(jVar);
        h hVar2 = (h) g.get(this);
        while (true) {
            long andIncrement = c.getAndIncrement(this);
            long j2 = andIncrement & 1152921504606846975L;
            boolean zA = A(andIncrement, false);
            long j3 = kotlinx.coroutines.channels.b.b;
            long j4 = j2 / j3;
            int i2 = (int) (j2 % j3);
            if (hVar2.c != j4) {
                h hVarC = c(this, j4, hVar2);
                if (hVarC != null) {
                    hVar = hVarC;
                } else if (zA) {
                    jVar.resumeWith(Result.m42constructorimpl(Boolean.FALSE));
                    break;
                }
            } else {
                hVar = hVar2;
            }
            int i3 = i(this, hVar, i2, e2, j2, bVar, zA);
            hVar2 = hVar;
            if (i3 == 0) {
                hVar2.a();
            } else if (i3 != 1) {
                if (i3 == 2) {
                    if (!zA) {
                        g(this, bVar, hVar2, i2);
                        break;
                    }
                    hVar2.h();
                } else {
                    if (i3 == 3) {
                        throw new IllegalStateException("unexpected");
                    }
                    if (i3 != 4) {
                        if (i3 == 5) {
                            hVar2.a();
                        }
                        e2 = e2;
                    } else if (j2 < d.get(this)) {
                        hVar2.a();
                    }
                }
                jVar.resumeWith(Result.m42constructorimpl(Boolean.FALSE));
                break;
            }
            jVar.resumeWith(Result.m42constructorimpl(Boolean.TRUE));
            break;
        }
        Object objP = jVar.p();
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        return objP;
    }

    public final boolean M(Object obj, E e2) {
        if (obj instanceof kotlinx.coroutines.selects.i) {
            return ((kotlinx.coroutines.selects.i) obj).d(this, e2);
        }
        if (obj instanceof o) {
            kotlin.jvm.internal.i.d(obj, "null cannot be cast to non-null type kotlinx.coroutines.channels.ReceiveCatching<E of kotlinx.coroutines.channels.BufferedChannel>");
            return kotlinx.coroutines.channels.b.a(((o) obj).a, new g(e2), null);
        }
        if (!(obj instanceof a)) {
            if (obj instanceof kotlinx.coroutines.i) {
                kotlin.jvm.internal.i.d(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<E of kotlinx.coroutines.channels.BufferedChannel>");
                return kotlinx.coroutines.channels.b.a((kotlinx.coroutines.i) obj, e2, null);
            }
            throw new IllegalStateException(("Unexpected receiver type: " + obj).toString());
        }
        kotlin.jvm.internal.i.d(obj, "null cannot be cast to non-null type kotlinx.coroutines.channels.BufferedChannel.BufferedChannelIterator<E of kotlinx.coroutines.channels.BufferedChannel>");
        a aVar = (a) obj;
        kotlinx.coroutines.j<? super Boolean> jVar = aVar.b;
        kotlin.jvm.internal.i.c(jVar);
        aVar.b = null;
        aVar.a = e2;
        Boolean bool = Boolean.TRUE;
        BufferedChannel.this.getClass();
        return kotlinx.coroutines.channels.b.a(jVar, bool, null);
    }

    public final boolean N(Object obj, h<E> hVar, int i2) {
        TrySelectDetailedResult trySelectDetailedResult;
        if (obj instanceof kotlinx.coroutines.i) {
            kotlin.jvm.internal.i.d(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<kotlin.Unit>");
            return kotlinx.coroutines.channels.b.a((kotlinx.coroutines.i) obj, kotlin.l.a, null);
        }
        if (!(obj instanceof kotlinx.coroutines.selects.i)) {
            if (obj instanceof b) {
                return kotlinx.coroutines.channels.b.a(((b) obj).a, Boolean.TRUE, null);
            }
            throw new IllegalStateException(("Unexpected waiter: " + obj).toString());
        }
        kotlin.jvm.internal.i.d(obj, "null cannot be cast to non-null type kotlinx.coroutines.selects.SelectImplementation<*>");
        int iL = ((kotlinx.coroutines.selects.h) obj).l(this, kotlin.l.a);
        kv1.q<Object, Object, Object, Object> qVar = SelectKt.a;
        if (iL == 0) {
            trySelectDetailedResult = TrySelectDetailedResult.SUCCESSFUL;
        } else if (iL == 1) {
            trySelectDetailedResult = TrySelectDetailedResult.REREGISTER;
        } else if (iL == 2) {
            trySelectDetailedResult = TrySelectDetailedResult.CANCELLED;
        } else {
            if (iL != 3) {
                throw new IllegalStateException(("Unexpected internal result: " + iL).toString());
            }
            trySelectDetailedResult = TrySelectDetailedResult.ALREADY_SELECTED;
        }
        if (trySelectDetailedResult == TrySelectDetailedResult.REREGISTER) {
            hVar.m(i2, null);
        }
        return trySelectDetailedResult == TrySelectDetailedResult.SUCCESSFUL;
    }

    public final Object O(h hVar, int i2, Object obj, long j2) {
        Object objK = hVar.k(i2);
        AtomicReferenceArray atomicReferenceArray = hVar.f;
        AtomicLongFieldUpdater atomicLongFieldUpdater = c;
        if (objK == null) {
            if (j2 >= (atomicLongFieldUpdater.get(this) & 1152921504606846975L)) {
                if (obj == null) {
                    return kotlinx.coroutines.channels.b.n;
                }
                if (hVar.j(i2, objK, obj)) {
                    t();
                    return kotlinx.coroutines.channels.b.m;
                }
            }
        } else if (objK == kotlinx.coroutines.channels.b.d && hVar.j(i2, objK, kotlinx.coroutines.channels.b.i)) {
            t();
            Object obj2 = atomicReferenceArray.get(i2 * 2);
            hVar.m(i2, null);
            return obj2;
        }
        while (true) {
            Object objK2 = hVar.k(i2);
            if (objK2 == null || objK2 == kotlinx.coroutines.channels.b.e) {
                if (j2 < (atomicLongFieldUpdater.get(this) & 1152921504606846975L)) {
                    if (hVar.j(i2, objK2, kotlinx.coroutines.channels.b.h)) {
                        t();
                        return kotlinx.coroutines.channels.b.o;
                    }
                } else {
                    if (obj == null) {
                        return kotlinx.coroutines.channels.b.n;
                    }
                    if (hVar.j(i2, objK2, obj)) {
                        t();
                        return kotlinx.coroutines.channels.b.m;
                    }
                }
            } else if (objK2 != kotlinx.coroutines.channels.b.d) {
                c0 c0Var = kotlinx.coroutines.channels.b.j;
                if (objK2 == c0Var) {
                    return kotlinx.coroutines.channels.b.o;
                }
                if (objK2 == kotlinx.coroutines.channels.b.h) {
                    return kotlinx.coroutines.channels.b.o;
                }
                if (objK2 == kotlinx.coroutines.channels.b.l) {
                    t();
                    return kotlinx.coroutines.channels.b.o;
                }
                if (objK2 != kotlinx.coroutines.channels.b.g && hVar.j(i2, objK2, kotlinx.coroutines.channels.b.f)) {
                    boolean z = objK2 instanceof s;
                    if (z) {
                        objK2 = ((s) objK2).a;
                    }
                    if (N(objK2, hVar, i2)) {
                        hVar.n(i2, kotlinx.coroutines.channels.b.i);
                        t();
                        Object obj3 = atomicReferenceArray.get(i2 * 2);
                        hVar.m(i2, null);
                        return obj3;
                    }
                    hVar.n(i2, c0Var);
                    hVar.h();
                    if (z) {
                        t();
                    }
                    return kotlinx.coroutines.channels.b.o;
                }
            } else if (hVar.j(i2, objK2, kotlinx.coroutines.channels.b.i)) {
                t();
                Object obj4 = atomicReferenceArray.get(i2 * 2);
                hVar.m(i2, null);
                return obj4;
            }
        }
    }

    public final int P(h<E> hVar, int i2, E e2, long j2, Object obj, boolean z) {
        while (true) {
            Object objK = hVar.k(i2);
            if (objK == null) {
                if (!k(j2) || z) {
                    if (z) {
                        if (hVar.j(i2, null, kotlinx.coroutines.channels.b.j)) {
                            hVar.h();
                            return 4;
                        }
                    } else {
                        if (obj == null) {
                            return 3;
                        }
                        if (hVar.j(i2, null, obj)) {
                            return 2;
                        }
                    }
                } else if (hVar.j(i2, null, kotlinx.coroutines.channels.b.d)) {
                    break;
                }
            } else {
                if (objK != kotlinx.coroutines.channels.b.e) {
                    c0 c0Var = kotlinx.coroutines.channels.b.k;
                    if (objK == c0Var) {
                        hVar.m(i2, null);
                        return 5;
                    }
                    if (objK == kotlinx.coroutines.channels.b.h) {
                        hVar.m(i2, null);
                        return 5;
                    }
                    if (objK == kotlinx.coroutines.channels.b.l) {
                        hVar.m(i2, null);
                        C();
                        return 4;
                    }
                    hVar.m(i2, null);
                    if (objK instanceof s) {
                        objK = ((s) objK).a;
                    }
                    if (M(objK, e2)) {
                        hVar.n(i2, kotlinx.coroutines.channels.b.i);
                        return 0;
                    }
                    if (hVar.f.getAndSet((i2 * 2) + 1, c0Var) != c0Var) {
                        hVar.l(i2, true);
                    }
                    return 5;
                }
                if (hVar.j(i2, objK, kotlinx.coroutines.channels.b.d)) {
                    break;
                }
            }
        }
        return 1;
    }

    public final void Q(long j2) {
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        BufferedChannel<E> bufferedChannel = this;
        if (bufferedChannel.E()) {
            return;
        }
        while (true) {
            atomicLongFieldUpdater = e;
            if (atomicLongFieldUpdater.get(bufferedChannel) > j2) {
                break;
            } else {
                bufferedChannel = this;
            }
        }
        int i2 = kotlinx.coroutines.channels.b.c;
        int i3 = 0;
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater2 = f;
            if (i3 < i2) {
                long j3 = atomicLongFieldUpdater.get(bufferedChannel);
                if (j3 == (4611686018427387903L & atomicLongFieldUpdater2.get(bufferedChannel)) && j3 == atomicLongFieldUpdater.get(bufferedChannel)) {
                    return;
                } else {
                    i3++;
                }
            } else {
                while (true) {
                    long j4 = atomicLongFieldUpdater2.get(bufferedChannel);
                    if (atomicLongFieldUpdater2.compareAndSet(bufferedChannel, j4, (j4 & 4611686018427387903L) + 4611686018427387904L)) {
                        break;
                    } else {
                        bufferedChannel = this;
                    }
                }
                while (true) {
                    long j5 = atomicLongFieldUpdater.get(bufferedChannel);
                    long j6 = atomicLongFieldUpdater2.get(bufferedChannel);
                    long j7 = j6 & 4611686018427387903L;
                    boolean z = (j6 & 4611686018427387904L) != 0;
                    if (j5 == j7 && j5 == atomicLongFieldUpdater.get(bufferedChannel)) {
                        break;
                    }
                    if (!z) {
                        atomicLongFieldUpdater2.compareAndSet(this, j6, 4611686018427387904L + j7);
                    }
                    bufferedChannel = this;
                }
                while (true) {
                    long j8 = atomicLongFieldUpdater2.get(bufferedChannel);
                    if (atomicLongFieldUpdater2.compareAndSet(bufferedChannel, j8, j8 & 4611686018427387903L)) {
                        return;
                    } else {
                        bufferedChannel = this;
                    }
                }
            }
        }
    }

    @Override // kotlinx.coroutines.channels.p
    @Nullable
    public final Object a(@NotNull ContinuationImpl continuationImpl) {
        return H(this, continuationImpl);
    }

    @Override // kotlinx.coroutines.channels.q
    public final void b(@NotNull kv1.l<? super Throwable, kotlin.l> lVar) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = k;
            if (atomicReferenceFieldUpdater.compareAndSet(this, null, lVar)) {
                return;
            }
        } while (atomicReferenceFieldUpdater.get(this) == null);
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            c0 c0Var = kotlinx.coroutines.channels.b.q;
            if (obj != c0Var) {
                if (obj == kotlinx.coroutines.channels.b.r) {
                    throw new IllegalStateException("Another handler was already registered and successfully invoked");
                }
                throw new IllegalStateException(("Another handler is already registered: " + obj).toString());
            }
            c0 c0Var2 = kotlinx.coroutines.channels.b.r;
            do {
                if (atomicReferenceFieldUpdater.compareAndSet(this, c0Var, c0Var2)) {
                    lVar.invoke(v());
                    return;
                }
            } while (atomicReferenceFieldUpdater.get(this) == c0Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0065 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:22:0x0067  */
    /* JADX WARN: Code duplicated, block: B:24:0x006a  */
    /* JADX WARN: Code duplicated, block: B:26:0x006d  */
    /* JADX WARN: Code duplicated, block: B:28:0x0070  */
    /* JADX WARN: Code duplicated, block: B:31:0x0074  */
    /* JADX WARN: Code duplicated, block: B:34:0x0082  */
    /* JADX WARN: Code duplicated, block: B:40:0x0099  */
    /* JADX WARN: Code duplicated, block: B:42:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:44:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:45:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:47:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:55:0x00ba A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x00b7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:0x0097 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x008f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x0078 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x0056 A[SYNTHETIC] */
    @Override // kotlinx.coroutines.channels.q
    @NotNull
    public Object d(E e2) {
        int i2;
        h2 h2Var;
        AtomicLongFieldUpdater atomicLongFieldUpdater = c;
        long j2 = atomicLongFieldUpdater.get(this);
        long j3 = 1152921504606846975L;
        boolean z = A(j2, false) ? false : !k(j2 & 1152921504606846975L);
        g.b bVar = g.b;
        if (z) {
            return bVar;
        }
        Object obj = kotlinx.coroutines.channels.b.j;
        h hVar = (h) g.get(this);
        while (true) {
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(this);
            long j4 = andIncrement & j3;
            boolean zA = A(andIncrement, false);
            long j5 = kotlinx.coroutines.channels.b.b;
            long j6 = j4 / j5;
            int i3 = (int) (j4 % j5);
            if (hVar.c == j6) {
                i2 = i(this, hVar, i3, e2, j4, obj, zA);
                if (i2 != 0) {
                    hVar.a();
                    return kotlin.l.a;
                }
                if (i2 != 1) {
                    return kotlin.l.a;
                }
                if (i2 != 2) {
                    if (zA) {
                        hVar.h();
                        return new g.a(x());
                    }
                    if (obj instanceof h2) {
                        h2Var = (h2) obj;
                    } else {
                        h2Var = null;
                    }
                    if (h2Var != null) {
                        g(this, h2Var, hVar, i3);
                    }
                    hVar.h();
                    return bVar;
                }
                if (i2 != 3) {
                    throw new IllegalStateException("unexpected");
                }
                if (i2 != 4) {
                    if (j4 < d.get(this)) {
                        hVar.a();
                    }
                    return new g.a(x());
                }
                if (i2 != 5) {
                    hVar.a();
                }
            } else {
                h hVarC = c(this, j6, hVar);
                if (hVarC != null) {
                    hVar = hVarC;
                    i2 = i(this, hVar, i3, e2, j4, obj, zA);
                    if (i2 != 0) {
                        hVar.a();
                        return kotlin.l.a;
                    }
                    if (i2 != 1) {
                        return kotlin.l.a;
                    }
                    if (i2 != 2) {
                        if (zA) {
                            hVar.h();
                            return new g.a(x());
                        }
                        if (obj instanceof h2) {
                            h2Var = (h2) obj;
                        } else {
                            h2Var = null;
                        }
                        if (h2Var != null) {
                            g(this, h2Var, hVar, i3);
                        }
                        hVar.h();
                        return bVar;
                    }
                    if (i2 != 3) {
                        throw new IllegalStateException("unexpected");
                    }
                    if (i2 != 4) {
                        if (j4 < d.get(this)) {
                            hVar.a();
                        }
                        return new g.a(x());
                    }
                    if (i2 != 5) {
                        hVar.a();
                    }
                } else if (zA) {
                    return new g.a(x());
                }
            }
            j3 = 1152921504606846975L;
        }
    }

    @Override // kotlinx.coroutines.channels.p
    public final void f(@Nullable CancellationException cancellationException) {
        n(cancellationException);
    }

    @Override // kotlinx.coroutines.channels.p
    @NotNull
    public final e<E> iterator() {
        return new a();
    }

    @Override // kotlinx.coroutines.channels.p
    @NotNull
    public final kotlinx.coroutines.selects.e j() {
        BufferedChannel$onReceive$1 bufferedChannel$onReceive$1 = BufferedChannel$onReceive$1.INSTANCE;
        kotlin.jvm.internal.i.d(bufferedChannel$onReceive$1, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = 'clauseObject')] kotlin.Any, @[ParameterName(name = 'select')] kotlinx.coroutines.selects.SelectInstance<*>, @[ParameterName(name = 'param')] kotlin.Any?, kotlin.Unit>{ kotlinx.coroutines.selects.SelectKt.RegistrationFunction }");
        kotlin.jvm.internal.p.e(3, bufferedChannel$onReceive$1);
        BufferedChannel$onReceive$2 bufferedChannel$onReceive$2 = BufferedChannel$onReceive$2.INSTANCE;
        kotlin.jvm.internal.i.d(bufferedChannel$onReceive$2, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = 'clauseObject')] kotlin.Any, @[ParameterName(name = 'param')] kotlin.Any?, @[ParameterName(name = 'clauseResult')] kotlin.Any?, kotlin.Any?>{ kotlinx.coroutines.selects.SelectKt.ProcessResultFunction }");
        kotlin.jvm.internal.p.e(3, bufferedChannel$onReceive$2);
        return new kotlinx.coroutines.selects.e(this, bufferedChannel$onReceive$1, bufferedChannel$onReceive$2, this.b);
    }

    public final boolean k(long j2) {
        return j2 < e.get(this) || j2 < d.get(this) + ((long) this.a);
    }

    @Override // kotlinx.coroutines.channels.p
    @NotNull
    public final kotlinx.coroutines.selects.e l() {
        BufferedChannel$onReceiveCatching$1 bufferedChannel$onReceiveCatching$1 = BufferedChannel$onReceiveCatching$1.INSTANCE;
        kotlin.jvm.internal.i.d(bufferedChannel$onReceiveCatching$1, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = 'clauseObject')] kotlin.Any, @[ParameterName(name = 'select')] kotlinx.coroutines.selects.SelectInstance<*>, @[ParameterName(name = 'param')] kotlin.Any?, kotlin.Unit>{ kotlinx.coroutines.selects.SelectKt.RegistrationFunction }");
        kotlin.jvm.internal.p.e(3, bufferedChannel$onReceiveCatching$1);
        BufferedChannel$onReceiveCatching$2 bufferedChannel$onReceiveCatching$2 = BufferedChannel$onReceiveCatching$2.INSTANCE;
        kotlin.jvm.internal.i.d(bufferedChannel$onReceiveCatching$2, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = 'clauseObject')] kotlin.Any, @[ParameterName(name = 'param')] kotlin.Any?, @[ParameterName(name = 'clauseResult')] kotlin.Any?, kotlin.Any?>{ kotlinx.coroutines.selects.SelectKt.ProcessResultFunction }");
        kotlin.jvm.internal.p.e(3, bufferedChannel$onReceiveCatching$2);
        return new kotlinx.coroutines.selects.e(this, bufferedChannel$onReceiveCatching$1, bufferedChannel$onReceiveCatching$2, this.b);
    }

    @Override // kotlinx.coroutines.channels.p
    @NotNull
    public final Object m() {
        h<E> hVar;
        AtomicLongFieldUpdater atomicLongFieldUpdater = d;
        long j2 = atomicLongFieldUpdater.get(this);
        long j3 = c.get(this);
        if (A(j3, true)) {
            return new g.a(v());
        }
        long j4 = j3 & 1152921504606846975L;
        g.b bVar = g.b;
        if (j2 >= j4) {
            return bVar;
        }
        Object obj = kotlinx.coroutines.channels.b.k;
        h<E> hVar2 = (h) h.get(this);
        while (!B()) {
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(this);
            long j5 = kotlinx.coroutines.channels.b.b;
            long j6 = andIncrement / j5;
            int i2 = (int) (andIncrement % j5);
            if (hVar2.c != j6) {
                h<E> hVarU = u(j6, hVar2);
                if (hVarU == null) {
                    continue;
                } else {
                    hVar = hVarU;
                }
            } else {
                hVar = hVar2;
            }
            Object objO = O(hVar, i2, obj, andIncrement);
            h<E> hVar3 = hVar;
            if (objO == kotlinx.coroutines.channels.b.m) {
                h2 h2Var = obj instanceof h2 ? (h2) obj : null;
                if (h2Var != null) {
                    h2Var.a(hVar3, i2);
                }
                Q(andIncrement);
                hVar3.h();
                return bVar;
            }
            if (objO != kotlinx.coroutines.channels.b.o) {
                if (objO == kotlinx.coroutines.channels.b.n) {
                    throw new IllegalStateException("unexpected");
                }
                hVar3.a();
                return objO;
            }
            if (andIncrement < y()) {
                hVar3.a();
            }
            hVar2 = hVar3;
        }
        return new g.a(v());
    }

    public void n(@Nullable CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new CancellationException("Channel was cancelled");
        }
        q(true, cancellationException);
    }

    @Override // kotlinx.coroutines.channels.q
    public boolean o(@Nullable Throwable th) {
        return q(false, th);
    }

    /* JADX WARN: Code duplicated, block: B:85:0x0154  */
    /* JADX WARN: Code duplicated, block: B:87:0x0158 A[RETURN] */
    @Override // kotlinx.coroutines.channels.q
    @Nullable
    public Object p(E e2, @NotNull kotlin.coroutines.e<? super kotlin.l> eVar) {
        Object objM42constructorimpl;
        Object objP;
        CoroutineSingletons coroutineSingletons;
        h hVar;
        int i2;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = g;
        h hVar2 = (h) atomicReferenceFieldUpdater.get(this);
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = c;
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(this);
            long j2 = andIncrement & 1152921504606846975L;
            boolean z = false;
            boolean zA = A(andIncrement, false);
            long j3 = kotlinx.coroutines.channels.b.b;
            long j4 = j2 / j3;
            int i3 = (int) (j2 % j3);
            if (hVar2.c != j4) {
                h hVarC = c(this, j4, hVar2);
                if (hVarC != null) {
                    hVar2 = hVarC;
                } else if (zA) {
                    Object objG = G(e2, eVar);
                    if (objG != CoroutineSingletons.COROUTINE_SUSPENDED) {
                        break;
                    }
                    return objG;
                }
            }
            int i4 = i(this, hVar2, i3, e2, j2, null, zA);
            if (i4 == 0) {
                hVar2.a();
                break;
            }
            if (i4 != 1) {
                if (i4 == 2) {
                    if (!zA) {
                        break;
                    }
                    hVar2.h();
                    Object objG2 = G(e2, eVar);
                    if (objG2 != CoroutineSingletons.COROUTINE_SUSPENDED) {
                        break;
                    }
                    return objG2;
                }
                AtomicLongFieldUpdater atomicLongFieldUpdater2 = d;
                if (i4 == 3) {
                    kotlinx.coroutines.j jVarA = kotlinx.coroutines.l.a(IntrinsicsKt__IntrinsicsJvmKt.c(eVar));
                    try {
                        int i5 = i(this, hVar2, i3, e2, j2, jVarA, false);
                        if (i5 == 0) {
                            hVar2.a();
                            objM42constructorimpl = Result.m42constructorimpl(kotlin.l.a);
                        } else {
                            if (i5 != 1) {
                                if (i5 != 2) {
                                    if (i5 != 4) {
                                        String str = "unexpected";
                                        if (i5 != 5) {
                                            throw new IllegalStateException("unexpected");
                                        }
                                        hVar2.a();
                                        h hVar3 = (h) atomicReferenceFieldUpdater.get(this);
                                        while (true) {
                                            long andIncrement2 = atomicLongFieldUpdater.getAndIncrement(this);
                                            long j5 = andIncrement2 & 1152921504606846975L;
                                            boolean zA2 = A(andIncrement2, z);
                                            long j6 = kotlinx.coroutines.channels.b.b;
                                            AtomicLongFieldUpdater atomicLongFieldUpdater3 = atomicLongFieldUpdater2;
                                            long j7 = j5 / j6;
                                            int i6 = (int) (j5 % j6);
                                            if (hVar3.c != j7) {
                                                h hVarC2 = c(this, j7, hVar3);
                                                if (hVarC2 != null) {
                                                    i2 = i6;
                                                    hVar = hVarC2;
                                                } else if (!zA2) {
                                                    atomicLongFieldUpdater2 = atomicLongFieldUpdater3;
                                                    z = false;
                                                }
                                            } else {
                                                hVar = hVar3;
                                                i2 = i6;
                                            }
                                            int i7 = i(this, hVar, i2, e2, j5, jVarA, zA2);
                                            h hVar4 = hVar;
                                            int i8 = i2;
                                            if (i7 == 0) {
                                                hVar4.a();
                                                objM42constructorimpl = Result.m42constructorimpl(kotlin.l.a);
                                            } else if (i7 == 1) {
                                                objM42constructorimpl = Result.m42constructorimpl(kotlin.l.a);
                                            } else if (i7 == 2) {
                                                if (!zA2) {
                                                    g(this, jVarA, hVar4, i8);
                                                    break;
                                                }
                                                hVar4.h();
                                            } else {
                                                if (i7 == 3) {
                                                    throw new IllegalStateException(str);
                                                }
                                                if (i7 != 4) {
                                                    if (i7 == 5) {
                                                        hVar4.a();
                                                    }
                                                    str = str;
                                                    hVar3 = hVar4;
                                                    atomicLongFieldUpdater2 = atomicLongFieldUpdater3;
                                                    z = false;
                                                } else if (j5 < atomicLongFieldUpdater3.get(this)) {
                                                    hVar4.a();
                                                }
                                            }
                                        }
                                    } else if (j2 < atomicLongFieldUpdater2.get(this)) {
                                        hVar2.a();
                                    }
                                    e(this, e2, jVarA);
                                    break;
                                } else {
                                    g(this, jVarA, hVar2, i3);
                                }
                                objP = jVarA.p();
                                coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                                if (objP != coroutineSingletons) {
                                    objP = kotlin.l.a;
                                }
                                if (objP == coroutineSingletons) {
                                    break;
                                }
                                return objP;
                            }
                            objM42constructorimpl = Result.m42constructorimpl(kotlin.l.a);
                        }
                        jVarA.resumeWith(objM42constructorimpl);
                        objP = jVarA.p();
                        coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                        if (objP != coroutineSingletons) {
                            objP = kotlin.l.a;
                        }
                        if (objP == coroutineSingletons) {
                            break;
                        }
                        return objP;
                    } catch (Throwable th) {
                        jVarA.x();
                        throw th;
                    }
                }
                if (i4 == 4) {
                    if (j2 < atomicLongFieldUpdater2.get(this)) {
                        hVar2.a();
                    }
                    Object objG3 = G(e2, eVar);
                    if (objG3 != CoroutineSingletons.COROUTINE_SUSPENDED) {
                        break;
                    }
                    return objG3;
                }
                if (i4 == 5) {
                    hVar2.a();
                }
            } else {
                break;
            }
        }
        return kotlin.l.a;
    }

    public final boolean q(boolean z, @Nullable Throwable th) {
        BufferedChannel<E> bufferedChannel;
        boolean z2;
        long j2;
        long j3;
        long j4;
        Object obj;
        long j5;
        long j6;
        AtomicLongFieldUpdater atomicLongFieldUpdater = c;
        if (!z) {
            bufferedChannel = this;
            break;
        }
        do {
            j6 = atomicLongFieldUpdater.get(this);
            if (((int) (j6 >> 60)) != 0) {
                bufferedChannel = this;
                break;
            }
            h<Object> hVar = kotlinx.coroutines.channels.b.a;
            bufferedChannel = this;
        } while (!atomicLongFieldUpdater.compareAndSet(bufferedChannel, j6, (j6 & 1152921504606846975L) + (((long) 1) << 60)));
        c0 c0Var = kotlinx.coroutines.channels.b.s;
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = j;
            if (atomicReferenceFieldUpdater.compareAndSet(this, c0Var, th)) {
                z2 = true;
                break;
            }
            if (atomicReferenceFieldUpdater.get(this) != c0Var) {
                z2 = false;
                break;
            }
        }
        if (z) {
            do {
                j5 = atomicLongFieldUpdater.get(this);
            } while (!atomicLongFieldUpdater.compareAndSet(bufferedChannel, j5, (((long) 3) << 60) + (j5 & 1152921504606846975L)));
        } else {
            do {
                j2 = atomicLongFieldUpdater.get(this);
                int i2 = (int) (j2 >> 60);
                if (i2 == 0) {
                    j3 = j2 & 1152921504606846975L;
                    j4 = 2;
                } else {
                    if (i2 != 1) {
                        break;
                    }
                    j3 = j2 & 1152921504606846975L;
                    j4 = 3;
                }
            } while (!atomicLongFieldUpdater.compareAndSet(bufferedChannel, j2, (j4 << 60) + j3));
        }
        C();
        if (z2) {
            loop3: while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = k;
                obj = atomicReferenceFieldUpdater2.get(this);
                c0 c0Var2 = obj == null ? kotlinx.coroutines.channels.b.q : kotlinx.coroutines.channels.b.r;
                do {
                    if (atomicReferenceFieldUpdater2.compareAndSet(this, obj, c0Var2)) {
                        break loop3;
                    }
                } while (atomicReferenceFieldUpdater2.get(this) == obj);
            }
            if (obj != null) {
                kotlin.jvm.internal.p.e(1, obj);
                ((kv1.l) obj).invoke(v());
                return z2;
            }
        }
        return z2;
    }

    public final h<E> r(long j2) {
        Object objA;
        long j3;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        Object obj = i.get(this);
        h hVar = (h) g.get(this);
        if (hVar.c > ((h) obj).c) {
            obj = hVar;
        }
        h hVar2 = (h) h.get(this);
        if (hVar2.c > ((h) obj).c) {
            obj = hVar2;
        }
        kotlinx.coroutines.internal.e eVar = (kotlinx.coroutines.internal.e) obj;
        loop0: while (true) {
            eVar.getClass();
            Object obj2 = kotlinx.coroutines.internal.e.a.get(eVar);
            c0 c0Var = kotlinx.coroutines.internal.d.a;
            objA = null;
            if (obj2 == c0Var) {
                break;
            }
            kotlinx.coroutines.internal.e eVar2 = (kotlinx.coroutines.internal.e) obj2;
            if (eVar2 == null) {
                do {
                    atomicReferenceFieldUpdater = kotlinx.coroutines.internal.e.a;
                    if (atomicReferenceFieldUpdater.compareAndSet(eVar, null, c0Var)) {
                        break loop0;
                    }
                } while (atomicReferenceFieldUpdater.get(eVar) == null);
            } else {
                eVar = eVar2;
            }
        }
        h<E> hVar3 = (h) eVar;
        if (D()) {
            h<E> hVar4 = hVar3;
            loop2: while (true) {
                int i2 = kotlinx.coroutines.channels.b.b - 1;
                while (true) {
                    if (-1 < i2) {
                        j3 = (hVar4.c * ((long) kotlinx.coroutines.channels.b.b)) + ((long) i2);
                        if (j3 >= d.get(this)) {
                            while (true) {
                                Object objK = hVar4.k(i2);
                                if (objK != null && objK != kotlinx.coroutines.channels.b.e) {
                                    if (objK != kotlinx.coroutines.channels.b.d) {
                                        break;
                                    }
                                    break loop2;
                                }
                                if (hVar4.j(i2, objK, kotlinx.coroutines.channels.b.l)) {
                                    hVar4.h();
                                    break;
                                }
                            }
                            i2--;
                        }
                    } else {
                        hVar4 = (h) ((kotlinx.coroutines.internal.e) kotlinx.coroutines.internal.e.b.get(hVar4));
                        if (hVar4 == null) {
                        }
                    }
                    j3 = -1;
                    break;
                }
            }
            if (j3 != -1) {
                s(j3);
            }
        }
        loop5: for (h<E> hVar5 = hVar3; hVar5 != null; hVar5 = (h) ((kotlinx.coroutines.internal.e) kotlinx.coroutines.internal.e.b.get(hVar5))) {
            for (int i3 = kotlinx.coroutines.channels.b.b - 1; -1 < i3; i3--) {
                if ((hVar5.c * ((long) kotlinx.coroutines.channels.b.b)) + ((long) i3) < j2) {
                    break loop5;
                }
                while (true) {
                    Object objK2 = hVar5.k(i3);
                    if (objK2 != null && objK2 != kotlinx.coroutines.channels.b.e) {
                        if (!(objK2 instanceof s)) {
                            if (!(objK2 instanceof h2)) {
                                break;
                            }
                            if (hVar5.j(i3, objK2, kotlinx.coroutines.channels.b.l)) {
                                objA = kotlinx.coroutines.internal.n.a(objA, objK2);
                                hVar5.l(i3, true);
                                break;
                            }
                        } else {
                            if (hVar5.j(i3, objK2, kotlinx.coroutines.channels.b.l)) {
                                objA = kotlinx.coroutines.internal.n.a(objA, ((s) objK2).a);
                                hVar5.l(i3, true);
                                break;
                            }
                        }
                    } else {
                        if (hVar5.j(i3, objK2, kotlinx.coroutines.channels.b.l)) {
                            hVar5.h();
                            break;
                        }
                    }
                }
            }
        }
        if (objA != null) {
            if (!(objA instanceof ArrayList)) {
                K((h2) objA, true);
                return hVar3;
            }
            ArrayList arrayList = (ArrayList) objA;
            for (int size = arrayList.size() - 1; -1 < size; size--) {
                K((h2) arrayList.get(size), true);
            }
        }
        return hVar3;
    }

    public final void s(long j2) {
        h<E> hVar = (h) h.get(this);
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = d;
            long j3 = atomicLongFieldUpdater.get(this);
            if (j2 < Math.max(((long) this.a) + j3, e.get(this))) {
                return;
            }
            if (atomicLongFieldUpdater.compareAndSet(this, j3, 1 + j3)) {
                long j4 = kotlinx.coroutines.channels.b.b;
                long j5 = j3 / j4;
                int i2 = (int) (j3 % j4);
                if (hVar.c != j5) {
                    h<E> hVarU = u(j5, hVar);
                    if (hVarU != null) {
                        hVar = hVarU;
                    }
                }
                h<E> hVar2 = hVar;
                if (O(hVar2, i2, null, j3) != kotlinx.coroutines.channels.b.o || j3 < y()) {
                    hVar2.a();
                }
                hVar = hVar2;
            }
        }
    }

    public final void t() {
        Object objA;
        if (E()) {
            return;
        }
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = i;
        h<E> hVar = (h) atomicReferenceFieldUpdater.get(this);
        while (true) {
            long andIncrement = e.getAndIncrement(this);
            long j2 = andIncrement / ((long) kotlinx.coroutines.channels.b.b);
            if (y() <= andIncrement) {
                if (hVar.c < j2 && hVar.b() != 0) {
                    F(j2, hVar);
                }
                z(this);
                return;
            }
            if (hVar.c != j2) {
                BufferedChannelKt$createSegmentFunction$1 bufferedChannelKt$createSegmentFunction$1 = BufferedChannelKt$createSegmentFunction$1.INSTANCE;
                while (true) {
                    objA = kotlinx.coroutines.internal.d.a(hVar, j2, bufferedChannelKt$createSegmentFunction$1);
                    if (!b0.b(objA)) {
                        a0 a0VarA = b0.a(objA);
                        while (true) {
                            a0 a0Var = (a0) atomicReferenceFieldUpdater.get(this);
                            if (a0Var.c >= a0VarA.c) {
                                break;
                            }
                            if (!a0VarA.i()) {
                                break;
                            }
                            do {
                                if (atomicReferenceFieldUpdater.compareAndSet(this, a0Var, a0VarA)) {
                                    if (!a0Var.e()) {
                                        break;
                                    }
                                    a0Var.d();
                                    break;
                                }
                            } while (atomicReferenceFieldUpdater.get(this) == a0Var);
                            if (a0VarA.e()) {
                                a0VarA.d();
                            }
                        }
                    } else {
                        break;
                    }
                }
                h<E> hVar2 = null;
                if (b0.b(objA)) {
                    C();
                    F(j2, hVar);
                    z(this);
                } else {
                    h<E> hVar3 = (h) b0.a(objA);
                    long j3 = hVar3.c;
                    if (j3 > j2) {
                        long j4 = j3 * ((long) kotlinx.coroutines.channels.b.b);
                        if (e.compareAndSet(this, 1 + andIncrement, j4)) {
                            AtomicLongFieldUpdater atomicLongFieldUpdater = f;
                            if ((atomicLongFieldUpdater.addAndGet(this, j4 - andIncrement) & 4611686018427387904L) != 0) {
                                while ((atomicLongFieldUpdater.get(this) & 4611686018427387904L) != 0) {
                                }
                            }
                        } else {
                            z(this);
                        }
                    } else {
                        hVar2 = hVar3;
                    }
                }
                if (hVar2 == null) {
                    continue;
                } else {
                    hVar = hVar2;
                }
            }
            int i2 = (int) (andIncrement % ((long) kotlinx.coroutines.channels.b.b));
            Object objK = hVar.k(i2);
            boolean z = objK instanceof h2;
            AtomicLongFieldUpdater atomicLongFieldUpdater2 = d;
            if (!z || andIncrement < atomicLongFieldUpdater2.get(this) || !hVar.j(i2, objK, kotlinx.coroutines.channels.b.g)) {
                while (true) {
                    Object objK2 = hVar.k(i2);
                    if (objK2 instanceof h2) {
                        if (andIncrement < atomicLongFieldUpdater2.get(this)) {
                            if (hVar.j(i2, objK2, new s((h2) objK2))) {
                                z(this);
                                return;
                            }
                        } else if (hVar.j(i2, objK2, kotlinx.coroutines.channels.b.g)) {
                            if (!N(objK2, hVar, i2)) {
                                hVar.n(i2, kotlinx.coroutines.channels.b.j);
                                hVar.h();
                                break;
                            } else {
                                hVar.n(i2, kotlinx.coroutines.channels.b.d);
                                z(this);
                                return;
                            }
                        }
                    } else {
                        if (objK2 == kotlinx.coroutines.channels.b.j) {
                            break;
                        }
                        if (objK2 == null) {
                            if (hVar.j(i2, objK2, kotlinx.coroutines.channels.b.e)) {
                                z(this);
                                return;
                            }
                        } else if (objK2 == kotlinx.coroutines.channels.b.d || objK2 == kotlinx.coroutines.channels.b.h || objK2 == kotlinx.coroutines.channels.b.i || objK2 == kotlinx.coroutines.channels.b.k || objK2 == kotlinx.coroutines.channels.b.l) {
                            z(this);
                            return;
                        } else if (objK2 != kotlinx.coroutines.channels.b.f) {
                            throw new IllegalStateException(("Unexpected cell state: " + objK2).toString());
                        }
                    }
                }
                z(this);
            } else if (N(objK, hVar, i2)) {
                hVar.n(i2, kotlinx.coroutines.channels.b.d);
                z(this);
                return;
            } else {
                hVar.n(i2, kotlinx.coroutines.channels.b.j);
                hVar.h();
                z(this);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public String toString() {
        String string;
        StringBuilder sb = new StringBuilder();
        int i2 = (int) (c.get(this) >> 60);
        if (i2 == 2) {
            sb.append("closed,");
        } else if (i2 == 3) {
            sb.append("cancelled,");
        }
        sb.append("capacity=" + this.a + ',');
        sb.append("data=[");
        List listG = kotlin.collections.r.g(h.get(this), g.get(this), i.get(this));
        ArrayList arrayList = new ArrayList();
        for (Object obj : listG) {
            if (((h) obj) != kotlinx.coroutines.channels.b.a) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        Object next = it.next();
        if (it.hasNext()) {
            long j2 = ((h) next).c;
            do {
                Object next2 = it.next();
                long j3 = ((h) next2).c;
                if (j2 > j3) {
                    next = next2;
                    j2 = j3;
                }
            } while (it.hasNext());
        }
        h hVar = (h) next;
        long j4 = d.get(this);
        long jY = y();
        loop2: do {
            int i3 = kotlinx.coroutines.channels.b.b;
            for (int i4 = 0; i4 < i3; i4++) {
                long j5 = (hVar.c * ((long) kotlinx.coroutines.channels.b.b)) + ((long) i4);
                if (j5 >= jY && j5 >= j4) {
                    break loop2;
                }
                Object objK = hVar.k(i4);
                Object obj2 = hVar.f.get(i4 * 2);
                if (objK instanceof kotlinx.coroutines.i) {
                    string = (j5 >= j4 || j5 < jY) ? (j5 >= jY || j5 < j4) ? "cont" : "send" : "receive";
                } else if (objK instanceof kotlinx.coroutines.selects.i) {
                    string = (j5 >= j4 || j5 < jY) ? (j5 >= jY || j5 < j4) ? "select" : "onSend" : "onReceive";
                } else if (objK instanceof o) {
                    string = "receiveCatching";
                } else if (objK instanceof b) {
                    string = "sendBroadcast";
                } else if (objK instanceof s) {
                    string = "EB(" + objK + ')';
                } else if (kotlin.jvm.internal.i.a(objK, kotlinx.coroutines.channels.b.f) ? true : kotlin.jvm.internal.i.a(objK, kotlinx.coroutines.channels.b.g)) {
                    string = "resuming_sender";
                } else {
                    if (!(objK == null ? true : objK.equals(kotlinx.coroutines.channels.b.e) ? true : kotlin.jvm.internal.i.a(objK, kotlinx.coroutines.channels.b.i) ? true : kotlin.jvm.internal.i.a(objK, kotlinx.coroutines.channels.b.h) ? true : kotlin.jvm.internal.i.a(objK, kotlinx.coroutines.channels.b.k) ? true : kotlin.jvm.internal.i.a(objK, kotlinx.coroutines.channels.b.j) ? true : kotlin.jvm.internal.i.a(objK, kotlinx.coroutines.channels.b.l))) {
                        string = objK.toString();
                    }
                }
                if (obj2 != null) {
                    sb.append("(" + string + ',' + obj2 + "),");
                } else {
                    sb.append(string + ',');
                }
            }
            hVar = (h) hVar.b();
        } while (hVar != null);
        if (sb.length() == 0) {
            throw new NoSuchElementException("Char sequence is empty.");
        }
        if (sb.charAt(w.y(sb)) == ',') {
            kotlin.jvm.internal.i.e(sb.deleteCharAt(sb.length() - 1), "this.deleteCharAt(index)");
        }
        sb.append("]");
        return sb.toString();
    }

    public final h<E> u(long j2, h<E> hVar) {
        Object objA;
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j3;
        h<Object> hVar2 = kotlinx.coroutines.channels.b.a;
        BufferedChannelKt$createSegmentFunction$1 bufferedChannelKt$createSegmentFunction$1 = BufferedChannelKt$createSegmentFunction$1.INSTANCE;
        loop0: while (true) {
            objA = kotlinx.coroutines.internal.d.a(hVar, j2, bufferedChannelKt$createSegmentFunction$1);
            if (!b0.b(objA)) {
                a0 a0VarA = b0.a(objA);
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = h;
                    a0 a0Var = (a0) atomicReferenceFieldUpdater.get(this);
                    if (a0Var.c >= a0VarA.c) {
                        break loop0;
                    }
                    if (!a0VarA.i()) {
                        break;
                    }
                    do {
                        if (atomicReferenceFieldUpdater.compareAndSet(this, a0Var, a0VarA)) {
                            if (!a0Var.e()) {
                                break loop0;
                            }
                            a0Var.d();
                            break loop0;
                        }
                    } while (atomicReferenceFieldUpdater.get(this) == a0Var);
                    if (a0VarA.e()) {
                        a0VarA.d();
                    }
                }
            } else {
                break;
            }
        }
        if (b0.b(objA)) {
            C();
            if (hVar.c * ((long) kotlinx.coroutines.channels.b.b) < y()) {
                hVar.a();
                return null;
            }
        } else {
            h<E> hVar3 = (h) b0.a(objA);
            boolean zE = E();
            long j4 = hVar3.c;
            if (!zE && j2 <= e.get(this) / ((long) kotlinx.coroutines.channels.b.b)) {
                loop3: while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = i;
                    a0 a0Var2 = (a0) atomicReferenceFieldUpdater2.get(this);
                    if (a0Var2.c >= j4 || !hVar3.i()) {
                        break;
                    }
                    do {
                        if (atomicReferenceFieldUpdater2.compareAndSet(this, a0Var2, hVar3)) {
                            if (!a0Var2.e()) {
                                break loop3;
                            }
                            a0Var2.d();
                            break loop3;
                        }
                    } while (atomicReferenceFieldUpdater2.get(this) == a0Var2);
                    if (hVar3.e()) {
                        hVar3.d();
                    }
                }
            }
            if (j4 <= j2) {
                return hVar3;
            }
            long j5 = j4 * ((long) kotlinx.coroutines.channels.b.b);
            do {
                atomicLongFieldUpdater = d;
                j3 = atomicLongFieldUpdater.get(this);
                if (j3 >= j5) {
                    break;
                }
            } while (!atomicLongFieldUpdater.compareAndSet(this, j3, j5));
            if (j4 * ((long) kotlinx.coroutines.channels.b.b) < y()) {
                hVar3.a();
            }
        }
        return null;
    }

    @Nullable
    public final Throwable v() {
        return (Throwable) j.get(this);
    }

    public final Throwable w() {
        Throwable thV = v();
        return thV == null ? new ClosedReceiveChannelException("Channel was closed") : thV;
    }

    @NotNull
    public final Throwable x() {
        Throwable thV = v();
        return thV == null ? new ClosedSendChannelException("Channel was closed") : thV;
    }

    public final long y() {
        return c.get(this) & 1152921504606846975L;
    }
}
