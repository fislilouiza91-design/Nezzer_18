package ex0;

import cd0.k;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
@SourceDebugExtension({"SMAP\nPageMonitorUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PageMonitorUtils.kt\ncom/aliexpress/module/placeorder/engine/utils/PageMonitorUtils\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,137:1\n1#2:138\n*E\n"})
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final e f52465a = new e();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final AtomicReference<a> f52466b = new AtomicReference<>(null);

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f52467a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f52468b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public long f52469c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public long f52470d;

        public final long a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1250101335") ? ((Long) iSurgeon.surgeon$dispatch("1250101335", new Object[]{this})).longValue() : this.f52469c;
        }

        @NotNull
        public final Map<String, String> b() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1744409588")) {
                return (Map) iSurgeon.surgeon$dispatch("-1744409588", new Object[]{this});
            }
            return null;
        }

        public final long c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1360135520") ? ((Long) iSurgeon.surgeon$dispatch("-1360135520", new Object[]{this})).longValue() : this.f52468b;
        }

        public final long d() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "2129986666") ? ((Long) iSurgeon.surgeon$dispatch("2129986666", new Object[]{this})).longValue() : this.f52467a;
        }

        public final long e() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1597449836") ? ((Long) iSurgeon.surgeon$dispatch("-1597449836", new Object[]{this})).longValue() : this.f52470d;
        }

        public final void f(long j12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1445261363")) {
                iSurgeon.surgeon$dispatch("-1445261363", new Object[]{this, Long.valueOf(j12)});
            } else {
                this.f52469c = j12;
            }
        }

        public final void g(long j12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1705536268")) {
                iSurgeon.surgeon$dispatch("1705536268", new Object[]{this, Long.valueOf(j12)});
            } else {
                this.f52468b = j12;
            }
        }

        public final void h(long j12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-153648358")) {
                iSurgeon.surgeon$dispatch("-153648358", new Object[]{this, Long.valueOf(j12)});
            } else {
                this.f52467a = j12;
            }
        }

        public final void i(@Nullable String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2001728985")) {
                iSurgeon.surgeon$dispatch("2001728985", new Object[]{this, str});
            }
        }

        public final void j(long j12) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1078540592")) {
                iSurgeon.surgeon$dispatch("1078540592", new Object[]{this, Long.valueOf(j12)});
            } else {
                this.f52470d = j12;
            }
        }
    }

    @NotNull
    public final Map<String, String> a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1360443576")) {
            return (Map) iSurgeon.surgeon$dispatch("1360443576", new Object[]{this});
        }
        a aVar = f52466b.get();
        if (aVar == null) {
            return new LinkedHashMap();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(aVar.b());
        return linkedHashMap;
    }

    public final long b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-346330504")) {
            return ((Long) iSurgeon.surgeon$dispatch("-346330504", new Object[]{this})).longValue();
        }
        AtomicReference<a> atomicReference = f52466b;
        a aVar = atomicReference.get();
        long jC = aVar != null ? aVar.c() : -1L;
        a aVar2 = atomicReference.get();
        return jC - (aVar2 != null ? aVar2.d() : -1L);
    }

    public final void c(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "97916628")) {
            iSurgeon.surgeon$dispatch("97916628", new Object[]{this, str});
            return;
        }
        a aVar = f52466b.get();
        if (aVar == null || aVar.a() >= 0) {
            return;
        }
        aVar.f(k.f6680a.a());
    }

    public final void d(@NotNull String pageName) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-602570363")) {
            iSurgeon.surgeon$dispatch("-602570363", new Object[]{this, pageName, Boolean.FALSE});
            return;
        }
        i.f(pageName, "pageName");
        a aVar = f52466b.get();
        if (aVar != null) {
            if (aVar.c() < 0) {
                aVar.g(k.f6680a.a());
            }
            aVar.b().put("bucket", "normal");
        }
    }

    public final void e(@NotNull String pageName) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "903240295")) {
            iSurgeon.surgeon$dispatch("903240295", new Object[]{this, pageName});
            return;
        }
        i.f(pageName, "pageName");
        a aVar = f52466b.get();
        if (aVar == null || aVar.d() >= 0) {
            return;
        }
        aVar.h(k.f6680a.a());
    }

    public final void f(@NotNull String str, boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1240341405")) {
            iSurgeon.surgeon$dispatch("-1240341405", new Object[]{this, str, Boolean.valueOf(z12)});
            return;
        }
        a aVar = f52466b.get();
        if (aVar != null) {
            if (aVar.e() < 0) {
                aVar.j(k.f6680a.a());
            }
            aVar.i(z12 ? "success" : "failed");
        }
    }
}
