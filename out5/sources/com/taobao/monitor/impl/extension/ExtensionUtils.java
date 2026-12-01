package com.taobao.monitor.impl.extension;

import android.text.TextUtils;
import com.taobao.monitor.procedure.IProcedure;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class ExtensionUtils {
    public static void addProperties(Map<String, String> map, IProcedure iProcedure) {
        if (map == null || map.isEmpty() || iProcedure == null || !iProcedure.isAlive()) {
            return;
        }
        for (Map.Entry<String, String> entry : map.entrySet()) {
            if (!TextUtils.isEmpty(entry.getKey()) && !TextUtils.isEmpty(entry.getValue())) {
                iProcedure.addProperty(entry.getKey(), entry.getValue());
            }
        }
    }
}
