package com.taobao.monitor.procedure;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.recyclerview.widget.c;
import com.taobao.message.orm_common.constant.OfficialTabModelKey;
import com.taobao.monitor.ProcedureGlobal;
import com.taobao.monitor.common.BundleMap;
import com.taobao.monitor.common.ProcedureConstants;
import com.taobao.monitor.logger.DataLoggerUtils;
import com.taobao.tao.log.statistics.TLogEventConst;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class ProcedureProxy implements IProcedureGroup, IValueCallback {
    public static final int ADD_BIZ = 4;
    public static final int ADD_BIZ_AB_TEST = 5;
    public static final int ADD_BIZ_STAGE = 6;
    public static final int BEGIN = 0;
    public static final int END = 10;
    private static final int END_FORCE = 11;
    public static final int EVENT = 1;
    public static final int STAGE = 2;
    private static final int STAGE_IF_ABSENT = 12;
    private static final String TAG = "ProcedureProxy";
    private final ProcedureImpl base;
    private Handler handler;

    public static class ProcedureHandler extends Handler {
        public ProcedureHandler(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            try {
                int i = message.what;
                if (i == 0) {
                    ((ProcedureImpl) message.obj).begin();
                    return;
                }
                if (i == 1) {
                    ProcedureImpl procedureImpl = (ProcedureImpl) message.obj;
                    Bundle data = message.getData();
                    procedureImpl.event(data.getString(OfficialTabModelKey.NAME), ((BundleMap) data.getSerializable("events")).getData());
                    return;
                }
                if (i == 2) {
                    ProcedureImpl procedureImpl2 = (ProcedureImpl) message.obj;
                    Bundle data2 = message.getData();
                    procedureImpl2.stage(data2.getString(OfficialTabModelKey.NAME), data2.getLong("timestamp"));
                    return;
                }
                if (i == 4) {
                    ProcedureImpl procedureImpl3 = (ProcedureImpl) message.obj;
                    Bundle data3 = message.getData();
                    procedureImpl3.addBiz(data3.getString("bizID"), ((BundleMap) data3.getSerializable("properties")).getData());
                    return;
                }
                if (i == 5) {
                    ProcedureImpl procedureImpl4 = (ProcedureImpl) message.obj;
                    Bundle data4 = message.getData();
                    procedureImpl4.addBizAbTest(data4.getString("bizID"), ((BundleMap) data4.getSerializable("abTest")).getData());
                } else {
                    if (i == 6) {
                        ProcedureImpl procedureImpl5 = (ProcedureImpl) message.obj;
                        Bundle data5 = message.getData();
                        procedureImpl5.addBizStage(data5.getString("bizID"), ((BundleMap) data5.getSerializable(TLogEventConst.PARAM_UPLOAD_STAGE)).getData());
                        return;
                    }
                    switch (i) {
                        case 10:
                            ((ProcedureImpl) message.obj).end();
                            break;
                        case 11:
                            ((ProcedureImpl) message.obj).end(message.getData().getBoolean("force"));
                            break;
                        case 12:
                            ProcedureImpl procedureImpl6 = (ProcedureImpl) message.obj;
                            Bundle data6 = message.getData();
                            procedureImpl6.stageIfAbsent(data6.getString(OfficialTabModelKey.NAME), data6.getLong("timestamp"));
                            break;
                    }
                }
            } catch (Exception e) {
                DataLoggerUtils.log(ProcedureProxy.TAG, e);
            }
        }
    }

    public ProcedureProxy(ProcedureImpl procedureImpl) {
        if (procedureImpl == null) {
            throw new IllegalArgumentException();
        }
        try {
            this.handler = new ProcedureHandler(ProcedureGlobal.instance().handlerThread().getLooper());
        } catch (Throwable unused) {
        }
        this.base = procedureImpl;
    }

    private void async(Runnable runnable) {
        ProcedureGlobal.instance().handler().post(runnable);
    }

    private Map<String, Object> shallowCopy(Map<String, Object> map) {
        if (!ProcedureConstants.needCopyParamMap) {
            return map;
        }
        if (map == null) {
            return null;
        }
        try {
            return new HashMap(map);
        } catch (Exception unused) {
            return new HashMap();
        }
    }

    @Override // com.taobao.monitor.procedure.IProcedure
    public IProcedure addBiz(String str, Map<String, Object> map) {
        if (this.handler == null) {
            return this;
        }
        Map<String, Object> mapShallowCopy = shallowCopy(map);
        Message messageObtain = Message.obtain();
        messageObtain.what = 4;
        messageObtain.obj = this.base;
        Bundle bundleA = c.a("bizID", str);
        bundleA.putSerializable("properties", new BundleMap(mapShallowCopy));
        messageObtain.setData(bundleA);
        this.handler.sendMessage(messageObtain);
        return this;
    }

    @Override // com.taobao.monitor.procedure.IProcedure
    public IProcedure addBizAbTest(String str, Map<String, Object> map) {
        if (this.handler == null) {
            return this;
        }
        Map<String, Object> mapShallowCopy = shallowCopy(map);
        Message messageObtain = Message.obtain();
        messageObtain.what = 5;
        messageObtain.obj = this.base;
        Bundle bundleA = c.a("bizID", str);
        bundleA.putSerializable("abTest", new BundleMap(mapShallowCopy));
        messageObtain.setData(bundleA);
        this.handler.sendMessage(messageObtain);
        return this;
    }

    @Override // com.taobao.monitor.procedure.IProcedure
    public IProcedure addBizStage(String str, Map<String, Object> map) {
        if (this.handler == null) {
            return this;
        }
        Map<String, Object> mapShallowCopy = shallowCopy(map);
        Message messageObtain = Message.obtain();
        messageObtain.what = 6;
        messageObtain.obj = this.base;
        Bundle bundleA = c.a("bizID", str);
        bundleA.putSerializable(TLogEventConst.PARAM_UPLOAD_STAGE, new BundleMap(mapShallowCopy));
        messageObtain.setData(bundleA);
        this.handler.sendMessage(messageObtain);
        return this;
    }

    @Override // com.taobao.monitor.procedure.IProcedure
    public IProcedure addProperty(final String str, final Object obj) {
        async(new Runnable() { // from class: com.taobao.monitor.procedure.ProcedureProxy.1
            @Override // java.lang.Runnable
            public void run() {
                ProcedureProxy.this.base.addProperty(str, obj);
            }
        });
        return this;
    }

    @Override // com.taobao.monitor.procedure.IProcedure
    public IProcedure addPropertyIfAbsent(final String str, final Object obj) {
        async(new Runnable() { // from class: com.taobao.monitor.procedure.ProcedureProxy.2
            @Override // java.lang.Runnable
            public void run() {
                ProcedureProxy.this.base.addPropertyIfAbsent(str, obj);
            }
        });
        return this;
    }

    @Override // com.taobao.monitor.procedure.IProcedure
    public IProcedure addStatistic(final String str, final Object obj) {
        async(new Runnable() { // from class: com.taobao.monitor.procedure.ProcedureProxy.3
            @Override // java.lang.Runnable
            public void run() {
                ProcedureProxy.this.base.addStatistic(str, obj);
            }
        });
        return this;
    }

    @Override // com.taobao.monitor.procedure.IProcedureGroup
    public void addSubProcedure(IProcedure iProcedure) {
        this.base.addSubProcedure(iProcedure);
    }

    @Override // com.taobao.monitor.procedure.IProcedure
    public IProcedure addSubTask(final String str, final long j, final long j2) {
        async(new Runnable() { // from class: com.taobao.monitor.procedure.ProcedureProxy.4
            @Override // java.lang.Runnable
            public void run() {
                ProcedureProxy.this.base.addSubTask(str, j, j2);
            }
        });
        return this;
    }

    public IProcedure base() {
        return this.base;
    }

    @Override // com.taobao.monitor.procedure.IProcedure
    public IProcedure begin() {
        if (this.handler == null) {
            return this;
        }
        Message messageObtain = Message.obtain();
        messageObtain.what = 0;
        messageObtain.obj = this.base;
        this.handler.sendMessage(messageObtain);
        return this;
    }

    @Override // com.taobao.monitor.procedure.IValueCallback
    public void callback(Value value) {
        this.base.callback(value);
    }

    @Override // com.taobao.monitor.procedure.IProcedure
    public IProcedure end() {
        if (this.handler == null) {
            return this;
        }
        Message messageObtain = Message.obtain();
        messageObtain.what = 10;
        messageObtain.obj = this.base;
        this.handler.sendMessage(messageObtain);
        return this;
    }

    @Override // com.taobao.monitor.procedure.IProcedure
    public IProcedure event(String str, Map<String, Object> map) {
        if (this.handler == null) {
            return this;
        }
        Map<String, Object> mapShallowCopy = shallowCopy(map);
        Message messageObtain = Message.obtain();
        messageObtain.what = 1;
        messageObtain.obj = this.base;
        Bundle bundleA = c.a(OfficialTabModelKey.NAME, str);
        bundleA.putSerializable("events", new BundleMap(mapShallowCopy));
        messageObtain.setData(bundleA);
        this.handler.sendMessage(messageObtain);
        return this;
    }

    @Override // com.taobao.monitor.procedure.IProcedure
    public boolean isAlive() {
        return this.base.isAlive();
    }

    @Override // com.taobao.monitor.procedure.IProcedure
    public IProcedure onSubTaskBegin(String str) {
        return onSubTaskBegin(str, SystemClock.uptimeMillis());
    }

    @Override // com.taobao.monitor.procedure.IProcedure
    public IProcedure onSubTaskFail(String str, String str2, Map<String, Object> map) {
        return onSubTaskFail(str, SystemClock.uptimeMillis(), str2, map);
    }

    @Override // com.taobao.monitor.procedure.IProcedure
    public IProcedure onSubTaskSuccess(String str, Map<String, Object> map) {
        return onSubTaskSuccess(str, SystemClock.uptimeMillis(), map);
    }

    @Override // com.taobao.monitor.procedure.IProcedure
    public IProcedure parent() {
        return this.base.parent();
    }

    @Override // com.taobao.monitor.procedure.IProcedureGroup
    public void removeSubProcedure(IProcedure iProcedure) {
        this.base.removeSubProcedure(iProcedure);
    }

    @Override // com.taobao.monitor.procedure.IProcedure
    public IProcedure stage(String str, long j) {
        if (this.handler == null) {
            return this;
        }
        Message messageObtain = Message.obtain();
        messageObtain.what = 2;
        messageObtain.obj = this.base;
        Bundle bundle = new Bundle();
        bundle.putString(OfficialTabModelKey.NAME, str);
        bundle.putLong("timestamp", j);
        messageObtain.setData(bundle);
        this.handler.sendMessage(messageObtain);
        return this;
    }

    @Override // com.taobao.monitor.procedure.IProcedure
    public IProcedure stageIfAbsent(String str, long j) {
        if (this.handler == null) {
            return this;
        }
        Message messageObtain = Message.obtain();
        messageObtain.what = 12;
        messageObtain.obj = this.base;
        Bundle bundle = new Bundle();
        bundle.putString(OfficialTabModelKey.NAME, str);
        bundle.putLong("timestamp", j);
        messageObtain.setData(bundle);
        this.handler.sendMessage(messageObtain);
        return this;
    }

    @Override // com.taobao.monitor.procedure.IProcedure
    public String topic() {
        return this.base.topic();
    }

    @Override // com.taobao.monitor.procedure.IProcedure
    public String topicSession() {
        return this.base.topicSession();
    }

    @Override // com.taobao.monitor.procedure.IProcedure
    public IProcedure onSubTaskBegin(final String str, final long j) {
        async(new Runnable() { // from class: com.taobao.monitor.procedure.ProcedureProxy.5
            @Override // java.lang.Runnable
            public void run() {
                ProcedureProxy.this.base.onSubTaskBegin(str, j);
            }
        });
        return this;
    }

    @Override // com.taobao.monitor.procedure.IProcedure
    public IProcedure onSubTaskFail(final String str, final long j, final String str2, Map<String, Object> map) {
        final Map<String, Object> mapShallowCopy = shallowCopy(map);
        async(new Runnable() { // from class: com.taobao.monitor.procedure.ProcedureProxy.7
            @Override // java.lang.Runnable
            public void run() {
                ProcedureProxy.this.base.onSubTaskFail(str, j, TextUtils.isEmpty(str2) ? "UNKNOWN" : str2, mapShallowCopy);
            }
        });
        return this;
    }

    @Override // com.taobao.monitor.procedure.IProcedure
    public IProcedure onSubTaskSuccess(final String str, final long j, Map<String, Object> map) {
        final Map<String, Object> mapShallowCopy = shallowCopy(map);
        async(new Runnable() { // from class: com.taobao.monitor.procedure.ProcedureProxy.6
            @Override // java.lang.Runnable
            public void run() {
                ProcedureProxy.this.base.onSubTaskSuccess(str, j, mapShallowCopy);
            }
        });
        return this;
    }

    @Override // com.taobao.monitor.procedure.IProcedure
    public IProcedure end(boolean z) {
        if (this.handler == null) {
            return this;
        }
        Message messageObtain = Message.obtain();
        messageObtain.what = 11;
        messageObtain.obj = this.base;
        Bundle bundle = new Bundle();
        bundle.putBoolean("force", z);
        messageObtain.setData(bundle);
        this.handler.sendMessage(messageObtain);
        return this;
    }
}
