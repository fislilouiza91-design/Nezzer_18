package com.alibaba.global.payment.sdk.pojo;

import android.taobao.windvane.jsbridge.WVPluginManager;
import android.text.TextUtils;
import com.alibaba.fastjson.annotation.JSONField;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class CardBrandItem implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final long serialVersionUID = 6965377839471917550L;

    @JSONField(name = "icon")
    public String icon;

    @JSONField(name = WVPluginManager.KEY_NAME)
    public String name;

    public static ArrayList<String> convertToBrandStringList(List<CardBrandItem> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-5565281")) {
            return (ArrayList) iSurgeon.surgeon$dispatch("-5565281", new Object[]{list});
        }
        ArrayList<String> arrayList = null;
        if (list != null && !list.isEmpty()) {
            for (CardBrandItem cardBrandItem : list) {
                if (cardBrandItem != null && !TextUtils.isEmpty(cardBrandItem.name)) {
                    if (arrayList == null) {
                        arrayList = new ArrayList<>(list.size());
                    }
                    arrayList.add(cardBrandItem.name);
                }
            }
        }
        return arrayList;
    }
}
