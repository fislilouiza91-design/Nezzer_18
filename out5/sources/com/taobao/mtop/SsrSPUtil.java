package com.taobao.mtop;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
class SsrSPUtil {
    private static final String LOG_TAG = "SsrSPUtil";
    private static volatile SsrSPUtil sPreferencesUtil;
    public SharedPreferences sp;

    private SsrSPUtil(Context context, String str) {
        this.sp = context.getSharedPreferences(str, 0);
    }

    public static SsrSPUtil getInstance(Context context) {
        SsrSPUtil ssrSPUtil;
        SsrSPUtil ssrSPUtil2 = sPreferencesUtil;
        if (ssrSPUtil2 != null) {
            return ssrSPUtil2;
        }
        synchronized (SsrSPUtil.class) {
            try {
                ssrSPUtil = sPreferencesUtil;
                if (ssrSPUtil == null) {
                    ssrSPUtil = new SsrSPUtil(context, SsrConstants.SSR_CONFIG);
                    sPreferencesUtil = ssrSPUtil;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return ssrSPUtil;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0048  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public Object getData(String str, Object obj) {
        byte b;
        String simpleName = obj.getClass().getSimpleName();
        try {
            switch (simpleName.hashCode()) {
                case -1808118735:
                    if (!simpleName.equals("String")) {
                        b = -1;
                    } else {
                        b = 3;
                    }
                    break;
                case -672261858:
                    if (!simpleName.equals("Integer")) {
                        b = -1;
                    } else {
                        b = 4;
                    }
                    break;
                case 2374300:
                    if (!simpleName.equals("Long")) {
                        b = -1;
                    } else {
                        b = 1;
                    }
                    break;
                case 67973692:
                    if (!simpleName.equals("Float")) {
                        b = -1;
                    } else {
                        b = 2;
                    }
                    break;
                case 1729365000:
                    if (!simpleName.equals("Boolean")) {
                        b = -1;
                    } else {
                        b = 0;
                    }
                    break;
                default:
                    b = -1;
                    break;
            }
            if (b == 0) {
                return Boolean.valueOf(this.sp.getBoolean(str, ((Boolean) obj).booleanValue()));
            }
            if (b == 1) {
                return Long.valueOf(this.sp.getLong(str, ((Long) obj).longValue()));
            }
            if (b == 2) {
                return Float.valueOf(this.sp.getFloat(str, ((Float) obj).floatValue()));
            }
            if (b == 3) {
                return this.sp.getString(str, (String) obj);
            }
            if (b == 4) {
                return Integer.valueOf(this.sp.getInt(str, ((Integer) obj).intValue()));
            }
            String string = this.sp.getString(str, "");
            if (!string.equals("") && string.length() > 0) {
                return JSON.parseObject(string, obj.getClass());
            }
            return obj;
        } catch (Exception unused) {
        }
    }

    public Map<String, String> getMapData(String str) {
        HashMap map = new HashMap();
        String string = this.sp.getString(str, "");
        if (!TextUtils.isEmpty(string)) {
            try {
                JSONArray jSONArray = new JSONArray(string);
                for (int i = 0; i < jSONArray.length(); i++) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i);
                    JSONArray jSONArrayNames = jSONObject.names();
                    if (jSONArrayNames != null) {
                        for (int i2 = 0; i2 < jSONArrayNames.length(); i2++) {
                            String string2 = jSONArrayNames.getString(i2);
                            map.put(string2, jSONObject.getString(string2));
                        }
                    }
                }
            } catch (Exception e) {
                e.getMessage();
            }
        }
        return map;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0050  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public boolean putData(String str, Object obj) {
        byte b;
        SharedPreferences.Editor editorEdit = this.sp.edit();
        String simpleName = obj.getClass().getSimpleName();
        boolean z = false;
        try {
            switch (simpleName.hashCode()) {
                case -1808118735:
                    if (!simpleName.equals("String")) {
                        b = -1;
                    } else {
                        b = 3;
                    }
                    break;
                case -672261858:
                    if (!simpleName.equals("Integer")) {
                        b = -1;
                    } else {
                        b = 4;
                    }
                    break;
                case 2374300:
                    if (!simpleName.equals("Long")) {
                        b = -1;
                    } else {
                        b = 1;
                    }
                    break;
                case 67973692:
                    if (!simpleName.equals("Float")) {
                        b = -1;
                    } else {
                        b = 2;
                    }
                    break;
                case 1729365000:
                    if (!simpleName.equals("Boolean")) {
                        b = -1;
                    } else {
                        b = 0;
                    }
                    break;
                default:
                    b = -1;
                    break;
            }
            if (b == 0) {
                editorEdit.putBoolean(str, ((Boolean) obj).booleanValue());
            } else if (b == 1) {
                editorEdit.putLong(str, ((Long) obj).longValue());
            } else if (b == 2) {
                editorEdit.putFloat(str, ((Float) obj).floatValue());
            } else if (b == 3) {
                editorEdit.putString(str, (String) obj);
            } else if (b != 4) {
                editorEdit.putString(str, JSON.toJSONString(obj));
            } else {
                editorEdit.putInt(str, ((Integer) obj).intValue());
            }
            z = true;
        } catch (Exception e) {
            e.printStackTrace();
        }
        editorEdit.apply();
        return z;
    }

    public void putMapData(String str, Map<String, String> map) {
        if (map == null || map.size() == 0 || TextUtils.isEmpty(str)) {
            return;
        }
        JSONArray jSONArray = new JSONArray();
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            try {
                jSONObject.put(entry.getKey(), entry.getValue());
            } catch (JSONException e) {
                e.getMessage();
            }
        }
        jSONArray.put(jSONObject);
        SharedPreferences.Editor editorEdit = this.sp.edit();
        editorEdit.putString(str, jSONArray.toString());
        editorEdit.apply();
    }
}
