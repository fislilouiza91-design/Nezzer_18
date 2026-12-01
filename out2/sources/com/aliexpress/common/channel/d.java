package com.aliexpress.common.channel;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static d c;
    public g.b a;
    public final a b = new a();

    public class a implements e {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final void a(String str, String str2, String str3) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "954619373")) {
                iSurgeon.surgeon$dispatch("954619373", new Object[]{this, str, str2, str3});
            }
        }

        public final void b(String str, String str2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "673105680")) {
                iSurgeon.surgeon$dispatch("673105680", new Object[]{this, str, str2});
            }
        }

        public final void c(String str, String str2, Throwable th, Object... objArr) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-129072308")) {
                iSurgeon.surgeon$dispatch("-129072308", new Object[]{this, str, str2, th, objArr});
            }
        }

        public final void d(String str, String str2, Object... objArr) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1177532590")) {
                iSurgeon.surgeon$dispatch("1177532590", new Object[]{this, str, str2, objArr});
            }
        }

        public final void e(String str, String str2, Object... objArr) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1457882479")) {
                iSurgeon.surgeon$dispatch("1457882479", new Object[]{this, str, str2, objArr});
            }
        }

        public final void f(String str, Throwable th, Object... objArr) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1341947860")) {
                iSurgeon.surgeon$dispatch("1341947860", new Object[]{this, str, th, objArr});
            }
        }

        public final void i(String str, String str2, Object... objArr) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1715685261")) {
                iSurgeon.surgeon$dispatch("-1715685261", new Object[]{this, str, str2, objArr});
            }
        }

        public final void v(String str, String str2, Object... objArr) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1928863296")) {
                iSurgeon.surgeon$dispatch("1928863296", new Object[]{this, str, str2, objArr});
            }
        }

        public final void w(String str, String str2, Object... objArr) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2085754111")) {
                iSurgeon.surgeon$dispatch("-2085754111", new Object[]{this, str, str2, objArr});
            }
        }

        public final void d(String str, String str2, Throwable th, Object... objArr) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1563515294")) {
                iSurgeon.surgeon$dispatch("1563515294", new Object[]{this, str, str2, th, objArr});
            }
        }

        public final void e(String str, String str2, Throwable th, Object... objArr) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "442178925")) {
                iSurgeon.surgeon$dispatch("442178925", new Object[]{this, str, str2, th, objArr});
            }
        }
    }

    public static void a(String str, Throwable th, Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1994374329")) {
            iSurgeon.surgeon$dispatch("-1994374329", new Object[]{str, th, objArr});
            return;
        }
        e eVarC = d().c();
        if (eVarC != null) {
            eVarC.f(str, th, objArr);
        }
    }

    public static void b(Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1794551516")) {
            iSurgeon.surgeon$dispatch("1794551516", new Object[]{"ChannelTrackProxy", "Events cannot be reported, Please invoke setChannelTrackProxy(ChannelTrackProxy mChannelTrackProxy) method first, to provide a ChannelTrackProxy object", objArr});
            return;
        }
        e eVarC = d().c();
        if (eVarC != null) {
            eVarC.e("ChannelTrackProxy", "Events cannot be reported, Please invoke setChannelTrackProxy(ChannelTrackProxy mChannelTrackProxy) method first, to provide a ChannelTrackProxy object", objArr);
        }
    }

    public static d d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "770318344")) {
            return (d) iSurgeon.surgeon$dispatch("770318344", new Object[0]);
        }
        if (c == null) {
            synchronized (d.class) {
                try {
                    if (c == null) {
                        c = new d();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return c;
    }

    public static void e(String str, String str2, Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1379016224")) {
            iSurgeon.surgeon$dispatch("-1379016224", new Object[]{str, str2, objArr});
            return;
        }
        e eVarC = d().c();
        if (eVarC != null) {
            eVarC.i(str, str2, objArr);
        }
    }

    public static void g(String str, String str2, Object... objArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1749085074")) {
            iSurgeon.surgeon$dispatch("-1749085074", new Object[]{str, str2, objArr});
            return;
        }
        e eVarC = d().c();
        if (eVarC != null) {
            eVarC.w(str, str2, objArr);
        }
    }

    public final e c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1239761298")) {
            return (e) iSurgeon.surgeon$dispatch("1239761298", new Object[]{this});
        }
        g.b bVar = this.a;
        return bVar == null ? this.b : bVar;
    }

    public final void f(g.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1863138724")) {
            iSurgeon.surgeon$dispatch("-1863138724", new Object[]{this, bVar});
        } else {
            this.a = bVar;
        }
    }
}
