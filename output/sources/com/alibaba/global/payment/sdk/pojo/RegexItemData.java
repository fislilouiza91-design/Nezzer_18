package com.alibaba.global.payment.sdk.pojo;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class RegexItemData implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public String msg;
    public String regex;

    public static List<TextInputFieldData.RegexItemData> convertTo(List<RegexItemData> list) {
        TextInputFieldData.RegexItemData regexItemDataConvertTo;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1779659172")) {
            return (List) iSurgeon.surgeon$dispatch("-1779659172", new Object[]{list});
        }
        if (list == null || list.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList(list.size());
        for (RegexItemData regexItemData : list) {
            if (regexItemData != null && (regexItemDataConvertTo = convertTo(regexItemData)) != null) {
                arrayList.add(regexItemDataConvertTo);
            }
        }
        return arrayList;
    }

    public static TextInputFieldData.RegexItemData convertTo(RegexItemData regexItemData) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1044770103")) {
            return (TextInputFieldData.RegexItemData) iSurgeon.surgeon$dispatch("1044770103", new Object[]{regexItemData});
        }
        if (regexItemData == null) {
            return null;
        }
        TextInputFieldData.RegexItemData regexItemData2 = new TextInputFieldData.RegexItemData();
        regexItemData2.msg = regexItemData.msg;
        regexItemData2.regex = regexItemData.regex;
        return regexItemData2;
    }
}
