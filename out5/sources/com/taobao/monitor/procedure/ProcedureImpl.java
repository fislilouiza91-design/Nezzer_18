package com.taobao.monitor.procedure;

import android.text.TextUtils;
import aq0.a0;
import com.taobao.message.orm_common.constant.OfficialTabModelKey;
import com.taobao.monitor.ProcedureGlobal;
import com.taobao.monitor.logger.DataLoggerUtils;
import com.taobao.monitor.logger.Logger;
import com.taobao.monitor.procedure.model.Event;
import com.taobao.monitor.procedure.model.Stage;
import com.taobao.process.interaction.ipc.IpcMessageConstants;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class ProcedureImpl implements IProcedureGroup, IValueCallback {
    private static final Set<String> KEEP_TASK_FIELD;
    private static final String TAG = "ProcedureImpl";
    private static volatile long count = System.currentTimeMillis();
    private final boolean independent;
    private IProcedureLifeCycle lifeCycle;
    private final IProcedure parent;
    private final String session;
    private Status status = Status.INIT;
    private final List<IProcedure> subProcedures = new LinkedList();
    private final Map<String, Long> subTaskBeginCache;
    private String topic;
    private final Value value;

    public interface IProcedureLifeCycle {
        void begin(Value value);

        void end(Value value);

        void event(Value value, Event event);

        void stage(Value value, Stage stage);
    }

    public enum Status {
        INIT,
        RUNNING,
        STOPPED
    }

    static {
        HashSet hashSet = new HashSet();
        KEEP_TASK_FIELD = hashSet;
        hashSet.add(OfficialTabModelKey.NAME);
        hashSet.add("start");
        hashSet.add("end");
    }

    public ProcedureImpl(String str, IProcedure iProcedure, String str2, boolean z, boolean z2) {
        this.topic = str;
        this.parent = iProcedure;
        this.independent = z;
        Value value = new Value(str, z, z2);
        this.value = value;
        if (iProcedure != null) {
            value.addProperty("parentSession", iProcedure.topicSession());
        }
        if (TextUtils.isEmpty(str2)) {
            long j = count;
            count = 1 + j;
            this.session = String.valueOf(j);
        } else {
            this.session = str2;
        }
        value.addProperty("session", this.session);
        value.addSession(this.session);
        this.subTaskBeginCache = new HashMap();
    }

    @Override // com.taobao.monitor.procedure.IProcedure
    public IProcedure addBiz(String str, Map<String, Object> map) {
        if (str != null && isAlive()) {
            this.value.addBiz(str, map);
            Logger.i(TAG, this.parent, this.topic, str);
        }
        return this;
    }

    @Override // com.taobao.monitor.procedure.IProcedure
    public IProcedure addBizAbTest(String str, Map<String, Object> map) {
        if (str != null && isAlive()) {
            this.value.addBizAbTest(str, map);
            Logger.i(TAG, this.parent, this.topic, str);
        }
        return this;
    }

    @Override // com.taobao.monitor.procedure.IProcedure
    public IProcedure addBizStage(String str, Map<String, Object> map) {
        if (str != null && isAlive()) {
            this.value.addBizStage(str, map);
            Logger.i(TAG, this.parent, this.topic, str);
        }
        return this;
    }

    @Override // com.taobao.monitor.procedure.IProcedure
    public IProcedure addProperty(String str, Object obj) {
        if (isAlive()) {
            this.value.addProperty(str, obj);
        }
        return this;
    }

    @Override // com.taobao.monitor.procedure.IProcedure
    public IProcedure addPropertyIfAbsent(String str, Object obj) {
        if (isAlive() && !this.value.properties().containsKey(str)) {
            this.value.addProperty(str, obj);
        }
        return this;
    }

    @Override // com.taobao.monitor.procedure.IProcedure
    public IProcedure addStatistic(String str, Object obj) {
        if (isAlive()) {
            this.value.addStatistic(str, obj);
        }
        return this;
    }

    @Override // com.taobao.monitor.procedure.IProcedureGroup
    public void addSubProcedure(IProcedure iProcedure) {
        if (iProcedure == null || !isAlive()) {
            return;
        }
        synchronized (this.subProcedures) {
            this.subProcedures.add(iProcedure);
        }
    }

    @Override // com.taobao.monitor.procedure.IProcedure
    public IProcedure addSubTask(String str, long j, long j2) {
        onSubTaskBegin(str, j);
        onSubTaskSuccess(str, j2, null);
        return this;
    }

    @Override // com.taobao.monitor.procedure.IProcedure
    public IProcedure begin() {
        if (this.status == Status.INIT) {
            this.status = Status.RUNNING;
            IProcedure iProcedure = this.parent;
            if (iProcedure instanceof IProcedureGroup) {
                ((IProcedureGroup) iProcedure).addSubProcedure(this);
            }
            Logger.i(TAG, this.parent, this.topic, "begin()");
            IProcedureLifeCycle iProcedureLifeCycle = this.lifeCycle;
            if (iProcedureLifeCycle != null) {
                iProcedureLifeCycle.begin(this.value);
            }
        }
        return this;
    }

    @Override // com.taobao.monitor.procedure.IValueCallback
    public void callback(Value value) {
        if (isAlive()) {
            this.value.addSubValue(value);
        }
    }

    @Override // com.taobao.monitor.procedure.IProcedure
    public IProcedure end() {
        return end(false);
    }

    @Override // com.taobao.monitor.procedure.IProcedure
    public IProcedure event(String str, Map<String, Object> map) {
        if (str != null && isAlive()) {
            Event event = new Event(str, map);
            this.value.event(event);
            IProcedureLifeCycle iProcedureLifeCycle = this.lifeCycle;
            if (iProcedureLifeCycle != null) {
                iProcedureLifeCycle.event(this.value, event);
            }
            Logger.i(TAG, this.parent, this.topic, str);
        }
        return this;
    }

    public void finalize() throws Throwable {
        super.finalize();
        if (this.status == Status.RUNNING) {
            Logger.throwException(new RuntimeException("Please call end function first!"));
        }
    }

    @Override // com.taobao.monitor.procedure.IProcedure
    public boolean isAlive() {
        return Status.STOPPED != this.status;
    }

    @Override // com.taobao.monitor.procedure.IProcedure
    public IProcedure onSubTaskBegin(String str) {
        return this;
    }

    @Override // com.taobao.monitor.procedure.IProcedure
    public IProcedure onSubTaskFail(String str, String str2, Map<String, Object> map) {
        return this;
    }

    @Override // com.taobao.monitor.procedure.IProcedure
    public IProcedure onSubTaskSuccess(String str, Map<String, Object> map) {
        return this;
    }

    @Override // com.taobao.monitor.procedure.IProcedure
    public IProcedure parent() {
        return this.parent;
    }

    @Override // com.taobao.monitor.procedure.IProcedureGroup
    public void removeSubProcedure(IProcedure iProcedure) {
        if (iProcedure != null) {
            synchronized (this.subProcedures) {
                this.subProcedures.remove(iProcedure);
            }
        }
    }

    public ProcedureImpl setLifeCycle(IProcedureLifeCycle iProcedureLifeCycle) {
        this.lifeCycle = iProcedureLifeCycle;
        return this;
    }

    @Override // com.taobao.monitor.procedure.IProcedure
    public IProcedure stage(String str, long j) {
        if (str != null && isAlive()) {
            Stage stage = new Stage(str, j);
            this.value.stage(stage);
            IProcedureLifeCycle iProcedureLifeCycle = this.lifeCycle;
            if (iProcedureLifeCycle != null) {
                iProcedureLifeCycle.stage(this.value, stage);
            }
            Logger.i(TAG, this.parent, this.topic, stage);
        }
        return this;
    }

    @Override // com.taobao.monitor.procedure.IProcedure
    public IProcedure stageIfAbsent(String str, long j) {
        if (str != null && isAlive()) {
            Stage stage = new Stage(str, j);
            if (!this.value.stages().contains(stage)) {
                this.value.stage(stage);
                IProcedureLifeCycle iProcedureLifeCycle = this.lifeCycle;
                if (iProcedureLifeCycle != null) {
                    iProcedureLifeCycle.stage(this.value, stage);
                }
                Logger.i(TAG, this.parent, this.topic, stage);
            }
        }
        return this;
    }

    public String toString() {
        return this.topic;
    }

    @Override // com.taobao.monitor.procedure.IProcedure
    public String topic() {
        return this.topic;
    }

    @Override // com.taobao.monitor.procedure.IProcedure
    public String topicSession() {
        return this.session;
    }

    public Value value() {
        return this.value;
    }

    public Value value4Parent() {
        return this.value.summary();
    }

    @Override // com.taobao.monitor.procedure.IProcedure
    public IProcedure end(boolean z) {
        if (this.status != Status.RUNNING) {
            return this;
        }
        synchronized (this.subProcedures) {
            try {
                for (IProcedure iProcedure : this.subProcedures) {
                    if (iProcedure instanceof ProcedureProxy) {
                        IProcedure iProcedureBase = ((ProcedureProxy) iProcedure).base();
                        if (iProcedureBase instanceof ProcedureImpl) {
                            ProcedureImpl procedureImpl = (ProcedureImpl) iProcedureBase;
                            if (procedureImpl.isAlive()) {
                                this.value.addSubValue(procedureImpl.value4Parent());
                            }
                            if (!procedureImpl.independent || z) {
                                iProcedureBase.end(z);
                            }
                        } else {
                            iProcedureBase.end(z);
                        }
                    } else {
                        iProcedure.end(z);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (this.parent instanceof IProcedureGroup) {
            ProcedureGlobal.instance().handler().post(new Runnable() { // from class: com.taobao.monitor.procedure.ProcedureImpl.1
                @Override // java.lang.Runnable
                public void run() {
                    ((IProcedureGroup) ProcedureImpl.this.parent).removeSubProcedure(ProcedureImpl.this);
                }
            });
        }
        IProcedure iProcedure2 = this.parent;
        if (iProcedure2 instanceof IValueCallback) {
            ((IValueCallback) iProcedure2).callback(value4Parent());
        }
        IProcedureLifeCycle iProcedureLifeCycle = this.lifeCycle;
        if (iProcedureLifeCycle != null) {
            iProcedureLifeCycle.end(this.value);
        }
        this.status = Status.STOPPED;
        Logger.i(TAG, this.parent, this.topic, "end()");
        return this;
    }

    @Override // com.taobao.monitor.procedure.IProcedure
    public IProcedure onSubTaskBegin(String str, long j) {
        if (!TextUtils.isEmpty(str)) {
            this.subTaskBeginCache.put(str, Long.valueOf(j));
        }
        Logger.d(TAG, OfficialTabModelKey.NAME, str, IpcMessageConstants.EXTRA_START_TIME, Long.valueOf(j));
        return this;
    }

    @Override // com.taobao.monitor.procedure.IProcedure
    public IProcedure onSubTaskFail(String str, long j, String str2, Map<String, Object> map) {
        if (map == null) {
            map = new HashMap<>();
        }
        if (TextUtils.isEmpty(str2)) {
            str2 = "UNKNOWN";
        }
        map.put("errorType", str2);
        onSubTaskSuccess(str, j, map);
        return this;
    }

    @Override // com.taobao.monitor.procedure.IProcedure
    public IProcedure onSubTaskSuccess(String str, long j, Map<String, Object> map) {
        Long l;
        Object obj;
        if (!TextUtils.isEmpty(str) && (l = this.subTaskBeginCache.get(str)) != null && this.subProcedures != null && isAlive()) {
            HashMap map2 = new HashMap();
            map2.put(OfficialTabModelKey.NAME, str);
            map2.put("start", l);
            map2.put("end", Long.valueOf(j));
            if (map != null) {
                for (Map.Entry<String, Object> entry : map.entrySet()) {
                    if (!KEEP_TASK_FIELD.contains(entry.getKey())) {
                        map2.put(entry.getKey(), entry.getValue());
                    } else if (Logger.isDebug()) {
                        throw new RuntimeException(a0.b(new StringBuilder("The "), entry.getKey(), " field cannot be added to the Apm subTask."));
                    }
                }
                obj = map.get("tag");
            } else {
                obj = null;
            }
            float fNextFloat = new Random(System.currentTimeMillis()).nextFloat();
            Object obj2 = this.value.properties().get("pageName");
            boolean z = fNextFloat < ProcedureGlobal.instance().getSubTaskSample(obj2 != null ? obj2.toString() : null);
            if ("pageLoad".equals(obj) || z) {
                this.value.addSubTask(map2);
            }
            this.subTaskBeginCache.remove(str);
            DataLoggerUtils.log(TAG, "session", this.session, "subTaskName", str, IpcMessageConstants.EXTRA_START_TIME, l, "endTime", Long.valueOf(j), "properties", map);
        }
        return this;
    }
}
