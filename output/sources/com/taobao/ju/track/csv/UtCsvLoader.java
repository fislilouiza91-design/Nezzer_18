package com.taobao.ju.track.csv;

import android.content.Context;
import android.text.TextUtils;
import anet.channel.session.h;
import com.taobao.ju.track.constants.Constants;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class UtCsvLoader {
    private Map<String, Map<String, String>> read(Context context, String str) {
        List<String[]> list;
        if (!CsvFileUtil.isCSV(str)) {
            return null;
        }
        String[] headers = new String[0];
        if (context != null) {
            try {
                headers = CsvFileUtil.readHeaders(context.getAssets().open(str));
            } catch (IOException e12) {
                e12.printStackTrace();
            }
        }
        if (headers == null) {
            return null;
        }
        if (context != null) {
            try {
                try {
                    list = CsvFileUtil.read(context.getAssets().open(str));
                } catch (IOException e13) {
                    e13.printStackTrace();
                    return null;
                }
            } catch (Throwable unused) {
                return null;
            }
        } else {
            list = null;
        }
        if (list == null) {
            return null;
        }
        HashMap map = new HashMap();
        for (String[] strArr : list) {
            if (headers.length != strArr.length) {
                return null;
            }
            readRow(map, headers, strArr, Constants.CSV_PARAM_INTERNAL_KEY);
            readRow(map, headers, strArr, Constants.CSV_PARAM_INTERNAL_ANDROID_PAGE_KEY);
        }
        return map;
    }

    private void readRow(Map<String, Map<String, String>> map, String[] strArr, String[] strArr2, String str) {
        HashMap map2 = new HashMap();
        String strB = null;
        for (int i12 = 0; i12 < strArr.length; i12++) {
            if (!str.equals(strArr[i12])) {
                map2.put(strArr[i12], strArr2[i12]);
            } else if (strB == null) {
                strB = strArr2[i12];
            }
        }
        if (TextUtils.isEmpty(strB)) {
            return;
        }
        if (strB.startsWith("[") && strB.endsWith("]")) {
            strB = h.b(1, 1, strB);
        }
        map.put(strB, map2);
    }

    public Map<String, Map<String, String>> load(Context context, String str) {
        return read(context, str);
    }
}
