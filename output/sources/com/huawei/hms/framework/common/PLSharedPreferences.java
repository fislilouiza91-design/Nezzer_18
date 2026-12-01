package com.huawei.hms.framework.common;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class PLSharedPreferences {
    private static final String MOVE_TO_DE_RECORDS = "grs_move2DE_records";
    private static final String TAG = "PLSharedPreferences";

    /* JADX INFO: renamed from: sp, reason: collision with root package name */
    private final SharedPreferences f47031sp;

    public PLSharedPreferences(Context context, String str) {
        this.f47031sp = getSharedPreferences(context, str);
    }

    private SharedPreferences getSharedPreferences(Context context, String str) {
        if (context == null) {
            Logger.e(TAG, "context is null, must call init method to set context");
            return null;
        }
        if (Build.VERSION.SDK_INT >= 24) {
            Context contextCreateDeviceProtectedStorageContext = context.createDeviceProtectedStorageContext();
            SharedPreferences sharedPreferences = contextCreateDeviceProtectedStorageContext.getSharedPreferences(MOVE_TO_DE_RECORDS, 0);
            if (sharedPreferences.getBoolean(str, false)) {
                context = contextCreateDeviceProtectedStorageContext;
            } else if (contextCreateDeviceProtectedStorageContext.moveSharedPreferencesFrom(context, str)) {
                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                editorEdit.putBoolean(str, true);
                editorEdit.apply();
                context = contextCreateDeviceProtectedStorageContext;
            }
        }
        return context.getSharedPreferences(str, 0);
    }

    public void clear() {
        SharedPreferences sharedPreferences = this.f47031sp;
        if (sharedPreferences == null) {
            return;
        }
        sharedPreferences.edit().clear().apply();
    }

    public SharedPreferences.Editor edit() {
        SharedPreferences sharedPreferences = this.f47031sp;
        if (sharedPreferences == null) {
            return null;
        }
        return sharedPreferences.edit();
    }

    public Map<String, ?> getAll() {
        SharedPreferences sharedPreferences = this.f47031sp;
        if (sharedPreferences == null) {
            return null;
        }
        Map<String, ?> all = sharedPreferences.getAll();
        StringBuilder sb2 = new StringBuilder("sp size ");
        sb2.append(all == null ? 0 : all.size());
        Logger.i(TAG, sb2.toString());
        return all;
    }

    public Map<String, String> getHashMap(String str) {
        HashMap map = new HashMap();
        SharedPreferences sharedPreferences = this.f47031sp;
        if (sharedPreferences != null) {
            try {
                JSONArray jSONArray = new JSONArray(sharedPreferences.getString(str, ""));
                for (int i12 = 0; i12 < jSONArray.length(); i12++) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i12);
                    JSONArray jSONArrayNames = jSONObject.names();
                    if (jSONArrayNames != null) {
                        for (int i13 = 0; i13 < jSONArrayNames.length(); i13++) {
                            String string = jSONArrayNames.getString(i13);
                            map.put(string, jSONObject.getString(string));
                        }
                    }
                }
            } catch (JSONException e12) {
                Logger.w(TAG, "getHashMap parse Json to map error: %s", StringUtils.anonymizeMessage(e12.getMessage()));
            }
        }
        return map;
    }

    public long getLong(String str, long j12) {
        SharedPreferences sharedPreferences = this.f47031sp;
        return sharedPreferences == null ? j12 : sharedPreferences.getLong(str, j12);
    }

    public String getString(String str) {
        return getString(str, "");
    }

    public void putHashMap(String str, Map<String, String> map) {
        if (this.f47031sp == null || map == null) {
            return;
        }
        JSONArray jSONArray = new JSONArray();
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            try {
                jSONObject.put(entry.getKey(), entry.getValue());
            } catch (JSONException e12) {
                Logger.w(TAG, "putHashMap one object error: %s", StringUtils.anonymizeMessage(e12.getMessage()));
            }
        }
        jSONArray.put(jSONObject);
        this.f47031sp.edit().putString(str, jSONArray.toString()).apply();
    }

    public void putLong(String str, long j12) {
        SharedPreferences sharedPreferences = this.f47031sp;
        if (sharedPreferences == null) {
            return;
        }
        sharedPreferences.edit().putLong(str, j12).apply();
    }

    public void putString(String str, String str2) {
        SharedPreferences sharedPreferences = this.f47031sp;
        if (sharedPreferences == null) {
            return;
        }
        sharedPreferences.edit().putString(str, str2).apply();
    }

    public void remove(String str) {
        SharedPreferences sharedPreferences = this.f47031sp;
        if (sharedPreferences == null) {
            return;
        }
        sharedPreferences.edit().remove(str).apply();
    }

    public void removeKeyValue(String str) {
        SharedPreferences sharedPreferences = this.f47031sp;
        if (sharedPreferences == null) {
            return;
        }
        sharedPreferences.edit().remove(str).apply();
    }

    public String getString(String str, String str2) {
        SharedPreferences sharedPreferences = this.f47031sp;
        return sharedPreferences == null ? str2 : sharedPreferences.getString(str, str2);
    }
}
