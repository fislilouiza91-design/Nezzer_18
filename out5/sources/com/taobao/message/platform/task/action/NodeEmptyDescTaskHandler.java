package com.taobao.message.platform.task.action;

import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.inter.service.listener.DataInfo;
import com.taobao.message.kit.util.ValueUtil;
import com.taobao.message.msgboxtree.engine.ExecuteStore;
import com.taobao.message.msgboxtree.engine.Task;
import com.taobao.message.msgboxtree.engine.operator.NodeListActionHandler;
import com.taobao.message.msgboxtree.tree.ContentNode;
import com.taobao.message.msgboxtree.util.ContentNodeValueUtil;
import com.taobao.message.msgboxtree.util.Pair;
import com.taobao.message.msgboxtree.util.PropertyKey;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class NodeEmptyDescTaskHandler<TD> extends NodeListActionHandler<TD, List<ContentNode>> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // com.taobao.message.msgboxtree.engine.operator.NodeListActionHandler
    public Pair<List<ContentNode>, DataInfo> nodeListAction(Task<TD> task, ExecuteStore executeStore, List<ContentNode> list, DataInfo dataInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2062593051")) {
            return (Pair) iSurgeon.surgeon$dispatch("2062593051", new Object[]{this, task, executeStore, list, dataInfo});
        }
        if (list != null) {
            for (ContentNode contentNode : list) {
                if (contentNode.getExt() != null) {
                    String string = ValueUtil.getString(contentNode.getExt(), "emptyTip");
                    if (!TextUtils.isEmpty(string)) {
                        ContentNodeValueUtil.putValue(contentNode, new PropertyKey(0, "emptyTip"), string);
                    }
                }
            }
        }
        return new Pair<>(list, dataInfo);
    }
}
