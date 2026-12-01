package com.taobao.process.interaction.api.internal;

import com.taobao.process.interaction.annotation.Remote;
import com.taobao.process.interaction.api.PRRemoteCallerProxy;
import com.taobao.process.interaction.api.RemoteControlManagement;
import com.taobao.process.interaction.common.PRProxy;
import com.taobao.process.interaction.extension.Extension;
import com.taobao.process.interaction.ipc.uniform.IRemoteCaller;
import com.taobao.process.interaction.utils.ProcessUtils;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class DefaultRemoteControlManagement implements RemoteControlManagement {
    private Map<Extension, Map<Method, Boolean>> mCache = new ConcurrentHashMap();

    @Override // com.taobao.process.interaction.api.RemoteControlManagement
    public IRemoteCaller getRemoteCallerProxy() {
        return (IRemoteCaller) ((PRRemoteCallerProxy) PRProxy.get(PRRemoteCallerProxy.class)).getRemoteCaller(IRemoteCaller.class);
    }

    public boolean hasRemoteAnnotation(Extension extension, Method method) {
        Map<Method, Boolean> concurrentHashMap = this.mCache.get(extension);
        if (concurrentHashMap == null) {
            concurrentHashMap = new ConcurrentHashMap<>();
            this.mCache.put(extension, concurrentHashMap);
        } else if (concurrentHashMap.get(method) != null) {
            return concurrentHashMap.get(method).booleanValue();
        }
        try {
            if (method.getDeclaringClass().getAnnotation(Remote.class) != null) {
                concurrentHashMap.put(method, Boolean.TRUE);
                return true;
            }
            if (extension.getClass().getDeclaredMethod(method.getName(), method.getParameterTypes()).getAnnotation(Remote.class) != null) {
                concurrentHashMap.put(method, Boolean.TRUE);
                return true;
            }
            concurrentHashMap.put(method, Boolean.FALSE);
            return false;
        } catch (NoSuchMethodException unused) {
            concurrentHashMap.put(method, Boolean.FALSE);
            return false;
        }
    }

    @Override // com.taobao.process.interaction.api.RemoteControlManagement
    public boolean isRemoteExtension(Extension extension, Method method) {
        if (ProcessUtils.isMainProcess()) {
            return false;
        }
        return hasRemoteAnnotation(extension, method);
    }
}
