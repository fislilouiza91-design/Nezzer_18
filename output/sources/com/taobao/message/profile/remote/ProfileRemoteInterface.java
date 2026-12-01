package com.taobao.message.profile.remote;

import androidx.annotation.NonNull;
import com.taobao.message.common.inter.service.listener.GetResultListener;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.profile.datasource.dataobject.Account;
import com.taobao.message.profile.datasource.dataobject.AccountQueryDTO;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface ProfileRemoteInterface {
    void queryAccounts(@NonNull List<AccountQueryDTO> list, boolean z12, @NonNull GetResultListener<List<Account>, Object> getResultListener, CallContext callContext);
}
