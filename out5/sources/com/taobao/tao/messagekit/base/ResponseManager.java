package com.taobao.tao.messagekit.base;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.taobao.tao.messagekit.core.model.Ack;
import com.taobao.tao.messagekit.core.model.Package;
import com.taobao.tao.messagekit.core.utils.MsgLog;
import com.taobao.tao.messagekit.core.utils.MsgMonitor;
import cv1.a;
import io.reactivex.disposables.b;
import io.reactivex.internal.operators.observable.ObservableTimer;
import io.reactivex.internal.operators.observable.e;
import io.reactivex.internal.operators.observable.j;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;
import uu1.l;
import uu1.q;
import uu1.r;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class ResponseManager {
    private static final String TAG = "ResponseManager";
    private HashMap<String, HashMap<String, ResponseObserver>> responses = new HashMap<>();

    public static class ResponseObserver implements q<Package> {
        public Package item;
        public b subscription;

        public ResponseObserver(Package r1) {
            this.item = r1;
        }

        private void endUp(Package r5) {
            b bVar = this.subscription;
            if (bVar != null) {
                bVar.dispose();
            }
            l.f(r5).subscribe(MsgRouter.getInstance().getControlStream());
            long jCurrentTimeMillis = System.currentTimeMillis();
            Package r6 = this.item;
            r6.netTime = jCurrentTimeMillis - r6.netTime;
            r6.alongTime = jCurrentTimeMillis - r6.msg.createTime();
            MsgMonitor.commitMonitor(this.item);
        }

        @Override // uu1.q
        public void onComplete() {
        }

        @Override // uu1.q
        public void onError(Throwable th) {
            ResponseManager responseManager = MsgRouter.getInstance().getResponseManager();
            Package r0 = this.item;
            if (responseManager.pop(r0.dataId, r0.msg.getID()) != null) {
                Package r5 = new Package(this.item);
                Ack ack = new Ack(this.item.msg);
                ack.setStatus(-3001);
                r5.msg = ack;
                l.f(r5).subscribe(MsgRouter.getInstance().getControlStream());
                MsgLog.d(ResponseManager.TAG, "timeout:", Integer.valueOf(ack.statusCode()), "topic:", ack.topic());
            }
        }

        @Override // uu1.q
        public void onSubscribe(b bVar) {
            this.subscription = bVar;
        }

        @Override // uu1.q
        public void onNext(Package r7) {
            if (r7 == null) {
                return;
            }
            Ack ack = (Ack) r7.msg;
            int iStatusCode = ack.statusCode();
            if (iStatusCode != -30000) {
                if (iStatusCode != 1000) {
                    MsgRouter.getInstance().getResponseManager().pop(r7.dataId, r7.msg.getID());
                    endUp(r7);
                } else {
                    this.item.packTime += r7.packTime;
                    l.f(r7).subscribe(MsgRouter.getInstance().getControlStream());
                    endUp(r7);
                }
            } else if (!ack.needACK()) {
                ack.setStatus(1000);
                MsgRouter.getInstance().getResponseManager().pop(r7.dataId, r7.msg.getID());
                endUp(r7);
            }
            MsgLog.d(ResponseManager.TAG, "dataId:", r7.dataId, "msgId:", ack.getID(), "status:", Integer.valueOf(ack.statusCode()), "topic:", ack.topic());
        }
    }

    @NonNull
    public synchronized ArrayList<ResponseObserver> get(@NonNull String str) {
        HashMap<String, ResponseObserver> map;
        try {
            map = this.responses.get(str);
        } catch (Throwable th) {
            throw th;
        }
        return map != null ? new ArrayList<>(map.values()) : new ArrayList<>(0);
    }

    @Nullable
    public synchronized ResponseObserver pop(@Nullable String str, @NonNull String str2) {
        MsgLog.d(TAG, "pop:", str, "msgId:", str2);
        if (TextUtils.isEmpty(str)) {
            Iterator<HashMap<String, ResponseObserver>> it = this.responses.values().iterator();
            while (it.hasNext()) {
                ResponseObserver responseObserverRemove = it.next().remove(str2);
                if (responseObserverRemove != null) {
                    return responseObserverRemove;
                }
            }
        } else {
            HashMap<String, ResponseObserver> map = this.responses.get(str);
            if (map != null) {
                return map.remove(str2);
            }
        }
        return null;
    }

    public synchronized void record(@NonNull String str, @NonNull Package r12) {
        b bVar;
        try {
            String id = r12.msg.getID();
            HashMap<String, ResponseObserver> map = this.responses.get(str);
            if (map == null) {
                HashMap<String, HashMap<String, ResponseObserver>> map2 = this.responses;
                HashMap<String, ResponseObserver> map3 = new HashMap<>();
                map2.put(str, map3);
                map = map3;
            }
            ResponseObserver responseObserver = new ResponseObserver(r12);
            j jVarD = l.d(new Exception());
            long j = r12.timeout;
            TimeUnit timeUnit = TimeUnit.SECONDS;
            r rVar = a.a;
            io.reactivex.internal.functions.a.b(timeUnit, "unit is null");
            io.reactivex.internal.functions.a.b(rVar, "scheduler is null");
            new e(jVarD, new ObservableTimer(Math.max(j, 0L), rVar)).subscribe(responseObserver);
            ResponseObserver responseObserverPut = map.put(id, responseObserver);
            if (responseObserverPut != null && (bVar = responseObserverPut.subscription) != null) {
                bVar.dispose();
            }
            MsgLog.d(TAG, "record:", str, "msgId:", r12.msg.getID(), "topic:", r12.msg.topic());
        } catch (Throwable th) {
            throw th;
        }
    }

    @NonNull
    public synchronized ArrayList<ResponseObserver> pop(@NonNull String str) {
        HashMap<String, ResponseObserver> mapRemove;
        try {
            mapRemove = this.responses.remove(str);
            MsgLog.d(TAG, "pop:", str);
        } catch (Throwable th) {
            throw th;
        }
        return mapRemove != null ? new ArrayList<>(mapRemove.values()) : new ArrayList<>(0);
    }
}
