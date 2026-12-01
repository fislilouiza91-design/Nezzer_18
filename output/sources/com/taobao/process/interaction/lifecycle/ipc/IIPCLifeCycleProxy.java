package com.taobao.process.interaction.lifecycle.ipc;

import android.app.Activity;
import android.os.Bundle;
import com.taobao.process.interaction.annotation.AutoGenerate;
import com.taobao.process.interaction.annotation.Remote;
import com.taobao.process.interaction.common.Proxiable;
import com.taobao.process.interaction.extension.Extension;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Remote
@AutoGenerate
public interface IIPCLifeCycleProxy extends Extension, Proxiable {
    void onActivityCreated(int i12, int i13, Activity activity, Bundle bundle);

    void onActivityDestroyed(int i12, int i13, Activity activity, Bundle bundle);

    void onActivityPaused(int i12, int i13, Activity activity, Bundle bundle);

    void onActivityResumed(int i12, int i13, Activity activity, Bundle bundle);

    void onActivitySaveInstanceState(int i12, int i13, Activity activity, Bundle bundle);

    void onActivityStarted(int i12, int i13, Activity activity, Bundle bundle);

    void onActivityStopped(int i12, int i13, Activity activity, Bundle bundle);

    void onProcessDestroyed(int i12, Bundle bundle);
}
