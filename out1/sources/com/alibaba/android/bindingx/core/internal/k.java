package com.alibaba.android.bindingx.core.internal;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final HashMap f9085b = new HashMap(32);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public JSONObject f9086a;

    @Nullable
    public static k a(m mVar) {
        if (mVar == null) {
            return null;
        }
        String str = mVar.f9094b;
        if (!TextUtils.isEmpty(str)) {
            k kVar = new k();
            try {
                kVar.f9086a = (JSONObject) new JSONTokener(str).nextValue();
            } catch (Throwable unused) {
            }
            return kVar;
        }
        JSONObject jSONObject = mVar.f9095c;
        if (jSONObject == null) {
            return null;
        }
        k kVar2 = new k();
        kVar2.f9086a = jSONObject;
        return kVar2;
    }

    public static boolean b(Object obj, Object obj2) {
        if ((obj instanceof n) && (obj2 instanceof n)) {
            return obj == obj2;
        }
        if ((obj instanceof String) && (obj2 instanceof String)) {
            return obj.equals(obj2);
        }
        if ((obj instanceof Boolean) && (obj2 instanceof Boolean)) {
            return f(obj) == f(obj2);
        }
        return g(obj) == g(obj2);
    }

    public static Object c(JSONObject jSONObject, Map map) throws JSONException, IllegalArgumentException {
        String string = jSONObject.getString("type");
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("children");
        string.getClass();
        switch (string) {
            case "CallExpression":
                n nVar = (n) c(jSONArrayOptJSONArray.getJSONObject(0), map);
                ArrayList<Object> arrayList = new ArrayList<>();
                JSONArray jSONArray = jSONArrayOptJSONArray.getJSONObject(1).getJSONArray("children");
                for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                    arrayList.add(c(jSONArray.getJSONObject(i10), map));
                }
                return nVar.a(arrayList);
            case "!":
                return Boolean.valueOf(!f(c(jSONArrayOptJSONArray.getJSONObject(0), map)));
            case "%":
                return Double.valueOf(g(c(jSONArrayOptJSONArray.getJSONObject(0), map)) % g(c(jSONArrayOptJSONArray.getJSONObject(1), map)));
            case "*":
                return Double.valueOf(g(c(jSONArrayOptJSONArray.getJSONObject(1), map)) * g(c(jSONArrayOptJSONArray.getJSONObject(0), map)));
            case "+":
                return Double.valueOf(g(c(jSONArrayOptJSONArray.getJSONObject(1), map)) + g(c(jSONArrayOptJSONArray.getJSONObject(0), map)));
            case "-":
                return Double.valueOf(g(c(jSONArrayOptJSONArray.getJSONObject(0), map)) - g(c(jSONArrayOptJSONArray.getJSONObject(1), map)));
            case "/":
                return Double.valueOf(g(c(jSONArrayOptJSONArray.getJSONObject(0), map)) / g(c(jSONArrayOptJSONArray.getJSONObject(1), map)));
            case "<":
                return Boolean.valueOf(g(c(jSONArrayOptJSONArray.getJSONObject(0), map)) < g(c(jSONArrayOptJSONArray.getJSONObject(1), map)));
            case ">":
                return Boolean.valueOf(g(c(jSONArrayOptJSONArray.getJSONObject(0), map)) > g(c(jSONArrayOptJSONArray.getJSONObject(1), map)));
            case "?":
                return ((Boolean) c(jSONArrayOptJSONArray.getJSONObject(0), map)).booleanValue() ? c(jSONArrayOptJSONArray.getJSONObject(1), map) : c(jSONArrayOptJSONArray.getJSONObject(2), map);
            case "!=":
                return Boolean.valueOf(!b(c(jSONArrayOptJSONArray.getJSONObject(0), map), c(jSONArrayOptJSONArray.getJSONObject(1), map)));
            case "&&":
                Object objC = c(jSONArrayOptJSONArray.getJSONObject(0), map);
                return !f(objC) ? objC : c(jSONArrayOptJSONArray.getJSONObject(1), map);
            case "**":
                return Double.valueOf(Math.pow(g(c(jSONArrayOptJSONArray.getJSONObject(0), map)), g(c(jSONArrayOptJSONArray.getJSONObject(1), map))));
            case "<=":
                return Boolean.valueOf(g(c(jSONArrayOptJSONArray.getJSONObject(0), map)) <= g(c(jSONArrayOptJSONArray.getJSONObject(1), map)));
            case "==":
                return Boolean.valueOf(b(c(jSONArrayOptJSONArray.getJSONObject(0), map), c(jSONArrayOptJSONArray.getJSONObject(1), map)));
            case ">=":
                return Boolean.valueOf(g(c(jSONArrayOptJSONArray.getJSONObject(0), map)) >= g(c(jSONArrayOptJSONArray.getJSONObject(1), map)));
            case "||":
                Object objC2 = c(jSONArrayOptJSONArray.getJSONObject(0), map);
                return f(objC2) ? objC2 : c(jSONArrayOptJSONArray.getJSONObject(1), map);
            case "!==":
                return Boolean.valueOf(!e(c(jSONArrayOptJSONArray.getJSONObject(0), map), c(jSONArrayOptJSONArray.getJSONObject(1), map)));
            case "===":
                return Boolean.valueOf(e(c(jSONArrayOptJSONArray.getJSONObject(0), map), c(jSONArrayOptJSONArray.getJSONObject(1), map)));
            case "NumericLiteral":
                return Double.valueOf(jSONObject.getDouble("value"));
            case "Identifier":
                String string2 = jSONObject.getString("value");
                Object objD = map.get(string2);
                return (objD == null && (objD = d(JSMath.class, string2)) == null) ? d(TimingFunctions.class, string2) : objD;
            case "StringLiteral":
                return jSONObject.getString("value");
            case "BooleanLiteral":
                return Boolean.valueOf(jSONObject.getBoolean("value"));
            default:
                return null;
        }
    }

    @Nullable
    public static Object d(@NonNull Class<?> cls, @NonNull String str) {
        try {
            HashMap map = f9085b;
            Object objInvoke = map.get(str);
            if (objInvoke == null) {
                objInvoke = cls.getMethod(str, new Class[0]).invoke(null, new Object[0]);
            }
            if (objInvoke != null) {
                map.put(str, objInvoke);
            }
            return objInvoke;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static boolean e(Object obj, Object obj2) {
        if ((obj instanceof n) && !(obj2 instanceof n)) {
            return false;
        }
        if ((obj instanceof Boolean) && !(obj2 instanceof Boolean)) {
            return false;
        }
        if (!(obj instanceof Double) || (obj2 instanceof Double)) {
            return (!(obj instanceof String) || (obj2 instanceof String)) && obj == obj2;
        }
        return false;
    }

    public static boolean f(Object obj) {
        if (obj instanceof String) {
            return CodeInputView.EMPTY_TEXT.equals(obj);
        }
        if (obj instanceof Double) {
            return ((Double) obj).doubleValue() != 0.0d;
        }
        return ((Boolean) obj).booleanValue();
    }

    public static double g(Object obj) {
        if (obj instanceof String) {
            return Double.parseDouble((String) obj);
        }
        if (obj instanceof Boolean) {
            return ((Boolean) obj).booleanValue() ? 1.0d : 0.0d;
        }
        return ((Double) obj).doubleValue();
    }
}
