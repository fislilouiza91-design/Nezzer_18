package com.taobao.android.protodb;

import android.app.Application;
import androidx.annotation.Keep;
import b.b;
import com.taobao.alivfsadapter.utils.AVFSApplicationUtils;
import java.io.File;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Keep
public class Series extends NativeBridgedObject {
    public Series(long j) {
        super(j);
    }

    @Keep
    private native void nativeAppendRecord(long j, String str, String str2, ValueWrapper[] valueWrapperArr);

    @Keep
    private native long nativeGetRecord(long j, String str);

    @Keep
    private static native long nativeOpen(String str, Config config);

    public static Series open(String str, Config config) {
        Application application = AVFSApplicationUtils.getApplication();
        if (application == null) {
            throw new RuntimeException("failed to get android context!");
        }
        if (NativeLibLoader.loadNativeLibrary() < 0) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(application.getFilesDir());
        long jNativeOpen = nativeOpen(b.a(File.separator, "lsdb-series-", str, sb), config);
        if (jNativeOpen > 0) {
            return new Series(jNativeOpen);
        }
        return null;
    }

    public void appendRecord(Key key, String str, Object... objArr) {
        ValueWrapper[] valueWrapperArr = new ValueWrapper[objArr.length];
        for (int i = 0; i < objArr.length; i++) {
            Object obj = objArr[i];
            if (obj instanceof String) {
                valueWrapperArr[i] = ValueWrapper.stringValue((String) obj);
            } else if (obj instanceof Number) {
                if (obj instanceof Integer) {
                    valueWrapperArr[i] = ValueWrapper.intValue(((Integer) obj).intValue());
                } else if (obj instanceof Long) {
                    valueWrapperArr[i] = ValueWrapper.longValue(((Long) obj).longValue());
                } else if (obj instanceof Float) {
                    valueWrapperArr[i] = ValueWrapper.floatValue(((Float) obj).floatValue());
                } else if (obj instanceof Double) {
                    valueWrapperArr[i] = ValueWrapper.doubleValue(((Double) obj).doubleValue());
                }
            }
        }
        nativeAppendRecord(getNativePointer(), key.getStringKey(), str, valueWrapperArr);
    }

    public Record getRecord(Key key) {
        long jNativeGetRecord = nativeGetRecord(getNativePointer(), key.getStringKey());
        if (jNativeGetRecord > 0) {
            return new Record(jNativeGetRecord);
        }
        return null;
    }

    public static Series open(String str, String str2, Config config) {
        if (NativeLibLoader.loadNativeLibrary() < 0) {
            return null;
        }
        long jNativeOpen = nativeOpen(b.a(File.separator, "lsdb-series-", str2, m0.b.a(str)), config);
        if (jNativeOpen > 0) {
            return new Series(jNativeOpen);
        }
        return null;
    }
}
