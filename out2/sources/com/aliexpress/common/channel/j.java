package com.aliexpress.common.channel;

import com.alibaba.snsauth.user.bean.internal.SnsAuthErrorInfo;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;
import java.util.Random;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class j {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static j c;
    public g.a a;
    public final a b = new a();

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
        if (c == null) {
            synchronized (j.class) {
                try {
                    if (c == null) {
                        c = new j();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return c;
    }

    public static void b(String str, Map<String, String> map) {
        k kVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1938941326")) {
            iSurgeon.surgeon$dispatch("-1938941326", new Object[]{str, map});
            return;
        }
        if (new Random().nextInt(SnsAuthErrorInfo.Huawei.GET_AUTH_FAILED) == 0) {
            j jVarA = a();
            jVarA.getClass();
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1810974585")) {
                kVar = (k) iSurgeon2.surgeon$dispatch("1810974585", new Object[]{jVarA});
            } else {
                kVar = jVarA.a;
                if (kVar == null) {
                    kVar = jVarA.b;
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
            this.a = aVar;
        }
    }
}
