package com.aliexpress.android.aehome.page.repo;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.BiFunction;
import kotlin.jvm.internal.Ref$ObjectRef;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class o {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public static final ConcurrentHashMap<String, HomeStreamMergeSession> f18173g = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final w f18174a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final kv1.l<kv1.a<String>, kotlin.l> f18175b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final kv1.l<kv1.a<String>, kotlin.l> f18176c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final kv1.a<k> f18177d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final kv1.a<Long> f18178e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final ConcurrentHashMap<String, HomeStreamMergeSession> f18179f;

    public o() {
        throw null;
    }

    public o(w wVar, RemoteHomeDataSource$streamMerger$2.AnonymousClass2 logDebug, RemoteHomeDataSource$streamMerger$2.AnonymousClass3 logError, RemoteHomeDataSource$streamMerger$2.AnonymousClass4 anonymousClass4) {
        HomeStreamMerger$4 clock = new kv1.a<Long>() { // from class: com.aliexpress.android.aehome.page.repo.HomeStreamMerger$4
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kv1.a
            @NotNull
            public final Long invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "364555276") ? (Long) iSurgeon.surgeon$dispatch("364555276", new Object[]{this}) : Long.valueOf(System.currentTimeMillis());
            }
        };
        ConcurrentHashMap<String, HomeStreamMergeSession> sessions = f18173g;
        kotlin.jvm.internal.i.f(logDebug, "logDebug");
        kotlin.jvm.internal.i.f(logError, "logError");
        kotlin.jvm.internal.i.f(clock, "clock");
        kotlin.jvm.internal.i.f(sessions, "sessions");
        this.f18174a = wVar;
        this.f18175b = logDebug;
        this.f18176c = logError;
        this.f18177d = anonymousClass4;
        this.f18178e = clock;
        this.f18179f = sessions;
    }

    /* JADX WARN: Type inference failed for: r13v2, types: [com.aliexpress.android.aehome.page.repo.HomeStreamMerger$execute$session$1$1$1] */
    /* JADX WARN: Type inference failed for: r9v1, types: [T, com.aliexpress.android.aehome.page.repo.HomeStreamMergeSession] */
    public static HomeStreamMergeSession a(final o this$0, boolean z12, Ref$ObjectRef ref$ObjectRef, final f request, final String k12, HomeStreamMergeSession homeStreamMergeSession) {
        boolean zBooleanValue = true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1030554764")) {
            return (HomeStreamMergeSession) iSurgeon.surgeon$dispatch("-1030554764", new Object[]{this$0, Boolean.valueOf(z12), ref$ObjectRef, request, k12, homeStreamMergeSession});
        }
        kotlin.jvm.internal.i.f(this$0, "this$0");
        kotlin.jvm.internal.i.f(request, "$request");
        kotlin.jvm.internal.i.f(k12, "k");
        kv1.a<Long> aVar = this$0.f18178e;
        if (homeStreamMergeSession != null) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1553752344")) {
                zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("1553752344", new Object[]{this$0, homeStreamMergeSession, Boolean.valueOf(z12)})).booleanValue();
            } else if (homeStreamMergeSession.i() && (homeStreamMergeSession.g() || !z12 || aVar.invoke().longValue() - homeStreamMergeSession.f() > 1500)) {
                zBooleanValue = false;
            }
            if (zBooleanValue) {
                return homeStreamMergeSession;
            }
        }
        final ?? homeStreamMergeSession2 = new HomeStreamMergeSession(this$0.f18175b, this$0.f18176c, aVar);
        homeStreamMergeSession2.j(new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.aehome.page.repo.HomeStreamMerger$execute$session$1$1$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kv1.a
            public /* bridge */ /* synthetic */ kotlin.l invoke() {
                invoke2();
                return kotlin.l.f58020a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "159466575")) {
                    iSurgeon3.surgeon$dispatch("159466575", new Object[]{this});
                } else if (homeStreamMergeSession2.g() || !request.e()) {
                    this$0.f18179f.remove(k12, homeStreamMergeSession2);
                }
            }
        });
        ref$ObjectRef.element = homeStreamMergeSession2;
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

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [com.aliexpress.android.aehome.page.repo.n] */
    public final boolean c(@NotNull final f request, @NotNull RemoteHomeDataSource.a aVar) {
        final HomeStreamAttachState homeStreamAttachState;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "71269737")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("71269737", new Object[]{this, request, aVar})).booleanValue();
        }
        kotlin.jvm.internal.i.f(request, "request");
        final String strC = l.f18168a.c(request, this.f18177d.invoke());
        final boolean zA = request.a();
        while (true) {
            final Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
            ?? r12 = new BiFunction() { // from class: com.aliexpress.android.aehome.page.repo.n
                @Override // java.util.function.BiFunction
                public final Object apply(Object obj, Object obj2) {
                    return o.a(this.f18169a, zA, ref$ObjectRef, request, (String) obj, (HomeStreamMergeSession) obj2);
                }
            };
            ConcurrentHashMap<String, HomeStreamMergeSession> concurrentHashMap = this.f18179f;
            Object objCompute = concurrentHashMap.compute(strC, r12);
            if (objCompute == null) {
                throw new IllegalStateException("Required value was null.");
            }
            HomeStreamMergeSession homeStreamMergeSession = (HomeStreamMergeSession) objCompute;
            HomeStreamMergeSession homeStreamMergeSession2 = (HomeStreamMergeSession) ref$ObjectRef.element;
            if (homeStreamMergeSession2 != null) {
                homeStreamAttachState = HomeStreamAttachState.INITIATED;
            } else {
                homeStreamAttachState = homeStreamMergeSession.h() ? HomeStreamAttachState.REUSE_COMPLETED : HomeStreamAttachState.RIDE_IN_FLIGHT;
            }
            boolean zK = homeStreamMergeSession.k(aVar, homeStreamAttachState, zA);
            kv1.l<kv1.a<String>, kotlin.l> lVar = this.f18175b;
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

                    @Override // kv1.a
                    @NotNull
                    public final String invoke() {
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "-1101660954")) {
                            return (String) iSurgeon2.surgeon$dispatch("-1101660954", new Object[]{this});
                        }
                        return "[StreamMerge] " + homeStreamAttachState + " key#" + o.b(this, strC) + " activeSessions=" + this.f18179f.size();
                    }
                });
                if (homeStreamMergeSession2 != null) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-39634395")) {
                        iSurgeon2.surgeon$dispatch("-39634395", new Object[]{this, request, homeStreamMergeSession2});
                    } else {
                        try {
                            RemoteHomeDataSource$streamMerger$2.m31invoke$lambda0((RemoteHomeDataSource) this.f18174a.f18197a, request, homeStreamMergeSession2);
                        } catch (Throwable th2) {
                            this.f18176c.invoke(new kv1.a<String>() { // from class: com.aliexpress.android.aehome.page.repo.HomeStreamMerger$fireRealRequest$1
                                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                }

                                @Override // kv1.a
                                @NotNull
                                public final String invoke() {
                                    ISurgeon iSurgeon3 = $surgeonFlag;
                                    if (InstrumentAPI.support(iSurgeon3, "1852107371")) {
                                        return (String) iSurgeon3.surgeon$dispatch("1852107371", new Object[]{this});
                                    }
                                    StringBuilder sb2 = new StringBuilder("[StreamMerge] executor threw: ");
                                    sb2.append(th2.getClass().getSimpleName());
                                    sb2.append(": ");
                                    return i.a.a(th2, sb2);
                                }
                            });
                            homeStreamMergeSession2.b(null, th2);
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

                @Override // kv1.a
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
