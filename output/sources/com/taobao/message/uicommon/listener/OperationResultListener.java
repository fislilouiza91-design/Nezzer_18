package com.taobao.message.uicommon.listener;

import com.taobao.message.uicommon.model.OperationResultModel;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface OperationResultListener<T, V> {
    public static final int UNKNOW_ERROR_CODE = 0;

    void onOperationFailed(int i12, String str, OperationResultModel<T, V> operationResultModel);

    void onOperationSuccess(OperationResultModel<T, V> operationResultModel);
}
