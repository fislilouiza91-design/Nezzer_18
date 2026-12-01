package com.taobao.tao.powermsg.managers.pull;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.collection.a;
import androidx.core.util.Pair;
import com.taobao.powermsg.common.protocol.MsgSubType;
import com.taobao.powermsg.common.protocol.body.nano.BodyV1;
import com.taobao.powermsg.common.protocol.header.nano.HeaderV1;
import com.taobao.tao.messagekit.base.ConfigManager;
import com.taobao.tao.messagekit.base.MsgRouter;
import com.taobao.tao.messagekit.base.monitor.MonitorManager;
import com.taobao.tao.messagekit.core.model.IResultCallback;
import com.taobao.tao.messagekit.core.model.Package;
import com.taobao.tao.messagekit.core.utils.MsgLog;
import com.taobao.tao.messagekit.core.utils.MsgMonitor;
import com.taobao.tao.powermsg.Constant;
import com.taobao.tao.powermsg.managers.StateManager;
import com.taobao.tao.powermsg.model.ReportInfo;
import com.taobao.tao.powermsg.model.Request;
import io.reactivex.disposables.b;
import io.reactivex.internal.functions.Functions;
import io.reactivex.internal.operators.observable.ObservableInterval;
import io.reactivex.internal.operators.observable.h;
import java.util.concurrent.TimeUnit;
import uu1.l;
import uu1.r;
import yu1.g;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class PullManager {
    static final String TAG = "PullManager";
    private static a<String, PullConf> mPulls = new a<>();

    public static boolean Mode3Or5(int i) {
        return i == 3 || i == 5;
    }

    public static void asyncPullMsgRequest(String str, long j, int i, int i2, String str2, int i3, int i4, final IResultCallback iResultCallback, @Nullable String str3, @NonNull Long l) {
        MsgLog.i(TAG, "pullMsgInterval >", Integer.valueOf(i3), "offset:", Long.valueOf(j), "duration:", Integer.valueOf(i), "timeout:", Integer.valueOf(i4), "topic:", str, ReportInfo.COL_BTAG, str2);
        final Request requestCreate = Request.create();
        requestCreate.bizCode = i2;
        HeaderV1.Header header = requestCreate.header;
        header.topic = str;
        header.subType = MsgSubType.reqMsg;
        BodyV1.Request request = requestCreate.body;
        request.index = j;
        request.pageSize = i;
        request.role = i3;
        requestCreate.setBizTag(str2);
        Package r7 = new Package(requestCreate);
        r7.timeout = i4;
        r7.context = l;
        new h(l.f(r7), new g<b>() { // from class: com.taobao.tao.powermsg.managers.pull.PullManager.2
            @Override // yu1.g
            public void accept(b bVar) throws Exception {
                MsgRouter.getInstance().getCallbackManager().register(requestCreate.header.messageId, iResultCallback);
            }
        }).subscribe(MsgRouter.getInstance().getUpStream());
    }

    private static void pullMessagesInterval(final PullConf pullConf) {
        if (pullConf.pullType == 1) {
            return;
        }
        pullConf.pull_ing.set(0);
        final int remoteInt = ConfigManager.getRemoteInt(Constant.PULL_TIMEOUT, 20);
        b bVar = pullConf.pullSubscription;
        if (bVar == null || bVar.isDisposed()) {
            int i = Mode3Or5(pullConf.pullType) ? pullConf.currentDuration : 0;
            TimeUnit timeUnit = TimeUnit.SECONDS;
            r rVar = cv1.a.a;
            io.reactivex.internal.functions.a.b(timeUnit, "unit is null");
            io.reactivex.internal.functions.a.b(rVar, "scheduler is null");
            pullConf.pullSubscription = new ObservableInterval(Math.max(0L, i), Math.max(0L, 1L), rVar).k(rVar).i(new g<Long>() { // from class: com.taobao.tao.powermsg.managers.pull.PullManager.1
                int retry = 0;

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r34v1 */
                /* JADX WARN: Type inference failed for: r34v2 */
                /* JADX WARN: Type inference failed for: r34v3 */
                /* JADX WARN: Type inference failed for: r34v4 */
                /* JADX WARN: Type inference failed for: r34v5 */
                /* JADX WARN: Type inference failed for: r34v6 */
                @Override // yu1.g
                public void accept(Long l) throws Exception {
                    ?? r34;
                    char c;
                    char c2;
                    char c3;
                    try {
                        try {
                            if (pullConf.isStop()) {
                                PullConf pullConf2 = pullConf;
                                MsgLog.i(PullManager.TAG, "last pull", "topic:", pullConf2.topic, ReportInfo.COL_BTAG, pullConf2.currentBizTag);
                                b bVar2 = pullConf.pullSubscription;
                                if (bVar2 != null) {
                                    bVar2.dispose();
                                }
                                String strGenerateMonitorId = MonitorManager.generateMonitorId(null, null);
                                PullConf pullConf3 = pullConf;
                                ReportInfo reportInfo = new ReportInfo(strGenerateMonitorId, 5, pullConf3.bizCode, pullConf3.topic, pullConf3.currentBizTag, -1, pullConf3.pullType);
                                reportInfo.source = 2;
                                reportInfo.taskId = "" + pullConf.index;
                                MonitorManager.record(reportInfo);
                                return;
                            }
                            r34 = 4;
                            r34 = 4;
                            if (PullManager.Mode3Or5(pullConf.pullType) && pullConf.flagPull.get() == 1) {
                                pullConf.flagPull.set(0);
                                PullConf pullConf4 = pullConf;
                                pullConf4.index = 0L;
                                if (pullConf4.currentDurationIndex > 1) {
                                    pullConf4.currentDurationIndex = 1;
                                }
                                this.retry = 0;
                                return;
                            }
                            PullConf pullConf5 = pullConf;
                            int i2 = pullConf5.currentDuration;
                            if (i2 <= 0) {
                                return;
                            }
                            int i3 = pullConf5.currentDurationIndex;
                            if (i3 > 0) {
                                pullConf5.currentDurationIndex = i3 + 1;
                                if (i3 < i2) {
                                    return;
                                }
                            }
                            if (pullConf5.pull_ing.get() == -1) {
                                return;
                            }
                            PullConf pullConf6 = pullConf;
                            Pair<Integer, Integer> roleAPeriod = StateManager.getRoleAPeriod(pullConf6.topic, pullConf6.currentBizTag);
                            pullConf.setType(((Integer) roleAPeriod.a).intValue(), ((Integer) roleAPeriod.b).intValue());
                            if (pullConf.currentDurationIndex == 0) {
                                try {
                                    String strGenerateMonitorId2 = MonitorManager.generateMonitorId(null, null);
                                    PullConf pullConf7 = pullConf;
                                    c3 = 3;
                                    try {
                                        ReportInfo reportInfo2 = new ReportInfo(strGenerateMonitorId2, 5, pullConf7.bizCode, pullConf7.topic, pullConf7.currentBizTag, 1, pullConf7.pullType);
                                        reportInfo2.source = 2;
                                        reportInfo2.taskId = "" + pullConf.index;
                                        MonitorManager.record(reportInfo2);
                                    } catch (Throwable th) {
                                        th = th;
                                        c = 0;
                                        c2 = 2;
                                        PullConf pullConf8 = pullConf;
                                        String str = pullConf8.topic;
                                        String str2 = pullConf8.currentBizTag;
                                        Object[] objArr = new Object[5];
                                        objArr[c] = "pull_interval_error";
                                        objArr[1] = "topic:";
                                        objArr[c2] = str;
                                        objArr[c3] = ReportInfo.COL_BTAG;
                                        objArr[r34] = str2;
                                        MsgLog.e(PullManager.TAG, th, objArr);
                                        MsgMonitor.commitCount(com.taobao.tao.messagekit.core.Contants.Constant.Monitor.MODULE, "pull_interval_error", th.getMessage(), 0.0d);
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    c3 = 3;
                                    c = 0;
                                    c2 = 2;
                                    PullConf pullConf9 = pullConf;
                                    String str3 = pullConf9.topic;
                                    String str4 = pullConf9.currentBizTag;
                                    Object[] objArr2 = new Object[5];
                                    objArr2[c] = "pull_interval_error";
                                    objArr2[1] = "topic:";
                                    objArr2[c2] = str3;
                                    objArr2[c3] = ReportInfo.COL_BTAG;
                                    objArr2[r34] = str4;
                                    MsgLog.e(PullManager.TAG, th, objArr2);
                                    MsgMonitor.commitCount(com.taobao.tao.messagekit.core.Contants.Constant.Monitor.MODULE, "pull_interval_error", th.getMessage(), 0.0d);
                                }
                            } else {
                                c3 = 3;
                            }
                            PullConf pullConf10 = pullConf;
                            pullConf10.currentDurationIndex = 1;
                            pullConf10.reqContext = Long.valueOf(System.nanoTime());
                            pullConf.pull_ing.set(-1);
                            PullConf pullConf11 = pullConf;
                            c = 0;
                            try {
                                c2 = 2;
                                try {
                                    PullManager.asyncPullMsgRequest(pullConf11.topic, pullConf11.index, pullConf11.currentDuration, pullConf11.bizCode, pullConf11.currentBizTag, pullConf11.pullType, remoteInt, pullConf11.listener, null, pullConf11.reqContext);
                                    return;
                                } catch (Throwable th3) {
                                    th = th3;
                                }
                            } catch (Throwable th4) {
                                th = th4;
                                c2 = 2;
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            r34 = l;
                            c = 0;
                            c2 = 2;
                            c3 = 3;
                        }
                    } catch (Throwable th6) {
                        th = th6;
                        r34 = 4;
                    }
                    c = 0;
                    c2 = 2;
                    c3 = 3;
                    PullConf pullConf12 = pullConf;
                    String str5 = pullConf12.topic;
                    String str6 = pullConf12.currentBizTag;
                    Object[] objArr3 = new Object[5];
                    objArr3[c] = "pull_interval_error";
                    objArr3[1] = "topic:";
                    objArr3[c2] = str5;
                    objArr3[c3] = ReportInfo.COL_BTAG;
                    objArr3[r34] = str6;
                    MsgLog.e(PullManager.TAG, th, objArr3);
                    MsgMonitor.commitCount(com.taobao.tao.messagekit.core.Contants.Constant.Monitor.MODULE, "pull_interval_error", th.getMessage(), 0.0d);
                }
            }, Functions.e, Functions.c);
        }
    }

    public int getPullType(@NonNull String str, String str2) {
        PullConf pullConf = (PullConf) mPulls.get(PullConf.key(str, str2));
        if (pullConf == null) {
            return 1;
        }
        return pullConf.pullType;
    }

    public synchronized void pushFlag(@NonNull String str, String str2, int i) {
        PullConf pullConf = (PullConf) mPulls.get(PullConf.key(str, str2));
        if (pullConf != null) {
            pullConf.flagPull.set(i);
        }
    }

    public synchronized int setPullType(int i, String str, String str2, int i2, int i3) {
        if (i3 <= 0) {
            try {
                i3 = Mode3Or5(i2) ? ConfigManager.getRemoteInt(Constant.PUSH_ASIDE_PULL_DURATION, 3) : ConfigManager.getRemoteInt(Constant.PULL_DURATION, 1);
            } catch (Throwable th) {
                throw th;
            }
        }
        int i4 = i3;
        String strKey = PullConf.key(str, str2);
        PullConf pullConf = (PullConf) mPulls.get(strKey);
        if (1 == i2) {
            if (pullConf != null) {
                pullConf.stop();
                mPulls.remove(strKey);
            }
            return 1;
        }
        if (pullConf != null && !pullConf.isStop()) {
            StateManager.setRoleAPeriod(str, str2, i2, i4);
            return pullConf.pullType;
        }
        if (pullConf != null) {
            pullConf.stop();
        }
        a<String, PullConf> aVar = mPulls;
        PullConf pullConf2 = new PullConf(i, str, str2, i2, i4);
        aVar.put(strKey, pullConf2);
        StateManager.setRoleAPeriod(str, str2, i2, i4);
        pullMessagesInterval(pullConf2);
        return pullConf2.pullType;
    }
}
