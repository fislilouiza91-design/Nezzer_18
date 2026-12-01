package com.huawei.hms.framework.network.grs.g;

import android.text.TextUtils;
import com.huawei.hms.api.ConnectionResult;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.common.StringUtils;
import com.taobao.agoo.control.data.BaseDO;
import java.nio.ByteBuffer;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class d {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final String f47121o = "d";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Map<String, List<String>> f47122a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private byte[] f47123b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f47124c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f47125d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f47126e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f47127f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f47128g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f47129h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f47130i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f47131j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f47132k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private String f47133l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Exception f47134m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private String f47135n;

    public d(int i12, Map<String, List<String>> map, byte[] bArr, long j12) {
        this.f47129h = 2;
        this.f47130i = ConnectionResult.RESOLUTION_REQUIRED;
        this.f47131j = "";
        this.f47132k = 0L;
        this.f47133l = "";
        this.f47124c = i12;
        this.f47122a = map;
        this.f47123b = ByteBuffer.wrap(bArr).array();
        this.f47125d = j12;
        s();
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0059  */
    private void p() {
        int i12;
        if (m()) {
            Logger.i(f47121o, "GRSSDK get httpcode{304} not any changed.");
            c(1);
            return;
        }
        if (!o()) {
            Logger.i(f47121o, "GRSSDK parse server body all failed.");
            c(2);
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(StringUtils.byte2Str(this.f47123b));
            if (jSONObject.has("isSuccess")) {
                if (jSONObject.getInt("isSuccess") == 1) {
                    i12 = 1;
                } else {
                    i12 = 2;
                }
            } else if (!jSONObject.has(BaseDO.JSON_ERRORCODE)) {
                Logger.e(f47121o, "sth. wrong because server errorcode's key.");
                i12 = -1;
            } else if (jSONObject.getInt(BaseDO.JSON_ERRORCODE) == 0) {
                i12 = 1;
            } else {
                i12 = 2;
            }
            if (i12 != 1 && jSONObject.has("services")) {
                i12 = 0;
            }
            c(i12);
            if (i12 == 1 || i12 == 0) {
                f(jSONObject.has("services") ? jSONObject.getJSONObject("services").toString() : "");
                e(jSONObject.has("errorList") ? jSONObject.getJSONObject("errorList").toString() : "");
            } else {
                b(jSONObject.has("errorCode") ? jSONObject.getInt("errorCode") : ConnectionResult.RESOLUTION_REQUIRED);
                d(jSONObject.has("errorDesc") ? jSONObject.getString("errorDesc") : "");
            }
        } catch (JSONException e12) {
            Logger.w(f47121o, "GrsResponse GrsResponse(String result) JSONException: %s", StringUtils.anonymizeMessage(e12.getMessage()));
            c(2);
        }
    }

    private void q() {
        if (o() || n() || m()) {
            Map<String, String> mapR = r();
            if (mapR.size() <= 0) {
                Logger.w(f47121o, "parseHeader {headers.size() <= 0}");
                return;
            }
            try {
                if (o() || m()) {
                    b(mapR);
                    a(mapR);
                }
                if (n()) {
                    c(mapR);
                }
            } catch (JSONException e12) {
                Logger.w(f47121o, "parseHeader catch JSONException: %s", StringUtils.anonymizeMessage(e12.getMessage()));
            }
        }
    }

    private Map<String, String> r() {
        HashMap map = new HashMap(16);
        Map<String, List<String>> map2 = this.f47122a;
        if (map2 == null || map2.size() <= 0) {
            Logger.v(f47121o, "parseRespHeaders {respHeaders == null} or {respHeaders.size() <= 0}");
            return map;
        }
        for (Map.Entry<String, List<String>> entry : this.f47122a.entrySet()) {
            String key = entry.getKey();
            Iterator<String> it = entry.getValue().iterator();
            while (it.hasNext()) {
                map.put(key, it.next());
            }
        }
        return map;
    }

    private void s() {
        q();
        p();
    }

    public String a() {
        return this.f47131j;
    }

    public int b() {
        return this.f47124c;
    }

    public int c() {
        return this.f47130i;
    }

    public Exception d() {
        return this.f47134m;
    }

    public String e() {
        return this.f47133l;
    }

    public int f() {
        return this.f47129h;
    }

    public long g() {
        return this.f47127f;
    }

    public long h() {
        return this.f47126e;
    }

    public long i() {
        return this.f47125d;
    }

    public String j() {
        return this.f47128g;
    }

    public long k() {
        return this.f47132k;
    }

    public String l() {
        return this.f47135n;
    }

    public boolean m() {
        return this.f47124c == 304;
    }

    public boolean n() {
        return this.f47124c == 503;
    }

    public boolean o() {
        return this.f47124c == 200;
    }

    public d(Exception exc, long j12) {
        this.f47124c = 0;
        this.f47129h = 2;
        this.f47130i = ConnectionResult.RESOLUTION_REQUIRED;
        this.f47131j = "";
        this.f47132k = 0L;
        this.f47133l = "";
        this.f47134m = exc;
        this.f47125d = j12;
    }

    private void b(int i12) {
        this.f47130i = i12;
    }

    private void c(int i12) {
        this.f47129h = i12;
    }

    private void d(String str) {
    }

    private void e(String str) {
    }

    private void f(String str) {
        this.f47128g = str;
    }

    public void a(int i12) {
    }

    private void c(long j12) {
        this.f47132k = j12;
    }

    public void a(long j12) {
        this.f47127f = j12;
    }

    public void b(long j12) {
        this.f47126e = j12;
    }

    private void c(String str) {
        this.f47131j = str;
    }

    public void a(String str) {
        this.f47133l = str;
    }

    public void b(String str) {
        this.f47135n = str;
    }

    private void a(Map<String, String> map) {
        if (!map.containsKey("ETag")) {
            Logger.i(f47121o, "Response Heads has not Etag");
            return;
        }
        String str = map.get("ETag");
        if (TextUtils.isEmpty(str)) {
            Logger.i(f47121o, "The Response Heads Etag is Empty");
        } else {
            Logger.i(f47121o, "success get Etag from server");
            a(str);
        }
    }

    private void b(Map<String, String> map) {
        long time;
        if (map.containsKey("Cache-Control")) {
            String str = map.get("Cache-Control");
            if (TextUtils.isEmpty(str) || !str.contains("max-age=")) {
                time = 0;
            } else {
                try {
                    time = Long.parseLong(str.substring(str.indexOf("max-age=") + 8));
                    try {
                        Logger.v(f47121o, "Cache-Control value{%s}", Long.valueOf(time));
                    } catch (NumberFormatException e12) {
                        e = e12;
                        Logger.w(f47121o, "getExpireTime addHeadersToResult NumberFormatException", e);
                    }
                } catch (NumberFormatException e13) {
                    e = e13;
                    time = 0;
                }
            }
        } else {
            if (map.containsKey("Expires")) {
                String str2 = map.get("Expires");
                Logger.v(f47121o, "expires is{%s}", str2);
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEE, d MMM yyyy HH:mm:ss 'GMT'", Locale.ROOT);
                String str3 = map.containsKey("Date") ? map.get("Date") : null;
                try {
                    time = (simpleDateFormat.parse(str2).getTime() - (TextUtils.isEmpty(str3) ? new Date() : simpleDateFormat.parse(str3)).getTime()) / 1000;
                } catch (ParseException e14) {
                    Logger.w(f47121o, "getExpireTime ParseException.", e14);
                    time = 0;
                }
            } else {
                Logger.i(f47121o, "response headers neither contains Cache-Control nor Expires.");
            }
            time = 0;
        }
        if (time <= 0 || time > 2592000) {
            time = 86400;
        }
        long j12 = time * 1000;
        Logger.i(f47121o, "convert expireTime{%s}", Long.valueOf(j12));
        c(String.valueOf(System.currentTimeMillis() + j12));
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0021  */
    private void c(Map<String, String> map) {
        long j12;
        if (map.containsKey("Retry-After")) {
            String str = map.get("Retry-After");
            if (TextUtils.isEmpty(str)) {
                j12 = 0;
            } else {
                try {
                    j12 = Long.parseLong(str);
                } catch (NumberFormatException e12) {
                    Logger.w(f47121o, "getRetryAfter addHeadersToResult NumberFormatException", e12);
                    j12 = 0;
                }
            }
        } else {
            j12 = 0;
        }
        long j13 = j12 * 1000;
        Logger.v(f47121o, "convert retry-afterTime{%s}", Long.valueOf(j13));
        c(j13);
    }
}
