package com.ut.mini.behavior.data;

import com.alibaba.analytics.core.model.LogField;
import com.ut.mini.behavior.edgecomputing.datacollector.core.UTDataCollectorNodeColumn;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class DataKey {
    private Map<String, String> mDataKeyMap;

    public static class SingletonHolder {
        private static DataKey instance = new DataKey();

        private SingletonHolder() {
        }
    }

    public static DataKey getInstance() {
        return SingletonHolder.instance;
    }

    public String getDataKey(String str) {
        String str2 = this.mDataKeyMap.get(str);
        return (str2 == null || str2.length() == 0) ? str : str2;
    }

    private DataKey() {
        HashMap map = new HashMap();
        map.put("eid", LogField.EVENTID.toString());
        map.put("pg", LogField.PAGE.toString());
        map.put(UTDataCollectorNodeColumn.ARG1, LogField.ARG1.toString());
        map.put(UTDataCollectorNodeColumn.ARG2, LogField.ARG2.toString());
        map.put(UTDataCollectorNodeColumn.ARG3, LogField.ARG3.toString());
        this.mDataKeyMap = Collections.unmodifiableMap(map);
    }
}
