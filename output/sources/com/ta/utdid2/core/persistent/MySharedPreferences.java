package com.ta.utdid2.core.persistent;

import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public interface MySharedPreferences {

    public interface MyEditor {
        MyEditor clear();

        boolean commit();

        MyEditor putBoolean(String str, boolean z12);

        MyEditor putFloat(String str, float f12);

        MyEditor putInt(String str, int i12);

        MyEditor putLong(String str, long j12);

        MyEditor putString(String str, String str2);

        MyEditor remove(String str);
    }

    public interface OnSharedPreferenceChangeListener {
        void onSharedPreferenceChanged(MySharedPreferences mySharedPreferences, String str);
    }

    boolean checkFile();

    boolean contains(String str);

    MyEditor edit();

    Map<String, ?> getAll();

    boolean getBoolean(String str, boolean z12);

    float getFloat(String str, float f12);

    int getInt(String str, int i12);

    long getLong(String str, long j12);

    String getString(String str, String str2);

    void registerOnSharedPreferenceChangeListener(OnSharedPreferenceChangeListener onSharedPreferenceChangeListener);

    void unregisterOnSharedPreferenceChangeListener(OnSharedPreferenceChangeListener onSharedPreferenceChangeListener);
}
