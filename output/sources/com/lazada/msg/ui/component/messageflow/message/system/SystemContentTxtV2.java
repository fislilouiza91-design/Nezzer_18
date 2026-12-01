package com.lazada.msg.ui.component.messageflow.message.system;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class SystemContentTxtV2 implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final long serialVersionUID = -6944269314039550478L;
    public String defaultTextColor;
    public String placeHolderTxt;
    public Map<String, SystemContentPlaceholder> placeholderMap;

    public SystemContentTxtV2(String str, Object obj, Object obj2) {
        this.placeHolderTxt = str;
        if (obj2 instanceof String) {
            this.defaultTextColor = (String) obj2;
        }
        parseTxtV2Config(obj);
    }

    private void parseTxtV2Config(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-383339846")) {
            iSurgeon.surgeon$dispatch("-383339846", new Object[]{this, obj});
            return;
        }
        if (obj == null) {
            return;
        }
        try {
            JSONObject object = JSON.parseObject((String) obj);
            this.placeholderMap = new HashMap();
            for (String str : object.keySet()) {
                this.placeholderMap.put(str, (SystemContentPlaceholder) JSON.toJavaObject(object.getJSONObject(str), SystemContentPlaceholder.class));
            }
        } catch (Exception e12) {
            e12.printStackTrace();
        }
    }
}
