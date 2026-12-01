package com.taobao.tao.remotebusiness.listener;

import com.taobao.tao.remotebusiness.IRemoteCacheListener;
import com.taobao.tao.remotebusiness.IRemoteProcessListener;
import com.taobao.tao.remotebusiness.MtopBusiness;
import com.taobao.tao.stream.IMtopStreamListener;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import mtopsdk.mtop.common.MtopCallback$MtopCacheListener;
import mtopsdk.mtop.common.MtopCallback$MtopFinishListener;
import mtopsdk.mtop.common.MtopCallback$MtopHeaderListener;
import mtopsdk.mtop.common.MtopCallback$MtopProgressListener;
import mtopsdk.mtop.common.MtopCallback$MtopStreamListener;
import mtopsdk.mtop.common.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class MtopListenerProxyFactory {
    public static b getMtopListenerProxy(MtopBusiness mtopBusiness, b bVar) {
        ArrayList arrayList = new ArrayList();
        if (bVar instanceof IRemoteProcessListener) {
            arrayList.add(MtopCallback$MtopProgressListener.class);
            arrayList.add(MtopCallback$MtopHeaderListener.class);
        }
        if ((bVar instanceof IRemoteCacheListener) || mtopBusiness.mtopProp.useCache) {
            arrayList.add(MtopCallback$MtopCacheListener.class);
        }
        if (bVar instanceof IMtopStreamListener) {
            arrayList.add(MtopCallback$MtopStreamListener.class);
        } else {
            arrayList.add(MtopCallback$MtopFinishListener.class);
        }
        return (b) Proxy.newProxyInstance(b.class.getClassLoader(), (Class[]) arrayList.toArray(new Class[arrayList.size()]), new DynamicProxyHandler(mtopBusiness, bVar));
    }
}
