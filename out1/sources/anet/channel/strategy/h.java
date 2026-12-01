package anet.channel.strategy;

import android.text.TextUtils;
import anet.channel.util.ALog;
import com.alibaba.global.verifysdk.VerifyEntryActivity;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.net.InetAddress;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class h implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f4032a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f4033b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ j f4034c;

    public h(j jVar, String str, Object obj) {
        this.f4034c = jVar;
        this.f4032a = str;
        this.f4033b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "63669319")) {
            iSurgeon.surgeon$dispatch("63669319", new Object[]{this});
            return;
        }
        try {
            try {
                String strD = this.f4032a;
                if (strD.contains("/")) {
                    String str = this.f4032a;
                    String strSubstring = str.substring(0, str.indexOf("/"));
                    ALog.f("awcn.LocalDnsStrategyTable", "local dns host path replace", null, "oldHost", str, "realHost", strSubstring);
                    strD = strSubstring;
                }
                if (!TextUtils.isEmpty(s.c().d(this.f4032a))) {
                    strD = s.c().d(this.f4032a);
                    ALog.f("awcn.LocalDnsStrategyTable", "use MappingHost", null, "oldHost", this.f4032a, "realHost", strD);
                }
                if (u3.j.f() == 3) {
                    boolean z10 = false;
                    boolean z11 = false;
                    for (InetAddress inetAddress : InetAddress.getAllByName(strD)) {
                        String hostAddress = inetAddress.getHostAddress();
                        if (!z10 && s3.b.d(hostAddress)) {
                            j.a(this.f4034c, this.f4032a, hostAddress);
                            z10 = true;
                        } else if (!z11 && s3.b.c(hostAddress)) {
                            j.a(this.f4034c, this.f4032a, hostAddress);
                            z11 = true;
                        }
                        if (z11 && z10) {
                            break;
                        }
                    }
                } else {
                    j.a(this.f4034c, this.f4032a, InetAddress.getByName(strD).getHostAddress());
                }
                String str2 = this.f4032a;
                ALog.c("awcn.LocalDnsStrategyTable", "resolve ip by local dns", null, "host", str2, VerifyEntryActivity.SCENE_LIST, this.f4034c.f4035a.get(str2));
                synchronized (this.f4034c.f4037c) {
                    this.f4034c.f4037c.remove(this.f4032a);
                }
                synchronized (this.f4033b) {
                    this.f4033b.notifyAll();
                }
            } catch (Exception unused) {
                ALog.e("awcn.LocalDnsStrategyTable", "resolve ip by local dns failed", null, "host", this.f4032a);
                String str3 = this.f4032a;
                ALog.c("awcn.LocalDnsStrategyTable", "resolve ip by local dns", null, "host", str3, VerifyEntryActivity.SCENE_LIST, this.f4034c.f4035a.get(str3));
                synchronized (this.f4034c.f4037c) {
                    this.f4034c.f4037c.remove(this.f4032a);
                    synchronized (this.f4033b) {
                        this.f4033b.notifyAll();
                    }
                }
            }
        } catch (Throwable th2) {
            String str4 = this.f4032a;
            ALog.c("awcn.LocalDnsStrategyTable", "resolve ip by local dns", null, "host", str4, VerifyEntryActivity.SCENE_LIST, this.f4034c.f4035a.get(str4));
            synchronized (this.f4034c.f4037c) {
                this.f4034c.f4037c.remove(this.f4032a);
                synchronized (this.f4033b) {
                    this.f4033b.notifyAll();
                    throw th2;
                }
            }
        }
    }
}
