package com.taobao.tao.messagekit.base.model;

import androidx.annotation.Nullable;
import com.alibaba.fastjson.serializer.b;
import com.taobao.tao.messagekit.base.MsgRouter;
import com.taobao.tao.messagekit.base.ResponseManager;
import com.taobao.tao.messagekit.core.Contants.Constant;
import com.taobao.tao.messagekit.core.MsgEnvironment;
import com.taobao.tao.messagekit.core.model.Ack;
import com.taobao.tao.messagekit.core.model.Package;
import com.taobao.tao.messagekit.core.utils.MsgLog;
import com.taobao.tao.messagekit.core.utils.MsgMonitor;
import cv1.a;
import io.reactivex.annotations.NonNull;
import io.reactivex.internal.functions.Functions;
import io.reactivex.internal.operators.observable.k;
import io.reactivex.internal.operators.observable.m;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import uu1.l;
import uu1.o;
import uu1.p;
import yu1.g;
import yu1.h;
import yu1.i;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class BaseConnection<T, R> {
    protected static final int BROKEN_LINE = 3;
    public static final String CONNECTION_CODE = "ConnectionCode";
    public static final String CONNECTION_TYPE = "ConnectionType";
    protected static final String TAG = "BaseConnection";
    private Converter2Data<List<Package>, T> converter2Data;
    private Converter2Msg<Received<R>, List<Package>> converter2Msg;
    protected int status;
    protected int type;

    public interface Converter2Data<T, R> extends p<T, R> {
        @Override // uu1.p
        @NonNull
        /* synthetic */ o apply(@NonNull l lVar);
    }

    public interface Converter2Msg<T, R> extends p<T, R> {
        @Override // uu1.p
        @NonNull
        /* synthetic */ o apply(@NonNull l lVar);

        Ack convertResponse(int i, Map<String, Object> map);
    }

    public static class Received<R> {
        public R data;
        public String dataId;
        public int source;
        public String tag;

        public Received(String str, int i, String str2, R r) {
            this.dataId = str;
            this.source = i;
            this.tag = str2;
            this.data = r;
        }
    }

    public boolean available() {
        return this.status < 3;
    }

    public Converter2Data<List<Package>, T> getConverter2Data() {
        if (this.converter2Data != null || !MsgEnvironment.isDebug()) {
            return this.converter2Data;
        }
        throw new Error(b.c(this.type, " not set", new StringBuilder("Converter2Data ")));
    }

    public Converter2Msg<Received<R>, List<Package>> getConverter2Msg() {
        if (this.converter2Msg != null || !MsgEnvironment.isDebug()) {
            return this.converter2Msg;
        }
        throw new Error(b.c(this.type, " not set", new StringBuilder("Converter2Msg ")));
    }

    public void onConnectChanged(int i, @Nullable Map<String, String> map) {
    }

    public void onReceive(Received<R> received) throws Exception {
        if (received == null || getConverter2Msg() == null) {
            if (MsgEnvironment.isDebug()) {
                throw new Error(b.c(this.type, " not set", new StringBuilder("Converter2Msg ")));
            }
            return;
        }
        MsgLog.d(TAG, "receive >>>", received.tag, received.dataId, Integer.valueOf(received.source));
        l<R> lVarE = l.f(received).k(a.a).b(getConverter2Msg()).e(new h<List<Package>, l<Package>>() { // from class: com.taobao.tao.messagekit.base.model.BaseConnection.4
            @Override // yu1.h
            public l<Package> apply(List<Package> list) throws Exception {
                MsgLog.i(BaseConnection.TAG, "parse msgs:", Integer.valueOf(list.size()));
                return new m(list);
            }
        });
        i<Package> iVar = new i<Package>() { // from class: com.taobao.tao.messagekit.base.model.BaseConnection.3
            @Override // yu1.i
            public boolean test(Package r5) throws Exception {
                MsgLog.d(BaseConnection.TAG, r5);
                M m = r5.msg;
                if (m instanceof Ack) {
                    ResponseManager.ResponseObserver responseObserverPop = MsgRouter.getInstance().getResponseManager().pop(null, r5.msg.getID());
                    if (responseObserverPop != null) {
                        r5.context = responseObserverPop.item.context;
                        l.f(r5).subscribe(responseObserverPop);
                    }
                    return false;
                }
                if (m.type() != 3) {
                    return true;
                }
                l.f(r5).subscribe(MsgRouter.getInstance().getControlStream());
                MsgMonitor.commitCount(Constant.Monitor.MODULE, Constant.Monitor.C_CONSUME_SUCCESS, 1.0d);
                return false;
            }
        };
        lVarE.getClass();
        new k(lVarE, iVar).subscribe(MsgRouter.getInstance().getDownStream());
    }

    public void onResponse(final String str, final int i, final Map<String, Object> map) {
        MsgLog.i(TAG, "type:", Integer.valueOf(this.type), str, "response:", Integer.valueOf(i), "service:", map != null ? map.get(Constant.KEY_SERVICE) : null);
        l.f(str).k(a.a).e(new h<String, l<ResponseManager.ResponseObserver>>() { // from class: com.taobao.tao.messagekit.base.model.BaseConnection.2
            @Override // yu1.h
            public l<ResponseManager.ResponseObserver> apply(String str2) throws Exception {
                ArrayList<ResponseManager.ResponseObserver> arrayList = MsgRouter.getInstance().getResponseManager().get(str);
                io.reactivex.internal.functions.a.b(arrayList, "source is null");
                return new m(arrayList);
            }
        }).i(new g<ResponseManager.ResponseObserver>() { // from class: com.taobao.tao.messagekit.base.model.BaseConnection.1
            @Override // yu1.g
            public void accept(ResponseManager.ResponseObserver responseObserver) throws Exception {
                if (responseObserver == null) {
                    return;
                }
                Ack ack = new Ack(responseObserver.item.msg);
                BaseConnection baseConnection = BaseConnection.this;
                int i2 = i;
                Map map2 = map;
                int iTransCode = baseConnection.transCode(i2, (String) (map2 != null ? map2.get(Constant.KEY_RE_MSG) : null));
                ack.setStatus(iTransCode);
                Package r2 = new Package(ack);
                r2.dataId = str;
                r2.context = responseObserver.item.context;
                l.f(r2).subscribe(responseObserver);
                if (-30000 == iTransCode || 1000 == iTransCode) {
                    BaseConnection.this.status = 0;
                    MsgMonitor.commitSuccess(Constant.Monitor.MODULE, Constant.Monitor.ACCS_RATE);
                    return;
                }
                BaseConnection baseConnection2 = BaseConnection.this;
                int i3 = baseConnection2.status;
                if (i3 < 3) {
                    baseConnection2.status = i3 + 1;
                }
                MsgMonitor.commitFail(Constant.Monitor.MODULE, Constant.Monitor.ACCS_RATE, "" + i, null);
            }
        }, Functions.e, Functions.c);
    }

    public abstract void send(Package r1);

    public void setConverter2Data(Converter2Data<List<Package>, T> converter2Data) {
        this.converter2Data = converter2Data;
    }

    public void setConverter2Msg(Converter2Msg<Received<R>, List<Package>> converter2Msg) {
        this.converter2Msg = converter2Msg;
    }

    public abstract int transCode(int i, String str);

    public int type() {
        return this.type;
    }
}
