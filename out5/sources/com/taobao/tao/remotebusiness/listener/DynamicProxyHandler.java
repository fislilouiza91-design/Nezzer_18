package com.taobao.tao.remotebusiness.listener;

import com.taobao.tao.remotebusiness.MtopBusiness;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import mtopsdk.mtop.common.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
class DynamicProxyHandler implements InvocationHandler {
    private MtopCacheListenerImpl cacheListener;
    private MtopFinishListenerImpl finishListener;
    private b listener;
    private MtopBusiness mtopBusiness;
    private MtopProgressListenerImpl progressListener;
    private MtopStreamListenerImpl streamListener;

    public DynamicProxyHandler(MtopBusiness mtopBusiness, b bVar) {
        this.finishListener = new MtopFinishListenerImpl(mtopBusiness, bVar);
        this.mtopBusiness = mtopBusiness;
        this.listener = bVar;
    }

    @Override // java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
        String name = method.getName();
        name.getClass();
        switch (name) {
            case "onDataReceived":
            case "onHeader":
                if (this.progressListener == null) {
                    this.progressListener = new MtopProgressListenerImpl(this.mtopBusiness, this.listener);
                }
                return method.invoke(this.progressListener, objArr);
            case "onReceiveData":
            case "onFinish":
                if (this.streamListener == null) {
                    this.streamListener = new MtopStreamListenerImpl(this.mtopBusiness, this.listener);
                }
                return method.invoke(this.streamListener, objArr);
            case "onCached":
                if (this.cacheListener == null) {
                    this.cacheListener = new MtopCacheListenerImpl(this.mtopBusiness, this.listener);
                }
                return method.invoke(this.cacheListener, objArr);
            case "onFinished":
                return method.invoke(this.finishListener, objArr);
            default:
                return null;
        }
    }
}
