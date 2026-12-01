package lib.android.paypal.com.magnessdk;

import java.util.BitSet;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class f extends c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static BitSet f61065b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static boolean f61066c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static JSONArray f61067d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public JSONObject f61068a;

    public static boolean e(int i12) {
        return f61065b.get(i12);
    }

    public static boolean f(String str) {
        boolean z12 = lib.android.paypal.com.magnessdk.log.a.f61099a;
        String[] strArrSplit = str.split("\\.");
        String[] strArrSplit2 = "5.0".split("\\.");
        int i12 = 0;
        while (i12 < strArrSplit.length && i12 < strArrSplit2.length && strArrSplit[i12].equals(strArrSplit2[i12])) {
            i12++;
        }
        return Integer.valueOf(Integer.signum((i12 >= strArrSplit.length || i12 >= strArrSplit2.length) ? strArrSplit.length - strArrSplit2.length : Integer.valueOf(strArrSplit[i12]).compareTo(Integer.valueOf(strArrSplit2[i12])))).intValue() >= 0;
    }

    public static void g(JSONObject jSONObject) {
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(c.j.NOT_COLLECTABLE.toString());
        if (jSONArrayOptJSONArray != null) {
            f61067d = jSONArrayOptJSONArray;
        }
        BitSet bitSet = new BitSet(128);
        f61065b = bitSet;
        bitSet.set(0, 128, true);
        for (int i12 = 0; jSONArrayOptJSONArray != null && i12 < jSONArrayOptJSONArray.length(); i12++) {
            try {
                f61065b.set(jSONArrayOptJSONArray.getInt(i12), false);
            } catch (JSONException e12) {
                lib.android.paypal.com.magnessdk.log.a.a(f.class, e12);
            }
        }
    }
}
