package mn1;

import android.app.Application;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.ahe.android.hybridengine.x0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.AEApp;
import com.aliexpress.service.app.BaseApplication;
import com.aliexpress.service.utils.u;
import com.lazada.msg.ui.component.messageflow.message.ahe.AHEMsgCardConfig;
import com.lazada.msg.ui.component.messageflow.message.ahe.MsgCardTemplateData;
import com.lazada.msg.ui.component.messageflow.message.ahe.NullFilterConcurrentHashMap;
import com.lazada.msg.ui.util.r0;
import com.taobao.message.kit.core.Coordinator;
import com.taobao.message.kit.util.Env;
import com.taobao.message.kit.util.MessageLog;
import com.taobao.message.kit.util.SharedPreferencesUtil;
import com.taobao.orange.OConfigListener;
import com.taobao.orange.OrangeConfig;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final NullFilterConcurrentHashMap a = new NullFilterConcurrentHashMap();
    public final NullFilterConcurrentHashMap b = new NullFilterConcurrentHashMap();
    public final NullFilterConcurrentHashMap c = new NullFilterConcurrentHashMap();
    public final h d = new h();
    public final com.lazada.msg.ui.util.b e;
    public final Handler f;
    public final AtomicBoolean g;
    public final AtomicBoolean h;
    public volatile boolean i;
    public volatile boolean j;
    public x0 k;
    public final RunnableC0100a l;
    public final e m;

    /* JADX INFO: renamed from: mn1.a$a, reason: collision with other inner class name */
    public class RunnableC0100a implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public RunnableC0100a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-343478854")) {
                iSurgeon.surgeon$dispatch("-343478854", new Object[]{this});
            } else {
                a.this.k = null;
            }
        }
    }

    public class b implements BaseApplication.c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public b() {
        }

        public final void onApplicationEnterBackground(Application application) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1630938896")) {
                iSurgeon.surgeon$dispatch("-1630938896", new Object[]{this, application});
            } else {
                a.this.i = false;
            }
        }

        public final void onApplicationEnterForeground(Application application) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1646154875")) {
                iSurgeon.surgeon$dispatch("-1646154875", new Object[]{this, application});
            } else {
                a.this.i = true;
                a.b(a.this);
            }
        }
    }

    public class c implements OConfigListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public c() {
        }

        public final void onConfigUpdate(String str, Map<String, String> map) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "632696962")) {
                iSurgeon.surgeon$dispatch("632696962", new Object[]{this, str, map});
            } else if (TextUtils.equals(str, "ae_android_im_ahe_template_preload_config")) {
                a.this.j = false;
                a.b(a.this);
            }
        }
    }

    public static class d {
        public static final a a = new a();
    }

    public class e implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public boolean a = false;
        public HashMap b = null;

        public e() {
        }

        public final void a(HashMap map) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1271835471")) {
                iSurgeon.surgeon$dispatch("-1271835471", new Object[]{this, map});
                return;
            }
            if (this.a) {
                return;
            }
            if (map != null) {
                if (this.b == null) {
                    this.b = new HashMap();
                }
                this.b.putAll(map);
                return;
            }
            this.a = true;
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1715832704")) {
                iSurgeon2.surgeon$dispatch("-1715832704", new Object[]{this});
                return;
            }
            HashMap map2 = this.b;
            if (map2 != null) {
                map2.clear();
                this.b = null;
            }
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "129761848")) {
                iSurgeon.surgeon$dispatch("129761848", new Object[]{this});
                return;
            }
            a.this.k(this.b);
            this.a = false;
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1715832704")) {
                iSurgeon2.surgeon$dispatch("-1715832704", new Object[]{this});
                return;
            }
            HashMap map = this.b;
            if (map != null) {
                map.clear();
                this.b = null;
            }
        }
    }

    public class f implements com.lazada.msg.ui.util.b.InterfaceC0047b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final Map<String, MsgCardTemplateData> a;
        public final String b;
        public final g c;

        public f(String str, Map map, mn1.d dVar) {
            this.a = map;
            this.b = str;
            this.c = dVar;
        }

        @Override // com.lazada.msg.ui.util.b.InterfaceC0047b
        public final void a(@NonNull com.lazada.msg.ui.util.b.a aVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1836267193")) {
                iSurgeon.surgeon$dispatch("-1836267193", new Object[]{this, aVar});
                return;
            }
            Map<String, MsgCardTemplateData> map = this.a;
            if (map == null || map.isEmpty()) {
                MessageLog.e("AHEMsgCardTemplateManager", "handleNetResultGet result is empty");
                aVar.b();
            } else {
                a aVar2 = a.this;
                Coordinator.doBackGroundSerialTask(new mn1.g(this, aVar2.d, aVar2.f, aVar2.b, this.a, this.b, aVar));
            }
        }
    }

    public interface g {
        void a(Exception exc);

        void b();

        void c(HashMap map);
    }

    public a() {
        com.lazada.msg.ui.util.b bVar = new com.lazada.msg.ui.util.b();
        bVar.a = new LinkedList();
        bVar.b = false;
        this.e = bVar;
        this.f = new Handler(Looper.getMainLooper());
        this.h = new AtomicBoolean(true);
        this.i = false;
        this.j = false;
        this.k = null;
        this.l = new RunnableC0100a();
        this.m = new e();
        this.g = new AtomicBoolean(false);
    }

    public static boolean a(a aVar) {
        aVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-555861244")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-555861244", new Object[]{aVar})).booleanValue();
        }
        String customeSharedPreference = SharedPreferencesUtil.getCustomeSharedPreference("ahe_template_build_version");
        if (TextUtils.isEmpty(customeSharedPreference)) {
            SharedPreferencesUtil.addCustomeSharedPreferenceByCommit("ahe_template_build_version", String.valueOf(7));
            return true;
        }
        try {
            if (7 <= Integer.parseInt(customeSharedPreference)) {
                return false;
            }
            SharedPreferencesUtil.addCustomeSharedPreferenceByCommit("ahe_template_build_version", String.valueOf(7));
            return true;
        } catch (NumberFormatException unused) {
            SharedPreferencesUtil.addCustomeSharedPreferenceByCommit("ahe_template_build_version", String.valueOf(7));
            return true;
        }
    }

    public static void b(a aVar) {
        aVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-759492797")) {
            iSurgeon.surgeon$dispatch("-759492797", new Object[]{aVar});
        } else {
            if (aVar.j || !aVar.i) {
                return;
            }
            Coordinator.doBackGroundSerialTask(new mn1.b(aVar, OrangeConfig.getInstance().getCustomConfig("ae_android_im_ahe_template_preload_config", "")));
            aVar.j = true;
        }
    }

    public static void c(a aVar, String str) {
        aVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "386316639")) {
            iSurgeon.surgeon$dispatch("386316639", new Object[]{aVar, str});
            return;
        }
        if (TextUtils.isEmpty(str)) {
            aVar.e();
            return;
        }
        AHEMsgCardConfig aHEMsgCardConfigD = h.d(str);
        if (aHEMsgCardConfigD == null) {
            aVar.e();
            return;
        }
        AHEMsgCardConfig aHEMsgCardConfigA = aVar.d.a();
        if (aHEMsgCardConfigA == null) {
            MessageLog.d("AHEMsgCardTemplateManager", "Orange Config change version: null => " + aHEMsgCardConfigD.version);
        } else {
            if (aHEMsgCardConfigA.version >= aHEMsgCardConfigD.version) {
                MessageLog.d("AHEMsgCardTemplateManager", "Orange Config version not change local: " + aHEMsgCardConfigA.version + " >= remote: " + aHEMsgCardConfigD.version);
                aVar.e();
                return;
            }
            MessageLog.d("AHEMsgCardTemplateManager", "Orange Config change version: " + aHEMsgCardConfigA.version + " => " + aHEMsgCardConfigD.version);
        }
        if (aHEMsgCardConfigD.list.isEmpty()) {
            aVar.e();
            return;
        }
        Map<String, MsgCardTemplateData> map = aHEMsgCardConfigD.list;
        mn1.d dVar = new mn1.d(aVar);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "2103968509")) {
            iSurgeon2.surgeon$dispatch("2103968509", new Object[]{aVar, str, map, dVar});
        } else {
            aVar.f.post(new mn1.c(aVar, str, map, dVar));
        }
    }

    public static a g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-234142717") ? (a) iSurgeon.surgeon$dispatch("-234142717", new Object[0]) : d.a;
    }

    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1060230386")) {
            iSurgeon.surgeon$dispatch("1060230386", new Object[]{this});
        } else if (com.lazada.msg.ui.component.messageflow.message.ahe.b.a()) {
            j(null);
        }
    }

    public final void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1858524122")) {
            iSurgeon.surgeon$dispatch("1858524122", new Object[]{this});
        } else {
            f(null);
        }
    }

    public final void f(@Nullable HashMap map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1608206281")) {
            iSurgeon.surgeon$dispatch("1608206281", new Object[]{this, map});
        } else {
            com.lazada.msg.ui.component.messageflow.message.ahe.b.c(this.f, new mn1.e(this, map));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    public final MsgCardTemplateData h(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2097868448")) {
            return (MsgCardTemplateData) iSurgeon.surgeon$dispatch("-2097868448", new Object[]{this, str});
        }
        if (!this.g.get()) {
            MessageLog.e("AHEMsgCardTemplateManager", "getTemplateDataInfo not init yet, msgCardType:" + str + ", force init");
            i();
        }
        NullFilterConcurrentHashMap nullFilterConcurrentHashMap = this.c;
        if (nullFilterConcurrentHashMap.isEmpty()) {
            MessageLog.e("AHEMsgCardTemplateManager", "[RED ALERT] getTemplateDataInfo mAllTemplateMap is empty");
            HashMap map = new HashMap();
            map.put("card_type", str);
            map.put("cache_type", "all");
            r0.b("im_msg_dx_card_mgr_empty", map);
        }
        return (MsgCardTemplateData) nullFilterConcurrentHashMap.get(str);
    }

    public final synchronized void i() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1490471134")) {
            iSurgeon.surgeon$dispatch("-1490471134", new Object[]{this});
            return;
        }
        if (!this.g.compareAndSet(false, true)) {
            MessageLog.e("AHEMsgCardTemplateManager", "already init, return");
            return;
        }
        MessageLog.e("AHEMsgCardTemplateManager", "start to init");
        this.c.clear();
        this.a.clear();
        this.a.putAll(j.a());
        this.c.putAll(this.a);
        this.b.clear();
        Map<String, MsgCardTemplateData> mapC = this.d.c();
        if (mapC != null) {
            this.b.putAll(mapC);
            this.c.putAll(mapC);
        }
        AEApp application = Env.getApplication();
        if (application == null) {
            application = com.aidc.immortal.a.a;
        }
        if (application == null || u.a(application)) {
            if (application instanceof BaseApplication) {
                BaseApplication baseApplication = (BaseApplication) application;
                this.i = baseApplication.isApplicationForground();
                baseApplication.registerApplicationCallbacks(new b());
            } else {
                this.i = true;
            }
            OrangeConfig.getInstance().registerListener(new String[]{"ae_android_im_ahe_template_preload_config"}, new c(), false);
            OrangeConfig.getInstance().getCustomConfig("ae_android_im_ahe_template_preload_config", "");
        }
        MessageLog.e("AHEMsgCardTemplateManager", "end to init");
    }

    public final void j(@Nullable HashMap map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1633493185")) {
            iSurgeon.surgeon$dispatch("1633493185", new Object[]{this, map});
            return;
        }
        if (!this.g.get()) {
            i();
        }
        Handler handler = this.f;
        e eVar = this.m;
        handler.removeCallbacks(eVar);
        eVar.a(map);
        handler.post(eVar);
    }

    public final void k(@Nullable HashMap map) {
        x0 x0Var;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "380622465")) {
            iSurgeon.surgeon$dispatch("380622465", new Object[]{this, map});
            return;
        }
        MessageLog.d("AHEMsgCardTemplateManager", "handle preDownload templates");
        HashMap map2 = new HashMap();
        if (map == null) {
            map2.putAll(this.a);
            map2.putAll(this.b);
        } else {
            map2.putAll(map);
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1547806206")) {
            iSurgeon2.surgeon$dispatch("1547806206", new Object[]{this, map2});
            return;
        }
        Handler handler = this.f;
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "87176845")) {
            x0Var = (x0) iSurgeon3.surgeon$dispatch("87176845", new Object[]{this});
        } else if (this.k != null) {
            l();
            x0Var = this.k;
        } else {
            x0Var = new x0(com.lazada.msg.ui.component.translationpanel.i.a("AE_IM", true));
            x0Var.o(new mn1.f());
            this.k = x0Var;
            l();
        }
        Coordinator.doBackGroundSerialTask(new k(handler, x0Var, map2));
    }

    public final void l() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "99568310")) {
            iSurgeon.surgeon$dispatch("99568310", new Object[]{this});
            return;
        }
        Handler handler = this.f;
        RunnableC0100a runnableC0100a = this.l;
        handler.removeCallbacks(runnableC0100a);
        handler.postDelayed(runnableC0100a, 30000L);
    }
}
