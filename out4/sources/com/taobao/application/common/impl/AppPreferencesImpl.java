package com.taobao.application.common.impl;

import com.taobao.application.common.IAppPreferences;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class AppPreferencesImpl implements IAppPreferences {
    private static final AppPreferencesImpl instance = new AppPreferencesImpl();
    private final Map<String, Object> map = new ConcurrentHashMap();

    private AppPreferencesImpl() {
    }

    private <T> T getValue(String str) {
        return (T) this.map.get(str);
    }

    public static AppPreferencesImpl instance() {
        return instance;
    }

    private void putValue(String str, Object obj) {
        Object objPut;
        if (str == null || obj == null || (objPut = this.map.put(str, obj)) == null || objPut.getClass() == obj.getClass()) {
            return;
        }
        throw new IllegalArgumentException("new value type:" + obj.getClass() + " != old value type:" + objPut.getClass());
    }

    @Override // com.taobao.application.common.IAppPreferences
    public boolean containsKey(String str) {
        return this.map.containsKey(str);
    }

    @Override // com.taobao.application.common.IAppPreferences
    public boolean getBoolean(String str, boolean z) {
        Boolean bool = (Boolean) getValue(str);
        return bool != null ? bool.booleanValue() : z;
    }

    @Override // com.taobao.application.common.IAppPreferences
    public float getFloat(String str, float f) {
        Float f2 = (Float) getValue(str);
        return f2 != null ? f2.floatValue() : f;
    }

    @Override // com.taobao.application.common.IAppPreferences
    public int getInt(String str, int i) {
        Integer num = (Integer) getValue(str);
        return num != null ? num.intValue() : i;
    }

    @Override // com.taobao.application.common.IAppPreferences
    public long getLong(String str, long j) {
        Long l = (Long) getValue(str);
        return l != null ? l.longValue() : j;
    }

    @Override // com.taobao.application.common.IAppPreferences
    public String getString(String str, String str2) {
        String str3 = (String) getValue(str);
        return str3 != null ? str3 : str2;
    }

    public void putBoolean(String str, boolean z) {
        putValue(str, Boolean.valueOf(z));
    }

    public void putFloat(String str, float f) {
        putValue(str, Float.valueOf(f));
    }

    public void putInt(String str, int i) {
        putValue(str, Integer.valueOf(i));
    }

    public void putLong(String str, long j) {
        putValue(str, Long.valueOf(j));
    }

    public void putString(String str, String str2) {
        putValue(str, str2);
    }

    public void remove(String str) {
        if (str == null) {
            return;
        }
        this.map.remove(str);
    }
}
