package com.taobao.android.riverlogger;

import androidx.annotation.Keep;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Keep
public enum RVLLevel {
    Off(0, "Off"),
    Error(1, "Error"),
    Warn(2, "Warn"),
    Info(3, "Info"),
    Debug(4, "Debug"),
    Verbose(5, "Verbose");

    private final String name;
    public final int value;
    private static final RVLLevel[] levelValues = {Off, Error, Warn, Info, Debug, Verbose};

    RVLLevel(int i12, String str) {
        this.value = i12;
        this.name = str;
    }

    public static RVLLevel parse(Object obj) {
        if (obj == null) {
            return Info;
        }
        if (obj instanceof String) {
            try {
                return valueOf((String) obj);
            } catch (Exception unused) {
            }
        } else if (obj instanceof Number) {
            return valueOf(((Number) obj).intValue(), Info);
        }
        return Info;
    }

    @Override // java.lang.Enum
    @NonNull
    public String toString() {
        return this.name;
    }

    public static RVLLevel valueOf(int i12, RVLLevel rVLLevel) {
        if (i12 >= 0) {
            RVLLevel[] rVLLevelArr = levelValues;
            if (i12 < rVLLevelArr.length) {
                return rVLLevelArr[i12];
            }
        }
        return rVLLevel;
    }
}
