package com.taobao.message.ripple.utils;

import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.orm_common.model.MixInboxModel;
import com.taobao.message.ripple.segment.MixInbox;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class MixInboxUtils {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static List<MixInboxModel> listParseMixInboxDoToMixInboxModel(List<MixInbox> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-66614414")) {
            return (List) iSurgeon.surgeon$dispatch("-66614414", new Object[]{list});
        }
        if (list == null || list.size() <= 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int size = list.size() - 1; size >= 0; size--) {
            MixInboxModel mixInboxDoToMixInboxModel = parseMixInboxDoToMixInboxModel(list.get(size));
            if (mixInboxDoToMixInboxModel != null) {
                arrayList.add(mixInboxDoToMixInboxModel);
            }
        }
        return arrayList;
    }

    public static List<MixInbox> listParseMixInboxModelToMixInboxDo(List<MixInboxModel> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-776987438")) {
            return (List) iSurgeon.surgeon$dispatch("-776987438", new Object[]{list});
        }
        if (list == null || list.size() <= 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int size = list.size() - 1; size >= 0; size--) {
            MixInbox mixInboxModelToMixInboxDo = parseMixInboxModelToMixInboxDo(list.get(size));
            if (mixInboxModelToMixInboxDo != null) {
                arrayList.add(mixInboxModelToMixInboxDo);
            }
        }
        return arrayList;
    }

    public static MixInboxModel parseMixInboxDoToMixInboxModel(MixInbox mixInbox) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1945062317")) {
            return (MixInboxModel) iSurgeon.surgeon$dispatch("-1945062317", new Object[]{mixInbox});
        }
        if (mixInbox == null) {
            return null;
        }
        MixInboxModel mixInboxModel = new MixInboxModel();
        mixInboxModel.setKey(mixInbox.getKey());
        mixInboxModel.setData(mixInbox.toJSONString());
        return mixInboxModel;
    }

    public static MixInbox parseMixInboxModelToMixInboxDo(MixInboxModel mixInboxModel) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1630683935")) {
            return (MixInbox) iSurgeon.surgeon$dispatch("-1630683935", new Object[]{mixInboxModel});
        }
        if (mixInboxModel == null || TextUtils.isEmpty(mixInboxModel.getData())) {
            return null;
        }
        return MixInbox.createWithJSON(mixInboxModel.getData());
    }
}
