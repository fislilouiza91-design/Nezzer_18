package lib.android.paypal.com.magnessdk;

import java.util.BitSet;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class f extends c {
    public static BitSet b = null;
    public static boolean c = false;
    public static JSONArray d;
    public JSONObject a;

    public static boolean e(int i) {
        return b.get(i);
    }

    public static boolean f(String str) {
        boolean z = lib.android.paypal.com.magnessdk.log.a.a;
        String[] strArrSplit = str.split("\\.");
        String[] strArrSplit2 = "5.0".split("\\.");
        int i = 0;
        while (i < strArrSplit.length && i < strArrSplit2.length && strArrSplit[i].equals(strArrSplit2[i])) {
            i++;
        }
        return Integer.valueOf(Integer.signum((i >= strArrSplit.length || i >= strArrSplit2.length) ? strArrSplit.length - strArrSplit2.length : Integer.valueOf(strArrSplit[i]).compareTo(Integer.valueOf(strArrSplit2[i])))).intValue() >= 0;
    }

    public static void g(JSONObject jSONObject) {
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(c.j.NOT_COLLECTABLE.toString());
        if (jSONArrayOptJSONArray != null) {
            d = jSONArrayOptJSONArray;
        }
        BitSet bitSet = new BitSet(128);
        b = bitSet;
        bitSet.set(0, 128, true);
        for (int i = 0; jSONArrayOptJSONArray != null && i < jSONArrayOptJSONArray.length(); i++) {
            try {
                b.set(jSONArrayOptJSONArray.getInt(i), false);
            } catch (JSONException e) {
                lib.android.paypal.com.magnessdk.log.a.a(f.class, e);
            }
        }
    }
}
