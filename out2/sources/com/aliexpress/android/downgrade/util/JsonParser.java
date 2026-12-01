package com.aliexpress.android.downgrade.util;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.TypeReference;
import com.alibaba.fastjson.parser.Feature;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.downgrade.rule.AvailableBizRule;
import com.aliexpress.android.downgrade.rule.BusinessRule;
import com.aliexpress.android.downgrade.rule.DefaultRule;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class JsonParser {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static final JsonParser a = new JsonParser();

    @Nullable
    public final AvailableBizRule a(@NotNull String str) {
        JSONObject object;
        Map map;
        Map<String, String> map2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-885639317")) {
            return (AvailableBizRule) iSurgeon.surgeon$dispatch("-885639317", new Object[]{this, str});
        }
        i.g(str, "jsonString");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1151846870")) {
            object = (JSONObject) iSurgeon2.surgeon$dispatch("-1151846870", new Object[]{this, str});
        } else {
            try {
                object = JSON.parseObject(str);
            } catch (JSONException e) {
                e.printStackTrace();
                object = null;
            }
        }
        if (object == null || (map = (Map) JSON.toJavaObject(object, Map.class)) == null) {
            return null;
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-1830944341")) {
            map2 = (Map) iSurgeon3.surgeon$dispatch("-1830944341", new Object[]{this, map});
        } else {
            HashMap map3 = new HashMap(map.size());
            for (Object obj : map.keySet()) {
                Object obj2 = map.get(obj);
                if ((obj instanceof String) && (obj2 instanceof String)) {
                    map3.put(obj, obj2);
                }
            }
            map2 = map3;
        }
        AvailableBizRule availableBizRule = new AvailableBizRule();
        availableBizRule.setBizMap(map2);
        return availableBizRule;
    }

    @Nullable
    public final BusinessRule b(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1579781695")) {
            return (BusinessRule) iSurgeon.surgeon$dispatch("1579781695", new Object[]{this, str});
        }
        if (str != null && str.length() != 0) {
            try {
                return (BusinessRule) JSON.parseObject(str, new TypeReference<BusinessRule>() { // from class: com.aliexpress.android.downgrade.util.JsonParser$parseBizConfig$1
                }, new Feature[0]);
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
        return null;
    }

    @Nullable
    public final DefaultRule c(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1874298530")) {
            return (DefaultRule) iSurgeon.surgeon$dispatch("1874298530", new Object[]{this, str});
        }
        if (str.length() == 0) {
            return null;
        }
        try {
            return (DefaultRule) JSON.parseObject(str, new TypeReference<DefaultRule>() { // from class: com.aliexpress.android.downgrade.util.JsonParser$parseGlobalConfig$1
            }, new Feature[0]);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
