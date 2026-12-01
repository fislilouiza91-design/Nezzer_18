package com.huawei.hms.hatool;

import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class q implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f47327a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f47328b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f47329c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f47330d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f47331e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f47332f;

    @Override // com.huawei.hms.hatool.s
    public JSONObject a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", this.f47327a);
        jSONObject.put("eventtime", this.f47330d);
        jSONObject.put("event", this.f47328b);
        jSONObject.put("event_session_name", this.f47331e);
        jSONObject.put("first_session_event", this.f47332f);
        if (TextUtils.isEmpty(this.f47329c)) {
            return null;
        }
        jSONObject.put("properties", new JSONObject(this.f47329c));
        return jSONObject;
    }

    public String b() {
        return this.f47330d;
    }

    public String c() {
        return this.f47327a;
    }

    public JSONObject d() throws JSONException {
        JSONObject jSONObjectA = a();
        jSONObjectA.put("properties", d.b(this.f47329c, e0.f().a()));
        return jSONObjectA;
    }

    public void e(String str) {
        this.f47332f = str;
    }

    public void f(String str) {
        this.f47331e = str;
    }

    public void a(String str) {
        this.f47329c = str;
    }

    public void b(String str) {
        this.f47328b = str;
    }

    public void c(String str) {
        this.f47330d = str;
    }

    public void d(String str) {
        this.f47327a = str;
    }

    public void a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        this.f47328b = jSONObject.optString("event");
        this.f47329c = jSONObject.optString("properties");
        this.f47329c = d.a(this.f47329c, e0.f().a());
        this.f47327a = jSONObject.optString("type");
        this.f47330d = jSONObject.optString("eventtime");
        this.f47331e = jSONObject.optString("event_session_name");
        this.f47332f = jSONObject.optString("first_session_event");
    }
}
