package com.aliexpress.android.aehome.modules.recommend;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.open.nocaptcha.INoCaptchaComponent;
import java.util.List;
import kotlin.Result;
import kotlin.collections.EmptyList;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlinx.coroutines.f;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public long a;
    public long b;
    public boolean c;

    /* JADX INFO: renamed from: com.aliexpress.android.aehome.modules.recommend.a$a, reason: collision with other inner class name */
    public static final class C0036a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final long a;
        public final long b;

        public C0036a(long j, long j2) {
            this.a = j;
            this.b = j2;
        }

        public final long a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "2051101288") ? ((Long) iSurgeon.surgeon$dispatch("2051101288", new Object[]{this})).longValue() : this.a;
        }

        public final long b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1690825658") ? ((Long) iSurgeon.surgeon$dispatch("-1690825658", new Object[]{this})).longValue() : this.b;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1103530819")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1103530819", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0036a)) {
                return false;
            }
            C0036a c0036a = (C0036a) obj;
            return this.a == c0036a.a && this.b == c0036a.b;
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1126210310")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-1126210310", new Object[]{this})).intValue();
            }
            long j = this.a;
            int i = ((int) (j ^ (j >>> 32))) * 31;
            long j2 = this.b;
            return i + ((int) (j2 ^ (j2 >>> 32)));
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "961393226")) {
                return (String) iSurgeon.surgeon$dispatch("961393226", new Object[]{this});
            }
            StringBuilder sb = new StringBuilder("Token(loadGeneration=");
            sb.append(this.a);
            sb.append(", networkGeneration=");
            return androidx.appcompat.view.menu.a.b(sb, this.b, ')');
        }
    }

    @NotNull
    public final synchronized C0036a a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1665159651")) {
            return (C0036a) iSurgeon.surgeon$dispatch("-1665159651", new Object[]{this});
        }
        long j = this.a + 1;
        this.a = j;
        return new C0036a(j, this.b);
    }

    public final synchronized void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "811227417")) {
            iSurgeon.surgeon$dispatch("811227417", new Object[]{this});
        } else {
            this.c = true;
            this.a++;
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0039  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3, types: [kv1.l] */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v6, types: [kv1.l] */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Nullable
    public final Object c(@NotNull C0036a c0036a, @NotNull ax1.a aVar, @NotNull RecommendModule$loadCachedFloorsAsync$1.AnonymousClass1 anonymousClass1, @NotNull RecommendModule$loadCachedFloorsAsync$1.AnonymousClass2 anonymousClass2, @NotNull ContinuationImpl continuationImpl) {
        RecommendCacheLoadGate$loadAndApply$1 recommendCacheLoadGate$loadAndApply$1;
        a aVar2;
        Object obj;
        ?? r13;
        boolean zBooleanValue;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1582022595")) {
            return iSurgeon.surgeon$dispatch("1582022595", new Object[]{this, c0036a, aVar, anonymousClass1, anonymousClass2, continuationImpl});
        }
        if (continuationImpl instanceof RecommendCacheLoadGate$loadAndApply$1) {
            recommendCacheLoadGate$loadAndApply$1 = (RecommendCacheLoadGate$loadAndApply$1) continuationImpl;
            int i = recommendCacheLoadGate$loadAndApply$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                recommendCacheLoadGate$loadAndApply$1.label = i - Integer.MIN_VALUE;
            } else {
                recommendCacheLoadGate$loadAndApply$1 = new RecommendCacheLoadGate$loadAndApply$1(this, continuationImpl);
            }
        } else {
            recommendCacheLoadGate$loadAndApply$1 = new RecommendCacheLoadGate$loadAndApply$1(this, continuationImpl);
        }
        Object objC = recommendCacheLoadGate$loadAndApply$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = recommendCacheLoadGate$loadAndApply$1.label;
        if (i2 == 0) {
            g.b(objC);
            try {
                RecommendCacheLoadGate$loadAndApply$values$1$1 recommendCacheLoadGate$loadAndApply$values$1$1 = new RecommendCacheLoadGate$loadAndApply$values$1$1(anonymousClass1, null);
                recommendCacheLoadGate$loadAndApply$1.L$0 = this;
                recommendCacheLoadGate$loadAndApply$1.L$1 = c0036a;
                recommendCacheLoadGate$loadAndApply$1.L$2 = anonymousClass2;
                recommendCacheLoadGate$loadAndApply$1.label = 1;
                objC = f.c(aVar, recommendCacheLoadGate$loadAndApply$values$1$1, recommendCacheLoadGate$loadAndApply$1);
                if (objC == coroutineSingletons) {
                    return coroutineSingletons;
                }
                aVar2 = this;
                anonymousClass2 = anonymousClass2;
            } catch (Throwable th) {
                th = th;
                aVar2 = this;
                obj = Result.constructor-impl(g.a(th));
                r13 = anonymousClass2;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            anonymousClass2 = (l) recommendCacheLoadGate$loadAndApply$1.L$2;
            c0036a = (C0036a) recommendCacheLoadGate$loadAndApply$1.L$1;
            aVar2 = (a) recommendCacheLoadGate$loadAndApply$1.L$0;
            try {
                g.b(objC);
                anonymousClass2 = anonymousClass2;
            } catch (Throwable th2) {
                th = th2;
                obj = Result.constructor-impl(g.a(th));
                r13 = anonymousClass2;
            }
        }
        obj = Result.constructor-impl((List) objC);
        r13 = anonymousClass2;
        EmptyList emptyList = (List) (Result.isFailure-impl(obj) ? null : obj);
        if (emptyList == null) {
            emptyList = EmptyList.INSTANCE;
        }
        if (!emptyList.isEmpty()) {
            synchronized (aVar2) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1756867143")) {
                    zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("1756867143", new Object[]{aVar2, c0036a})).booleanValue();
                } else {
                    i.f(c0036a, INoCaptchaComponent.token);
                    zBooleanValue = !aVar2.c && c0036a.a() == aVar2.a && c0036a.b() == aVar2.b;
                }
            }
            if (zBooleanValue) {
                try {
                    r13.invoke(emptyList);
                    Result.constructor-impl(kotlin.l.a);
                } catch (Throwable th3) {
                    Result.constructor-impl(g.a(th3));
                }
                return kotlin.l.a;
            }
        }
        return kotlin.l.a;
    }

    public final void d(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "483566950")) {
            iSurgeon.surgeon$dispatch("483566950", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        if (z) {
            return;
        }
        synchronized (this) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "949256858")) {
                iSurgeon2.surgeon$dispatch("949256858", new Object[]{this});
            } else {
                this.b++;
            }
        }
    }
}
