package hy1;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import anet.channel.strategy.n;
import com.braintreepayments.api.c3;
import com.google.firebase.iid.FirebaseInstanceId;
import com.taobao.analysis.scene.SceneIdentifier;
import com.taobao.mtop.SsrRequest;
import com.taobao.orange.OConstant;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.mtop.common.MtopNetworkProp;
import mtopsdk.mtop.intf.Mtop;
import org.android.agoo.message.MessageService;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class j implements xi1.c {
    public Object a;

    public void a(xi1.g gVar) {
        com.google.firebase.iid.a aVar = FirebaseInstanceId.j;
        ((CountDownLatch) this.a).countDown();
    }

    public HashMap b(gy1.g gVar) {
        String strA;
        String str;
        String strB;
        gy1.b bVar = gVar.d;
        bVar.getClass();
        bVar.j = gy1.b.c();
        Mtop mtop = gVar.j;
        tx1.a aVar = mtop.d;
        this.a = aVar;
        ey1.b bVar2 = aVar.j;
        if (bVar2 == null) {
            TBSdkLog.d("ssr.SsrProtocolParamBuilderImpl", gVar.b, "ISign of mtopConfig in mtopInstance is null");
            return null;
        }
        SsrRequest ssrRequest = gVar.g;
        MtopNetworkProp mtopNetworkProp = gVar.a;
        HashMap<String, String> map = new HashMap<>();
        map.put("utdid", mtopsdk.xstate.b.b(null, "utdid"));
        map.put("uid", mtop.i(mtopNetworkProp.userInfo));
        if (c3.c(mtopNetworkProp.reqAppKey)) {
            mtopNetworkProp.reqAppKey = ((tx1.a) this.a).h;
            mtopNetworkProp.authCode = null;
        }
        String str2 = mtopNetworkProp.reqAppKey;
        String str3 = mtopNetworkProp.authCode;
        map.put(OConstant.KEY_APPKEY, str2);
        String strValueOf = String.valueOf(tx1.b.a());
        map.put("t", strValueOf);
        map.put("sid", mtop.h(mtopNetworkProp.userInfo));
        map.put(MtopJSBridge.MtopJSParam.TTID, mtopNetworkProp.ttid);
        String strB2 = mtopsdk.xstate.b.b(null, "ua");
        if (strB2 != null) {
            map.put(MtopJSBridge.MtopJSParam.USER_AGENT, strB2);
        }
        if (tx1.c.r.M) {
            map.put("x-falco-id", mtopNetworkProp.falcoId);
        }
        String strB3 = mtopsdk.xstate.b.b(null, "lat");
        if (c3.e(strB3)) {
            String strB4 = mtopsdk.xstate.b.b(null, "lng");
            if (c3.e(strB4)) {
                map.put("lat", strB3);
                map.put("lng", strB4);
            }
        }
        gy1.b bVar3 = gVar.d;
        vq1.b bVarA = vq1.e.a();
        if (bVarA != null) {
            bVarA.a();
            String str4 = bVar3.Q;
            throw null;
        }
        HashMap<String, String> map2 = new HashMap<>();
        boolean z = mtopNetworkProp.wuaFlag >= 0 || mtopNetworkProp.wuaRetry;
        gy1.b bVar4 = gVar.d;
        bVar4.getClass();
        bVar4.m = gy1.b.c();
        TBSdkLog.d("ssr.SsrProtocolParamBuilderImpl", gVar.b, "[buildParams]request sign start");
        Uri uri = Uri.parse(ssrRequest.url);
        if (uri != null) {
            map.put("api", uri.getHost() + uri.getPath());
            map.put("data", uri.getQuery());
        }
        map.put("bizId", MessageService.MSG_DB_NOTIFY_DISMISS);
        map.put("ssr-pv", "2.1");
        boolean z2 = z;
        HashMap<String, String> mapK = bVar2.k(map, map2, str2, str3, z2, "");
        map.remove("bizId");
        map.remove("data");
        gVar.d.S = uri.getHost();
        gy1.b bVar5 = gVar.d;
        bVar5.getClass();
        bVar5.n = gy1.b.c();
        gy1.b bVar6 = gVar.d;
        bVar6.l = bVar6.n - bVar6.m;
        if (mapK != null) {
            String str5 = mapK.get("x-sign");
            if (c3.c(str5)) {
                TBSdkLog.d("ssr.SsrProtocolParamBuilderImpl", gVar.b, b.b.a(gVar.g.url, ",authCode=", str3, new StringBuilder("[buildParams]get sign failed empty output , apiKey=")));
                return map;
            }
            map.put("sign", str5);
            if (z2) {
                String str6 = mapK.get("wua");
                map.put("wua", str6);
                if (c3.c(str6)) {
                    TBSdkLog.d("ssr.SsrProtocolParamBuilderImpl", gVar.b, b.b.a(gVar.g.url, ",authCode=", str3, new StringBuilder("[buildParams]get wua failed empty output , apiKey=")));
                }
            }
            String str7 = mapK.get("x-mini-wua");
            map.put("x-mini-wua", str7);
            if (c3.c(str7)) {
                TBSdkLog.d("ssr.SsrProtocolParamBuilderImpl", gVar.b, b.b.a(gVar.g.url, ",authCode=", str3, new StringBuilder("[buildParams]get mini wua failed empty output , apiKey=")));
            }
            String str8 = mapK.get("x-umt");
            map.put("umt", str8);
            if (c3.c(str8)) {
                TBSdkLog.d("ssr.SsrProtocolParamBuilderImpl", gVar.b, b.b.a(gVar.g.url, ",authCode=", str3, new StringBuilder("[buildParams]get umt failed empty output , apiKey=")));
            }
            String str9 = mapK.get("x-sgext");
            if (c3.e(str9)) {
                map.put("x-sgext", str9);
            }
        }
        gy1.b bVar7 = gVar.d;
        vq1.b bVarA2 = vq1.e.a();
        if (bVarA2 != null) {
            bVarA2.a();
            String str10 = bVar7.Q;
            throw null;
        }
        TBSdkLog.d("ssr.SsrProtocolParamBuilderImpl", gVar.b, "[buildParams]request sign finish.");
        String str11 = ((tx1.a) this.a).m;
        if (c3.e(str11)) {
            map.put("x-app-ver", str11);
        }
        String host = uri.getHost();
        Context context = ((tx1.a) this.a).e;
        ConcurrentHashMap<String, String> concurrentHashMap = ny1.c.a;
        String strA2 = concurrentHashMap.get(host);
        if (TextUtils.isEmpty(strA2)) {
            mtopsdk.common.util.b.b().getClass();
            strA2 = mtopsdk.common.util.b.a(context, "SSRConfigStore", "SSR_STORE_", host);
            if (!TextUtils.isEmpty(strA2)) {
                concurrentHashMap.put(host, strA2);
            }
        }
        List<anet.channel.strategy.d> listH = n.a().h(strA2);
        if (listH == null || listH.isEmpty()) {
            strA = "";
        } else {
            strA = "";
            for (anet.channel.strategy.d dVar : listH) {
                if (dVar != null) {
                    String ip = dVar.getIp();
                    if (!TextUtils.isEmpty(ip)) {
                        strA = !TextUtils.isEmpty(strA) ? com.aliexpress.framework.base.a.a(strA, ",", ip) : ip;
                    }
                }
            }
        }
        String strA3 = n.a().a(strA2);
        if (TextUtils.isEmpty(strA3)) {
            strA3 = "";
        }
        if (!TextUtils.isEmpty(strA2) && !TextUtils.isEmpty(strA)) {
            map.put("x-service-domain", strA2);
            map.put("x-service-ips", strA);
            if (!TextUtils.isEmpty(strA3)) {
                map.put("x-service-unit", strA3);
            }
            HashMap mapA = android.taobao.windvane.jsbridge.c.a("x-appkey", str2, "x-app-ver", str11);
            mapA.put("x-utdid", mtopsdk.xstate.b.b(null, "utdid"));
            mapA.put("x-t", strValueOf);
            mapA.put("x-service-domain", strA2);
            mapA.put("x-service-ips", strA);
            mapA.put("x-service-unit", strA3);
            if (!mapA.isEmpty()) {
                try {
                    strB = fy1.a.b("tbssr_s9rs1g1x$" + ((String) mapA.get("x-appkey")) + "$" + ((String) mapA.get("x-app-ver")) + "$" + ((String) mapA.get("x-utdid")) + "$" + ((String) mapA.get("x-t")) + "$" + ((String) mapA.get("x-service-domain")) + "$" + ((String) mapA.get("x-service-unit")) + "$" + ((String) mapA.get("x-service-ips")));
                } catch (Throwable unused) {
                    strB = "";
                }
                map.put("x-service-token", strB);
            }
            strB = "";
            map.put("x-service-token", strB);
        }
        int deviceLevel = SceneIdentifier.getDeviceLevel();
        if (deviceLevel == 1) {
            str = "high";
        } else if (deviceLevel != 2) {
            str = deviceLevel != 3 ? "unknown" : "low";
        } else {
            str = "medium";
        }
        map.put("x-device-level", str);
        gy1.b bVar8 = gVar.d;
        bVar8.Y = strA2;
        bVar8.Z = strA;
        bVar8.c0 = strA3;
        bVar8.R0 = str;
        bVar8.k = gy1.b.c();
        gy1.b bVar9 = gVar.d;
        bVar9.i = bVar9.k - bVar9.j;
        return map;
    }
}
