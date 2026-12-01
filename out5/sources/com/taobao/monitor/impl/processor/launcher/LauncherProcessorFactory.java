package com.taobao.monitor.impl.processor.launcher;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.taobao.monitor.impl.common.DynamicConstants;
import com.taobao.monitor.impl.common.Global;
import com.taobao.monitor.impl.data.GlobalStats;
import com.taobao.monitor.impl.processor.IProcessorFactory;
import com.taobao.monitor.impl.processor.UpdateStartupLifecycle;
import com.taobao.monitor.network.UploadStorage;
import com.taobao.monitor.storage.ProcedureStorage;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
class LauncherProcessorFactory implements IProcessorFactory<LauncherProcessor> {
    private void tryClearLastLaunchSession() {
        if (DynamicConstants.needLauncher) {
            return;
        }
        SharedPreferences.Editor editorEdit = Global.instance().context().getSharedPreferences(ProcedureStorage.DEFAULT_SAVE_DIR, 0).edit();
        editorEdit.putString(UpdateStartupLifecycle.KEY_LAST_LAUNCH_SESSION, "");
        editorEdit.apply();
    }

    private void upload() {
        boolean z = GlobalStats.lastLaunchStatus != 1;
        GlobalStats.lastLaunchStatus = 1;
        if (DynamicConstants.needNextLaunchUpload) {
            UploadStorage.getInstance().setUploadLifecycle(new UpdateStartupLifecycle(z));
            UploadStorage.getInstance().upload(true);
        }
    }

    public LauncherProcessor createLinkManagerProcessor(String str, long j) {
        upload();
        tryClearLastLaunchSession();
        if (TextUtils.isEmpty(str)) {
            if (DynamicConstants.needLauncher) {
                return new LinkManagerProcessor(j);
            }
            return null;
        }
        if (DynamicConstants.needLauncher) {
            return new LinkManagerProcessor(str, j);
        }
        return null;
    }

    @Override // com.taobao.monitor.impl.processor.IProcessorFactory
    public LauncherProcessor createProcessor(long j) {
        upload();
        tryClearLastLaunchSession();
        if (DynamicConstants.needLauncher) {
            return new LauncherProcessor(j);
        }
        return null;
    }
}
