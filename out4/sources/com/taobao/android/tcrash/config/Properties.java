package com.taobao.android.tcrash.config;

import android.text.TextUtils;
import com.taobao.android.tcrash.log.Logger;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class Properties {
    private final ConcurrentHashMap<String, Object> mProp;

    public Properties() {
        this.mProp = new ConcurrentHashMap<>();
    }

    public void add(String str, Object obj) {
        if (str == null || obj == null) {
            return;
        }
        this.mProp.put(str, obj);
    }

    public boolean getBoolean(String str, boolean z) {
        Object value = getValue(str);
        if (value instanceof Boolean) {
            return ((Boolean) value).booleanValue();
        }
        return value instanceof String ? Boolean.parseBoolean((String) value) : z;
    }

    public double getDouble(String str, double d) {
        try {
            Object value = getValue(str);
            if (value instanceof Double) {
                return ((Double) value).doubleValue();
            }
            if (value instanceof String) {
                return Double.parseDouble((String) value);
            }
            return d;
        } catch (Exception e) {
            Logger.printThrowable(e);
        }
    }

    public float getFloat(String str, float f) {
        try {
            Object value = getValue(str);
            if (value instanceof Float) {
                return ((Float) value).floatValue();
            }
            if (value instanceof String) {
                return Float.parseFloat((String) value);
            }
            return f;
        } catch (Exception e) {
            Logger.printThrowable(e);
        }
    }

    public int getInt(String str, int i) {
        try {
            Object value = getValue(str);
            if (value instanceof Integer) {
                return ((Integer) value).intValue();
            }
            if (value instanceof String) {
                return Integer.parseInt((String) value);
            }
            return i;
        } catch (Exception e) {
            Logger.printThrowable(e);
        }
    }

    public long getLong(String str, long j) {
        try {
            Object value = getValue(str);
            if (value instanceof Long) {
                return ((Long) value).longValue();
            }
            if (value instanceof String) {
                return Long.parseLong((String) value);
            }
            return j;
        } catch (Exception e) {
            Logger.printThrowable(e);
        }
    }

    public String getString(String str, String str2) {
        Object value = getValue(str);
        if (value instanceof String) {
            return (String) value;
        }
        return value != null ? String.valueOf(value) : str2;
    }

    public Object getValue(String str) {
        return this.mProp.get(str);
    }

    public void remove(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.mProp.remove(str);
    }

    public Object getValue(String str, Object obj) {
        Object value = getValue(str);
        return value != null ? value : obj;
    }

    public Properties(Properties properties) {
        ConcurrentHashMap<String, Object> concurrentHashMap = new ConcurrentHashMap<>();
        this.mProp = concurrentHashMap;
        concurrentHashMap.putAll(properties.mProp);
    }
}
