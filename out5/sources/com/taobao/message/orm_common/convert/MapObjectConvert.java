package com.taobao.message.orm_common.convert;

import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class MapObjectConvert {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public String convertToDatabaseValue(Map<String, Object> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1695272272")) {
            return (String) iSurgeon.surgeon$dispatch("1695272272", new Object[]{this, map});
        }
        if (map == null) {
            return null;
        }
        return JSON.toJSONString(map);
    }

    public Map<String, Object> convertToEntityProperty(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "261220422")) {
            return (Map) iSurgeon.surgeon$dispatch("261220422", new Object[]{this, str});
        }
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return (Map) JSON.parseObject(str, Map.class);
    }
}
