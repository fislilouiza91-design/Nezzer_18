package com.taobao.message.platform.dataprovider;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.code.Code;
import com.taobao.message.common.inter.service.listener.GetResultListener;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.kit.core.Module;
import com.taobao.message.kit.util.Login;
import com.taobao.message.msgboxtree.engine.Task;
import com.taobao.message.msgboxtree.engine.TreeEngine;
import com.taobao.message.msgboxtree.tree.ContentNode;
import com.taobao.message.platform.PlatformTaskType;
import com.taobao.message.platform.task.compute.remind.data.RemindClearData;
import com.taobao.message.ripple.datasource.dataobject.Message;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Deprecated
public class MessageClearRemind implements IDataProviderHook {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private IChatInfo mChatInfo;
    private String mIdentifity;
    private TreeEngine mTreeEngine;
    private long mMaxTime = -1;
    private long mLastClearTime = -1;

    public MessageClearRemind(String str, IChatInfo iChatInfo) {
        this.mIdentifity = str;
        this.mChatInfo = iChatInfo;
        this.mTreeEngine = (TreeEngine) Module.getInstance().get(TreeEngine.class, str);
    }

    private void clearRemindImpl() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "141233809")) {
            iSurgeon.surgeon$dispatch("141233809", new Object[]{this});
        } else if (Login.isLogin(this.mIdentifity)) {
            this.mChatInfo.getNodeCode(new GetResultListener<Code, Void>() { // from class: com.taobao.message.platform.dataprovider.MessageClearRemind.1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                public void onError(String str, String str2, Void r7) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "275080258")) {
                        iSurgeon2.surgeon$dispatch("275080258", new Object[]{this, str, str2, r7});
                    }
                }

                public void onSuccess(Code code, Void r8) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-2101531402")) {
                        iSurgeon2.surgeon$dispatch("-2101531402", new Object[]{this, code, r8});
                        return;
                    }
                    RemindClearData remindClearData = new RemindClearData();
                    HashMap map = new HashMap(1);
                    remindClearData.setCursorMap(map);
                    map.put(2, Long.valueOf(MessageClearRemind.this.mMaxTime));
                    MessageClearRemind.this.mTreeEngine.execute(Task.obtain(PlatformTaskType.EXTENT_CLEAR_REMIND, code, remindClearData), null, CallContext.obtain(MessageClearRemind.this.mIdentifity));
                }
            });
        }
    }

    public void clearRemind() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1257216721")) {
            iSurgeon.surgeon$dispatch("1257216721", new Object[]{this});
        } else {
            clearRemindImpl();
        }
    }

    @Override // com.taobao.message.platform.dataprovider.IDataProviderHook
    public List<ContentNode> hookBeforePostToScreen(List<ContentNode> list, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2092378070")) {
            return (List) iSurgeon.surgeon$dispatch("-2092378070", new Object[]{this, list, callContext});
        }
        for (ContentNode contentNode : list) {
            if (contentNode.isMessageNode() && (contentNode.getEntityData() instanceof Message)) {
                long sortKey = contentNode.getSortKey();
                if (sortKey > this.mMaxTime) {
                    this.mMaxTime = sortKey;
                }
            }
        }
        return list;
    }

    @Override // com.taobao.message.platform.dataprovider.IDataProviderHook
    public void onDestory() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "799580910")) {
            iSurgeon.surgeon$dispatch("799580910", new Object[]{this});
        }
    }

    @Override // com.taobao.message.platform.dataprovider.IDataProviderHook
    public void onStart() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-610113504")) {
            iSurgeon.surgeon$dispatch("-610113504", new Object[]{this});
        }
    }
}
