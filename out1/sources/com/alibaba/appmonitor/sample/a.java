package com.alibaba.appmonitor.sample;

import android.text.TextUtils;
import com.alibaba.analytics.core.config.m;
import com.alibaba.appmonitor.event.EventType;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import fh.c;
import hh.b;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import ph.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a extends m {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static a f9311c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String[] f9312d = {"ap_stat", "ap_counter", "ap_alarm"};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map<EventType, AMConifg> f9313a = Collections.synchronizedMap(new HashMap(3));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f9314b = new Random().nextInt(10000);

    public a() {
        AMConifg aMConifg;
        for (EventType eventType : EventType.values()) {
            Class<? extends b> cls = eventType.getCls();
            AMConifg aMConifg2 = null;
            List<? extends b> listG = c.E.f13375r.g(cls, null, "module,mp ASC ", -1);
            int size = listG.size();
            int i10 = 0;
            while (i10 < size && !"event_type".equalsIgnoreCase(((AMConifg) listG.get(i10)).module)) {
                i10++;
            }
            if (i10 < size) {
                aMConifg = (AMConifg) listG.remove(i10);
                e.f("remove root element", new Object[0]);
            } else {
                e.f("cannot found the root element", new Object[0]);
                aMConifg = null;
            }
            if (aMConifg != null) {
                int size2 = listG.size();
                for (int i11 = 0; i11 < size2; i11++) {
                    AMConifg aMConifg3 = (AMConifg) listG.get(i11);
                    if (TextUtils.isEmpty(aMConifg3.monitorPoint)) {
                        aMConifg.add(aMConifg3.module, aMConifg3);
                    } else {
                        aMConifg.getOrBulidNext(aMConifg3.module).add(aMConifg3.monitorPoint, aMConifg3);
                    }
                }
                aMConifg2 = aMConifg;
            }
            if (aMConifg2 == null) {
                try {
                    AMConifg aMConifg4 = (AMConifg) cls.newInstance();
                    try {
                        aMConifg4.module = "event_type";
                        aMConifg4.setSampling(eventType.getDefaultSampling());
                    } catch (Exception unused) {
                    }
                    aMConifg2 = aMConifg4;
                } catch (Exception unused2) {
                }
            }
            this.f9313a.put(eventType, aMConifg2);
        }
    }

    public static a d() {
        if (f9311c == null) {
            synchronized (a.class) {
                try {
                    if (f9311c == null) {
                        f9311c = new a();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f9311c;
    }

    public static AMConifg g(Class cls, JSONObject jSONObject) {
        AMConifg aMConifg = null;
        try {
            AMConifg aMConifg2 = (AMConifg) cls.newInstance();
            try {
                if (jSONObject.containsKey("offline")) {
                    aMConifg2.offline = jSONObject.getString("offline");
                }
                if (jSONObject.containsKey("cp")) {
                    aMConifg2.setSampling(jSONObject.getIntValue("cp"));
                }
                if (!(aMConifg2 instanceof AlarmConfig)) {
                    if (aMConifg2 instanceof StatConfig) {
                        StatConfig statConfig = (StatConfig) aMConifg2;
                        if (jSONObject.containsKey("detail")) {
                            statConfig.detail = jSONObject.getIntValue("detail");
                        }
                    }
                    return aMConifg2;
                }
                AlarmConfig alarmConfig = (AlarmConfig) aMConifg2;
                if (jSONObject.containsKey("scp")) {
                    alarmConfig.successSampling = jSONObject.getIntValue("scp");
                }
                if (jSONObject.containsKey("fcp")) {
                    alarmConfig.failSampling = jSONObject.getIntValue("fcp");
                }
                return alarmConfig;
            } catch (Throwable unused) {
                aMConifg = aMConifg2;
                e.i("new AppMonitorConfig error", new Object[0]);
                return aMConifg;
            }
        } catch (Throwable unused2) {
        }
    }

    @Override // com.alibaba.analytics.core.config.m
    public final String[] a() {
        return f9312d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.alibaba.analytics.core.config.m
    public final void b(String str, HashMap map) {
        AMConifg aMConifgG;
        JSONObject object;
        e.f(CodeInputView.EMPTY_TEXT, "namespace", str, "config:", map);
        if (!ph.m.d(str)) {
            ArrayList arrayList = new ArrayList();
            EventType eventTypeByNameSpace = EventType.getEventTypeByNameSpace(str);
            Class cls = eventTypeByNameSpace.getCls();
            try {
                if (map.containsKey("event_type")) {
                    aMConifgG = g(cls, JSON.parseObject((String) map.get("event_type")));
                    map.remove("event_type");
                } else {
                    try {
                        aMConifgG = (AMConifg) cls.newInstance();
                        if (aMConifgG instanceof AlarmConfig) {
                            AlarmConfig alarmConfig = (AlarmConfig) aMConifgG;
                            alarmConfig.successSampling = eventTypeByNameSpace.getDefaultSampling();
                            alarmConfig.failSampling = eventTypeByNameSpace.getDefaultSampling();
                        } else {
                            aMConifgG.setSampling(eventTypeByNameSpace.getDefaultSampling());
                        }
                    } catch (Throwable unused) {
                    }
                }
                aMConifgG.module = "event_type";
                for (String str2 : map.keySet()) {
                    try {
                        object = JSON.parseObject((String) map.get(str2));
                    } catch (Throwable th2) {
                        e.h(null, th2, new Object[0]);
                        object = null;
                    }
                    if (object != null) {
                        try {
                            AMConifg aMConifgG2 = g(cls, object);
                            aMConifgG2.module = str2;
                            JSONObject jSONObject = object.getJSONObject("mps");
                            if (jSONObject != null) {
                                for (String str3 : jSONObject.keySet()) {
                                    AMConifg aMConifgG3 = g(cls, jSONObject.getJSONObject(str3));
                                    aMConifgG3.module = str2;
                                    aMConifgG3.monitorPoint = str3;
                                    aMConifgG2.add(str3, aMConifgG3);
                                    arrayList.add(aMConifgG3);
                                }
                            }
                            aMConifgG.add(str2, aMConifgG2);
                            arrayList.add(aMConifgG2);
                        } catch (Throwable th3) {
                            th3.printStackTrace();
                        }
                    }
                }
                arrayList.add(aMConifgG);
                try {
                    this.f9313a.put(eventTypeByNameSpace, aMConifgG);
                    c cVar = c.E;
                    cVar.f13375r.b(aMConifgG.getClass());
                    cVar.f13375r.k(arrayList);
                } catch (Throwable th4) {
                    th = th4;
                    e.i(CodeInputView.EMPTY_TEXT, "parse config error", th);
                }
            } catch (Throwable th5) {
                th = th5;
                e.i(CodeInputView.EMPTY_TEXT, "parse config error", th);
            }
        }
    }

    public final boolean c(String str, String str2, Boolean bool, HashMap map) {
        AMConifg aMConifg = this.f9313a.get(EventType.ALARM);
        if (aMConifg == null || !(aMConifg instanceof AlarmConfig)) {
            return false;
        }
        return ((AlarmConfig) aMConifg).isSampled(this.f9314b, str, str2, bool, map);
    }

    public final boolean e(EventType eventType, String str, String str2) {
        if (eventType != null && eventType == EventType.COUNTER && "AppMonitor".equalsIgnoreCase(str) && ("upload_traffic".equalsIgnoreCase(str2) || "tnet_request_send".equalsIgnoreCase(str2))) {
            return true;
        }
        AMConifg aMConifg = this.f9313a.get(eventType);
        if (aMConifg != null) {
            return aMConifg.isOffline(str, str2);
        }
        return false;
    }

    public final boolean f(EventType eventType, String str, String str2, Map<String, String> map) {
        AMConifg aMConifg = this.f9313a.get(eventType);
        if (aMConifg != null) {
            return aMConifg.isSampled(this.f9314b, str, str2, map);
        }
        e.f("eventTypeSample  ==null", new Object[0]);
        return false;
    }

    public final void h(EventType eventType, int i10) {
        AMConifg aMConifg = this.f9313a.get(eventType);
        if (aMConifg != null) {
            aMConifg.setSampling(i10);
        }
        e.f("setSampling end", new Object[0]);
    }
}
