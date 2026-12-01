package com.taobao.tao.messagekit.base;

import com.taobao.tao.messagekit.base.monitor.MonitorManager;
import com.taobao.tao.messagekit.base.network.NetworkManager;
import com.taobao.tao.messagekit.core.Contants.Constant;
import com.taobao.tao.messagekit.core.model.Ack;
import com.taobao.tao.messagekit.core.model.Package;
import com.taobao.tao.messagekit.core.model.Pipe;
import com.taobao.tao.messagekit.core.utils.MsgLog;
import com.taobao.tao.messagekit.core.utils.MsgMonitor;
import cv1.a;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import uu1.e;
import uu1.r;
import yu1.i;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class MsgRouter {
    private static final String TAG = "MsgRouter";
    private static MsgRouter instance = new MsgRouter();
    private Pipe<Package> mUpStream = new Pipe<>();
    private Pipe<Package> mDownStream = new Pipe<>();
    private Pipe<Package> controlStream = new Pipe<>();
    private ResponseManager responseManager = new ResponseManager();
    private CallbackManager callbackManager = new CallbackManager();
    private MonitorManager monitorManager = new MonitorManager();
    private NetworkManager networkManager = new NetworkManager();
    private AtomicBoolean inited = new AtomicBoolean(false);
    private ISendStrategy mSendStrategy = new ISendStrategy() { // from class: com.taobao.tao.messagekit.base.MsgRouter.4
        @Override // com.taobao.tao.messagekit.base.MsgRouter.ISendStrategy
        public e<Package> onSend(e<Package> eVar) {
            return eVar;
        }
    };
    private IResponseStrategy mResponseStrategy = new IResponseStrategy() { // from class: com.taobao.tao.messagekit.base.MsgRouter.5
        @Override // com.taobao.tao.messagekit.base.MsgRouter.IResponseStrategy
        public e<Package> onResponse(e<Package> eVar) {
            return eVar;
        }
    };

    public interface IResponseStrategy {
        e<Package> onResponse(e<Package> eVar);
    }

    public interface ISendStrategy {
        e<Package> onSend(e<Package> eVar);
    }

    public static MsgRouter getInstance() {
        return instance;
    }

    public CallbackManager getCallbackManager() {
        return this.callbackManager;
    }

    public Pipe<Package> getControlStream() {
        return this.controlStream;
    }

    public Pipe<Package> getDownStream() {
        return this.mDownStream;
    }

    public MonitorManager getMonitorManager() {
        return this.monitorManager;
    }

    public NetworkManager getNetworkManager() {
        return this.networkManager;
    }

    public ResponseManager getResponseManager() {
        return this.responseManager;
    }

    public Pipe<Package> getUpStream() {
        return this.mUpStream;
    }

    public void onInitialized() {
        if (!this.inited.compareAndSet(false, true)) {
            MsgLog.e(TAG, "already initialized >>>");
            return;
        }
        MsgLog.i(TAG, "onInitialized >>>");
        ISendStrategy iSendStrategy = this.mSendStrategy;
        e<Package> observable = this.mUpStream.getObservable();
        r rVar = a.a;
        iSendStrategy.onSend(observable.d(rVar)).a(getNetworkManager());
        this.mResponseStrategy.onResponse(new io.reactivex.internal.operators.flowable.e(this.controlStream.getObservable().d(rVar), new i<Package>() { // from class: com.taobao.tao.messagekit.base.MsgRouter.1
            @Override // yu1.i
            public boolean test(Package r1) throws Exception {
                return r1.msg instanceof Ack;
            }
        })).a(getCallbackManager());
        MsgMonitor.register(Constant.Monitor.MODULE, Constant.Monitor.MSG_DURATION, new ArrayList<String>() { // from class: com.taobao.tao.messagekit.base.MsgRouter.2
            {
                add(Constant.Monitor.D_BIZ);
                add(Constant.Monitor.D_DUP);
                add(Constant.Monitor.D_MQTT);
                add(Constant.Monitor.D_TYPE);
                add(Constant.Monitor.D_SUB);
                add(Constant.Monitor.D_TOPIC);
            }
        }, new ArrayList<String>() { // from class: com.taobao.tao.messagekit.base.MsgRouter.3
            {
                add(Constant.Monitor.M_FLOW);
                add(Constant.Monitor.M_NET);
                add(Constant.Monitor.M_PACK);
            }
        });
        this.monitorManager.start();
    }

    public void setResponseStrategy(IResponseStrategy iResponseStrategy) {
        if (iResponseStrategy == null) {
            return;
        }
        this.mResponseStrategy = iResponseStrategy;
    }

    public void setSendStrategy(ISendStrategy iSendStrategy) {
        if (iSendStrategy == null) {
            return;
        }
        this.mSendStrategy = iSendStrategy;
    }
}
