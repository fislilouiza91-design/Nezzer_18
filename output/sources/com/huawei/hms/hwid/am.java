package com.huawei.hms.hwid;

import aa0.z0;
import com.iap.ac.android.rpc.multigateway.RpcGatewayConstants;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class am {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected String f47376a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected String f47377b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected long f47378c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected String f47379d;

    public String a() {
        return this.f47376a;
    }

    public void b(String str) {
        this.f47376a = str;
    }

    public void c(String str) {
        this.f47377b = str;
    }

    public void d(String str) {
        this.f47379d = str;
    }

    public JSONObject e() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.putOpt(RpcGatewayConstants.APP_ID, this.f47376a);
        jSONObject.putOpt("packageName", this.f47377b);
        jSONObject.put("hmsSdkVersion", this.f47378c);
        jSONObject.putOpt("subAppId", this.f47379d);
        return jSONObject;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("HuaweiIdCpClientInfo{appId='");
        sb2.append(this.f47376a);
        sb2.append("', packageName='");
        sb2.append(this.f47377b);
        sb2.append("', hmsSdkVersion=");
        sb2.append(this.f47378c);
        sb2.append("', subAppId=");
        return z0.b(sb2, this.f47379d, '}');
    }

    public void a(long j12) {
        this.f47378c = j12;
    }

    public long b() {
        return this.f47378c;
    }

    public String c() {
        return this.f47379d;
    }

    public String d() throws JSONException {
        return e().toString();
    }
}
