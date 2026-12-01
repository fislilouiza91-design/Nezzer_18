package com.taobao.message.opensdk.util;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class JSONUtil {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static String map2UrlParams(String str, Map<?, ?> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "930136586")) {
            return (String) iSurgeon.surgeon$dispatch("930136586", new Object[]{str, map});
        }
        StringBuilder sb = new StringBuilder(str);
        for (Map.Entry<?, ?> entry : map.entrySet()) {
            if (sb.length() > 0) {
                sb.append("&");
            }
            sb.append(entry.getKey().toString() + "=" + entry.getValue().toString());
        }
        return sb.toString();
    }

    public static Map<String, String> praseStringMap(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "532864363")) {
            return (Map) iSurgeon.surgeon$dispatch("532864363", new Object[]{str});
        }
        HashMap map = new HashMap();
        JSONObject object = JSON.parseObject(str);
        for (String str2 : object.keySet()) {
            map.put(str2, object.getString(str2));
        }
        return map;
    }
}
