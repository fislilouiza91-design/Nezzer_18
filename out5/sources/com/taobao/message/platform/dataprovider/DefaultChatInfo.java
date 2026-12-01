package com.taobao.message.platform.dataprovider;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.appcompat.graphics.drawable.a;
import com.alibaba.fastjson.JSON;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.code.Code;
import com.taobao.message.common.inter.service.listener.DataInfo;
import com.taobao.message.common.inter.service.listener.GetResultListener;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.common.inter.service.model.pdo.ConversationDO;
import com.taobao.message.kit.ConfigManager;
import com.taobao.message.kit.core.Module;
import com.taobao.message.kit.network.ConnectionAdapterManager;
import com.taobao.message.kit.network.IResultListener;
import com.taobao.message.kit.util.Env;
import com.taobao.message.kit.util.MessageLog;
import com.taobao.message.kit.util.ValueUtil;
import com.taobao.message.msgboxtree.engine.Task;
import com.taobao.message.msgboxtree.engine.TaskObserver;
import com.taobao.message.msgboxtree.engine.TreeEngine;
import com.taobao.message.msgboxtree.task.NodeTaskType;
import com.taobao.message.msgboxtree.task.event.data.EventNodeData;
import com.taobao.message.msgboxtree.tree.ContentNode;
import com.taobao.message.msgboxtree.tree.NodeConstant;
import com.taobao.message.orm_common.constant.SessionModelKey;
import com.taobao.message.platform.convert.SessionConverter;
import com.taobao.message.platform.mtop.sessiontags.SessionTagStarRequest;
import com.taobao.message.platform.mtop.sessiontags.SessionTagUnStarRequest;
import com.taobao.message.platform.util.ConversationUtil;
import com.taobao.message.profile.DataSourceManager;
import com.taobao.message.profile.datasource.AccountDatasource;
import com.taobao.message.profile.datasource.dataobject.Account;
import com.taobao.message.profile.datasource.dataobject.AccountQueryDTO;
import com.taobao.message.profile.remote.ProfileRemoteInterface;
import com.taobao.message.profile.remote.impl.QuerySingleAccountInfoRequest;
import com.taobao.message.ripple.datasource.SessionDatasource;
import com.taobao.message.ripple.datasource.dataobject.ChangedRecoder;
import com.taobao.message.ripple.datasource.dataobject.Session;
import com.taobao.tao.remotebusiness.js.MtopJSBridge;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class DefaultChatInfo implements IChatInfo {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final String TAG = "DefaultChatInfo";
    private volatile Account mAccount;
    private volatile Code mCode;
    private volatile ConversationDO mConversationDO;
    private String mDigest;
    private String mIdentifier;
    private List<GetResultListener<Code, Void>> mListeners;
    private GetResultListener<Code, Void> mProxyListener;
    private int mSessionType;
    private String mToAccountId;
    private int mToAccountType;

    /* JADX INFO: renamed from: com.taobao.message.platform.dataprovider.DefaultChatInfo$2, reason: invalid class name */
    public class AnonymousClass2 implements GetResultListener<Session, Object> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        final /* synthetic */ CallContext val$callContext;
        final /* synthetic */ GetResultListener val$listener;

        public AnonymousClass2(GetResultListener getResultListener, CallContext callContext) {
            this.val$listener = getResultListener;
            this.val$callContext = callContext;
        }

        public void onError(String str, String str2, Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "233004080")) {
                iSurgeon.surgeon$dispatch("233004080", new Object[]{this, str, str2, obj});
            } else {
                this.val$listener.onError(str, str2, (Object) null);
            }
        }

        public void onSuccess(Session session, Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1749580702")) {
                iSurgeon.surgeon$dispatch("-1749580702", new Object[]{this, session, obj});
                return;
            }
            final EventNodeData eventNodeData = new EventNodeData();
            eventNodeData.setType(1);
            ArrayList arrayList = new ArrayList();
            arrayList.add(session);
            eventNodeData.setContentList(arrayList);
            ((TreeEngine) Module.getInstance().get(TreeEngine.class, DefaultChatInfo.this.mIdentifier)).execute(Task.obtain(7, NodeConstant.IM_NODE_CODE, eventNodeData), new TaskObserver<Object>() { // from class: com.taobao.message.platform.dataprovider.DefaultChatInfo.2.1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;
                Code code = null;

                private void eventUpdateSession() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-379704895")) {
                        iSurgeon2.surgeon$dispatch("-379704895", new Object[]{this});
                        return;
                    }
                    Code code = this.code;
                    if (code == null) {
                        code = NodeConstant.ROOT_NODE_CODE;
                    }
                    ((TreeEngine) Module.getInstance().get(TreeEngine.class, DefaultChatInfo.this.mIdentifier)).execute(Task.obtain(NodeTaskType.EVENT_UPDATE_DATA, code, eventNodeData), new TaskObserver<List<ContentNode>>() { // from class: com.taobao.message.platform.dataprovider.DefaultChatInfo.2.1.1
                        private static transient /* synthetic */ ISurgeon $surgeonFlag;
                        private Map<Code, ContentNode> contents = new HashMap();

                        private void handleCallback() {
                            ISurgeon iSurgeon3 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon3, "1650658266")) {
                                iSurgeon3.surgeon$dispatch("1650658266", new Object[]{this});
                                return;
                            }
                            if (!this.contents.isEmpty() && this.contents.size() == 1) {
                                AnonymousClass2.this.val$listener.onSuccess(this.contents.keySet().iterator().next(), (Object) null);
                            } else if (!Env.isDebug()) {
                                AnonymousClass2.this.val$listener.onError((String) null, (String) null, (Object) null);
                            } else {
                                throw new IllegalStateException("contents is illegal, " + this.contents.toString());
                            }
                        }

                        @Override // com.taobao.message.msgboxtree.engine.TaskObserver
                        public void onCompleted() {
                            ISurgeon iSurgeon3 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon3, "-1755500553")) {
                                iSurgeon3.surgeon$dispatch("-1755500553", new Object[]{this});
                            } else {
                                handleCallback();
                            }
                        }

                        @Override // com.taobao.message.msgboxtree.engine.TaskObserver
                        public void onError(String str, String str2, Object obj2) {
                            ISurgeon iSurgeon3 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon3, "-1315779062")) {
                                iSurgeon3.surgeon$dispatch("-1315779062", new Object[]{this, str, str2, obj2});
                            } else {
                                handleCallback();
                            }
                        }

                        @Override // com.taobao.message.msgboxtree.engine.TaskObserver
                        public void onData(List<ContentNode> list, DataInfo dataInfo) {
                            ISurgeon iSurgeon3 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon3, "-462809035")) {
                                iSurgeon3.surgeon$dispatch("-462809035", new Object[]{this, list, dataInfo});
                                return;
                            }
                            if (list != null) {
                                for (ContentNode contentNode : list) {
                                    if (contentNode.getNodeCode() != null) {
                                        this.contents.put(contentNode.getNodeCode(), contentNode);
                                    }
                                }
                            }
                        }
                    }, AnonymousClass2.this.val$callContext);
                }

                @Override // com.taobao.message.msgboxtree.engine.TaskObserver
                public void onCompleted() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-1415163542")) {
                        iSurgeon2.surgeon$dispatch("-1415163542", new Object[]{this});
                    } else {
                        eventUpdateSession();
                    }
                }

                @Override // com.taobao.message.msgboxtree.engine.TaskObserver
                public void onData(Object obj2, DataInfo dataInfo) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-125504419")) {
                        iSurgeon2.surgeon$dispatch("-125504419", new Object[]{this, obj2, dataInfo});
                    } else if (obj2 instanceof Code) {
                        this.code = (Code) obj2;
                    }
                }

                @Override // com.taobao.message.msgboxtree.engine.TaskObserver
                public void onError(String str, String str2, Object obj2) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-2014311235")) {
                        iSurgeon2.surgeon$dispatch("-2014311235", new Object[]{this, str, str2, obj2});
                    } else {
                        eventUpdateSession();
                    }
                }
            }, this.val$callContext);
        }
    }

    public DefaultChatInfo(Code code, @NonNull String str) {
        this(code, -1, (String) null, -1, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getAccountInfoNew(String str, String str2, final GetResultListener<Account, Void> getResultListener, final boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "157859667")) {
            iSurgeon.surgeon$dispatch("157859667", new Object[]{this, str, str2, getResultListener, Boolean.valueOf(z)});
            return;
        }
        QuerySingleAccountInfoRequest querySingleAccountInfoRequest = new QuerySingleAccountInfoRequest();
        querySingleAccountInfoRequest.setAPI_NAME(str);
        querySingleAccountInfoRequest.setSellerUserId(str2);
        ConnectionAdapterManager.instance().getConnection(1).asyncRequest(querySingleAccountInfoRequest.toRequestMap(), new IResultListener() { // from class: com.taobao.message.platform.dataprovider.DefaultChatInfo.6
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public void onResult(int i, Map<String, Object> map) {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-1009005725")) {
                    iSurgeon2.surgeon$dispatch("-1009005725", new Object[]{this, Integer.valueOf(i), map});
                    return;
                }
                if (200 != i) {
                    if (z) {
                        return;
                    }
                    getResultListener.onError(String.valueOf(i), "network return failed", (Object) null);
                    return;
                }
                if (map != null && !map.isEmpty()) {
                    String str3 = (String) map.get("responseData");
                    if (!TextUtils.isEmpty(str3)) {
                        getResultListener.onSuccess((Account) JSON.parseObject(str3, Account.class), (Object) null);
                        return;
                    }
                }
                if (z) {
                    return;
                }
                getResultListener.onError("-1", "resultInfo is empty or dataJson is empty", (Object) null);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getAccountInfoOld(String str, int i, final GetResultListener<Account, Void> getResultListener, final boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "13689127")) {
            iSurgeon.surgeon$dispatch("13689127", new Object[]{this, str, Integer.valueOf(i), getResultListener, Boolean.valueOf(z)});
            return;
        }
        final ArrayList arrayList = new ArrayList();
        arrayList.add(new AccountQueryDTO(i, str));
        final CallContext callContextObtain = CallContext.obtain(this.mIdentifier);
        ((ProfileRemoteInterface) DataSourceManager.getInstance().get(ProfileRemoteInterface.class, this.mIdentifier)).queryAccounts(arrayList, false, new GetResultListener<List<Account>, Object>() { // from class: com.taobao.message.platform.dataprovider.DefaultChatInfo.7
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public void onError(String str2, String str3, Object obj) {
                GetResultListener getResultListener2;
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1487587061")) {
                    iSurgeon2.surgeon$dispatch("1487587061", new Object[]{this, str2, str3, obj});
                    return;
                }
                List<Account> accountsWithQueryDTOLocal = ((AccountDatasource) DataSourceManager.getInstance().get(AccountDatasource.class, DefaultChatInfo.this.mIdentifier)).getAccountsWithQueryDTOLocal(arrayList, callContextObtain);
                if (accountsWithQueryDTOLocal == null || accountsWithQueryDTOLocal.size() != 1) {
                    if (z || (getResultListener2 = getResultListener) == null) {
                        return;
                    }
                    getResultListener2.onError("-1", "local account is null", (Object) null);
                    return;
                }
                DefaultChatInfo.this.mAccount = accountsWithQueryDTOLocal.get(0);
                GetResultListener getResultListener3 = getResultListener;
                if (getResultListener3 != null) {
                    getResultListener3.onSuccess(DefaultChatInfo.this.mAccount, (Object) null);
                }
            }

            public void onSuccess(List<Account> list, Object obj) {
                GetResultListener getResultListener2;
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-611007753")) {
                    iSurgeon2.surgeon$dispatch("-611007753", new Object[]{this, list, obj});
                    return;
                }
                if (list != null && list.size() == 1) {
                    GetResultListener getResultListener3 = getResultListener;
                    if (getResultListener3 != null) {
                        getResultListener3.onSuccess(list.get(0), (Object) null);
                        return;
                    }
                    return;
                }
                List<Account> accountsWithQueryDTOLocal = ((AccountDatasource) DataSourceManager.getInstance().get(AccountDatasource.class, DefaultChatInfo.this.mIdentifier)).getAccountsWithQueryDTOLocal(arrayList, callContextObtain);
                if (accountsWithQueryDTOLocal == null || accountsWithQueryDTOLocal.size() != 1) {
                    if (z || (getResultListener2 = getResultListener) == null) {
                        return;
                    }
                    getResultListener2.onError("-1", "local account is null", (Object) null);
                    return;
                }
                DefaultChatInfo.this.mAccount = accountsWithQueryDTOLocal.get(0);
                GetResultListener getResultListener4 = getResultListener;
                if (getResultListener4 != null) {
                    getResultListener4.onSuccess(DefaultChatInfo.this.mAccount, (Object) null);
                }
            }
        }, callContextObtain);
    }

    private void onPrepareData(@NonNull GetResultListener<Code, Void> getResultListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1317683754")) {
            iSurgeon.surgeon$dispatch("-1317683754", new Object[]{this, getResultListener});
            return;
        }
        SessionDatasource sessionDatasource = (SessionDatasource) com.taobao.message.ripple.DataSourceManager.getInstance().get(SessionDatasource.class, this.mIdentifier);
        if (sessionDatasource != null) {
            CallContext callContextObtain = CallContext.obtain(this.mIdentifier);
            sessionDatasource.openSession(this.mToAccountType, this.mToAccountId, this.mSessionType, this.mDigest, new AnonymousClass2(getResultListener, callContextObtain), callContextObtain);
        } else if (getResultListener != null) {
            getResultListener.onError("sdk init error", "", (Object) null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean saveTagsToLocal(Session session, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "62178392")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("62178392", new Object[]{this, session, str})).booleanValue();
        }
        ArrayList arrayList = new ArrayList();
        ChangedRecoder changedRecoder = new ChangedRecoder();
        changedRecoder.setEntryCode(session.getSessionCode());
        changedRecoder.setChangedTime(System.currentTimeMillis());
        Map<String, String> sessionData = session.getSessionData();
        if (sessionData == null) {
            sessionData = new HashMap<>();
        }
        sessionData.put("tags", str);
        HashMap map = new HashMap();
        map.put(SessionModelKey.SESSION_DATA, sessionData);
        changedRecoder.setChangedMap(map);
        arrayList.add(changedRecoder);
        return ((SessionDatasource) com.taobao.message.ripple.DataSourceManager.getInstance().get(SessionDatasource.class, this.mIdentifier)).updateSessions(arrayList, null);
    }

    @Override // com.taobao.message.platform.dataprovider.IChatInfo
    public void getAccountInfo(final GetResultListener<Account, Void> getResultListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "337684439")) {
            iSurgeon.surgeon$dispatch("337684439", new Object[]{this, getResultListener});
        } else if (this.mAccount == null) {
            getConversationDO(new GetResultListener<ConversationDO, Void>() { // from class: com.taobao.message.platform.dataprovider.DefaultChatInfo.4
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                public void onError(String str, String str2, Void r7) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "191633277")) {
                        iSurgeon2.surgeon$dispatch("191633277", new Object[]{this, str, str2, r7});
                        return;
                    }
                    GetResultListener getResultListener2 = getResultListener;
                    if (getResultListener2 != null) {
                        getResultListener2.onError(str, str2, r7);
                    }
                }

                public void onSuccess(ConversationDO conversationDO, Void r9) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "1921751775")) {
                        iSurgeon2.surgeon$dispatch("1921751775", new Object[]{this, conversationDO, r9});
                        return;
                    }
                    if (conversationDO == null || conversationDO.target == null) {
                        GetResultListener getResultListener2 = getResultListener;
                        if (getResultListener2 != null) {
                            getResultListener2.onError("-1", "data or data.target is null", (Object) null);
                            return;
                        }
                        return;
                    }
                    ArrayList arrayList = new ArrayList();
                    int integer = ValueUtil.getInteger(conversationDO.target, "userAccountType", -1);
                    String string = ValueUtil.getString(conversationDO.target, "targetId");
                    if (TextUtils.isEmpty(string) || integer == -1) {
                        GetResultListener getResultListener3 = getResultListener;
                        if (getResultListener3 != null) {
                            getResultListener3.onError("-1", "accountType or accountId is invalid", (Object) null);
                            return;
                        }
                        return;
                    }
                    arrayList.add(new AccountQueryDTO(integer, string));
                    List<Account> accountsWithQueryDTOLocal = ((AccountDatasource) DataSourceManager.getInstance().get(AccountDatasource.class, DefaultChatInfo.this.mIdentifier)).getAccountsWithQueryDTOLocal(arrayList, CallContext.obtain(DefaultChatInfo.this.mIdentifier));
                    if (accountsWithQueryDTOLocal == null || accountsWithQueryDTOLocal.size() != 1) {
                        GetResultListener getResultListener4 = getResultListener;
                        if (getResultListener4 != null) {
                            getResultListener4.onError("-1", "local account is null", (Object) null);
                            return;
                        }
                        return;
                    }
                    DefaultChatInfo.this.mAccount = accountsWithQueryDTOLocal.get(0);
                    GetResultListener getResultListener5 = getResultListener;
                    if (getResultListener5 != null) {
                        getResultListener5.onSuccess(DefaultChatInfo.this.mAccount, (Object) null);
                    }
                }
            });
        } else if (getResultListener != null) {
            getResultListener.onSuccess(this.mAccount, (Object) null);
        }
    }

    @Override // com.taobao.message.platform.dataprovider.IChatInfo
    public void getAccountInfoRealTime(final GetResultListener<Account, Void> getResultListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2014097100")) {
            iSurgeon.surgeon$dispatch("2014097100", new Object[]{this, getResultListener});
        } else if (this.mAccount == null) {
            getConversationDO(new GetResultListener<ConversationDO, Void>() { // from class: com.taobao.message.platform.dataprovider.DefaultChatInfo.5
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                public void onError(String str, String str2, Void r7) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "1496027006")) {
                        iSurgeon2.surgeon$dispatch("1496027006", new Object[]{this, str, str2, r7});
                        return;
                    }
                    GetResultListener getResultListener2 = getResultListener;
                    if (getResultListener2 != null) {
                        getResultListener2.onError(str, str2, r7);
                    }
                }

                public void onSuccess(ConversationDO conversationDO, Void r9) {
                    Map map;
                    boolean z = true;
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-1572679968")) {
                        iSurgeon2.surgeon$dispatch("-1572679968", new Object[]{this, conversationDO, r9});
                        return;
                    }
                    if (conversationDO == null || (map = conversationDO.target) == null) {
                        GetResultListener getResultListener2 = getResultListener;
                        if (getResultListener2 != null) {
                            getResultListener2.onError("-1", "data or data.target is null", (Object) null);
                            return;
                        }
                        return;
                    }
                    int integer = ValueUtil.getInteger(map, "userAccountType", -1);
                    String string = ValueUtil.getString(conversationDO.target, "targetId");
                    if (TextUtils.isEmpty(string) || integer == -1) {
                        GetResultListener getResultListener3 = getResultListener;
                        if (getResultListener3 != null) {
                            getResultListener3.onError("-1", "accountType or accountId is invalid", (Object) null);
                            return;
                        }
                        return;
                    }
                    Account account = ConversationUtil.parseAccount(conversationDO);
                    if (account != null) {
                        GetResultListener getResultListener4 = getResultListener;
                        if (getResultListener4 != null) {
                            getResultListener4.onSuccess(account, (Object) null);
                        }
                    } else {
                        z = false;
                    }
                    String orangeConfig = ConfigManager.getInstance().getConfigurableInfoProvider().getOrangeConfig("IM_ACCOUNT_INFO", "use_new_account_info_api", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES);
                    String str = (String) a.b("get_single_account_api_key");
                    if (TextUtils.isEmpty(str) || !Boolean.parseBoolean(orangeConfig)) {
                        DefaultChatInfo.this.getAccountInfoOld(string, integer, getResultListener, z);
                    } else {
                        DefaultChatInfo.this.getAccountInfoNew(str, string, getResultListener, z);
                    }
                }
            });
        } else if (getResultListener != null) {
            getResultListener.onSuccess(this.mAccount, (Object) null);
        }
    }

    @Override // com.taobao.message.platform.dataprovider.IChatInfo
    public void getConversationDO(final GetResultListener<ConversationDO, Void> getResultListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-343909564")) {
            iSurgeon.surgeon$dispatch("-343909564", new Object[]{this, getResultListener});
        } else if (this.mConversationDO == null) {
            getNodeCode(new GetResultListener<Code, Void>() { // from class: com.taobao.message.platform.dataprovider.DefaultChatInfo.3
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                public void onError(String str, String str2, Void r7) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-1112760452")) {
                        iSurgeon2.surgeon$dispatch("-1112760452", new Object[]{this, str, str2, r7});
                        return;
                    }
                    GetResultListener getResultListener2 = getResultListener;
                    if (getResultListener2 != null) {
                        getResultListener2.onError(str, str2, r7);
                    }
                }

                public void onSuccess(Code code, Void r7) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "386035580")) {
                        iSurgeon2.surgeon$dispatch("386035580", new Object[]{this, code, r7});
                        return;
                    }
                    Task taskObtain = Task.obtain(2, code);
                    final CallContext callContextObtain = CallContext.obtain(DefaultChatInfo.this.mIdentifier);
                    ((TreeEngine) Module.getInstance().get(TreeEngine.class, DefaultChatInfo.this.mIdentifier)).execute(taskObtain, new TaskObserver<List<ContentNode>>() { // from class: com.taobao.message.platform.dataprovider.DefaultChatInfo.3.1
                        private static transient /* synthetic */ ISurgeon $surgeonFlag;
                        Map<Code, ContentNode> nodeCodeMap = new HashMap();

                        @Override // com.taobao.message.msgboxtree.engine.TaskObserver
                        public void onCompleted() {
                            ISurgeon iSurgeon3 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon3, "2035331883")) {
                                iSurgeon3.surgeon$dispatch("2035331883", new Object[]{this});
                                return;
                            }
                            if (this.nodeCodeMap.size() != 1) {
                                if (Env.isDebug()) {
                                    throw new IllegalStateException("nodeCodeMap = " + this.nodeCodeMap.toString());
                                }
                                GetResultListener getResultListener2 = getResultListener;
                                if (getResultListener2 != null) {
                                    getResultListener2.onError("-1", "nodeCodeMap = " + this.nodeCodeMap.toString(), (Object) null);
                                    return;
                                }
                                return;
                            }
                            ContentNode next = this.nodeCodeMap.values().iterator().next();
                            if (next.isSessionNode() && next.getEntityData() != null && (next.getEntityData() instanceof Session)) {
                                DefaultChatInfo.this.mConversationDO = SessionConverter.convert((Session) next.getEntityData(), callContextObtain);
                                AnonymousClass3 anonymousClass3 = AnonymousClass3.this;
                                GetResultListener getResultListener3 = getResultListener;
                                if (getResultListener3 != null) {
                                    getResultListener3.onSuccess(DefaultChatInfo.this.mConversationDO, (Object) null);
                                    return;
                                }
                                return;
                            }
                            GetResultListener getResultListener4 = getResultListener;
                            if (getResultListener4 != null) {
                                getResultListener4.onError("-1", "node.EntityData = " + next.getEntityData(), (Object) null);
                            }
                        }

                        @Override // com.taobao.message.msgboxtree.engine.TaskObserver
                        public void onError(String str, String str2, Object obj) {
                            ISurgeon iSurgeon3 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon3, "2034342974")) {
                                iSurgeon3.surgeon$dispatch("2034342974", new Object[]{this, str, str2, obj});
                                return;
                            }
                            GetResultListener getResultListener2 = getResultListener;
                            if (getResultListener2 != null) {
                                getResultListener2.onError(str, str2, (Object) null);
                            }
                        }

                        @Override // com.taobao.message.msgboxtree.engine.TaskObserver
                        public void onData(List<ContentNode> list, DataInfo dataInfo) {
                            ISurgeon iSurgeon3 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon3, "-1380465559")) {
                                iSurgeon3.surgeon$dispatch("-1380465559", new Object[]{this, list, dataInfo});
                            } else if (list != null) {
                                for (ContentNode contentNode : list) {
                                    this.nodeCodeMap.put(contentNode.getNodeCode(), contentNode);
                                }
                            }
                        }
                    }, callContextObtain);
                }
            });
        } else if (getResultListener != null) {
            getResultListener.onSuccess(this.mConversationDO, (Object) null);
        }
    }

    @Override // com.taobao.message.platform.dataprovider.IChatInfo
    public void getNodeCode(GetResultListener<Code, Void> getResultListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-331496093")) {
            iSurgeon.surgeon$dispatch("-331496093", new Object[]{this, getResultListener});
            return;
        }
        synchronized (this) {
            try {
                if (this.mCode != null) {
                    if (getResultListener != null) {
                        getResultListener.onSuccess(this.mCode, (Object) null);
                    }
                    return;
                }
                if (getResultListener != null) {
                    this.mListeners.add(getResultListener);
                }
                if (this.mProxyListener == null) {
                    GetResultListener<Code, Void> getResultListener2 = new GetResultListener<Code, Void>() { // from class: com.taobao.message.platform.dataprovider.DefaultChatInfo.1
                        private static transient /* synthetic */ ISurgeon $surgeonFlag;

                        public void onError(String str, String str2, Void r7) {
                            ISurgeon iSurgeon2 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon2, "573419386")) {
                                iSurgeon2.surgeon$dispatch("573419386", new Object[]{this, str, str2, r7});
                                return;
                            }
                            synchronized (DefaultChatInfo.this) {
                                try {
                                    Iterator it = DefaultChatInfo.this.mListeners.iterator();
                                    while (it.hasNext()) {
                                        ((GetResultListener) it.next()).onError(str, str2, r7);
                                    }
                                    DefaultChatInfo.this.mListeners.clear();
                                    DefaultChatInfo.this.mProxyListener = null;
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                        }

                        public void onSuccess(Code code, Void r6) {
                            ISurgeon iSurgeon2 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon2, "-567904578")) {
                                iSurgeon2.surgeon$dispatch("-567904578", new Object[]{this, code, r6});
                                return;
                            }
                            if (code == null) {
                                onError((String) null, (String) null, (Void) null);
                                return;
                            }
                            synchronized (DefaultChatInfo.this) {
                                try {
                                    DefaultChatInfo.this.mCode = code;
                                    Iterator it = DefaultChatInfo.this.mListeners.iterator();
                                    while (it.hasNext()) {
                                        ((GetResultListener) it.next()).onSuccess(DefaultChatInfo.this.mCode, r6);
                                    }
                                    DefaultChatInfo.this.mListeners.clear();
                                    DefaultChatInfo.this.mProxyListener = null;
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                        }
                    };
                    this.mProxyListener = getResultListener2;
                    onPrepareData(getResultListener2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.taobao.message.platform.dataprovider.IChatInfo
    public void setSessionTagStar(final GetResultListener<Void, Void> getResultListener, boolean z) {
        Map<String, Object> requestMap;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-938335900")) {
            iSurgeon.surgeon$dispatch("-938335900", new Object[]{this, getResultListener, Boolean.valueOf(z)});
            return;
        }
        if (this.mConversationDO == null) {
            getResultListener.onError((String) null, (String) null, (Object) null);
            return;
        }
        if (z) {
            SessionTagStarRequest sessionTagStarRequest = new SessionTagStarRequest();
            String str = (String) a.b("session_view_star");
            sessionTagStarRequest.setSessionId(this.mConversationDO.sessionCode.getId());
            sessionTagStarRequest.setAPI_NAME(str);
            requestMap = sessionTagStarRequest.toRequestMap();
        } else {
            SessionTagUnStarRequest sessionTagUnStarRequest = new SessionTagUnStarRequest();
            sessionTagUnStarRequest.setAPI_NAME((String) a.b("session_view_unstar"));
            sessionTagUnStarRequest.setSessionId(this.mConversationDO.sessionCode.getId());
            requestMap = sessionTagUnStarRequest.toRequestMap();
        }
        ConnectionAdapterManager.instance().getConnection(1).asyncRequest(requestMap, new IResultListener() { // from class: com.taobao.message.platform.dataprovider.DefaultChatInfo.8
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public void onResult(int i, Map<String, Object> map) {
                Session session;
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "-986373471")) {
                    iSurgeon2.surgeon$dispatch("-986373471", new Object[]{this, Integer.valueOf(i), map});
                    return;
                }
                if (200 != i) {
                    if (map == null || map.isEmpty()) {
                        getResultListener.onError("UN-KNOW", (String) null, (Object) null);
                        return;
                    } else {
                        getResultListener.onError(String.valueOf(map.get("responseCode")), (String) null, (Object) null);
                        return;
                    }
                }
                if (map == null || map.isEmpty()) {
                    return;
                }
                String string = map.get("responseData").toString();
                if (!TextUtils.isEmpty(string) && (session = (Session) JSON.parseObject(string, Session.class)) != null && session.getSessionData() != null) {
                    String string2 = session.getSessionData().get("tags").toString();
                    if (!TextUtils.isEmpty(string2)) {
                        DefaultChatInfo.this.saveTagsToLocal(session, string2);
                    }
                }
                getResultListener.onSuccess((Object) null, (Object) null);
            }
        });
    }

    public DefaultChatInfo(int i, String str, int i2, @NonNull String str2) {
        this((Code) null, i, str, i2, str2);
    }

    public DefaultChatInfo(int i, String str, int i2, String str2, @NonNull String str3) {
        this((Code) null, i, str, i2, str3);
        this.mDigest = str2;
    }

    private DefaultChatInfo(Code code, int i, String str, int i2, @NonNull String str2) {
        this.mCode = null;
        this.mConversationDO = null;
        this.mAccount = null;
        this.mProxyListener = null;
        this.mListeners = new ArrayList();
        MessageLog.d(TAG, "DefaultChatInfo()");
        this.mCode = code;
        this.mToAccountType = i;
        this.mToAccountId = str;
        this.mSessionType = i2;
        this.mIdentifier = str2;
    }

    @Override // com.taobao.message.platform.dataprovider.IChatInfo
    public Code getNodeCode() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1929372481") ? (Code) iSurgeon.surgeon$dispatch("1929372481", new Object[]{this}) : this.mCode;
    }
}
