package com.alibaba.android.prefetchx.core.data;

import android.content.Context;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.taobao.windvane.jsbridge.utils.WVUtils;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.k;
import androidx.core.content.ContextCompat;
import androidx.p004work.WorkRequest;
import com.ahe.android.hybridengine.expression.ExepressionEvaluation.AHECanIUseDataParser;
import com.ahe.android.hybridengine.widget.AHEScrollableLayout;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.felin.core.countdown.FelinCountDownView;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.taobao.orange.OrangeConfig;
import com.taobao.tao.remotebusiness.RemoteBusiness;
import com.taobao.tao.remotebusiness.login.RemoteLogin;
import com.taobao.weaver.prefetch.PrefetchDataCallback;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import mtopsdk.mtop.domain.MethodEnum;
import mtopsdk.mtop.domain.MtopRequest;
import mtopsdk.mtop.domain.ProtocolEnum;
import mtopsdk.mtop.util.ReflectUtil;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static volatile c f9162k;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final wh.b.a f9167e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public xh.a f9163a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public xh.f f9164b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public g f9165c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final b f9166d = new b();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public JSONObject f9168f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f9169g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f9170h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f9171i = CodeInputView.EMPTY_TEXT;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f9172j = CodeInputView.EMPTY_TEXT;

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f9173a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f9174b;

        public a(String str, String str2) {
            this.f9173a = str;
            this.f9174b = str2;
        }

        @Override // java.lang.Runnable
        public final void run() throws Throwable {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(AHEScrollableLayout.MSG_PROPERTY_status, (Object) this.f9173a);
            jSONObject.put("t", (Object) Long.valueOf(new Date().getTime()));
            jSONObject.put("query", (Object) this.f9174b);
            c.this.a("prefetchx_data_status", jSONObject.toJSONString());
        }
    }

    public static class b {
    }

    /* JADX INFO: renamed from: com.alibaba.android.prefetchx.core.data.c$c, reason: collision with other inner class name */
    public interface InterfaceC0081c {
    }

    public class d implements LocationListener, Handler.Callback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Context f9176a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Handler f9177b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final LocationManager f9178c;

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                d.this.f9177b.sendEmptyMessageDelayed(3235841, WorkRequest.MIN_BACKOFF_MILLIS);
            }
        }

        public d(Context context, LocationManager locationManager) {
            this.f9176a = context;
            this.f9178c = locationManager;
            Handler handler = new Handler(this);
            this.f9177b = handler;
            handler.post(new a());
        }

        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) {
            LocationManager locationManager;
            try {
                if (message.what == 3235841) {
                    uh.a.C0212a.a("into--[handleMessage] Location Time Out!");
                    if (this.f9176a != null && (locationManager = this.f9178c) != null) {
                        locationManager.removeUpdates(this);
                        return true;
                    }
                }
            } catch (Throwable unused) {
            }
            return false;
        }

        @Override // android.location.LocationListener
        public final void onLocationChanged(Location location) {
            this.f9177b.removeMessages(3235841);
            if (location == null) {
                return;
            }
            String strValueOf = String.valueOf(location.getLongitude());
            c cVar = c.this;
            cVar.f9171i = strValueOf;
            cVar.f9172j = String.valueOf(location.getLatitude());
            cVar.f9170h = SystemClock.uptimeMillis();
            this.f9178c.removeUpdates(this);
        }

        @Override // android.location.LocationListener
        public final void onProviderDisabled(String str) {
            uh.a.C0212a.a("into--[onProviderDisabled] provider111:", str);
            this.f9178c.removeUpdates(this);
        }

        @Override // android.location.LocationListener
        public final void onProviderEnabled(String str) {
            uh.a.C0212a.a("into--[onProviderEnabled] provider111:", str);
        }

        @Override // android.location.LocationListener
        public final void onStatusChanged(String str, int i10, Bundle bundle) {
            uh.a.C0212a.a("into--[onStatusChanged] provider111:", str, " status:", Integer.valueOf(i10));
        }
    }

    public c() {
        wh.b.a aVar = uh.f.a().f16524c.f16814a;
        this.f9167e = aVar;
        aVar.getClass();
        if (wh.b.a("data_init_geo", false)) {
            f(uh.f.f16519h);
        }
    }

    public static c c() {
        if (f9162k == null) {
            synchronized (c.class) {
                try {
                    if (f9162k == null) {
                        f9162k = new c();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f9162k;
    }

    @NonNull
    public static String d(Uri uri) {
        if (uri == null) {
            return CodeInputView.EMPTY_TEXT;
        }
        c().f9164b.getClass();
        String queryParameter = uri.getQueryParameter("wh_prefetch_id");
        c().f9164b.getClass();
        String queryParameter2 = uri.getQueryParameter("data_prefetch");
        String queryParameter3 = uri.getQueryParameter("mtop_prefetch_enable");
        if (!TextUtils.isEmpty(queryParameter)) {
            return queryParameter;
        }
        if (!"true".equals(queryParameter2) && !"true".equals(queryParameter3)) {
            return CodeInputView.EMPTY_TEXT;
        }
        String str = uri.getHost() + uri.getPath();
        return str.endsWith("\\") ? anet.channel.session.h.b(1, 0, str) : str;
    }

    public final void a(String str, String str2) throws Throwable {
        try {
            g gVar = this.f9165c;
            if (gVar == null) {
                uh.a.c(new Throwable[0]);
            } else {
                gVar.f9191a.put(str, str2);
            }
        } catch (Exception e10) {
            uh.a.c(new Throwable[0]);
            if (uh.d.b()) {
                e10.printStackTrace();
            }
            uh.b.a("-30002", e10.getMessage(), new Object[0]);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0027  */
    @Nullable
    public final ArrayList b(Uri uri, Map map) {
        String str;
        JSONArray<JSONObject> jSONArray;
        if (map == null) {
            map = new HashMap();
        }
        this.f9163a.getClass();
        ArrayList arrayList = new ArrayList();
        try {
            uri.toString();
            String string = uri.toString();
            if (TextUtils.isEmpty(string)) {
                str = null;
            } else {
                Uri uri2 = Uri.parse(string);
                if (TextUtils.isEmpty(uri2.getAuthority()) || TextUtils.isEmpty(uri2.getPath())) {
                    str = null;
                } else {
                    str = uri2.getAuthority() + uri2.getPath();
                }
            }
            Object obj = map.get("getPrefetchKey");
            boolean z10 = obj != null ? Boolean.parseBoolean(obj.toString()) : false;
            String[] strArr = {"pagebuilder_page_prefetch_config", "weex_prefetch_data", "global_prefetchx_data"};
            Object obj2 = null;
            for (int i10 = 0; i10 < 3; i10++) {
                String str2 = strArr[i10];
                String customConfig = OrangeConfig.getInstance().getCustomConfig(str2, (String) null);
                if (customConfig == null && "pagebuilder_page_prefetch_config".equals(str2)) {
                    customConfig = ib0.a.c().n("pagebuilder_page_prefetch_config", (String) null);
                }
                if (!TextUtils.isEmpty(customConfig)) {
                    try {
                        JSONObject object = JSON.parseObject(customConfig);
                        if (object != null && (obj2 = object.get(str)) != null) {
                            break;
                        }
                    } catch (Throwable unused) {
                        continue;
                    }
                }
            }
            if (obj2 != null) {
                if (obj2 instanceof JSONArray) {
                    jSONArray = (JSONArray) obj2;
                } else {
                    JSONArray jSONArray2 = new JSONArray();
                    jSONArray2.add((JSONObject) obj2);
                    jSONArray = jSONArray2;
                }
                for (JSONObject jSONObject : jSONArray) {
                    String string2 = jSONObject.getString("prefetchKey");
                    if (!TextUtils.isEmpty(string2)) {
                        String strA = xh.a.a(uri, string2);
                        if (!string2.equals(strA)) {
                            jSONObject.put("prefetchKey", (Object) strA);
                            string2 = strA;
                        }
                    }
                    if (!z10) {
                        try {
                            if (!TextUtils.isEmpty(string2) && c().f9165c != null) {
                                c().f9165c.f9191a.remove(string2);
                            }
                        } catch (Exception unused2) {
                        }
                    }
                    JSONObject jSONObject2 = jSONObject.getJSONObject(AHEScrollableLayout.MSG_PROPERTY_data);
                    if (jSONObject2 != null) {
                        boolean z11 = false;
                        for (String str3 : jSONObject2.keySet()) {
                            String string3 = jSONObject2.getString(str3);
                            String strA2 = xh.a.a(uri, string3);
                            boolean zEquals = strA2.equals(string3);
                            if (!zEquals) {
                                z11 = true;
                            }
                            if (!zEquals) {
                                jSONObject2.getInnerMap().put(str3, strA2);
                            }
                        }
                        if (uh.d.b() && uri.getBooleanQueryParameter("debug", false)) {
                            jSONObject2.getInnerMap().put("url", uri.toString());
                        }
                        if (z11) {
                            jSONObject.getInnerMap().put(AHEScrollableLayout.MSG_PROPERTY_data, jSONObject2);
                        }
                    }
                    arrayList.add(jSONObject.toJSONString());
                }
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        this.f9163a.getClass();
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:66:0x0160  */
    public final String e(String str, PrefetchDataCallback prefetchDataCallback) throws Throwable {
        boolean z10;
        JSONObject object;
        String string;
        String string2;
        String str2;
        String str3;
        boolean booleanValue;
        Context context = uh.f.f16519h;
        this.f9167e.getClass();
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
        this.f9164b.getClass();
        String queryParameter = uri.getQueryParameter("wh_needlogin");
        if (!TextUtils.isEmpty(queryParameter) && ((queryParameter.equals("1") || queryParameter.equals("true")) && !RemoteLogin.isSessionValid())) {
            uri.toString();
            uh.a.c(new Throwable[0]);
            uh.b.a("-30005", "user not login exception", new Object[0]);
            return str;
        }
        Long lValueOf = Long.valueOf(SystemClock.uptimeMillis());
        HashMap mapB = k.b("originalUrl", str);
        this.f9163a.getClass();
        String string3 = uri.toString();
        this.f9164b.getClass();
        if (uri.getBooleanQueryParameter("wh_refresh_geo", false)) {
            f(context);
        }
        if (!string3.contains("$_geo_longitude_$") || TextUtils.isEmpty(this.f9171i)) {
            z10 = false;
        } else {
            string3 = string3.replace("$_geo_longitude_$", this.f9171i);
            z10 = true;
        }
        if (!string3.contains("$_geo_latitude_$") || TextUtils.isEmpty(this.f9172j)) {
            z11 = z10;
        } else {
            string3 = string3.replace("$_geo_latitude_$", this.f9172j);
        }
        if (z11) {
            uri = Uri.parse(string3);
        }
        ArrayList<String> arrayListB = b(uri, mapB);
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
                uh.f.a().f16525d.a(new com.alibaba.android.prefetchx.core.data.d(this, str5));
                object = null;
            }
            JSONObject jSONObject = object;
            this.f9163a.getClass();
            try {
                JSONObject object2 = JSON.parseObject(str5);
                string = object2 != null ? object2.getString("prefetchKey") : CodeInputView.EMPTY_TEXT;
            } catch (Exception unused) {
            }
            g("init", string);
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
                b bVar = this.f9166d;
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
                    f fVar = new f(this, booleanValue, System.currentTimeMillis(), str3, prefetchDataCallback, mapB);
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
                    HashMap map = new HashMap();
                    if (jSONObject2 != null) {
                        for (String str6 : jSONObject2.keySet()) {
                            map.put(str6, jSONObject2.getString(str6));
                        }
                    }
                    mtopRequest.dataParams = map;
                    mtopRequest.setData(ReflectUtil.convertMapToDataStr(map));
                    RemoteBusiness remoteBusinessBuild = RemoteBusiness.build(mtopRequest);
                    remoteBusinessBuild.protocol(ProtocolEnum.HTTPSECURE);
                    remoteBusinessBuild.useCache();
                    remoteBusinessBuild.reqMethod(MethodEnum.GET);
                    remoteBusinessBuild.registeListener(new PFMtop$DefaultMtopSender$1(bVar, fVar)).startRequest();
                }
                g("resquesting", str3);
                str4 = str2;
                i10 = 0;
            }
        }
        return str4;
    }

    public final void f(Context context) {
        long jUptimeMillis = SystemClock.uptimeMillis();
        wh.b.a aVar = this.f9167e;
        aVar.getClass();
        if (jUptimeMillis >= wh.b.b("data_refresh_geo_delay", 3600.0d).intValue() * 1000) {
            long jUptimeMillis2 = SystemClock.uptimeMillis() - this.f9170h;
            aVar.getClass();
            if (jUptimeMillis2 < wh.b.b("data_refresh_geo_delay", 3600.0d).intValue() * 1000) {
                return;
            }
        }
        long jUptimeMillis3 = SystemClock.uptimeMillis();
        aVar.getClass();
        if ((jUptimeMillis3 >= wh.b.b("data_refresh_geo_delay", 3600.0d).intValue() * 1000 || this.f9170h <= 0) && ContextCompat.a(context, "android.permission.ACCESS_FINE_LOCATION") == 0) {
            LocationManager locationManager = (LocationManager) context.getSystemService("location");
            d dVar = new d(context, locationManager);
            if (locationManager != null && locationManager.getAllProviders() != null && locationManager.getAllProviders().contains("network")) {
                locationManager.requestLocationUpdates("network", 20000, 5, dVar);
            }
            if (locationManager == null || locationManager.getAllProviders() == null || !locationManager.getAllProviders().contains("gps")) {
                return;
            }
            locationManager.requestLocationUpdates("gps", 20000, 5, dVar);
        }
    }

    public final void g(String str, String str2) throws Throwable {
        boolean z10;
        wh.b.a aVar = this.f9167e;
        aVar.getClass();
        if (SystemClock.uptimeMillis() - aVar.f16816a < FelinCountDownView.MIN_MILL) {
            z10 = aVar.f16817b;
        } else {
            boolean zA = wh.b.a("data_status_report", false);
            aVar.f16816a = SystemClock.uptimeMillis();
            aVar.f16817b = zA;
            z10 = zA;
        }
        if (z10) {
            uh.f.a().f16525d.a(new a(str, str2));
        } else {
            uh.a.C0212a.a("MtopPrefetchStatus is off by orange. ", str);
        }
    }

    public final JSONObject h(String str) {
        JSONObject object = null;
        try {
            if (!TextUtils.isEmpty(str)) {
                object = JSON.parseObject(str);
            }
        } catch (Exception e10) {
            uh.b.a("-30004", !TextUtils.isEmpty(e10.getMessage()) ? e10.getMessage() : "data prase error", new Object[0]);
        }
        synchronized (c.class) {
            if (object != null) {
                try {
                    this.f9168f = object;
                    this.f9169g = SystemClock.elapsedRealtime();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return object;
    }
}
