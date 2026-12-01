package com.aliexpress.android.aehome.page.repo;

import com.alibaba.aliexpress.gundam.ocean.mtop.stream.response.GdmMtopStreamErrorResponse;
import com.alibaba.aliexpress.gundam.ocean.mtop.stream.response.GdmMtopStreamResponse;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.y;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class HomeStreamMergeSession {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final kv1.l<kv1.a<String>, kotlin.l> a;

    @NotNull
    public final kv1.l<kv1.a<String>, kotlin.l> b;

    @NotNull
    public final kv1.a<Long> c;

    @Nullable
    public HomeStreamMerger$execute$session$1$1$1 d;

    @NotNull
    public final Object e;

    @NotNull
    public final ArrayList<GdmMtopStreamResponse> f;

    @NotNull
    public final ArrayList<a> g;

    @Nullable
    public c h;
    public volatile long i;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final RemoteHomeDataSource.a a;
        public int b;
        public boolean c;

        @NotNull
        public final Object d = new Object();

        public a(@NotNull RemoteHomeDataSource.a aVar) {
            this.a = aVar;
        }

        public final int a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1081737106") ? ((Integer) iSurgeon.surgeon$dispatch("1081737106", new Object[]{this})).intValue() : this.b;
        }

        @NotNull
        public final Object b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1798376740") ? iSurgeon.surgeon$dispatch("-1798376740", new Object[]{this}) : this.d;
        }

        @NotNull
        public final b c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-2040437175") ? (b) iSurgeon.surgeon$dispatch("-2040437175", new Object[]{this}) : this.a;
        }

        public final boolean d() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-375914031") ? ((Boolean) iSurgeon.surgeon$dispatch("-375914031", new Object[]{this})).booleanValue() : this.c;
        }

        public final void e(int i) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-51727024")) {
                iSurgeon.surgeon$dispatch("-51727024", new Object[]{this, Integer.valueOf(i)});
            } else {
                this.b = i;
            }
        }

        public final void f() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "427531547")) {
                iSurgeon.surgeon$dispatch("427531547", new Object[]{this, Boolean.TRUE});
            } else {
                this.c = true;
            }
        }
    }

    public interface b {
        void a(@NotNull GdmMtopStreamResponse gdmMtopStreamResponse);

        void b(@Nullable GdmMtopStreamErrorResponse gdmMtopStreamErrorResponse, @Nullable Throwable th);

        void c();
    }

    public interface c {

        public static final class a implements c {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Nullable
            public final GdmMtopStreamErrorResponse a;

            @Nullable
            public final Throwable b;

            public a(@Nullable GdmMtopStreamErrorResponse gdmMtopStreamErrorResponse, @Nullable Throwable th) {
                this.a = gdmMtopStreamErrorResponse;
                this.b = th;
            }

            @Nullable
            public final GdmMtopStreamErrorResponse a() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-1882148598") ? (GdmMtopStreamErrorResponse) iSurgeon.surgeon$dispatch("-1882148598", new Object[]{this}) : this.a;
            }

            @Nullable
            public final Throwable b() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "1949061586") ? (Throwable) iSurgeon.surgeon$dispatch("1949061586", new Object[]{this}) : this.b;
            }
        }

        public static final class b implements c {

            @NotNull
            public static final b a = new b();
        }
    }

    public HomeStreamMergeSession(@NotNull kv1.l<? super kv1.a<String>, kotlin.l> lVar, @NotNull kv1.l<? super kv1.a<String>, kotlin.l> lVar2, @NotNull kv1.a<Long> aVar) {
        kotlin.jvm.internal.i.f(lVar, "logDebug");
        kotlin.jvm.internal.i.f(lVar2, "logError");
        kotlin.jvm.internal.i.f(aVar, "now");
        this.a = lVar;
        this.b = lVar2;
        this.c = aVar;
        this.e = new Object();
        this.f = new ArrayList<>();
        this.g = new ArrayList<>();
    }

    public final void a(@NotNull GdmMtopStreamResponse gdmMtopStreamResponse) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1477677486")) {
            iSurgeon.surgeon$dispatch("-1477677486", new Object[]{this, gdmMtopStreamResponse});
            return;
        }
        synchronized (this.e) {
            if (this.h != null) {
                return;
            }
            this.f.add(gdmMtopStreamResponse);
            final List listI0 = y.i0(this.g);
            this.a.invoke(new kv1.a<String>() { // from class: com.aliexpress.android.aehome.page.repo.HomeStreamMergeSession$dispatchChunk$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @NotNull
                public final String invoke() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "367225479")) {
                        return (String) iSurgeon2.surgeon$dispatch("367225479", new Object[]{this});
                    }
                    return "[StreamMerge] chunk#" + this.this$0.f.size() + " buffered, fanout=" + listI0.size();
                }
            });
            Iterator it = listI0.iterator();
            while (it.hasNext()) {
                e((a) it.next());
            }
        }
    }

    public final void b(@Nullable GdmMtopStreamErrorResponse gdmMtopStreamErrorResponse, @Nullable Throwable th) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "647958918")) {
            iSurgeon.surgeon$dispatch("647958918", new Object[]{this, gdmMtopStreamErrorResponse, th});
        } else {
            d(new c.a(gdmMtopStreamErrorResponse, th));
        }
    }

    public final void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1326565024")) {
            iSurgeon.surgeon$dispatch("1326565024", new Object[]{this});
        } else {
            d(c.b.a);
        }
    }

    public final void d(final c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-860181503")) {
            iSurgeon.surgeon$dispatch("-860181503", new Object[]{this, cVar});
            return;
        }
        synchronized (this.e) {
            try {
                if (this.h != null) {
                    return;
                }
                this.h = cVar;
                if (cVar instanceof c.b) {
                    this.i = ((Number) this.c.invoke()).longValue();
                }
                final List listI0 = y.i0(this.g);
                this.a.invoke(new kv1.a<String>() { // from class: com.aliexpress.android.aehome.page.repo.HomeStreamMergeSession$dispatchTerminal$1
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @NotNull
                    public final String invoke() {
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "-1351446140")) {
                            return (String) iSurgeon2.surgeon$dispatch("-1351446140", new Object[]{this});
                        }
                        StringBuilder sbA = androidx.appcompat.view.a.a("[StreamMerge] session terminal=", cVar instanceof HomeStreamMergeSession.c.b ? "finish" : "error", " subscribers=");
                        sbA.append(listI0.size());
                        sbA.append(" chunks=");
                        sbA.append(this.f.size());
                        return sbA.toString();
                    }
                });
                HomeStreamMerger$execute$session$1$1$1 homeStreamMerger$execute$session$1$1$1 = this.d;
                if (homeStreamMerger$execute$session$1$1$1 != null) {
                    homeStreamMerger$execute$session$1$1$1.invoke();
                }
                Iterator it = listI0.iterator();
                while (it.hasNext()) {
                    e((a) it.next());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void e(a aVar) {
        GdmMtopStreamResponse gdmMtopStreamResponse;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1578996847")) {
            iSurgeon.surgeon$dispatch("1578996847", new Object[]{this, aVar});
            return;
        }
        synchronized (aVar.b()) {
            while (true) {
                try {
                    synchronized (this.e) {
                        try {
                            if (aVar.a() < this.f.size()) {
                                gdmMtopStreamResponse = this.f.get(aVar.a());
                                aVar.e(aVar.a() + 1);
                            } else if (this.h == null || aVar.d()) {
                                gdmMtopStreamResponse = null;
                            } else {
                                aVar.f();
                                gdmMtopStreamResponse = this.h;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    if (gdmMtopStreamResponse != null) {
                        if (gdmMtopStreamResponse instanceof GdmMtopStreamResponse) {
                            try {
                                aVar.c().a(gdmMtopStreamResponse);
                            } catch (Throwable th2) {
                                this.b.invoke(new HomeStreamMergeSession$safeDispatch$1(th2));
                                q40.b.a.a("request", "safeDispatch", th2.getMessage());
                            }
                        } else if (gdmMtopStreamResponse instanceof c.a) {
                            try {
                                aVar.c().b(((c.a) gdmMtopStreamResponse).a(), ((c.a) gdmMtopStreamResponse).b());
                            } catch (Throwable th3) {
                                this.b.invoke(new HomeStreamMergeSession$safeDispatch$1(th3));
                                q40.b.a.a("request", "safeDispatch", th3.getMessage());
                            }
                        } else if (gdmMtopStreamResponse instanceof c.b) {
                            try {
                                aVar.c().c();
                            } catch (Throwable th4) {
                                this.b.invoke(new HomeStreamMergeSession$safeDispatch$1(th4));
                                q40.b.a.a("request", "safeDispatch", th4.getMessage());
                            }
                        }
                    }
                } catch (Throwable th5) {
                    throw th5;
                }
            }
        }
    }

    public final long f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1679420528") ? ((Long) iSurgeon.surgeon$dispatch("-1679420528", new Object[]{this})).longValue() : this.i;
    }

    public final boolean g() {
        boolean z;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1146225142")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1146225142", new Object[]{this})).booleanValue();
        }
        synchronized (this.e) {
            z = this.h instanceof c.a;
        }
        return z;
    }

    public final boolean h() {
        boolean z;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-955963851")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-955963851", new Object[]{this})).booleanValue();
        }
        synchronized (this.e) {
            z = this.h instanceof c.b;
        }
        return z;
    }

    public final boolean i() {
        boolean z;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "456510308")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("456510308", new Object[]{this})).booleanValue();
        }
        synchronized (this.e) {
            z = this.h != null;
        }
        return z;
    }

    public final void j(@Nullable HomeStreamMerger$execute$session$1$1$1 homeStreamMerger$execute$session$1$1$1) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1236577607")) {
            iSurgeon.surgeon$dispatch("1236577607", new Object[]{this, homeStreamMerger$execute$session$1$1$1});
        } else {
            this.d = homeStreamMerger$execute$session$1$1$1;
        }
    }

    public final boolean k(@NotNull RemoteHomeDataSource.a aVar, @NotNull final HomeStreamAttachState homeStreamAttachState, boolean z) {
        boolean z2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1776362205")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1776362205", new Object[]{this, aVar, homeStreamAttachState, Boolean.valueOf(z)})).booleanValue();
        }
        kotlin.jvm.internal.i.f(homeStreamAttachState, "state");
        a aVar2 = new a(aVar);
        synchronized (aVar2.b()) {
            synchronized (this.e) {
                try {
                    c cVar = this.h;
                    z2 = cVar == null || ((cVar instanceof c.b) && z);
                    if (z2) {
                        this.g.add(aVar2);
                    }
                } catch (Throwable th) {
                    throw th;
                }
                throw th;
            }
            if (!z2) {
                return false;
            }
            try {
                aVar.d(homeStreamAttachState);
            } catch (Throwable th2) {
                this.b.invoke(new HomeStreamMergeSession$safeDispatch$1(th2));
                q40.b.a.a("request", "safeDispatch", th2.getMessage());
            }
            this.a.invoke(new kv1.a<String>() { // from class: com.aliexpress.android.aehome.page.repo.HomeStreamMergeSession$subscribe$1$2
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @NotNull
                public final String invoke() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "765799948")) {
                        return (String) iSurgeon2.surgeon$dispatch("765799948", new Object[]{this});
                    }
                    return "[StreamMerge] attach state=" + homeStreamAttachState + " replay=" + this.f.size() + " subscribers=" + this.g.size();
                }
            });
            kotlin.l lVar = kotlin.l.a;
            e(aVar2);
            return true;
        }
    }

    public HomeStreamMergeSession() {
        this(new kv1.l<kv1.a<? extends String>, kotlin.l>() { // from class: com.aliexpress.android.aehome.page.repo.HomeStreamMergeSession.1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public final void invoke(@NotNull kv1.a<String> aVar) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1618298991")) {
                    iSurgeon.surgeon$dispatch("1618298991", new Object[]{this, aVar});
                } else {
                    kotlin.jvm.internal.i.f(aVar, "it");
                }
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((kv1.a<String>) obj);
                return kotlin.l.a;
            }
        }, new kv1.l<kv1.a<? extends String>, kotlin.l>() { // from class: com.aliexpress.android.aehome.page.repo.HomeStreamMergeSession.2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public final void invoke(@NotNull kv1.a<String> aVar) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "593605070")) {
                    iSurgeon.surgeon$dispatch("593605070", new Object[]{this, aVar});
                } else {
                    kotlin.jvm.internal.i.f(aVar, "it");
                }
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((kv1.a<String>) obj);
                return kotlin.l.a;
            }
        }, new kv1.a<Long>() { // from class: com.aliexpress.android.aehome.page.repo.HomeStreamMergeSession.3
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final Long m286invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "873011855")) {
                    return (Long) iSurgeon.surgeon$dispatch("873011855", new Object[]{this});
                }
                return 0L;
            }
        });
    }
}
