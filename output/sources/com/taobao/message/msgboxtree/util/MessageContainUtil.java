package com.taobao.message.msgboxtree.util;

import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.msgboxtree.tree.ContentNode;
import com.taobao.message.msgboxtree.tree.Node;
import com.taobao.message.ripple.datasource.dataobject.Message;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class MessageContainUtil {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static boolean hasMessagIdInNodeList(List<? extends Node> list, String str) {
        ContentNode contentNode;
        Message message;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1738962212")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1738962212", new Object[]{list, str})).booleanValue();
        }
        if (!TextUtils.isEmpty(str) && list != null && !list.isEmpty()) {
            for (int i12 = 0; i12 < list.size(); i12++) {
                if ((list.get(i12) instanceof ContentNode) && (contentNode = (ContentNode) list.get(i12)) != null && (contentNode.getEntityData() instanceof Message) && (message = (Message) contentNode.getEntityData()) != null && TextUtils.equals(str, message.getMessageCode().getId())) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean shouldRemoteLoadData(List<? extends Node> list, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1260070283")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1260070283", new Object[]{list, str})).booleanValue();
        }
        return (TextUtils.isEmpty(str) || list == null || list.isEmpty() || !hasMessagIdInNodeList(list, str)) ? false : true;
    }
}
