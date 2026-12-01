package com.taobao.application.common;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public interface IAppPreferences {
    public static final IAppPreferences DEFAULT = new IAppPreferences() { // from class: com.taobao.application.common.IAppPreferences.1
        @Override // com.taobao.application.common.IAppPreferences
        public boolean containsKey(String str) {
            return false;
        }

        @Override // com.taobao.application.common.IAppPreferences
        public boolean getBoolean(String str, boolean z12) {
            return z12;
        }

        @Override // com.taobao.application.common.IAppPreferences
        public float getFloat(String str, float f12) {
            return f12;
        }

        @Override // com.taobao.application.common.IAppPreferences
        public int getInt(String str, int i12) {
            return i12;
        }

        @Override // com.taobao.application.common.IAppPreferences
        public long getLong(String str, long j12) {
            return j12;
        }

        @Override // com.taobao.application.common.IAppPreferences
        @Nullable
        public String getString(String str, @Nullable String str2) {
            return str2;
        }
    };

    boolean containsKey(String str);

    boolean getBoolean(String str, boolean z12);

    float getFloat(String str, float f12);

    int getInt(String str, int i12);

    long getLong(String str, long j12);

    @Nullable
    String getString(String str, @Nullable String str2);
}
