package com.huawei.hms.hatool;

import android.os.Build;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class h1 extends p {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f47212f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f47213g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f47214h;

    @Override // com.huawei.hms.hatool.s
    public JSONObject a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("_rom_ver", this.f47214h);
        jSONObject.put("_emui_ver", this.f47311a);
        jSONObject.put("_model", Build.MODEL);
        jSONObject.put("_mcc", this.f47212f);
        jSONObject.put("_mnc", this.f47213g);
        jSONObject.put("_package_name", this.f47312b);
        jSONObject.put("_app_ver", this.f47313c);
        jSONObject.put("_lib_ver", "2.2.0.313");
        jSONObject.put("_channel", this.f47314d);
        jSONObject.put("_lib_name", "hianalytics");
        jSONObject.put("_oaid_tracking_flag", this.f47315e);
        return jSONObject;
    }

    public void f(String str) {
        this.f47212f = str;
    }

    public void g(String str) {
        this.f47213g = str;
    }

    public void h(String str) {
        this.f47214h = str;
    }
}
