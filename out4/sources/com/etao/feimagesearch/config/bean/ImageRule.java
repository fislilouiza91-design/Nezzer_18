package com.etao.feimagesearch.config.bean;

import android.text.TextUtils;
import com.taobao.analysis.v3.Constants;
import java.io.Serializable;
import java.text.NumberFormat;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class ImageRule implements Serializable {
    public static final int DEFAULT_MAX_SIZE = 640;
    public static final int DEFAULT_MIN_SIZE = 200;
    public static String NET_TYPE_2G = "2g";
    public static String NET_TYPE_3G = "3g";
    public static String NET_TYPE_4G = "4g";
    public static String NET_TYPE_OTHER = "other";
    public static String NET_TYPE_WIFI = "wifi";
    public static int QUALITY_2G = 30;
    public static int QUALITY_3G = 50;
    public static int QUALITY_4G = 90;
    public static int QUALITY_OTHER = 30;
    public static int QUALITY_WIFI = 90;
    public static final Map<String, Integer> qualityMap;
    public int maxSize;
    public int minSize;
    public int quality;

    static {
        HashMap map = new HashMap();
        qualityMap = map;
        map.put(NET_TYPE_WIFI, Integer.valueOf(QUALITY_WIFI));
        map.put(NET_TYPE_4G, Integer.valueOf(QUALITY_4G));
        map.put(NET_TYPE_3G, Integer.valueOf(QUALITY_3G));
        map.put(NET_TYPE_2G, Integer.valueOf(QUALITY_2G));
        map.put(NET_TYPE_OTHER, Integer.valueOf(QUALITY_OTHER));
    }

    public ImageRule() {
        this.quality = QUALITY_3G;
        this.minSize = 200;
        this.maxSize = DEFAULT_MAX_SIZE;
    }

    public int getQuality(String str) {
        Integer num = qualityMap.get(str);
        return num == null ? QUALITY_3G : num.intValue();
    }

    public ImageRule(String str) {
        this.quality = QUALITY_3G;
        this.minSize = 200;
        this.maxSize = DEFAULT_MAX_SIZE;
        this.quality = getQuality(str);
    }

    public ImageRule(String str, String str2) {
        this.quality = QUALITY_3G;
        this.minSize = 200;
        this.maxSize = DEFAULT_MAX_SIZE;
        qualityMap.get(str);
        this.quality = getQuality(str);
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        String[] strArrSplit = str2.split(Constants.Symbol.COMMA);
        if (strArrSplit.length == 3) {
            try {
                this.quality = NumberFormat.getInstance().parse(strArrSplit[0]).intValue();
                this.minSize = NumberFormat.getInstance().parse(strArrSplit[1]).intValue();
                this.maxSize = NumberFormat.getInstance().parse(strArrSplit[2]).intValue();
            } catch (Exception unused) {
            }
        }
    }

    public ImageRule(String str, int i, int i2, int i3) {
        this.quality = i;
        this.minSize = i2;
        this.maxSize = i3;
    }
}
