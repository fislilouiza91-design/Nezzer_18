package anet.channel.strategy;

import android.text.TextUtils;
import anet.channel.util.ALog;
import com.aidc.netdetect.accs.AmdcPushHandlerService;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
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
        public final int f4081a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f4082b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f4083c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f4084d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f4085e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f4086f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final String f4087g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final String f4088h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final int f4089i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final String f4090j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final ConcurrentHashMap f4091k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public final String f4092l;

        public a(String str, JSONObject jSONObject) {
            JSONObject jSONObjectOptJSONObject;
            this.f4081a = jSONObject.optInt("port");
            this.f4082b = jSONObject.optString("protocol");
            this.f4083c = jSONObject.optInt("cto");
            this.f4084d = jSONObject.optInt("rto");
            this.f4085e = jSONObject.optInt("retry");
            this.f4086f = jSONObject.optInt("heartbeat");
            this.f4087g = jSONObject.optString("rtt", CodeInputView.EMPTY_TEXT);
            this.f4088h = jSONObject.optString("publickey");
            this.f4089i = "mp".equalsIgnoreCase(jSONObject.optString("path")) ? 1 : 0;
            this.f4090j = jSONObject.optString("cdnType");
            this.f4092l = str;
            if (!anet.channel.b.x() || (jSONObjectOptJSONObject = jSONObject.optJSONObject("addonHeaders")) == null) {
                return;
            }
            this.f4091k = new ConcurrentHashMap();
            Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
            while (itKeys.hasNext()) {
                try {
                    String next = itKeys.next();
                    this.f4091k.put(next, String.valueOf(jSONObjectOptJSONObject.get(next)));
                } catch (JSONException unused) {
                }
            }
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String[] f4093a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final c[] f4094b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f4095c;

        public b(JSONObject jSONObject) {
            this.f4095c = false;
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("ips");
            if (jSONArrayOptJSONArray != null) {
                int length = jSONArrayOptJSONArray.length();
                this.f4093a = new String[length];
                for (int i10 = 0; i10 < length; i10++) {
                    this.f4093a[i10] = jSONArrayOptJSONArray.optString(i10);
                    if (s3.b.d(this.f4093a[i10])) {
                        this.f4095c = true;
                    }
                }
            } else {
                this.f4093a = null;
            }
            JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("attributes");
            if (jSONArrayOptJSONArray2 == null) {
                this.f4094b = null;
                return;
            }
            int length2 = jSONArrayOptJSONArray2.length();
            this.f4094b = new c[length2];
            for (int i11 = 0; i11 < length2; i11++) {
                this.f4094b[i11] = new c(jSONArrayOptJSONArray2.optJSONObject(i11));
            }
        }
    }

    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f4096a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f4097b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f4098c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f4099d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f4100e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f4101f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final String f4102g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final String f4103h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final int f4104i;

        public c(JSONObject jSONObject) {
            this.f4096a = jSONObject.optInt("port");
            this.f4097b = jSONObject.optString("protocol");
            this.f4098c = jSONObject.optInt("cto");
            this.f4099d = jSONObject.optInt("rto");
            this.f4100e = jSONObject.optInt("retry");
            this.f4101f = jSONObject.optInt("heartbeat");
            this.f4103h = jSONObject.optString("publickey");
            this.f4102g = jSONObject.optString("rtt");
            this.f4104i = "mp".equalsIgnoreCase(jSONObject.optString("path")) ? 1 : 0;
        }
    }

    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f4105a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f4106b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f4107c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public String f4108d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public String f4109e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f4110f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f4111g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public long f4112h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public boolean f4113i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public HashMap<String, Boolean> f4114j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public i[] f4115k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public int f4116l;
    }

    public static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f4117a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f4118b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f4119c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final String f4120d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final String f4121e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final String[] f4122f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final String[] f4123g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final a[] f4124h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final j[] f4125i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final boolean f4126j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final boolean f4127k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public final long f4128l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public final boolean f4129m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public final HashMap<String, Boolean> f4130n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public final int f4131o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public final String f4132p;

        public e(JSONObject jSONObject) {
            boolean zD;
            this.f4117a = jSONObject.optString("host");
            this.f4118b = jSONObject.optInt("ttl");
            this.f4119c = jSONObject.optString("safeAisles");
            this.f4120d = jSONObject.optString("cname", null);
            this.f4121e = jSONObject.optString("unit", null);
            this.f4126j = jSONObject.optInt("clear") == 1;
            this.f4127k = jSONObject.optBoolean("effectNow");
            this.f4128l = jSONObject.optLong("version");
            this.f4131o = jSONObject.optInt("um");
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("ips");
            this.f4132p = jSONObject.optString("netDetectSorted");
            if (jSONArrayOptJSONArray != null) {
                int length = jSONArrayOptJSONArray.length();
                this.f4122f = new String[length];
                zD = false;
                for (int i10 = 0; i10 < length; i10++) {
                    String strOptString = jSONArrayOptJSONArray.optString(i10);
                    if (!zD) {
                        zD = s3.b.d(strOptString);
                    }
                    this.f4122f[i10] = strOptString;
                }
            } else {
                this.f4122f = null;
                zD = false;
            }
            this.f4129m = zD;
            JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("sips");
            if (jSONArrayOptJSONArray2 == null || jSONArrayOptJSONArray2.length() <= 0) {
                this.f4123g = null;
            } else {
                int length2 = jSONArrayOptJSONArray2.length();
                this.f4123g = new String[length2];
                for (int i11 = 0; i11 < length2; i11++) {
                    this.f4123g[i11] = jSONArrayOptJSONArray2.optString(i11);
                }
            }
            JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray("aisles");
            if (jSONArrayOptJSONArray3 != null) {
                int length3 = jSONArrayOptJSONArray3.length();
                this.f4124h = new a[length3];
                for (int i12 = 0; i12 < length3; i12++) {
                    this.f4124h[i12] = new a(this.f4121e, jSONArrayOptJSONArray3.optJSONObject(i12));
                }
            } else {
                this.f4124h = null;
            }
            JSONArray jSONArrayOptJSONArray4 = jSONObject.optJSONArray("strategies");
            if (jSONArrayOptJSONArray4 == null || jSONArrayOptJSONArray4.length() <= 0) {
                this.f4125i = null;
            } else {
                int length4 = jSONArrayOptJSONArray4.length();
                this.f4125i = new j[length4];
                for (int i13 = 0; i13 < length4; i13++) {
                    this.f4125i[i13] = new j(this.f4121e, jSONArrayOptJSONArray4.optJSONObject(i13));
                }
            }
            String strOptString2 = jSONObject.optString("abStrategy");
            if (TextUtils.isEmpty(strOptString2)) {
                this.f4130n = null;
                return;
            }
            this.f4130n = new HashMap<>();
            String[] strArrSplit = strOptString2.split(",");
            if (strArrSplit == null || strArrSplit.length <= 0) {
                return;
            }
            for (String str : strArrSplit) {
                String[] strArrSplit2 = str.split("=");
                if (strArrSplit2 != null && strArrSplit2.length == 2) {
                    try {
                        this.f4130n.put(strArrSplit2[0], Boolean.valueOf(Integer.parseInt(strArrSplit2[1]) == 1));
                    } catch (Exception unused) {
                    }
                }
            }
        }
    }

    public static class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f4133a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final j[] f4134b;

        public f(JSONObject jSONObject) {
            this.f4133a = jSONObject.optString("host");
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("strategies");
            if (jSONArrayOptJSONArray == null) {
                this.f4134b = null;
                return;
            }
            int length = jSONArrayOptJSONArray.length();
            this.f4134b = new j[length];
            for (int i10 = 0; i10 < length; i10++) {
                this.f4134b[i10] = new j(null, jSONArrayOptJSONArray.optJSONObject(i10));
            }
        }
    }

    public static class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f4135a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final e[] f4136b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final d[] f4137c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final f[] f4138d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f4139e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f4140f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f4141g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final String f4142h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final String f4143i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final String f4144j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final boolean f4145k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public final boolean f4146l;

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r3v0 */
        /* JADX WARN: Type inference failed for: r3v5, types: [anet.channel.strategy.q$i[], java.lang.String] */
        /* JADX WARN: Type inference failed for: r3v8 */
        public g(JSONObject jSONObject) throws JSONException {
            int i10;
            d[] dVarArr;
            char c10;
            char c11;
            JSONArray jSONArray;
            int i11;
            this.f4135a = jSONObject.optString("ip");
            ?? r6 = 0;
            jSONObject.optString("uid", null);
            this.f4139e = jSONObject.optInt("cv");
            this.f4140f = jSONObject.optInt("fcl");
            this.f4141g = jSONObject.optInt("fct");
            String strOptString = jSONObject.optString("netDetectKey");
            this.f4143i = strOptString;
            this.f4144j = jSONObject.optString(AmdcPushHandlerService.KEY_ALLOW_SAMPLING);
            boolean zOptBoolean = jSONObject.optBoolean("netDetectUpdate", false);
            this.f4145k = zOptBoolean;
            boolean zOptBoolean2 = jSONObject.optBoolean("policyRace", false);
            this.f4146l = zOptBoolean2;
            int i12 = 1;
            ALog.f("awcn.StrategyResultParser", "netDetect ", null, "netDetectKey", strOptString, "netDetectUpdate", Boolean.valueOf(zOptBoolean), "policyRace", Boolean.valueOf(zOptBoolean2));
            if (anet.channel.b.v()) {
                this.f4142h = jSONObject.optString("accessPoint");
            } else {
                String strC = r3.a.c().c(jSONObject.optString("secData"));
                if (strC != null) {
                    this.f4142h = new JSONObject(strC).optString("accessPoint");
                } else {
                    this.f4142h = null;
                }
            }
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("dns");
            if (jSONArrayOptJSONArray != null) {
                int length = jSONArrayOptJSONArray.length();
                if (anet.channel.b.k1()) {
                    this.f4137c = new d[length];
                    int i13 = 0;
                    while (i13 < length) {
                        d[] dVarArr2 = this.f4137c;
                        JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i13);
                        d dVar = new d();
                        dVar.f4105a = jSONObjectOptJSONObject.optString("host");
                        dVar.f4106b = jSONObjectOptJSONObject.optInt("ttl");
                        dVar.f4107c = jSONObjectOptJSONObject.optString("safeAisles");
                        dVar.f4108d = jSONObjectOptJSONObject.optString("cname", r6);
                        dVar.f4109e = jSONObjectOptJSONObject.optString("unit", r6);
                        dVar.f4110f = jSONObjectOptJSONObject.optInt("clear") == i12;
                        dVar.f4111g = jSONObjectOptJSONObject.optBoolean("effectNow");
                        dVar.f4112h = jSONObjectOptJSONObject.optLong("version");
                        dVar.f4116l = jSONObjectOptJSONObject.optInt("um");
                        JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray("servers");
                        if (jSONArrayOptJSONArray2 != null) {
                            int length2 = jSONArrayOptJSONArray2.length();
                            dVar.f4115k = new i[length2];
                            int i14 = 0;
                            while (i14 < length2) {
                                i[] iVarArr = dVar.f4115k;
                                JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray2.optJSONObject(i14);
                                i iVar = new i();
                                String str = "channels";
                                JSONArray jSONArrayOptJSONArray3 = jSONObjectOptJSONObject2.optJSONArray("channels");
                                if (jSONArrayOptJSONArray3 != null) {
                                    int length3 = jSONArrayOptJSONArray3.length();
                                    iVar.f4148a = new b[length3];
                                    int i15 = 0;
                                    while (i15 < length3) {
                                        iVar.f4148a[i15] = new b(jSONArrayOptJSONArray3.optJSONObject(i15));
                                        i15++;
                                        length3 = length3;
                                        jSONArrayOptJSONArray2 = jSONArrayOptJSONArray2;
                                    }
                                    jSONArray = jSONArrayOptJSONArray2;
                                } else {
                                    jSONArray = jSONArrayOptJSONArray2;
                                    iVar.f4148a = null;
                                }
                                JSONArray jSONArrayOptJSONArray4 = jSONObjectOptJSONObject2.optJSONArray("proxies");
                                if (jSONArrayOptJSONArray4 != null) {
                                    int length4 = jSONArrayOptJSONArray4.length();
                                    iVar.f4149b = new h[length4];
                                    int i16 = 0;
                                    while (i16 < length4) {
                                        h[] hVarArr = iVar.f4149b;
                                        int i17 = length4;
                                        JSONObject jSONObjectOptJSONObject3 = jSONArrayOptJSONArray4.optJSONObject(i16);
                                        h hVar = new h();
                                        JSONArray jSONArrayOptJSONArray5 = jSONObjectOptJSONObject3.optJSONArray(str);
                                        if (jSONArrayOptJSONArray5 != null) {
                                            int length5 = jSONArrayOptJSONArray5.length();
                                            hVar.f4147a = new b[length5];
                                            int i18 = 0;
                                            while (i18 < length5) {
                                                hVar.f4147a[i18] = new b(jSONArrayOptJSONArray5.optJSONObject(i18));
                                                i18++;
                                                length5 = length5;
                                                i16 = i16;
                                            }
                                            i11 = i16;
                                        } else {
                                            i11 = i16;
                                            hVar.f4147a = null;
                                        }
                                        hVarArr[i11] = hVar;
                                        i16 = i11 + 1;
                                        length4 = i17;
                                        jSONArrayOptJSONArray4 = jSONArrayOptJSONArray4;
                                        str = str;
                                    }
                                } else {
                                    iVar.f4149b = null;
                                }
                                JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject2.optJSONObject("labels");
                                if (jSONObjectOptJSONObject4 != null) {
                                    iVar.f4150c = "bgp-static".equalsIgnoreCase(jSONObjectOptJSONObject4.optString("networkRouteProtocolType"));
                                }
                                iVarArr[i14] = iVar;
                                i14++;
                                i13 = i13;
                                dVarArr2 = dVarArr2;
                                jSONArrayOptJSONArray2 = jSONArray;
                            }
                            i10 = i13;
                            dVarArr = dVarArr2;
                            c10 = 0;
                            c11 = 1;
                        } else {
                            i10 = i13;
                            dVarArr = dVarArr2;
                            c10 = 0;
                            c11 = 1;
                            dVar.f4115k = r6;
                        }
                        if (dVar.f4115k != null) {
                            int i19 = 0;
                            while (true) {
                                i[] iVarArr2 = dVar.f4115k;
                                if (i19 >= iVarArr2.length) {
                                    break;
                                }
                                b[] bVarArr = iVarArr2[i19].f4148a;
                                if (bVarArr != null && bVarArr.length > 0) {
                                    b bVar = bVarArr[c10];
                                    dVar.f4113i = bVar != null ? bVar.f4095c : false;
                                }
                                i19++;
                            }
                        }
                        String strOptString2 = jSONObjectOptJSONObject.optString("abStrategy");
                        if (TextUtils.isEmpty(strOptString2)) {
                            dVar.f4114j = null;
                        } else {
                            dVar.f4114j = new HashMap<>();
                            String[] strArrSplit = strOptString2.split(",");
                            if (strArrSplit != null && strArrSplit.length > 0) {
                                for (String str2 : strArrSplit) {
                                    String[] strArrSplit2 = str2.split("=");
                                    if (strArrSplit2 != null && strArrSplit2.length == 2) {
                                        try {
                                            dVar.f4114j.put(strArrSplit2[c10], Boolean.valueOf(Integer.parseInt(strArrSplit2[c11]) == 1));
                                        } catch (Exception unused) {
                                        }
                                    }
                                    c11 = 1;
                                }
                            }
                        }
                        dVarArr[i10] = dVar;
                        i13 = i10 + 1;
                        i12 = 1;
                        r6 = 0;
                    }
                } else {
                    this.f4136b = new e[length];
                    for (int i20 = 0; i20 < length; i20++) {
                        this.f4136b[i20] = new e(jSONArrayOptJSONArray.optJSONObject(i20));
                    }
                }
            } else {
                this.f4136b = null;
                this.f4137c = null;
            }
            JSONArray jSONArrayOptJSONArray6 = jSONObject.optJSONArray("hrTask");
            if (jSONArrayOptJSONArray6 == null) {
                this.f4138d = null;
                return;
            }
            int length6 = jSONArrayOptJSONArray6.length();
            this.f4138d = new f[length6];
            for (int i21 = 0; i21 < length6; i21++) {
                this.f4138d[i21] = new f(jSONArrayOptJSONArray6.optJSONObject(i21));
            }
        }
    }

    public static class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public b[] f4147a;
    }

    public static class i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public b[] f4148a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public h[] f4149b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f4150c;
    }

    public static class j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f4151a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final a f4152b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f4153c;

        public j(String str, JSONObject jSONObject) {
            this.f4151a = jSONObject.optString("ip");
            this.f4153c = jSONObject.optString("path");
            this.f4152b = new a(str, jSONObject);
        }
    }

    public static g a(JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1716639677")) {
            return (g) iSurgeon.surgeon$dispatch("1716639677", new Object[]{jSONObject});
        }
        try {
            return new g(jSONObject);
        } catch (Exception e10) {
            ALog.d("awcn.StrategyResultParser", "Parse HttpDns response failed.", null, e10, "JSON Content", jSONObject.toString());
            return null;
        }
    }
}
