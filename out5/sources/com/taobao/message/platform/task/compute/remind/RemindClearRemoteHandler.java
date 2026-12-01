package com.taobao.message.platform.task.compute.remind;

import android.text.TextUtils;
import androidx.appcompat.graphics.drawable.a;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.code.Code;
import com.taobao.message.common.code.NodeCodeConverter;
import com.taobao.message.common.inter.service.listener.DataInfo;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.kit.network.ConnectionAdapterManager;
import com.taobao.message.kit.util.Login;
import com.taobao.message.msgboxtree.engine.ExecuteStore;
import com.taobao.message.msgboxtree.engine.Task;
import com.taobao.message.msgboxtree.engine.check.NodeCheckable;
import com.taobao.message.msgboxtree.engine.operator.ActionHandler;
import com.taobao.message.msgboxtree.tree.Computed;
import com.taobao.message.msgboxtree.tree.Node;
import com.taobao.message.msgboxtree.util.Pair;
import com.taobao.message.platform.mtop.clearnodenonreadnum.MtopMessageboxInboxViewServiceClearNodeNonReadNumberRequest;
import com.taobao.message.platform.mtop.clearnodenonreadnum.MtopMessageboxInboxViewServiceClearNodeNonReadNumberResponse;
import com.taobao.message.platform.task.compute.remind.data.RemindClearData;
import com.taobao.tao.remotebusiness.IRemoteListener;
import mtopsdk.mtop.domain.BaseOutDo;
import mtopsdk.mtop.domain.MtopResponse;
import mtopsdk.mtop.util.ReflectUtil;
import org.android.agoo.message.MessageService;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class RemindClearRemoteHandler extends ActionHandler<RemindClearData, Object, Object> implements NodeCheckable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private String mComputeProperty;
    private String mIdentifier;

    public RemindClearRemoteHandler(String str, String str2) {
        this.mIdentifier = str;
        this.mComputeProperty = str2;
    }

    @Override // com.taobao.message.msgboxtree.engine.operator.ActionHandler
    public Pair<Object, DataInfo> action(Task<RemindClearData> task, ExecuteStore executeStore, Object obj, DataInfo dataInfo, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1349102981")) {
            return (Pair) iSurgeon.surgeon$dispatch("-1349102981", new Object[]{this, task, executeStore, obj, dataInfo, callContext});
        }
        if (!Login.isLogin(this.mIdentifier)) {
            return new Pair<>(obj, dataInfo);
        }
        String nodeId = NodeCodeConverter.getNodeId(task.getTarget());
        MtopMessageboxInboxViewServiceClearNodeNonReadNumberRequest mtopMessageboxInboxViewServiceClearNodeNonReadNumberRequest = new MtopMessageboxInboxViewServiceClearNodeNonReadNumberRequest();
        String str = (String) a.b("clear_node_nonread_number");
        if (!TextUtils.isEmpty(str)) {
            mtopMessageboxInboxViewServiceClearNodeNonReadNumberRequest.setAPI_NAME(str);
        }
        mtopMessageboxInboxViewServiceClearNodeNonReadNumberRequest.setNodeId(nodeId);
        ConnectionAdapterManager.instance().getConnection(1).asyncRequest(ReflectUtil.a(mtopMessageboxInboxViewServiceClearNodeNonReadNumberRequest), MtopMessageboxInboxViewServiceClearNodeNonReadNumberResponse.class, new IRemoteListener() { // from class: com.taobao.message.platform.task.compute.remind.RemindClearRemoteHandler.1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Override // com.taobao.tao.remotebusiness.IRemoteListener
            public void onError(int i, MtopResponse mtopResponse, Object obj2) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-2053107596")) {
                    iSurgeon2.surgeon$dispatch("-2053107596", new Object[]{this, Integer.valueOf(i), mtopResponse, obj2});
                }
            }

            @Override // com.taobao.tao.remotebusiness.IRemoteListener
            public void onSuccess(int i, MtopResponse mtopResponse, BaseOutDo baseOutDo, Object obj2) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "72153155")) {
                    iSurgeon2.surgeon$dispatch("72153155", new Object[]{this, Integer.valueOf(i), mtopResponse, baseOutDo, obj2});
                }
            }
        });
        return new Pair<>(obj, dataInfo);
    }

    @Override // com.taobao.message.msgboxtree.engine.check.NodeCheckable
    public boolean check(Node node) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "606382490")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("606382490", new Object[]{this, node})).booleanValue();
        }
        Computed computed = node.getComputedMap().get(this.mComputeProperty);
        boolean zEquals = computed == null ? true : "data".equals(computed.getStrategy());
        boolean zEquals2 = node.getNodeCode().equals(new Code("5"));
        if (node.getNodeCode().equals(new Code("2"))) {
            zEquals2 = true;
        }
        if (node.getNodeCode().equals(new Code(MessageService.MSG_ACCS_READY_REPORT))) {
            zEquals2 = true;
        }
        if (node.getNodeCode().equals(new Code(MessageService.MSG_DB_NOTIFY_DISMISS))) {
            zEquals2 = true;
        }
        return zEquals && zEquals2;
    }
}
