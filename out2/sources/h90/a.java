package h90;

import android.content.Context;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.tracking.ui.tracking.TrackingFragment$initComponents$components$1;
import com.aliexpress.android.tracking.ui.tracking.TrackingFragment$initComponents$components$2;
import com.aliexpress.android.tracking.ui.tracking.TrackingFragment$initComponents$components$3;
import i90.d;
import java.util.HashMap;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import p90.c;
import q90.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final a a = new a();

    /* JADX INFO: renamed from: h90.a$a, reason: collision with other inner class name */
    public static final class C0130a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final d a;

        @NotNull
        public final q90.b b;

        public C0130a(@NotNull d dVar, @NotNull q90.b bVar) {
            this.a = dVar;
            this.b = bVar;
        }

        @NotNull
        public final i90.a a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1334536617") ? (i90.a) iSurgeon.surgeon$dispatch("-1334536617", new Object[]{this}) : this.a;
        }

        @NotNull
        public final q90.b b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1075210513") ? (q90.b) iSurgeon.surgeon$dispatch("1075210513", new Object[]{this}) : this.b;
        }
    }

    public static final class b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final TrackingFragment$initComponents$components$1 a;

        @NotNull
        public final TrackingFragment$initComponents$components$2 b;

        @NotNull
        public final TrackingFragment$initComponents$components$3 c;

        public b(@NotNull TrackingFragment$initComponents$components$1 trackingFragment$initComponents$components$1, @NotNull TrackingFragment$initComponents$components$2 trackingFragment$initComponents$components$2, @NotNull TrackingFragment$initComponents$components$3 trackingFragment$initComponents$components$3) {
            this.a = trackingFragment$initComponents$components$1;
            this.b = trackingFragment$initComponents$components$2;
            this.c = trackingFragment$initComponents$components$3;
        }

        @NotNull
        public final kv1.a<l> a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1184228392") ? (kv1.a) iSurgeon.surgeon$dispatch("-1184228392", new Object[]{this}) : this.a;
        }

        @NotNull
        public final kv1.l<lt.d, l> b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1806169578") ? (kv1.l) iSurgeon.surgeon$dispatch("1806169578", new Object[]{this}) : this.c;
        }

        @NotNull
        public final kv1.a<l> c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-261640673") ? (kv1.a) iSurgeon.surgeon$dispatch("-261640673", new Object[]{this}) : this.b;
        }
    }

    @NotNull
    public final C0130a a(@NotNull Context context, @NotNull io.reactivex.disposables.a aVar, @NotNull HashMap<String, String> map, @NotNull b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1899026866")) {
            return (C0130a) iSurgeon.surgeon$dispatch("1899026866", new Object[]{this, context, aVar, map, bVar});
        }
        i.f(aVar, "disposable");
        d dVar = new d(context);
        e eVar = new e(new c(dVar), new p90.e(), new p90.a());
        l90.b bVar2 = new l90.b();
        bVar2.a().clear();
        bVar2.a().putAll(map);
        return new C0130a(dVar, new q90.b(new q90.d(eVar, aVar, bVar2, bVar.a(), bVar.c(), bVar.b())));
    }
}
