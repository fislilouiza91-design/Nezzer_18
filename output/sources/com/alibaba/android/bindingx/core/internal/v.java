package com.alibaba.android.bindingx.core.internal;

import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.ahe.jscore.sdk.render.common.Constants;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class v {
    public static Object a(Object obj) throws JSONException {
        if (obj == JSONObject.NULL) {
            return null;
        }
        if (obj instanceof JSONObject) {
            return g((JSONObject) obj);
        }
        if (!(obj instanceof JSONArray)) {
            return obj;
        }
        JSONArray jSONArray = (JSONArray) obj;
        if (jSONArray == null) {
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList();
        for (int i12 = 0; i12 < jSONArray.length(); i12++) {
            arrayList.add(a(jSONArray.get(i12)));
        }
        return arrayList;
    }

    public static double b(Map<String, Object> map, String str, double d12) {
        Object obj;
        if (map != null && !TextUtils.isEmpty(str) && (obj = map.get(str)) != null) {
            if (obj instanceof Double) {
                return ((Double) obj).doubleValue();
            }
            try {
                return obj instanceof String ? Double.parseDouble((String) obj) : Double.valueOf(obj.toString()).doubleValue();
            } catch (Throwable unused) {
            }
        }
        return d12;
    }

    @Nullable
    public static m c(@NonNull String str, @NonNull Map map) {
        JSONObject jSONObject;
        Object obj = map.get(str);
        if (obj != null) {
            if (obj instanceof String) {
                return new m(null, (String) obj, null);
            }
            if (obj instanceof Map) {
                try {
                    jSONObject = new JSONObject((Map) obj);
                } catch (Throwable unused) {
                    jSONObject = null;
                }
                if (jSONObject == null) {
                    return new m(null, null, null);
                }
                String strOptString = jSONObject.optString(FirebaseAnalytics.Param.ORIGIN, null);
                Object objOpt = jSONObject.opt("transformed");
                if (objOpt == null) {
                    return new m(null, null, null);
                }
                if (objOpt instanceof JSONObject) {
                    return new m(strOptString, null, (JSONObject) objOpt);
                }
                return objOpt instanceof String ? new m(strOptString, (String) objOpt, null) : new m(strOptString, String.valueOf(obj), null);
            }
        }
        return null;
    }

    @Nullable
    public static String d(@NonNull String str, @NonNull Map map) {
        Object obj = map.get(str);
        if (obj == null) {
            return null;
        }
        return obj instanceof String ? (String) obj : obj.toString();
    }

    public static int e(int i12, @NonNull Context context) {
        return (int) (context.getApplicationContext().getResources().getDisplayMetrics().density * i12 * 5.0f);
    }

    @Nullable
    public static Pair f(@NonNull View view, @Nullable String str) {
        int iIndexOf;
        int width;
        float f12;
        int height;
        if (TextUtils.isEmpty(str) || (iIndexOf = str.indexOf(32)) == -1) {
            return null;
        }
        int i12 = iIndexOf;
        while (i12 < str.length() && str.charAt(i12) == ' ') {
            i12++;
        }
        if (i12 >= str.length() || str.charAt(i12) == ' ') {
            return null;
        }
        String strTrim = str.substring(0, iIndexOf).trim();
        String strTrim2 = str.substring(i12, str.length()).trim();
        float f13 = 0.0f;
        if (Constants.Event.PARAM_DIRECTION_LEFT.equals(strTrim)) {
            f12 = 0.0f;
        } else {
            if (Constants.Event.PARAM_DIRECTION_RIGHT.equals(strTrim)) {
                width = view.getWidth();
            } else {
                width = "center".equals(strTrim) ? view.getWidth() / 2 : view.getWidth() / 2;
            }
            f12 = width;
        }
        if (!ProtocolConst.VAL_CORNER_TYPE_TOP.equals(strTrim2)) {
            if (ProtocolConst.VAL_CORNER_TYPE_BOTTOM.equals(strTrim2)) {
                height = view.getHeight();
            } else {
                height = "center".equals(strTrim2) ? view.getHeight() / 2 : view.getHeight() / 2;
            }
            f13 = height;
        }
        return new Pair(Float.valueOf(f12), Float.valueOf(f13));
    }

    public static Map<String, Object> g(JSONObject jSONObject) throws JSONException {
        if (jSONObject == null) {
            return Collections.EMPTY_MAP;
        }
        HashMap map = new HashMap();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            map.put(next, a(jSONObject.get(next)));
        }
        return map;
    }
}
