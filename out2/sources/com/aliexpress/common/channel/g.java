package com.aliexpress.common.channel;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class g implements com.aliexpress.common.channel.b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final Handler b = new Handler(Looper.getMainLooper());
    public static g c = null;
    public final i a = new i();

    public class a implements k {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.aliexpress.common.channel.k
        public final void a(Map map) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "690579446")) {
                iSurgeon.surgeon$dispatch("690579446", new Object[]{this, "preinstall_event", map});
            } else {
                g.b.postDelayed(new f(map), dh0.p.f() ? 1000L : 0L);
            }
        }
    }

    public class b implements e {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final void a(String str, String str2, String str3) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "901189526")) {
                iSurgeon.surgeon$dispatch("901189526", new Object[]{this, str, str2, str3});
            } else {
                com.aliexpress.service.utils.l.f(str, str2, str3);
            }
        }

        public final void b(String str, String str2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "431383559")) {
                iSurgeon.surgeon$dispatch("431383559", new Object[]{this, str, str2});
            } else {
                com.aliexpress.service.utils.l.k(str, str2);
            }
        }

        public final void c(String str, String str2, Throwable th, Object... objArr) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2025869565")) {
                iSurgeon.surgeon$dispatch("-2025869565", new Object[]{this, str, str2, th, objArr});
            } else {
                com.aliexpress.service.utils.l.i(str, str2, th, objArr);
            }
        }

        public final void d(String str, String str2, Throwable th, Object... objArr) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-333281963")) {
                iSurgeon.surgeon$dispatch("-333281963", new Object[]{this, str, str2, th, objArr});
            } else {
                com.aliexpress.service.utils.l.b(str, str2, th, objArr);
            }
        }

        public final void e(String str, String str2, Object... objArr) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1958384984")) {
                iSurgeon.surgeon$dispatch("1958384984", new Object[]{this, str, str2, objArr});
            } else {
                com.aliexpress.service.utils.l.c(str, str2, objArr);
            }
        }

        public final void f(String str, Throwable th, Object... objArr) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-314377397")) {
                iSurgeon.surgeon$dispatch("-314377397", new Object[]{this, str, th, objArr});
            } else {
                com.aliexpress.service.utils.l.d(str, th, objArr);
            }
        }

        public final void i(String str, String str2, Object... objArr) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1215182756")) {
                iSurgeon.surgeon$dispatch("-1215182756", new Object[]{this, str, str2, objArr});
            } else {
                com.aliexpress.service.utils.l.e(str, str2, objArr);
            }
        }

        public final void v(String str, String str2, Object... objArr) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1865601495")) {
                iSurgeon.surgeon$dispatch("-1865601495", new Object[]{this, str, str2, objArr});
            } else {
                com.aliexpress.service.utils.l.h(str, str2, objArr);
            }
        }

        public final void w(String str, String str2, Object... objArr) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1585251606")) {
                iSurgeon.surgeon$dispatch("-1585251606", new Object[]{this, str, str2, objArr});
            } else {
                com.aliexpress.service.utils.l.j(str, str2, objArr);
            }
        }

        public final void d(String str, String str2, Object... objArr) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1678035095")) {
                iSurgeon.surgeon$dispatch("1678035095", new Object[]{this, str, str2, objArr});
            } else {
                com.aliexpress.service.utils.l.a(str, str2, objArr);
            }
        }

        public final void e(String str, String str2, Throwable th, Object... objArr) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1454618332")) {
                iSurgeon.surgeon$dispatch("-1454618332", new Object[]{this, str, str2, th, objArr});
            } else {
                com.aliexpress.service.utils.l.g(str, str2, th, objArr);
            }
        }
    }

    public g(Context context) {
        c.c(context);
        j.a().c(new a());
        d.d().f(new b());
    }

    public static g d(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-456469674")) {
            return (g) iSurgeon.surgeon$dispatch("-456469674", new Object[]{context});
        }
        if (c == null) {
            synchronized (g.class) {
                try {
                    if (c == null) {
                        if (context == null) {
                            throw new NullPointerException("context can not be null");
                        }
                        c = new g(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return c;
    }

    @Override // com.aliexpress.common.channel.b
    public final void a(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1310766024")) {
            iSurgeon.surgeon$dispatch("1310766024", new Object[]{this, str});
        } else {
            d.e("ChannelSdk", android.taobao.windvane.embed.a.c("onChannelChanged subChannel: ", str), new Object[0]);
            this.a.a(str);
        }
    }

    public final String b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1680836481")) {
            return (String) iSurgeon.surgeon$dispatch("-1680836481", new Object[]{this});
        }
        d.e("ChannelSdk", "getChannel", new Object[0]);
        String strB = this.a.b();
        d.e("ChannelSdk", android.taobao.windvane.embed.a.c("final channel: ", strB), new Object[0]);
        return strB;
    }

    public final com.aliexpress.common.channel.b c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1754352936") ? (com.aliexpress.common.channel.b) iSurgeon.surgeon$dispatch("1754352936", new Object[]{this}) : this;
    }
}
