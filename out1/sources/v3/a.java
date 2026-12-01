package v3;

import android.text.TextUtils;
import anet.channel.util.ALog;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f16569a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f16570b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f16571c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final CopyOnWriteArrayList f16572d = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final CopyOnWriteArrayList f16573e = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C0215a f16574f = new C0215a();

    /* JADX INFO: renamed from: v3.a$a, reason: collision with other inner class name */
    public class C0215a implements c {
        public C0215a() {
        }

        /* JADX WARN: Code duplicated, block: B:21:0x004e  */
        /* JADX WARN: Code duplicated, block: B:27:0x0062  */
        @Override // v3.c
        public final boolean a(String str, Map<String, String> map) {
            String value;
            boolean zA;
            boolean zA2;
            if (map != null && !map.containsKey("x-pv")) {
                Iterator<Map.Entry<String, String>> it = map.entrySet().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        value = null;
                        break;
                    }
                    Map.Entry<String, String> next = it.next();
                    if (next != null && "Referer".equalsIgnoreCase(next.getKey())) {
                        value = next.getValue();
                        break;
                    }
                }
                boolean zIsEmpty = TextUtils.isEmpty(value);
                a aVar = a.this;
                if (zIsEmpty) {
                    zA = false;
                } else {
                    CopyOnWriteArrayList copyOnWriteArrayList = aVar.f16572d;
                    if (copyOnWriteArrayList.isEmpty()) {
                        zA = false;
                    } else {
                        zA = a.a(aVar, value, copyOnWriteArrayList);
                    }
                }
                if (TextUtils.isEmpty(str)) {
                    zA2 = false;
                } else {
                    CopyOnWriteArrayList copyOnWriteArrayList2 = aVar.f16573e;
                    if (copyOnWriteArrayList2.isEmpty()) {
                        zA2 = false;
                    } else {
                        zA2 = a.a(aVar, str, copyOnWriteArrayList2);
                    }
                }
                if (zA || zA2) {
                    return true;
                }
            }
            return false;
        }
    }

    public static boolean a(a aVar, String str, CopyOnWriteArrayList copyOnWriteArrayList) {
        if (!TextUtils.isEmpty(str) && copyOnWriteArrayList != null) {
            Iterator it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                if (str.contains((String) it.next())) {
                    ALog.e("anet.CacheConfig", "containsKey", null, "key", str, "container", copyOnWriteArrayList);
                    return true;
                }
            }
        }
        return false;
    }

    public static a b(JSONObject jSONObject) {
        a aVar = new a();
        try {
            aVar.f16569a = jSONObject.getString("biz");
            aVar.f16570b = jSONObject.getLong("size");
            aVar.f16571c = jSONObject.optString("ab");
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("referer");
            if (jSONArrayOptJSONArray != null) {
                for (int i10 = 0; i10 < jSONArrayOptJSONArray.length(); i10++) {
                    String string = jSONArrayOptJSONArray.getString(i10);
                    if (!TextUtils.isEmpty(string)) {
                        aVar.f16572d.add(string);
                    }
                }
            }
            JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("url");
            if (jSONArrayOptJSONArray2 != null) {
                for (int i11 = 0; i11 < jSONArrayOptJSONArray2.length(); i11++) {
                    String string2 = jSONArrayOptJSONArray2.getString(i11);
                    if (!TextUtils.isEmpty(string2)) {
                        aVar.f16573e.add(string2);
                    }
                }
            }
        } catch (Exception unused) {
        }
        return aVar;
    }
}
