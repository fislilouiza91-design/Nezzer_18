package com.aliexpress.common.channel;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;
import java.util.Random;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class j {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static j f25278c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public g.a f25279a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f25280b = new a();

    public class a implements k {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.aliexpress.common.channel.k
        public final void a(Map map) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "193297029")) {
                iSurgeon.surgeon$dispatch("193297029", new Object[]{this, "preinstall_event", map});
            } else {
                d.b(new Object[0]);
            }
        }
    }

    public static j a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-158780614")) {
            return (j) iSurgeon.surgeon$dispatch("-158780614", new Object[0]);
        }
        if (f25278c == null) {
            synchronized (j.class) {
                try {
                    if (f25278c == null) {
                        f25278c = new j();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f25278c;
    }

    public static void b(String str, Map<String, String> map) {
        k kVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1938941326")) {
            iSurgeon.surgeon$dispatch("-1938941326", new Object[]{str, map});
            return;
        }
        if (new Random().nextInt(100000) == 0) {
            j jVarA = a();
            jVarA.getClass();
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1810974585")) {
                kVar = (k) iSurgeon2.surgeon$dispatch("1810974585", new Object[]{jVarA});
            } else {
                kVar = jVarA.f25279a;
                if (kVar == null) {
                    kVar = jVarA.f25280b;
                }
            }
            if (kVar != null) {
                map.put("channel_status", str);
                kVar.a(map);
            }
        }
    }

    public final void c(g.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1660986493")) {
            iSurgeon.surgeon$dispatch("-1660986493", new Object[]{this, aVar});
        } else {
            this.f25279a = aVar;
        }
    }
}
