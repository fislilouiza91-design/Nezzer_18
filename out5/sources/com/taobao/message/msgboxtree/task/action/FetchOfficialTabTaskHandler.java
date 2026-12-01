package com.taobao.message.msgboxtree.task.action;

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
import com.taobao.message.kit.network.IMTypeToken;
import com.taobao.message.kit.result.Result;
import com.taobao.message.kit.sessionid.SessionIdSwitch;
import com.taobao.message.kit.util.Env;
import com.taobao.message.msgboxtree.ErrorCode;
import com.taobao.message.msgboxtree.engine.ExecuteContext;
import com.taobao.message.msgboxtree.engine.Task;
import com.taobao.message.msgboxtree.engine.TaskHandler;
import com.taobao.message.msgboxtree.engine.TaskObserver;
import com.taobao.message.msgboxtree.repository.OfficialTabRepository;
import com.taobao.message.msgboxtree.tree.impl.ContentNodeBuilder;
import com.taobao.message.ripple.datasource.dataobject.OfficialTab;
import com.taobao.message.ripple.network.fetchofficialtab.FetchOfficialTabRequest;
import com.taobao.message.ripple.network.fetchofficialtab.OfficialTabResponse;
import com.taobao.message.sync.sdk.SessionIdSyncDataFilter;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class FetchOfficialTabTaskHandler implements TaskHandler<Object, List<OfficialTab>> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private final String mIdentifier;
    private final OfficialTabRepository mOfficialTabRepository;

    public FetchOfficialTabTaskHandler(String str, OfficialTabRepository officialTabRepository) {
        this.mIdentifier = str;
        this.mOfficialTabRepository = officialTabRepository;
    }

    @Override // com.taobao.message.msgboxtree.engine.TaskHandler
    public void execute(Task<Object> task, TaskObserver<List<OfficialTab>> taskObserver, ExecuteContext executeContext, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-845208261")) {
            iSurgeon.surgeon$dispatch("-845208261", new Object[]{this, task, taskObserver, executeContext, callContext});
            return;
        }
        String str = (String) a.b("official_query_session_tab_list_api_key");
        if (TextUtils.isEmpty(str)) {
            if (Env.isDebug()) {
                throw new IllegalArgumentException("official_query_session_tab_list_api_key api not registered");
            }
            taskObserver.onError("", "official_query_session_tab_list_api_key api not registered", null);
            return;
        }
        String strValueOf = String.valueOf(ConfigManager.getInstance().getLoginAdapter().getAccountType(this.mIdentifier));
        String userId = ConfigManager.getInstance().getLoginAdapter().getUserId(this.mIdentifier);
        FetchOfficialTabRequest fetchOfficialTabRequest = new FetchOfficialTabRequest(str);
        fetchOfficialTabRequest.userAccountType = strValueOf;
        fetchOfficialTabRequest.userAccountId = userId;
        Result resultSyncRequest = ConnectionAdapterManager.instance().getConnection(1).syncRequest(fetchOfficialTabRequest.toRequest(), new IMResultJsonConvert(IMTypeToken.getParameterized(List.class, new Type[]{OfficialTabResponse.class}).getType()));
        if (!resultSyncRequest.isSuccess()) {
            taskObserver.onError(resultSyncRequest.getCode(), resultSyncRequest.getMessage(), null);
            return;
        }
        List<OfficialTabResponse> list = (List) resultSyncRequest.getData();
        if (list == null || list.isEmpty()) {
            taskObserver.onError(ErrorCode.UNKNOW, "is empty", null);
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (OfficialTabResponse officialTabResponse : list) {
            OfficialTab officialTab = new OfficialTab();
            Code code = new Code(officialTabResponse.schemaUserSessionViewId);
            officialTab.setNamespace(officialTabResponse.namespace);
            officialTab.setCode(ContentNodeBuilder.buildNodeCodeWithSession(code));
            officialTab.setSessionCode(code);
            officialTab.setSessionType(officialTabResponse.sessionType);
            officialTab.setTitle(officialTabResponse.schemaName);
            officialTab.setIcon(officialTabResponse.icon);
            officialTab.setPublicAccountId(officialTabResponse.publicAccountId);
            officialTab.setAccountType(officialTabResponse.accountType);
            officialTab.setSubscribeLevel(officialTabResponse.subscribeLevel);
            officialTab.setSubscribeBindPush(officialTabResponse.subscribeBindPush);
            Map<String, String> map = officialTabResponse.ext;
            if (map != null && !map.isEmpty()) {
                officialTab.setExt(new ConcurrentHashMap(officialTabResponse.ext));
            }
            officialTab.setOrder(officialTabResponse.schemaOrder);
            officialTab.setStatus(officialTabResponse.status);
            arrayList.add(officialTab);
            List<OfficialTabResponse> list2 = officialTabResponse.subPublicAccountSchemaList;
            if (list2 != null && !list2.isEmpty()) {
                for (OfficialTabResponse officialTabResponse2 : list2) {
                    OfficialTab officialTab2 = new OfficialTab();
                    officialTab2.setNamespace(officialTabResponse2.namespace);
                    officialTab2.setCode(ContentNodeBuilder.buildNodeCodeWithSession(new Code(officialTabResponse2.schemaUserSessionViewId)));
                    officialTab2.setSessionCode(new Code(officialTabResponse2.schemaUserSessionViewId));
                    officialTab2.setSessionType(officialTabResponse2.sessionType);
                    officialTab2.setParentSessionCode(code);
                    officialTab2.setTitle(officialTabResponse2.schemaName);
                    officialTab2.setIcon(officialTabResponse2.icon);
                    officialTab2.setPublicAccountId(officialTabResponse2.publicAccountId);
                    officialTab2.setAccountType(officialTabResponse2.accountType);
                    officialTab2.setSubscribeLevel(officialTabResponse2.subscribeLevel);
                    officialTab2.setSubscribeBindPush(officialTabResponse2.subscribeBindPush);
                    Map<String, String> map2 = officialTabResponse2.ext;
                    if (map2 != null && !map2.isEmpty()) {
                        officialTab2.setExt(new ConcurrentHashMap(officialTabResponse2.ext));
                    }
                    officialTab2.setOrder(officialTabResponse2.schemaOrder);
                    officialTab2.setStatus(officialTabResponse2.status);
                    arrayList.add(officialTab2);
                }
            }
        }
        if (SessionIdSwitch.isEnabled() && SessionIdSyncDataFilter.isManaged()) {
            if (!this.mOfficialTabRepository.save(arrayList)) {
                taskObserver.onError("SESSION_ID_TAB_SAVE", "官方号数据未保存", null);
                return;
            }
            taskObserver.onData(arrayList, new DataInfo(1));
        } else {
            taskObserver.onData(arrayList, new DataInfo(1));
            this.mOfficialTabRepository.save(arrayList);
        }
        taskObserver.onCompleted();
    }
}
