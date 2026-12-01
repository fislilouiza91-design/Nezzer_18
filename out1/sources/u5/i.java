package u5;

import android.text.TextUtils;
import com.ahe.android.hybridengine.widget.AHEScrollableLayout;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class i {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static Object a(JSONArray jSONArray, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1753083444")) {
            return iSurgeon.surgeon$dispatch("-1753083444", new Object[]{Integer.valueOf(i10), jSONArray, null});
        }
        if (i10 >= 0 && i10 < jSONArray.size()) {
            try {
                Object obj = jSONArray.get(i10);
                if (obj != null) {
                    return obj;
                }
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        }
        return null;
    }

    public static Object b(JSONObject jSONObject, String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-979501199")) {
            return iSurgeon.surgeon$dispatch("-979501199", new Object[]{str, jSONObject, str2});
        }
        if (!TextUtils.isEmpty(str) && jSONObject != null) {
            try {
                Object obj = jSONObject.get(str);
                if (obj != null) {
                    return obj;
                }
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        }
        return str2;
    }

    public static Boolean c(JSONObject jSONObject) {
        Boolean bool = Boolean.FALSE;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1035377979")) {
            return (Boolean) iSurgeon.surgeon$dispatch("-1035377979", new Object[]{"isRelative", jSONObject, bool});
        }
        if (!TextUtils.isEmpty("isRelative") && jSONObject != null) {
            try {
                Boolean bool2 = jSONObject.getBoolean("isRelative");
                if (bool2 != null) {
                    return bool2;
                }
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        }
        return bool;
    }

    public static int d(int i10, String str, JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "816650762")) {
            return ((Integer) iSurgeon.surgeon$dispatch("816650762", new Object[]{str, jSONObject, Integer.valueOf(i10)})).intValue();
        }
        if (!TextUtils.isEmpty(str) && jSONObject != null) {
            try {
                Integer integer = jSONObject.getInteger(str);
                if (integer != null) {
                    return integer.intValue();
                }
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        }
        return i10;
    }

    public static JSONArray e(JSONObject jSONObject) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "922828776")) {
            return (JSONArray) iSurgeon.surgeon$dispatch("922828776", new Object[]{AHEScrollableLayout.MSG_PROPERTY_data, jSONObject, null});
        }
        if (!TextUtils.isEmpty(AHEScrollableLayout.MSG_PROPERTY_data) && jSONObject != null) {
            try {
                JSONArray jSONArray = jSONObject.getJSONArray(AHEScrollableLayout.MSG_PROPERTY_data);
                if (jSONArray != null) {
                    return jSONArray;
                }
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        }
        return null;
    }
}
