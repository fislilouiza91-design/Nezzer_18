package d3;

import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import anet.channel.util.ALog;
import com.alibaba.analytics.core.model.Log;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap f12693a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SharedPreferences f12694b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f12695c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile long f12696d;

    /* JADX INFO: renamed from: d3.a$a, reason: collision with other inner class name */
    public static class C0103a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f12697a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f12698b;
    }

    public a() {
        this.f12693a = new ConcurrentHashMap();
        this.f12695c = "default_detect";
        this.f12696d = 21600000L;
        this.f12695c = "networksdk_ipv6_history_records";
        this.f12694b = PreferenceManager.getDefaultSharedPreferences(anet.channel.g.d());
        c("networksdk_ipv6_history_records");
    }

    public final int a(String str) {
        synchronized (this.f12693a) {
            try {
                C0103a c0103a = (C0103a) this.f12693a.get(str);
                if (c0103a == null) {
                    return -1;
                }
                return c0103a.f12698b ? 1 : 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final boolean b(String str) {
        synchronized (this.f12693a) {
            try {
                C0103a c0103a = (C0103a) this.f12693a.get(str);
                if (c0103a == null) {
                    return true;
                }
                return !(System.currentTimeMillis() - c0103a.f12697a < this.f12696d);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void c(String str) {
        String string = this.f12694b.getString(str, null);
        if (TextUtils.isEmpty(string)) {
            return;
        }
        try {
            JSONArray jSONArray = new JSONArray(string);
            for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                JSONObject jSONObject = (JSONObject) jSONArray.get(i10);
                C0103a c0103a = new C0103a();
                String string2 = jSONObject.getString("networkUniqueId");
                c0103a.f12697a = jSONObject.getLong(Log.FIELD_NAME_TIME);
                c0103a.f12698b = jSONObject.getBoolean("enable");
                ALog.e("awcn.DetectHistoryRecord", "load detect: " + str + ", enable:" + c0103a.f12698b, null, new Object[0]);
                if (System.currentTimeMillis() - c0103a.f12697a < this.f12696d) {
                    synchronized (this.f12693a) {
                        this.f12693a.put(string2, c0103a);
                    }
                }
            }
            ALog.e("awcn.DetectHistoryRecord", "DetectHistoryRecord load success.", null, "fileName", str, "content", jSONArray.toString());
        } catch (JSONException unused) {
        }
    }

    public final void d(String str, boolean z10) {
        C0103a c0103a = new C0103a();
        c0103a.f12698b = z10;
        c0103a.f12697a = System.currentTimeMillis();
        JSONArray jSONArray = new JSONArray();
        synchronized (this.f12693a) {
            this.f12693a.put(str, c0103a);
            for (Map.Entry entry : this.f12693a.entrySet()) {
                String str2 = (String) entry.getKey();
                C0103a c0103a2 = (C0103a) entry.getValue();
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("networkUniqueId", str2);
                    jSONObject.put(Log.FIELD_NAME_TIME, c0103a2.f12697a);
                    jSONObject.put("enable", c0103a2.f12698b);
                    jSONArray.put(jSONObject);
                } catch (JSONException e10) {
                    e10.printStackTrace();
                }
            }
        }
        this.f12694b.edit().putString(this.f12695c, jSONArray.toString()).apply();
    }

    public a(long j10) {
        this.f12693a = new ConcurrentHashMap();
        this.f12695c = "default_detect";
        this.f12696d = 21600000L;
        this.f12695c = "networksdk_http3_history_records";
        this.f12696d = j10;
        this.f12694b = PreferenceManager.getDefaultSharedPreferences(anet.channel.g.d());
        c("networksdk_http3_history_records");
    }
}
