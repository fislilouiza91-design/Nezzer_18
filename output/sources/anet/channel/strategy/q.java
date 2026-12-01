package anet.channel.strategy;

import android.text.TextUtils;
import anet.channel.util.ALog;
import com.aidc.netdetect.accs.AmdcPushHandlerService;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.support.feature.result.CommonConstant;
import com.taobao.accs.utl.BaseMonitor;
import com.taobao.tao.remotebusiness.InteractOption;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class q {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f4622a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f4623b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f4624c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f4625d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f4626e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f4627f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final String f4628g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final String f4629h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final int f4630i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final String f4631j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final ConcurrentHashMap f4632k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public final String f4633l;

        public a(String str, JSONObject jSONObject) {
            JSONObject jSONObjectOptJSONObject;
            this.f4622a = jSONObject.optInt("port");
            this.f4623b = jSONObject.optString("protocol");
            this.f4624c = jSONObject.optInt("cto");
            this.f4625d = jSONObject.optInt("rto");
            this.f4626e = jSONObject.optInt(InteractOption.ACTION_RETRY);
            this.f4627f = jSONObject.optInt("heartbeat");
            this.f4628g = jSONObject.optString("rtt", "");
            this.f4629h = jSONObject.optString("publickey");
            this.f4630i = "mp".equalsIgnoreCase(jSONObject.optString("path")) ? 1 : 0;
            this.f4631j = jSONObject.optString("cdnType");
            this.f4633l = str;
            if (!anet.channel.b.x() || (jSONObjectOptJSONObject = jSONObject.optJSONObject("addonHeaders")) == null) {
                return;
            }
            this.f4632k = new ConcurrentHashMap();
            Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
            while (itKeys.hasNext()) {
                try {
                    String next = itKeys.next();
                    this.f4632k.put(next, String.valueOf(jSONObjectOptJSONObject.get(next)));
                } catch (JSONException unused) {
                }
            }
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String[] f4634a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final c[] f4635b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f4636c;

        public b(JSONObject jSONObject) {
            this.f4636c = false;
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("ips");
            if (jSONArrayOptJSONArray != null) {
                int length = jSONArrayOptJSONArray.length();
                this.f4634a = new String[length];
                for (int i12 = 0; i12 < length; i12++) {
                    this.f4634a[i12] = jSONArrayOptJSONArray.optString(i12);
                    if (s3.b.d(this.f4634a[i12])) {
                        this.f4636c = true;
                    }
                }
            } else {
                this.f4634a = null;
            }
            JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("attributes");
            if (jSONArrayOptJSONArray2 == null) {
                this.f4635b = null;
                return;
            }
            int length2 = jSONArrayOptJSONArray2.length();
            this.f4635b = new c[length2];
            for (int i13 = 0; i13 < length2; i13++) {
                this.f4635b[i13] = new c(jSONArrayOptJSONArray2.optJSONObject(i13));
            }
        }
    }

    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f4637a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f4638b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f4639c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f4640d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f4641e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f4642f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final String f4643g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final String f4644h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final int f4645i;

        public c(JSONObject jSONObject) {
            this.f4637a = jSONObject.optInt("port");
            this.f4638b = jSONObject.optString("protocol");
            this.f4639c = jSONObject.optInt("cto");
            this.f4640d = jSONObject.optInt("rto");
            this.f4641e = jSONObject.optInt(InteractOption.ACTION_RETRY);
            this.f4642f = jSONObject.optInt("heartbeat");
            this.f4644h = jSONObject.optString("publickey");
            this.f4643g = jSONObject.optString("rtt");
            this.f4645i = "mp".equalsIgnoreCase(jSONObject.optString("path")) ? 1 : 0;
        }
    }

    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f4646a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f4647b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f4648c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public String f4649d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public String f4650e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f4651f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f4652g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public long f4653h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public boolean f4654i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public HashMap<String, Boolean> f4655j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public i[] f4656k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public int f4657l;
    }

    public static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f4658a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f4659b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f4660c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final String f4661d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final String f4662e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final String[] f4663f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final String[] f4664g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final a[] f4665h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final j[] f4666i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final boolean f4667j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final boolean f4668k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public final long f4669l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public final boolean f4670m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public final HashMap<String, Boolean> f4671n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public final int f4672o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public final String f4673p;

        public e(JSONObject jSONObject) {
            boolean zD;
            this.f4658a = jSONObject.optString("host");
            this.f4659b = jSONObject.optInt(RemoteMessageConst.TTL);
            this.f4660c = jSONObject.optString("safeAisles");
            this.f4661d = jSONObject.optString("cname", null);
            this.f4662e = jSONObject.optString(kg0.a.PARA_FROM_UNIT, null);
            this.f4667j = jSONObject.optInt("clear") == 1;
            this.f4668k = jSONObject.optBoolean("effectNow");
            this.f4669l = jSONObject.optLong("version");
            this.f4672o = jSONObject.optInt("um");
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("ips");
            this.f4673p = jSONObject.optString("netDetectSorted");
            if (jSONArrayOptJSONArray != null) {
                int length = jSONArrayOptJSONArray.length();
                this.f4663f = new String[length];
                zD = false;
                for (int i12 = 0; i12 < length; i12++) {
                    String strOptString = jSONArrayOptJSONArray.optString(i12);
                    if (!zD) {
                        zD = s3.b.d(strOptString);
                    }
                    this.f4663f[i12] = strOptString;
                }
            } else {
                this.f4663f = null;
                zD = false;
            }
            this.f4670m = zD;
            JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("sips");
            if (jSONArrayOptJSONArray2 == null || jSONArrayOptJSONArray2.length() <= 0) {
                this.f4664g = null;
            } else {
                int length2 = jSONArrayOptJSONArray2.length();
                this.f4664g = new String[length2];
                for (int i13 = 0; i13 < length2; i13++) {
                    this.f4664g[i13] = jSONArrayOptJSONArray2.optString(i13);
                }
            }
            JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray("aisles");
            if (jSONArrayOptJSONArray3 != null) {
                int length3 = jSONArrayOptJSONArray3.length();
                this.f4665h = new a[length3];
                for (int i14 = 0; i14 < length3; i14++) {
                    this.f4665h[i14] = new a(this.f4662e, jSONArrayOptJSONArray3.optJSONObject(i14));
                }
            } else {
                this.f4665h = null;
            }
            JSONArray jSONArrayOptJSONArray4 = jSONObject.optJSONArray("strategies");
            if (jSONArrayOptJSONArray4 == null || jSONArrayOptJSONArray4.length() <= 0) {
                this.f4666i = null;
            } else {
                int length4 = jSONArrayOptJSONArray4.length();
                this.f4666i = new j[length4];
                for (int i15 = 0; i15 < length4; i15++) {
                    this.f4666i[i15] = new j(this.f4662e, jSONArrayOptJSONArray4.optJSONObject(i15));
                }
            }
            String strOptString2 = jSONObject.optString("abStrategy");
            if (TextUtils.isEmpty(strOptString2)) {
                this.f4671n = null;
                return;
            }
            this.f4671n = new HashMap<>();
            String[] strArrSplit = strOptString2.split(",");
            if (strArrSplit == null || strArrSplit.length <= 0) {
                return;
            }
            for (String str : strArrSplit) {
                String[] strArrSplit2 = str.split("=");
                if (strArrSplit2 != null && strArrSplit2.length == 2) {
                    try {
                        this.f4671n.put(strArrSplit2[0], Boolean.valueOf(Integer.parseInt(strArrSplit2[1]) == 1));
                    } catch (Exception unused) {
                    }
                }
            }
        }
    }

    public static class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f4674a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final j[] f4675b;

        public f(JSONObject jSONObject) {
            this.f4674a = jSONObject.optString("host");
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("strategies");
            if (jSONArrayOptJSONArray == null) {
                this.f4675b = null;
                return;
            }
            int length = jSONArrayOptJSONArray.length();
            this.f4675b = new j[length];
            for (int i12 = 0; i12 < length; i12++) {
                this.f4675b[i12] = new j(null, jSONArrayOptJSONArray.optJSONObject(i12));
            }
        }
    }

    public static class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f4676a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final e[] f4677b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final d[] f4678c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final f[] f4679d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f4680e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f4681f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f4682g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final String f4683h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final String f4684i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final String f4685j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final boolean f4686k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public final boolean f4687l;

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r3v0 */
        /* JADX WARN: Type inference failed for: r3v5, types: [anet.channel.strategy.q$i[], java.lang.String] */
        /* JADX WARN: Type inference failed for: r3v8 */
        public g(JSONObject jSONObject) throws JSONException {
            int i12;
            d[] dVarArr;
            char c12;
            char c13;
            JSONArray jSONArray;
            int i13;
            this.f4676a = jSONObject.optString("ip");
            ?? r6 = 0;
            jSONObject.optString(CommonConstant.KEY_UID, null);
            this.f4680e = jSONObject.optInt("cv");
            this.f4681f = jSONObject.optInt("fcl");
            this.f4682g = jSONObject.optInt("fct");
            String strOptString = jSONObject.optString("netDetectKey");
            this.f4684i = strOptString;
            this.f4685j = jSONObject.optString(AmdcPushHandlerService.KEY_ALLOW_SAMPLING);
            boolean zOptBoolean = jSONObject.optBoolean("netDetectUpdate", false);
            this.f4686k = zOptBoolean;
            boolean zOptBoolean2 = jSONObject.optBoolean("policyRace", false);
            this.f4687l = zOptBoolean2;
            int i14 = 1;
            ALog.f("awcn.StrategyResultParser", "netDetect ", null, "netDetectKey", strOptString, "netDetectUpdate", Boolean.valueOf(zOptBoolean), "policyRace", Boolean.valueOf(zOptBoolean2));
            if (anet.channel.b.v()) {
                this.f4683h = jSONObject.optString("accessPoint");
            } else {
                String strC = r3.a.c().c(jSONObject.optString("secData"));
                if (strC != null) {
                    this.f4683h = new JSONObject(strC).optString("accessPoint");
                } else {
                    this.f4683h = null;
                }
            }
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(BaseMonitor.COUNT_POINT_DNS);
            if (jSONArrayOptJSONArray != null) {
                int length = jSONArrayOptJSONArray.length();
                if (anet.channel.b.k1()) {
                    this.f4678c = new d[length];
                    int i15 = 0;
                    while (i15 < length) {
                        d[] dVarArr2 = this.f4678c;
                        JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i15);
                        d dVar = new d();
                        dVar.f4646a = jSONObjectOptJSONObject.optString("host");
                        dVar.f4647b = jSONObjectOptJSONObject.optInt(RemoteMessageConst.TTL);
                        dVar.f4648c = jSONObjectOptJSONObject.optString("safeAisles");
                        dVar.f4649d = jSONObjectOptJSONObject.optString("cname", r6);
                        dVar.f4650e = jSONObjectOptJSONObject.optString(kg0.a.PARA_FROM_UNIT, r6);
                        dVar.f4651f = jSONObjectOptJSONObject.optInt("clear") == i14;
                        dVar.f4652g = jSONObjectOptJSONObject.optBoolean("effectNow");
                        dVar.f4653h = jSONObjectOptJSONObject.optLong("version");
                        dVar.f4657l = jSONObjectOptJSONObject.optInt("um");
                        JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray("servers");
                        if (jSONArrayOptJSONArray2 != null) {
                            int length2 = jSONArrayOptJSONArray2.length();
                            dVar.f4656k = new i[length2];
                            int i16 = 0;
                            while (i16 < length2) {
                                i[] iVarArr = dVar.f4656k;
                                JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray2.optJSONObject(i16);
                                i iVar = new i();
                                String str = "channels";
                                JSONArray jSONArrayOptJSONArray3 = jSONObjectOptJSONObject2.optJSONArray("channels");
                                if (jSONArrayOptJSONArray3 != null) {
                                    int length3 = jSONArrayOptJSONArray3.length();
                                    iVar.f4689a = new b[length3];
                                    int i17 = 0;
                                    while (i17 < length3) {
                                        iVar.f4689a[i17] = new b(jSONArrayOptJSONArray3.optJSONObject(i17));
                                        i17++;
                                        length3 = length3;
                                        jSONArrayOptJSONArray2 = jSONArrayOptJSONArray2;
                                    }
                                    jSONArray = jSONArrayOptJSONArray2;
                                } else {
                                    jSONArray = jSONArrayOptJSONArray2;
                                    iVar.f4689a = null;
                                }
                                JSONArray jSONArrayOptJSONArray4 = jSONObjectOptJSONObject2.optJSONArray("proxies");
                                if (jSONArrayOptJSONArray4 != null) {
                                    int length4 = jSONArrayOptJSONArray4.length();
                                    iVar.f4690b = new h[length4];
                                    int i18 = 0;
                                    while (i18 < length4) {
                                        h[] hVarArr = iVar.f4690b;
                                        int i19 = length4;
                                        JSONObject jSONObjectOptJSONObject3 = jSONArrayOptJSONArray4.optJSONObject(i18);
                                        h hVar = new h();
                                        JSONArray jSONArrayOptJSONArray5 = jSONObjectOptJSONObject3.optJSONArray(str);
                                        if (jSONArrayOptJSONArray5 != null) {
                                            int length5 = jSONArrayOptJSONArray5.length();
                                            hVar.f4688a = new b[length5];
                                            int i22 = 0;
                                            while (i22 < length5) {
                                                hVar.f4688a[i22] = new b(jSONArrayOptJSONArray5.optJSONObject(i22));
                                                i22++;
                                                length5 = length5;
                                                i18 = i18;
                                            }
                                            i13 = i18;
                                        } else {
                                            i13 = i18;
                                            hVar.f4688a = null;
                                        }
                                        hVarArr[i13] = hVar;
                                        i18 = i13 + 1;
                                        length4 = i19;
                                        jSONArrayOptJSONArray4 = jSONArrayOptJSONArray4;
                                        str = str;
                                    }
                                } else {
                                    iVar.f4690b = null;
                                }
                                JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject2.optJSONObject("labels");
                                if (jSONObjectOptJSONObject4 != null) {
                                    iVar.f4691c = "bgp-static".equalsIgnoreCase(jSONObjectOptJSONObject4.optString("networkRouteProtocolType"));
                                }
                                iVarArr[i16] = iVar;
                                i16++;
                                i15 = i15;
                                dVarArr2 = dVarArr2;
                                jSONArrayOptJSONArray2 = jSONArray;
                            }
                            i12 = i15;
                            dVarArr = dVarArr2;
                            c12 = 0;
                            c13 = 1;
                        } else {
                            i12 = i15;
                            dVarArr = dVarArr2;
                            c12 = 0;
                            c13 = 1;
                            dVar.f4656k = r6;
                        }
                        if (dVar.f4656k != null) {
                            int i23 = 0;
                            while (true) {
                                i[] iVarArr2 = dVar.f4656k;
                                if (i23 >= iVarArr2.length) {
                                    break;
                                }
                                b[] bVarArr = iVarArr2[i23].f4689a;
                                if (bVarArr != null && bVarArr.length > 0) {
                                    b bVar = bVarArr[c12];
                                    dVar.f4654i = bVar != null ? bVar.f4636c : false;
                                }
                                i23++;
                            }
                        }
                        String strOptString2 = jSONObjectOptJSONObject.optString("abStrategy");
                        if (TextUtils.isEmpty(strOptString2)) {
                            dVar.f4655j = null;
                        } else {
                            dVar.f4655j = new HashMap<>();
                            String[] strArrSplit = strOptString2.split(",");
                            if (strArrSplit != null && strArrSplit.length > 0) {
                                for (String str2 : strArrSplit) {
                                    String[] strArrSplit2 = str2.split("=");
                                    if (strArrSplit2 != null && strArrSplit2.length == 2) {
                                        try {
                                            dVar.f4655j.put(strArrSplit2[c12], Boolean.valueOf(Integer.parseInt(strArrSplit2[c13]) == 1));
                                        } catch (Exception unused) {
                                        }
                                    }
                                    c13 = 1;
                                }
                            }
                        }
                        dVarArr[i12] = dVar;
                        i15 = i12 + 1;
                        i14 = 1;
                        r6 = 0;
                    }
                } else {
                    this.f4677b = new e[length];
                    for (int i24 = 0; i24 < length; i24++) {
                        this.f4677b[i24] = new e(jSONArrayOptJSONArray.optJSONObject(i24));
                    }
                }
            } else {
                this.f4677b = null;
                this.f4678c = null;
            }
            JSONArray jSONArrayOptJSONArray6 = jSONObject.optJSONArray("hrTask");
            if (jSONArrayOptJSONArray6 == null) {
                this.f4679d = null;
                return;
            }
            int length6 = jSONArrayOptJSONArray6.length();
            this.f4679d = new f[length6];
            for (int i25 = 0; i25 < length6; i25++) {
                this.f4679d[i25] = new f(jSONArrayOptJSONArray6.optJSONObject(i25));
            }
        }
    }

    public static class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public b[] f4688a;
    }

    public static class i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public b[] f4689a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public h[] f4690b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f4691c;
    }

    public static class j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f4692a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final a f4693b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f4694c;

        public j(String str, JSONObject jSONObject) {
            this.f4692a = jSONObject.optString("ip");
            this.f4694c = jSONObject.optString("path");
            this.f4693b = new a(str, jSONObject);
        }
    }

    public static g a(JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1716639677")) {
            return (g) iSurgeon.surgeon$dispatch("1716639677", new Object[]{jSONObject});
        }
        try {
            return new g(jSONObject);
        } catch (Exception e12) {
            ALog.d("awcn.StrategyResultParser", "Parse HttpDns response failed.", null, e12, "JSON Content", jSONObject.toString());
            return null;
        }
    }
}
