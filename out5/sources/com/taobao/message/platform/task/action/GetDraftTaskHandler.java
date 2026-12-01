package com.taobao.message.platform.task.action;

import android.text.TextUtils;
import b.b;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.inter.service.listener.DataInfo;
import com.taobao.message.kit.ConfigManager;
import com.taobao.message.msgboxtree.engine.ExecuteStore;
import com.taobao.message.msgboxtree.engine.Task;
import com.taobao.message.msgboxtree.engine.operator.NodeListActionHandler;
import com.taobao.message.msgboxtree.tree.ContentNode;
import com.taobao.message.msgboxtree.util.ContentNodeValueUtil;
import com.taobao.message.msgboxtree.util.Pair;
import com.taobao.message.msgboxtree.util.PropertyKey;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class GetDraftTaskHandler<TD> extends NodeListActionHandler<TD, List<ContentNode>> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    private String getDraft() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "32356881") ? (String) iSurgeon.surgeon$dispatch("32356881", new Object[]{this}) : ConfigManager.getInstance().getMultiLanguageProvider().getString("message_draft", "Draft");
    }

    @Override // com.taobao.message.msgboxtree.engine.operator.NodeListActionHandler
    public Pair<List<ContentNode>, DataInfo> nodeListAction(Task<TD> task, ExecuteStore executeStore, List<ContentNode> list, DataInfo dataInfo) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-882882548")) {
            return (Pair) iSurgeon.surgeon$dispatch("-882882548", new Object[]{this, task, executeStore, list, dataInfo});
        }
        if (list != null) {
            for (ContentNode contentNode : list) {
                String string = ContentNodeValueUtil.getString(contentNode, new PropertyKey(1, "localDraft"));
                if (!TextUtils.isEmpty(string)) {
                    ContentNodeValueUtil.putValue(contentNode, new PropertyKey(0, "content"), b.a(getDraft(), "]", string, new StringBuilder("[")));
                }
            }
        }
        return new Pair<>(list, dataInfo);
    }
}
