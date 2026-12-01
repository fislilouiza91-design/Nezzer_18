package com.huawei.hms.hatool;

import com.taobao.accs.common.Constants;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class f1 extends n {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f47198b = "";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f47199c = "";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f47200d = "";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f47201e = "";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f47202f = "";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f47203g;

    @Override // com.huawei.hms.hatool.s
    public JSONObject a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("androidid", this.f47298a);
        jSONObject.put("oaid", this.f47203g);
        jSONObject.put("uuid", this.f47202f);
        jSONObject.put("upid", this.f47201e);
        jSONObject.put(Constants.KEY_IMEI, this.f47198b);
        jSONObject.put("sn", this.f47199c);
        jSONObject.put("udid", this.f47200d);
        return jSONObject;
    }

    public void b(String str) {
        this.f47198b = str;
    }

    public void c(String str) {
        this.f47203g = str;
    }

    public void d(String str) {
        this.f47199c = str;
    }

    public void e(String str) {
        this.f47200d = str;
    }

    public void f(String str) {
        this.f47201e = str;
    }

    public void g(String str) {
        this.f47202f = str;
    }
}
