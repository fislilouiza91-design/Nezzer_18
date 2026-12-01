package com.braintreepayments.api;

import android.net.Uri;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Uri f41147a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f41148b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final JSONObject f41149c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f41150d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Uri f41151e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f41152f;

    public j0(int i12, Uri uri, JSONObject jSONObject, String str, Uri uri2, boolean z12) {
        this.f41147a = uri;
        this.f41148b = i12;
        this.f41149c = jSONObject;
        this.f41150d = str;
        this.f41151e = uri2;
        this.f41152f = z12;
    }

    public static j0 a(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject(str);
        int i12 = jSONObject.getInt("requestCode");
        String string = jSONObject.getString("url");
        return new j0(i12, Uri.parse(string), jSONObject.optJSONObject("metadata"), jSONObject.has("returnUrlScheme") ? jSONObject.getString("returnUrlScheme") : null, jSONObject.has("appLinkUri") ? Uri.parse(jSONObject.getString("appLinkUri")) : null, jSONObject.optBoolean("shouldNotify", true));
    }

    public final String b() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("requestCode", this.f41148b);
        jSONObject.put("url", this.f41147a.toString());
        jSONObject.put("returnUrlScheme", this.f41150d);
        jSONObject.put("shouldNotify", this.f41152f);
        JSONObject jSONObject2 = this.f41149c;
        if (jSONObject2 != null) {
            jSONObject.put("metadata", jSONObject2);
        }
        Uri uri = this.f41151e;
        if (uri != null) {
            jSONObject.put("appLinkUri", uri.toString());
        }
        return jSONObject.toString();
    }
}
