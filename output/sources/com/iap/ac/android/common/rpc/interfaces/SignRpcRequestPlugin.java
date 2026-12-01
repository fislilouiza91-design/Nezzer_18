package com.iap.ac.android.common.rpc.interfaces;

import androidx.annotation.NonNull;
import com.iap.ac.android.common.rpc.RpcAppInfo;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public interface SignRpcRequestPlugin {
    String signRequest(@NonNull RpcAppInfo rpcAppInfo, @NonNull String str, @NonNull Map<String, String> map);
}
