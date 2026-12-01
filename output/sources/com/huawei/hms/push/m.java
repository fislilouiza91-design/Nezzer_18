package com.huawei.hms.push;

import android.text.TextUtils;
import com.alipay.alipaysecuritysdk.rds.constant.DictionaryKeys;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.support.log.HMSLog;
import com.taobao.agoo.control.data.BaseDO;
import java.nio.charset.Charset;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class m {
    private int B;
    private String D;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f47518b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f47519c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f47520d;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private String f47528l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private String f47529m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private String f47530n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private String f47531o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private String f47532p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private String f47534r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private String f47535s;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private String f47542z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f47517a = "";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f47521e = "";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f47522f = "";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f47523g = "";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f47524h = "";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f47525i = "";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f47526j = "";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f47527k = "";

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private String f47533q = "";

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f47536t = i.STYLE_DEFAULT.ordinal();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private String f47537u = "";

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private String f47538v = "";

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private String f47539w = "";

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f47540x = 0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f47541y = 0;
    private String A = "";
    private String C = "";
    private String E = "";
    private String F = "";

    public m(byte[] bArr, byte[] bArr2) {
        Charset charset = k.f47515a;
        this.f47534r = new String(bArr, charset);
        this.f47535s = new String(bArr2, charset);
    }

    private JSONObject a(JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put(RemoteMessageConst.MessageBody.MSG_CONTENT, jSONObject);
        jSONObject2.put("group", this.f47517a);
        jSONObject2.put("tag", this.A);
        jSONObject2.put(RemoteMessageConst.Notification.AUTO_CANCEL, this.f47540x);
        jSONObject2.put(RemoteMessageConst.Notification.VISIBILITY, this.f47541y);
        jSONObject2.put(RemoteMessageConst.Notification.WHEN, this.f47542z);
        return jSONObject2;
    }

    private JSONObject b(JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put(BaseDO.JSON_CMD, this.f47523g);
        jSONObject2.put("content", this.f47524h);
        jSONObject2.put(RemoteMessageConst.Notification.NOTIFY_ICON, this.f47525i);
        jSONObject2.put(RemoteMessageConst.Notification.NOTIFY_TITLE, this.f47526j);
        jSONObject2.put("notifySummary", this.f47527k);
        jSONObject2.put("param", jSONObject);
        return jSONObject2;
    }

    private void c(JSONObject jSONObject) throws JSONException {
        if (jSONObject.has("ap")) {
            String string = jSONObject.getString("ap");
            StringBuilder sb2 = new StringBuilder();
            if (TextUtils.isEmpty(string) || string.length() >= 48) {
                this.f47520d = string.substring(0, 48);
                return;
            }
            int length = 48 - string.length();
            for (int i12 = 0; i12 < length; i12++) {
                sb2.append("0");
            }
            sb2.append(string);
            this.f47520d = sb2.toString();
        }
    }

    private boolean d(JSONObject jSONObject) throws JSONException {
        if (jSONObject == null) {
            return false;
        }
        if (jSONObject.has(RemoteMessageConst.Notification.CLICK_ACTION)) {
            this.f47529m = jSONObject.getString(RemoteMessageConst.Notification.CLICK_ACTION);
        }
        if (jSONObject.has(RemoteMessageConst.Notification.INTENT_URI)) {
            this.f47519c = jSONObject.getString(RemoteMessageConst.Notification.INTENT_URI);
        }
        if (jSONObject.has(DictionaryKeys.V2_PACKAGENAME)) {
            this.f47528l = jSONObject.getString(DictionaryKeys.V2_PACKAGENAME);
            return true;
        }
        HMSLog.d("PushSelfShowLog", "appPackageName is null");
        return false;
    }

    private boolean e(JSONObject jSONObject) throws JSONException {
        if (!jSONObject.has(RemoteMessageConst.MSGID)) {
            HMSLog.i("PushSelfShowLog", "msgId == null");
            return false;
        }
        Object obj = jSONObject.get(RemoteMessageConst.MSGID);
        if (obj instanceof String) {
            this.f47521e = (String) obj;
            return true;
        }
        if (!(obj instanceof Integer)) {
            return true;
        }
        this.f47521e = String.valueOf(((Integer) obj).intValue());
        return true;
    }

    private boolean f(JSONObject jSONObject) {
        HMSLog.d("PushSelfShowLog", "enter parseNotifyParam");
        try {
            JSONObject jSONObject2 = jSONObject.getJSONObject(RemoteMessageConst.MessageBody.NOTIFY_DETAIL);
            if (jSONObject2.has("style")) {
                this.f47536t = jSONObject2.getInt("style");
            }
            this.f47537u = jSONObject2.optString("bigTitle");
            this.f47538v = jSONObject2.optString("bigContent");
            this.E = jSONObject2.optString("icon");
            return true;
        } catch (JSONException e12) {
            HMSLog.i("PushSelfShowLog", e12.toString());
            return false;
        }
    }

    private void g(JSONObject jSONObject) {
        this.f47517a = jSONObject.optString("group");
        HMSLog.d("PushSelfShowLog", "NOTIFY_GROUP:" + this.f47517a);
        this.f47540x = jSONObject.optInt(RemoteMessageConst.Notification.AUTO_CANCEL, 1);
        HMSLog.d("PushSelfShowLog", "autoCancel: " + this.f47540x);
        this.f47541y = jSONObject.optInt(RemoteMessageConst.Notification.VISIBILITY, 0);
        this.f47542z = jSONObject.optString(RemoteMessageConst.Notification.WHEN);
        this.A = jSONObject.optString("tag");
    }

    private boolean h(JSONObject jSONObject) {
        try {
            JSONObject jSONObject2 = jSONObject.getJSONObject("param");
            if (jSONObject2.has("autoClear")) {
                this.f47518b = jSONObject2.getInt("autoClear");
            } else {
                this.f47518b = 0;
            }
            if (!"app".equals(this.f47523g) && !"cosa".equals(this.f47523g)) {
                if ("url".equals(this.f47523g)) {
                    k(jSONObject2);
                    return true;
                }
                if (!"rp".equals(this.f47523g)) {
                    return true;
                }
                j(jSONObject2);
                return true;
            }
            d(jSONObject2);
            return true;
        } catch (Exception e12) {
            HMSLog.e("PushSelfShowLog", "ParseParam error ", e12);
            return false;
        }
    }

    private boolean i(JSONObject jSONObject) throws JSONException {
        if (jSONObject.has(RemoteMessageConst.MessageBody.PS_CONTENT)) {
            JSONObject jSONObject2 = jSONObject.getJSONObject(RemoteMessageConst.MessageBody.PS_CONTENT);
            this.f47523g = jSONObject2.getString(BaseDO.JSON_CMD);
            this.f47524h = jSONObject2.optString("content");
            this.f47525i = jSONObject2.optString(RemoteMessageConst.Notification.NOTIFY_ICON);
            this.f47526j = jSONObject2.optString(RemoteMessageConst.Notification.NOTIFY_TITLE);
            this.f47527k = jSONObject2.optString("notifySummary");
            this.D = jSONObject2.optString(RemoteMessageConst.Notification.TICKER);
            if ((!jSONObject2.has(RemoteMessageConst.MessageBody.NOTIFY_DETAIL) || f(jSONObject2)) && jSONObject2.has("param")) {
                return h(jSONObject2);
            }
        }
        return false;
    }

    private boolean j(JSONObject jSONObject) throws JSONException {
        if (jSONObject == null) {
            return false;
        }
        if (jSONObject.has(DictionaryKeys.V2_PACKAGENAME)) {
            this.f47528l = jSONObject.getString(DictionaryKeys.V2_PACKAGENAME);
        }
        if (!jSONObject.has("rpt") || !jSONObject.has("rpl")) {
            HMSLog.d("PushSelfShowLog", "rpl or rpt is null");
            return false;
        }
        this.f47531o = jSONObject.getString("rpl");
        this.f47532p = jSONObject.getString("rpt");
        if (!jSONObject.has("rpct")) {
            return true;
        }
        this.f47533q = jSONObject.getString("rpct");
        return true;
    }

    private boolean k(JSONObject jSONObject) throws JSONException {
        if (jSONObject == null) {
            return false;
        }
        if (!jSONObject.has("url")) {
            HMSLog.d("PushSelfShowLog", "url is null");
            return false;
        }
        this.f47530n = jSONObject.getString("url");
        if (jSONObject.has(DictionaryKeys.V2_PACKAGENAME)) {
            this.f47528l = jSONObject.getString(DictionaryKeys.V2_PACKAGENAME);
        }
        if (!jSONObject.has("rpt") || !jSONObject.has("rpl")) {
            return true;
        }
        this.f47531o = jSONObject.getString("rpl");
        this.f47532p = jSONObject.getString("rpt");
        if (!jSONObject.has("rpct")) {
            return true;
        }
        this.f47533q = jSONObject.getString("rpct");
        return true;
    }

    private JSONObject r() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("style", this.f47536t);
        jSONObject.put("bigTitle", this.f47537u);
        jSONObject.put("bigContent", this.f47538v);
        jSONObject.put("bigPic", this.f47539w);
        return jSONObject;
    }

    private JSONObject v() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("autoClear", this.f47518b);
        jSONObject.put("url", this.f47530n);
        jSONObject.put("rpl", this.f47531o);
        jSONObject.put("rpt", this.f47532p);
        jSONObject.put("rpct", this.f47533q);
        jSONObject.put(DictionaryKeys.V2_PACKAGENAME, this.f47528l);
        jSONObject.put(RemoteMessageConst.Notification.CLICK_ACTION, this.f47529m);
        jSONObject.put(RemoteMessageConst.Notification.INTENT_URI, this.f47519c);
        return jSONObject;
    }

    public String l() {
        return this.f47517a;
    }

    public String m() {
        return this.E;
    }

    public String n() {
        return this.f47519c;
    }

    public byte[] o() {
        try {
            return a(a(b(v()), r())).toString().getBytes(k.f47515a);
        } catch (JSONException e12) {
            HMSLog.e("PushSelfShowLog", "getMsgData failed JSONException:", e12);
            return new byte[0];
        }
    }

    public String p() {
        HMSLog.d("PushSelfShowLog", "msgId =" + this.f47521e);
        return this.f47521e;
    }

    public String q() {
        return this.A;
    }

    public int s() {
        return this.B;
    }

    public String t() {
        return this.f47527k;
    }

    public String u() {
        return this.f47526j;
    }

    public int w() {
        return this.f47536t;
    }

    public String x() {
        return this.D;
    }

    public byte[] y() {
        return this.f47535s.getBytes(k.f47515a);
    }

    public boolean z() {
        try {
            if (TextUtils.isEmpty(this.f47534r)) {
                HMSLog.d("PushSelfShowLog", "msg is null");
                return false;
            }
            JSONObject jSONObject = new JSONObject(this.f47534r);
            g(jSONObject);
            JSONObject jSONObject2 = jSONObject.getJSONObject(RemoteMessageConst.MessageBody.MSG_CONTENT);
            if (!e(jSONObject2)) {
                return false;
            }
            this.f47522f = jSONObject2.optString("dispPkgName");
            c(jSONObject2);
            this.B = jSONObject2.optInt(RemoteMessageConst.Notification.NOTIFY_ID, -1);
            this.C = jSONObject2.optString("data");
            this.F = jSONObject2.optString(RemoteMessageConst.ANALYTIC_INFO);
            return i(jSONObject2);
        } catch (JSONException unused) {
            HMSLog.d("PushSelfShowLog", "parse message exception.");
            return false;
        } catch (Exception e12) {
            HMSLog.d("PushSelfShowLog", e12.toString());
            return false;
        }
    }

    private JSONObject a(JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("dispPkgName", this.f47522f);
        jSONObject3.put(RemoteMessageConst.MSGID, this.f47521e);
        jSONObject3.put("ap", this.f47520d);
        jSONObject3.put(RemoteMessageConst.Notification.NOTIFY_ID, this.B);
        jSONObject3.put(RemoteMessageConst.MessageBody.PS_CONTENT, jSONObject);
        jSONObject3.put(RemoteMessageConst.MessageBody.NOTIFY_DETAIL, jSONObject2);
        jSONObject3.put(RemoteMessageConst.Notification.TICKER, this.D);
        jSONObject3.put("data", this.C);
        return jSONObject3;
    }

    public String b() {
        return this.F;
    }

    public String d() {
        return this.f47528l;
    }

    public String g() {
        return this.f47538v;
    }

    public int e() {
        return this.f47540x;
    }

    public int f() {
        return this.f47518b;
    }

    public String j() {
        return this.f47524h;
    }

    public String c() {
        return this.f47520d;
    }

    public String k() {
        return this.f47522f;
    }

    public String h() {
        return this.f47537u;
    }

    public String i() {
        return this.f47523g;
    }

    public String a() {
        return this.f47529m;
    }

    public void a(int i12) {
        this.B = i12;
    }
}
