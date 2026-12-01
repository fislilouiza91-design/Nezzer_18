package zg0;

import android.util.Pair;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.utils.l;
import com.aliexpress.service.utils.x;
import com.taobao.orange.OConfigListener;
import com.taobao.orange.OrangeConfig;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f75356a = new a();

    /* JADX INFO: renamed from: zg0.a$a, reason: collision with other inner class name */
    public class C1124a implements OConfigListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f75357a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f75358b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ d f75359c;

        public C1124a(String str, String str2, d dVar) {
            this.f75357a = str;
            this.f75358b = str2;
            this.f75359c = dVar;
        }

        @Override // com.taobao.orange.OConfigListener
        public final void onConfigUpdate(String str, Map<String, String> map) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1479789594")) {
                iSurgeon.surgeon$dispatch("-1479789594", new Object[]{this, str, map});
                return;
            }
            String str2 = this.f75357a;
            if (x.a(str2, str)) {
                this.f75359c.onConfigUpdate(OrangeConfig.getInstance().getConfigs(str2).get(this.f75358b));
            }
        }
    }

    public class b implements OConfigListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f75360a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ zg0.c f75361b;

        public b(String str, zg0.c cVar) {
            this.f75360a = str;
            this.f75361b = cVar;
        }

        @Override // com.taobao.orange.OConfigListener
        public final void onConfigUpdate(String str, Map<String, String> map) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1035888920")) {
                iSurgeon.surgeon$dispatch("-1035888920", new Object[]{this, str, map});
                return;
            }
            l.e("Config.ConfigManagerHelper", "onConfigUpdate " + str + " args " + map, new Object[0]);
            String str2 = this.f75360a;
            if (x.a(str2, str)) {
                this.f75361b.onConfigUpdate(str, OrangeConfig.getInstance().getConfigs(str2));
            }
        }
    }

    public class c implements OConfigListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f75362a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ d f75363b;

        public c(String str, d dVar) {
            this.f75362a = str;
            this.f75363b = dVar;
        }

        @Override // com.taobao.orange.OConfigListener
        public final void onConfigUpdate(String str, Map<String, String> map) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-591988246")) {
                iSurgeon.surgeon$dispatch("-591988246", new Object[]{this, str, map});
                return;
            }
            l.e("Config.ConfigManagerHelper", "onConfigUpdate " + str + " args " + map, new Object[0]);
            String str2 = this.f75362a;
            if (x.a(str2, str)) {
                this.f75363b.onConfigUpdate(OrangeConfig.getInstance().getCustomConfig(str2, null));
            }
        }
    }

    public static String a(String str, String str2, d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1372116502")) {
            return (String) iSurgeon.surgeon$dispatch("1372116502", new Object[]{str, str2, dVar});
        }
        Map<String, String> configs = OrangeConfig.getInstance().getConfigs(str);
        OrangeConfig.getInstance().registerListener(new String[]{str}, new C1124a(str, str2, dVar), false);
        if (configs != null) {
            return configs.get(str2);
        }
        return null;
    }

    public static Map<String, String> b(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1474937070") ? (Map) iSurgeon.surgeon$dispatch("-1474937070", new Object[]{str}) : OrangeConfig.getInstance().getConfigs(str);
    }

    public static Map<String, String> c(String str, zg0.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1906129259")) {
            return (Map) iSurgeon.surgeon$dispatch("1906129259", new Object[]{str, cVar});
        }
        Map<String, String> configs = OrangeConfig.getInstance().getConfigs(str);
        OrangeConfig.getInstance().registerListener(new String[]{str}, new b(str, cVar), false);
        return configs;
    }

    public static Pair d(String str, zg0.c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "419244258")) {
            return (Pair) iSurgeon.surgeon$dispatch("419244258", new Object[]{str, cVar, Boolean.TRUE});
        }
        Map<String, String> configs = OrangeConfig.getInstance().getConfigs(str);
        zg0.b bVar = new zg0.b(str, cVar);
        OrangeConfig.getInstance().registerListener(new String[]{str}, bVar, true);
        return new Pair(configs, bVar);
    }

    public static String e(String str, d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1794519313")) {
            return (String) iSurgeon.surgeon$dispatch("-1794519313", new Object[]{str, dVar});
        }
        String customConfig = OrangeConfig.getInstance().getCustomConfig(str, null);
        OrangeConfig.getInstance().registerListener(new String[]{str}, new c(str, dVar), false);
        return customConfig;
    }

    public static a f() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1088439892") ? (a) iSurgeon.surgeon$dispatch("-1088439892", new Object[0]) : f75356a;
    }

    public final void g(String[] strArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1260799235")) {
            iSurgeon.surgeon$dispatch("1260799235", new Object[]{this, strArr});
        } else {
            OrangeConfig.getInstance().unregisterListener(strArr);
        }
    }

    public final void h(String[] strArr, OConfigListener oConfigListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1873596953")) {
            iSurgeon.surgeon$dispatch("-1873596953", new Object[]{this, strArr, oConfigListener});
        } else if (oConfigListener != null) {
            OrangeConfig.getInstance().unregisterListener(strArr, oConfigListener);
        }
    }
}
