package tc;

import android.content.Context;
import anet.channel.SessionCenter;
import anet.channel.k;
import anet.channel.strategy.n;
import anet.channel.util.ALog;
import com.alibaba.aliexpress.gundam.init.GdmNetConfig;
import com.alibaba.aliexpress.gundam.ocean.GdmDnsDispatcher;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.utils.l;
import com.aliexpress.service.utils.t;
import r3.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0196a f16107a = new C0196a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String[] f16108b = {"amdc.aliexpress.com", "pre-amdc.aliexpress.com", "daily-amdc.aliexpress.com"};

    /* JADX INFO: renamed from: tc.a$a, reason: collision with other inner class name */
    public class C0196a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final void a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1659283899")) {
                iSurgeon.surgeon$dispatch("1659283899", new Object[]{this});
            } else {
                l.a("AmdcStrategyConfig", " accs ip onConfigChanged", new Object[0]);
                a.a();
            }
        }
    }

    public static void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1251791790")) {
            iSurgeon.surgeon$dispatch("1251791790", new Object[0]);
            return;
        }
        k kVar = SessionCenter.getInstance().get("https://api.aliexpress.com", 2000L);
        if (kVar != null) {
            kVar.close(true);
        }
    }

    public static void b(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "842428622")) {
            iSurgeon.surgeon$dispatch("842428622", new Object[]{context});
            return;
        }
        if (GdmNetConfig.e().l()) {
            ALog.setUseTlog(false);
        }
        c.e(f16108b);
        if (!t.a) {
            n.a().initialize(context);
        }
        GdmDnsDispatcher.c().g();
    }
}
