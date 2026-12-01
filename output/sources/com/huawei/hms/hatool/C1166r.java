package com.huawei.hms.hatool;

import android.text.TextUtils;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import java.io.UnsupportedEncodingException;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.huawei.hms.hatool.r, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class C1166r implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public List<q> f47335a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public o f47336b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public p f47337c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public s f47338d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f47339e = "";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f47340f;

    public C1166r(String str) {
        this.f47340f = str;
    }

    @Override // com.huawei.hms.hatool.s
    public JSONObject a() throws JSONException {
        String str;
        List<q> list = this.f47335a;
        if (list == null || list.size() == 0) {
            str = "Not have actionEvent to send";
        } else if (this.f47336b == null || this.f47337c == null || this.f47338d == null) {
            str = "model in wrong format";
        } else {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("header", this.f47336b.a());
            JSONObject jSONObject2 = new JSONObject();
            JSONObject jSONObjectA = this.f47338d.a();
            jSONObjectA.put("properties", this.f47337c.a());
            try {
                jSONObjectA.put("events_global_properties", new JSONObject(this.f47339e));
            } catch (JSONException unused) {
                jSONObjectA.put("events_global_properties", this.f47339e);
            }
            jSONObject2.put("events_common", jSONObjectA);
            JSONArray jSONArray = new JSONArray();
            Iterator<q> it = this.f47335a.iterator();
            while (it.hasNext()) {
                JSONObject jSONObjectA2 = it.next().a();
                if (jSONObjectA2 != null) {
                    jSONArray.put(jSONObjectA2);
                } else {
                    z.e("hmsSdk", "custom event is empty,delete this event");
                }
            }
            jSONObject2.put(ProtocolConst.KEY_EVENTS, jSONArray);
            try {
                String strA = d.a(u0.a(jSONObject2.toString().getBytes("UTF-8")), this.f47340f);
                if (TextUtils.isEmpty(strA)) {
                    z.e("hmsSdk", "eventInfo encrypt failed,report over!");
                    return null;
                }
                jSONObject.put("event", strA);
                return jSONObject;
            } catch (UnsupportedEncodingException unused2) {
                str = "getBitZip(): Unsupported coding : utf-8";
            }
        }
        z.e("hmsSdk", str);
        return null;
    }

    public void a(f1 f1Var) {
        this.f47338d = f1Var;
    }

    public void a(o oVar) {
        this.f47336b = oVar;
    }

    public void a(p pVar) {
        this.f47337c = pVar;
    }

    public void a(String str) {
        if (str != null) {
            this.f47339e = str;
        }
    }

    public void a(List<q> list) {
        this.f47335a = list;
    }
}
