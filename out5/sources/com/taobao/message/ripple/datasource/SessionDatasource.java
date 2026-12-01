package com.taobao.message.ripple.datasource;

import com.taobao.message.common.code.Code;
import com.taobao.message.common.inter.service.event.EventChannelSupport;
import com.taobao.message.common.inter.service.listener.GetResultListener;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.orm_common.model.SessionModel;
import com.taobao.message.ripple.datasource.dataobject.ChangedRecoder;
import com.taobao.message.ripple.datasource.dataobject.DBDataResult;
import com.taobao.message.ripple.datasource.dataobject.Session;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface SessionDatasource extends EventChannelSupport {
    DBDataResult<List<Session>> addSessions(List<Session> list, boolean z, CallContext callContext);

    void addSessions(List<Session> list, boolean z, GetResultListener<List<Session>, Object> getResultListener, CallContext callContext);

    boolean deleteTargetSessions(SessionModel sessionModel, CallContext callContext);

    List<Session> getMergeAccountListWithMergeTag(String str, CallContext callContext);

    List<Session> getNonReadMergeAccountListWithMergeTag(String str, CallContext callContext);

    List<Session> getNonReadSessionsWithMergeTag(String str, CallContext callContext, int i, long j, boolean z, boolean z2);

    List<Session> getSessionWithChild(Code code, CallContext callContext);

    List<Session> getSessions(CallContext callContext);

    void getSessions(GetResultListener<List<Session>, Object> getResultListener, CallContext callContext);

    void getSessionsUnreadCount(boolean z, GetResultListener<Integer, Object> getResultListener, CallContext callContext);

    List<Session> getSessionsWithCodeList(List<Code> list, CallContext callContext);

    void getSessionsWithCodeList(List<Code> list, GetResultListener<List<Session>, Object> getResultListener, CallContext callContext);

    List<Session> getSessionsWithMergeTag(String str, CallContext callContext, int i, long j, boolean z, boolean z2, boolean z3);

    List<Session> getSessionsWithSessionDataTag(String str, CallContext callContext, int i, long j, String str2, boolean z, boolean z2);

    List<Session> getSessionsWithTargetAccountInfo(int i, String str, int i2, CallContext callContext);

    List<Session> getStaredSessionsWithMergeTag(String str, CallContext callContext, int i, long j, String str2, boolean z, boolean z2);

    List<Session> getTagSessionsWithMergeTag(String str, CallContext callContext, int i, long j);

    List<Session> getTopSessions(CallContext callContext, int i, int i2);

    void openSession(int i, String str, int i2, GetResultListener<Session, Object> getResultListener, CallContext callContext);

    void openSession(int i, String str, int i2, String str2, GetResultListener<Session, Object> getResultListener, CallContext callContext);

    List<Session> queryTargetSessionTypeList(SessionModel sessionModel, int i, long j, boolean z, List<String> list, CallContext callContext);

    void refreshSessions(CallContext callContext);

    boolean updateLocalData(CallContext callContext);

    void updateSessions(List<ChangedRecoder> list, GetResultListener getResultListener, CallContext callContext);

    boolean updateSessions(List<ChangedRecoder> list, CallContext callContext);
}
