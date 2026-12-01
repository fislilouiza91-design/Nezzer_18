package com.ut.mini.mtop;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import io.reactivex.internal.util.d;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import ph.b;
import ph.e;
import ph.o;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
class UTMtopConfigMgr {
    private static Map<String, Map<String, UTPageConfigValue>> mPageMap = new ConcurrentHashMap();
    private static Map<String, String> mPageUtparamMap = new ConcurrentHashMap();

    public static void activateMtopConfig(final String str) {
        o oVarB = o.b();
        Runnable runnable = new Runnable() { // from class: com.ut.mini.mtop.UTMtopConfigMgr.1
            @Override // java.lang.Runnable
            public void run() {
                UTMtopConfigMgr.parseConfigData(str);
            }
        };
        oVarB.getClass();
        o.d(runnable);
    }

    private static Map<String, String> getMapForPage(String str) {
        Map<String, UTPageConfigValue> map = mPageMap.get(str);
        if (map == null) {
            return null;
        }
        HashMap map2 = new HashMap();
        for (Map.Entry<String, UTPageConfigValue> entry : map.entrySet()) {
            String key = entry.getKey();
            String valuesForKey = getValuesForKey(entry.getValue());
            if (!isEmpty(key) && !isEmpty(valuesForKey)) {
                map2.put(key, valuesForKey);
            }
        }
        return map2;
    }

    public static String getUtparamCnt(String str) {
        if (isEmpty(str)) {
            return null;
        }
        try {
            return mPageUtparamMap.get(str);
        } catch (Exception unused) {
            return null;
        }
    }

    private static String getValuesForKey(UTPageConfigValue uTPageConfigValue) {
        if (uTPageConfigValue == null) {
            return null;
        }
        List<String> list = uTPageConfigValue.valueList;
        if (isEmpty(list)) {
            return null;
        }
        String str = uTPageConfigValue.separator;
        StringBuilder sb2 = new StringBuilder();
        boolean z12 = true;
        for (String str2 : list) {
            if (z12) {
                sb2.append(str2);
                z12 = false;
            } else {
                sb2.append(str);
                sb2.append(str2);
            }
        }
        return sb2.toString();
    }

    private static boolean isEmpty(String str) {
        return str == null || str.length() == 0;
    }

    public static void parseConfig(String str) {
        if (isEmpty(str)) {
            return;
        }
        try {
            Map map = (Map) JSON.parseObject(str, Map.class);
            if (isEmpty(map)) {
                return;
            }
            Object obj = map.get("v1");
            if (obj instanceof List) {
                List list = (List) obj;
                synchronized (UTMtopConfigMgr.class) {
                    try {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            UTMtopConfig uTMtopConfig = (UTMtopConfig) JSON.toJavaObject((JSONObject) it.next(), UTMtopConfig.class);
                            List<UTMtopPageValue> list2 = uTMtopConfig.pageValueList;
                            if (!isEmpty(list2)) {
                                String str2 = uTMtopConfig.key;
                                String str3 = uTMtopConfig.separator;
                                for (UTMtopPageValue uTMtopPageValue : list2) {
                                    String str4 = uTMtopPageValue.page;
                                    List<String> list3 = uTMtopPageValue.valueList;
                                    if (!isEmpty(str4) && !isEmpty(list3)) {
                                        Map<String, UTPageConfigValue> concurrentHashMap = mPageMap.containsKey(str4) ? mPageMap.get(str4) : null;
                                        if (concurrentHashMap == null) {
                                            concurrentHashMap = new ConcurrentHashMap<>();
                                            mPageMap.put(str4, concurrentHashMap);
                                        }
                                        UTPageConfigValue uTPageConfigValue = concurrentHashMap.containsKey(str2) ? concurrentHashMap.get(str2) : null;
                                        if (uTPageConfigValue == null) {
                                            uTPageConfigValue = new UTPageConfigValue();
                                            uTPageConfigValue.separator = str3;
                                            concurrentHashMap.put(str2, uTPageConfigValue);
                                        }
                                        Iterator<String> it2 = list3.iterator();
                                        boolean z12 = false;
                                        while (it2.hasNext()) {
                                            if (setValue(uTPageConfigValue, it2.next())) {
                                                z12 = true;
                                            }
                                        }
                                        if (z12) {
                                            Map<String, String> mapForPage = getMapForPage(str4);
                                            if (!isEmpty(mapForPage)) {
                                                String jSONString = JSON.toJSONString(mapForPage);
                                                if (!isEmpty(str4)) {
                                                    mPageUtparamMap.put(str4, jSONString);
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        } catch (Exception e12) {
            e12.printStackTrace();
        }
    }

    public static void parseConfigData(String str) {
        try {
            e.f("UTMtopConfigMgr", "parseConfigData", str);
            byte[] bArrH = d.h(b.a(str.getBytes("UTF-8")));
            if (bArrH == null) {
                return;
            }
            parseConfig(new String(bArrH, 0, bArrH.length));
        } catch (Throwable unused) {
        }
    }

    private static boolean setValue(UTPageConfigValue uTPageConfigValue, String str) {
        if (uTPageConfigValue.valueList.contains(str)) {
            return false;
        }
        uTPageConfigValue.valueList.add(str);
        return true;
    }

    private static boolean isEmpty(List list) {
        return list == null || list.size() == 0;
    }

    private static boolean isEmpty(Map map) {
        return map == null || map.size() == 0;
    }
}
