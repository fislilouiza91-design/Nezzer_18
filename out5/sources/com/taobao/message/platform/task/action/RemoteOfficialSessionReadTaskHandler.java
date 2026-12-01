package com.taobao.message.platform.task.action;

import android.text.TextUtils;
import androidx.appcompat.graphics.drawable.a;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.code.Code;
import com.taobao.message.common.inter.service.listener.DataInfo;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.kit.ConfigManager;
import com.taobao.message.kit.network.ConnectionAdapterManager;
import com.taobao.message.kit.network.IMResultJsonConvert;
import com.taobao.message.kit.result.Result;
import com.taobao.message.kit.util.Env;
import com.taobao.message.msgboxtree.engine.ExecuteContext;
import com.taobao.message.msgboxtree.engine.Task;
import com.taobao.message.msgboxtree.engine.TaskHandler;
import com.taobao.message.msgboxtree.engine.TaskObserver;
import com.taobao.message.msgboxtree.task.action.data.ReadSessionData;
import com.taobao.message.msgboxtree.tree.NodeConstant;
import com.taobao.message.ripple.network.officialreadsession.OfficialReadSessionRequest;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class RemoteOfficialSessionReadTaskHandler implements TaskHandler<ReadSessionData, Boolean> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private final String mIdentifier;

    public RemoteOfficialSessionReadTaskHandler(String str) {
        this.mIdentifier = str;
    }

    private Result<Object> readSessionRemote(String str, ReadSessionData readSessionData) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "298754935")) {
            return (Result) iSurgeon.surgeon$dispatch("298754935", new Object[]{this, str, readSessionData});
        }
        String str2 = (String) a.b("official_put_range_offset_api_key");
        if (TextUtils.isEmpty(str2)) {
            if (Env.isDebug()) {
                throw new IllegalArgumentException("official_put_range_offset_api_key api not registered");
            }
            return Result.error("official_put_range_offset_api_key api not registered");
        }
        String strValueOf = String.valueOf(ConfigManager.getInstance().getLoginAdapter().getAccountType(this.mIdentifier));
        String userId = ConfigManager.getInstance().getLoginAdapter().getUserId(this.mIdentifier);
        OfficialReadSessionRequest officialReadSessionRequest = new OfficialReadSessionRequest(str2);
        officialReadSessionRequest.fromAccountType = strValueOf;
        officialReadSessionRequest.fromAccountId = userId;
        officialReadSessionRequest.sessionViewId = str;
        officialReadSessionRequest.timestamp = Long.valueOf(readSessionData.getCursorTime());
        return ConnectionAdapterManager.instance().getConnection(1).syncRequest(officialReadSessionRequest.toRequest(), new IMResultJsonConvert(Object.class));
    }

    @Override // com.taobao.message.msgboxtree.engine.TaskHandler
    public void execute(Task<ReadSessionData> task, TaskObserver<Boolean> taskObserver, ExecuteContext executeContext, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "258646843")) {
            iSurgeon.surgeon$dispatch("258646843", new Object[]{this, task, taskObserver, executeContext, callContext});
            return;
        }
        ReadSessionData data = task.getData();
        Code sessionCode = data.getSessionCode();
        if (sessionCode == null || TextUtils.isEmpty(sessionCode.getId())) {
            sessionCode = task.getTarget();
        }
        String id = sessionCode.getId();
        if (!TextUtils.isEmpty(id) && id.startsWith(NodeConstant.GENERATED_SESSION_LIST_NODE_ID_PREFIX)) {
            id = id.substring(8);
        }
        Result<Object> sessionRemote = readSessionRemote(id, data);
        if (sessionRemote == null) {
            taskObserver.onError("-1", "response is null", null);
        } else if (!sessionRemote.isSuccess()) {
            taskObserver.onError(sessionRemote.getCode(), sessionRemote.getMessage(), null);
        } else {
            taskObserver.onData(Boolean.TRUE, new DataInfo(1, data.getCursorTime(), false, false));
            taskObserver.onCompleted();
        }
    }
}
