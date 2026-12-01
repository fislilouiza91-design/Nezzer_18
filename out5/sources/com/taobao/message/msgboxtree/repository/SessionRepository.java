package com.taobao.message.msgboxtree.repository;

import com.taobao.message.common.code.Code;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.orm_common.model.SessionModel;
import com.taobao.message.ripple.datasource.dataobject.ChangedRecoder;
import com.taobao.message.ripple.datasource.dataobject.Session;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface SessionRepository {
    boolean deleteTargetSessions(SessionModel sessionModel);

    Session get(Code code);

    List<Session> getList(List<Code> list);

    List<Session> getListByMergeTag(String str, int i, long j, boolean z, boolean z2, boolean z3);

    List<Session> getMergeAccountListByMergeTag(String str);

    List<Session> getNonReadListByMergeTag(String str, int i, long j, boolean z, boolean z2);

    List<Session> getNonReadMergeAccountListByMergeTag(String str);

    List<Session> getStaredListByMergeTag(String str, int i, long j, String str2, boolean z, boolean z2);

    List<Session> getTagsListByMergeTag(String str, int i, long j, boolean z, boolean z2);

    List<Session> getTopSessions(CallContext callContext, int i, int i2);

    List<Session> getWithChild(Code code);

    List<Session> queryTargetSessionTypeList(SessionModel sessionModel, int i, long j, boolean z, List<String> list, CallContext callContext);

    void save(List<Session> list);

    void update(List<ChangedRecoder> list);
}
