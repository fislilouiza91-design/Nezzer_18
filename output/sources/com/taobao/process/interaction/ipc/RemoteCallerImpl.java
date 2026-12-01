package com.taobao.process.interaction.ipc;

import android.util.Log;
import com.taobao.process.interaction.api.PRRemoteCallerProxy;
import com.taobao.process.interaction.api.ServiceBeanManager;
import com.taobao.process.interaction.ipc.uniform.UniformIpcUtils;
import com.taobao.process.interaction.utils.log.PLogger;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class RemoteCallerImpl implements PRRemoteCallerProxy {
    private static final String TAG = "RemoteCallerImpl";

    @Override // com.taobao.process.interaction.api.PRRemoteCallerProxy
    public <T> T getRemoteCaller(Class<T> cls) {
        return (T) RemoteCallClient.getIpcProxy(cls);
    }

    @Override // com.taobao.process.interaction.api.PRRemoteCallerProxy
    public <T> void registerServiceBean(Class<T> cls, T t7) {
        try {
            PLogger.d(TAG, "RemoteCallerImpl registerServiceBean interfaceClassName " + cls + " object " + t7);
            ServiceBeanManager serviceBeanManager = UniformIpcUtils.getServiceBeanManager();
            if (serviceBeanManager != null) {
                serviceBeanManager.register(cls.getName(), t7);
            }
        } catch (Exception e12) {
            PLogger.e(TAG, Log.getStackTraceString(e12));
        }
    }
}
