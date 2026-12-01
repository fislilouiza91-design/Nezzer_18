package com.taobao.message.msgboxtree.task.action;

import android.text.TextUtils;
import androidx.appcompat.graphics.drawable.a;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.inter.service.event.Event;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.common.inter.service.type.EventType;
import com.taobao.message.kit.ConfigManager;
import com.taobao.message.kit.network.ConnectionAdapterManager;
import com.taobao.message.kit.util.Env;
import com.taobao.message.msgboxtree.engine.ExecuteContext;
import com.taobao.message.msgboxtree.engine.Task;
import com.taobao.message.msgboxtree.engine.TaskHandler;
import com.taobao.message.msgboxtree.engine.TaskObserver;
import com.taobao.message.msgboxtree.remote.mtop.querySessionList.SessionDO;
import com.taobao.message.msgboxtree.remote.mtop.querySessionList.SessionListData;
import com.taobao.message.msgboxtree.remote.mtop.querySessionList.SessionObjectConvert;
import com.taobao.message.msgboxtree.repository.SessionRepository;
import com.taobao.message.msgboxtree.tree.ContentNode;
import com.taobao.message.msgboxtree.tree.Node;
import com.taobao.message.orm_common.model.SessionModel;
import com.taobao.message.ripple.DataSourceManager;
import com.taobao.message.ripple.datasource.SessionDatasource;
import com.taobao.message.ripple.datasource.dataobject.Session;
import com.taobao.message.ripple.network.fetchofficialsessions.FetchOfficialSessionsRequest;
import com.taobao.message.ripple.network.fetchofficialsessions.FetchOfficialSessionsResponse;
import com.taobao.message.ripple.network.fetchofficialsessions.FetchOfficialSessionsUtils;
import java.util.ArrayList;
import java.util.List;
import mtopsdk.mtop.util.ReflectUtil;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class FetchOfficialSessionTaskHandler implements TaskHandler<Object, List<ContentNode>> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final int QUEST_DIRECTION_NEW = -1;
    public static final int QUEST_DIRECTION_OLD = 1;
    public static final int SESSION_TYPE_OFFICIAL = 1000;
    private final String mIdentifier;
    private final SessionRepository mSessionRepository;

    public FetchOfficialSessionTaskHandler(SessionRepository sessionRepository, String str) {
        this.mIdentifier = str;
        this.mSessionRepository = sessionRepository;
    }

    private boolean fetchSessionsImpl(String str, String str2, int i, long j, String str3, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1487716288")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1487716288", new Object[]{this, str, str2, Integer.valueOf(i), Long.valueOf(j), str3, Integer.valueOf(i2)})).booleanValue();
        }
        String str4 = (String) a.b("official_query_session_list_api_key");
        if (TextUtils.isEmpty(str4)) {
            if (Env.isDebug()) {
                throw new IllegalArgumentException("official_query_session_list_api_key api not registered");
            }
            return false;
        }
        FetchOfficialSessionsRequest fetchOfficialSessionsRequest = new FetchOfficialSessionsRequest(str2, i, str3, j);
        fetchOfficialSessionsRequest.setAPI_NAME(str4);
        fetchOfficialSessionsRequest.setIdentifier(this.mIdentifier);
        fetchOfficialSessionsRequest.setAccountId(str);
        fetchOfficialSessionsRequest.setDirection(i2);
        SessionListData sessionListData = (SessionListData) ConnectionAdapterManager.instance().getConnection(1).syncRequest(ReflectUtil.a(fetchOfficialSessionsRequest), FetchOfficialSessionsResponse.class, new SessionObjectConvert(), false).getData();
        List<SessionDO> sessionViewDTOList = sessionListData == null ? null : sessionListData.getSessionViewDTOList();
        if (sessionViewDTOList == null || sessionViewDTOList.isEmpty()) {
            return false;
        }
        ArrayList arrayList = new ArrayList(sessionViewDTOList);
        this.mSessionRepository.save(arrayList);
        handleSessionsUpdate(arrayList);
        return sessionListData.isHasMore();
    }

    private void handleSessionsUpdate(List<Session> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "418126286")) {
            iSurgeon.surgeon$dispatch("418126286", new Object[]{this, list});
            return;
        }
        if (TextUtils.isEmpty(this.mIdentifier) || list == null || list.isEmpty()) {
            return;
        }
        Event event = new Event();
        event.type = EventType.SessionChangedTypeUpdate.name();
        event.name = "updateSessionFromSync";
        event.content = list;
        ((SessionDatasource) DataSourceManager.getInstance().get(SessionDatasource.class, this.mIdentifier)).postEvent(event);
    }

    @Override // com.taobao.message.msgboxtree.engine.TaskHandler
    public void execute(Task<Object> task, TaskObserver<List<ContentNode>> taskObserver, ExecuteContext executeContext, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "426992090")) {
            iSurgeon.surgeon$dispatch("426992090", new Object[]{this, task, taskObserver, executeContext, callContext});
            return;
        }
        String strValueOf = String.valueOf(ConfigManager.getInstance().getLoginAdapter().getAccountType(this.mIdentifier));
        String userId = ConfigManager.getInstance().getLoginAdapter().getUserId(this.mIdentifier);
        Node node = task.getTree().getNode(task.getTarget());
        if (!FetchOfficialSessionsUtils.getPreUseNewIMBAFlags(this.mIdentifier, strValueOf)) {
            SessionModel sessionModel = new SessionModel();
            if (node != null) {
                sessionModel.setMergeTag(node.getMergeTag());
            }
            sessionModel.setType(1000);
            this.mSessionRepository.deleteTargetSessions(sessionModel);
            FetchOfficialSessionsUtils.putPreUseNewIMBAFlags(this.mIdentifier, strValueOf, true);
        }
        int namespace = ConfigManager.getInstance().getEnvParamsProvider().getNamespace(this.mIdentifier);
        String curLanguageCode = ConfigManager.getInstance().getMultiLanguageProvider().getCurLanguageCode();
        int i = 10;
        while (true) {
            int i2 = i - 1;
            if (i <= 0 || !fetchSessionsImpl(userId, strValueOf, namespace, -1L, curLanguageCode, -1)) {
                break;
            } else {
                i = i2;
            }
        }
        taskObserver.onCompleted();
    }
}
