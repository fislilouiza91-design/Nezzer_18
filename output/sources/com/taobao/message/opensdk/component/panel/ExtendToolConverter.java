package com.taobao.message.opensdk.component.panel;

import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.chattingReport.bean.RemoteExtendTool;
import com.taobao.message.opensdk.component.panel.model.ExtendTool;
import com.taobao.message.opensdk.component.panel.model.ExtendVO;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class ExtendToolConverter {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static ExtendVO toVO(ExtendTool extendTool) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1255088290")) {
            return (ExtendVO) iSurgeon.surgeon$dispatch("-1255088290", new Object[]{extendTool});
        }
        ExtendVO extendVO = new ExtendVO();
        extendVO.title = extendTool.title;
        extendVO.action = extendTool.action();
        extendVO.iconId = extendTool.iconId;
        extendVO.iconResId = extendTool.iconResId;
        extendVO.isShowNewIcon = extendTool.isShowNewIcon;
        extendVO.isLocalData = extendTool.isLocalData;
        return extendVO;
    }

    public static List<ExtendVO> toVOFromRemote(@NonNull List<RemoteExtendTool> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1843993711")) {
            return (List) iSurgeon.surgeon$dispatch("-1843993711", new Object[]{list});
        }
        ArrayList arrayList = new ArrayList();
        Iterator<RemoteExtendTool> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(toVO(it.next()));
        }
        return arrayList;
    }

    public static ExtendVO toVO(RemoteExtendTool remoteExtendTool) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1719189278")) {
            return (ExtendVO) iSurgeon.surgeon$dispatch("1719189278", new Object[]{remoteExtendTool});
        }
        ExtendVO extendVO = new ExtendVO();
        extendVO.title = remoteExtendTool.title;
        extendVO.action = remoteExtendTool.actionId;
        extendVO.isLocalData = false;
        extendVO.remoteExtendTool = remoteExtendTool;
        return extendVO;
    }

    public static List<ExtendVO> toVO(List<ExtendTool> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1967862047")) {
            return (List) iSurgeon.surgeon$dispatch("-1967862047", new Object[]{list});
        }
        ArrayList arrayList = new ArrayList();
        Iterator<ExtendTool> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(toVO(it.next()));
        }
        return arrayList;
    }
}
