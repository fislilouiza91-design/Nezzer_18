package com.taobao.tao.messagekit.base.model;

import com.taobao.tao.messagekit.base.MsgRouter;
import com.taobao.tao.messagekit.core.model.Package;
import com.taobao.tao.messagekit.core.utils.MsgLog;
import cv1.a;
import io.reactivex.internal.operators.flowable.e;
import oz1.c;
import yu1.i;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class IMsgRouter {
    private static final String TAG = "IMsgRouter";
    private boolean inited;

    public abstract c<Package> downObserver();

    public void init() {
        if (this.inited) {
            return;
        }
        MsgLog.i(TAG, "init");
        new e(MsgRouter.getInstance().getDownStream().getObservable().d(a.a), new i<Package>() { // from class: com.taobao.tao.messagekit.base.model.IMsgRouter.1
            @Override // yu1.i
            public boolean test(Package r8) throws Exception {
                MsgLog.d(IMsgRouter.TAG, "distribute to:", Integer.valueOf(r8.sysCode), "biz:", Integer.valueOf(r8.msg.bizCode()), "topic:", r8.msg.topic());
                return IMsgRouter.this.returnCode() == r8.sysCode;
            }
        }).subscribe(downObserver());
        this.inited = true;
    }

    public abstract int returnCode();
}
