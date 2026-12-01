package kx1;

import android.taobao.windvane.extra.uc.m;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.braintreepayments.api.c3;
import com.taobao.analysis.scene.SceneIdentifier;
import com.taobao.orange.OConstant;
import com.taobao.phenix.builder.HttpLoaderBuilder;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;
import java.io.UnsupportedEncodingException;
import java.net.URL;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.mtop.common.MtopCallback$MtopCacheListener;
import mtopsdk.mtop.common.MtopNetworkProp;
import mtopsdk.mtop.domain.EnvModeEnum;
import mtopsdk.mtop.domain.MethodEnum;
import mtopsdk.mtop.intf.Mtop;
import mtopsdk.mtop.util.f;
import mtopsdk.network.domain.ParcelableRequestBodyImpl;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class c implements ix1.b {
    public c(@NonNull xx1.b bVar) {
    }

    /* JADX WARN: Code duplicated, block: B:133:0x02fa  */
    /* JADX WARN: Code duplicated, block: B:203:0x042f  */
    /* JADX WARN: Code duplicated, block: B:205:0x0446  */
    /* JADX WARN: Code duplicated, block: B:206:0x0449  */
    /* JADX WARN: Code duplicated, block: B:208:0x046f  */
    /* JADX WARN: Code duplicated, block: B:211:0x0477  */
    @Override // ix1.b
    public final String b(hx1.a aVar) throws UnsupportedEncodingException {
        MethodEnum methodEnum;
        String str;
        Iterator it;
        String str2;
        cy1.a aVarA;
        f fVar;
        String string;
        String str3;
        int i;
        MethodEnum methodEnum2;
        String str4;
        byte[] bytes;
        URL urlB;
        boolean z;
        int i2;
        byte[] bytes2;
        MtopNetworkProp mtopNetworkProp = aVar.d;
        tx1.a aVar2 = aVar.a.d;
        String str5 = aVar.h;
        cy1.a.C0066a c0066a = new cy1.a.C0066a();
        c0066a.e = str5;
        c0066a.q = mtopNetworkProp.reqContext;
        if (TextUtils.isEmpty(mtopNetworkProp.bizIdStr)) {
            c0066a.k = mtopNetworkProp.bizId;
        } else {
            c0066a.l = mtopNetworkProp.bizIdStr;
        }
        c0066a.m = mtopNetworkProp.pTraceId;
        int i3 = mtopNetworkProp.connTimeout;
        int i4 = mtopNetworkProp.socketTimeout;
        if (!tx1.c.q.i) {
            if (i3 == 0) {
                i3 = 10000;
            }
            if (i4 == 0) {
                i4 = HttpLoaderBuilder.DEFAULT_CONNECT_TIMEOUT;
            }
        }
        if (i3 > 0) {
            c0066a.f = i3;
        }
        if (i4 > 0) {
            c0066a.g = i4;
        }
        c0066a.j = mtopNetworkProp.retryTimes;
        c0066a.n = mtopNetworkProp.reqAppKey;
        c0066a.o = mtopNetworkProp.authCode;
        c0066a.u = mtopNetworkProp.streamMode;
        int i5 = mtopNetworkProp.streamFirstStageReadTimeMills;
        int i6 = mtopNetworkProp.streamSubStageReadTimeMills;
        if (i6 > 0) {
            c0066a.h = i5;
        }
        if (i6 > 0) {
            c0066a.i = i6;
        }
        String key = aVar.b.getKey();
        c0066a.t = mtopNetworkProp.enableZstd;
        c0066a.v = mtopNetworkProp.disableCookie;
        EnvModeEnum envModeEnum = aVar2.c;
        if (envModeEnum != null) {
            int i7 = xx1.a.C0163a.a[envModeEnum.ordinal()];
            if (i7 == 1) {
                c0066a.p = 0;
            } else if (i7 == 2) {
                c0066a.p = 1;
            } else if (i7 == 3 || i7 == 4) {
                c0066a.p = 2;
            }
        }
        MethodEnum methodEnum3 = mtopNetworkProp.method;
        HashMap map = aVar.i;
        Map<String, String> map2 = mtopNetworkProp.requestHeaders;
        ConcurrentHashMap concurrentHashMap = aVar2.y;
        if (!concurrentHashMap.isEmpty()) {
            if (map2 != null) {
                for (Map.Entry entry : concurrentHashMap.entrySet()) {
                    String str6 = (String) entry.getKey();
                    if (!map2.containsKey(str6)) {
                        map2.put(str6, (String) entry.getValue());
                    }
                }
            } else {
                map2 = concurrentHashMap;
            }
        }
        ConcurrentHashMap concurrentHashMap2 = xx1.b.a;
        if (concurrentHashMap2 == null) {
            TBSdkLog.d("mtopsdk.AbstractNetworkConverter", null, "[buildRequestHeaders]headerConversionMap is null,buildRequestHeaders error.");
            str = str5;
            methodEnum = methodEnum3;
        } else {
            HashMap map3 = new HashMap(64);
            if (map2 != null) {
                for (Map.Entry<String, String> entry2 : map2.entrySet()) {
                    map3.put(entry2.getKey(), entry2.getValue());
                    methodEnum3 = methodEnum3;
                }
            }
            methodEnum = methodEnum3;
            Iterator it2 = concurrentHashMap2.entrySet().iterator();
            while (it2.hasNext()) {
                Map.Entry entry3 = (Map.Entry) it2.next();
                String str7 = (String) entry3.getKey();
                String str8 = (String) map.remove(entry3.getValue());
                if (str8 != null) {
                    it = it2;
                    try {
                        map3.put(str7, URLEncoder.encode(str8, OConstant.UTF_8));
                    } catch (Exception unused) {
                        TBSdkLog.d("mtopsdk.AbstractNetworkConverter", null, m.a("[buildRequestHeaders]urlEncode ", str7, "=", str8, "error"));
                    }
                } else {
                    it = it2;
                }
                it2 = it;
                str5 = str5;
            }
            str = str5;
            String str9 = (String) map.remove("lng");
            String str10 = (String) map.remove("lat");
            if (str9 != null && str10 != null) {
                StringBuilder sb = new StringBuilder();
                sb.append(str9);
                sb.append(",");
                sb.append(str10);
                try {
                    map3.put("x-location", URLEncoder.encode(sb.toString(), OConstant.UTF_8));
                } catch (Exception unused2) {
                    TBSdkLog.d("mtopsdk.AbstractNetworkConverter", null, "[buildRequestHeaders]urlEncode x-location=" + sb.toString() + "error");
                }
            }
            map2 = map3;
        }
        try {
            String str11 = (String) map.remove("api");
            String str12 = (String) map.remove(MtopJSBridge.MtopJSParam.V);
            c0066a.r = str11;
            String strB = xx1.a.b(aVar, str11, str12);
            aVar.l = strB;
            xx1.a.a(aVar.a, map);
            Map<String, String> map4 = mtopNetworkProp.queryParameterMap;
            if (map4 != null && !map4.isEmpty()) {
                for (Map.Entry<String, String> entry4 : mtopNetworkProp.queryParameterMap.entrySet()) {
                    map.put(entry4.getKey(), entry4.getValue());
                }
            }
            ConcurrentHashMap concurrentHashMap3 = aVar2.z;
            if (!concurrentHashMap3.isEmpty()) {
                for (Map.Entry entry5 : concurrentHashMap3.entrySet()) {
                    String str13 = (String) entry5.getKey();
                    if (!map.containsKey(str13)) {
                        map.put(str13, entry5.getValue());
                    }
                }
            }
            map2.put("content-type", "application/x-www-form-urlencoded;charset=UTF-8");
            Iterator<Map.Entry<String, String>> it3 = map2.entrySet().iterator();
            String str14 = null;
            String str15 = null;
            String str16 = null;
            int i8 = 0;
            try {
                while (true) {
                    Iterator<Map.Entry<String, String>> it4 = it3;
                    if (!it3.hasNext()) {
                        break;
                    }
                    Map.Entry<String, String> next = it4.next();
                    int i9 = i8;
                    String key2 = next.getKey();
                    String value = next.getValue();
                    int length = !TextUtils.isEmpty(key2) ? i9 + key2.length() : i9;
                    if (!TextUtils.isEmpty(value)) {
                        length += value.length();
                        if ("x-page-url".equalsIgnoreCase(key2)) {
                            str14 = value;
                        }
                        if (MtopJSBridge.MtopJSParam.REFERER.equalsIgnoreCase(key2)) {
                            str15 = key2;
                            str16 = value;
                        }
                    }
                    i8 = length;
                    it3 = it4;
                    TBSdkLog.e("mtopsdk.AbstractNetworkConverter", str, "[convert]convert Request failed!", th);
                    aVarA = null;
                    fVar = aVar.g;
                    aVarA.s = fVar.q1;
                    aVarA.t = fVar.r1;
                    if (Mtop.k) {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(SceneIdentifier.getStartType());
                        String str17 = str2;
                        sb2.append(str17);
                        if (SceneIdentifier.isUrlLaunch()) {
                            str3 = "1";
                        } else {
                            str3 = "0";
                        }
                        sb2.append(str3);
                        sb2.append(str17);
                        sb2.append(fVar.R0);
                        sb2.append(str17);
                        sb2.append(SceneIdentifier.getAppLaunchTime());
                        sb2.append(str17);
                        sb2.append(SceneIdentifier.getDeviceLevel());
                        string = sb2.toString();
                    } else {
                        string = "";
                    }
                    if (!TextUtils.isEmpty(string)) {
                        aVarA.c.put("c-launch-info", string);
                    }
                    aVar.k = aVarA;
                    aVar.g.s1 = aVarA.a;
                    return "CONTINUE";
                }
                if (methodEnum2.getMethod().equals(methodEnum.getMethod())) {
                    String strA = yx1.a.a(map);
                    if (strA != null) {
                        try {
                            bytes2 = strA.getBytes(OConstant.UTF_8);
                        } catch (Exception unused3) {
                            TBSdkLog.d("mtopsdk.AbstractNetworkConverter", null, "[createParamPostData]getPostData error");
                            bytes2 = null;
                        }
                    } else {
                        bytes2 = null;
                    }
                    c0066a.b(methodEnum.getMethod(), new ParcelableRequestBodyImpl("application/x-www-form-urlencoded;charset=UTF-8", bytes2));
                    urlB = yx1.a.b(strB, null);
                    str4 = str16;
                    i2 = i;
                } else {
                    URL urlB2 = yx1.a.b(strB, map);
                    tx1.c cVar = tx1.c.q;
                    boolean zContains = cVar.c != null ? cVar.c.contains(key) : false;
                    mtopsdk.common.util.d dVar = tx1.c.r;
                    boolean z2 = zContains;
                    if (dVar.p) {
                        try {
                            if (mtopNetworkProp.allowSwitchToPOST || z2) {
                                str4 = str16;
                                if (urlB2.toString().length() + i > dVar.t) {
                                    TBSdkLog.d("mtopsdk.AbstractNetworkConverter", null, "switch GET To POST");
                                    String strA2 = yx1.a.a(map);
                                    if (strA2 != null) {
                                        try {
                                            bytes = strA2.getBytes(OConstant.UTF_8);
                                        } catch (Exception unused4) {
                                            TBSdkLog.d("mtopsdk.AbstractNetworkConverter", null, "[createParamPostData]getPostData error");
                                            bytes = null;
                                        }
                                    } else {
                                        bytes = null;
                                    }
                                    c0066a.b(methodEnum2.getMethod(), new ParcelableRequestBodyImpl("application/x-www-form-urlencoded;charset=UTF-8", bytes));
                                    urlB = yx1.a.b(strB, null);
                                    z = true;
                                }
                            } else {
                                str4 = str16;
                            }
                            urlB = urlB2;
                            z = false;
                        } catch (Throwable th) {
                            th = th;
                            TBSdkLog.e("mtopsdk.AbstractNetworkConverter", str, "[convert]convert Request failed!", th);
                            aVarA = null;
                        }
                    } else {
                        str4 = str16;
                        urlB = urlB2;
                        z = false;
                    }
                    if (z) {
                        i2 = i;
                    } else {
                        if ((aVar.e instanceof MtopCallback$MtopCacheListener) || mtopNetworkProp.useCache) {
                            i2 = i;
                        } else {
                            map2.put("cache-control", "no-cache");
                            i2 = i + 21;
                        }
                        aVar.m = map;
                    }
                    aVar.g.P1 = z;
                }
                if (urlB != null) {
                    aVar.g.z = urlB.getHost();
                    aVar.o = urlB.toString().length() + i2;
                    String string2 = urlB.toString();
                    if (string2 == null) {
                        throw new IllegalArgumentException("url == null");
                    }
                    c0066a.a = string2;
                }
                tx1.c cVar2 = tx1.c.q;
                mtopsdk.common.util.d dVar2 = tx1.c.r;
                if (dVar2.p && (aVar.o > dVar2.t || aVar.g.P1)) {
                    int i10 = dVar2.u;
                    if (cVar2.d != null) {
                        if ((cVar2.d.contains("*") ? true : cVar2.d.contains(key)) && !c3.c(str14) && str14.length() > i10) {
                            map2.put("x-page-url", str14.substring(0, i10));
                            aVar.o -= str14.length() - i10;
                        }
                    }
                    if (cVar2.e != null) {
                        if ((cVar2.e.contains("*") ? true : cVar2.e.contains(key)) && !c3.c(str4) && str4.length() > i10) {
                            String str18 = str4;
                            map2.put(str15, str18.substring(0, i10));
                            aVar.o -= str18.length() - i10;
                        }
                    }
                }
                c0066a.c = map2;
                aVarA = c0066a.a();
            } catch (Throwable th2) {
                th = th2;
            }
            i = i8;
            methodEnum2 = MethodEnum.POST;
            str2 = ",";
        } catch (Throwable th3) {
            th = th3;
            str2 = ",";
        }
        fVar = aVar.g;
        aVarA.s = fVar.q1;
        aVarA.t = fVar.r1;
        if (Mtop.k) {
            StringBuilder sb3 = new StringBuilder();
            sb3.append(SceneIdentifier.getStartType());
            String str19 = str2;
            sb3.append(str19);
            if (SceneIdentifier.isUrlLaunch()) {
                str3 = "1";
            } else {
                str3 = "0";
            }
            sb3.append(str3);
            sb3.append(str19);
            sb3.append(fVar.R0);
            sb3.append(str19);
            sb3.append(SceneIdentifier.getAppLaunchTime());
            sb3.append(str19);
            sb3.append(SceneIdentifier.getDeviceLevel());
            string = sb3.toString();
        } else {
            string = "";
        }
        if (!TextUtils.isEmpty(string)) {
            aVarA.c.put("c-launch-info", string);
        }
        aVar.k = aVarA;
        aVar.g.s1 = aVarA.a;
        return "CONTINUE";
    }

    @Override // ix1.c
    public final String getName() {
        return "mtopsdk.NetworkConvertBeforeFilter";
    }
}
