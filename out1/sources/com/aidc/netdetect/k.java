package com.aidc.netdetect;

import android.taobao.windvane.jsbridge.WVPluginManager;
import android.text.TextUtils;
import android.util.Log;
import androidx.fragment.app.g0;
import com.ahe.android.hybridengine.expression.parser.AHEArraySortDataParser;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.mtl.appmonitor.AppMonitor;
import com.alibaba.mtl.appmonitor.model.DimensionValueSet;
import com.alibaba.mtl.appmonitor.model.MeasureValueSet;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ScheduledThreadPoolExecutor;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f6360b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap f6359a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f6361c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashMap f6362d = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a f6363e = new a();

    public class a implements v6.a {
        public a() {
        }

        @Override // v6.a
        public final void b(g gVar, String str) {
            l lVar;
            double dA;
            if (g0.b(gVar)) {
                JSONObject object = JSON.parseObject(str);
                w6.b.a aVar = w6.b.f16743a;
                if (gVar == null || object == null) {
                    lVar = null;
                } else {
                    JSONObject jSONObject = gVar.f6345f;
                    String string = object.getString(WVPluginManager.KEY_METHOD);
                    String string2 = object.getString("errCode");
                    object.getString("errMsg");
                    boolean z10 = (string2 == null || string2.isEmpty()) ? false : true;
                    lVar = new l();
                    if (jSONObject != null) {
                        if (z10) {
                            dA = -1.0d;
                        } else {
                            try {
                                dA = w6.b.a(jSONObject, object);
                            } catch (Exception e10) {
                                fh.b.b("netd.NetQExpUtils", "calcNetQ exception:" + Log.getStackTraceString(e10));
                                dA = -1.0d;
                            }
                        }
                        jSONObject.getString("sortThresholdExp").getClass();
                        jSONObject.getBooleanValue("enableSort");
                        jSONObject.getFloatValue("sortRatio");
                    } else {
                        dA = -1.0d;
                    }
                    lVar.f6367c = object;
                    lVar.f6368d = gVar.f6340a;
                    lVar.f6369e = gVar.f6341b;
                    lVar.f6365a = dA;
                    lVar.f6366b = string;
                    object.getString("host_ip");
                    lVar.f6370f = gVar.f6343d;
                    lVar.f6372h = z10;
                    lVar.f6373i = string2;
                    lVar.f6371g = gVar.f6342c;
                }
                String str2 = "netd.NetDetect65503";
                if (object != null) {
                    try {
                        if (object.getString("errCode") != null) {
                            w6.a.a(object, true);
                        } else {
                            JSONObject jSONObject2 = new JSONObject();
                            try {
                                jSONObject2.put("errCode", (Object) "success");
                                jSONObject2.put("errMsg", (Object) "探测成功");
                                jSONObject2.put("domain", (Object) object.getString("domain"));
                                jSONObject2.put(WVPluginManager.KEY_METHOD, (Object) object.getString(WVPluginManager.KEY_METHOD));
                                w6.a.a(jSONObject2, false);
                                double d10 = lVar != null ? lVar.f6365a : -1.0d;
                                String string3 = object.getString(WVPluginManager.KEY_METHOD);
                                DimensionValueSet dimensionValueSetCreate = DimensionValueSet.create();
                                double d11 = d10;
                                dimensionValueSetCreate.setValue("host", lVar.f6368d).setValue("detect_az", lVar.f6369e).setValue(WVPluginManager.KEY_METHOD, object.getString(WVPluginManager.KEY_METHOD)).setValue("detect_id", lVar.f6370f);
                                String string4 = object.getString("falco_id");
                                if (string4 == null || string4.isEmpty()) {
                                    dimensionValueSetCreate.setValue("falcoId", CodeInputView.EMPTY_TEXT);
                                } else {
                                    dimensionValueSetCreate.setValue("falcoId", string4);
                                }
                                if (string3.equals("http")) {
                                    dimensionValueSetCreate.setValue("host_ip", object.getString("remoteAddr")).setValue("customMap", object.toJSONString());
                                    object.put("host_ip", (Object) object.getString("remoteAddr"));
                                } else if (string3.equals("tnet")) {
                                    dimensionValueSetCreate.setValue("host_ip", object.getString("host_ip")).setValue("customMap", object.toJSONString());
                                } else if (string3.equals("mtr")) {
                                    dimensionValueSetCreate.setValue("host_ip", object.getString("host"));
                                    if (object.getJSONArray("paths") != null) {
                                        dimensionValueSetCreate.setValue("paths", object.getJSONArray("paths").toJSONString());
                                    }
                                } else {
                                    dimensionValueSetCreate.setValue("host_ip", object.getString("host_ip")).setValue("port", object.getString("port"));
                                }
                                MeasureValueSet measureValueSetCreate = MeasureValueSet.create();
                                if (string3.equals("http")) {
                                    if (object.containsKey("requestTime")) {
                                        long jLongValue = (object.getLong("requestTime").longValue() - (object.containsKey("dnsTime") ? object.getLong("dnsTime").longValue() : 0L)) - (object.containsKey("waitDnsTime") ? object.getLong("waitDnsTime").longValue() : 0L);
                                        measureValueSetCreate.setValue("detect_avg", jLongValue);
                                        object.put("detect_avg", (Object) Long.valueOf(jLongValue));
                                    }
                                } else if (!string3.equals("tnet")) {
                                    measureValueSetCreate.setValue("detect_count", object.getDoubleValue("count")).setValue("detect_response_num", object.getDoubleValue("responseNum")).setValue("detect_loss", object.getDoubleValue("loss")).setValue("detect_min", object.getDoubleValue("min")).setValue("detect_max", object.getDoubleValue("max")).setValue("detect_avg", object.getDoubleValue("avg")).setValue("detect_stddev", object.getDoubleValue("stddev")).setValue("detect_total", object.getDoubleValue("total")).setValue("netQresult", d11);
                                } else if (object.containsKey("detect_avg")) {
                                    measureValueSetCreate.setValue("detect_avg", object.getDoubleValue("detect_avg"));
                                }
                                AppMonitor.Stat.commit("networkPrefer", "netDetect", dimensionValueSetCreate, measureValueSetCreate);
                                str2 = "netd.NetDetect65503";
                                fh.b.a(str2, "65503上报完成: ".concat(string3));
                            } catch (Exception e11) {
                                e = e11;
                                str2 = "netd.NetDetect65503";
                                fh.b.b(str2, "65503reportResult上报异常:" + Log.getStackTraceString(e));
                            }
                        }
                    } catch (Exception e12) {
                        e = e12;
                    }
                }
                if (lVar != null) {
                    StringBuilder sb2 = new StringBuilder("探测完成：");
                    String str3 = lVar.f6366b;
                    sb2.append(str3);
                    sb2.append("->");
                    sb2.append(lVar.f6368d);
                    sb2.append(" ");
                    sb2.append(lVar.f6369e);
                    sb2.append(" ");
                    sb2.append(lVar.f6367c.getString("host_ip"));
                    if (lVar.f6367c.containsKey("url")) {
                        sb2.append(" ");
                        sb2.append(lVar.f6367c.containsKey("url"));
                    }
                    if (lVar.f6372h) {
                        sb2.append(",探测异常:");
                        sb2.append(lVar.f6373i);
                        sb2.append(" ");
                        sb2.append(lVar.f6373i);
                    } else if (!"mtr".equals(str3) && !"http".equals(str3) && !"tnet".equals(str3)) {
                        sb2.append(", avg:");
                        sb2.append(lVar.f6367c.getString("avg"));
                        sb2.append(" loss:");
                        sb2.append(lVar.f6367c.getString("loss"));
                    } else if ("http".equals(str3) || "tnet".equals(str3)) {
                        sb2.append(", avg:");
                        sb2.append(object.getString("detect_avg"));
                        sb2.append(", desc:");
                        sb2.append(object.getString(AHEArraySortDataParser.DESC));
                    }
                    fh.b.b("netd.NetDetectScheduleMgr", sb2.toString());
                    if ("tcpping".equals(lVar.f6366b)) {
                        k kVar = k.this;
                        synchronized (k.class) {
                            try {
                                String str4 = lVar.f6370f;
                                int i10 = lVar.f6371g;
                                if (i10 <= 0) {
                                    return;
                                }
                                Map map = (Map) kVar.f6361c.get(Integer.valueOf(i10));
                                if (map == null) {
                                    map = new HashMap();
                                    kVar.f6361c.put(Integer.valueOf(i10), map);
                                }
                                map.put(str4, lVar);
                                Collection collectionValues = map.values();
                                int size = collectionValues.size();
                                int iFrequency = Collections.frequency(collectionValues, null);
                                fh.b.c("netd.NetDetectScheduleMgr", "NetQSResult: interval:" + i10 + ", 全部列表:" + size + ", 未执行完:" + iFrequency);
                                if (iFrequency == 0) {
                                    new ArrayList(collectionValues);
                                    fh.b.c("netd.NetDetectScheduleMgr", "周期：" + i10 + " 探测结果返回");
                                    kVar.f6361c.remove(Integer.valueOf(i10));
                                }
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                    }
                }
            }
        }
    }

    public static void e() {
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = q.f6386a;
        synchronized (q.class) {
            try {
                List<Runnable> listShutdownNow = q.f6386a.shutdownNow();
                if (listShutdownNow != null && !listShutdownNow.isEmpty()) {
                    fh.b.b("netd.ThreadPoolExeFactory", String.format("scheduledExecutor shutdownNow完成，结束%d个任务", Integer.valueOf(listShutdownNow.size())));
                }
                q.f6386a = new ScheduledThreadPoolExecutor(1, new q.a("netd scheduled Scheduler"));
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void a(String str, JSONObject jSONObject, String str2, String str3, g gVar) {
        fh.b.b("netd.NetDetectScheduleMgr", "开始执行探测：" + str + ",content:" + str3);
        boolean zEqualsIgnoreCase = str.equalsIgnoreCase("mtr");
        a aVar = this.f6363e;
        if (zEqualsIgnoreCase) {
            v6.g gVar2 = new v6.g(str2, str3, 1000, aVar, gVar);
            gVar2.f16608k = "icmp";
            if (jSONObject.containsKey("protocol")) {
                if ("icmp".equalsIgnoreCase(jSONObject.getString("protocol"))) {
                    gVar2.f16608k = "icmp";
                } else if ("udp".equalsIgnoreCase(jSONObject.getString("protocol"))) {
                    gVar2.f16608k = "udp";
                } else if ("all".equalsIgnoreCase(jSONObject.getString("protocol"))) {
                    gVar2.f16608k = "all";
                }
            }
            NetDetectInner.startMtrInner(gVar2);
            return;
        }
        if (str.equalsIgnoreCase("ping")) {
            if (str3 == null) {
                fh.b.b("netd.NetDetectScheduleMgr", "call Ping ip null");
                return;
            }
            v6.h hVar = new v6.h();
            hVar.f6329a = str2;
            hVar.f6330b = str3;
            hVar.f6332d = 10;
            hVar.f6333e = 1000;
            hVar.f6335g = aVar;
            hVar.f6334f = gVar;
            hVar.f16609h = 64;
            NetDetectInner.startPingInner(hVar);
            return;
        }
        if (str.equalsIgnoreCase("tcpping")) {
            NetDetectInner.startTcpPingInner(new v6.j(str2, str3, 443, 10, 1000, aVar, gVar));
            return;
        }
        int i10 = 0;
        if (str.equalsIgnoreCase("http")) {
            try {
                v6.c cVar = new v6.c(str2, str3, jSONObject.getString("host"), aVar, gVar);
                if (!TextUtils.isEmpty(gVar.f6348i)) {
                    try {
                        i10 = Integer.parseInt(gVar.f6348i);
                    } catch (Exception unused) {
                    }
                    if (i10 > 0) {
                        cVar.f16590l = i10;
                    }
                }
                NetDetectInner.startHttpPingInner(cVar);
                return;
            } catch (Throwable th2) {
                fh.b.b("netd.NetDetectScheduleMgr", "callHttpPing error" + th2.getMessage());
                return;
            }
        }
        g gVar3 = gVar;
        if (str.equalsIgnoreCase("udp")) {
            try {
                c(str2, str3, gVar);
                return;
            } catch (Throwable th3) {
                fh.b.b("netd.NetDetectScheduleMgr", "callUdpDetect error" + th3.getMessage());
                return;
            }
        }
        if (str.equalsIgnoreCase("quic")) {
            String[] strArrSplit = str3.split(":");
            String str4 = strArrSplit[0];
            String[] strArrSplit2 = strArrSplit[1].split("/");
            while (i10 < strArrSplit2.length) {
                a aVar2 = aVar;
                g gVar4 = gVar3;
                aVar = aVar2;
                gVar3 = gVar4;
                NetDetectInner.startQuicDetectInner(new v6.i(str2, str4, Integer.parseInt(strArrSplit2[i10]), "0x0x0x0-quic-x0x0x0x", aVar2, gVar4));
                i10++;
            }
            return;
        }
        if (str.equalsIgnoreCase("dns")) {
            v6.b bVar = new v6.b();
            bVar.f6329a = str2;
            bVar.f6330b = str3;
            bVar.f6333e = 3000;
            bVar.f6335g = aVar;
            bVar.f6334f = gVar3;
            bVar.f16585h = "A";
            bVar.f6331c = "policy";
            NetDetectInner.startDnsInner(bVar);
            return;
        }
        if (str.equalsIgnoreCase("tnet")) {
            f fVar = com.aidc.netdetect.a.a().f6319d;
            if (fVar == null || !fVar.f6339d) {
                fh.b.c("netd.NetDetectScheduleMgr", "tnet探测未开启");
                return;
            }
            try {
                v6.k kVar = new v6.k(str2, jSONObject.getString("host"), str3, aVar, gVar3);
                if (!TextUtils.isEmpty(gVar3.f6348i)) {
                    try {
                        i10 = Integer.parseInt(gVar3.f6348i);
                    } catch (Exception unused2) {
                    }
                    if (i10 > 0) {
                        kVar.f16623s = i10;
                    }
                }
                NetDetectInner.startTnetInner(kVar);
            } catch (Throwable th4) {
                fh.b.b("netd.NetDetectScheduleMgr", "callTnetDetect error:" + th4.getMessage());
            }
        }
    }

    public final void b(g gVar, String str) {
        JSONArray jSONArray;
        JSONArray jSONArray2;
        g gVar2;
        String str2;
        Long l10 = gVar.f6349j;
        if (l10 != null && System.currentTimeMillis() / 1000 > l10.longValue()) {
            StringBuilder sbA = androidx.appcompat.view.a.a("destination is expire, taskId: ", str, ", host: ");
            sbA.append(gVar.f6340a);
            sbA.append(", az: ");
            sbA.append(gVar.f6341b);
            fh.b.b("netd.NetDetectScheduleMgr", sbA.toString());
            return;
        }
        JSONObject jSONObject = gVar.f6344e;
        if (jSONObject == null || !NetDetectInner.checkInit() || (jSONArray = jSONObject.getJSONArray("methods")) == null) {
            return;
        }
        int i10 = 0;
        while (i10 < jSONArray.size()) {
            String string = jSONArray.getString(i10);
            if (string == null) {
                gVar2 = gVar;
                str2 = str;
            } else {
                if (string.equalsIgnoreCase("udp") && jSONObject.containsKey("udps")) {
                    jSONArray2 = jSONObject.getJSONArray("udps");
                } else if (string.equalsIgnoreCase("quic") && jSONObject.containsKey("quics")) {
                    jSONArray2 = jSONObject.getJSONArray("quics");
                } else if ((string.equalsIgnoreCase("mtr") || string.equalsIgnoreCase("ping") || string.equalsIgnoreCase("tcpping")) && jSONObject.containsKey("ips")) {
                    jSONArray2 = jSONObject.getJSONArray("ips");
                } else if (string.equalsIgnoreCase("http") && jSONObject.containsKey("urls")) {
                    jSONArray2 = jSONObject.getJSONArray("urls");
                } else {
                    jSONArray2 = (string.equalsIgnoreCase("tnet") && jSONObject.containsKey("tnetDetectInfo")) ? jSONObject.getJSONArray("tnetDetectInfo") : null;
                }
                boolean booleanValue = jSONObject.getBooleanValue("randomDetect");
                if (jSONArray2 == null) {
                    gVar2 = gVar;
                    str2 = str;
                } else if (booleanValue) {
                    gVar2 = gVar;
                    str2 = str;
                    String strB = gVar2.b(jSONArray2);
                    if (strB == null) {
                        return;
                    } else {
                        a(string, jSONObject, str2, strB, gVar2);
                    }
                } else {
                    for (int i11 = 0; i11 < jSONArray2.size(); i11++) {
                        a(string, jSONObject, str, jSONArray2.getString(i11), gVar);
                    }
                    gVar2 = gVar;
                    str2 = str;
                }
                try {
                    Thread.sleep(1000L);
                } catch (InterruptedException e10) {
                    e10.printStackTrace();
                }
            }
            i10++;
            str = str2;
            gVar = gVar2;
        }
    }

    public final void c(String str, String str2, g gVar) {
        int i10;
        String str3;
        String str4;
        if (str2.startsWith("[")) {
            String[] strArrSplit = str2.split("\\[|\\]\\:");
            if (strArrSplit.length < 3) {
                return;
            }
            String str5 = strArrSplit[1];
            String[] strArrSplit2 = str5.split("\\|");
            i10 = Integer.parseInt(strArrSplit2[0]);
            str4 = str5;
            str3 = strArrSplit2[1];
        } else {
            String[] strArrSplit3 = str2.split(":");
            String str6 = strArrSplit3[0];
            String[] strArrSplit4 = strArrSplit3[1].split("\\|");
            i10 = Integer.parseInt(strArrSplit4[0]);
            str3 = strArrSplit4[1];
            str4 = str6;
        }
        v6.o oVar = new v6.o(str, str4, i10, str3, this.f6363e, gVar);
        oVar.f6331c = null;
        NetDetectInner.startUdpDetectInner(oVar);
    }

    public final String d(String str) {
        synchronized (this.f6362d) {
            try {
                List list = (List) this.f6362d.get(str);
                if (list == null || list.isEmpty()) {
                    return null;
                }
                return (String) list.get(0);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
