package com.aliexpress.module.navigation.service.pojo;

import android.text.TextUtils;
import com.alibaba.fastjson.annotation.JSONField;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class WeexUrlConvertConfig implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @JSONField(name = "ruleConfigs")
    public List<WeexUrlConvertRule> ruleConfigs = null;
    private HashMap<String, WeexUrlConvertRule> cachedConfigs = null;

    public void cacheConvertRule(String str, WeexUrlConvertRule weexUrlConvertRule) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-769152300")) {
            iSurgeon.surgeon$dispatch("-769152300", new Object[]{this, str, weexUrlConvertRule});
            return;
        }
        if (this.cachedConfigs == null) {
            this.cachedConfigs = new HashMap<>();
        }
        this.cachedConfigs.put(str, weexUrlConvertRule);
    }

    public void clearCache() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1276714818")) {
            iSurgeon.surgeon$dispatch("-1276714818", new Object[]{this});
            return;
        }
        HashMap<String, WeexUrlConvertRule> map = this.cachedConfigs;
        if (map != null) {
            map.clear();
        }
    }

    public WeexUrlConvertRule getCacheConvertRule(String str) {
        HashMap<String, WeexUrlConvertRule> map;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1582844676")) {
            return (WeexUrlConvertRule) iSurgeon.surgeon$dispatch("-1582844676", new Object[]{this, str});
        }
        if (TextUtils.isEmpty(str) || (map = this.cachedConfigs) == null) {
            return null;
        }
        return map.get(str);
    }
}
