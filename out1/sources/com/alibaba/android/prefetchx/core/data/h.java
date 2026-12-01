package com.alibaba.android.prefetchx.core.data;

import android.content.Context;
import android.net.Uri;
import android.os.SystemClock;
import android.taobao.windvane.jsbridge.utils.WVUtils;
import android.text.TextUtils;
import androidx.appcompat.widget.k;
import com.ahe.android.hybridengine.expression.ExepressionEvaluation.AHECanIUseDataParser;
import com.ahe.android.hybridengine.widget.AHEScrollableLayout;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.taobao.tao.remotebusiness.RemoteBusiness;
import com.taobao.tao.remotebusiness.login.RemoteLogin;
import com.taobao.weaver.prefetch.PrefetchDataCallback;
import com.taobao.weaver.prefetch.PrefetchHandler;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import mtopsdk.mtop.domain.MethodEnum;
import mtopsdk.mtop.domain.MtopRequest;
import mtopsdk.mtop.domain.ProtocolEnum;
import mtopsdk.mtop.util.ReflectUtil;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class h implements PrefetchHandler {
    /* JADX WARN: Code restructure failed: missing block: B:23:0x007a, code lost:
    
        if (r1.containsKey(r2) != false) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.taobao.weaver.prefetch.WMLPrefetchDecision isSupported(java.lang.String r6, java.util.Map<java.lang.String, java.lang.Object> r7) throws java.lang.Throwable {
        /*
            r5 = this;
            r7 = 1
            r0 = 0
            if (r6 == 0) goto Lbc
            java.lang.String r1 = "wh_prefetch"
            boolean r1 = r6.contains(r1)
            if (r1 != 0) goto L85
            java.lang.String r1 = "mtop_prefetch_enable"
            boolean r1 = r6.contains(r1)
            if (r1 != 0) goto L85
            java.lang.String r1 = "data_prefetch"
            boolean r1 = r6.contains(r1)
            if (r1 != 0) goto L85
            java.lang.String r1 = "wh_prefetch_id"
            boolean r1 = r6.contains(r1)
            if (r1 != 0) goto L85
            com.alibaba.android.prefetchx.core.data.c r1 = com.alibaba.android.prefetchx.core.data.c.c()
            r1.getClass()
            com.alibaba.android.prefetchx.core.data.c r2 = com.alibaba.android.prefetchx.core.data.c.c()     // Catch: java.lang.Throwable -> L70
            android.net.Uri r3 = android.net.Uri.parse(r6)     // Catch: java.lang.Throwable -> L70
            r2.getClass()     // Catch: java.lang.Throwable -> L70
            java.lang.String r2 = com.alibaba.android.prefetchx.core.data.c.d(r3)     // Catch: java.lang.Throwable -> L70
            boolean r3 = android.text.TextUtils.isEmpty(r2)     // Catch: java.lang.Throwable -> L70
            if (r3 == 0) goto L72
            android.net.Uri r2 = android.net.Uri.parse(r6)     // Catch: java.lang.Throwable -> L70
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L70
            r3.<init>()     // Catch: java.lang.Throwable -> L70
            java.lang.String r4 = r2.getHost()     // Catch: java.lang.Throwable -> L70
            r3.append(r4)     // Catch: java.lang.Throwable -> L70
            java.lang.String r2 = r2.getPath()     // Catch: java.lang.Throwable -> L70
            r3.append(r2)     // Catch: java.lang.Throwable -> L70
            java.lang.String r2 = r3.toString()     // Catch: java.lang.Throwable -> L70
            java.lang.String r3 = "/"
            boolean r3 = r2.endsWith(r3)     // Catch: java.lang.Throwable -> L70
            if (r3 == 0) goto L72
            int r3 = r2.length()     // Catch: java.lang.Throwable -> L70
            int r3 = r3 - r7
            java.lang.String r2 = r2.substring(r0, r3)     // Catch: java.lang.Throwable -> L70
            goto L72
        L70:
            r6 = move-exception
            goto L7d
        L72:
            com.alibaba.fastjson.JSONObject r1 = r1.f9168f     // Catch: java.lang.Throwable -> L70
            if (r1 == 0) goto Lbc
            boolean r7 = r1.containsKey(r2)     // Catch: java.lang.Throwable -> L70
            if (r7 == 0) goto Lbc
            goto L85
        L7d:
            java.lang.Throwable[] r7 = new java.lang.Throwable[r7]
            r7[r0] = r6
            uh.a.c(r7)
            goto Lbc
        L85:
            com.taobao.weaver.prefetch.WMLPrefetchDecision r7 = new com.taobao.weaver.prefetch.WMLPrefetchDecision
            r7.<init>()
            com.taobao.weaver.prefetch.PrefetchType r1 = com.taobao.weaver.prefetch.PrefetchType.SUPPORTED
            r7.status = r1
            android.net.Uri r6 = android.net.Uri.parse(r6)
            com.alibaba.android.prefetchx.core.data.c r1 = com.alibaba.android.prefetchx.core.data.c.c()
            r2 = 0
            java.util.ArrayList r6 = r1.b(r6, r2)
            int r1 = r6.size()
            if (r1 <= 0) goto La9
            java.lang.Object r6 = r6.get(r0)
            java.lang.String r6 = (java.lang.String) r6
            r7.externalKey = r6
        La9:
            java.lang.String r6 = r7.externalKey
            boolean r6 = android.text.TextUtils.isEmpty(r6)
            if (r6 != 0) goto Lbb
            java.lang.String r6 = r7.externalKey     // Catch: java.io.UnsupportedEncodingException -> Lbb
            java.lang.String r0 = "UTF-8"
            java.lang.String r6 = java.net.URLEncoder.encode(r6, r0)     // Catch: java.io.UnsupportedEncodingException -> Lbb
            r7.externalKey = r6     // Catch: java.io.UnsupportedEncodingException -> Lbb
        Lbb:
            return r7
        Lbc:
            com.taobao.weaver.prefetch.WMLPrefetchDecision r6 = new com.taobao.weaver.prefetch.WMLPrefetchDecision
            r6.<init>()
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.android.prefetchx.core.data.h.isSupported(java.lang.String, java.util.Map):com.taobao.weaver.prefetch.WMLPrefetchDecision");
    }

    /* JADX WARN: Code duplicated, block: B:66:0x0162  */
    public final String prefetchData(String str, Map<String, Object> map, PrefetchDataCallback prefetchDataCallback) throws Throwable {
        boolean z10;
        JSONObject object;
        String string;
        String string2;
        String str2;
        String str3;
        boolean booleanValue;
        c cVarC = c.c();
        Context context = uh.f.f16519h;
        cVarC.f9167e.getClass();
        boolean z11 = true;
        boolean zA = wh.b.a("data_enable", true);
        int i10 = 0;
        if (!zA) {
            uh.a.c(new Throwable[0]);
        }
        if (!zA) {
            uh.a.c(new Throwable[0]);
            return str;
        }
        if (TextUtils.isEmpty(str)) {
            uh.a.c(new Throwable[0]);
            return str;
        }
        Uri uri = Uri.parse(str);
        if (!uri.isHierarchical()) {
            uh.a.c(new Throwable[0]);
            return str;
        }
        cVarC.f9164b.getClass();
        String queryParameter = uri.getQueryParameter("wh_needlogin");
        if (!TextUtils.isEmpty(queryParameter) && ((queryParameter.equals("1") || queryParameter.equals("true")) && !RemoteLogin.isSessionValid())) {
            uri.toString();
            uh.a.c(new Throwable[0]);
            uh.b.a("-30005", "user not login exception", new Object[0]);
            return str;
        }
        Long lValueOf = Long.valueOf(SystemClock.uptimeMillis());
        HashMap mapB = k.b("originalUrl", str);
        cVarC.f9163a.getClass();
        String string3 = uri.toString();
        cVarC.f9164b.getClass();
        if (uri.getBooleanQueryParameter("wh_refresh_geo", false)) {
            cVarC.f(context);
        }
        if (!string3.contains("$_geo_longitude_$") || TextUtils.isEmpty(cVarC.f9171i)) {
            z10 = false;
        } else {
            string3 = string3.replace("$_geo_longitude_$", cVarC.f9171i);
            z10 = true;
        }
        if (!string3.contains("$_geo_latitude_$") || TextUtils.isEmpty(cVarC.f9172j)) {
            z11 = z10;
        } else {
            string3 = string3.replace("$_geo_latitude_$", cVarC.f9172j);
        }
        if (z11) {
            uri = Uri.parse(string3);
        }
        ArrayList<String> arrayListB = cVarC.b(uri, mapB);
        if (arrayListB.size() == 0) {
            return str;
        }
        String str4 = str;
        for (String str5 : arrayListB) {
            mapB.put("startTime", lValueOf);
            mapB.put("prefetch", str5);
            try {
                object = JSON.parseObject(str5);
            } catch (Exception e10) {
                e10.getMessage();
                uh.a.c(new Throwable[i10]);
                uh.b.a("-30004", e10.getMessage(), new Object[i10]);
                uh.b.a("-101", "error in parseObject(prefetch). use last storage to save again.", new Object[i10]);
                uh.f.a().f16525d.a(new d(cVarC, str5));
                object = null;
            }
            JSONObject jSONObject = object;
            cVarC.f9163a.getClass();
            try {
                JSONObject object2 = JSON.parseObject(str5);
                string = object2 != null ? object2.getString("prefetchKey") : CodeInputView.EMPTY_TEXT;
            } catch (Exception unused) {
            }
            cVarC.g("init", string);
            if (jSONObject != null) {
                if (TextUtils.isEmpty(str4)) {
                    str2 = str4;
                } else {
                    StringBuilder sb2 = new StringBuilder();
                    if (TextUtils.isEmpty("wh_prefetch") || TextUtils.isEmpty(string)) {
                        str2 = str4;
                    } else {
                        try {
                            int iIndexOf = str4.indexOf("wh_prefetch=");
                            String strEncode = URLEncoder.encode(string);
                            if (iIndexOf != -1) {
                                sb2.append(str4.substring(0, iIndexOf));
                                sb2.append("wh_prefetch");
                                sb2.append("=");
                                sb2.append(strEncode);
                                int iIndexOf2 = str4.indexOf("&", iIndexOf);
                                if (iIndexOf2 != -1) {
                                    sb2.append(str4.substring(iIndexOf2));
                                }
                                string2 = sb2.toString();
                            } else if (str4.indexOf(WVUtils.URL_DATA_CHAR, iIndexOf) != -1) {
                                sb2.append(str4);
                                sb2.append("&wh_prefetch=" + strEncode);
                                string2 = sb2.toString();
                            } else {
                                sb2.append(str4);
                                sb2.append(WVUtils.URL_DATA_CHAR + "wh_prefetch=" + strEncode);
                                string2 = sb2.toString();
                            }
                            str2 = string2;
                        } catch (Exception unused2) {
                            throw new RuntimeException("error in replace jsModuleUrl parameter");
                        }
                    }
                }
                mapB.put("assembledUrl", str2);
                c.b bVar = cVarC.f9166d;
                if (TextUtils.isEmpty(string)) {
                    str3 = string;
                } else {
                    if (jSONObject.containsKey("isMajorRequest")) {
                        try {
                            booleanValue = jSONObject.getBooleanValue("isMajorRequest");
                        } catch (Exception e11) {
                            e11.printStackTrace();
                            booleanValue = false;
                        }
                    } else {
                        booleanValue = false;
                    }
                    str3 = string;
                    f fVar = new f(cVarC, booleanValue, System.currentTimeMillis(), str3, prefetchDataCallback, mapB);
                    MtopRequest mtopRequest = new MtopRequest();
                    Object obj = jSONObject.get(AHECanIUseDataParser.AHE_API_TYPE);
                    mtopRequest.setApiName(obj != null ? obj.toString() : CodeInputView.EMPTY_TEXT);
                    Object obj2 = jSONObject.get("v");
                    mtopRequest.setVersion(obj2 != null ? obj2.toString() : CodeInputView.EMPTY_TEXT);
                    Object obj3 = jSONObject.get("ecode");
                    mtopRequest.setNeedEcode("true".equals(obj3 != null ? obj3.toString() : CodeInputView.EMPTY_TEXT));
                    JSONObject jSONObject2 = jSONObject.getJSONObject(AHEScrollableLayout.MSG_PROPERTY_data);
                    if (jSONObject2 == null) {
                        jSONObject2 = jSONObject.getJSONObject("param");
                    }
                    HashMap map2 = new HashMap();
                    if (jSONObject2 != null) {
                        for (String str6 : jSONObject2.keySet()) {
                            map2.put(str6, jSONObject2.getString(str6));
                        }
                    }
                    mtopRequest.dataParams = map2;
                    mtopRequest.setData(ReflectUtil.convertMapToDataStr(map2));
                    RemoteBusiness remoteBusinessBuild = RemoteBusiness.build(mtopRequest);
                    remoteBusinessBuild.protocol(ProtocolEnum.HTTPSECURE);
                    remoteBusinessBuild.useCache();
                    remoteBusinessBuild.reqMethod(MethodEnum.GET);
                    remoteBusinessBuild.registeListener(new PFMtop$DefaultMtopSender$1(bVar, fVar)).startRequest();
                }
                cVarC.g("resquesting", str3);
                str4 = str2;
                i10 = 0;
            }
        }
        return str4;
    }
}
