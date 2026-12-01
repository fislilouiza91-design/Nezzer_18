package com.taobao.process.interaction.api;

import android.app.Application;
import com.taobao.process.interaction.annotation.DefaultImpl;
import com.taobao.process.interaction.common.Proxiable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@DefaultImpl("com.taobao.process.interaction.ipc.DefaultIpcInitiator")
public interface IpcInitiator extends Proxiable {
    Class getRemoteCallClass();

    void initIpc(Application application);
}
