package com.taobao.ju.track.spm;

import android.annotation.TargetApi;
import android.content.Context;
import android.text.TextUtils;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;
import m0.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class PropUtil {
    public static Properties buildProps(String[] strArr, String[] strArr2) {
        Properties properties = new Properties();
        if (strArr != null && strArr2 != null) {
            int iMax = Math.max(strArr.length, strArr2.length);
            for (int i12 = 0; i12 < iMax; i12++) {
                if (!TextUtils.isEmpty(strArr[i12]) && !TextUtils.isEmpty(strArr2[i12])) {
                    properties.put(strArr[i12], strArr2[i12]);
                }
            }
        }
        return properties;
    }

    @TargetApi(9)
    public static Properties loadConfig(Context context, InputStream inputStream) {
        Properties properties = new Properties();
        try {
            properties.load(new InputStreamReader(inputStream, "UTF-8"));
            return properties;
        } catch (Exception e12) {
            e12.printStackTrace();
            return properties;
        }
    }

    public static void saveConfig(Context context, String str, Properties properties) {
        try {
            properties.store(new FileOutputStream(str, false), "");
        } catch (Exception e12) {
            e12.printStackTrace();
        }
    }

    @TargetApi(9)
    public static String toArray(Properties properties) {
        if (properties == null || properties.size() <= 0) {
            return null;
        }
        String[] strArr = new String[properties.size()];
        properties.toString();
        int i12 = 0;
        for (String str : properties.stringPropertyNames()) {
            StringBuilder sbA = b.a(str);
            sbA.append(properties.getProperty(str));
            strArr[i12] = sbA.toString();
            i12++;
        }
        return null;
    }

    @TargetApi(9)
    public static Map<String, String> toMap(Properties properties) {
        HashMap map = new HashMap();
        if (properties != null && properties.size() > 0) {
            for (String str : properties.stringPropertyNames()) {
                map.put(str, properties.getProperty(str));
            }
        }
        return map;
    }
}
