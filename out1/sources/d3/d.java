package d3;

import android.text.TextUtils;
import android.util.Pair;
import anet.channel.detect.LimitedQueue;
import anet.channel.statist.NetworkDiagnosticStat;
import anet.channel.status.NetworkStatusHelper;
import anet.channel.util.ALog;
import com.ahe.android.hybridengine.widget.AHEScrollableLayout;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Future;
import org.android.netutil.NetUtils;
import org.android.netutil.PingTask;
import org.android.spdy.SpdyAgent;
import org.android.spdy.SpdySessionKind;
import org.android.spdy.SpdyVersion;
import org.json.JSONException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f12704a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f12705b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f12706c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f12707d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f12708e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public LimitedQueue<Pair<String, Integer>> f12709f;

    public class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f12710a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f12711b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f12712c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public long f12713d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Future<org.android.netutil.b> f12714e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public Future<org.android.netutil.b> f12715f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public Future<org.android.netutil.b> f12716g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public Future<org.android.netutil.b> f12717h;
    }

    public static boolean a(d dVar) {
        if (dVar.f12709f.size() == 10) {
            boolean z10 = NetworkStatusHelper.f3968a;
            if (anet.channel.status.b.f3974c == NetworkStatusHelper.NetworkStatus.NO) {
                ALog.e("anet.ExceptionDetector", "no network", null, new Object[0]);
                return false;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis >= dVar.f12704a) {
                Iterator<Pair<String, Integer>> it = dVar.f12709f.iterator();
                int i10 = 0;
                while (it.hasNext()) {
                    int iIntValue = ((Integer) it.next().second).intValue();
                    if (iIntValue == -202 || iIntValue == -400 || iIntValue == -401 || iIntValue == -405 || iIntValue == -406) {
                        i10++;
                    }
                }
                boolean z11 = i10 * 2 > 10;
                if (z11) {
                    dVar.f12704a = jCurrentTimeMillis + 1800000;
                }
                return z11;
            }
        }
        return false;
    }

    public static void b(d dVar) throws JSONException {
        dVar.getClass();
        ALog.e("anet.ExceptionDetector", "[network_diagnosis_auto]start.", null, new Object[0]);
        SpdyAgent.getInstance(anet.channel.g.d(), SpdyVersion.SPDY3, SpdySessionKind.NONE_SESSION);
        JSONObject jSONObject = new JSONObject();
        boolean z10 = NetworkStatusHelper.f3968a;
        NetworkStatusHelper.NetworkStatus networkStatus = anet.channel.status.b.f3974c;
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put(AHEScrollableLayout.MSG_PROPERTY_status, (Object) networkStatus.getType());
        jSONObject2.put("subType", (Object) anet.channel.status.b.f3975d);
        if (networkStatus != NetworkStatusHelper.NetworkStatus.NO) {
            if (networkStatus.isMobile()) {
                jSONObject2.put("apn", (Object) anet.channel.status.b.f3976e);
                jSONObject2.put("carrier", (Object) anet.channel.status.b.f3979h);
            } else {
                jSONObject2.put("bssid", (Object) anet.channel.status.b.f3978g);
                jSONObject2.put("ssid", (Object) anet.channel.status.b.f3977f);
            }
            jSONObject2.put("proxy", (Object) NetworkStatusHelper.b());
            jSONObject2.put("ipStack", (Object) Integer.valueOf(u3.j.f()));
        }
        jSONObject.put("networkInfo", (Object) jSONObject2);
        String defaultGateway = networkStatus.isWifi() ? NetUtils.getDefaultGateway("114.114.114.114") : NetUtils.getPreferNextHop("114.114.114.114", 2);
        Future<org.android.netutil.b> futureLaunch = !TextUtils.isEmpty(defaultGateway) ? new PingTask(defaultGateway, 1000, 3, 0, 0).launch() : null;
        JSONObject jSONObjectA = com.aliexpress.android.aeaicart.ui.a.a("nextHop", defaultGateway);
        jSONObjectA.put("ping", (Object) dVar.d(1, futureLaunch));
        jSONObject.put("localDetect", (Object) jSONObjectA);
        a aVarC = c("guide-acs.m.taobao.com", dVar.f12705b);
        a aVarC2 = c("gw.alicdn.com", dVar.f12707d);
        a aVarC3 = c("msgacs.m.taobao.com", dVar.f12706c);
        JSONArray jSONArray = new JSONArray();
        jSONArray.add(dVar.e(aVarC));
        jSONArray.add(dVar.e(aVarC2));
        jSONArray.add(dVar.e(aVarC3));
        jSONObject.put("internetDetect", (Object) jSONArray);
        JSONObject jSONObject3 = new JSONObject();
        JSONObject jSONObject4 = new JSONObject();
        for (Pair<String, Integer> pair : dVar.f12709f) {
            jSONObject4.put((String) pair.first, pair.second);
        }
        jSONObject3.put("bizDetect", (Object) jSONObject4);
        jSONObject.put("bizDetect", (Object) jSONObject3);
        ALog.e("anet.ExceptionDetector", "[network_diagnosis_auto]finish.", null, "result", jSONObject.toString());
        y2.a.f17057a.commitStat(new NetworkDiagnosticStat(2));
        vq1.b bVarA = vq1.e.a();
        if (bVarA == null) {
            return;
        }
        bVarA.c();
        throw null;
    }

    public static a c(String str, String str2) {
        a aVar = new a();
        aVar.f12710a = str;
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            aVar.f12711b = InetAddress.getByName(str).getHostAddress();
            aVar.f12713d = System.currentTimeMillis() - jCurrentTimeMillis;
        } catch (UnknownHostException unused) {
        }
        if (TextUtils.isEmpty(str2)) {
            List<anet.channel.strategy.d> listH = anet.channel.strategy.n.a().h(str);
            if (listH != null && !listH.isEmpty()) {
                aVar.f12712c = listH.get(0).getIp();
            }
        } else {
            aVar.f12712c = str2;
        }
        String str3 = !TextUtils.isEmpty(aVar.f12712c) ? aVar.f12712c : aVar.f12711b;
        if (!TextUtils.isEmpty(str3)) {
            aVar.f12714e = new PingTask(str3, 1000, 3, 0, 0).launch();
            aVar.f12715f = new PingTask(str3, 1000, 3, 972, 0).launch();
            aVar.f12716g = new PingTask(str3, 1000, 3, 1172, 0).launch();
            aVar.f12717h = new PingTask(str3, 1000, 3, 1432, 0).launch();
        }
        return aVar;
    }

    public final JSONObject d(int i10, Future<org.android.netutil.b> future) {
        org.android.netutil.b bVar;
        JSONObject jSONObject = new JSONObject();
        if (future != null) {
            try {
                bVar = future.get();
            } catch (Exception unused) {
                bVar = null;
            }
            if (bVar != null) {
                jSONObject.put("errCode", Integer.valueOf(bVar.c));
                int i11 = bVar.d;
                if (i11 > 0) {
                    if (i10 == 2) {
                        this.f12708e = Math.max(this.f12708e, 1000);
                    } else if (i10 == 3) {
                        this.f12708e = Math.max(this.f12708e, 1200);
                    } else if (i10 == 4) {
                        this.f12708e = Math.max(this.f12708e, 1460);
                    }
                }
                jSONObject.put("successCnt", Integer.valueOf(i11));
                JSONArray jSONArray = new JSONArray();
                for (org.android.netutil.a aVar : bVar.e) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("seq", (Object) Integer.valueOf(aVar.b));
                    jSONObject2.put("hop", (Object) Integer.valueOf(aVar.c));
                    jSONObject2.put("rtt", (Object) Double.valueOf(aVar.a));
                    jSONArray.add(jSONObject2);
                }
                jSONObject.put("pingCnt", Integer.valueOf(jSONArray.size()));
                jSONObject.put("response", (Object) jSONArray);
                return jSONObject;
            }
        }
        return jSONObject;
    }

    public final JSONObject e(a aVar) {
        org.android.netutil.b bVar;
        JSONObject jSONObject = new JSONObject();
        if (aVar.f12714e != null) {
            jSONObject.put("host", (Object) aVar.f12710a);
            jSONObject.put("currentIp", (Object) aVar.f12712c);
            jSONObject.put("localIp", (Object) aVar.f12711b);
            jSONObject.put("dnsTime", (Object) Long.valueOf(aVar.f12713d));
            jSONObject.put("ping", (Object) d(1, aVar.f12714e));
            jSONObject.put("MTU1000", (Object) d(2, aVar.f12715f));
            jSONObject.put("MTU1200", (Object) d(3, aVar.f12716g));
            jSONObject.put("MTU1460", (Object) d(4, aVar.f12717h));
            if ("guide-acs.m.taobao.com".equals(aVar.f12710a)) {
                String str = !TextUtils.isEmpty(aVar.f12712c) ? aVar.f12712c : aVar.f12711b;
                ArrayList arrayList = new ArrayList();
                int i10 = 0;
                if (!TextUtils.isEmpty(str)) {
                    int i11 = 0;
                    while (i11 < 5) {
                        int i12 = i11 + 1;
                        try {
                            bVar = (org.android.netutil.b) new PingTask(str, 0, 1, 0, i12).launch().get();
                        } catch (Exception unused) {
                            bVar = null;
                        }
                        StringBuilder sb2 = new StringBuilder();
                        if (bVar != null) {
                            String str2 = bVar.b;
                            double d10 = bVar.e[0].a;
                            int i13 = bVar.c;
                            if (TextUtils.isEmpty(str2)) {
                                str2 = "*";
                            }
                            ah0.a.a("hop=", str2, ",rtt=", sb2);
                            sb2.append(d10);
                            sb2.append(",errCode=");
                            sb2.append(i13);
                        }
                        arrayList.add(sb2.toString());
                        i11 = i12;
                    }
                }
                JSONObject jSONObject2 = new JSONObject();
                while (i10 < arrayList.size()) {
                    int i14 = i10 + 1;
                    jSONObject2.put(String.valueOf(i14), arrayList.get(i10));
                    i10 = i14;
                }
                jSONObject.put("traceRoute", (Object) jSONObject2);
            }
        }
        return jSONObject;
    }
}
