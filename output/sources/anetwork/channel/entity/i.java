package anetwork.channel.entity;

import android.taobao.windvane.jsbridge.utils.WVUtils;
import anet.channel.SessionCenter;
import anet.channel.statist.RequestStatistic;
import anet.channel.util.ALog;
import anetwork.channel.aidl.ParcelableRequest;
import com.taobao.analysis.v3.Constants;
import com.taobao.orange.OConstant;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import u3.q;
import u3.s;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ParcelableRequest f4872a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public l3.c f4873b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f4875d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f4876e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f4879h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final RequestStatistic f4880i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f4881j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f4882k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f4883l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f4884m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f4885n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final boolean f4886o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final String f4887p;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f4874c = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f4877f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f4878g = 0;

    /* JADX WARN: Code duplicated, block: B:42:0x0132  */
    public i(ParcelableRequest parcelableRequest, int i12, boolean z12) {
        int iIntValue;
        boolean z13;
        this.f4873b = null;
        this.f4875d = 0;
        this.f4876e = 0;
        if (parcelableRequest == null) {
            throw new IllegalArgumentException("request is null");
        }
        this.f4872a = parcelableRequest;
        this.f4885n = i12;
        this.f4886o = z12;
        String strA = c4.a.a(parcelableRequest.seqNo, i12 == 0 ? "HTTP" : "DGRD");
        this.f4884m = strA;
        int iD = parcelableRequest.connectTimeout;
        iD = iD <= 0 ? (int) (s.d() * 12000.0f) : iD;
        this.f4881j = iD;
        int iD2 = parcelableRequest.readTimeout;
        iD2 = iD2 <= 0 ? (int) (s.d() * 12000.0f) : iD2;
        this.f4882k = iD2;
        int i13 = parcelableRequest.retryTime;
        i13 = (i13 < 0 || i13 > 3) ? 2 : i13;
        this.f4875d = i13;
        u3.i iVarB = u3.i.b(parcelableRequest.url);
        if (iVarB == null) {
            throw new IllegalArgumentException("url is invalid. url=" + parcelableRequest.url);
        }
        if (!w3.b.f71839a) {
            ALog.f("anet.RequestConfig", "request ssl disabled.", strA, new Object[0]);
            iVarB.f70289h = true;
            if (!OConstant.HTTP.equals(iVarB.f70282a)) {
                iVarB.f70282a = OConstant.HTTP;
                String str = iVarB.f70286e;
                iVarB.f70286e = q.b(OConstant.HTTP, Constants.Symbol.COLON, str.substring(str.indexOf(WVUtils.URL_SEPARATOR)));
            }
        } else if ("false".equalsIgnoreCase(parcelableRequest.getExtProperty("EnableSchemeReplace"))) {
            iVarB.f70289h = true;
        }
        RequestStatistic requestStatistic = new RequestStatistic(iVarB.f70283b, String.valueOf(parcelableRequest.bizId));
        this.f4880i = requestStatistic;
        if (anet.channel.b.Z0() && anet.channel.b.A0(iVarB)) {
            this.f4876e = 0;
            this.f4879h = false;
            int iL = anet.channel.b.l(iVarB);
            this.f4883l = iL;
            ALog.f("anet.RequestConfig", "use fast timeout", iVarB.f70288g, "host", iVarB.f70283b, "requestTimeout", Integer.valueOf(iL));
        } else {
            if (u3.a.i()) {
                String unionHostAndPath = SessionCenter.getUnionHostAndPath(iVarB);
                if (anet.channel.b.y0(iVarB)) {
                    ALog.f("anet.NetworkConfigCenter", "getMaxLongLinkRetryTimes in black list", null, "maxRetryTimes", 0, "httpUrl", iVarB);
                    iIntValue = 0;
                } else {
                    if (unionHostAndPath != null) {
                        ConcurrentHashMap<String, Integer> concurrentHashMap = w3.b.O;
                        if (concurrentHashMap.containsKey(unionHostAndPath)) {
                            iIntValue = concurrentHashMap.get(unionHostAndPath).intValue();
                        } else {
                            iIntValue = 0;
                        }
                    } else {
                        iIntValue = 0;
                    }
                    ALog.f("anet.NetworkConfigCenter", "getMaxLongLinkRetryTimes", null, "host", unionHostAndPath, "maxLongLinkRetryTime", Integer.valueOf(iIntValue));
                    if (iIntValue < 0 || iIntValue > 3) {
                        iIntValue = 1;
                    }
                }
            } else {
                iIntValue = 0;
            }
            this.f4876e = iIntValue;
            if (!anet.channel.b.J0()) {
                z13 = false;
            } else if (anet.channel.b.y0(iVarB)) {
                ALog.f("anet.NetworkConfigCenter", "isRetryOnlyLongLink in black list", null, "httpUrl", iVarB);
                z13 = false;
            } else {
                String unionHostAndPath2 = SessionCenter.getUnionHostAndPath(iVarB);
                boolean zContains = w3.b.P.contains(unionHostAndPath2);
                ALog.f("anet.NetworkConfigCenter", "isRetryOnlyLongLink", null, "host", unionHostAndPath2, "result", Boolean.valueOf(zContains));
                z13 = zContains;
            }
            this.f4879h = z13;
            this.f4883l = -1;
        }
        requestStatistic.url = iVarB.f70287f;
        requestStatistic.maxRetryTime = i13;
        requestStatistic.maxLongLinkRetryTime = this.f4876e;
        requestStatistic.retryOnlyLongLink = this.f4879h;
        requestStatistic.connTimeoutInterval = iD;
        requestStatistic.socketTimeoutInterval = iD2;
        requestStatistic.httpMethod = parcelableRequest.method;
        requestStatistic.isPowerSave = com.google.android.play.core.splitinstall.internal.q.d();
        Map<String, String> map = parcelableRequest.headers;
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                if (entry != null && "Referer".equalsIgnoreCase(entry.getKey())) {
                    this.f4880i.pageReferer = entry.getValue();
                    break;
                }
            }
        }
        this.f4873b = a(iVarB);
        Map<String, String> map2 = parcelableRequest.headers;
        this.f4887p = map2 != null ? map2.get("f-refer") : null;
    }

    public final l3.c a(u3.i iVar) {
        l3.c.a aVar = new l3.c.a();
        aVar.f60479a = iVar;
        aVar.f60480b = null;
        ParcelableRequest parcelableRequest = this.f4872a;
        aVar.d(parcelableRequest.method);
        aVar.f60485g = parcelableRequest.bodyEntry;
        int i12 = this.f4882k;
        if (i12 > 0) {
            aVar.f60492n = i12;
        }
        int i13 = this.f4881j;
        if (i13 > 0) {
            aVar.f60491m = i13;
        }
        int i14 = this.f4883l;
        if (i14 > 0) {
            aVar.f60493o = i14;
        }
        aVar.f60486h = parcelableRequest.allowRedirect;
        aVar.f60487i = this.f4874c;
        aVar.f60489k = parcelableRequest.bizId;
        aVar.f60490l = this.f4884m;
        aVar.f60494p = this.f4880i;
        aVar.f60483e = parcelableRequest.params;
        aVar.f60480b = null;
        String str = parcelableRequest.charset;
        if (str != null) {
            aVar.f60484f = str;
            aVar.f60480b = null;
        }
        String str2 = iVar.f70283b;
        boolean z12 = !s3.b.c(str2);
        if (str2.length() > 2 && str2.charAt(0) == '[' && str2.charAt(str2.length() - 1) == ']' && s3.b.d(str2.substring(1, str2.length() - 1))) {
            z12 = false;
        }
        HashMap map = new HashMap();
        Map<String, String> map2 = parcelableRequest.headers;
        if (map2 != null) {
            for (Map.Entry<String, String> entry : map2.entrySet()) {
                String key = entry.getKey();
                if (!"Host".equalsIgnoreCase(key) && !":host".equalsIgnoreCase(key)) {
                    boolean zEqualsIgnoreCase = MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES.equalsIgnoreCase(parcelableRequest.getExtProperty("KeepCustomCookie"));
                    if (!"Cookie".equalsIgnoreCase(key) || zEqualsIgnoreCase) {
                        map.put(key, entry.getValue());
                    }
                } else if (!z12) {
                    map.put("Host", entry.getValue());
                }
            }
        }
        aVar.f60482d.clear();
        aVar.f60482d.putAll(map);
        return aVar.b();
    }

    public final Map<String, String> b() {
        return Collections.unmodifiableMap(this.f4873b.f60465f);
    }

    public final String c() {
        return this.f4873b.f60461b.f70286e;
    }

    public final boolean d() {
        return this.f4877f < this.f4875d + (u3.a.i() ? this.f4876e : 0);
    }

    public final boolean e() {
        return !"false".equalsIgnoreCase(this.f4872a.getExtProperty("EnableCookie"));
    }
}
