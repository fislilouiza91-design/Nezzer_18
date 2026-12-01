package com.taobao.message.platform.task.compute.remind;

import android.text.TextUtils;
import androidx.appcompat.graphics.drawable.a;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.inter.service.listener.DataInfo;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.kit.network.ConnectionAdapterManager;
import com.taobao.message.kit.network.IMResultJsonConvert;
import com.taobao.message.kit.network.IMTypeToken;
import com.taobao.message.kit.result.Result;
import com.taobao.message.kit.util.Env;
import com.taobao.message.msgboxtree.engine.ExecuteContext;
import com.taobao.message.msgboxtree.engine.Task;
import com.taobao.message.msgboxtree.engine.TaskHandler;
import com.taobao.message.msgboxtree.engine.TaskObserver;
import com.taobao.message.ripple.network.clearallremind.ClearAllRemindRequest;
import com.taobao.message.ripple.network.clearallremind.ClearUnreadResult;
import java.lang.reflect.Type;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class RemindClearAllRemoteHandler implements TaskHandler<Object, List<ClearUnreadResult>> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // com.taobao.message.msgboxtree.engine.TaskHandler
    public void execute(Task<Object> task, TaskObserver<List<ClearUnreadResult>> taskObserver, ExecuteContext executeContext, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-428548446")) {
            iSurgeon.surgeon$dispatch("-428548446", new Object[]{this, task, taskObserver, executeContext, callContext});
            return;
        }
        String str = (String) a.b("all_clear_all_remind_api_key");
        if (TextUtils.isEmpty(str)) {
            if (Env.isDebug()) {
                throw new IllegalArgumentException("all_clear_all_remind_api_key api not registered");
            }
            if (taskObserver != null) {
                taskObserver.onError("", "all_clear_all_remind_api_key api not registered", null);
                return;
            }
            return;
        }
        Result resultSyncRequest = ConnectionAdapterManager.instance().getConnection(1).syncRequest(new ClearAllRemindRequest(str).toRequest(), new IMResultJsonConvert(IMTypeToken.getParameterized(List.class, new Type[]{ClearUnreadResult.class}).getType()));
        if (!resultSyncRequest.isSuccess()) {
            taskObserver.onError(resultSyncRequest.getCode(), resultSyncRequest.getMessage(), null);
            return;
        }
        List<ClearUnreadResult> list = (List) resultSyncRequest.getData();
        if (list != null && !list.isEmpty()) {
            taskObserver.onData(list, new DataInfo(1));
        }
        taskObserver.onCompleted();
    }
}
