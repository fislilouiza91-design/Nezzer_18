package com.taobao.tao.messagekit.base;

import androidx.annotation.Nullable;
import com.taobao.tao.messagekit.core.model.IResultCallback;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class Utils {
    public static long evaluate(@Nullable String str) {
        long j12 = 0;
        if (str == null) {
            return 0L;
        }
        char[] charArray = str.toCharArray();
        if (charArray.length > 0) {
            for (char c12 : charArray) {
                j12 = (j12 * 31) + ((long) c12);
            }
        }
        return j12;
    }

    public static boolean invokeCallback(int i12, Map<String, Object> map, IResultCallback iResultCallback) {
        if (iResultCallback == null) {
            return false;
        }
        iResultCallback.onResult(i12, map);
        return true;
    }

    public static void main(String[] strArr) {
        System.out.printf("" + (evaluate("Vhx0B5GvwWYDAMpAIdeKvwmF") % 5000), new Object[0]);
    }
}
