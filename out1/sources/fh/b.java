package fh;

import android.text.TextUtils;
import c1.d;
import com.alibaba.analytics.core.config.o;
import com.alibaba.analytics.core.model.Log;
import com.alibaba.analytics.core.model.LogField;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.taobao.tlog.adapter.AdapterForTLog;
import com.ut.device.UTDevice;
import java.util.Map;
import ph.e;
import ph.m;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static d f13357a;

    public static void a(String str, String str2) {
        if (str2 == null || f13357a == null) {
            return;
        }
        c1.c.b("d", str, str2);
        AdapterForTLog.logd(str, str2);
    }

    public static void b(String str, String str2) {
        if (str2 == null || f13357a == null) {
            return;
        }
        c1.c.b("e", str, str2);
        AdapterForTLog.loge(str, str2);
    }

    public static void c(String str, String str2) {
        if (str2 == null || f13357a == null) {
            return;
        }
        c1.c.b("i", str, str2);
        AdapterForTLog.logi(str, str2);
    }

    public static void d(Map map) {
        boolean z10;
        int iE;
        e.d();
        if (map != null) {
            LogField logField = LogField.EVENTID;
            String str = (String) map.get(logField.toString());
            if (!map.containsKey("_priority") && ("2201".equalsIgnoreCase(str) || "2202".equalsIgnoreCase(str))) {
                map.put("_priority", "4");
            }
            String str2 = Log.DEFAULT_PRIORITY;
            if (map.containsKey("_priority")) {
                str2 = (String) map.remove("_priority");
            }
            String str3 = com.alibaba.analytics.core.logbuilder.c.b().f8961a.get(str);
            if (!TextUtils.isEmpty(str3)) {
                str2 = str3;
            }
            if (map.containsKey("_sls")) {
                map.remove("_sls");
                z10 = true;
            } else {
                z10 = false;
            }
            o oVarD = o.d();
            oVarD.getClass();
            if (o.f()) {
                iE = 0;
            } else {
                c cVar = c.E;
                if (!cVar.d()) {
                    if (oVarD.f8932d != -1) {
                        e.f(CodeInputView.EMPTY_TEXT, "hashcode", Integer.valueOf(oVarD.f8932d), "sample", Integer.valueOf(oVarD.f8931c));
                        if (oVarD.f8932d % 10000 < oVarD.f8931c) {
                        }
                    } else {
                        String utdid = UTDevice.getUtdid(cVar.f13359b);
                        if (utdid != null && !utdid.equals("ffffffffffffffffffffffff")) {
                            oVarD.f8932d = Math.abs(m.c(utdid));
                            e.f(CodeInputView.EMPTY_TEXT, "hashcode", Integer.valueOf(oVarD.f8932d), "sample", Integer.valueOf(oVarD.f8931c));
                            if (oVarD.f8932d % 10000 < oVarD.f8931c) {
                            }
                        }
                    }
                    iE = 0;
                }
                o oVarD2 = o.d();
                synchronized (oVarD2) {
                    try {
                        String str4 = CodeInputView.EMPTY_TEXT;
                        if (map.containsKey(logField.toString())) {
                            str4 = (String) map.get(logField.toString());
                        }
                        LogField logField2 = LogField.PAGE;
                        String str5 = map.containsKey(logField2.toString()) ? (String) map.get(logField2.toString()) : null;
                        LogField logField3 = LogField.ARG1;
                        String str6 = map.containsKey(logField3.toString()) ? (String) map.get(logField3.toString()) : null;
                        LogField logField4 = LogField.ARG2;
                        iE = oVarD2.e(str4, str5, str6, map.containsKey(logField4.toString()) ? (String) map.get(logField4.toString()) : null);
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            Log log = new Log(str2, null, str, map);
            if (iE > 0) {
                e.f(CodeInputView.EMPTY_TEXT, "topicId", Integer.valueOf(iE));
                log.setTopicId(iE);
                com.alibaba.analytics.core.sync.a.d().c(log);
            }
            if (!z10) {
                nh.b.f14890f.b(log);
                return;
            }
            nh.b bVar = nh.b.f14890f;
            bVar.b(log);
            bVar.d();
        }
    }
}
