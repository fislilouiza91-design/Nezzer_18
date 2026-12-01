package com.taobao.tao.messagekit.base.network;

import com.taobao.tao.messagekit.base.MsgRouter;
import com.taobao.tao.messagekit.base.ResponseManager;
import com.taobao.tao.messagekit.base.model.BaseConnection;
import com.taobao.tao.messagekit.core.Contants.Constant;
import com.taobao.tao.messagekit.core.model.Ack;
import com.taobao.tao.messagekit.core.model.IResultCallback;
import com.taobao.tao.messagekit.core.model.Package;
import com.taobao.tao.messagekit.core.utils.MsgLog;
import com.taobao.tao.messagekit.core.utils.MsgMonitor;
import cv1.a;
import io.reactivex.internal.functions.Functions;
import io.reactivex.internal.operators.observable.ObservableCreate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import uu1.l;
import uu1.m;
import uu1.n;
import yu1.g;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class MtopConnection extends BaseConnection<Map<String, Object>, byte[]> {
    public static final String KEY_API = "api";
    public static final String KEY_DATA = "data";
    public static final String KEY_DID = "did";
    public static final String KEY_ID = "id";
    public static final String KEY_REQ_MODE = "req";
    public static final String KEY_RESULT = "result";
    public static final String KEY_TIMEOUT = "timeout";
    public static final String KEY_VERSION = "version";
    public static final String REQ_MODE_GET = "get";
    public static final String REQ_MODE_POST = "post";
    protected static final String TAG = "MtopConnection";
    private g<Map<String, Object>> mNext = new g<Map<String, Object>>() { // from class: com.taobao.tao.messagekit.base.network.MtopConnection.4
        @Override // yu1.g
        public void accept(final Map<String, Object> map) throws Exception {
            MsgLog.i(MtopConnection.TAG, "send data map:", Integer.valueOf(map.size()));
            MtopConnection.this.request(map, new IResultCallback() { // from class: com.taobao.tao.messagekit.base.network.MtopConnection.4.1
                @Override // com.taobao.tao.messagekit.core.model.IResultCallback
                public void onResult(int i, Map<String, Object> map2) {
                    HashMap map3 = new HashMap();
                    map3.put(Constant.KEY_MQTT_TYPE, map.get(Constant.KEY_MQTT_TYPE));
                    map3.put(Constant.KEY_MSG_TYPE, map.get(Constant.KEY_MSG_TYPE));
                    map3.put(Constant.KEY_SUBTYPE, map.get(Constant.KEY_SUBTYPE));
                    if (map2 != null) {
                        map3.put("data", map2.get(MtopConnection.KEY_RESULT));
                        map3.put("context", map2.get("context"));
                        map3.put(Constant.KEY_RE_MSG, map2.get(Constant.KEY_RE_MSG));
                    }
                    MtopConnection.this.onResponse((String) map.get("id"), i, map3);
                }
            });
        }
    };

    public MtopConnection() {
        this.type = 1;
    }

    public static /* synthetic */ int access$204(MtopConnection mtopConnection) {
        int i = mtopConnection.status + 1;
        mtopConnection.status = i;
        return i;
    }

    @Override // com.taobao.tao.messagekit.base.model.BaseConnection
    public void onResponse(final String str, final int i, final Map<String, Object> map) {
        MsgLog.i(TAG, "type:", Integer.valueOf(this.type), str, "response:", Integer.valueOf(i), "service:", map != null ? map.get(Constant.KEY_SERVICE) : null);
        new ObservableCreate(new n<ResponseManager.ResponseObserver>() { // from class: com.taobao.tao.messagekit.base.network.MtopConnection.3
            @Override // uu1.n
            public void subscribe(m<ResponseManager.ResponseObserver> mVar) throws Exception {
                ResponseManager responseManager = MsgRouter.getInstance().getResponseManager();
                String str2 = str;
                ResponseManager.ResponseObserver responseObserverPop = responseManager.pop(str2, str2);
                if (responseObserverPop != null) {
                    mVar.onNext(responseObserverPop);
                }
                mVar.onComplete();
            }
        }).i(new g<ResponseManager.ResponseObserver>() { // from class: com.taobao.tao.messagekit.base.network.MtopConnection.2
            @Override // yu1.g
            public void accept(ResponseManager.ResponseObserver responseObserver) throws Exception {
                if (responseObserver == null) {
                    return;
                }
                MtopConnection mtopConnection = MtopConnection.this;
                int i2 = i;
                Map map2 = map;
                int iTransCode = mtopConnection.transCode(i2, (String) (map2 != null ? map2.get(Constant.KEY_RE_MSG) : null));
                Ack ackConvertResponse = MtopConnection.this.getConverter2Msg().convertResponse(iTransCode, map);
                if (ackConvertResponse == null) {
                    ackConvertResponse = Ack.create();
                }
                ackConvertResponse.setStatus(iTransCode);
                ackConvertResponse.setID(str);
                Package r2 = new Package(ackConvertResponse);
                r2.dataId = str;
                Map map3 = map;
                r2.context = map3 != null ? map3.get("context") : null;
                l.f(r2).subscribe(responseObserver);
                if (-30000 == iTransCode || 1000 == iTransCode) {
                    ((BaseConnection) MtopConnection.this).status = 0;
                    MsgMonitor.commitSuccess(Constant.Monitor.MODULE, Constant.Monitor.ACCS_RATE);
                    return;
                }
                if (((BaseConnection) MtopConnection.this).status < 3) {
                    MtopConnection.access$204(MtopConnection.this);
                }
                MsgMonitor.commitFail(Constant.Monitor.MODULE, Constant.Monitor.ACCS_RATE, "" + i, null);
            }
        }, Functions.e, Functions.c);
    }

    public abstract void request(Map<String, Object> map, IResultCallback iResultCallback);

    @Override // com.taobao.tao.messagekit.base.model.BaseConnection
    public void send(Package r3) {
        MsgRouter.getInstance().getResponseManager().record(r3.msg.getID(), r3);
        if (getConverter2Data() != null) {
            l.f(new ArrayList<Package>(r3) { // from class: com.taobao.tao.messagekit.base.network.MtopConnection.1
                final /* synthetic */ Package val$p;

                {
                    this.val$p = r3;
                    add(r3);
                }
            }).k(a.b).b(getConverter2Data()).h(this.mNext);
        }
    }

    @Override // com.taobao.tao.messagekit.base.model.BaseConnection
    public int transCode(int i, String str) {
        if ("SUCCESS".equalsIgnoreCase(str)) {
            return 1000;
        }
        if ("ANDROID_SYS_MTOP_APICALL_ASYNC_TIMEOUT".equalsIgnoreCase(str) || -202 == i) {
            return -3001;
        }
        if ("ANDROID_SYS_API_FLOW_LIMIT_LOCKED".equalsIgnoreCase(str) || String.valueOf(4001).equals(str)) {
            return 4001;
        }
        if ("ANDROID_SYS_NETWORK_ERROR".equalsIgnoreCase(str)) {
            return -3004;
        }
        try {
            return Integer.parseInt(str);
        } catch (Exception unused) {
            MsgLog.e(TAG, "transCode", Integer.valueOf(i), str);
            return 2000;
        }
    }
}
