package jf;

import android.util.Log;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import hf.c;
import hf.d;
import hf.e;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final a f14232a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final boolean f14233b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final gf.b f14234c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public static final c f14235d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public static final hf.b f14236e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public static final hf.a f14237f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public static final d f14238g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public static final e f14239h;

    public static final class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final hf.b a() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1524097073") ? (hf.b) iSurgeon.surgeon$dispatch("-1524097073", new Object[]{this}) : b.f14236e;
        }

        @NotNull
        public final c b() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-898340365") ? (c) iSurgeon.surgeon$dispatch("-898340365", new Object[]{this}) : b.f14235d;
        }

        @NotNull
        public final d c() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1680713907") ? (d) iSurgeon.surgeon$dispatch("1680713907", new Object[]{this}) : b.f14238g;
        }

        public final boolean d() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "680487302") ? ((Boolean) iSurgeon.surgeon$dispatch("680487302", new Object[]{this})).booleanValue() : b.f14233b;
        }

        @NotNull
        public final e e() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-571861735") ? (e) iSurgeon.surgeon$dispatch("-571861735", new Object[]{this}) : b.f14239h;
        }

        @NotNull
        public final hf.a f() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1526071824") ? (hf.a) iSurgeon.surgeon$dispatch("-1526071824", new Object[]{this}) : b.f14237f;
        }

        @NotNull
        public final gf.b g() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1628944691") ? (gf.b) iSurgeon.surgeon$dispatch("-1628944691", new Object[]{this}) : b.f14234c;
        }
    }

    static {
        f14233b = com.alibaba.aliexpress.painter.util.c.d() || Log.isLoggable("newPainterParam", 2);
        f14234c = new gf.b();
        f14235d = new c();
        f14236e = new hf.b();
        f14237f = new hf.a();
        f14238g = new d();
        f14239h = new e();
    }
}
