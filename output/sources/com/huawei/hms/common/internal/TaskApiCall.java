package com.huawei.hms.common.internal;

import android.os.Parcelable;
import com.huawei.hms.common.internal.AnyClient;
import com.huawei.hms.support.log.HMSLog;
import vl1.a;
import vl1.g;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public abstract class TaskApiCall<ClientT extends AnyClient, ResultT> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f47011a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f47012b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Parcelable f47013c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f47014d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private a f47015e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f47016f;

    @Deprecated
    public TaskApiCall(String str, String str2) {
        this.f47016f = 1;
        this.f47011a = str;
        this.f47012b = str2;
        this.f47013c = null;
        this.f47014d = null;
    }

    public abstract void doExecute(ClientT clientt, ResponseErrorCode responseErrorCode, String str, g<ResultT> gVar);

    public int getApiLevel() {
        return this.f47016f;
    }

    @Deprecated
    public int getMinApkVersion() {
        return 30000000;
    }

    public Parcelable getParcelable() {
        return this.f47013c;
    }

    public String getRequestJson() {
        return this.f47012b;
    }

    public a getToken() {
        return null;
    }

    public String getTransactionId() {
        return this.f47014d;
    }

    public String getUri() {
        return this.f47011a;
    }

    public final void onResponse(ClientT clientt, ResponseErrorCode responseErrorCode, String str, g<ResultT> gVar) {
        HMSLog.i("TaskApiCall", "doExecute, uri:" + this.f47011a + ", errorCode:" + responseErrorCode.getErrorCode() + ", transactionId:" + this.f47014d);
        doExecute(clientt, responseErrorCode, str, gVar);
    }

    public void setApiLevel(int i12) {
        this.f47016f = i12;
    }

    public void setParcelable(Parcelable parcelable) {
        this.f47013c = parcelable;
    }

    public void setTransactionId(String str) {
        this.f47014d = str;
    }

    public TaskApiCall(String str, String str2, String str3) {
        this.f47016f = 1;
        this.f47011a = str;
        this.f47012b = str2;
        this.f47013c = null;
        this.f47014d = str3;
    }

    public TaskApiCall(String str, String str2, String str3, int i12) {
        this.f47011a = str;
        this.f47012b = str2;
        this.f47013c = null;
        this.f47014d = str3;
        this.f47016f = i12;
    }

    public void setToken(a aVar) {
    }
}
