package com.aliexpress.android.aehome.page.repo;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.BiFunction;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class o {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final ConcurrentHashMap<String, HomeStreamMergeSession> g = new ConcurrentHashMap<>();

    @NotNull
    public final w a;

    @NotNull
    public final kv1.l<kv1.a<String>, kotlin.l> b;

    @NotNull
    public final kv1.l<kv1.a<String>, kotlin.l> c;

    @NotNull
    public final kv1.a<k> d;

    @NotNull
    public final kv1.a<Long> e;

    @NotNull
    public final ConcurrentHashMap<String, HomeStreamMergeSession> f;

    public o() {
        throw null;
    }

    public o(w wVar, RemoteHomeDataSource$streamMerger$2.AnonymousClass2 anonymousClass2, RemoteHomeDataSource$streamMerger$2.AnonymousClass3 anonymousClass3, RemoteHomeDataSource$streamMerger$2.AnonymousClass4 anonymousClass4) {
        HomeStreamMerger$4 homeStreamMerger$4 = new kv1.a<Long>() { // from class: com.aliexpress.android.aehome.page.repo.HomeStreamMerger$4
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final Long m292invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "364555276") ? (Long) iSurgeon.surgeon$dispatch("364555276", new Object[]{this}) : Long.valueOf(System.currentTimeMillis());
            }
        };
        ConcurrentHashMap<String, HomeStreamMergeSession> concurrentHashMap = g;
        kotlin.jvm.internal.i.f(anonymousClass2, "logDebug");
        kotlin.jvm.internal.i.f(anonymousClass3, "logError");
        kotlin.jvm.internal.i.f(homeStreamMerger$4, "clock");
        kotlin.jvm.internal.i.f(concurrentHashMap, "sessions");
        this.a = wVar;
        this.b = anonymousClass2;
        this.c = anonymousClass3;
        this.d = anonymousClass4;
        this.e = homeStreamMerger$4;
        this.f = concurrentHashMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v2, types: [com.aliexpress.android.aehome.page.repo.HomeStreamMerger$execute$session$1$1$1] */
    public static HomeStreamMergeSession a(final o oVar, boolean z, Ref.ObjectRef objectRef, final f fVar, final String str, HomeStreamMergeSession homeStreamMergeSession) {
        boolean zBooleanValue = true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1030554764")) {
            return (HomeStreamMergeSession) iSurgeon.surgeon$dispatch("-1030554764", new Object[]{oVar, Boolean.valueOf(z), objectRef, fVar, str, homeStreamMergeSession});
        }
        kotlin.jvm.internal.i.f(oVar, "this$0");
        kotlin.jvm.internal.i.f(fVar, "$request");
        kotlin.jvm.internal.i.f(str, "k");
        kv1.a<Long> aVar = oVar.e;
        if (homeStreamMergeSession != null) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1553752344")) {
                zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("1553752344", new Object[]{oVar, homeStreamMergeSession, Boolean.valueOf(z)})).booleanValue();
            } else if (homeStreamMergeSession.i() && (homeStreamMergeSession.g() || !z || ((Number) aVar.invoke()).longValue() - homeStreamMergeSession.f() > 1500)) {
                zBooleanValue = false;
            }
            if (zBooleanValue) {
                return homeStreamMergeSession;
            }
        }
        final HomeStreamMergeSession homeStreamMergeSession2 = new HomeStreamMergeSession(oVar.b, oVar.c, aVar);
        homeStreamMergeSession2.j(new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.aehome.page.repo.HomeStreamMerger$execute$session$1$1$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m295invoke();
                return kotlin.l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m295invoke() {
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "159466575")) {
                    iSurgeon3.surgeon$dispatch("159466575", new Object[]{this});
                } else if (homeStreamMergeSession2.g() || !fVar.e()) {
                    oVar.f.remove(str, homeStreamMergeSession2);
                }
            }
        });
        objectRef.element = homeStreamMergeSession2;
        return homeStreamMergeSession2;
    }

    public static final String b(o oVar, String str) {
        oVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1220125834")) {
            return (String) iSurgeon.surgeon$dispatch("1220125834", new Object[]{oVar, str});
        }
        String hexString = Integer.toHexString(str.hashCode());
        kotlin.jvm.internal.i.e(hexString, "toHexString(key.hashCode())");
        return hexString;
    }

    /* JADX WARN: Type inference failed for: r7v0, types: [com.aliexpress.android.aehome.page.repo.n] */
    public final boolean c(@NotNull final f fVar, @NotNull RemoteHomeDataSource.a aVar) {
        final HomeStreamAttachState homeStreamAttachState;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "71269737")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("71269737", new Object[]{this, fVar, aVar})).booleanValue();
        }
        kotlin.jvm.internal.i.f(fVar, "request");
        final String strC = l.a.c(fVar, (k) this.d.invoke());
        final boolean zA = fVar.a();
        while (true) {
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            ?? r7 = new BiFunction() { // from class: com.aliexpress.android.aehome.page.repo.n
                @Override // java.util.function.BiFunction
                public final Object apply(Object obj, Object obj2) {
                    return o.a(this.a, zA, objectRef, fVar, (String) obj, (HomeStreamMergeSession) obj2);
                }
            };
            ConcurrentHashMap<String, HomeStreamMergeSession> concurrentHashMap = this.f;
            Object objCompute = concurrentHashMap.compute(strC, r7);
            if (objCompute == null) {
                throw new IllegalStateException("Required value was null.");
            }
            HomeStreamMergeSession homeStreamMergeSession = (HomeStreamMergeSession) objCompute;
            HomeStreamMergeSession homeStreamMergeSession2 = (HomeStreamMergeSession) objectRef.element;
            if (homeStreamMergeSession2 != null) {
                homeStreamAttachState = HomeStreamAttachState.INITIATED;
            } else {
                homeStreamAttachState = homeStreamMergeSession.h() ? HomeStreamAttachState.REUSE_COMPLETED : HomeStreamAttachState.RIDE_IN_FLIGHT;
            }
            boolean zK = homeStreamMergeSession.k(aVar, homeStreamAttachState, zA);
            kv1.l<kv1.a<String>, kotlin.l> lVar = this.b;
            if (zK) {
                if (homeStreamAttachState == HomeStreamAttachState.REUSE_COMPLETED) {
                    concurrentHashMap.remove(strC, homeStreamMergeSession);
                }
                lVar.invoke(new kv1.a<String>() { // from class: com.aliexpress.android.aehome.page.repo.HomeStreamMerger$execute$2
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @NotNull
                    public final String invoke() {
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "-1101660954")) {
                            return (String) iSurgeon2.surgeon$dispatch("-1101660954", new Object[]{this});
                        }
                        return "[StreamMerge] " + homeStreamAttachState + " key#" + o.b(this, strC) + " activeSessions=" + this.f.size();
                    }
                });
                if (homeStreamMergeSession2 != null) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-39634395")) {
                        iSurgeon2.surgeon$dispatch("-39634395", new Object[]{this, fVar, homeStreamMergeSession2});
                    } else {
                        try {
                            RemoteHomeDataSource$streamMerger$2.m297invoke$lambda0((RemoteHomeDataSource) this.a.a, fVar, homeStreamMergeSession2);
                        } catch (Throwable th) {
                            this.c.invoke(new kv1.a<String>() { // from class: com.aliexpress.android.aehome.page.repo.HomeStreamMerger$fireRealRequest$1
                                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                }

                                @NotNull
                                public final String invoke() {
                                    ISurgeon iSurgeon3 = $surgeonFlag;
                                    if (InstrumentAPI.support(iSurgeon3, "1852107371")) {
                                        return (String) iSurgeon3.surgeon$dispatch("1852107371", new Object[]{this});
                                    }
                                    StringBuilder sb = new StringBuilder("[StreamMerge] executor threw: ");
                                    sb.append(th.getClass().getSimpleName());
                                    sb.append(": ");
                                    return i.a.a(th, sb);
                                }
                            });
                            homeStreamMergeSession2.b(null, th);
                        }
                    }
                }
                return homeStreamAttachState != HomeStreamAttachState.INITIATED;
            }
            lVar.invoke(new kv1.a<String>() { // from class: com.aliexpress.android.aehome.page.repo.HomeStreamMerger$execute$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @NotNull
                public final String invoke() {
                    ISurgeon iSurgeon3 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon3, "-1794762651")) {
                        return (String) iSurgeon3.surgeon$dispatch("-1794762651", new Object[]{this});
                    }
                    return "[StreamMerge] session terminated during attach, rebuild key#" + o.b(this.this$0, strC);
                }
            });
        }
    }
}
