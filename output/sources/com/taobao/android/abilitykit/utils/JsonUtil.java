package com.taobao.android.abilitykit.utils;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class JsonUtil {
    public static <T> T get(@NonNull Class<T> cls, @Nullable JSONObject jSONObject, @NonNull String str, @Nullable T t7) {
        Object string;
        if (jSONObject == null || jSONObject.get(str) == null) {
            return t7;
        }
        try {
            string = cls == String.class ? jSONObject.getString(str) : jSONObject.getObject(str, cls);
        } catch (Exception unused) {
            string = null;
        }
        return string != null ? (T) string : t7;
    }

    public static boolean getBoolean(@Nullable JSONObject jSONObject, @NonNull String str, boolean z12) {
        return ((Boolean) get(Boolean.class, jSONObject, str, Boolean.valueOf(z12))).booleanValue();
    }

    public static float getFloat(@Nullable JSONObject jSONObject, @NonNull String str, float f12) {
        return ((Float) get(Float.class, jSONObject, str, Float.valueOf(f12))).floatValue();
    }

    public static int getInt(@Nullable JSONObject jSONObject, @NonNull String str, @Nullable int i12) {
        return ((Integer) get(Integer.class, jSONObject, str, Integer.valueOf(i12))).intValue();
    }

    public static JSONArray getJSONArray(@Nullable JSONObject jSONObject, @NonNull String str, @Nullable JSONArray jSONArray) {
        return (JSONArray) get(JSONArray.class, jSONObject, str, jSONArray);
    }

    public static JSONObject getJSONObject(@Nullable JSONObject jSONObject, @NonNull String str, @Nullable JSONObject jSONObject2) {
        return (JSONObject) get(JSONObject.class, jSONObject, str, jSONObject2);
    }

    public static String getString(@Nullable JSONObject jSONObject, @NonNull String str, @Nullable String str2) {
        return (String) get(String.class, jSONObject, str, str2);
    }
}
