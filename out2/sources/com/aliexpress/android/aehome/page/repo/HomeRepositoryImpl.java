package com.aliexpress.android.aehome.page.repo;

import aa0.z0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.common.apibase.util.CurrencyUtil;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.NoWhenBranchMatchedException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class HomeRepositoryImpl implements r {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final q a;

    @NotNull
    public final kv1.l<kv1.a<String>, kotlin.l> b;

    @NotNull
    public final AtomicBoolean c;

    @NotNull
    public final Object d;

    @Nullable
    public b e;

    @Nullable
    public a f;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final f a;

        @NotNull
        public final i b;

        @NotNull
        public final b c;

        public a(@NotNull f fVar, @NotNull i iVar, @NotNull b bVar) {
            kotlin.jvm.internal.i.f(fVar, "request");
            kotlin.jvm.internal.i.f(bVar, "context");
            this.a = fVar;
            this.b = iVar;
            this.c = bVar;
        }

        @NotNull
        public final i a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-836978970") ? (i) iSurgeon.surgeon$dispatch("-836978970", new Object[]{this}) : this.b;
        }

        @NotNull
        public final b b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1858582853") ? (b) iSurgeon.surgeon$dispatch("1858582853", new Object[]{this}) : this.c;
        }

        @NotNull
        public final f c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-829352176") ? (f) iSurgeon.surgeon$dispatch("-829352176", new Object[]{this}) : this.a;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1109614831")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1109614831", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return kotlin.jvm.internal.i.a(this.a, aVar.a) && kotlin.jvm.internal.i.a(this.b, aVar.b) && kotlin.jvm.internal.i.a(this.c, aVar.c);
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-904588634") ? ((Integer) iSurgeon.surgeon$dispatch("-904588634", new Object[]{this})).intValue() : this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1149997598")) {
                return (String) iSurgeon.surgeon$dispatch("1149997598", new Object[]{this});
            }
            return "PendingStream(request=" + this.a + ", callback=" + this.b + ", context=" + this.c + ')';
        }
    }

    public static final class b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final String a;

        @NotNull
        public final String b;

        public b(@NotNull String str, @NotNull String str2) {
            this.a = str;
            this.b = str2;
        }

        public final boolean equals(@Nullable Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "718077252")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("718077252", new Object[]{this, obj})).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return kotlin.jvm.internal.i.a(this.a, bVar.a) && kotlin.jvm.internal.i.a(this.b, bVar.b);
        }

        public final int hashCode() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1461454597") ? ((Integer) iSurgeon.surgeon$dispatch("-1461454597", new Object[]{this})).intValue() : this.b.hashCode() + (this.a.hashCode() * 31);
        }

        @NotNull
        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1897234537")) {
                return (String) iSurgeon.surgeon$dispatch("1897234537", new Object[]{this});
            }
            StringBuilder sb = new StringBuilder("RequestContext(country=");
            sb.append(this.a);
            sb.append(", currency=");
            return z0.b(sb, this.b, ')');
        }
    }

    public HomeRepositoryImpl() {
        this(null, 3);
    }

    public static void d(HomeRepositoryImpl homeRepositoryImpl, com.aliexpress.android.aehome.page.j jVar, final HomeResult homeResult) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2015435542")) {
            iSurgeon.surgeon$dispatch("2015435542", new Object[]{homeRepositoryImpl, jVar, homeResult});
            return;
        }
        kotlin.jvm.internal.i.f(homeRepositoryImpl, "this$0");
        homeRepositoryImpl.b.invoke(new kv1.a<String>() { // from class: com.aliexpress.android.aehome.page.repo.HomeRepositoryImpl$executeSubTab$2$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            @NotNull
            public final String invoke() throws NoWhenBranchMatchedException {
                String str;
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-791796424")) {
                    return (String) iSurgeon2.surgeon$dispatch("-791796424", new Object[]{this});
                }
                HomeResult homeResult2 = homeResult;
                if (homeResult2 instanceof HomeResult.b) {
                    str = "Success";
                } else {
                    if (!(homeResult2 instanceof HomeResult.a)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    str = "Failure code=" + ((HomeResult.a) homeResult).a();
                }
                return android.taobao.windvane.embed.a.c("[Repo] subTab result ", str);
            }
        });
        com.aliexpress.android.aehome.page.l.U0((com.aliexpress.android.aehome.page.l) jVar.a, (fw.b) jVar.b, homeResult);
    }

    public static final void e(HomeRepositoryImpl homeRepositoryImpl) {
        final a aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1171008902")) {
            iSurgeon.surgeon$dispatch("1171008902", new Object[]{homeRepositoryImpl});
            return;
        }
        synchronized (homeRepositoryImpl.d) {
            homeRepositoryImpl.c.set(false);
            aVar = null;
            homeRepositoryImpl.e = null;
            a aVar2 = homeRepositoryImpl.f;
            if (aVar2 != null) {
                homeRepositoryImpl.f = null;
                homeRepositoryImpl.c.set(true);
                homeRepositoryImpl.e = aVar2.b();
                aVar = aVar2;
            }
        }
        if (aVar == null) {
            return;
        }
        homeRepositoryImpl.b.invoke(new kv1.a<String>() { // from class: com.aliexpress.android.aehome.page.repo.HomeRepositoryImpl$finishAndDrainPendingStream$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            @NotNull
            public final String invoke() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1161426269")) {
                    return (String) iSurgeon2.surgeon$dispatch("-1161426269", new Object[]{this});
                }
                return "[Repo] execute pending stream request streamId=" + aVar.c().g();
            }
        });
        homeRepositoryImpl.f(aVar.c(), aVar.a());
    }

    @Override // com.aliexpress.android.aehome.page.repo.r
    public final boolean a(@NotNull final f fVar, @NotNull i iVar) {
        final b bVar;
        boolean z = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-384089556")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-384089556", new Object[]{this, fVar, iVar})).booleanValue();
        }
        kotlin.jvm.internal.i.f(fVar, "request");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-280222656")) {
            bVar = (b) iSurgeon2.surgeon$dispatch("-280222656", new Object[]{this});
        } else {
            String strG = tg0.e.q().g();
            kotlin.jvm.internal.i.e(strG, "getInstance().countryCode");
            String appCurrencyCode = CurrencyUtil.getAppCurrencyCode();
            kotlin.jvm.internal.i.e(appCurrencyCode, "getAppCurrencyCode()");
            bVar = new b(strG, appCurrencyCode);
        }
        synchronized (this.d) {
            try {
                if (this.c.get()) {
                    final b bVar2 = this.e;
                    if (bVar2 == null || bVar2.equals(bVar)) {
                        if (bVar2 != null && bVar2.equals(bVar)) {
                            this.f = null;
                        }
                        this.b.invoke(new kv1.a<String>() { // from class: com.aliexpress.android.aehome.page.repo.HomeRepositoryImpl$executeStream$shouldExecute$1$2
                            private static transient /* synthetic */ ISurgeon $surgeonFlag;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @NotNull
                            public final String invoke() {
                                ISurgeon iSurgeon3 = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon3, "-798501535")) {
                                    return (String) iSurgeon3.surgeon$dispatch("-798501535", new Object[]{this});
                                }
                                return "[Repo] reject duplicate stream request streamId=" + fVar.g() + " active=" + bVar2 + " incoming=" + bVar;
                            }
                        });
                        return false;
                    }
                    this.f = new a(fVar, iVar, bVar);
                    this.b.invoke(new kv1.a<String>() { // from class: com.aliexpress.android.aehome.page.repo.HomeRepositoryImpl$executeStream$shouldExecute$1$1
                        private static transient /* synthetic */ ISurgeon $surgeonFlag;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @NotNull
                        public final String invoke() {
                            ISurgeon iSurgeon3 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon3, "-1491603232")) {
                                return (String) iSurgeon3.surgeon$dispatch("-1491603232", new Object[]{this});
                            }
                            return "[Repo] queue locale-changed stream request streamId=" + fVar.g() + " active=" + bVar2 + " pending=" + bVar;
                        }
                    });
                } else {
                    this.c.set(true);
                    this.e = bVar;
                    z = true;
                }
                if (z) {
                    f(fVar, iVar);
                }
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.aliexpress.android.aehome.page.repo.r
    public final boolean b(@NotNull f fVar, @NotNull com.aliexpress.android.aehome.page.g.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1303547223")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1303547223", new Object[]{this, fVar, bVar})).booleanValue();
        }
        boolean zCompareAndSet = this.c.compareAndSet(false, true);
        kv1.l<kv1.a<String>, kotlin.l> lVar = this.b;
        if (!zCompareAndSet) {
            lVar.invoke(new kv1.a<String>() { // from class: com.aliexpress.android.aehome.page.repo.HomeRepositoryImpl$executeCDNStream$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @NotNull
                public final String invoke() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    return InstrumentAPI.support(iSurgeon2, "-418096294") ? (String) iSurgeon2.surgeon$dispatch("-418096294", new Object[]{this}) : "[Repo] reject duplicate CDN stream request";
                }
            });
            return false;
        }
        lVar.invoke(new kv1.a<String>() { // from class: com.aliexpress.android.aehome.page.repo.HomeRepositoryImpl$executeCDNStream$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @NotNull
            public final String invoke() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon2, "275005403") ? (String) iSurgeon2.surgeon$dispatch("275005403", new Object[]{this}) : "[Repo] executeCDNStream";
            }
        });
        new com.aliexpress.android.aehome.page.repo.b().b(new HomeRepositoryImpl$executeCDNStream$3(this, bVar));
        return true;
    }

    @Override // com.aliexpress.android.aehome.page.repo.r
    public final void c(@NotNull final f fVar, @NotNull com.aliexpress.android.aehome.page.j jVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "600153760")) {
            iSurgeon.surgeon$dispatch("600153760", new Object[]{this, fVar, jVar});
            return;
        }
        kotlin.jvm.internal.i.f(fVar, "request");
        this.b.invoke(new kv1.a<String>() { // from class: com.aliexpress.android.aehome.page.repo.HomeRepositoryImpl$executeSubTab$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            @NotNull
            public final String invoke() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1698386794")) {
                    return (String) iSurgeon2.surgeon$dispatch("1698386794", new Object[]{this});
                }
                StringBuilder sb = new StringBuilder("[Repo] executeSubTab streamId=");
                sb.append(fVar.g());
                sb.append(" tppParams=");
                sb.append(fVar.h() != null);
                return sb.toString();
            }
        });
        this.a.a(fVar, new e(this, jVar));
    }

    public final void f(final f fVar, i iVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1758957445")) {
            iSurgeon.surgeon$dispatch("1758957445", new Object[]{this, fVar, iVar});
        } else {
            this.b.invoke(new kv1.a<String>() { // from class: com.aliexpress.android.aehome.page.repo.HomeRepositoryImpl$executeStreamInternal$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                {
                    super(0);
                }

                @NotNull
                public final String invoke() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "1446150802")) {
                        return (String) iSurgeon2.surgeon$dispatch("1446150802", new Object[]{this});
                    }
                    return "[Repo] executeStream streamId=" + fVar.g() + " moduleId=" + fVar.d();
                }
            });
            this.a.b(fVar, new HomeRepositoryImpl$executeStreamInternal$2(iVar, this));
        }
    }

    public HomeRepositoryImpl(RemoteHomeDataSource remoteHomeDataSource, int i) {
        remoteHomeDataSource = (i & 1) != 0 ? new RemoteHomeDataSource() : remoteHomeDataSource;
        AnonymousClass1 anonymousClass1 = new kv1.l<kv1.a<? extends String>, kotlin.l>() { // from class: com.aliexpress.android.aehome.page.repo.HomeRepositoryImpl.1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((kv1.a<String>) obj);
                return kotlin.l.a;
            }

            public final void invoke(@NotNull kv1.a<String> aVar) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "625379779")) {
                    iSurgeon.surgeon$dispatch("625379779", new Object[]{this, aVar});
                    return;
                }
                kotlin.jvm.internal.i.f(aVar, "message");
                vw.e eVar = vw.e.a;
                if (eVar.f()) {
                    String str = (String) aVar.invoke();
                    System.out.println((Object) ("HomeFlowLog_New: " + ((String) aVar.invoke())));
                    if (eVar.g()) {
                        eVar.a().add(str);
                    }
                }
            }
        };
        kotlin.jvm.internal.i.f(anonymousClass1, "logDebug");
        this.a = remoteHomeDataSource;
        this.b = anonymousClass1;
        this.c = new AtomicBoolean(false);
        this.d = new Object();
    }
}
