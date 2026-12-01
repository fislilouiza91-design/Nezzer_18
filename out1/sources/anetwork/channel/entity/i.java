package anetwork.channel.entity;

import android.taobao.windvane.jsbridge.utils.WVUtils;
import anet.channel.SessionCenter;
import anet.channel.statist.RequestStatistic;
import anet.channel.util.ALog;
import anetwork.channel.aidl.ParcelableRequest;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import u3.q;
import u3.s;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ParcelableRequest f4330a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public l3.c f4331b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f4333d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f4334e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f4337h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final RequestStatistic f4338i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f4339j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f4340k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f4341l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f4342m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f4343n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final boolean f4344o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final String f4345p;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f4332c = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f4335f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f4336g = 0;

    /* JADX WARN: Code duplicated, block: B:42:0x0132  */
    public i(ParcelableRequest parcelableRequest, int i10, boolean z10) {
        int iIntValue;
        boolean z11;
        this.f4331b = null;
        this.f4333d = 0;
        this.f4334e = 0;
        if (parcelableRequest == null) {
            throw new IllegalArgumentException("request is null");
        }
        this.f4330a = parcelableRequest;
        this.f4343n = i10;
        this.f4344o = z10;
        String strA = c4.a.a(parcelableRequest.seqNo, i10 == 0 ? "HTTP" : "DGRD");
        this.f4342m = strA;
        int iD = parcelableRequest.connectTimeout;
        iD = iD <= 0 ? (int) (s.d() * 12000.0f) : iD;
        this.f4339j = iD;
        int iD2 = parcelableRequest.readTimeout;
        iD2 = iD2 <= 0 ? (int) (s.d() * 12000.0f) : iD2;
        this.f4340k = iD2;
        int i11 = parcelableRequest.retryTime;
        i11 = (i11 < 0 || i11 > 3) ? 2 : i11;
        this.f4333d = i11;
        u3.i iVarB = u3.i.b(parcelableRequest.url);
        if (iVarB == null) {
            throw new IllegalArgumentException("url is invalid. url=" + parcelableRequest.url);
        }
        if (!w3.b.f16707a) {
            ALog.f("anet.RequestConfig", "request ssl disabled.", strA, new Object[0]);
            iVarB.f16362h = true;
            if (!"http".equals(iVarB.f16355a)) {
                iVarB.f16355a = "http";
                String str = iVarB.f16359e;
                iVarB.f16359e = q.b("http", ":", str.substring(str.indexOf(WVUtils.URL_SEPARATOR)));
            }
        } else if ("false".equalsIgnoreCase(parcelableRequest.getExtProperty("EnableSchemeReplace"))) {
            iVarB.f16362h = true;
        }
        RequestStatistic requestStatistic = new RequestStatistic(iVarB.f16356b, String.valueOf(parcelableRequest.bizId));
        this.f4338i = requestStatistic;
        if (anet.channel.b.Z0() && anet.channel.b.A0(iVarB)) {
            this.f4334e = 0;
            this.f4337h = false;
            int iL = anet.channel.b.l(iVarB);
            this.f4341l = iL;
            ALog.f("anet.RequestConfig", "use fast timeout", iVarB.f16361g, "host", iVarB.f16356b, "requestTimeout", Integer.valueOf(iL));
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
            this.f4334e = iIntValue;
            if (!anet.channel.b.J0()) {
                z11 = false;
            } else if (anet.channel.b.y0(iVarB)) {
                ALog.f("anet.NetworkConfigCenter", "isRetryOnlyLongLink in black list", null, "httpUrl", iVarB);
                z11 = false;
            } else {
                String unionHostAndPath2 = SessionCenter.getUnionHostAndPath(iVarB);
                boolean zContains = w3.b.P.contains(unionHostAndPath2);
                ALog.f("anet.NetworkConfigCenter", "isRetryOnlyLongLink", null, "host", unionHostAndPath2, "result", Boolean.valueOf(zContains));
                z11 = zContains;
            }
            this.f4337h = z11;
            this.f4341l = -1;
        }
        requestStatistic.url = iVarB.f16360f;
        requestStatistic.maxRetryTime = i11;
        requestStatistic.maxLongLinkRetryTime = this.f4334e;
        requestStatistic.retryOnlyLongLink = this.f4337h;
        requestStatistic.connTimeoutInterval = iD;
        requestStatistic.socketTimeoutInterval = iD2;
        requestStatistic.httpMethod = parcelableRequest.method;
        requestStatistic.isPowerSave = com.google.android.play.core.splitinstall.internal.q.d();
        Map<String, String> map = parcelableRequest.headers;
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                if (entry != null && "Referer".equalsIgnoreCase(entry.getKey())) {
                    this.f4338i.pageReferer = entry.getValue();
                    break;
                }
            }
        }
        this.f4331b = a(iVarB);
        Map<String, String> map2 = parcelableRequest.headers;
        this.f4345p = map2 != null ? map2.get("f-refer") : null;
    }

    public final l3.c a(u3.i iVar) {
        l3.c.a aVar = new l3.c.a();
        aVar.f14531a = iVar;
        aVar.f14532b = null;
        ParcelableRequest parcelableRequest = this.f4330a;
        aVar.d(parcelableRequest.method);
        aVar.f14537g = parcelableRequest.bodyEntry;
        int i10 = this.f4340k;
        if (i10 > 0) {
            aVar.f14544n = i10;
        }
        int i11 = this.f4339j;
        if (i11 > 0) {
            aVar.f14543m = i11;
        }
        int i12 = this.f4341l;
        if (i12 > 0) {
            aVar.f14545o = i12;
        }
        aVar.f14538h = parcelableRequest.allowRedirect;
        aVar.f14539i = this.f4332c;
        aVar.f14541k = parcelableRequest.bizId;
        aVar.f14542l = this.f4342m;
        aVar.f14546p = this.f4338i;
        aVar.f14535e = parcelableRequest.params;
        aVar.f14532b = null;
        String str = parcelableRequest.charset;
        if (str != null) {
            aVar.f14536f = str;
            aVar.f14532b = null;
        }
        String str2 = iVar.f16356b;
        boolean z10 = !s3.b.c(str2);
        if (str2.length() > 2 && str2.charAt(0) == '[' && str2.charAt(str2.length() - 1) == ']' && s3.b.d(str2.substring(1, str2.length() - 1))) {
            z10 = false;
        }
        HashMap map = new HashMap();
        Map<String, String> map2 = parcelableRequest.headers;
        if (map2 != null) {
            for (Map.Entry<String, String> entry : map2.entrySet()) {
                String key = entry.getKey();
                if (!"Host".equalsIgnoreCase(key) && !":host".equalsIgnoreCase(key)) {
                    boolean zEqualsIgnoreCase = "true".equalsIgnoreCase(parcelableRequest.getExtProperty("KeepCustomCookie"));
                    if (!"Cookie".equalsIgnoreCase(key) || zEqualsIgnoreCase) {
                        map.put(key, entry.getValue());
                    }
                } else if (!z10) {
                    map.put("Host", entry.getValue());
                }
            }
        }
        aVar.f14534d.clear();
        aVar.f14534d.putAll(map);
        return aVar.b();
    }

    public final Map<String, String> b() {
        return Collections.unmodifiableMap(this.f4331b.f14517f);
    }

    public final String c() {
        return this.f4331b.f14513b.f16359e;
    }

    public final boolean d() {
        return this.f4335f < this.f4333d + (u3.a.i() ? this.f4334e : 0);
    }

    public final boolean e() {
        return !"false".equalsIgnoreCase(this.f4330a.getExtProperty("EnableCookie"));
    }
}
