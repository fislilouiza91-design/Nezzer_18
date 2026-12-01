package com.taobao.message.ripple.db;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.framework.base.a;
import com.taobao.message.common.code.MessageCodeConverter;
import com.taobao.message.common.code.SessionCodeConverter;
import com.taobao.message.kit.sessionid.SessionIdDiagnostics;
import com.taobao.message.kit.sessionid.SessionIdSwitch;
import com.taobao.message.msgboxtree.tree.NodeImpl;
import com.taobao.message.ripple.datasource.dataobject.ChangedRecoder;
import com.taobao.message.ripple.datasource.dataobject.Message;
import com.taobao.message.ripple.datasource.dataobject.OfficialTab;
import com.taobao.message.ripple.datasource.dataobject.Session;
import com.taobao.message.sync.sdk.SessionIdSyncDataFilter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class SessionIdWriteAccess {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private static final ReentrantReadWriteLock LOCK = new ReentrantReadWriteLock();
    private static final ConcurrentHashMap<String, Boolean> WRITE_RECORDED = new ConcurrentHashMap<>();

    public static final class Permit {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        private static final Permit ORIGINAL = new Permit(true, false);
        public final boolean allowed;
        private final boolean locked;

        public void close() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "27066063")) {
                iSurgeon.surgeon$dispatch("27066063", new Object[]{this});
            } else if (this.locked) {
                SessionIdWriteAccess.LOCK.readLock().unlock();
            }
        }

        private Permit(boolean z) {
            this(z, z);
        }

        private Permit(boolean z, boolean z2) {
            this.allowed = z;
            this.locked = z2;
        }
    }

    private SessionIdWriteAccess() {
    }

    public static Permit acquire(String str, Iterable<String> iterable) {
        boolean z = true;
        boolean z2 = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2028441476")) {
            return (Permit) iSurgeon.surgeon$dispatch("2028441476", new Object[]{str, iterable});
        }
        if (!SessionIdSwitch.isEnabled()) {
            return Permit.ORIGINAL;
        }
        if (!LOCK.readLock().tryLock()) {
            SessionIdDiagnostics.record("local_write_discard", "RESET_IN_PROGRESS");
            return new Permit(z2);
        }
        try {
            if (SessionIdSyncDataFilter.allowsWrite(str, iterable)) {
                SessionIdDiagnostics.detail("db_write_admission", "ACCEPTED", "写入准入通过，后续仍需观察保存结果", new Object[0]);
                return new Permit(z);
            }
        } catch (Exception e) {
            SessionIdDiagnostics.exception("local_write_admission", e, true);
        }
        LOCK.readLock().unlock();
        SessionIdDiagnostics.detail("db_write_admission", "DISCARDED", "写入准入拒绝，未执行保存，将尝试登记补拉", new Object[0]);
        SessionIdSyncDataFilter.requestCatchupAfterDiscard();
        return new Permit(z2);
    }

    public static void beginReset() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1772795136")) {
            iSurgeon.surgeon$dispatch("-1772795136", new Object[0]);
        } else {
            LOCK.writeLock().lock();
            WRITE_RECORDED.clear();
        }
    }

    public static void endReset() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1045221006")) {
            iSurgeon.surgeon$dispatch("-1045221006", new Object[0]);
        } else {
            LOCK.writeLock().unlock();
        }
    }

    public static Permit messageChanges(String str, List<ChangedRecoder> list) {
        boolean z = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-620897280")) {
            return (Permit) iSurgeon.surgeon$dispatch("-620897280", new Object[]{str, list});
        }
        if (!SessionIdSwitch.isEnabled()) {
            return Permit.ORIGINAL;
        }
        if (!SessionIdSyncDataFilter.isManaged()) {
            return acquire(str, null);
        }
        try {
            ArrayList arrayList = new ArrayList();
            if (list != null) {
                for (ChangedRecoder changedRecoder : list) {
                    String messageId = MessageCodeConverter.getMessageId(changedRecoder.getEntryCode());
                    String clientId = MessageCodeConverter.getClientId(changedRecoder.getEntryCode());
                    if (messageId == null || messageId.length() == 0) {
                        if (clientId != null) {
                            if (clientId.length() == 0) {
                            }
                        }
                        SessionIdDiagnostics.record("message_change", "MISSING_BUSINESS_ID");
                        return new Permit(z);
                    }
                    if (changedRecoder.getChangedMap() != null && changedRecoder.getChangedMap().containsKey("sessionId")) {
                        Object obj = changedRecoder.getChangedMap().get("sessionId");
                        arrayList.add(obj instanceof String ? (String) obj : null);
                    }
                }
            }
            return acquire(str, arrayList);
        } catch (Exception e) {
            SessionIdDiagnostics.exception("message_change_ids", e, true);
            return new Permit(z);
        }
    }

    public static Permit messages(String str, List<Message> list) {
        boolean z = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2136280016")) {
            return (Permit) iSurgeon.surgeon$dispatch("2136280016", new Object[]{str, list});
        }
        if (!SessionIdSwitch.isEnabled()) {
            return Permit.ORIGINAL;
        }
        if (!SessionIdSyncDataFilter.isManaged()) {
            return acquire(str, null);
        }
        try {
            ArrayList arrayList = new ArrayList();
            if (list != null) {
                Iterator<Message> it = list.iterator();
                while (it.hasNext()) {
                    Message next = it.next();
                    arrayList.add(next == null ? null : SessionCodeConverter.getSessionId(next.getSessionCode()));
                }
            }
            return acquire(str, arrayList);
        } catch (Exception e) {
            SessionIdDiagnostics.exception("message_write_ids", e, true);
            return new Permit(z);
        }
    }

    public static Permit nodes(String str, List<NodeImpl> list) {
        boolean z = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-380028553")) {
            return (Permit) iSurgeon.surgeon$dispatch("-380028553", new Object[]{str, list});
        }
        if (!SessionIdSwitch.isEnabled()) {
            return Permit.ORIGINAL;
        }
        if (!SessionIdSyncDataFilter.isManaged()) {
            return acquire(str, null);
        }
        try {
            ArrayList arrayList = new ArrayList();
            if (list != null) {
                Iterator<NodeImpl> it = list.iterator();
                while (it.hasNext()) {
                    Object entityData = it.next().getEntityData();
                    if (entityData instanceof Session) {
                        arrayList.add(SessionCodeConverter.getSessionId(((Session) entityData).getSessionCode()));
                    } else if (entityData instanceof Message) {
                        arrayList.add(SessionCodeConverter.getSessionId(((Message) entityData).getSessionCode()));
                    }
                }
            }
            return acquire(str, arrayList);
        } catch (Exception e) {
            SessionIdDiagnostics.exception("node_write_ids", e, true);
            return new Permit(z);
        }
    }

    public static void result(String str, String str2, int i, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "577846190")) {
            iSurgeon.surgeon$dispatch("577846190", new Object[]{str, str2, Integer.valueOf(i), Boolean.valueOf(z)});
        } else {
            try {
                SessionIdDiagnostics.detail("db_write_result", z ? "SUCCESS" : "ERROR", "本次数据源保存返回结果；rows 是提交条数，不是逐条 SQL 影响行数", new Object[]{"table", str2, "rows", Integer.valueOf(i), "datasetMode", SessionIdSwitch.isEnabled() ? SessionIdSyncDataFilter.modeFor(str) : "PLAIN"});
            } catch (Throwable unused) {
            }
        }
    }

    public static void saved(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1800780783")) {
            iSurgeon.surgeon$dispatch("-1800780783", new Object[]{str, str2});
            return;
        }
        try {
            SessionIdDiagnostics.detail("db_write", "SUCCESS", "数据源保存返回成功，不代表整个初始化所有任务均落库", new Object[]{"table", str2, "datasetMode", SessionIdSwitch.isEnabled() ? SessionIdSyncDataFilter.modeFor(str) : "PLAIN"});
        } catch (Throwable unused) {
        }
        if (SessionIdSwitch.isEnabled() && SessionIdSyncDataFilter.isManaged()) {
            String strA = a.a(str, ":", str2);
            ConcurrentHashMap<String, Boolean> concurrentHashMap = WRITE_RECORDED;
            if (concurrentHashMap.putIfAbsent(strA, Boolean.TRUE) != null) {
                return;
            }
            try {
                if (new SessionIdStore(str).recordWrite(str2)) {
                    return;
                }
                concurrentHashMap.remove(strA);
            } catch (Exception e) {
                WRITE_RECORDED.remove(strA);
                SessionIdDiagnostics.exception("write_fact", e, false);
            }
        }
    }

    public static Permit sessionChanges(String str, List<ChangedRecoder> list) {
        boolean z = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-337113391")) {
            return (Permit) iSurgeon.surgeon$dispatch("-337113391", new Object[]{str, list});
        }
        if (!SessionIdSwitch.isEnabled()) {
            return Permit.ORIGINAL;
        }
        if (!SessionIdSyncDataFilter.isManaged()) {
            return acquire(str, null);
        }
        try {
            ArrayList arrayList = new ArrayList();
            if (list != null) {
                Iterator<ChangedRecoder> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(SessionCodeConverter.getSessionId(it.next().getEntryCode()));
                }
            }
            return acquire(str, arrayList);
        } catch (Exception e) {
            SessionIdDiagnostics.exception("session_change_ids", e, true);
            return new Permit(z);
        }
    }

    public static Permit sessions(String str, List<Session> list) {
        boolean z = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-850530463")) {
            return (Permit) iSurgeon.surgeon$dispatch("-850530463", new Object[]{str, list});
        }
        if (!SessionIdSwitch.isEnabled()) {
            return Permit.ORIGINAL;
        }
        if (!SessionIdSyncDataFilter.isManaged()) {
            return acquire(str, null);
        }
        try {
            ArrayList arrayList = new ArrayList();
            if (list != null) {
                Iterator<Session> it = list.iterator();
                while (it.hasNext()) {
                    Session next = it.next();
                    arrayList.add(next == null ? null : SessionCodeConverter.getSessionId(next.getSessionCode()));
                }
            }
            return acquire(str, arrayList);
        } catch (Exception e) {
            SessionIdDiagnostics.exception("session_write_ids", e, true);
            return new Permit(z);
        }
    }

    public static Permit tabs(String str, List<OfficialTab> list) {
        boolean z = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2061403646")) {
            return (Permit) iSurgeon.surgeon$dispatch("-2061403646", new Object[]{str, list});
        }
        if (!SessionIdSwitch.isEnabled()) {
            return Permit.ORIGINAL;
        }
        if (!SessionIdSyncDataFilter.isManaged()) {
            return acquire(str, null);
        }
        try {
            ArrayList arrayList = new ArrayList();
            if (list != null) {
                for (OfficialTab officialTab : list) {
                    arrayList.add(SessionCodeConverter.getSessionId(officialTab.getSessionCode()));
                    if (officialTab.getParentSessionCode() != null) {
                        arrayList.add(SessionCodeConverter.getSessionId(officialTab.getParentSessionCode()));
                    }
                }
            }
            return acquire(str, arrayList);
        } catch (Exception e) {
            SessionIdDiagnostics.exception("tab_write_ids", e, true);
            return new Permit(z);
        }
    }
}
