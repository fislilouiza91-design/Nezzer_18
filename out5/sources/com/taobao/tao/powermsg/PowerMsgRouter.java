package com.taobao.tao.powermsg;

import android.text.TextUtils;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.util.Pair;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.taobao.powermsg.common.protocol.MsgSubType;
import com.taobao.powermsg.common.protocol.body.nano.BodyV1;
import com.taobao.powermsg.common.protocol.header.nano.HeaderV1;
import com.taobao.tao.messagekit.base.ConfigManager;
import com.taobao.tao.messagekit.base.MsgRouter;
import com.taobao.tao.messagekit.base.ReplyManager;
import com.taobao.tao.messagekit.base.model.IMsgRouter;
import com.taobao.tao.messagekit.core.model.BaseMessage;
import com.taobao.tao.messagekit.core.model.Command;
import com.taobao.tao.messagekit.core.model.IResultCallback;
import com.taobao.tao.messagekit.core.model.Package;
import com.taobao.tao.messagekit.core.model.Pipe;
import com.taobao.tao.messagekit.core.utils.MsgLog;
import com.taobao.tao.messagekit.core.utils.MsgMonitor;
import com.taobao.tao.powermsg.common.IPowerMsgCallback;
import com.taobao.tao.powermsg.common.IPowerMsgDispatcher;
import com.taobao.tao.powermsg.common.IPowerMsgService;
import com.taobao.tao.powermsg.common.PowerMessage;
import com.taobao.tao.powermsg.common.TextPowerMessage;
import com.taobao.tao.powermsg.managers.BizManager;
import com.taobao.tao.powermsg.managers.MsgManager;
import com.taobao.tao.powermsg.managers.MultiSubscribeManager;
import com.taobao.tao.powermsg.managers.StateManager;
import com.taobao.tao.powermsg.managers.command.CommandManager;
import com.taobao.tao.powermsg.managers.pull.PullManager;
import com.taobao.tao.powermsg.model.Count;
import com.taobao.tao.powermsg.model.Report;
import com.taobao.tao.powermsg.model.Request;
import cv1.a;
import io.reactivex.disposables.b;
import io.reactivex.internal.operators.observable.ObservableInterval;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import oz1.c;
import uu1.l;
import uu1.r;
import yu1.g;
import yu1.h;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Keep
public class PowerMsgRouter extends IMsgRouter implements IPowerMsgService {
    public static final int INTERVAL_TIME = 5;
    private static final String TAG = "PowerMsgRouter";
    private Pipe<Package<BaseMessage>> endStream = new Pipe<>();
    private MultiSubscribeManager subscribeManager = new MultiSubscribeManager();
    private CommandManager commandManager = new CommandManager();
    private PullManager pullManager = new PullManager();
    private MsgManager msgManager = new MsgManager();

    public PowerMsgRouter() {
        super.init();
        MsgLog.i(TAG, "init>>>");
        MsgMonitor.register(Constant.MONITOR_MODULE, Constant.MONITOR_SUBSCRIBE_DURATION, new ArrayList<String>() { // from class: com.taobao.tao.powermsg.PowerMsgRouter.1
            {
                add(Constant.D_BIZ);
            }
        }, new ArrayList<String>() { // from class: com.taobao.tao.powermsg.PowerMsgRouter.2
            {
                add(Constant.M_DURATION);
            }
        });
        MsgMonitor.register(Constant.MONITOR_MODULE, Constant.MONITOR_PULL_DURATION, new ArrayList<String>() { // from class: com.taobao.tao.powermsg.PowerMsgRouter.3
            {
                add(Constant.D_BIZ);
                add(com.taobao.tao.messagekit.core.Contants.Constant.Monitor.D_TOPIC);
                add("code");
                add("mode");
                add("time");
            }
        }, new ArrayList<String>() { // from class: com.taobao.tao.powermsg.PowerMsgRouter.4
            {
                add(Constant.M_DURATION);
            }
        });
        this.endStream.getObservable().d(a.a).a(new g<Package<BaseMessage>>() { // from class: com.taobao.tao.powermsg.PowerMsgRouter.5
            @Override // yu1.g
            public void accept(Package<BaseMessage> r4) throws Exception {
                MsgLog.d(PowerMsgRouter.TAG, "Error Result >");
                MsgLog.d(PowerMsgRouter.TAG, r4);
                Utils.record(r4, ((BaseMessage) r4.msg).header.statusCode);
                ReplyManager.send(r4);
            }
        });
    }

