package com.iap.ac.android.rpc.multigateway;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.alipay.multigateway.sdk.GatewayController;
import com.iap.ac.android.common.rpc.RpcRequest;
import com.iap.ac.android.common.rpc.interfaces.FacadeInvoker;
import com.iap.ac.android.common.rpc.interfaces.RpcInterceptor;
import com.iap.ac.android.common.rpc.model.RpcExceptionInterceptResult;
import com.iap.ac.android.rpc.RpcProxyImpl;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class RpcGatewayController {
    private static final Map<String, GatewayController> CONTROLLER_MAP = new HashMap();

    @NonNull
    public static GatewayController getGatewayController() {
        return getGatewayController("");
    }

    public static void initGatewayController(@NonNull Context context) {
        initGatewayController(context, "");
    }

    @NonNull
    public static GatewayController getGatewayController(@NonNull String str) {
        Map<String, GatewayController> map = CONTROLLER_MAP;
        GatewayController gatewayController = map.get(str);
        if (gatewayController != null) {
            return gatewayController;
        }
        GatewayController gatewayController2 = new GatewayController();
        map.put(str, gatewayController2);
        return gatewayController2;
    }

    public static void initGatewayController(@NonNull Context context, @NonNull final String str) {
        Map<String, GatewayController> map = CONTROLLER_MAP;
        GatewayController gatewayController = map.get(str);
        if (gatewayController == null) {
            gatewayController = new GatewayController();
            map.put(str, gatewayController);
        }
        gatewayController.init(context, new RpcGatewayDelegate());
        gatewayController.addValueGetter("OperationType", new RpcOperationTypeGetter());
        (TextUtils.isEmpty(str) ? RpcProxyImpl.getInstance() : RpcProxyImpl.getInstance(str)).addRpcInterceptor(new RpcInterceptor() { // from class: com.iap.ac.android.rpc.multigateway.RpcGatewayController.1
            @Override // com.iap.ac.android.common.rpc.interfaces.RpcInterceptor
            public Object onAfterReceive(@NonNull RpcRequest rpcRequest, Object obj, FacadeInvoker facadeInvoker, Method method) {
                return null;
            }

            @Override // com.iap.ac.android.common.rpc.interfaces.RpcInterceptor
            public void onBeforeSend(@NonNull RpcRequest rpcRequest) {
                GatewayController gatewayController2 = (GatewayController) RpcGatewayController.CONTROLLER_MAP.get(str);
                if (gatewayController2 != null) {
                    gatewayController2.processRequest(rpcRequest);
                }
            }

            @Override // com.iap.ac.android.common.rpc.interfaces.RpcInterceptor
            public RpcExceptionInterceptResult onExceptionOccurred(@NonNull RpcRequest rpcRequest, @NonNull Throwable th, FacadeInvoker facadeInvoker, Method method) {
                return null;
            }
        });
    }
}
