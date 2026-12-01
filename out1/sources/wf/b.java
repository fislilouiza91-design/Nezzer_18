package wf;

import android.text.TextUtils;
import com.alibaba.aliexpress.android.search.core.pop.feedback.g;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaisku.ui.f2;
import com.aliexpress.common.util.TimeTracer;
import com.aliexpress.service.utils.u;
import com.facebook.internal.f0;
import eu0.i;
import java.util.HashSet;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import ng1.m;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f16798a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C0222b f16799b = new C0222b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f16800c = new a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final HashSet f16801d;

    public static class a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public final String a(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1110359549")) {
                return (String) iSurgeon.surgeon$dispatch("-1110359549", new Object[]{this, str});
            }
            String strC = b.c(str);
            ISurgeon iSurgeon2 = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon2, "-678530397") ? (String) iSurgeon2.surgeon$dispatch("-678530397", new Object[]{strC, CodeInputView.EMPTY_TEXT}) : xf.b.e(strC, CodeInputView.EMPTY_TEXT);
        }

        public final void b(String str, String str2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "14261678")) {
                iSurgeon.surgeon$dispatch("14261678", new Object[]{this, str, str2});
                return;
            }
            String strC = b.c(str);
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-392340255")) {
                iSurgeon2.surgeon$dispatch("-392340255", new Object[]{strC, str2});
                return;
            }
            if (TextUtils.isEmpty(str2)) {
                str2 = CodeInputView.EMPTY_TEXT;
            }
            xf.b.i(strC, str2);
        }
    }

    /* JADX INFO: renamed from: wf.b$b, reason: collision with other inner class name */
    public static class C0222b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ConcurrentHashMap f16802a = new ConcurrentHashMap(30);

        public final String a(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1931619244")) {
                return (String) iSurgeon.surgeon$dispatch("-1931619244", new Object[]{this, str});
            }
            String strC = b.c(str);
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "163812422")) {
                return (String) iSurgeon2.surgeon$dispatch("163812422", new Object[]{this, strC});
            }
            String str2 = (String) this.f16802a.get(strC);
            return TextUtils.isEmpty(str2) ? CodeInputView.EMPTY_TEXT : str2;
        }

        public final void b(String str, String str2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "325014909")) {
                iSurgeon.surgeon$dispatch("325014909", new Object[]{this, str, str2});
                return;
            }
            String strC = b.c(str);
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-536802037")) {
                iSurgeon2.surgeon$dispatch("-536802037", new Object[]{this, strC, str2});
            } else {
                if (TextUtils.isEmpty(str2)) {
                    return;
                }
                this.f16802a.put(strC, str2);
            }
        }
    }

    static {
        HashSet hashSet = new HashSet();
        f16801d = hashSet;
        s6.a.b(hashSet, "push_safe_switch", "xfw_switch_on", "all_scenes_switch", "device_unlock_enable");
        s6.a.b(hashSet, "xfw_show_interval", "xfw_daily_display_count", "device_unlock_permission", "device_unlock_check_app_setting");
    }

    public static void a(String str, Map map) {
        sf.a.a("push_flow_PushConfig", "global push manager onConfigUpdate, namespace = " + str + ", map = " + map);
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1576427651")) {
            iSurgeon.surgeon$dispatch("1576427651", new Object[]{map});
        } else {
            if (map == null) {
                return;
            }
            uf.a.a(new g(map, 7));
        }
    }

    public static void b() {
        if (u.a(com.aidc.immortal.a.f6247a)) {
            g();
            return;
        }
        if (kg.a.a()) {
            g();
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1759879383")) {
                iSurgeon.surgeon$dispatch("-1759879383", new Object[0]);
            } else {
                uf.a.b(new wf.a());
            }
        }
    }

    public static String c(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1903328478") ? (String) iSurgeon.surgeon$dispatch("1903328478", new Object[]{str}) : android.taobao.windvane.embed.a.c("push_global_push_config_", str);
    }

    public static Object d(Object obj, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-128023739")) {
            return iSurgeon.surgeon$dispatch("-128023739", new Object[]{str, obj});
        }
        try {
            if (obj instanceof String) {
                return str;
            }
            if (obj instanceof Boolean) {
                return Boolean.valueOf(str);
            }
            if (obj instanceof Integer) {
                return Integer.valueOf(str);
            }
            if (obj instanceof Long) {
                return Long.valueOf(str);
            }
            if (obj instanceof Float) {
                return Float.valueOf(str);
            }
            if (obj instanceof Double) {
                return Double.valueOf(str);
            }
            return obj;
        } catch (Throwable th2) {
            i.b("PushGlobalConfigManager_castTo", th2);
            th2.printStackTrace();
        }
    }

    public static Object e(Object obj, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1660933253")) {
            return iSurgeon.surgeon$dispatch("-1660933253", new Object[]{str, obj});
        }
        try {
            C0222b c0222b = f16799b;
            String strA = c0222b.a(str);
            if (!TextUtils.isEmpty(strA)) {
                return d(obj, strA);
            }
            TimeTracer.TimeRecord timeRecordA = TimeTracer.a("getPushLocalOrange");
            String strA2 = f16800c.a(str);
            TimeTracer.b(timeRecordA);
            sf.a.a("push_flow_PushConfig", "getPushConfigFromLocal: " + str + " = " + strA2 + " , cost " + timeRecordA.getTime());
            if (!TextUtils.isEmpty(strA2)) {
                c0222b.b(str, strA2);
                return d(obj, strA2);
            }
            return obj;
        } catch (Throwable th2) {
            i.b("PushGlobalConfigManager_getConfig", th2);
            th2.printStackTrace();
        }
    }

    public static void f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-725376647")) {
            iSurgeon.surgeon$dispatch("-725376647", new Object[0]);
            return;
        }
        if (u.a(com.aidc.immortal.a.f6247a)) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1582925724")) {
                iSurgeon2.surgeon$dispatch("1582925724", new Object[0]);
            } else if (!f16798a) {
                zg0.a.c("push_config", new m());
                f16798a = true;
            }
        }
        uf.a.a(new f0(3));
    }

    public static void g() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-223557507")) {
            iSurgeon.surgeon$dispatch("-223557507", new Object[0]);
            return;
        }
        for (String str : f16801d) {
            String strA = f16800c.a(str);
            f16799b.b(str, strA);
            sf.a.a("push_flow_PushConfig", "loadConfigToMemory: " + str + "=" + strA);
        }
    }

    public static void h(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2046222718")) {
            iSurgeon.surgeon$dispatch("2046222718", new Object[]{"push_safe_switch", str});
            return;
        }
        try {
            uf.a.a(new f2(str, 1));
        } catch (Throwable th2) {
            i.b("PushGlobalConfigManager_putConfig", th2);
            th2.printStackTrace();
        }
    }

    public static void i(Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1686280532")) {
            iSurgeon.surgeon$dispatch("1686280532", new Object[]{map});
        } else {
            map.putAll(f16799b.f16802a);
        }
    }
}
