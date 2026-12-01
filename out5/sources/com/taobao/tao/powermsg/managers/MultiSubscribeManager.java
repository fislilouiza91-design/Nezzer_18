package com.taobao.tao.powermsg.managers;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.taobao.powermsg.common.protocol.body.nano.BodyV1;
import com.taobao.process.interaction.utils.MonitorContants;
import com.taobao.tao.messagekit.base.MsgRouter;
import com.taobao.tao.messagekit.base.Utils;
import com.taobao.tao.messagekit.base.monitor.MonitorManager;
import com.taobao.tao.messagekit.core.model.BaseMessage;
import com.taobao.tao.messagekit.core.model.IResultCallback;
import com.taobao.tao.messagekit.core.model.Package;
import com.taobao.tao.messagekit.core.utils.MsgLog;
import com.taobao.tao.messagekit.core.utils.MsgMonitor;
import com.taobao.tao.powermsg.Constant;
import com.taobao.tao.powermsg.model.ReportInfo;
import com.taobao.tao.powermsg.model.SubMessage;
import cv1.a;
import io.reactivex.disposables.b;
import io.reactivex.internal.operators.observable.h;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import uu1.l;
import yu1.g;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class MultiSubscribeManager {
    public static final int STATUS_SUBSCRIBE = 2;
    public static final int STATUS_SUBSCRIBE_PENDING = 3;
    public static final int STATUS_UNSUBSCRIBE = 0;
    public static final int STATUS_UNSUBSCRIBE_PENDING = 1;
    private static final String TAG = "MultiSubscribeManager";
    private final Object mLock = new Object();
    private HashMap<String, Long> monitorSubscribe = new HashMap<>();

    public static class SubscribeCallback {
        public IResultCallback callback;
        public String channel;
    }

    public static boolean invoke(int i, @Nullable Map<String, Object> map, @Nullable ArrayList<SubscribeCallback> arrayList) {
        if (arrayList != null) {
            try {
                for (SubscribeCallback subscribeCallback : arrayList) {
                    Utils.invokeCallback(i, map, subscribeCallback.callback);
                    MsgLog.i(TAG, subscribeCallback.channel, "invoke callback", Integer.valueOf(i));
                }
                return true;
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return false;
    }

    public int subscribe(final int i, @NonNull final String str, @Nullable String str2, final String str3, @Nullable final String str4, final int i2, final int i3, @Nullable final IResultCallback iResultCallback) {
        String str5 = TextUtils.isEmpty(str2) ? "_default" : str2;
        final String strSafeBizTag = com.taobao.tao.powermsg.Utils.safeBizTag(str4);
        MsgLog.i(TAG, Integer.valueOf(i), "subscribe:", str, "biztag:", strSafeBizTag, "channel:", str5);
        synchronized (this.mLock) {
            try {
                StateManager.SubscribeItem subscribeItemPutSubItem = StateManager.putSubItem(str, strSafeBizTag, str4);
                int i4 = subscribeItemPutSubItem.status;
                if (2 == i4) {
                    subscribeItemPutSubItem.bind.put(StateManager.SubscribeItem.key(i, str5), MonitorContants.IpcTypeBind);
                    MsgLog.i(TAG, Integer.valueOf(i), "subscribe:", str, "biztag:", strSafeBizTag, str5, "return subscribed");
                    Utils.invokeCallback(1000, null, iResultCallback);
                    return 0;
                }
                if (1 == i4) {
                    SubscribeCallback subscribeCallback = new SubscribeCallback();
                    subscribeCallback.channel = str5;
                    final String str6 = str5;
                    subscribeCallback.callback = new IResultCallback() { // from class: com.taobao.tao.powermsg.managers.MultiSubscribeManager.1
                        @Override // com.taobao.tao.messagekit.core.model.IResultCallback
                        public void onResult(int i5, Map<String, Object> map) {
                            MultiSubscribeManager.this.subscribe(i, str, str6, str3, str4, i2, i3, iResultCallback);
                        }
                    };
                    subscribeItemPutSubItem.unSubCall.add(subscribeCallback);
                    MsgLog.d(TAG, Integer.valueOf(i), "subscribe:", str, "biztag:", strSafeBizTag, str6, "wait unSubscribe " + subscribeItemPutSubItem.unSubCall.size());
                    return 0;
                }
                final String str7 = str5;
                subscribeItemPutSubItem.bind.put(StateManager.SubscribeItem.key(i, str7), MonitorContants.IpcTypeBind);
                SubscribeCallback subscribeCallback2 = new SubscribeCallback();
                subscribeCallback2.channel = str7;
                subscribeCallback2.callback = iResultCallback;
                subscribeItemPutSubItem.subCall.add(subscribeCallback2);
                MsgLog.d(TAG, Integer.valueOf(i), "subscribe:", str, "biztag:", strSafeBizTag, str7, "add waiting list : " + subscribeItemPutSubItem.subCall.size());
                if (subscribeItemPutSubItem.status != 3) {
                    subscribeItemPutSubItem.status = 3;
                    final SubMessage subMessageCreate = SubMessage.create();
                    subMessageCreate.msgType = 8;
                    subMessageCreate.header.topic = str;
                    subMessageCreate.bizCode = i;
                    subMessageCreate.setFrom(str3);
                    subMessageCreate.setBizTag(str4);
                    BodyV1.Subscribe subscribe = subMessageCreate.body;
                    subscribe.role = i2;
                    subscribe.period = i3;
                    subMessageCreate.ext = "" + subMessageCreate.createTime;
                    this.monitorSubscribe.put("" + i + str, Long.valueOf(subMessageCreate.createTime));
                    final Package r2 = new Package(subMessageCreate);
                    new h(l.f(r2).g(a.a), new g<b>() { // from class: com.taobao.tao.powermsg.managers.MultiSubscribeManager.2
                        @Override // yu1.g
                        public void accept(b bVar) throws Exception {
                            MsgRouter.getInstance().getCallbackManager().register(((BaseMessage) r2.msg).header.messageId, new IResultCallback() { // from class: com.taobao.tao.powermsg.managers.MultiSubscribeManager.2.1
                                @Override // com.taobao.tao.messagekit.core.model.IResultCallback
                                public void onResult(int i5, Map<String, Object> map) {
                                    ArrayList arrayList = new ArrayList(3);
                                    synchronized (MultiSubscribeManager.this.mLock) {
                                        try {
                                            AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                                            StateManager.SubscribeItem subItem = StateManager.getSubItem(str, strSafeBizTag);
                                            if (subItem != null) {
                                                if (i5 == 1000) {
                                                    subItem.status = 2;
                                                } else {
                                                    subItem.status = 0;
                                                    AnonymousClass2 anonymousClass3 = AnonymousClass2.this;
                                                    if (1 == i2) {
                                                        StateManager.removeSubItem(str, strSafeBizTag);
                                                    }
                                                }
                                                Iterator<SubscribeCallback> it = subItem.subCall.iterator();
                                                while (it.hasNext()) {
                                                    arrayList.add(it.next());
                                                }
                                                subItem.subCall.clear();
                                            }
                                            Integer numValueOf = Integer.valueOf(i);
                                            AnonymousClass2 anonymousClass4 = AnonymousClass2.this;
                                            MsgLog.i(MultiSubscribeManager.TAG, numValueOf, "subscribe:", str, "biztag:", strSafeBizTag, "channel:", str7, "response: ", Integer.valueOf(i5));
                                        } catch (Throwable th) {
                                            throw th;
                                        }
                                    }
                                    String strGenerateMonitorId = MonitorManager.generateMonitorId(null, null);
                                    AnonymousClass2 anonymousClass5 = AnonymousClass2.this;
                                    ReportInfo reportInfo = new ReportInfo(strGenerateMonitorId, 3, i, str, str4, i5, i2);
                                    reportInfo.serverTime = subMessageCreate.createTime;
                                    MonitorManager.record(reportInfo, com.taobao.tao.powermsg.Utils.getMonitorReportDefaultTime(), false);
                                    if (i5 == 1000) {
                                        MsgMonitor.commitSuccess(Constant.MONITOR_MODULE, Constant.MONITOR_SUBSCRIBE_RATE);
                                    } else {
                                        MsgMonitor.commitFail(Constant.MONITOR_MODULE, Constant.MONITOR_SUBSCRIBE_RATE, "" + i5, null);
                                    }
                                    MultiSubscribeManager.invoke(i5, map, arrayList);
                                }
                            });
                        }
                    }).subscribe(MsgRouter.getInstance().getUpStream());
                }
                return 1;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public int unSubscribe(final int i, @NonNull final String str, String str2, final String str3, final String str4, final int i2, final int i3, @Nullable final IResultCallback iResultCallback) {
        String str5 = TextUtils.isEmpty(str2) ? "_default" : str2;
        final String strSafeBizTag = com.taobao.tao.powermsg.Utils.safeBizTag(str4);
        MsgLog.i(TAG, Integer.valueOf(i), "unSubscribe:", str, "biztag:", strSafeBizTag, "channel:", str5);
        synchronized (this.mLock) {
            try {
                StateManager.SubscribeItem subscribeItemPutSubItem = StateManager.putSubItem(str, strSafeBizTag, str4);
                subscribeItemPutSubItem.bind.remove(StateManager.SubscribeItem.key(i, str5));
                if (subscribeItemPutSubItem.status != 1 && subscribeItemPutSubItem.bind.size() > 0) {
                    MsgLog.i(TAG, Integer.valueOf(i), "unSubscribe:", str, "biztag:", strSafeBizTag, str5, "although has bind :", Integer.valueOf(subscribeItemPutSubItem.bind.size()));
                    Utils.invokeCallback(1000, null, iResultCallback);
                    return 0;
                }
                if (3 == subscribeItemPutSubItem.status) {
                    SubscribeCallback subscribeCallback = new SubscribeCallback();
                    subscribeCallback.channel = str5;
                    final String str6 = str5;
                    subscribeCallback.callback = new IResultCallback() { // from class: com.taobao.tao.powermsg.managers.MultiSubscribeManager.3
                        @Override // com.taobao.tao.messagekit.core.model.IResultCallback
                        public void onResult(int i4, Map<String, Object> map) {
                            MultiSubscribeManager.this.unSubscribe(i, str, str6, str3, str4, i2, i3, iResultCallback);
                        }
                    };
                    subscribeItemPutSubItem.subCall.add(subscribeCallback);
                    MsgLog.d(TAG, Integer.valueOf(i), "unSubscribe:", str, "biztag:", strSafeBizTag, str6, "wait unSubscribe " + subscribeItemPutSubItem.subCall.size());
                    return 1;
                }
                final String str7 = str5;
                SubscribeCallback subscribeCallback2 = new SubscribeCallback();
                subscribeCallback2.channel = str7;
                subscribeCallback2.callback = iResultCallback;
                subscribeItemPutSubItem.unSubCall.add(subscribeCallback2);
                MsgLog.d(TAG, Integer.valueOf(i), "unSubscribe:", str, "biztag:", strSafeBizTag, str7, "add waiting list : " + subscribeItemPutSubItem.unSubCall.size());
                if (subscribeItemPutSubItem.status != 1) {
                    subscribeItemPutSubItem.status = 1;
                    Long lPut = this.monitorSubscribe.put("" + i + str, 0L);
                    if (lPut != null && lPut.longValue() > 0) {
                        MsgMonitor.commitStat(Constant.MONITOR_MODULE, Constant.MONITOR_SUBSCRIBE_DURATION, new androidx.collection.a<String, String>(i) { // from class: com.taobao.tao.powermsg.managers.MultiSubscribeManager.4
                            final /* synthetic */ int val$bizCode;

                            {
                                this.val$bizCode = i;
                                put(Constant.D_BIZ, "" + i);
                            }
                        }, new androidx.collection.a<String, Double>(lPut) { // from class: com.taobao.tao.powermsg.managers.MultiSubscribeManager.5
                            final /* synthetic */ Long val$end;

                            {
                                this.val$end = lPut;
                                put(Constant.M_DURATION, Double.valueOf(System.currentTimeMillis() - lPut.longValue()));
                            }
                        });
                    }
                    final SubMessage subMessageCreate = SubMessage.create();
                    subMessageCreate.msgType = 10;
                    subMessageCreate.header.topic = str;
                    subMessageCreate.bizCode = i;
                    subMessageCreate.ext = "" + lPut;
                    subMessageCreate.setFrom(str3);
                    BodyV1.Subscribe subscribe = subMessageCreate.body;
                    subscribe.role = i2;
                    subscribe.period = i3;
                    subMessageCreate.setBizTag(str4);
                    final Package r2 = new Package(subMessageCreate);
                    new h(l.f(r2).g(a.a), new g<b>() { // from class: com.taobao.tao.powermsg.managers.MultiSubscribeManager.6
                        @Override // yu1.g
                        public void accept(b bVar) throws Exception {
                            MsgRouter.getInstance().getCallbackManager().register(((BaseMessage) r2.msg).header.messageId, new IResultCallback() { // from class: com.taobao.tao.powermsg.managers.MultiSubscribeManager.6.1
                                @Override // com.taobao.tao.messagekit.core.model.IResultCallback
                                public void onResult(int i4, Map<String, Object> map) {
                                    ArrayList arrayList = new ArrayList(3);
                                    synchronized (MultiSubscribeManager.this.mLock) {
                                        try {
                                            AnonymousClass6 anonymousClass6 = AnonymousClass6.this;
                                            StateManager.SubscribeItem subItem = StateManager.getSubItem(str, strSafeBizTag);
                                            if (subItem != null) {
                                                Iterator<SubscribeCallback> it = subItem.unSubCall.iterator();
                                                while (it.hasNext()) {
                                                    arrayList.add(it.next());
                                                }
                                                subItem.unSubCall.clear();
                                                AnonymousClass6 anonymousClass7 = AnonymousClass6.this;
                                                StateManager.removeSubItem(str, strSafeBizTag);
                                            }
                                            Integer numValueOf = Integer.valueOf(i);
                                            AnonymousClass6 anonymousClass8 = AnonymousClass6.this;
                                            MsgLog.i(MultiSubscribeManager.TAG, numValueOf, "unSubscribe:", str, "biztag:", strSafeBizTag, "channel:", str7, "response: ", Integer.valueOf(i4));
                                        } catch (Throwable th) {
                                            throw th;
                                        }
                                    }
                                    String strGenerateMonitorId = MonitorManager.generateMonitorId(null, null);
                                    AnonymousClass6 anonymousClass9 = AnonymousClass6.this;
                                    ReportInfo reportInfo = new ReportInfo(strGenerateMonitorId, 4, i, str, str4, i4, i2);
                                    reportInfo.serverTime = subMessageCreate.createTime;
                                    MonitorManager.record(reportInfo, com.taobao.tao.powermsg.Utils.getMonitorReportDefaultTime(), false);
                                    if (i4 == 1000) {
                                        MsgMonitor.commitSuccess(Constant.MONITOR_MODULE, Constant.MONITOR_UNSUBSCRIBE_RATE);
                                    } else {
                                        MsgMonitor.commitFail(Constant.MONITOR_MODULE, Constant.MONITOR_UNSUBSCRIBE_RATE, "" + i4, null);
                                    }
                                    MultiSubscribeManager.invoke(i4, map, arrayList);
                                }
                            });
                        }
                    }).subscribe(MsgRouter.getInstance().getUpStream());
                }
                return 1;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
