package android.taobao.windvane.config;

import android.taobao.windvane.connect.e;
import android.text.TextUtils;
import c1.n;
import com.alibaba.aliexpresshd.home.splash.pojo.SplashScreen;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;
import q0.o;
import y.h;
import y.p;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b extends android.taobao.windvane.connect.c<e> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f234a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ WVConfigManager.WVConfigUpdateFromType f235b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ WVConfigManager f236c;

    public b(WVConfigManager wVConfigManager, long j10, WVConfigManager.WVConfigUpdateFromType wVConfigUpdateFromType) {
        this.f236c = wVConfigManager;
        this.f234a = j10;
        this.f235b = wVConfigUpdateFromType;
    }

    @Override // android.taobao.windvane.connect.c
    public final void onError(int i10, String str) {
        n.a();
        if (o.getConfigMonitor() != null) {
            o.getConfigMonitor().didOccurUpdateConfigError("entry-NoNetwork", WVConfigUpdateCallback.CONFIG_UPDATE_STATUS.UNKNOWN_ERROR.ordinal(), str);
        }
        super.onError(i10, str);
    }

    /* JADX WARN: Code duplicated, block: B:64:0x014f  */
    /* JADX WARN: Code duplicated, block: B:73:? A[RETURN, SYNTHETIC] */
    @Override // android.taobao.windvane.connect.c
    public final void onFinish(e eVar, int i10) {
        int i11;
        JSONObject jSONObject;
        boolean z10;
        WVConfigManager.WVConfigUpdateFromType wVConfigUpdateFromType;
        ConcurrentHashMap<String, h> concurrentHashMap;
        long time;
        e eVar2 = eVar;
        WVConfigManager.WVConfigUpdateFromType wVConfigUpdateFromType2 = this.f235b;
        WVConfigManager wVConfigManager = this.f236c;
        long jCurrentTimeMillis = System.currentTimeMillis() - this.f234a;
        if (eVar2 == null) {
            return;
        }
        try {
            String str = new String(eVar2.f279c, "utf-8");
            try {
                jSONObject = new JSONObject(str);
                z10 = true;
            } catch (JSONException unused) {
                "parseJsonResult fail, str = ".concat(str);
                n.g();
                jSONObject = null;
                z10 = false;
            }
            if (!z10) {
                jSONObject = null;
            }
            if (o.getPackageMonitorInterface() != null) {
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                HashMap map = eVar2.f278b;
                if (map != null) {
                    String str2 = (String) map.get("Age");
                    if (TextUtils.isEmpty(str2)) {
                        str2 = (String) map.get("age");
                    }
                    String str3 = (String) map.get("Date");
                    if (TextUtils.isEmpty(str3)) {
                        str3 = (String) map.get("date");
                    }
                    long jLongValue = !TextUtils.isEmpty(str2) ? Long.valueOf(str2).longValue() * 1000 : 0L;
                    if (!TextUtils.isEmpty(str3)) {
                        if (TextUtils.isEmpty(str3)) {
                            time = 0;
                            jLongValue += time;
                        } else {
                            try {
                                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss 'GMT'", Locale.ENGLISH);
                                simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
                                time = simpleDateFormat.parse(str3.trim()).getTime();
                            } catch (ParseException e10) {
                                e10.printStackTrace();
                                time = 0;
                            }
                            jLongValue += time;
                        }
                        if (o.getConfigMonitor() != null) {
                            o.getConfigMonitor().didUpdateConfig("entry", wVConfigUpdateFromType2.ordinal(), jCurrentTimeMillis, i11, wVConfigManager.f221b.size());
                        }
                    }
                    if (jLongValue != 0) {
                        n.f();
                        o.getPackageMonitorInterface().uploadDiffTimeTime(jCurrentTimeMillis2 - jLongValue);
                    }
                }
            }
            if (p.a().b()) {
                wVConfigUpdateFromType = WVConfigManager.WVConfigUpdateFromType.WVConfigUpdateFromTypeLocaleChange;
                r0.e.getWvPackageAppConfig().requestFullConfigNextTime();
            } else {
                wVConfigUpdateFromType = wVConfigUpdateFromType2;
            }
            if (jSONObject != null && (concurrentHashMap = wVConfigManager.f221b) != null) {
                Enumeration<String> enumerationKeys = concurrentHashMap.keys();
                while (enumerationKeys.hasMoreElements()) {
                    String strNextElement = enumerationKeys.nextElement();
                    wVConfigManager.a(strNextElement, jSONObject.optString(strNextElement, SplashScreen.track.spmD), null, wVConfigUpdateFromType);
                }
                if (o.getConfigMonitor() != null) {
                    o.getConfigMonitor().didOccurUpdateConfigSuccess("entry");
                }
            }
            z0.d.c().d(7001);
            i11 = 1;
        } catch (Exception e11) {
            if (o.getConfigMonitor() != null) {
                o.getConfigMonitor().didOccurUpdateConfigError("entry", WVConfigUpdateCallback.CONFIG_UPDATE_STATUS.UNKNOWN_ERROR.ordinal(), "update entry error : " + e11.getMessage());
            }
            n.a();
            i11 = 0;
        }
        if (o.getConfigMonitor() != null) {
            o.getConfigMonitor().didUpdateConfig("entry", wVConfigUpdateFromType2.ordinal(), jCurrentTimeMillis, i11, wVConfigManager.f221b.size());
        }
    }
}
