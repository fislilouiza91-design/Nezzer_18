package com.taobao.accs.asp;

import androidx.annotation.Keep;
import com.taobao.aranger.annotation.type.Callback;
import com.taobao.aranger.exception.IPCException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Callback
@Keep
interface OnDataUpdateListener {
    @Keep
    void onDataUpdate(ModifiedRecord modifiedRecord) throws IPCException;
}
