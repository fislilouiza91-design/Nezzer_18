package com.iap.ac.android.rpc.model;

import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class RpcResult<T> implements Serializable {
    private static final long serialVersionUID = 8238795488637043019L;
    public String memo;
    public T result;
    public int resultStatus;
    public String tips;
}
