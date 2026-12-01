package com.taobao.message.orm_common.convert;

import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.TypeReference;
import com.alibaba.fastjson.parser.Feature;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class MapConvert {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public String convertToDatabaseValue(Map<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1074155377")) {
            return (String) iSurgeon.surgeon$dispatch("1074155377", new Object[]{this, map});
        }
        if (map == null) {
            return null;
        }
        return JSON.toJSONString(map);
    }

    public Map<String, String> convertToEntityProperty(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1813534139")) {
            return (Map) iSurgeon.surgeon$dispatch("-1813534139", new Object[]{this, str});
        }
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return (Map) JSON.parseObject(str, new TypeReference<Map<String, String>>() { // from class: com.taobao.message.orm_common.convert.MapConvert.1
        }, new Feature[0]);
    }
}
