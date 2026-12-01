package ku1;

import android.text.TextUtils;
import android.util.Pair;
import com.lazada.msg.ui.component.translationpanel.i;
import com.taobao.wireless.security.sdk.nocaptcha.INoCaptchaComponent;
import hu1.j;
import java.util.ArrayList;
import java.util.HashMap;
import ju1.e;
import org.json.JSONArray;
import org.json.JSONObject;
import ou1.h;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class a implements e {
    public h a;
    public final String b;
    public final Pair<String, Integer> c;
    public final ju1.h d;

    public a(iu1.c cVar) throws Exception {
        iu1.c.b bVar = cVar.a;
        hu1.a aVarA = bVar.d.a();
        Pair<iu1.c.b.a, Integer> pairB = bVar.b(aVarA);
        if (((iu1.c.b.a) pairB.first).a.size() == 0) {
            ((iu1.c.b.a) pairB.first).a.add(new Pair(aVarA.c, pairB.second));
            ((iu1.c.b.a) pairB.first).a.add(new Pair(aVarA.d, pairB.second));
        }
        iu1.c.b.a aVar = (iu1.c.b.a) pairB.first;
        if (aVar.b >= aVar.a.size()) {
            ((iu1.c.b.a) pairB.first).b = 0;
        }
        iu1.c.b.a aVar2 = (iu1.c.b.a) pairB.first;
        this.c = (Pair) aVar2.a.get(aVar2.b);
        iu1.c.b bVar2 = cVar.a;
        String str = bVar2.d.a().c;
        this.b = str;
        long j = ((iu1.c.b.a) bVar2.b(bVar2.d.a()).first).f;
        j jVar = cVar.b;
        String str2 = jVar.a().b;
        String utdid = jVar.getUtdid();
        String userId = jVar.getUserId();
        String appVersion = jVar.getAppVersion();
        String strValueOf = String.valueOf((System.currentTimeMillis() / 1000) + j);
        HashMap mapA = android.taobao.windvane.jsbridge.c.a("content-type", "application/json;charset=utf-8", "x-arup-version", "2.1");
        mapA.put("host", mu1.b.c(str));
        mapA.put("x-arup-appkey", mu1.b.c(str2));
        mapA.put("x-arup-appversion", mu1.b.c(appVersion));
        mapA.put("x-arup-device-id", mu1.b.c(utdid));
        if (!TextUtils.isEmpty(userId)) {
            mapA.put("x-arup-userinfo", mu1.b.c(userId));
        }
        mapA.put("x-arup-timestamp", mu1.b.c(strValueOf));
        StringBuilder sb = new StringBuilder(128);
        sb.append("/dispatchUpload.api&");
        i.b(sb, str2, "&", appVersion, "&");
        sb.append(utdid);
        sb.append("&");
        sb.append(strValueOf);
        String strSignature = jVar.signature(sb.toString());
        if (iu1.b.b(2)) {
            iu1.b.a(2, "DeclareUploadActionRequest", "compute api sign:" + strSignature + ", input=" + ((Object) sb), null);
        }
        if (TextUtils.isEmpty(strSignature)) {
            if (iu1.b.b(16)) {
                iu1.b.a(16, "DeclareUploadActionRequest", "compute api sign failed.", null);
            }
            throw new Exception("compute api sign failed.");
        }
        mapA.put("x-arup-sign", mu1.b.c(strSignature));
        if (iu1.b.b(2)) {
            iu1.b.a(2, "DeclareUploadActionRequest", " create declare header:" + mapA.toString(), null);
        }
        this.d = new ju1.h(null, 0L, 0L, 0L, mapA, null, null, null);
    }

    public static lu1.a c(HashMap map, byte[] bArr, int i, int i2) throws Exception {
        if (map.get("x-arup-error-code") != null) {
            return new lu1.a(5, map);
        }
        String str = bArr != null ? new String(bArr, i, i2) : null;
        map.put("divided_length", Integer.toString(i2));
        JSONObject jSONObject = new JSONObject(str);
        JSONArray jSONArray = jSONObject.getJSONArray("apiServerList");
        ArrayList arrayList = new ArrayList(jSONArray.length());
        for (int length = jSONArray.length() - 1; length >= 0; length--) {
            JSONObject jSONObject2 = jSONArray.getJSONObject(length);
            arrayList.add(0, new Pair(jSONObject2.getString("ip"), Integer.valueOf(jSONObject2.getInt("port"))));
        }
        JSONArray jSONArray2 = jSONObject.getJSONArray("uploadServerList");
        ArrayList arrayList2 = new ArrayList();
        for (int length2 = jSONArray2.length() - 1; length2 >= 0; length2--) {
            JSONObject jSONObject3 = jSONArray2.getJSONObject(length2);
            arrayList2.add(0, new Pair(Boolean.valueOf(jSONObject3.getBoolean("encrypt")), new Pair(jSONObject3.getString("ip"), Integer.valueOf(jSONObject3.getInt("port")))));
        }
        return new lu1.a(map, jSONObject.getString(INoCaptchaComponent.token), Long.valueOf(jSONObject.getLong("expires")), arrayList, arrayList2);
    }

    @Override // ju1.e
    public final ju1.h b() {
        return this.d;
    }

    @Override // ju1.e
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public final h a() {
        h hVar = this.a;
        if (hVar != null) {
            return hVar;
        }
        StringBuilder sb = new StringBuilder(32);
        Pair<String, Integer> pair = this.c;
        if (((Integer) pair.second).intValue() == 443) {
            sb.append("https://");
            sb.append((String) pair.first);
            sb.append(":");
            sb.append(pair.second);
        } else {
            sb.append("http://");
            sb.append((String) pair.first);
        }
        sb.append("/dispatchUpload.api");
        h hVar2 = new h((String) pair.first, ((Integer) pair.second).intValue(), sb.toString(), this.b);
        this.a = hVar2;
        return hVar2;
    }

    @Override // ju1.e
    public final Pair a(HashMap map, byte[] bArr, int i, int i2) {
        if (map == null || bArr == null) {
            return new Pair(null, 0);
        }
        try {
            return new Pair(c(map, bArr, i, i2), Integer.valueOf(i2));
        } catch (Exception e) {
            if (iu1.b.b(2)) {
                iu1.b.a(2, "DeclareUploadActionRequest", e.toString(), null);
            }
            return new Pair(null, -1);
        }
    }
}
