package d3;

import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import anet.channel.util.ALog;
import com.taobao.android.tlog.protocol.Constants;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap f50733a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SharedPreferences f50734b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f50735c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile long f50736d;

    /* JADX INFO: renamed from: d3.a$a, reason: collision with other inner class name */
    public static class C0482a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f50737a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f50738b;
    }

    public a() {
        this.f50733a = new ConcurrentHashMap();
        this.f50735c = "default_detect";
        this.f50736d = 21600000L;
        this.f50735c = "networksdk_ipv6_history_records";
        this.f50734b = PreferenceManager.getDefaultSharedPreferences(anet.channel.g.d());
        c("networksdk_ipv6_history_records");
    }

    public final int a(String str) {
        synchronized (this.f50733a) {
            try {
                C0482a c0482a = (C0482a) this.f50733a.get(str);
                if (c0482a == null) {
                    return -1;
                }
                return c0482a.f50738b ? 1 : 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final boolean b(String str) {
        synchronized (this.f50733a) {
            try {
                C0482a c0482a = (C0482a) this.f50733a.get(str);
                if (c0482a == null) {
                    return true;
                }
                return !(System.currentTimeMillis() - c0482a.f50737a < this.f50736d);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void c(String str) {
        String string = this.f50734b.getString(str, null);
        if (TextUtils.isEmpty(string)) {
            return;
        }
        try {
            JSONArray jSONArray = new JSONArray(string);
            for (int i12 = 0; i12 < jSONArray.length(); i12++) {
                JSONObject jSONObject = (JSONObject) jSONArray.get(i12);
                C0482a c0482a = new C0482a();
                String string2 = jSONObject.getString("networkUniqueId");
                c0482a.f50737a = jSONObject.getLong("time");
                c0482a.f50738b = jSONObject.getBoolean("enable");
                ALog.e("awcn.DetectHistoryRecord", "load detect: " + str + ", enable:" + c0482a.f50738b, null, new Object[0]);
                if (System.currentTimeMillis() - c0482a.f50737a < this.f50736d) {
                    synchronized (this.f50733a) {
                        this.f50733a.put(string2, c0482a);
                    }
                }
            }
            ALog.e("awcn.DetectHistoryRecord", "DetectHistoryRecord load success.", null, Constants.KEY_FILE_NAME, str, "content", jSONArray.toString());
        } catch (JSONException unused) {
        }
    }

    public final void d(String str, boolean z12) {
        C0482a c0482a = new C0482a();
        c0482a.f50738b = z12;
        c0482a.f50737a = System.currentTimeMillis();
        JSONArray jSONArray = new JSONArray();
        synchronized (this.f50733a) {
            this.f50733a.put(str, c0482a);
            for (Map.Entry entry : this.f50733a.entrySet()) {
                String str2 = (String) entry.getKey();
                C0482a c0482a2 = (C0482a) entry.getValue();
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("networkUniqueId", str2);
                    jSONObject.put("time", c0482a2.f50737a);
                    jSONObject.put("enable", c0482a2.f50738b);
                    jSONArray.put(jSONObject);
                } catch (JSONException e12) {
                    e12.printStackTrace();
                }
            }
        }
        this.f50734b.edit().putString(this.f50735c, jSONArray.toString()).apply();
    }

    public a(long j12) {
        this.f50733a = new ConcurrentHashMap();
        this.f50735c = "default_detect";
        this.f50736d = 21600000L;
        this.f50735c = "networksdk_http3_history_records";
        this.f50736d = j12;
        this.f50734b = PreferenceManager.getDefaultSharedPreferences(anet.channel.g.d());
        c("networksdk_http3_history_records");
    }
}