    private boolean filterMsg(int i, int i2) {
        try {
            JSONObject object = JSON.parseObject(ConfigManager.getRemoteString(Constant.SUBTYPE_LIMIT, ""));
            StringBuilder sb = new StringBuilder();
            sb.append(i);
            sb.append("+");
            sb.append(i2);
            return System.currentTimeMillis() % 1000 < ((long) object.getIntValue(sb.toString()));
        } catch (Exception unused) {
        }
    }

    public static boolean invoke(int i, @Nullable Map<String, Object> map, @Nullable IPowerMsgCallback iPowerMsgCallback, Object... objArr) {
        if (i == 2021) {
            Command commandCreate = Command.create(1);
            commandCreate.header.subType = MsgSubType.userToken;
            l.f(new Package(commandCreate)).subscribe(MsgRouter.getInstance().getControlStream());
        }
        if (iPowerMsgCallback == null) {
            return false;
        }
        try {
            iPowerMsgCallback.onResult(i, map, objArr);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    private void sendRequestInterval(final BaseMessage baseMessage) {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        r rVar = a.a;
        io.reactivex.internal.functions.a.b(timeUnit, "unit is null");
        io.reactivex.internal.functions.a.b(rVar, "scheduler is null");
        new io.reactivex.internal.operators.observable.r(new ObservableInterval(Math.max(0L, 0L), Math.max(0L, 5L), rVar).g(rVar), new h<Long, Package<BaseMessage>>() { // from class: com.taobao.tao.powermsg.PowerMsgRouter.12
            @Override // yu1.h
            public Package<BaseMessage> apply(Long l) throws Exception {
                Request request = new Request(baseMessage);
                request.header.subType = 401;
                request.needACK = false;
                BodyV1.Request request2 = request.body;
                request2.index = 0L;
                request2.pageSize = 5;
                MsgLog.d(PowerMsgRouter.TAG, "sendRequest >", 0L, "interval:", 5, "topic:", baseMessage.header.topic);
                return new Package<>(request);
            }
        }).subscribe(MsgRouter.getInstance().getUpStream());
    }

    @Override // com.taobao.tao.powermsg.common.IPowerMsgService
    public void countValue(final int i, @NonNull final String str, @NonNull Map<String, Double> map, boolean z, @Nullable final IPowerMsgCallback iPowerMsgCallback, final Object... objArr) {
        Count countCreate = Count.create();
        countCreate.header.topic = str;
        countCreate.body.expression = map;
        countCreate.needACK = z;
        final Package r4 = new Package(countCreate);
        ((BaseMessage) r4.msg).bizCode = i;
        new io.reactivex.internal.operators.observable.h(l.f(r4), new g<b>() { // from class: com.taobao.tao.powermsg.PowerMsgRouter.11
            @Override // yu1.g
            public void accept(b bVar) throws Exception {
                MsgRouter.getInstance().getCallbackManager().register(((BaseMessage) r4.msg).header.messageId, new IResultCallback() { // from class: com.taobao.tao.powermsg.PowerMsgRouter.11.1
                    @Override // com.taobao.tao.messagekit.core.model.IResultCallback
                    public void onResult(int i2, Map<String, Object> map2) {
                        AnonymousClass11 anonymousClass11 = AnonymousClass11.this;
                        PowerMsgRouter.invoke(i2, map2, iPowerMsgCallback, objArr);
                        Integer numValueOf = Integer.valueOf(i2);
                        AnonymousClass11 anonymousClass12 = AnonymousClass11.this;
                        MsgLog.i(PowerMsgRouter.TAG, "countValue >", numValueOf, str, "biz:", Integer.valueOf(i));
                        if (i2 == 1000) {
                            MsgMonitor.commitSuccess(Constant.MONITOR_MODULE, Constant.MONITOR_COUNT_RATE);
                            return;
                        }
                        MsgMonitor.commitFail(Constant.MONITOR_MODULE, Constant.MONITOR_COUNT_RATE, "" + i2, null);
                    }
                });
            }
        }).subscribe(MsgRouter.getInstance().getUpStream());
    }

    @Override // com.taobao.tao.messagekit.base.model.IMsgRouter
    public c<Package> downObserver() {
        return this.msgManager;
    }

    public Pipe<Package<BaseMessage>> endStream() {
        return this.endStream;
    }

    public CommandManager getCommandManager() {
        return this.commandManager;
    }

    public PullManager getPullManager() {
        return this.pullManager;
    }

    @Override // com.taobao.tao.powermsg.common.IPowerMsgService
    public List<PowerMessage> getStashMessages(int i, String str) {
        List<Package<BaseMessage>> stash = this.msgManager.getStash("" + i, str);
        ArrayList arrayList = new ArrayList();
        if (stash != null) {
            Iterator<Package<BaseMessage>> it = stash.iterator();
            while (it.hasNext()) {
                arrayList.add(Utils.fromBaseMessage((BaseMessage) it.next().msg));
            }
        }
        return arrayList;
    }

    @Override // com.taobao.tao.powermsg.common.IPowerMsgService
    public void pullMessages(final int i, @NonNull final String str, int i2, @Nullable final IPowerMsgCallback iPowerMsgCallback, final Object... objArr) {
        final Request requestCreate = Request.create();
        requestCreate.bizCode = i;
        requestCreate.needACK = false;
        HeaderV1.Header header = requestCreate.header;
        header.topic = str;
        header.subType = 401;
        BodyV1.Request request = requestCreate.body;
        request.pageSize = i2;
        MsgLog.d(TAG, "pullMessages >", Long.valueOf(request.index), "duration:", Integer.valueOf(i2), "topic:", requestCreate.header.topic);
        new io.reactivex.internal.operators.observable.h(l.f(new Package(requestCreate)), new g<b>() { // from class: com.taobao.tao.powermsg.PowerMsgRouter.10
            @Override // yu1.g
            public void accept(b bVar) throws Exception {
                MsgRouter.getInstance().getCallbackManager().register(requestCreate.header.messageId, new IResultCallback() { // from class: com.taobao.tao.powermsg.PowerMsgRouter.10.1
                    @Override // com.taobao.tao.messagekit.core.model.IResultCallback
                    public void onResult(int i3, Map<String, Object> map) {
                        AnonymousClass10 anonymousClass10 = AnonymousClass10.this;
                        PowerMsgRouter.invoke(i3, map, iPowerMsgCallback, objArr);
                        Integer numValueOf = Integer.valueOf(i3);
                        AnonymousClass10 anonymousClass11 = AnonymousClass10.this;
                        MsgLog.i(PowerMsgRouter.TAG, "pullMessages >", numValueOf, str, "biz:", Integer.valueOf(i));
                    }
                });
            }
        }).subscribe(MsgRouter.getInstance().getUpStream());
    }

    @Override // com.taobao.tao.powermsg.common.IPowerMsgService
    public int registerDispatcher(int i, @Nullable String str, IPowerMsgDispatcher iPowerMsgDispatcher) {
        return BizManager.registerDispatcher(i, str, iPowerMsgDispatcher);
    }

    @Override // com.taobao.tao.powermsg.common.IPowerMsgService
    @Deprecated
    public void report(int i, @Nullable PowerMessage powerMessage, int i2) {
        if (powerMessage == null) {
            return;
        }
        report(i, Utils.toMessage(powerMessage), i2, 0, powerMessage.messageId);
    }

    @Override // com.taobao.tao.messagekit.base.model.IMsgRouter
    public int returnCode() {
        return 1;
    }

    @Override // com.taobao.tao.powermsg.common.IPowerMsgService
    public void sendMessage(int i, @NonNull PowerMessage powerMessage, @Nullable final IPowerMsgCallback iPowerMsgCallback, final Object... objArr) {
        if (filterMsg(i, powerMessage.type)) {
            invoke(4001, null, iPowerMsgCallback, objArr);
            return;
        }
        final Package r0 = new Package(Utils.toMessage(powerMessage));
        ((BaseMessage) r0.msg).bizCode = i;
        new io.reactivex.internal.operators.observable.h(l.f(r0), new g<b>() { // from class: com.taobao.tao.powermsg.PowerMsgRouter.8
            @Override // yu1.g
            public void accept(b bVar) throws Exception {
                MsgRouter.getInstance().getCallbackManager().register(((BaseMessage) r0.msg).header.messageId, new IResultCallback() { // from class: com.taobao.tao.powermsg.PowerMsgRouter.8.1
                    @Override // com.taobao.tao.messagekit.core.model.IResultCallback
                    public void onResult(int i2, Map<String, Object> map) {
                        AnonymousClass8 anonymousClass8 = AnonymousClass8.this;
                        PowerMsgRouter.invoke(i2, map, iPowerMsgCallback, objArr);
                        MsgLog.i(PowerMsgRouter.TAG, "sendMessage >", Integer.valueOf(i2));
                        if (i2 == 1000) {
                            MsgMonitor.commitSuccess(Constant.MONITOR_MODULE, Constant.MONITOR_SENDMSG_RATE);
                            return;
                        }
                        MsgMonitor.commitFail(Constant.MONITOR_MODULE, Constant.MONITOR_SENDMSG_RATE, "" + i2, null);
                    }
                });
            }
        }).subscribe(MsgRouter.getInstance().getUpStream());
        MsgLog.i(TAG, "sendMessage >");
        Utils.Logd(TAG, powerMessage);
    }

    @Override // com.taobao.tao.powermsg.common.IPowerMsgService
    public void sendRequest(int i, String str, int i2, int i3, int i4, @Nullable final IPowerMsgCallback iPowerMsgCallback, final Object... objArr) {
        Request requestCreate = Request.create();
        requestCreate.bizCode = i;
        HeaderV1.Header header = requestCreate.header;
        header.subType = i2;
        header.topic = str;
        BodyV1.Request request = requestCreate.body;
        request.index = i3;
        request.pageSize = i4;
        final Package r1 = new Package(requestCreate);
        new io.reactivex.internal.operators.observable.h(l.f(r1).g(a.a), new g<b>() { // from class: com.taobao.tao.powermsg.PowerMsgRouter.9
            @Override // yu1.g
            public void accept(b bVar) throws Exception {
                MsgRouter.getInstance().getCallbackManager().register(((BaseMessage) r1.msg).header.messageId, new IResultCallback() { // from class: com.taobao.tao.powermsg.PowerMsgRouter.9.1
                    @Override // com.taobao.tao.messagekit.core.model.IResultCallback
                    public void onResult(int i5, Map<String, Object> map) {
                        MsgLog.d(PowerMsgRouter.TAG, "receiveRequest >", Integer.valueOf(((BaseMessage) r1.msg).header.subType), "topic:", ((BaseMessage) r1.msg).header.topic, "code:", Integer.valueOf(i5));
                        AnonymousClass9 anonymousClass9 = AnonymousClass9.this;
                        PowerMsgRouter.invoke(i5, map, iPowerMsgCallback, objArr);
                        if (i5 == 1000) {
                            MsgMonitor.commitSuccess(Constant.MONITOR_MODULE, Constant.MONITOR_REQUEST_RATE);
                            return;
                        }
                        MsgMonitor.commitFail(Constant.MONITOR_MODULE, Constant.MONITOR_REQUEST_RATE, "" + i5, null);
                    }
                });
            }
        }).subscribe(MsgRouter.getInstance().getUpStream());
        MsgLog.d(TAG, "sendRequest >", str, "biz:", Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4));
    }

    @Override // com.taobao.tao.powermsg.common.IPowerMsgService
    public void sendText(int i, TextPowerMessage textPowerMessage, IPowerMsgCallback iPowerMsgCallback, Object... objArr) {
        Map<String, String> map;
        if (!TextUtils.isEmpty(textPowerMessage.text) || ((map = textPowerMessage.value) != null && map.size() >= 1)) {
            sendMessage(i, textPowerMessage, iPowerMsgCallback, objArr);
        } else {
            invoke(-3005, null, iPowerMsgCallback, objArr);
        }
    }

    @Override // com.taobao.tao.powermsg.common.IPowerMsgService
    public void setMsgFetchMode(int i, @NonNull String str, int i2) {
        BizManager.setMsgFetchMode("" + i, str, i2);
    }

    @Override // com.taobao.tao.powermsg.common.IPowerMsgService
    @Deprecated
    public void setSubscribeMode(int i, @NonNull String str, int i2) {
        BizManager.setSubscribeMode("" + i, str, i2);
    }

    @Override // com.taobao.tao.powermsg.common.IPowerMsgService
    public void subscribe(final int i, @NonNull final String str, @Nullable String str2, String str3, final String str4, @Nullable final IPowerMsgCallback iPowerMsgCallback, final Object... objArr) {
        int i2;
        final boolean z;
        MsgLog.i(TAG, "subscribe >", str, "biz:", Integer.valueOf(i), "biztag:", str4, str2);
        int iCanSubscribe = StateManager.canSubscribe(i, str, str4, str2);
        if (1000 != iCanSubscribe) {
            MsgLog.e(TAG, Integer.valueOf(i), "subscribe:", str, "biztag:", str4, str2, "error in states", Integer.valueOf(iCanSubscribe));
            invoke(iCanSubscribe, null, iPowerMsgCallback, objArr);
            return;
        }
        int remoteInt = ConfigManager.getRemoteInt(Constant.PUSH_ASIDE_PULL_DURATION, 3);
        int msgFetchMode = BizManager.getMsgFetchMode("" + i, str);
        int remoteInt2 = ConfigManager.getRemoteInt(Constant.CONF_PULL_TYPE, -1);
        if (msgFetchMode != 4 && remoteInt2 > 0) {
            msgFetchMode = remoteInt2;
        }
        if (PullManager.Mode3Or5(msgFetchMode)) {
            i2 = 1;
        } else {
            i2 = 1;
            remoteInt = ConfigManager.getRemoteInt(Constant.PULL_DURATION, 1);
        }
        int i3 = remoteInt;
        if (i2 != msgFetchMode) {
            invoke(1000, null, iPowerMsgCallback, objArr);
            Integer numValueOf = Integer.valueOf(i);
            Object[] objArr2 = new Object[5];
            objArr2[0] = "subscribe >";
            objArr2[i2] = 1000;
            objArr2[2] = str;
            objArr2[3] = "biz:";
            objArr2[4] = numValueOf;
            MsgLog.i(TAG, objArr2);
            z = true;
        } else {
            z = false;
        }
        int i4 = msgFetchMode;
        if (this.subscribeManager.subscribe(i, str, str2, str3, str4, i4, i3, new IResultCallback() { // from class: com.taobao.tao.powermsg.PowerMsgRouter.6
            @Override // com.taobao.tao.messagekit.core.model.IResultCallback
            public void onResult(int i5, Map<String, Object> map) {
                if (map != null && (map.get("data") instanceof BodyV1.Subscribe)) {
                    BodyV1.Subscribe subscribe = (BodyV1.Subscribe) map.get("data");
                    PowerMsgRouter.this.pullManager.setPullType(i, str, str4, subscribe.role, subscribe.period);
                }
                if (z) {
                    return;
                }
                PowerMsgRouter.invoke(i5, map, iPowerMsgCallback, objArr);
                MsgLog.i(PowerMsgRouter.TAG, "subscribe remote >", Integer.valueOf(i5), str, "biz:", Integer.valueOf(i));
            }
        }) == i2) {
            this.pullManager.setPullType(i, str, str4, i4, i3);
        }
    }

    @Override // com.taobao.tao.powermsg.common.IPowerMsgService
    @Deprecated
    public void subscribeDirectly(int i, @NonNull String str, String str2, String str3, @Nullable IPowerMsgCallback iPowerMsgCallback, Object... objArr) {
        MsgLog.i(TAG, "force subscribe >", str, "biz:", Integer.valueOf(i));
        invoke(-3005, null, iPowerMsgCallback, objArr);
    }

    @Override // com.taobao.tao.powermsg.common.IPowerMsgService
    public void unSubscribe(final int i, @NonNull final String str, @Nullable String str2, String str3, String str4, @Nullable final IPowerMsgCallback iPowerMsgCallback, final Object... objArr) {
        MsgLog.i(TAG, "unSubscribe >", str, "biz:", Integer.valueOf(i), "biztag:", str4, str2);
        if (!StateManager.canUnSubscribe(i, str, str4, str2)) {
            MsgLog.e(TAG, Integer.valueOf(i), "unSubscribe:", str, "biztag:", str4, str2, "biztag not bind");
            invoke(-3005, null, iPowerMsgCallback, objArr);
        } else {
            Pair<Integer, Integer> roleAPeriod = StateManager.getRoleAPeriod(str, str4);
            if (this.subscribeManager.unSubscribe(i, str, str2, str3, str4, ((Integer) roleAPeriod.a).intValue(), ((Integer) roleAPeriod.b).intValue(), new IResultCallback() { // from class: com.taobao.tao.powermsg.PowerMsgRouter.7
                @Override // com.taobao.tao.messagekit.core.model.IResultCallback
                public void onResult(int i2, Map<String, Object> map) {
                    PowerMsgRouter.invoke(i2, map, iPowerMsgCallback, objArr);
                    MsgLog.i(PowerMsgRouter.TAG, "unSubscribe >", Integer.valueOf(i2), str, "biz:", Integer.valueOf(i));
                }
            }) == 1) {
                this.pullManager.setPullType(i, str, str4, 1, 1);
            }
        }
    }

    public void report(int i, @Nullable BaseMessage baseMessage, int i2, int i3, @Nullable String str) {
        if (baseMessage == null) {
            return;
        }
        Package r1 = new Package(new Report(baseMessage, i2, Utils.getBizTag(baseMessage), i3));
        ((BaseMessage) r1.msg).bizCode = i;
        if (!TextUtils.isEmpty(str)) {
            ((BaseMessage) r1.msg).header.messageId = str;
        }
        l.f(r1).subscribe(MsgRouter.getInstance().getUpStream());
        MsgLog.i(TAG, "reportMessage >");
        MsgLog.d(TAG, r1);
    }

    @Override // com.taobao.tao.powermsg.common.IPowerMsgService
    public void unSubscribe(int i, @NonNull String str, String str2, String str3, @Nullable IPowerMsgCallback iPowerMsgCallback, Object... objArr) {
        unSubscribe(i, str, null, str2, str3, iPowerMsgCallback, objArr);
    }

    @Override // com.taobao.tao.powermsg.common.IPowerMsgService
    public void subscribe(int i, @NonNull String str, String str2, String str3, @Nullable IPowerMsgCallback iPowerMsgCallback, Object... objArr) {
        subscribe(i, str, null, str2, str3, iPowerMsgCallback, objArr);
    }
}
