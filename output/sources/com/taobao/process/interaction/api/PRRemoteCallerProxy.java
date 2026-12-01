package com.taobao.process.interaction.api;

import com.taobao.process.interaction.annotation.DefaultImpl;
import com.taobao.process.interaction.common.Proxiable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@DefaultImpl("com.taobao.process.interaction.ipc.RemoteCallerImpl")
public interface PRRemoteCallerProxy extends Proxiable {
    <T> T getRemoteCaller(Class<T> cls);

    <T> void registerServiceBean(Class<T> cls, T t7);
}
