package com.taobao.tao.remotebusiness;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.braintreepayments.api.c3;
import com.taobao.tao.remotebusiness.handler.HandlerMgr;
import com.taobao.tao.remotebusiness.handler.HandlerParam;
import hx1.a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.mtop.common.b;
import mtopsdk.mtop.domain.MtopRequest;
import mtopsdk.mtop.domain.MtopResponse;
import mtopsdk.mtop.intf.Mtop;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class RequestPool {
    private static final String DEFAULT_BIZINFO = "DEFAULT";
    public static final String TAG = "mtopsdk.RequestPool";
    private Map<String, List<MtopBusiness>> requestPool = new HashMap();
    private Lock lock = new ReentrantLock();

    private String getRequestPoolKey(@NonNull Mtop mtop, @Nullable String str) {
        if (c3.c(str)) {
            str = "DEFAULT";
        }
        return c3.a(mtop.f62234c, str);
    }

    public void addToRequestPool(@NonNull Mtop mtop, @Nullable String str, MtopBusiness mtopBusiness) {
        this.lock.lock();
        try {
            String requestPoolKey = getRequestPoolKey(mtop, str);
            List<MtopBusiness> arrayList = this.requestPool.get(requestPoolKey);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
            }
            arrayList.add(mtopBusiness);
            this.requestPool.put(requestPoolKey, arrayList);
            if (TBSdkLog.h(TBSdkLog.LogEnable.ErrorEnable)) {
                StringBuilder sb2 = new StringBuilder(64);
                sb2.append(requestPoolKey);
                sb2.append(" [addToRequestPool] add mtopBuilder to RequestPool.");
                TBSdkLog.d(TAG, mtopBusiness.getMtopContext() != null ? mtopBusiness.getMtopContext().f55454h : null, sb2.toString());
            }
        } finally {
            this.lock.unlock();
        }
    }

    public void failAllRequest(@NonNull Mtop mtop, @Nullable String str, String str2, String str3) {
        this.lock.lock();
        try {
            String requestPoolKey = getRequestPoolKey(mtop, str);
            List<MtopBusiness> listRemove = this.requestPool.remove(requestPoolKey);
            if (listRemove != null && !listRemove.isEmpty()) {
                if (TBSdkLog.h(TBSdkLog.LogEnable.ErrorEnable)) {
                    StringBuilder sb2 = new StringBuilder(64);
                    sb2.append(requestPoolKey);
                    sb2.append(" [failAllRequest]fail all request,current size=");
                    sb2.append(listRemove.size());
                    TBSdkLog.d(TAG, null, sb2.toString());
                }
                for (MtopBusiness mtopBusiness : listRemove) {
                    MtopRequest mtopRequest = mtopBusiness.request;
                    MtopResponse mtopResponse = mtopRequest != null ? new MtopResponse(mtopRequest.getApiName(), mtopBusiness.request.getVersion(), str2, str3) : new MtopResponse(str2, str3);
                    a mtopContext = mtopBusiness.getMtopContext();
                    if (mtopContext == null) {
                        mtopContext = mtopBusiness.createMtopContext(mtopBusiness.listener);
                    }
                    mtopContext.f55449c = mtopResponse;
                    try {
                        nx1.a.f63488b.a(mtopContext);
                        nx1.a.f63487a.a(mtopContext);
                    } catch (Exception e12) {
                        TBSdkLog.e(TAG, null, "[failAllRequest] do ErrorCode Mapping error.apiKey=" + mtopResponse.getFullKey(), e12);
                    }
                    HandlerParam handlerMsg = HandlerMgr.getHandlerMsg(null, null, mtopBusiness);
                    handlerMsg.mtopResponse = mtopResponse;
                    HandlerMgr.instance().obtainMessage(3, handlerMsg).sendToTarget();
                }
                this.lock.unlock();
                return;
            }
            this.lock.unlock();
        } catch (Throwable th2) {
            this.lock.unlock();
            throw th2;
        }
    }

    public void removeRequest(@NonNull Mtop mtop, @Nullable String str, MtopBusiness mtopBusiness) {
        this.lock.lock();
        try {
            String requestPoolKey = getRequestPoolKey(mtop, str);
            List<MtopBusiness> list = this.requestPool.get(requestPoolKey);
            if (list != null && !list.isEmpty()) {
                StringBuilder sb2 = new StringBuilder(64);
                sb2.append(requestPoolKey);
                sb2.append(" [removeRequest] remove single request.");
                TBSdkLog.d(TAG, mtopBusiness.getMtopContext() != null ? mtopBusiness.getMtopContext().f55454h : null, sb2.toString());
                list.remove(mtopBusiness);
            }
        } finally {
            this.lock.unlock();
        }
    }

    public void retryAllRequest(@NonNull Mtop mtop, @Nullable String str) {
        this.lock.lock();
        try {
            String requestPoolKey = getRequestPoolKey(mtop, str);
            List<MtopBusiness> listRemove = this.requestPool.remove(requestPoolKey);
            if (listRemove != null && !listRemove.isEmpty()) {
                if (TBSdkLog.h(TBSdkLog.LogEnable.ErrorEnable)) {
                    StringBuilder sb2 = new StringBuilder(64);
                    sb2.append(requestPoolKey);
                    sb2.append(" [retryAllRequest] retry all request,current size=");
                    sb2.append(listRemove.size());
                    TBSdkLog.d(TAG, null, sb2.toString());
                }
                for (MtopBusiness mtopBusiness : listRemove) {
                    b bVar = mtopBusiness.listener;
                    if (bVar instanceof IInteractingListener) {
                        ((IInteractingListener) bVar).onInteract(InteractOption.INTERACT_FINISH);
                    }
                    if (!mtopBusiness.isTaskCanceled()) {
                        mtopBusiness.retryRequest();
                    }
                }
            }
        } finally {
            this.lock.unlock();
        }
    }

    public void retryRequest(@NonNull Mtop mtop, @Nullable String str, MtopBusiness mtopBusiness) {
        this.lock.lock();
        try {
            String requestPoolKey = getRequestPoolKey(mtop, str);
            List<MtopBusiness> list = this.requestPool.get(requestPoolKey);
            if (list != null && !list.isEmpty()) {
                StringBuilder sb2 = new StringBuilder(64);
                sb2.append(requestPoolKey);
                sb2.append(" [retrySingleRequest] retry single request.");
                TBSdkLog.d(TAG, mtopBusiness.getMtopContext() != null ? mtopBusiness.getMtopContext().f55454h : null, sb2.toString());
                if (!mtopBusiness.isTaskCanceled() && list.contains(mtopBusiness)) {
                    mtopBusiness.retryRequest();
                    list.remove(mtopBusiness);
                }
            }
        } finally {
            this.lock.unlock();
        }
    }
}
