package com.taobao.message.ripple.datasource.impl;

import android.text.TextUtils;
import android.util.LruCache;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.code.Code;
import com.taobao.message.common.code.SessionCodeConverter;
import com.taobao.message.common.inter.service.event.Event;
import com.taobao.message.common.inter.service.event.EventListener;
import com.taobao.message.common.inter.service.listener.GetResultListener;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.common.inter.service.model.NonReadNumber;
import com.taobao.message.kit.core.BaseMsgRunnable;
import com.taobao.message.kit.core.Coordinator;
import com.taobao.message.kit.sessionid.SessionIdDiagnostics;
import com.taobao.message.kit.sessionid.SessionIdSwitch;
import com.taobao.message.kit.util.Env;
import com.taobao.message.kit.util.MessageLog;
import com.taobao.message.kit.util.TimeStamp;
import com.taobao.message.kit.util.ValueUtil;
import com.taobao.message.orm_common.model.SessionModel;
import com.taobao.message.ripple.constant.SessionViewMappingKey;
import com.taobao.message.ripple.datasource.SessionDatasource;
import com.taobao.message.ripple.datasource.dataobject.ChangedRecoder;
import com.taobao.message.ripple.datasource.dataobject.DBDataResult;
import com.taobao.message.ripple.datasource.dataobject.Session;
import com.taobao.message.ripple.db.SessionIdWriteAccess;
import com.taobao.message.ripple.db.dao.SessionDaoWrapper;
import com.taobao.message.ripple.utils.SessionUtils;
import com.taobao.message.sync.sdk.SessionIdSyncDataFilter;
import com.taobao.tao.messagekit.base.network.MtopConnection;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class SessionDatasourceImpl implements SessionDatasource {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final int LIMIT = 3500;
    private static final String TAG = "SessionDatasourceImpl";
    private String mIdentifier;
    private SessionDaoWrapper sessionDaoWrapper;
    private List<EventListener> sessionEventListenerList = new ArrayList();
    private ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
    private LruCache<Code, Session> cache = new LruCache<>(LIMIT);
    private AtomicBoolean initUnReadCache = new AtomicBoolean(false);
    private Map<String, NonReadNumber> unReadCache = new HashMap();
    private volatile int unreadCount = 0;
    private volatile int officialUnreadCount = 0;
    private volatile int remindCount = 0;
    private volatile int officialRemindCount = 0;

    public SessionDatasourceImpl(String str) {
        this.mIdentifier = str;
        this.sessionDaoWrapper = new SessionDaoWrapper(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initSessionUnreadCache() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1745900155")) {
            iSurgeon.surgeon$dispatch("-1745900155", new Object[]{this});
            return;
        }
        try {
            this.reentrantReadWriteLock.readLock().lock();
            SessionModel sessionModel = new SessionModel();
            List<SessionModel> listQuery = Env.isSeller() ? this.sessionDaoWrapper.query(sessionModel, -2, -1L, false, null, true, CallContext.obtain(this.mIdentifier)) : this.sessionDaoWrapper.querySessionUnreadNumber(sessionModel, -2, -1L, false, null, CallContext.obtain(this.mIdentifier));
            if (listQuery != null && !listQuery.isEmpty()) {
                for (SessionModel sessionModel2 : listQuery) {
                    updateUnReadCache(sessionModel2, sessionModel2.getLocalData(), sessionModel2.getSessionData());
                }
            }
            SessionIdDiagnostics.detail("unread_cache_init", "COMPLETE", "首次从本地会话表初始化未读缓存", new Object[]{"rows", Integer.valueOf(listQuery == null ? 0 : listQuery.size()), "unreadCount", Integer.valueOf(this.unreadCount), "officialUnreadCount", Integer.valueOf(this.officialUnreadCount), "remindCount", Integer.valueOf(this.remindCount), "officialRemindCount", Integer.valueOf(this.officialRemindCount)});
        } catch (Exception e) {
            SessionIdDiagnostics.exception("unread_cache_init", e, false);
            MessageLog.e(TAG, "initSessionUnreadCache error: " + e.getMessage());
        } finally {
            this.reentrantReadWriteLock.readLock().unlock();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void logUnreadResult(String str, boolean z, int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1420410402")) {
            iSurgeon.surgeon$dispatch("1420410402", new Object[]{this, str, Boolean.valueOf(z), Integer.valueOf(i), Integer.valueOf(i2)});
            return;
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        Integer numValueOf = Integer.valueOf(i);
        Integer numValueOf2 = Integer.valueOf(i2);
        Integer numValueOf3 = Integer.valueOf(this.officialUnreadCount);
        Integer numValueOf4 = Integer.valueOf(this.officialRemindCount);
        if (i <= 0) {
            i = -i2;
        }
        SessionIdDiagnostics.detail("unread_count_result", "SUCCESS", "本地会话汇总返回；正数为数字，负数为红点，非网络查询", new Object[]{"source", str, "includeOfficial", boolValueOf, "unreadCount", numValueOf, "remindCount", numValueOf2, "officialUnreadCount", numValueOf3, "officialRemindCount", numValueOf4, MtopConnection.KEY_RESULT, Integer.valueOf(i)});
    }

    private void updateUnReadCache(SessionModel sessionModel, Map<String, String> map, Map<String, String> map2) {
        int integer;
        int showType;
        int nonReadNum;
        int i = 2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "655372464")) {
            iSurgeon.surgeon$dispatch("655372464", new Object[]{this, sessionModel, map, map2});
            return;
        }
        String sessionId = sessionModel == null ? null : sessionModel.getSessionId();
        if (sessionId != null) {
            if (map == null || !map.containsKey("nonReadNumber")) {
                integer = map2 != null ? ValueUtil.getInteger(map2, "nonReadNumber") : 0;
            } else {
                integer = ValueUtil.getInteger(map, "nonReadNumber");
            }
            NonReadNumber nonReadNumber = this.unReadCache.get(sessionId);
            if (nonReadNumber != null) {
                nonReadNum = nonReadNumber.getNonReadNum();
                showType = nonReadNumber.getShowType();
            } else {
                showType = 0;
                nonReadNum = 0;
            }
            int integer2 = ValueUtil.getInteger(map2, SessionViewMappingKey.VIEW_ATTR_SHOW_TYPE_KEY);
            if (sessionModel.getType() != 1000) {
                i = 0;
            } else if (sessionModel.getMergedAccount() != 1) {
                i = 1;
            }
            if (integer > 0) {
                this.unReadCache.put(sessionId, new NonReadNumber(integer2, i, integer));
            } else {
                this.unReadCache.remove(sessionId);
            }
            if (showType == integer2) {
                int i2 = integer - nonReadNum;
                if (integer2 == 0) {
                    if (i == 1) {
                        this.officialUnreadCount += i2;
                        return;
                    } else {
                        this.unreadCount += i2;
                        return;
                    }
                }
                if (i == 1) {
                    this.officialRemindCount += i2;
                    return;
                } else {
                    this.remindCount += i2;
                    return;
                }
            }
            if (showType == 0) {
                if (i == 1) {
                    this.officialUnreadCount -= nonReadNum;
                    this.officialRemindCount += integer;
                    return;
                } else {
                    this.unreadCount -= nonReadNum;
                    this.remindCount += integer;
                    return;
                }
            }
            if (i == 1) {
                this.officialRemindCount -= nonReadNum;
                this.officialUnreadCount += integer;
            } else {
                this.remindCount -= nonReadNum;
                this.unreadCount += integer;
            }
        }
    }

    public void addEventListener(EventListener eventListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1101953767")) {
            iSurgeon.surgeon$dispatch("-1101953767", new Object[]{this, eventListener});
        } else {
            synchronized (this) {
                this.sessionEventListenerList.add(eventListener);
            }
        }
    }

    @Override // com.taobao.message.ripple.datasource.SessionDatasource
    public void addSessions(final List<Session> list, final boolean z, final GetResultListener<List<Session>, Object> getResultListener, final CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1145883050")) {
            iSurgeon.surgeon$dispatch("-1145883050", new Object[]{this, list, Boolean.valueOf(z), getResultListener, callContext});
        } else {
            Coordinator.doBackGroundTask(new BaseMsgRunnable() { // from class: com.taobao.message.ripple.datasource.impl.SessionDatasourceImpl.5
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                public void execute() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "751820052")) {
                        iSurgeon2.surgeon$dispatch("751820052", new Object[]{this});
                        return;
                    }
                    DBDataResult<List<Session>> dBDataResultAddSessions = SessionDatasourceImpl.this.addSessions(list, z, callContext);
                    if (dBDataResultAddSessions == null || !dBDataResultAddSessions.success) {
                        GetResultListener getResultListener2 = getResultListener;
                        if (getResultListener2 != null) {
                            getResultListener2.onError("-1", "批量新增会话失败", callContext);
                            return;
                        }
                        return;
                    }
                    GetResultListener getResultListener3 = getResultListener;
                    if (getResultListener3 != null) {
                        getResultListener3.onSuccess(list, callContext);
                    }
                }
            });
        }
    }

    @Override // com.taobao.message.ripple.datasource.SessionDatasource
    public boolean deleteTargetSessions(SessionModel sessionModel, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "641482357")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("641482357", new Object[]{this, sessionModel, callContext})).booleanValue();
        }
        try {
            this.reentrantReadWriteLock.readLock().lock();
            List<Session> listListParseSessionModelToSessionDo = SessionUtils.listParseSessionModelToSessionDo(this.sessionDaoWrapper.delete(sessionModel, callContext));
            if (listListParseSessionModelToSessionDo == null || listListParseSessionModelToSessionDo.isEmpty()) {
                this.reentrantReadWriteLock.readLock().unlock();
                return false;
            }
            Iterator<Session> it = listListParseSessionModelToSessionDo.iterator();
            while (it.hasNext()) {
                this.cache.remove(it.next().getSessionCode());
            }
            this.reentrantReadWriteLock.readLock().unlock();
            return true;
        } catch (Throwable th) {
            this.reentrantReadWriteLock.readLock().unlock();
            throw th;
        }
    }

    @Override // com.taobao.message.ripple.datasource.SessionDatasource
    public List<Session> getMergeAccountListWithMergeTag(String str, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1569028276")) {
            return (List) iSurgeon.surgeon$dispatch("-1569028276", new Object[]{this, str, callContext});
        }
        SessionModel sessionModel = new SessionModel();
        sessionModel.setMergeTag(str);
        sessionModel.setMergedAccount(1);
        try {
            this.reentrantReadWriteLock.readLock().lock();
            List<Session> listListParseSessionModelToSessionDo = SessionUtils.listParseSessionModelToSessionDo(this.sessionDaoWrapper.query(sessionModel, -1, -1L, false, null, true, callContext));
            if (listListParseSessionModelToSessionDo != null && !listListParseSessionModelToSessionDo.isEmpty()) {
                for (Session session : listListParseSessionModelToSessionDo) {
                    this.cache.put(session.getSessionCode(), session);
                }
            }
            return listListParseSessionModelToSessionDo;
        } finally {
            this.reentrantReadWriteLock.readLock().unlock();
        }
    }

    @Override // com.taobao.message.ripple.datasource.SessionDatasource
    public List<Session> getNonReadMergeAccountListWithMergeTag(String str, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "633734863")) {
            return (List) iSurgeon.surgeon$dispatch("633734863", new Object[]{this, str, callContext});
        }
        try {
            this.reentrantReadWriteLock.readLock().lock();
            List<Session> listListParseSessionModelToSessionDo = SessionUtils.listParseSessionModelToSessionDo(this.sessionDaoWrapper.queryNonReadMergeAccount(str, callContext));
            if (listListParseSessionModelToSessionDo != null && !listListParseSessionModelToSessionDo.isEmpty()) {
                for (Session session : listListParseSessionModelToSessionDo) {
                    this.cache.put(session.getSessionCode(), session);
                }
            }
            return listListParseSessionModelToSessionDo;
        } finally {
            this.reentrantReadWriteLock.readLock().unlock();
        }
    }

    @Override // com.taobao.message.ripple.datasource.SessionDatasource
    public List<Session> getNonReadSessionsWithMergeTag(String str, CallContext callContext, int i, long j, boolean z, boolean z2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "214822276")) {
            return (List) iSurgeon.surgeon$dispatch("214822276", new Object[]{this, str, callContext, Integer.valueOf(i), Long.valueOf(j), Boolean.valueOf(z), Boolean.valueOf(z2)});
        }
        int i2 = i == -1 ? -2 : i;
        try {
            this.reentrantReadWriteLock.readLock().lock();
            List<Session> listListParseSessionModelToSessionDo = SessionUtils.listParseSessionModelToSessionDo(this.sessionDaoWrapper.queryNonRead(str, i2, j, z, z2, callContext));
            if (listListParseSessionModelToSessionDo != null && !listListParseSessionModelToSessionDo.isEmpty()) {
                for (Session session : listListParseSessionModelToSessionDo) {
                    this.cache.put(session.getSessionCode(), session);
                }
            }
            return listListParseSessionModelToSessionDo;
        } finally {
            this.reentrantReadWriteLock.readLock().unlock();
        }
    }

    @Override // com.taobao.message.ripple.datasource.SessionDatasource
    public List<Session> getSessionWithChild(Code code, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1693132684")) {
            return (List) iSurgeon.surgeon$dispatch("-1693132684", new Object[]{this, code, callContext});
        }
        if (code == null) {
            return null;
        }
        try {
            this.reentrantReadWriteLock.readLock().lock();
            String sessionId = SessionCodeConverter.getSessionId(code);
            if (TextUtils.isEmpty(sessionId)) {
                return null;
            }
            List<Session> listListParseSessionModelToSessionDo = SessionUtils.listParseSessionModelToSessionDo(this.sessionDaoWrapper.querySessionWithChild(sessionId, callContext));
            if (listListParseSessionModelToSessionDo != null && !listListParseSessionModelToSessionDo.isEmpty()) {
                for (Session session : listListParseSessionModelToSessionDo) {
                    this.cache.put(session.getSessionCode(), session);
                }
            }
            return listListParseSessionModelToSessionDo;
        } finally {
            this.reentrantReadWriteLock.readLock().unlock();
        }
    }

    @Override // com.taobao.message.ripple.datasource.SessionDatasource
    public void getSessions(final GetResultListener<List<Session>, Object> getResultListener, final CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1358035718")) {
            iSurgeon.surgeon$dispatch("-1358035718", new Object[]{this, getResultListener, callContext});
        } else {
            Coordinator.doBackGroundTask(new BaseMsgRunnable() { // from class: com.taobao.message.ripple.datasource.impl.SessionDatasourceImpl.3
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                public void execute() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "1338626066")) {
                        iSurgeon2.surgeon$dispatch("1338626066", new Object[]{this});
                        return;
                    }
                    try {
                        SessionDatasourceImpl.this.reentrantReadWriteLock.readLock().lock();
                        List<Session> listListParseSessionModelToSessionDo = SessionUtils.listParseSessionModelToSessionDo(SessionDatasourceImpl.this.sessionDaoWrapper.query(new SessionModel(), -2, -1L, false, null, true, callContext));
                        if (listListParseSessionModelToSessionDo != null && !listListParseSessionModelToSessionDo.isEmpty()) {
                            for (Session session : listListParseSessionModelToSessionDo) {
                                SessionDatasourceImpl.this.cache.put(session.getSessionCode(), session);
                            }
                        }
                        SessionDatasourceImpl.this.reentrantReadWriteLock.readLock().unlock();
                        if (getResultListener != null) {
                            if (listListParseSessionModelToSessionDo == null || listListParseSessionModelToSessionDo.size() <= 0) {
                                getResultListener.onError("-1", "批量获取全部会话失败", (Object) null);
                            } else {
                                getResultListener.onSuccess(listListParseSessionModelToSessionDo, (Object) null);
                            }
                        }
                    } catch (Throwable th) {
                        SessionDatasourceImpl.this.reentrantReadWriteLock.readLock().unlock();
                        throw th;
                    }
                }
            });
        }
    }

    @Override // com.taobao.message.ripple.datasource.SessionDatasource
    public void getSessionsUnreadCount(final boolean z, final GetResultListener<Integer, Object> getResultListener, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1568698032")) {
            iSurgeon.surgeon$dispatch("1568698032", new Object[]{this, Boolean.valueOf(z), getResultListener, callContext});
            return;
        }
        if (!this.initUnReadCache.getAndSet(true)) {
            Coordinator.doBackGroundTask(new BaseMsgRunnable() { // from class: com.taobao.message.ripple.datasource.impl.SessionDatasourceImpl.1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                public void execute() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "1925432080")) {
                        iSurgeon2.surgeon$dispatch("1925432080", new Object[]{this});
                        return;
                    }
                    SessionDatasourceImpl.this.initSessionUnreadCache();
                    if (getResultListener != null) {
                        int i = z ? SessionDatasourceImpl.this.officialUnreadCount + SessionDatasourceImpl.this.unreadCount : SessionDatasourceImpl.this.unreadCount;
                        int i2 = z ? SessionDatasourceImpl.this.officialRemindCount + SessionDatasourceImpl.this.remindCount : SessionDatasourceImpl.this.remindCount;
                        SessionDatasourceImpl.this.logUnreadResult("INITIAL_SCAN", z, i, i2);
                        getResultListener.onSuccess(Integer.valueOf(i > 0 ? i : -i2), (Object) null);
                        StringBuilder sb = new StringBuilder("SessionDataSource: unreadCount: ");
                        if (i <= 0) {
                            i = -i2;
                        }
                        sb.append(i);
                        MessageLog.d(SessionDatasourceImpl.TAG, sb.toString());
                    }
                }
            });
            return;
        }
        if (getResultListener != null) {
            int i = this.unreadCount;
            if (z) {
                i += this.officialUnreadCount;
            }
            int i2 = this.remindCount;
            if (z) {
                i2 += this.officialRemindCount;
            }
            logUnreadResult("CACHE", z, i, i2);
            getResultListener.onSuccess(Integer.valueOf(i > 0 ? i : -i2), (Object) null);
            StringBuilder sb = new StringBuilder("SessionDataSource: unreadCount: ");
            if (i <= 0) {
                i = -i2;
            }
            sb.append(i);
            MessageLog.d(TAG, sb.toString());
        }
    }

    @Override // com.taobao.message.ripple.datasource.SessionDatasource
    public void getSessionsWithCodeList(final List<Code> list, final GetResultListener<List<Session>, Object> getResultListener, final CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2128620326")) {
            iSurgeon.surgeon$dispatch("-2128620326", new Object[]{this, list, getResultListener, callContext});
        } else {
            Coordinator.doBackGroundTask(new BaseMsgRunnable() { // from class: com.taobao.message.ripple.datasource.impl.SessionDatasourceImpl.4
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                public void execute() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "1045223059")) {
                        iSurgeon2.surgeon$dispatch("1045223059", new Object[]{this});
                        return;
                    }
                    List<Session> sessionsWithCodeList = SessionDatasourceImpl.this.getSessionsWithCodeList(list, callContext);
                    if (getResultListener != null) {
                        if (sessionsWithCodeList == null || sessionsWithCodeList.size() <= 0) {
                            getResultListener.onError("-1", "批量获取会话失败", callContext);
                        } else {
                            getResultListener.onSuccess(sessionsWithCodeList, callContext);
                        }
                    }
                }
            });
        }
    }

    @Override // com.taobao.message.ripple.datasource.SessionDatasource
    public List<Session> getSessionsWithMergeTag(String str, CallContext callContext, int i, long j, boolean z, boolean z2, boolean z3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1874820615")) {
            return (List) iSurgeon.surgeon$dispatch("-1874820615", new Object[]{this, str, callContext, Integer.valueOf(i), Long.valueOf(j), Boolean.valueOf(z), Boolean.valueOf(z2), Boolean.valueOf(z3)});
        }
        SessionModel sessionModel = new SessionModel();
        sessionModel.setMergeTag(str);
        if (z3) {
            sessionModel.setMergedAccount(-1);
        } else {
            sessionModel.setMergedAccount(0);
        }
        int i2 = i == -1 ? -2 : i;
        try {
            this.reentrantReadWriteLock.readLock().lock();
            List<Session> listListParseSessionModelToSessionDo = SessionUtils.listParseSessionModelToSessionDo(this.sessionDaoWrapper.query(sessionModel, i2, j, z, null, z2, callContext));
            if (i2 != -2 && listListParseSessionModelToSessionDo != null && !listListParseSessionModelToSessionDo.isEmpty()) {
                for (Session session : listListParseSessionModelToSessionDo) {
                    this.cache.put(session.getSessionCode(), session);
                }
            }
            return listListParseSessionModelToSessionDo;
        } finally {
            this.reentrantReadWriteLock.readLock().unlock();
        }
    }

    @Override // com.taobao.message.ripple.datasource.SessionDatasource
    public List<Session> getSessionsWithSessionDataTag(String str, CallContext callContext, int i, long j, String str2, boolean z, boolean z2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1225427681")) {
            return (List) iSurgeon.surgeon$dispatch("-1225427681", new Object[]{this, str, callContext, Integer.valueOf(i), Long.valueOf(j), str2, Boolean.valueOf(z), Boolean.valueOf(z2)});
        }
        if (TextUtils.isEmpty(str2)) {
            return null;
        }
        int i2 = i == -1 ? -2 : i;
        try {
            this.reentrantReadWriteLock.readLock().lock();
            List<Session> listListParseSessionModelToSessionDo = SessionUtils.listParseSessionModelToSessionDo(this.sessionDaoWrapper.queryStaredSession(str, i2, j, callContext, str2, z, z2));
            if (listListParseSessionModelToSessionDo != null && !listListParseSessionModelToSessionDo.isEmpty()) {
                for (Session session : listListParseSessionModelToSessionDo) {
                    this.cache.put(session.getSessionCode(), session);
                }
            }
            return listListParseSessionModelToSessionDo;
        } finally {
            this.reentrantReadWriteLock.readLock().unlock();
        }
    }

    @Override // com.taobao.message.ripple.datasource.SessionDatasource
    public List<Session> getSessionsWithTargetAccountInfo(int i, String str, int i2, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1874190446")) {
            return (List) iSurgeon.surgeon$dispatch("-1874190446", new Object[]{this, Integer.valueOf(i), str, Integer.valueOf(i2), callContext});
        }
        if (str == null) {
            return null;
        }
        try {
            this.reentrantReadWriteLock.readLock().lock();
            SessionModel sessionModel = new SessionModel();
            sessionModel.setTargetAccountType(i);
            sessionModel.setTargetAccountId(str);
            sessionModel.setType(i2);
            return SessionUtils.listParseSessionModelToSessionDo(this.sessionDaoWrapper.query(sessionModel, -1, -1L, false, null, true, callContext));
        } finally {
            this.reentrantReadWriteLock.readLock().unlock();
        }
    }

    @Override // com.taobao.message.ripple.datasource.SessionDatasource
    public List<Session> getStaredSessionsWithMergeTag(String str, CallContext callContext, int i, long j, String str2, boolean z, boolean z2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2121670586")) {
            return (List) iSurgeon.surgeon$dispatch("-2121670586", new Object[]{this, str, callContext, Integer.valueOf(i), Long.valueOf(j), str2, Boolean.valueOf(z), Boolean.valueOf(z2)});
        }
        int i2 = i == -1 ? -2 : i;
        try {
            this.reentrantReadWriteLock.readLock().lock();
            List<Session> listListParseSessionModelToSessionDo = SessionUtils.listParseSessionModelToSessionDo(this.sessionDaoWrapper.queryStaredSession(str, i2, j, callContext, str2, z, z2));
            if (listListParseSessionModelToSessionDo != null && !listListParseSessionModelToSessionDo.isEmpty()) {
                for (Session session : listListParseSessionModelToSessionDo) {
                    this.cache.put(session.getSessionCode(), session);
                }
            }
            return listListParseSessionModelToSessionDo;
        } finally {
            this.reentrantReadWriteLock.readLock().unlock();
        }
    }

    @Override // com.taobao.message.ripple.datasource.SessionDatasource
    public List<Session> getTagSessionsWithMergeTag(String str, CallContext callContext, int i, long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "541804429")) {
            return (List) iSurgeon.surgeon$dispatch("541804429", new Object[]{this, str, callContext, Integer.valueOf(i), Long.valueOf(j)});
        }
        int i2 = i == -1 ? -2 : i;
        try {
            this.reentrantReadWriteLock.readLock().lock();
            List<Session> listListParseSessionModelToSessionDo = SessionUtils.listParseSessionModelToSessionDo(this.sessionDaoWrapper.queryTagsSession(str, i2, j, callContext, SessionDaoWrapper.SESSION_TAG_STICKY));
            if (listListParseSessionModelToSessionDo != null && !listListParseSessionModelToSessionDo.isEmpty()) {
                for (Session session : listListParseSessionModelToSessionDo) {
                    this.cache.put(session.getSessionCode(), session);
                }
            }
            return listListParseSessionModelToSessionDo;
        } finally {
            this.reentrantReadWriteLock.readLock().unlock();
        }
    }

    @Override // com.taobao.message.ripple.datasource.SessionDatasource
    public List<Session> getTopSessions(CallContext callContext, int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-412052207")) {
            return (List) iSurgeon.surgeon$dispatch("-412052207", new Object[]{this, callContext, Integer.valueOf(i), Integer.valueOf(i2)});
        }
        SessionModel sessionModel = new SessionModel();
        sessionModel.setType(i);
        return SessionUtils.listParseSessionModelToSessionDo(this.sessionDaoWrapper.query(sessionModel, i2, -1L, false, null, true, callContext));
    }

    @Override // com.taobao.message.ripple.datasource.SessionDatasource
    public void openSession(int i, String str, int i2, GetResultListener<Session, Object> getResultListener, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1282223555")) {
            iSurgeon.surgeon$dispatch("-1282223555", new Object[]{this, Integer.valueOf(i), str, Integer.valueOf(i2), getResultListener, callContext});
        } else {
            new OpenSessionAction(this).action(i, str, i2, getResultListener, callContext);
        }
    }

    public void postEvent(Event event) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "281344660")) {
            iSurgeon.surgeon$dispatch("281344660", new Object[]{this, event});
            return;
        }
        synchronized (this) {
            try {
                Iterator<EventListener> it = this.sessionEventListenerList.iterator();
                while (it.hasNext()) {
                    it.next().onEvent(event);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.taobao.message.ripple.datasource.SessionDatasource
    public List<Session> queryTargetSessionTypeList(SessionModel sessionModel, int i, long j, boolean z, List<String> list, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1927184576")) {
            return (List) iSurgeon.surgeon$dispatch("1927184576", new Object[]{this, sessionModel, Integer.valueOf(i), Long.valueOf(j), Boolean.valueOf(z), list, callContext});
        }
        try {
            this.reentrantReadWriteLock.readLock().lock();
            return SessionUtils.listParseSessionModelToSessionDo(this.sessionDaoWrapper.queryTargetTypeSessionList(sessionModel, i, j, z, list, callContext));
        } finally {
            this.reentrantReadWriteLock.readLock().unlock();
        }
    }

    @Override // com.taobao.message.ripple.datasource.SessionDatasource
    public void refreshSessions(CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1865376748")) {
            iSurgeon.surgeon$dispatch("1865376748", new Object[]{this, callContext});
        }
    }

    public void removeEventListener(EventListener eventListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1651052144")) {
            iSurgeon.surgeon$dispatch("1651052144", new Object[]{this, eventListener});
        } else {
            synchronized (this) {
                this.sessionEventListenerList.add(eventListener);
            }
        }
    }

    @Override // com.taobao.message.ripple.datasource.SessionDatasource
    public boolean updateLocalData(CallContext callContext) {
        Collection<Session> collectionValues;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1632295748")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1632295748", new Object[]{this, callContext})).booleanValue();
        }
        try {
            this.reentrantReadWriteLock.writeLock().lock();
            Map<Code, Session> mapSnapshot = this.cache.snapshot();
            if (mapSnapshot != null && (collectionValues = mapSnapshot.values()) != null && collectionValues.size() > 0) {
                Iterator it = new ArrayList(collectionValues).iterator();
                while (it.hasNext()) {
                    ((Session) it.next()).setLocalData(null);
                }
            }
            this.cache = new LruCache<>(LIMIT);
            boolean zUpdateLocalData = this.sessionDaoWrapper.updateLocalData(callContext);
            initSessionUnreadCache();
            return zUpdateLocalData;
        } finally {
            this.reentrantReadWriteLock.writeLock().unlock();
        }
    }

    @Override // com.taobao.message.ripple.datasource.SessionDatasource
    public void updateSessions(final List<ChangedRecoder> list, final GetResultListener getResultListener, final CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1958938238")) {
            iSurgeon.surgeon$dispatch("-1958938238", new Object[]{this, list, getResultListener, callContext});
        } else {
            Coordinator.doBackGroundTask(new BaseMsgRunnable() { // from class: com.taobao.message.ripple.datasource.impl.SessionDatasourceImpl.2
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                public void execute() {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "1632029073")) {
                        iSurgeon2.surgeon$dispatch("1632029073", new Object[]{this});
                        return;
                    }
                    if (SessionDatasourceImpl.this.updateSessions(list, callContext)) {
                        GetResultListener getResultListener2 = getResultListener;
                        if (getResultListener2 != null) {
                            getResultListener2.onSuccess(Boolean.TRUE, callContext);
                            return;
                        }
                        return;
                    }
                    GetResultListener getResultListener3 = getResultListener;
                    if (getResultListener3 != null) {
                        getResultListener3.onError("-1", "批量更新会话失败", callContext);
                    }
                }
            });
        }
    }

    @Override // com.taobao.message.ripple.datasource.SessionDatasource
    public DBDataResult<List<Session>> addSessions(List<Session> list, boolean z, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1246990723")) {
            return (DBDataResult) iSurgeon.surgeon$dispatch("-1246990723", new Object[]{this, list, Boolean.valueOf(z), callContext});
        }
        SessionIdWriteAccess.Permit permitSessions = SessionIdWriteAccess.sessions(this.mIdentifier, list);
        if (!permitSessions.allowed) {
            return new DBDataResult<>(false);
        }
        try {
            this.reentrantReadWriteLock.writeLock().lock();
            if (list != null && list.size() > 0) {
                for (Session session : list) {
                    if (session.getSessionCode() != null) {
                        this.cache.remove(session.getSessionCode());
                    }
                }
            }
            List<SessionModel> listReplaceSessions = this.sessionDaoWrapper.replaceSessions(list, z, callContext);
            SessionIdWriteAccess.result(this.mIdentifier, "session", list == null ? 0 : list.size(), listReplaceSessions != null && (list == null || listReplaceSessions.size() == list.size()));
            if (SessionIdSwitch.isEnabled() && SessionIdSyncDataFilter.isManaged() && (listReplaceSessions == null || (list != null && listReplaceSessions.size() != list.size()))) {
                DBDataResult<List<Session>> dBDataResult = new DBDataResult<>(false);
                this.reentrantReadWriteLock.writeLock().unlock();
                permitSessions.close();
                return dBDataResult;
            }
            if (listReplaceSessions != null && !listReplaceSessions.isEmpty()) {
                SessionIdWriteAccess.saved(this.mIdentifier, "session");
                for (SessionModel sessionModel : listReplaceSessions) {
                    updateUnReadCache(sessionModel, sessionModel.getLocalData(), sessionModel.getSessionData());
                }
                SessionIdDiagnostics.detail("unread_cache_update", "COMPLETE", "会话保存后未读缓存已更新，后续依靠会话事件通知业务重查", new Object[]{"rows", Integer.valueOf(listReplaceSessions.size()), "unreadCount", Integer.valueOf(this.unreadCount), "remindCount", Integer.valueOf(this.remindCount), "officialUnreadCount", Integer.valueOf(this.officialUnreadCount), "officialRemindCount", Integer.valueOf(this.officialRemindCount), "cacheInitialized", Boolean.valueOf(this.initUnReadCache.get())});
                List<Session> listListParseSessionModelToSessionDo = SessionUtils.listParseSessionModelToSessionDo(listReplaceSessions);
                if (listListParseSessionModelToSessionDo != null && !listListParseSessionModelToSessionDo.isEmpty()) {
                    for (Session session2 : listListParseSessionModelToSessionDo) {
                        this.cache.put(session2.getSessionCode(), session2);
                    }
                }
            }
            DBDataResult<List<Session>> dBDataResult2 = new DBDataResult<>(SessionUtils.listParseSessionModelToSessionDo(listReplaceSessions));
            this.reentrantReadWriteLock.writeLock().unlock();
            permitSessions.close();
            return dBDataResult2;
        } catch (Throwable th) {
            this.reentrantReadWriteLock.writeLock().unlock();
            permitSessions.close();
            throw th;
        }
    }

    @Override // com.taobao.message.ripple.datasource.SessionDatasource
    public List<Session> getSessions(CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "494373056")) {
            return (List) iSurgeon.surgeon$dispatch("494373056", new Object[]{this, callContext});
        }
        try {
            this.reentrantReadWriteLock.readLock().lock();
            List<Session> listListParseSessionModelToSessionDo = SessionUtils.listParseSessionModelToSessionDo(this.sessionDaoWrapper.query(new SessionModel(), -2, -1L, false, null, true, callContext));
            if (listListParseSessionModelToSessionDo != null && !listListParseSessionModelToSessionDo.isEmpty()) {
                for (Session session : listListParseSessionModelToSessionDo) {
                    this.cache.put(session.getSessionCode(), session);
                }
            }
            return listListParseSessionModelToSessionDo;
        } finally {
            this.reentrantReadWriteLock.readLock().unlock();
        }
    }

    @Override // com.taobao.message.ripple.datasource.SessionDatasource
    public List<Session> getSessionsWithCodeList(List<Code> list, CallContext callContext) {
        List<Session> listListParseSessionModelToSessionDo;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "891292896")) {
            return (List) iSurgeon.surgeon$dispatch("891292896", new Object[]{this, list, callContext});
        }
        if (list == null || list.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        SessionModel sessionModel = new SessionModel();
        try {
            this.reentrantReadWriteLock.readLock().lock();
            for (Code code : list) {
                Session session = this.cache.get(code);
                if (session != null) {
                    arrayList.add(session);
                } else {
                    arrayList2.add(SessionCodeConverter.getSessionId(code));
                }
            }
            if (arrayList2.size() != 0 && (listListParseSessionModelToSessionDo = SessionUtils.listParseSessionModelToSessionDo(this.sessionDaoWrapper.query(sessionModel, -1, -1L, false, arrayList2, true, callContext))) != null && !listListParseSessionModelToSessionDo.isEmpty()) {
                for (Session session2 : listListParseSessionModelToSessionDo) {
                    arrayList.add(session2);
                    this.cache.put(session2.getSessionCode(), session2);
                }
            }
            return arrayList;
        } finally {
            this.reentrantReadWriteLock.readLock().unlock();
        }
    }

    @Override // com.taobao.message.ripple.datasource.SessionDatasource
    public void openSession(int i, String str, int i2, String str2, GetResultListener<Session, Object> getResultListener, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2011915187")) {
            iSurgeon.surgeon$dispatch("2011915187", new Object[]{this, Integer.valueOf(i), str, Integer.valueOf(i2), str2, getResultListener, callContext});
        } else {
            new OpenSessionAction(this).action(i, str, i2, str2, getResultListener, callContext);
        }
    }

    @Override // com.taobao.message.ripple.datasource.SessionDatasource
    public boolean updateSessions(List<ChangedRecoder> list, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1450704691")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1450704691", new Object[]{this, list, callContext})).booleanValue();
        }
        ArrayList arrayList = new ArrayList();
        Iterator<ChangedRecoder> it = list.iterator();
        while (it.hasNext()) {
            ChangedRecoder next = it.next();
            String sessionId = next == null ? null : SessionCodeConverter.getSessionId(next.getEntryCode());
            if (next != null && !TextUtils.isEmpty(sessionId)) {
                HashMap map = new HashMap();
                map.put("sessionId", next.getEntryCode());
                map.put("serverTime", Long.valueOf(next.getChangedTime()));
                map.put("modifyTime", Long.valueOf(TimeStamp.getCurrentTimeStamp()));
                map.putAll(next.getChangedMap());
                SessionModel sessionModel = new SessionModel();
                sessionModel.setSessionId(sessionId);
                sessionModel.setStoreSenseableMap(map);
                arrayList.add(sessionModel);
            }
        }
        SessionIdWriteAccess.Permit permitSessionChanges = SessionIdWriteAccess.sessionChanges(this.mIdentifier, list);
        if (!permitSessionChanges.allowed) {
            return false;
        }
        try {
            this.reentrantReadWriteLock.writeLock().lock();
            if (list.size() > 0) {
                for (ChangedRecoder changedRecoder : list) {
                    if (changedRecoder.getEntryCode() != null) {
                        this.cache.remove(changedRecoder.getEntryCode());
                    }
                }
            }
            List<SessionModel> listUpdate = this.sessionDaoWrapper.update(arrayList, callContext);
            if (listUpdate != null && !listUpdate.isEmpty()) {
                for (SessionModel sessionModel2 : listUpdate) {
                    updateUnReadCache(sessionModel2, sessionModel2.getLocalData(), sessionModel2.getSessionData());
                }
                List<Session> listListParseSessionModelToSessionDo = SessionUtils.listParseSessionModelToSessionDo(listUpdate);
                if (listListParseSessionModelToSessionDo != null && !listListParseSessionModelToSessionDo.isEmpty()) {
                    for (Session session : listListParseSessionModelToSessionDo) {
                        this.cache.put(session.getSessionCode(), session);
                    }
                }
            }
            return listUpdate != null;
        } finally {
            this.reentrantReadWriteLock.writeLock().unlock();
            permitSessionChanges.close();
        }
    }
}
