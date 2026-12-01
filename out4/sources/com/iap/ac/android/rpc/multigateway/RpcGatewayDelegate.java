package com.iap.ac.android.rpc.multigateway;

import androidx.annotation.NonNull;
import com.alipay.multigateway.sdk.GatewayInfo;
import com.alipay.multigateway.sdk.NetworkDelegate;
import com.iap.ac.android.common.rpc.RpcAppInfo;
import com.iap.ac.android.common.rpc.RpcRequest;
import com.iap.ac.android.rpc.utils.RpcUtils;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class RpcGatewayDelegate implements NetworkDelegate {
    private static final String TAG = RpcUtils.logTag("RpcGatewayDelegate");

    public void setGatewayInfo(@NonNull GatewayInfo gatewayInfo, @NonNull Object obj) {
        if (obj instanceof RpcRequest) {
            RpcAppInfo rpcAppInfo = new RpcAppInfo();
            rpcAppInfo.rpcGateWayUrl = gatewayInfo.targetUrl;
            rpcAppInfo.addHeaders(gatewayInfo.headers);
            GatewayInfo.SignInfo signInfo = gatewayInfo.signInfo;
            if (signInfo != null && signInfo.extra != null) {
                rpcAppInfo.appId = (String) signInfo.extra.get(RpcGatewayConstants.APP_ID);
                rpcAppInfo.appKey = (String) signInfo.extra.get("appKey");
                rpcAppInfo.authCode = (String) signInfo.extra.get(RpcGatewayConstants.AUTH_CODE);
            }
            ((RpcRequest) obj).setRpcAppInfo(rpcAppInfo);
        }
    }
}
