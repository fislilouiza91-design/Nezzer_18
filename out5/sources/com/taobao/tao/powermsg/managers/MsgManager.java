package com.taobao.tao.powermsg.managers;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.taobao.powermsg.common.protocol.header.nano.HeaderV1;
import com.taobao.tao.messagekit.base.ReplyManager;
import com.taobao.tao.messagekit.core.Contants.Constant;
import com.taobao.tao.messagekit.core.model.BaseMessage;
import com.taobao.tao.messagekit.core.model.ErrorMessage;
import com.taobao.tao.messagekit.core.model.Package;
import com.taobao.tao.messagekit.core.utils.LRUQueue;
import com.taobao.tao.messagekit.core.utils.MsgLog;
import com.taobao.tao.messagekit.core.utils.MsgMonitor;
import com.taobao.tao.powermsg.PowerMsgRouter;
import com.taobao.tao.powermsg.Utils;
import com.taobao.tao.powermsg.common.IPowerMsgDispatcher;
import com.taobao.tao.powermsg.common.PowerMessage;
import com.taobao.tao.powermsg.managers.pull.PullManager;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import oz1.c;
import oz1.d;
import uu1.l;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class MsgManager implements c<Package> {
    private static final int DISPATCHED = 1;
    private static final int SHOULD_REPORT = -1;
    private static final String TAG = "MsgManager";
    private static final int UN_DISPATCHED = 0;
    private LRUQueue<String> queue = new LRUQueue<>(10000);
    private ConcurrentHashMap<String, LRUQueue<Package<BaseMessage>>> stash = new ConcurrentHashMap<>(16);

    private int dispatch(Package<BaseMessage> r18) {
        PowerMessage powerMessageFromBaseMessage = Utils.fromBaseMessage((BaseMessage) r18.msg);
        Utils.Logd(TAG, powerMessageFromBaseMessage);
        HashMap<String, WeakReference<IPowerMsgDispatcher>> dispatcher = BizManager.getDispatcher(powerMessageFromBaseMessage.bizCode);
        if (dispatcher == null) {
            MsgLog.e(TAG, "dispatch > not exist", Integer.valueOf(powerMessageFromBaseMessage.bizCode), powerMessageFromBaseMessage.topic);
            return 0;
        }
        int i = 0;
        for (Map.Entry<String, WeakReference<IPowerMsgDispatcher>> entry : dispatcher.entrySet()) {
            String bizTag = Utils.getBizTag((BaseMessage) r18.msg);
            if (StateManager.isSubscribed(powerMessageFromBaseMessage.bizCode, powerMessageFromBaseMessage.topic, bizTag, entry.getKey())) {
                IPowerMsgDispatcher iPowerMsgDispatcher = entry.getValue().get();
                if (iPowerMsgDispatcher != null) {
                    iPowerMsgDispatcher.onDispatch(powerMessageFromBaseMessage);
                    MsgLog.d(TAG, "dispatch >", entry.getKey(), Integer.valueOf(powerMessageFromBaseMessage.bizCode));
                    i = 1;
                } else {
                    MsgLog.e(TAG, "dispatch > lost", entry.getKey(), Integer.valueOf(powerMessageFromBaseMessage.bizCode));
                    i = -1;
                }
            } else {
                MsgLog.e(TAG, "dispatch > not bind", Integer.valueOf(powerMessageFromBaseMessage.bizCode), powerMessageFromBaseMessage.topic);
                if (r18.dataSourceType == 2) {
                    M m = r18.msg;
                    if (StateManager.unbind(((BaseMessage) m).bizCode, ((BaseMessage) m).header.topic, bizTag, entry.getKey()) < 1) {
                        PullManager pullManager = Utils.powerMsgRouter().getPullManager();
                        M m2 = r18.msg;
                        pullManager.setPullType(((BaseMessage) m2).bizCode, ((BaseMessage) m2).header.topic, bizTag, 1, 1);
                    }
                }
            }
        }
        return i;
    }

    private int dispatchALL(Package<BaseMessage> r15) {
        HashMap<String, WeakReference<IPowerMsgDispatcher>> dispatcher = BizManager.getDispatcher(((BaseMessage) r15.msg).bizCode);
        int i = -1;
        if (dispatcher == null) {
            MsgLog.e(TAG, "dispatch errorMsg > not exist", Integer.valueOf(((BaseMessage) r15.msg).bizCode), "type:", Integer.valueOf(((BaseMessage) r15.msg).type), "code:", Integer.valueOf(((BaseMessage) r15.msg).header.statusCode));
            return -1;
        }
        for (Map.Entry<String, WeakReference<IPowerMsgDispatcher>> entry : dispatcher.entrySet()) {
            IPowerMsgDispatcher iPowerMsgDispatcher = entry.getValue().get();
            if (iPowerMsgDispatcher != null) {
                M m = r15.msg;
                if (((BaseMessage) m).type == -100) {
                    ErrorMessage errorMessage = (ErrorMessage) m;
                    iPowerMsgDispatcher.onError(errorMessage.header.statusCode, errorMessage.content);
                    MsgLog.i(TAG, "dispatch ALL errorMsg >", entry.getKey(), Integer.valueOf(errorMessage.bizCode), "code:", Integer.valueOf(errorMessage.header.statusCode));
                } else {
                    PowerMessage powerMessageFromBaseMessage = Utils.fromBaseMessage((BaseMessage) m);
                    iPowerMsgDispatcher.onDispatch(powerMessageFromBaseMessage);
                    MsgLog.d(TAG, "dispatch ALL >", entry.getKey(), Integer.valueOf(powerMessageFromBaseMessage.bizCode));
                }
                i = 1;
            }
        }
        return i;
    }

    public boolean deduplicate(Package<BaseMessage> r5) {
        if (!this.queue.add(((BaseMessage) r5.msg).header.messageId)) {
            return false;
        }
        MsgMonitor.commitCount(Constant.Monitor.MODULE, Constant.Monitor.C_CONSUME_DUPLICATE, 1.0d);
        ((BaseMessage) r5.msg).header.statusCode = Constant.ReportCode.DUMPLICATE_MESSAGE;
        l.f(r5).subscribe(Utils.powerMsgRouter().endStream());
        return true;
    }

    @Nullable
    public List<Package<BaseMessage>> getStash(@NonNull String str, @NonNull String str2) {
        LRUQueue<Package<BaseMessage>> lRUQueue = this.stash.get(str + str2);
        if (lRUQueue == null) {
            return null;
        }
        lRUQueue.drainTo(new ArrayList(10000));
        return null;
    }

    @Override // oz1.c
    public void onComplete() {
    }

    @Override // oz1.c
    public void onError(Throwable th) {
        MsgLog.e(TAG, th, new Object[0]);
        th.printStackTrace();
    }

    @Override // oz1.c
    public void onSubscribe(d dVar) {
        dVar.request(Long.MAX_VALUE);
    }

    @Override // oz1.c
    public void onNext(Package r14) {
        int iDispatchALL;
        if (deduplicate(r14)) {
            HeaderV1.Header header = ((BaseMessage) r14.msg).header;
            MsgLog.d(TAG, "duplicated >", header.topic, header.messageId);
            return;
        }
        String str = ((BaseMessage) r14.msg).header.topic;
        String str2 = "" + ((BaseMessage) r14.msg).bizCode;
        if (BizManager.getMsgMode(str2, str) == 10001) {
            String strB = android.taobao.windvane.jsbridge.api.d.b(str2, str);
            LRUQueue<Package<BaseMessage>> lRUQueue = this.stash.get(strB);
            if (lRUQueue == null) {
                lRUQueue = new LRUQueue<>(10000);
                this.stash.put(strB, lRUQueue);
            }
            lRUQueue.add(r14);
            return;
        }
        try {
            String bizTag = Utils.getBizTag((BaseMessage) r14.msg);
            M m = r14.msg;
            if (((BaseMessage) m).type == -100 || ((BaseMessage) m).type == 5) {
                iDispatchALL = dispatchALL(r14);
            } else {
                Utils.powerMsgRouter().getPullManager().pushFlag(((BaseMessage) r14.msg).header.topic, bizTag, 1);
                iDispatchALL = dispatch(r14);
            }
            if (iDispatchALL == 1) {
                ReplyManager.send(r14);
                Utils.record(r14, 1000);
                MsgMonitor.commitCount(Constant.Monitor.MODULE, Constant.Monitor.C_CONSUME_SUCCESS, 1.0d);
                MsgMonitor.commitSuccess(Constant.Monitor.MODULE, Constant.Monitor.MSG_CONSUME_RATE);
                return;
            }
            if (iDispatchALL == -1) {
                PowerMsgRouter powerMsgRouter = Utils.powerMsgRouter();
                M m2 = r14.msg;
                powerMsgRouter.report(((BaseMessage) m2).bizCode, (BaseMessage) m2, 501, r14.dataSourceType, ((BaseMessage) m2).header.messageId);
            }
            MsgMonitor.commitCount(Constant.Monitor.MODULE, Constant.Monitor.C_CONSUME_NOBIZ, 1.0d);
            ((BaseMessage) r14.msg).header.statusCode = Constant.ReportCode.UNKNOWN_BIZ_CALLBACK;
            l.f(r14).subscribe(Utils.powerMsgRouter().endStream());
            MsgMonitor.commitFail(Constant.Monitor.MODULE, Constant.Monitor.MSG_CONSUME_RATE, "" + ((BaseMessage) r14.msg).header.statusCode, "");
        } catch (Exception e) {
            onError(e);
        }
    }
}
