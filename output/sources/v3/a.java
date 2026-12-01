package v3;

import android.text.TextUtils;
import anet.channel.util.ALog;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f71210a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f71211b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f71212c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final CopyOnWriteArrayList f71213d = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final CopyOnWriteArrayList f71214e = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C1011a f71215f = new C1011a();

    /* JADX INFO: renamed from: v3.a$a, reason: collision with other inner class name */
    public class C1011a implements c {
        public C1011a() {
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
                    CopyOnWriteArrayList copyOnWriteArrayList = aVar.f71213d;
                    if (copyOnWriteArrayList.isEmpty()) {
                        zA = false;
                    } else {
                        zA = a.a(aVar, value, copyOnWriteArrayList);
                    }
                }
                if (TextUtils.isEmpty(str)) {
                    zA2 = false;
                } else {
                    CopyOnWriteArrayList copyOnWriteArrayList2 = aVar.f71214e;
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
                    ALog.e("anet.CacheConfig", "containsKey", null, "key", str, ProtocolConst.KEY_CONTAINER, copyOnWriteArrayList);
                    return true;
                }
            }
        }
        return false;
    }

    public static a b(JSONObject jSONObject) {
        a aVar = new a();
        try {
            aVar.f71210a = jSONObject.getString("biz");
            aVar.f71211b = jSONObject.getLong("size");
            aVar.f71212c = jSONObject.optString("ab");
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(MtopJSBridge.MtopJSParam.REFERER);
            if (jSONArrayOptJSONArray != null) {
                for (int i12 = 0; i12 < jSONArrayOptJSONArray.length(); i12++) {
                    String string = jSONArrayOptJSONArray.getString(i12);
                    if (!TextUtils.isEmpty(string)) {
                        aVar.f71213d.add(string);
                    }
                }
            }
            JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("url");
            if (jSONArrayOptJSONArray2 != null) {
                for (int i13 = 0; i13 < jSONArrayOptJSONArray2.length(); i13++) {
                    String string2 = jSONArrayOptJSONArray2.getString(i13);
                    if (!TextUtils.isEmpty(string2)) {
                        aVar.f71214e.add(string2);
                    }
                }
            }
        } catch (Exception unused) {
        }
        return aVar;
    }
}
