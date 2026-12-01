package rg;

import aj1.j;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.aliexpresshd.data.model.AgooPushMessage;
import com.alibaba.aliexpresshd.data.model.AgooPushMessageBodyExts;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.mtl.appmonitor.AppMonitor;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import eu0.i;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static void a(AgooPushMessage agooPushMessage, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-483112617")) {
            iSurgeon.surgeon$dispatch("-483112617", new Object[]{agooPushMessage, str});
        } else {
            h(agooPushMessage, "app_foreground", str);
        }
    }

    public static void b(AgooPushMessage agooPushMessage, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1675121443")) {
            iSurgeon.surgeon$dispatch("1675121443", new Object[]{agooPushMessage, str});
        } else {
            h(agooPushMessage, "app_switch_close", str);
        }
    }

    public static void c(AgooPushMessage agooPushMessage, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-51379201")) {
            iSurgeon.surgeon$dispatch("-51379201", new Object[]{agooPushMessage, str});
        } else {
            h(agooPushMessage, "agoo_click_intent_null", str);
        }
    }

    public static void d(AgooPushMessage agooPushMessage, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-365526034")) {
            iSurgeon.surgeon$dispatch("-365526034", new Object[]{agooPushMessage, str});
        } else {
            h(agooPushMessage, "agoo_delete_intent_null", str);
        }
    }

    public static void e(AgooPushMessage agooPushMessage, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1405667687")) {
            iSurgeon.surgeon$dispatch("-1405667687", new Object[]{agooPushMessage, str});
        } else {
            h(agooPushMessage, "device_landscape", str);
        }
    }

    public static void f(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1662967113")) {
            iSurgeon.surgeon$dispatch("-1662967113", new Object[]{str});
        } else {
            h(null, "display_count_limit", str);
        }
    }

    public static void g(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2006119801")) {
            iSurgeon.surgeon$dispatch("-2006119801", new Object[]{str});
        } else {
            h(null, "no_permission", str);
        }
    }

    public static void h(@Nullable AgooPushMessage agooPushMessage, @NonNull String str, @NonNull String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-986654934")) {
            iSurgeon.surgeon$dispatch("-986654934", new Object[]{agooPushMessage, str, str2});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-2121996620")) {
            iSurgeon2.surgeon$dispatch("-2121996620", new Object[]{agooPushMessage, str, str2, null});
            return;
        }
        try {
            Map mapP = agooPushMessage != null ? p(agooPushMessage) : new HashMap();
            mapP.put("recall_scene", str2);
            String messageId = agooPushMessage != null ? agooPushMessage.getMessageId() : CodeInputView.EMPTY_TEXT;
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-335231892")) {
                iSurgeon3.surgeon$dispatch("-335231892", new Object[]{messageId, str, mapP, null});
                return;
            }
            mapP.put("is_recall_message", "1");
            wf.b.i(mapP);
            j.e(str, mapP);
            AppMonitor.Counter.commit("PushFlowReporter", str, messageId, 0.0d);
        } catch (Throwable th2) {
            th2.printStackTrace();
            a.a("report_error", th2);
        }
    }

    public static void i(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1256229067")) {
            iSurgeon.surgeon$dispatch("-1256229067", new Object[]{str});
        } else {
            h(null, "switch_close", str);
        }
    }

    public static void j(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1269760033")) {
            iSurgeon.surgeon$dispatch("1269760033", new Object[]{str});
        } else {
            h(null, "switch_all_close", str);
        }
    }

    public static void k(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-637176900")) {
            iSurgeon.surgeon$dispatch("-637176900", new Object[]{str});
        } else {
            h(null, "time_interval_limit", str);
        }
    }

    public static void l(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "70924557")) {
            iSurgeon.surgeon$dispatch("70924557", new Object[]{str});
        } else {
            h(null, "trigger", str);
        }
    }

    public static void m(AgooPushMessage agooPushMessage, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1928484321")) {
            iSurgeon.surgeon$dispatch("-1928484321", new Object[]{agooPushMessage, str});
        } else {
            h(agooPushMessage, "xfw_click", str);
        }
    }

    public static void n(AgooPushMessage agooPushMessage, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2040266810")) {
            iSurgeon.surgeon$dispatch("2040266810", new Object[]{agooPushMessage, str});
        } else {
            h(agooPushMessage, "xfw_show", str);
        }
    }

    public static void o(AgooPushMessage agooPushMessage, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1576581558")) {
            iSurgeon.surgeon$dispatch("-1576581558", new Object[]{agooPushMessage, str});
        } else {
            h(agooPushMessage, "xfw_swipe", str);
        }
    }

    @NonNull
    public static Map<String, String> p(@NonNull AgooPushMessage agooPushMessage) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1926773703")) {
            return (Map) iSurgeon.surgeon$dispatch("-1926773703", new Object[]{agooPushMessage});
        }
        HashMap map = new HashMap();
        map.put("agooMessageId", agooPushMessage.getMessageId());
        if (agooPushMessage.getBody() == null || agooPushMessage.getBody().getExts() == null) {
            map.put("messageId", CodeInputView.EMPTY_TEXT);
            return map;
        }
        try {
            AgooPushMessageBodyExts exts = agooPushMessage.getBody().getExts();
            if (exts != null) {
                for (String str : exts.keySet()) {
                    map.put(str, exts.getString(str));
                }
            }
        } catch (Exception e10) {
            i.a("PushFlowReporter_transformMessageToMap", e10);
            e10.printStackTrace();
        }
        map.put("messageId", agooPushMessage.getBody().getExts().getMessageId());
        return map;
    }
}
