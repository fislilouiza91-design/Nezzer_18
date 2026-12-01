package com.taobao.message.msgboxtree.repository.impl;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.code.Code;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.msgboxtree.repository.SessionRepository;
import com.taobao.message.orm_common.model.SessionModel;
import com.taobao.message.ripple.DataSourceManager;
import com.taobao.message.ripple.datasource.SessionDatasource;
import com.taobao.message.ripple.datasource.dataobject.ChangedRecoder;
import com.taobao.message.ripple.datasource.dataobject.Session;
import com.taobao.message.ripple.db.dao.SessionDaoWrapper;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class SessionRepositoryImpl implements SessionRepository {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private String mIdentifier;

    public SessionRepositoryImpl(String str) {
        this.mIdentifier = str;
    }

    @Override // com.taobao.message.msgboxtree.repository.SessionRepository
    public boolean deleteTargetSessions(SessionModel sessionModel) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-238252377") ? ((Boolean) iSurgeon.surgeon$dispatch("-238252377", new Object[]{this, sessionModel})).booleanValue() : ((SessionDatasource) DataSourceManager.getInstance().get(SessionDatasource.class, this.mIdentifier)).deleteTargetSessions(sessionModel, null);
    }

    @Override // com.taobao.message.msgboxtree.repository.SessionRepository
    public Session get(Code code) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-393229892")) {
            return (Session) iSurgeon.surgeon$dispatch("-393229892", new Object[]{this, code});
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(code);
        List<Session> sessionsWithCodeList = ((SessionDatasource) DataSourceManager.getInstance().get(SessionDatasource.class, this.mIdentifier)).getSessionsWithCodeList(arrayList, null);
        if (sessionsWithCodeList == null || sessionsWithCodeList.size() <= 0) {
            return null;
        }
        return sessionsWithCodeList.get(0);
    }

    @Override // com.taobao.message.msgboxtree.repository.SessionRepository
    public List<Session> getList(List<Code> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1583572666") ? (List) iSurgeon.surgeon$dispatch("1583572666", new Object[]{this, list}) : ((SessionDatasource) DataSourceManager.getInstance().get(SessionDatasource.class, this.mIdentifier)).getSessionsWithCodeList(list, null);
    }

    @Override // com.taobao.message.msgboxtree.repository.SessionRepository
    public List<Session> getListByMergeTag(String str, int i, long j, boolean z, boolean z2, boolean z3) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1137003103") ? (List) iSurgeon.surgeon$dispatch("-1137003103", new Object[]{this, str, Integer.valueOf(i), Long.valueOf(j), Boolean.valueOf(z), Boolean.valueOf(z2), Boolean.valueOf(z3)}) : ((SessionDatasource) DataSourceManager.getInstance().get(SessionDatasource.class, this.mIdentifier)).getSessionsWithMergeTag(str, null, i, j, false, z2, z3);
    }

    @Override // com.taobao.message.msgboxtree.repository.SessionRepository
    public List<Session> getMergeAccountListByMergeTag(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "251691279") ? (List) iSurgeon.surgeon$dispatch("251691279", new Object[]{this, str}) : ((SessionDatasource) DataSourceManager.getInstance().get(SessionDatasource.class, this.mIdentifier)).getMergeAccountListWithMergeTag(str, null);
    }

    @Override // com.taobao.message.msgboxtree.repository.SessionRepository
    public List<Session> getNonReadListByMergeTag(String str, int i, long j, boolean z, boolean z2) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1864079462") ? (List) iSurgeon.surgeon$dispatch("1864079462", new Object[]{this, str, Integer.valueOf(i), Long.valueOf(j), Boolean.valueOf(z), Boolean.valueOf(z2)}) : ((SessionDatasource) DataSourceManager.getInstance().get(SessionDatasource.class, this.mIdentifier)).getNonReadSessionsWithMergeTag(str, null, i, j, z, z2);
    }

    @Override // com.taobao.message.msgboxtree.repository.SessionRepository
    public List<Session> getNonReadMergeAccountListByMergeTag(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-962834276") ? (List) iSurgeon.surgeon$dispatch("-962834276", new Object[]{this, str}) : ((SessionDatasource) DataSourceManager.getInstance().get(SessionDatasource.class, this.mIdentifier)).getNonReadMergeAccountListWithMergeTag(str, null);
    }

    @Override // com.taobao.message.msgboxtree.repository.SessionRepository
    public List<Session> getStaredListByMergeTag(String str, int i, long j, String str2, boolean z, boolean z2) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1234282464") ? (List) iSurgeon.surgeon$dispatch("-1234282464", new Object[]{this, str, Integer.valueOf(i), Long.valueOf(j), str2, Boolean.valueOf(z), Boolean.valueOf(z2)}) : ((SessionDatasource) DataSourceManager.getInstance().get(SessionDatasource.class, this.mIdentifier)).getStaredSessionsWithMergeTag(str, null, i, j, str2, z, z2);
    }

    @Override // com.taobao.message.msgboxtree.repository.SessionRepository
    public List<Session> getTagsListByMergeTag(String str, int i, long j, boolean z, boolean z2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2014844462")) {
            return (List) iSurgeon.surgeon$dispatch("-2014844462", new Object[]{this, str, Integer.valueOf(i), Long.valueOf(j), Boolean.valueOf(z), Boolean.valueOf(z2)});
        }
        List<Session> tagSessionsWithMergeTag = ((SessionDatasource) DataSourceManager.getInstance().get(SessionDatasource.class, this.mIdentifier)).getTagSessionsWithMergeTag(str, null, i, j);
        return (tagSessionsWithMergeTag == null || tagSessionsWithMergeTag.isEmpty()) ? ((SessionDatasource) DataSourceManager.getInstance().get(SessionDatasource.class, this.mIdentifier)).getSessionsWithSessionDataTag(str, null, i, j, SessionDaoWrapper.SESSION_TAG_STICKY, z, z2) : tagSessionsWithMergeTag;
    }

    @Override // com.taobao.message.msgboxtree.repository.SessionRepository
    public List<Session> getTopSessions(CallContext callContext, int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1860609945") ? (List) iSurgeon.surgeon$dispatch("1860609945", new Object[]{this, callContext, Integer.valueOf(i), Integer.valueOf(i2)}) : ((SessionDatasource) DataSourceManager.getInstance().get(SessionDatasource.class, this.mIdentifier)).getTopSessions(callContext, i, i2);
    }

    @Override // com.taobao.message.msgboxtree.repository.SessionRepository
    public List<Session> getWithChild(Code code) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1032944742") ? (List) iSurgeon.surgeon$dispatch("1032944742", new Object[]{this, code}) : ((SessionDatasource) DataSourceManager.getInstance().get(SessionDatasource.class, this.mIdentifier)).getSessionWithChild(code, null);
    }

    @Override // com.taobao.message.msgboxtree.repository.SessionRepository
    public List<Session> queryTargetSessionTypeList(SessionModel sessionModel, int i, long j, boolean z, List<String> list, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "119557432") ? (List) iSurgeon.surgeon$dispatch("119557432", new Object[]{this, sessionModel, Integer.valueOf(i), Long.valueOf(j), Boolean.valueOf(z), list, callContext}) : ((SessionDatasource) DataSourceManager.getInstance().get(SessionDatasource.class, this.mIdentifier)).queryTargetSessionTypeList(sessionModel, i, j, z, list, callContext);
    }

    @Override // com.taobao.message.msgboxtree.repository.SessionRepository
    public void save(List<Session> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "770697358")) {
            iSurgeon.surgeon$dispatch("770697358", new Object[]{this, list});
        } else {
            ((SessionDatasource) DataSourceManager.getInstance().get(SessionDatasource.class, this.mIdentifier)).addSessions(list, true, null);
        }
    }

    @Override // com.taobao.message.msgboxtree.repository.SessionRepository
    public void update(List<ChangedRecoder> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1793910654")) {
            iSurgeon.surgeon$dispatch("-1793910654", new Object[]{this, list});
        } else {
            ((SessionDatasource) DataSourceManager.getInstance().get(SessionDatasource.class, this.mIdentifier)).updateSessions(list, null);
        }
    }
}
