package com.taobao.message.platform.task.action;

import android.text.TextUtils;
import androidx.appcompat.view.a;
import com.alibaba.fastjson.JSON;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.code.Code;
import com.taobao.message.common.code.MessageCodeConverter;
import com.taobao.message.common.code.SessionCodeConverter;
import com.taobao.message.common.inter.service.listener.DataInfo;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.kit.network.ConnectionAdapterManager;
import com.taobao.message.kit.util.MessageLog;
import com.taobao.message.msgboxtree.engine.ExecuteStore;
import com.taobao.message.msgboxtree.engine.Task;
import com.taobao.message.msgboxtree.engine.check.NodeCheckable;
import com.taobao.message.msgboxtree.engine.operator.ActionHandler;
import com.taobao.message.msgboxtree.task.event.data.EventNodeData;
import com.taobao.message.msgboxtree.tree.ContentNode;
import com.taobao.message.msgboxtree.tree.Node;
import com.taobao.message.msgboxtree.util.Pair;
import com.taobao.message.platform.mtop.deletemessage.MtopImbaReceiverUserMessageServericeDeleteMessageRequest;
import com.taobao.message.platform.mtop.deletemessage.MtopImbaReceiverUserMessageServericeDeleteMessageResponse;
import com.taobao.message.ripple.datasource.dataobject.Message;
import com.taobao.tao.remotebusiness.IRemoteListener;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import mtopsdk.mtop.domain.BaseOutDo;
import mtopsdk.mtop.domain.MtopResponse;
import mtopsdk.mtop.util.ReflectUtil;
import org.android.agoo.common.AgooConstants;
import org.android.agoo.message.MessageService;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class RemoteMessageRemoveTaskHandler extends ActionHandler<EventNodeData<Message>, ContentNode, ContentNode> implements NodeCheckable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final String TAG = "RemoteMessageRemove";

    private String convertMessagesToIds(Set<String> set) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1529665111") ? (String) iSurgeon.surgeon$dispatch("1529665111", new Object[]{this, set}) : JSON.toJSONString(set);
    }

    private void deleteMessageRemote(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1245275880")) {
            iSurgeon.surgeon$dispatch("1245275880", new Object[]{this, str, str2});
            return;
        }
        MtopImbaReceiverUserMessageServericeDeleteMessageRequest mtopImbaReceiverUserMessageServericeDeleteMessageRequest = new MtopImbaReceiverUserMessageServericeDeleteMessageRequest();
        mtopImbaReceiverUserMessageServericeDeleteMessageRequest.setSessionId(str);
        mtopImbaReceiverUserMessageServericeDeleteMessageRequest.setMessageIds(str2);
        ConnectionAdapterManager.instance().getConnection(1).asyncRequest(ReflectUtil.a(mtopImbaReceiverUserMessageServericeDeleteMessageRequest), MtopImbaReceiverUserMessageServericeDeleteMessageResponse.class, new IRemoteListener() { // from class: com.taobao.message.platform.task.action.RemoteMessageRemoveTaskHandler.1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Override // com.taobao.tao.remotebusiness.IRemoteListener
            public void onError(int i, MtopResponse mtopResponse, Object obj) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "554417994")) {
                    iSurgeon2.surgeon$dispatch("554417994", new Object[]{this, Integer.valueOf(i), mtopResponse, obj});
                }
            }

            @Override // com.taobao.tao.remotebusiness.IRemoteListener
            public void onSuccess(int i, MtopResponse mtopResponse, BaseOutDo baseOutDo, Object obj) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1914502189")) {
                    iSurgeon2.surgeon$dispatch("1914502189", new Object[]{this, Integer.valueOf(i), mtopResponse, baseOutDo, obj});
                }
            }
        });
    }

    private Map<String, String> getRemoteRequestParam(List<Message> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1127685026")) {
            return (Map) iSurgeon.surgeon$dispatch("1127685026", new Object[]{this, list});
        }
        HashMap map = new HashMap();
        for (Message message : list) {
            if (map.containsKey(message.getSessionCode())) {
                ((Set) map.get(message.getSessionCode())).add(message.getMessageCode());
            } else {
                HashSet hashSet = new HashSet();
                map.put(message.getSessionCode(), hashSet);
                hashSet.add(message.getMessageCode());
            }
        }
        HashMap map2 = new HashMap();
        for (Map.Entry entry : map.entrySet()) {
            HashSet hashSet2 = new HashSet();
            Iterator it = ((Set) entry.getValue()).iterator();
            while (it.hasNext()) {
                String messageId = MessageCodeConverter.getMessageId((Code) it.next());
                if (messageId != null) {
                    hashSet2.add(messageId);
                }
            }
            map2.put(SessionCodeConverter.getSessionId((Code) entry.getKey()), convertMessagesToIds(hashSet2));
        }
        return map2;
    }

    @Override // com.taobao.message.msgboxtree.engine.check.NodeCheckable
    public boolean check(Node node) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-788216720")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-788216720", new Object[]{this, node})).booleanValue();
        }
        String messageId = MessageCodeConverter.getMessageId(node.getNodeCode());
        StringBuilder sbA = a.a("nodeId = ", messageId, "; node.isSessionNode == ");
        sbA.append(node.isSessionNode());
        MessageLog.e(TAG, sbA.toString());
        return (TextUtils.equals(messageId, MessageService.MSG_ACCS_NOTIFY_DISMISS) || TextUtils.equals(messageId, AgooConstants.ACK_REMOVE_PACKAGE) || TextUtils.equals(messageId, AgooConstants.ACK_BODY_NULL)) && node.isSessionNode();
    }

    @Override // com.taobao.message.msgboxtree.engine.operator.ActionHandler
    public Pair<ContentNode, DataInfo> action(Task<EventNodeData<Message>> task, ExecuteStore executeStore, ContentNode contentNode, DataInfo dataInfo, CallContext callContext) {
        List<Message> contentList;
        Map<String, String> remoteRequestParam;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1283697394")) {
            return (Pair) iSurgeon.surgeon$dispatch("-1283697394", new Object[]{this, task, executeStore, contentNode, dataInfo, callContext});
        }
        EventNodeData<Message> data = task.getData();
        if (data.getType() == 2 && (contentList = data.getContentList()) != null && !contentList.isEmpty() && (remoteRequestParam = getRemoteRequestParam(contentList)) != null && !remoteRequestParam.isEmpty()) {
            for (Map.Entry<String, String> entry : remoteRequestParam.entrySet()) {
                deleteMessageRemote(entry.getKey(), entry.getValue());
            }
        }
        return new Pair<>(contentNode, dataInfo);
    }
}
