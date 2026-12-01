package f;

import android.content.Context;
import android.content.SharedPreferences;
import com.alibaba.aliexpresshd.home.splash.pojo.SplashScreen;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import g.c;
import java.util.Iterator;
import java.util.Map;
import k.d;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f13236a;

    public a(Context context) {
        this.f13236a = context;
    }

    public static String b(Context context) {
        String str;
        try {
            synchronized (d.class) {
                str = d.f14263a;
            }
            if (!d.d.y(str)) {
                return str;
            }
            l.a aVarA = k.a.a(context);
            if (aVarA == null) {
                return CodeInputView.EMPTY_TEXT;
            }
            d.d(aVarA);
            String str2 = aVarA.f14476a;
            return d.d.A(str2) ? str2 : CodeInputView.EMPTY_TEXT;
        } catch (Throwable th2) {
            o.b.e("SEC_SDK-apdid", th2);
            return CodeInputView.EMPTY_TEXT;
        }
    }

    public static String c(Context context, String str) {
        String strA;
        try {
            String strA2 = d.a(str);
            if (!d.d.y(strA2)) {
                return strA2;
            }
            synchronized (k.b.class) {
                strA = p.a.a(context, "openapi_file_pri", "openApi" + str);
            }
            if (d.d.y(strA)) {
                return CodeInputView.EMPTY_TEXT;
            }
            d.c(str, strA);
            return strA;
        } catch (Throwable th2) {
            o.b.e("SEC_SDK-apdid", th2);
            return CodeInputView.EMPTY_TEXT;
        }
    }

    /* JADX WARN: Code duplicated, block: B:105:0x0256  */
    /* JADX WARN: Code duplicated, block: B:109:0x026f A[Catch: all -> 0x0283, TRY_LEAVE, TryCatch #2 {, blocks: (B:106:0x0259, B:107:0x0269, B:109:0x026f), top: B:143:0x0259 }] */
    /* JADX WARN: Code duplicated, block: B:141:0x01eb A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:145:0x01df A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:147:0x01fb A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:149:0x01b7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:154:0x0246 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:156:0x0239 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:67:0x01dc  */
    public final int a(String str, Map<String, String> map, j.b bVar) {
        int i10;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        Context context;
        Context context2;
        String strA;
        Context context3;
        Context context4;
        Map<String, ?> all;
        Iterator<String> it;
        String str7;
        int i11 = 4;
        if (bVar == null) {
            o.b.c("SEC_SDK-apdid", "rpc send data failed, response is null");
        } else {
            if (bVar.a() == 3) {
                o.b.c("SEC_SDK-apdid", "rpc send data failed, illegal appname or appkey");
                i10 = 1;
            } else {
                i10 = 4;
            }
            if (bVar.a() == 2) {
                o.b.c("SEC_SDK-apdid", "rpc send data failed, network failed");
            } else {
                i11 = i10;
            }
            if (bVar.a() == 1) {
                o.b.b("SEC_SDK-apdid", 1, "rpc send data success !!!", true);
                "1".equals(bVar.f14077f);
                d.d.h("timeInterval", bVar.f14079h);
                d.d.h("webrtcUrl", bVar.f14079h);
                d.d.h("apse_degrade", bVar.f14079h);
                p.a.b(this.f13236a, "vkeyid_settings", "log_switch", "1".equals(bVar.f14077f) ? "1" : SplashScreen.track.spmD);
                p.a.b(this.f13236a, "vkeyid_settings", "dynamic_key", bVar.f14078g);
                p.a.b(this.f13236a, "vkeyid_settings", "update_time_interval", d.d.h("timeInterval", bVar.f14079h));
                p.a.b(this.f13236a, "vkeyid_settings", "webrtc_url", d.d.h("webrtcUrl", bVar.f14079h));
                p.a.b(this.f13236a, "vkeyid_settings", "apse_degrade", d.d.h("apse_degrade", bVar.f14079h));
                Context context5 = this.f13236a;
                long jCurrentTimeMillis = System.currentTimeMillis();
                p.a.b(context5, "vkeyid_settings", "vkey_valid".concat(str), jCurrentTimeMillis + CodeInputView.EMPTY_TEXT);
                Context context6 = this.f13236a;
                Map<String, String> map2 = bVar.f14079h;
                if (map2 != null) {
                    if (map2.containsKey("timeInternal")) {
                        p.a.b(context6, "vkeyid_settings", "update_time_interval", map2.get("timeInternal"));
                    } else {
                        p.a.b(context6, "vkeyid_settings", "update_time_interval", CodeInputView.EMPTY_TEXT);
                    }
                    if (map2.containsKey("webrtcUrl")) {
                        p.a.b(context6, "vkeyid_settings", "webrtc_url", map2.get("webrtcUrl"));
                    } else {
                        p.a.b(context6, "vkeyid_settings", "webrtc_url", CodeInputView.EMPTY_TEXT);
                    }
                    if (map2.containsKey("agentUrl")) {
                        p.a.b(context6, "vkeyid_settings", "agent_switch", map2.get("agentUrl"));
                    } else {
                        p.a.b(context6, "vkeyid_settings", "agent_switch", CodeInputView.EMPTY_TEXT);
                    }
                    if (map2.containsKey("apse_degrade")) {
                        p.a.b(context6, "vkeyid_settings", "apse_degrade", map2.get("apse_degrade"));
                    } else {
                        p.a.b(context6, "vkeyid_settings", "apse_degrade", CodeInputView.EMPTY_TEXT);
                    }
                }
                d.f14264b = c.a(this.f13236a, map);
                d.c(str, bVar.f14075d);
                d.f14263a = bVar.f14074c;
                d.f14265c = bVar.f14076e;
                String strH = d.d.h("tid", map);
                if (d.d.A(strH)) {
                    synchronized (d.class) {
                        str7 = d.f14266d;
                    }
                    if (strH.equals(str7)) {
                        synchronized (d.class) {
                            String str8 = d.f14266d;
                        }
                        strH = str8;
                    } else {
                        d.f14266d = strH;
                    }
                } else {
                    synchronized (d.class) {
                        String str9 = d.f14266d;
                        strH = str9;
                    }
                    d.f14267e = strH;
                    d.b();
                    synchronized (d.class) {
                        str2 = d.f14263a;
                        str3 = d.f14264b;
                        str4 = d.f14265c;
                        str5 = d.f14266d;
                        str6 = d.f14267e;
                    }
                    context = this.f13236a;
                    synchronized (k.a.class) {
                        try {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("apdid", str2);
                            jSONObject.put("deviceInfoHash", str3);
                            jSONObject.put("timestamp", str4);
                            jSONObject.put("tid", str5);
                            jSONObject.put("utdid", str6);
                            p.a.b(context, "vkeyid_profiles_v4", "key_deviceid_v4", jSONObject.toString());
                        } catch (Exception e10) {
                            o.b.d("SEC_SDK-apdid", "V4 saveStorageModelV4 happed exception:", e10);
                        }
                    }
                    context2 = this.f13236a;
                    synchronized (k.a.class) {
                        k.a.a(context2);
                    }
                    strA = d.a(str);
                    context3 = this.f13236a;
                    synchronized (k.b.class) {
                        p.a.b(context3, "openapi_file_pri", "openApi".concat(str), strA);
                    }
                    context4 = this.f13236a;
                    synchronized (k.b.class) {
                        all = context4.getSharedPreferences("openapi_file_pri", 0).getAll();
                        it = all.keySet().iterator();
                        while (it.hasNext()) {
                            d.d.g(d.d.r(), (String) all.get(it.next()));
                        }
                    }
                    i11 = 0;
                }
                d.f14266d = strH;
                String strH2 = d.d.h("utdid", map);
                if (d.d.A(strH2)) {
                    synchronized (d.class) {
                        String str10 = d.f14267e;
                        if (strH2.equals(str10)) {
                            synchronized (d.class) {
                                strH2 = d.f14267e;
                            }
                        } else {
                            d.f14267e = strH2;
                        }
                    }
                } else {
                    synchronized (d.class) {
                        strH2 = d.f14267e;
                    }
                }
                d.f14267e = strH2;
                d.b();
                synchronized (d.class) {
                    str2 = d.f14263a;
                    str3 = d.f14264b;
                    str4 = d.f14265c;
                    str5 = d.f14266d;
                    str6 = d.f14267e;
                    context = this.f13236a;
                    synchronized (k.a.class) {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("apdid", str2);
                        jSONObject2.put("deviceInfoHash", str3);
                        jSONObject2.put("timestamp", str4);
                        jSONObject2.put("tid", str5);
                        jSONObject2.put("utdid", str6);
                        p.a.b(context, "vkeyid_profiles_v4", "key_deviceid_v4", jSONObject2.toString());
                        context2 = this.f13236a;
                        synchronized (k.a.class) {
                            k.a.a(context2);
                            strA = d.a(str);
                            context3 = this.f13236a;
                            synchronized (k.b.class) {
                                p.a.b(context3, "openapi_file_pri", "openApi".concat(str), strA);
                                context4 = this.f13236a;
                                synchronized (k.b.class) {
                                    all = context4.getSharedPreferences("openapi_file_pri", 0).getAll();
                                    it = all.keySet().iterator();
                                    while (it.hasNext()) {
                                        d.d.g(d.d.r(), (String) all.get(it.next()));
                                    }
                                    i11 = 0;
                                }
                            }
                        }
                    }
                }
            }
        }
        o.a.a("rpc_request", "state", String.valueOf(i11));
        if (d.d.A(c(this.f13236a, str))) {
            return 0;
        }
        return i11;
    }

    public final void d(Map<String, String> map, boolean z10) {
        boolean zEquals;
        String strA = p.a.a(this.f13236a, "vkeyid_settings", "last_apdid_env");
        String str = c.a.a().gateway;
        boolean zEquals2 = false;
        if (d.d.A(strA)) {
            if (strA == null) {
                zEquals = str == null;
            } else {
                zEquals = strA.equals(str);
            }
            if (!zEquals) {
                Context context = this.f13236a;
                synchronized (k.a.class) {
                    p.a.b(context, "vkeyid_profiles_v4", "key_deviceid_v4", CodeInputView.EMPTY_TEXT);
                }
                Context context2 = this.f13236a;
                synchronized (k.b.class) {
                    SharedPreferences.Editor editorEdit = context2.getSharedPreferences("openapi_file_pri", 0).edit();
                    if (editorEdit != null) {
                        editorEdit.clear();
                        try {
                            editorEdit.apply();
                        } catch (Throwable th2) {
                            o.b.e("SEC_SDK-apdid", th2);
                        }
                    }
                }
                d.f14268f.clear();
                d.f14263a = CodeInputView.EMPTY_TEXT;
                d.f14264b = CodeInputView.EMPTY_TEXT;
                d.f14266d = CodeInputView.EMPTY_TEXT;
                d.f14267e = CodeInputView.EMPTY_TEXT;
                d.f14265c = CodeInputView.EMPTY_TEXT;
                o.b.b("SEC_SDK-apdid", 1, "env change clear cache finished !!!", true);
            }
        }
        if (strA != null) {
            zEquals2 = strA.equals(str);
        } else if (str == null) {
            zEquals2 = true;
        }
        if (!zEquals2) {
            p.a.b(this.f13236a, "vkeyid_settings", "last_apdid_env", str);
        }
        if (map != null) {
            map.put("forceReport", z10 ? "1" : SplashScreen.track.spmD);
        }
    }

    public final synchronized int e(Map<String, String> map, boolean z10) {
        try {
            try {
                d(map, z10);
                String strH = d.d.h("appName", map);
                b(this.f13236a);
                d.b();
                Context context = this.f13236a;
                b bVar = new b();
                bVar.f13237a = context;
                boolean zA = bVar.a(strH, map);
                o.b.b("SEC_SDK-apdid", 1, "check is update data info, detect:" + zA + ", force:" + z10, true);
                p.a.b(this.f13236a, "vkeyid_settings", "last_machine_boot_time", String.valueOf(m.a.p()));
                if (!zA && !z10) {
                    return 0;
                }
                if (c.a.a().needUmid) {
                    h.a.c(this.f13236a);
                }
                o.b.b("SEC_SDK-apdid", 1, "prepare to collect data and send data to server", true);
                j.b bVarB = d.d.b(this.f13236a, 0, map);
                int iA = a(strH, map, bVarB);
                Context context2 = this.f13236a;
                e.a.c(context2, c(context2, strH), k.c.a(this.f13236a));
                Context context3 = this.f13236a;
                String string = d.d.k(bVarB.f14079h).toString();
                q.a.a().f15355b.execute(new d.b(context3, strH, string));
                return iA;
            } catch (Exception e10) {
                o.b.d("SEC_SDK-apdid", "apdid main process error", e10);
                return 4;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
