package com.aliexpress.adc.module.navi;

import android.net.Uri;
import com.alibaba.fastjson.annotation.JSONField;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AdcUrlConvertRule implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final String MATCH_QUERY_WILDCARD = "*";

    @JSONField(name = "matchQuerys")
    public Map<String, String> matchQuerys = null;

    @JSONField(name = "renameUrl")
    public String renameUrl = null;

    @JSONField(name = "renameQuerys")
    public Map<String, String> renameQuerys = null;

    @JSONField(name = "addQuerys")
    public Map<String, String> addQuerys = null;

    @JSONField(name = "removeQuerys")
    public List<String> removeQuerys = null;

    public boolean matchRule(Uri uri) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1244543351")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1244543351", new Object[]{this, uri})).booleanValue();
        }
        Map<String, String> map = this.matchQuerys;
        if (map != null && !map.isEmpty()) {
            for (Map.Entry<String, String> entry : this.matchQuerys.entrySet()) {
                String queryParameter = uri.getQueryParameter(entry.getKey());
                String value = entry.getValue();
                if (value == null || value.isEmpty() || MATCH_QUERY_WILDCARD.equals(value)) {
                    if (queryParameter == null) {
                        return false;
                    }
                } else if (!value.equals(queryParameter)) {
                    return false;
                }
            }
        }
        return true;
    }
}
