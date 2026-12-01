package com.alibaba.appmonitor.event;

import com.ahe.android.hybridengine.feature.snapshot.model.AHESnapshotModel;
import com.alibaba.appmonitor.pool.ReuseJSONArray;
import com.alibaba.appmonitor.pool.ReuseJSONObject;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import java.util.HashMap;
import java.util.Map;
import ph.m;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AlarmEvent extends Event {
    private static final int ERROR_MSG_MAX_LENGTH = 100;
    public Map<String, Integer> errorCodeCount;
    public Map<String, String> errorMsgMap;
    public int successCount = 0;
    public int failCount = 0;

    public synchronized void addError(String str, String str2) {
        try {
            if (m.d(str)) {
                return;
            }
            if (this.errorMsgMap == null) {
                this.errorMsgMap = new HashMap();
            }
            if (this.errorCodeCount == null) {
                this.errorCodeCount = new HashMap();
            }
            if (!m.d(str2)) {
                int length = 100;
                if (str2.length() <= 100) {
                    length = str2.length();
                }
                this.errorMsgMap.put(str, str2.substring(0, length));
            }
            if (this.errorCodeCount.containsKey(str)) {
                Map<String, Integer> map = this.errorCodeCount;
                map.put(str, Integer.valueOf(map.get(str).intValue() + 1));
            } else {
                this.errorCodeCount.put(str, 1);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // com.alibaba.appmonitor.event.Event, com.alibaba.appmonitor.pool.Reusable
    public synchronized void clean() {
        try {
            super.clean();
            this.successCount = 0;
            this.failCount = 0;
            Map<String, String> map = this.errorMsgMap;
            if (map != null) {
                map.clear();
            }
            Map<String, Integer> map2 = this.errorCodeCount;
            if (map2 != null) {
                map2.clear();
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // com.alibaba.appmonitor.event.Event
    public synchronized JSONObject dumpToJSONObject() {
        JSONObject jSONObjectDumpToJSONObject;
        try {
            jSONObjectDumpToJSONObject = super.dumpToJSONObject();
            jSONObjectDumpToJSONObject.put("successCount", Integer.valueOf(this.successCount));
            jSONObjectDumpToJSONObject.put("failCount", Integer.valueOf(this.failCount));
            if (this.errorCodeCount != null) {
                JSONArray jSONArray = (JSONArray) ii.a.f14043b.c(ReuseJSONArray.class, new Object[0]);
                for (Map.Entry<String, Integer> entry : this.errorCodeCount.entrySet()) {
                    JSONObject jSONObject = (JSONObject) ii.a.f14043b.c(ReuseJSONObject.class, new Object[0]);
                    String key = entry.getKey();
                    jSONObject.put("errorCode", (Object) key);
                    jSONObject.put("errorCount", (Object) entry.getValue());
                    if (this.errorMsgMap.containsKey(key)) {
                        jSONObject.put(AHESnapshotModel.KEY_ERROR_MSG, (Object) this.errorMsgMap.get(key));
                    }
                    jSONArray.add(jSONObject);
                }
                jSONObjectDumpToJSONObject.put("errors", (Object) jSONArray);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return jSONObjectDumpToJSONObject;
    }

    public synchronized void incrFail(Long l10) {
        this.failCount++;
        super.commit(l10);
    }

    public synchronized void incrSuccess(Long l10) {
        this.successCount++;
        super.commit(l10);
    }
}
