package kotlinx.coroutines.debug.internal;

import java.text.SimpleDateFormat;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import kotlin.PublishedApi;
import kotlin.Result;
import kotlin.coroutines.h;
import kotlin.g;
import kotlin.jvm.Volatile;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.p;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@PublishedApi
@SourceDebugExtension({"SMAP\nDebugProbesImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DebugProbesImpl.kt\nkotlinx/coroutines/debug/internal/DebugProbesImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n+ 5 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 6 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,620:1\n150#1:638\n151#1,4:640\n156#1,5:645\n150#1:650\n151#1,4:652\n156#1,5:657\n1#2:621\n1#2:639\n1#2:651\n766#3:622\n857#3,2:623\n1208#3,2:625\n1238#3,4:627\n1855#3,2:665\n350#3,7:673\n1819#3,8:680\n603#4:631\n603#4:644\n603#4:656\n603#4:662\n1295#4,2:663\n37#5,2:632\n37#5,2:634\n37#5,2:636\n1627#6,6:667\n1735#6,6:688\n*S KotlinDebug\n*F\n+ 1 DebugProbesImpl.kt\nkotlinx/coroutines/debug/internal/DebugProbesImpl\n*L\n245#1:638\n245#1:640,4\n245#1:645,5\n252#1:650\n252#1:652,4\n252#1:657,5\n245#1:639\n252#1:651\n110#1:622\n110#1:623,2\n111#1:625,2\n111#1:627,4\n307#1:665,2\n416#1:673,7\n506#1:680,8\n154#1:631\n245#1:644\n252#1:656\n287#1:662\n288#1:663,2\n211#1:632,2\n212#1:634,2\n213#1:636,2\n355#1:667,6\n558#1:688,6\n*E\n"})
public final class c {

    @NotNull
    public static final c a = new c();

    @NotNull
    public static final ConcurrentWeakMap<a<?>, Boolean> b;

    @Nullable
    public static final l<Boolean, kotlin.l> c;

    @NotNull
    public static final ConcurrentWeakMap<gv1.b, kotlinx.coroutines.debug.internal.b> d;

    public static final class a<T> implements kotlin.coroutines.e<T>, gv1.b {
        @Override // gv1.b
        @Nullable
        public final gv1.b getCallerFrame() {
            throw null;
        }

        @Override // kotlin.coroutines.e
        @NotNull
        public final h getContext() {
            throw null;
        }

        @Override // gv1.b
        @Nullable
        public final StackTraceElement getStackTraceElement() {
            throw null;
        }

        @Override // kotlin.coroutines.e
        public final void resumeWith(@NotNull Object obj) {
            c.a.getClass();
            c.b.remove(this);
            throw null;
        }

        @NotNull
        public final String toString() {
            throw null;
        }
    }

    public static final class b {

        @Volatile
        private volatile int installations;

        static {
            AtomicIntegerFieldUpdater.newUpdater(b.class, "installations");
        }
    }

    /* JADX INFO: renamed from: kotlinx.coroutines.debug.internal.c$c, reason: collision with other inner class name */
    public static final class C0112c {

        @Volatile
        private volatile long sequenceNumber;

        static {
            AtomicLongFieldUpdater.newUpdater(C0112c.class, "sequenceNumber");
        }
    }

    static {
        Object objM42constructorimpl;
        a.a.a(a.c.class.getSimpleName(), new Exception());
        new SimpleDateFormat("yyyy/MM/dd HH:mm:ss");
        b = new ConcurrentWeakMap<>(false);
        try {
            Object objNewInstance = Class.forName("kotlinx.coroutines.debug.internal.ByteBuddyDynamicAttach").getConstructors()[0].newInstance(new Object[0]);
            i.d(objNewInstance, "null cannot be cast to non-null type kotlin.Function1<kotlin.Boolean, kotlin.Unit>");
            p.e(1, objNewInstance);
            objM42constructorimpl = Result.m42constructorimpl((l) objNewInstance);
        } catch (Throwable th) {
            objM42constructorimpl = Result.m42constructorimpl(g.a(th));
        }
        if (Result.m48isFailureimpl(objM42constructorimpl)) {
            objM42constructorimpl = null;
        }
        c = (l) objM42constructorimpl;
        d = new ConcurrentWeakMap<>(true);
        new b();
        new C0112c();
    }
}
