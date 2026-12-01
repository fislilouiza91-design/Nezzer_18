package com.alibaba.global.payment.ui.pojo;

import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.annotation.JSONField;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Set;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class GopBannerItem implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final long serialVersionUID = 8738604927301554988L;

    @JSONField(name = "amsplus_utParams")
    public String amsplus_utParams;

    @JSONField(name = "banner")
    public String banner;

    @JSONField(name = "deliveryId")
    public String deliveryId;

    @JSONField(name = "expField")
    public String expField;

    @JSONField(name = "spmd")
    public String spmd;

    @JSONField(name = "url")
    public String url;

    private static HashMap<String, String> extFieldToMap(String str) {
        String[] strArrSplit;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1771251150")) {
            return (HashMap) iSurgeon.surgeon$dispatch("1771251150", new Object[]{str});
        }
        HashMap<String, String> map = new HashMap<>();
        if (str != null) {
            try {
                String[] strArrSplit2 = str.split(";");
                if (strArrSplit2 != null) {
                    for (String str2 : strArrSplit2) {
                        if (str2 != null && (strArrSplit = str2.split("=")) != null && strArrSplit.length >= 2) {
                            map.put(strArrSplit[0], strArrSplit[1]);
                        }
                    }
                }
            } catch (Throwable unused) {
            }
        }
        return map;
    }

    private static HashMap<String, String> jsonObjectToMap(JSONObject jSONObject) {
        Set<String> setKeySet;
        HashMap<String, String> mapJsonObjectToMap;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1585905252")) {
            return (HashMap) iSurgeon.surgeon$dispatch("1585905252", new Object[]{jSONObject});
        }
        HashMap<String, String> map = new HashMap<>();
        if (jSONObject != null && (setKeySet = jSONObject.keySet()) != null) {
            for (String str : setKeySet) {
                if (!TextUtils.isEmpty(str)) {
                    Object obj = jSONObject.get(str);
                    if (obj instanceof String) {
                        map.put(str, (String) obj);
                    } else if ((obj instanceof JSONObject) && (mapJsonObjectToMap = jsonObjectToMap((JSONObject) obj)) != null) {
                        map.putAll(mapJsonObjectToMap);
                    }
                }
            }
        }
        return map;
    }

    private static HashMap<String, String> jsonStrToMap(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "928561078")) {
            return (HashMap) iSurgeon.surgeon$dispatch("928561078", new Object[]{str});
        }
        try {
            return jsonObjectToMap(JSON.parseObject(str));
        } catch (Throwable unused) {
            return new HashMap<>();
        }
    }

    public HashMap<String, String> buildClickTrackParams() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-512167275")) {
            return (HashMap) iSurgeon.surgeon$dispatch("-512167275", new Object[]{this});
        }
        HashMap<String, String> map = new HashMap<>();
        map.put("spmd", this.spmd);
        map.put("deliveryId", this.deliveryId);
        map.put("expField", this.expField);
        map.put("bannerUrl", this.url);
        map.put("banner", this.banner);
        map.put("amsplus_utParams", this.amsplus_utParams);
        map.put("houyiTrack", this.amsplus_utParams);
        HashMap<String, String> mapJsonStrToMap = jsonStrToMap(this.amsplus_utParams);
        if (mapJsonStrToMap != null) {
            map.putAll(mapJsonStrToMap);
        }
        HashMap<String, String> mapExtFieldToMap = extFieldToMap(this.expField);
        if (mapExtFieldToMap != null) {
            map.putAll(mapExtFieldToMap);
            String str = mapExtFieldToMap.get("expProduct");
            if (!TextUtils.isEmpty(str)) {
                map.put("objectValue", str);
            }
        }
        return map;
    }

    public HashMap<String, String> buildExposeTrackParams() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1196059963")) {
            return (HashMap) iSurgeon.surgeon$dispatch("-1196059963", new Object[]{this});
        }
        HashMap<String, String> map = new HashMap<>();
        map.put("spmd", this.spmd);
        map.put("deliveryId", this.deliveryId);
        map.put("expField", this.expField);
        map.put("bannerUrl", this.url);
        map.put("banner", this.banner);
        map.put("amsplus_utParams", this.amsplus_utParams);
        map.put("houyiTrack", this.amsplus_utParams);
        HashMap<String, String> mapJsonStrToMap = jsonStrToMap(this.amsplus_utParams);
        if (mapJsonStrToMap != null) {
            map.putAll(mapJsonStrToMap);
        }
        HashMap<String, String> mapExtFieldToMap = extFieldToMap(this.expField);
        if (mapExtFieldToMap != null) {
            map.putAll(mapExtFieldToMap);
        }
        return map;
    }
}
