package com.taobao.message.platform.service.impl.action.messagearrive;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.code.Code;
import com.taobao.message.common.inter.service.listener.GetResultListener;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.kit.util.MessageLog;
import com.taobao.message.msgboxtree.tree.MessageBoxTree;
import com.taobao.message.msgboxtree.tree.Node;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class MessageArriveAction {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final String TAG = "MessageArriveAction";
    private MessageBoxTree mMessageBoxTree;

    public MessageArriveAction(MessageBoxTree messageBoxTree) {
        this.mMessageBoxTree = messageBoxTree;
    }

    public void execute(Code code, Code code2, GetResultListener getResultListener, CallContext callContext) {
        Code nodeCode;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1154336398")) {
            iSurgeon.surgeon$dispatch("1154336398", new Object[]{this, code, code2, getResultListener, callContext});
            return;
        }
        this.mMessageBoxTree.refreshContent(1, code, callContext);
        List<Node> listListDirectLinkNode = this.mMessageBoxTree.listDirectLinkNode(1, code);
        if (listListDirectLinkNode == null || listListDirectLinkNode.size() <= 0) {
            MessageLog.d(TAG, "direct link mutil-data.");
            nodeCode = null;
        } else {
            nodeCode = listListDirectLinkNode.get(0).getNodeCode();
        }
        if (getResultListener != null) {
            getResultListener.onSuccess(nodeCode, (Object) null);
        }
    }
}
