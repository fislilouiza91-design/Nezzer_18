package com.taobao.message.platform.task.action;

import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.inter.service.listener.DataInfo;
import com.taobao.message.common.inter.service.listener.OnDataGetResultListener;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.kit.util.Env;
import com.taobao.message.kit.util.MessageLog;
import com.taobao.message.msgboxtree.engine.ExecuteContext;
import com.taobao.message.msgboxtree.engine.SafeTaskObserver;
import com.taobao.message.msgboxtree.engine.Task;
import com.taobao.message.msgboxtree.engine.TaskHandler;
import com.taobao.message.msgboxtree.engine.TaskObserver;
import com.taobao.message.msgboxtree.tree.ContentNode;
import com.taobao.message.profile.DataSourceManager;
import com.taobao.message.profile.datasource.AccountDatasource;
import com.taobao.message.profile.datasource.QueryStrategy;
import com.taobao.message.profile.datasource.dataobject.Account;
import com.taobao.message.profile.datasource.dataobject.AccountQueryDTO;
import com.taobao.message.ripple.datasource.dataobject.Message;
import com.taobao.message.ripple.datasource.dataobject.Session;
import com.taobao.message.ripple.utils.ExceptionHelper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class GetAccountTaskHandler<TD> implements TaskHandler<TD, List<ContentNode>> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final String TAG = "GetAccountTaskHandler";
    private final String identifier;
    private final boolean isOfficial;

    public static class AccountResultListener implements OnDataGetResultListener<List<Account>, Object> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        private final Map<String, List<ContentNode>> contentNodeMap;
        private final TaskObserver<List<ContentNode>> observer;
        private final DataInfo sourceDesc;

        public void onComplete(Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "140666160")) {
                iSurgeon.surgeon$dispatch("140666160", new Object[]{this, obj});
                return;
            }
            TaskObserver<List<ContentNode>> taskObserver = this.observer;
            if (taskObserver != null) {
                taskObserver.onCompleted();
            }
        }

        public void onError(String str, String str2, Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1537866011")) {
                iSurgeon.surgeon$dispatch("-1537866011", new Object[]{this, str, str2, obj});
                return;
            }
            TaskObserver<List<ContentNode>> taskObserver = this.observer;
            if (taskObserver != null) {
                taskObserver.onCompleted();
            }
        }

        private AccountResultListener(TaskObserver<List<ContentNode>> taskObserver, Map<String, List<ContentNode>> map, DataInfo dataInfo) {
            this.observer = taskObserver;
            this.contentNodeMap = map;
            this.sourceDesc = dataInfo;
        }

        public void onData(List<Account> list, DataInfo dataInfo, Object obj) {
            TaskObserver<List<ContentNode>> taskObserver;
            List<ContentNode> list2;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "319488364")) {
                iSurgeon.surgeon$dispatch("319488364", new Object[]{this, list, dataInfo, obj});
                return;
            }
            if (list == null || list.isEmpty() || dataInfo.getSource() != 1) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            for (Account account : list) {
                if (!TextUtils.isEmpty(account.getAccountId()) && (list2 = this.contentNodeMap.get(AccountQueryDTO.getUniqueKey(account.getAccountId(), account.getAccountType()))) != null && !list2.isEmpty()) {
                    for (ContentNode contentNode : list2) {
                        if (contentNode != null) {
                            if (contentNode.isSessionNode() && contentNode.getEntityData() != null && (contentNode.getEntityData() instanceof Session)) {
                                if (((Session) contentNode.getEntityData()).getExt() == null) {
                                    ((Session) contentNode.getEntityData()).setExt(new HashMap());
                                }
                                ((Session) contentNode.getEntityData()).getExt().put("account", JSON.toJSONString(account));
                                arrayList.add(contentNode);
                            } else if (contentNode.isMessageNode() && contentNode.getEntityData() != null && (contentNode.getEntityData() instanceof Message)) {
                                if (((Message) contentNode.getEntityData()).getExt() == null) {
                                    ((Message) contentNode.getEntityData()).setExt(new HashMap());
                                }
                                ((Message) contentNode.getEntityData()).getExt().put("account", JSON.toJSONString(account));
                                arrayList.add(contentNode);
                            }
                        }
                    }
                }
            }
            if (arrayList.isEmpty() || (taskObserver = this.observer) == null) {
                return;
            }
            DataInfo dataInfo2 = this.sourceDesc;
            taskObserver.onData(arrayList, dataInfo2 == null ? new DataInfo(2) : new DataInfo(2, dataInfo2));
        }
    }

    public static class GetAccountTaskObserver extends SafeTaskObserver<List<ContentNode>> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        private Map<String, List<ContentNode>> contentNodeMap;
        private final String identifier;
        private final CallContext innerCallContext;
        private final boolean isOfficial;
        private final TaskObserver<List<ContentNode>> observer;
        private List<AccountQueryDTO> queryDTOs;
        private DataInfo sourceDesc;

        public GetAccountTaskObserver(TaskObserver<List<ContentNode>> taskObserver, String str, boolean z, CallContext callContext) {
            super(taskObserver);
            this.queryDTOs = new ArrayList();
            this.contentNodeMap = new HashMap();
            this.observer = taskObserver;
            this.identifier = str;
            this.isOfficial = z;
            this.innerCallContext = callContext;
        }

        private void filterLocalContent(ContentNode contentNode, Integer num, String str, List<AccountQueryDTO> list, Map<String, List<ContentNode>> map) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1403321358")) {
                iSurgeon.surgeon$dispatch("-1403321358", new Object[]{this, contentNode, num, str, list, map});
                return;
            }
            AccountQueryDTO accountQueryDTO = new AccountQueryDTO(num.intValue(), str);
            String uniqueKey = AccountQueryDTO.getUniqueKey(str, num.intValue());
            List<ContentNode> list2 = map.get(uniqueKey);
            if (list2 == null) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(contentNode);
                map.put(uniqueKey, arrayList);
            } else {
                list2.add(contentNode);
            }
            list.add(accountQueryDTO);
        }

        @Override // com.taobao.message.msgboxtree.engine.SafeTaskObserver, com.taobao.message.msgboxtree.engine.TaskObserver
        public void onCompleted() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-995103310")) {
                iSurgeon.surgeon$dispatch("-995103310", new Object[]{this});
                return;
            }
            if (this.queryDTOs.isEmpty()) {
                TaskObserver<List<ContentNode>> taskObserver = this.observer;
                if (taskObserver != null) {
                    taskObserver.onCompleted();
                    return;
                }
                return;
            }
            MessageLog.d(GetAccountTaskHandler.TAG, "begin query from remote, queryDTOs = " + this.queryDTOs);
            ((AccountDatasource) DataSourceManager.getInstance().get(AccountDatasource.class, this.identifier)).getAccountsWithQueryDTO(this.queryDTOs, this.isOfficial, QueryStrategy.NORMAL, new AccountResultListener(this.observer, this.contentNodeMap, this.sourceDesc), this.innerCallContext);
        }

        @Override // com.taobao.message.msgboxtree.engine.SafeTaskObserver, com.taobao.message.msgboxtree.engine.TaskObserver
        public void onError(String str, String str2, Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "838534917")) {
                iSurgeon.surgeon$dispatch("838534917", new Object[]{this, str, str2, obj});
            } else {
                super.onError(str, str2, obj);
            }
        }

        @Override // com.taobao.message.msgboxtree.engine.SafeTaskObserver, com.taobao.message.msgboxtree.engine.TaskObserver
        public void onData(List<ContentNode> list, DataInfo dataInfo) {
            GetAccountTaskObserver getAccountTaskObserver;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-260110928")) {
                iSurgeon.surgeon$dispatch("-260110928", new Object[]{this, list, dataInfo});
                return;
            }
            this.sourceDesc = dataInfo;
            if (list == null || list.isEmpty()) {
                getAccountTaskObserver = this;
            } else {
                ArrayList arrayList = new ArrayList();
                HashMap map = new HashMap();
                for (ContentNode contentNode : list) {
                    if (contentNode.isMessageNode() && contentNode.getEntityData() != null && (contentNode.getEntityData() instanceof Message)) {
                        Message message = (Message) contentNode.getEntityData();
                        filterLocalContent(contentNode, Integer.valueOf(message.getSenderAccountType()), message.getSenderId(), arrayList, map);
                    }
                    if (contentNode.isSessionNode() && contentNode.getEntityData() != null) {
                        Session session = (Session) contentNode.getEntityData();
                        if ((session.getType() == 103 || session.getType() == 101) && session.getTarget() != null && !session.getTarget().isEmpty()) {
                            try {
                                Integer numValueOf = Integer.valueOf(session.getTarget().get("userAccountType"));
                                String str = session.getTarget().get("targetId");
                                if (numValueOf == null) {
                                    MessageLog.e(GetAccountTaskHandler.TAG, "accountType is null " + session.getEntityId());
                                } else if (TextUtils.isEmpty(str)) {
                                    MessageLog.e(GetAccountTaskHandler.TAG, "accountID is null " + session.getEntityId());
                                } else {
                                    try {
                                        filterLocalContent(contentNode, numValueOf, str, arrayList, map);
                                    } catch (Exception e) {
                                        e = e;
                                        if (Env.isDebug()) {
                                            throw ExceptionHelper.wrapOrThrow(e);
                                        }
                                    }
                                }
                            } catch (Exception e2) {
                                e = e2;
                            }
                        }
                    }
                }
                getAccountTaskObserver = this;
                ArrayList<AccountQueryDTO> arrayList2 = new ArrayList(arrayList);
                List<Account> accountsWithQueryDTOLocal = ((AccountDatasource) DataSourceManager.getInstance().get(AccountDatasource.class, getAccountTaskObserver.identifier)).getAccountsWithQueryDTOLocal(arrayList, getAccountTaskObserver.innerCallContext);
                if (accountsWithQueryDTOLocal != null) {
                    for (Account account : accountsWithQueryDTOLocal) {
                        if (!TextUtils.isEmpty(account.getAccountId())) {
                            List<ContentNode> list2 = (List) map.get(AccountQueryDTO.getUniqueKey(account.getAccountId(), account.getAccountType()));
                            if (list2 != null) {
                                for (ContentNode contentNode2 : list2) {
                                    if (contentNode2.isSessionNode() && contentNode2.getEntityData() != null && (contentNode2.getEntityData() instanceof Session)) {
                                        if (((Session) contentNode2.getEntityData()).getExt() == null) {
                                            ((Session) contentNode2.getEntityData()).setExt(new HashMap());
                                        }
                                        ((Session) contentNode2.getEntityData()).getExt().put("account", JSON.toJSONString(account));
                                    } else if (contentNode2.isMessageNode() && contentNode2.getEntityData() != null && (contentNode2.getEntityData() instanceof Message)) {
                                        if (((Message) contentNode2.getEntityData()).getExt() == null) {
                                            ((Message) contentNode2.getEntityData()).setExt(new HashMap());
                                        }
                                        ((Message) contentNode2.getEntityData()).getExt().put("account", JSON.toJSONString(account));
                                    }
                                }
                            }
                            for (int size = arrayList2.size() - 1; size >= 0; size--) {
                                AccountQueryDTO accountQueryDTO = (AccountQueryDTO) arrayList2.get(size);
                                if (TextUtils.equals(AccountQueryDTO.getUniqueKey(accountQueryDTO.getUserId(), accountQueryDTO.getUserType()), AccountQueryDTO.getUniqueKey(account.getAccountId(), account.getAccountType())) && account.isValid()) {
                                    arrayList2.remove(size);
                                }
                            }
                        }
                    }
                }
                HashSet hashSet = new HashSet();
                for (AccountQueryDTO accountQueryDTO2 : arrayList2) {
                    String uniqueKey = AccountQueryDTO.getUniqueKey(accountQueryDTO2.getUserId(), accountQueryDTO2.getUserType());
                    if (!hashSet.contains(uniqueKey)) {
                        hashSet.add(uniqueKey);
                        getAccountTaskObserver.queryDTOs.add(accountQueryDTO2);
                    }
                }
                getAccountTaskObserver.contentNodeMap.putAll(map);
            }
            TaskObserver<List<ContentNode>> taskObserver = getAccountTaskObserver.observer;
            if (taskObserver != null) {
                taskObserver.onData(list, dataInfo);
            }
        }
    }

    public GetAccountTaskHandler(String str) {
        this(str, false);
    }

    @Override // com.taobao.message.msgboxtree.engine.TaskHandler
    public void execute(Task<TD> task, TaskObserver<List<ContentNode>> taskObserver, ExecuteContext executeContext, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "898314271")) {
            iSurgeon.surgeon$dispatch("898314271", new Object[]{this, task, taskObserver, executeContext, callContext});
        } else {
            executeContext.next(new GetAccountTaskObserver(taskObserver, this.identifier, this.isOfficial, CallContext.obtain(this.identifier)));
        }
    }

    public GetAccountTaskHandler(String str, boolean z) {
        this.identifier = str;
        this.isOfficial = z;
    }
}
