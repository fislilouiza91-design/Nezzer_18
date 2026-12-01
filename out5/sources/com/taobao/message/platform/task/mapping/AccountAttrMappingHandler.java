package com.taobao.message.platform.task.mapping;

import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.inter.service.listener.DataInfo;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.kit.util.Env;
import com.taobao.message.kit.util.ValueUtil;
import com.taobao.message.msgboxtree.engine.ExecuteContext;
import com.taobao.message.msgboxtree.engine.SafeTaskObserver;
import com.taobao.message.msgboxtree.engine.Task;
import com.taobao.message.msgboxtree.engine.TaskHandler;
import com.taobao.message.msgboxtree.engine.TaskObserver;
import com.taobao.message.msgboxtree.tree.ContentNode;
import com.taobao.message.profile.datasource.dataobject.Account;
import com.taobao.message.ripple.constant.SessionViewMappingKey;
import com.taobao.message.ripple.datasource.dataobject.Message;
import com.taobao.message.ripple.datasource.dataobject.Session;
import com.taobao.message.ripple.utils.ExceptionHelper;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class AccountAttrMappingHandler<TD> implements TaskHandler<TD, List<ContentNode>> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // com.taobao.message.msgboxtree.engine.TaskHandler
    public void execute(Task<TD> task, TaskObserver<List<ContentNode>> taskObserver, ExecuteContext executeContext, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-25282221")) {
            iSurgeon.surgeon$dispatch("-25282221", new Object[]{this, task, taskObserver, executeContext, callContext});
        } else {
            executeContext.next(new SafeTaskObserver<List<ContentNode>>(taskObserver) { // from class: com.taobao.message.platform.task.mapping.AccountAttrMappingHandler.1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @Override // com.taobao.message.msgboxtree.engine.SafeTaskObserver, com.taobao.message.msgboxtree.engine.TaskObserver
                public void onCompleted() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "634103449")) {
                        iSurgeon2.surgeon$dispatch("634103449", new Object[]{this});
                    } else {
                        super.onCompleted();
                    }
                }

                @Override // com.taobao.message.msgboxtree.engine.SafeTaskObserver, com.taobao.message.msgboxtree.engine.TaskObserver
                public void onError(String str, String str2, Object obj) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "1715509292")) {
                        iSurgeon2.surgeon$dispatch("1715509292", new Object[]{this, str, str2, obj});
                    } else {
                        super.onError(str, str2, obj);
                    }
                }

                @Override // com.taobao.message.msgboxtree.engine.SafeTaskObserver, com.taobao.message.msgboxtree.engine.TaskObserver
                public void onData(List<ContentNode> list, DataInfo dataInfo) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-559973033")) {
                        iSurgeon2.surgeon$dispatch("-559973033", new Object[]{this, list, dataInfo});
                        return;
                    }
                    if (list != null && !list.isEmpty()) {
                        for (ContentNode contentNode : list) {
                            if (contentNode.isSessionNode() && contentNode.getEntityData() != null) {
                                Session session = (Session) contentNode.getEntityData();
                                if (session.getType() == 103 || session.getType() == 101) {
                                    if (session.getExt() != null && session.getSessionData() != null) {
                                        String str = session.getExt().get("account");
                                        if (TextUtils.isEmpty(str)) {
                                            continue;
                                        } else {
                                            try {
                                                Account account = (Account) JSON.parseObject(str, Account.class);
                                                if (!TextUtils.isEmpty(account.getData())) {
                                                    JSONObject object = JSON.parseObject(account.getData());
                                                    Map<String, String> sessionData = session.getSessionData();
                                                    String string = object.getString("nickName");
                                                    if (!TextUtils.isEmpty(string) && TextUtils.isEmpty(sessionData.get(SessionViewMappingKey.VIEW_ATTR_TITLE))) {
                                                        sessionData.put(SessionViewMappingKey.VIEW_ATTR_TITLE, string);
                                                    }
                                                    String string2 = object.getString("headUrl");
                                                    if (!TextUtils.isEmpty(string2)) {
                                                        sessionData.put("headUrl", string2);
                                                    }
                                                }
                                            } catch (Exception e) {
                                                if (Env.isDebug()) {
                                                    throw ExceptionHelper.wrapOrThrow(e);
                                                }
                                            }
                                        }
                                    }
                                }
                            } else if (contentNode.isMessageNode() && contentNode.getEntityData() != null && (contentNode.getEntityData() instanceof Message)) {
                                Map<String, String> ext = ((Message) contentNode.getEntityData()).getExt();
                                String string3 = ValueUtil.getString(ext, "account");
                                if (TextUtils.isEmpty(string3)) {
                                    continue;
                                } else {
                                    try {
                                        Account account2 = (Account) JSON.parseObject(string3, Account.class);
                                        if (!TextUtils.isEmpty(account2.getData())) {
                                            JSONObject object2 = JSON.parseObject(account2.getData());
                                            String string4 = object2.getString("headUrl");
                                            if (!TextUtils.isEmpty(string4)) {
                                                ext.put("avatarUrl", string4);
                                            }
                                            String string5 = object2.getString("nickName");
                                            if (!TextUtils.isEmpty(string5) && TextUtils.isEmpty(ext.get("accountName"))) {
                                                ext.put("accountName", string5);
                                            }
                                        }
                                    } catch (Exception e2) {
                                        if (Env.isDebug()) {
                                            throw ExceptionHelper.wrapOrThrow(e2);
                                        }
                                    }
                                }
                            }
                        }
                    }
                    super.onData(list, dataInfo);
                }
            });
        }
    }
}
