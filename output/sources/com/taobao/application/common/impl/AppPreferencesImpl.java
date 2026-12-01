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
    public boolean getBoolean(String str, boolean z12) {
        Boolean bool = (Boolean) getValue(str);
        return bool != null ? bool.booleanValue() : z12;
    }

    @Override // com.taobao.application.common.IAppPreferences
    public float getFloat(String str, float f12) {
        Float f13 = (Float) getValue(str);
        return f13 != null ? f13.floatValue() : f12;
    }

    @Override // com.taobao.application.common.IAppPreferences
    public int getInt(String str, int i12) {
        Integer num = (Integer) getValue(str);
        return num != null ? num.intValue() : i12;
    }

    @Override // com.taobao.application.common.IAppPreferences
    public long getLong(String str, long j12) {
        Long l12 = (Long) getValue(str);
        return l12 != null ? l12.longValue() : j12;
    }

    @Override // com.taobao.application.common.IAppPreferences
    public String getString(String str, String str2) {
        String str3 = (String) getValue(str);
        return str3 != null ? str3 : str2;
    }

    public void putBoolean(String str, boolean z12) {
        putValue(str, Boolean.valueOf(z12));
    }

    public void putFloat(String str, float f12) {
        putValue(str, Float.valueOf(f12));
    }

    public void putInt(String str, int i12) {
        putValue(str, Integer.valueOf(i12));
    }

    public void putLong(String str, long j12) {
        putValue(str, Long.valueOf(j12));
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
