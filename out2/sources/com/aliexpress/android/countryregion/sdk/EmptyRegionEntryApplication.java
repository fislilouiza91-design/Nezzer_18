package com.aliexpress.android.countryregion.sdk;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.launcher.task.AeTaggedTask;
import com.taobao.android.job.core.DAGTaskChain;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class EmptyRegionEntryApplication implements IRegionEntryApplication {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final String TAG = "EmptyRegionEntryApplication";

    public class a implements IRegionEntryApplication.IRegionTaskInfo {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.aliexpress.android.countryregion.sdk.IRegionEntryApplication.IRegionTaskInfo
        public final HashMap<String, AeTaggedTask> getTask() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1315754060") ? (HashMap) iSurgeon.surgeon$dispatch("-1315754060", new Object[]{this}) : new HashMap<>(0);
        }

        @Override // com.aliexpress.android.countryregion.sdk.IRegionEntryApplication.IRegionTaskInfo
        public final void onAppBootFinished(DAGTaskChain<String> dAGTaskChain) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1054522568")) {
                iSurgeon.surgeon$dispatch("-1054522568", new Object[]{this, dAGTaskChain});
            }
        }

        @Override // com.aliexpress.android.countryregion.sdk.IRegionEntryApplication.IRegionTaskInfo
        public final void onAppCreate(DAGTaskChain<String> dAGTaskChain) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-70355328")) {
                iSurgeon.surgeon$dispatch("-70355328", new Object[]{this, dAGTaskChain});
            }
        }
    }

    @Override // com.aliexpress.android.countryregion.sdk.IRegionEntryApplication
    public IRegionEntryApplication.IRegionTaskInfo createLaunchTask() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1094595152") ? (IRegionEntryApplication.IRegionTaskInfo) iSurgeon.surgeon$dispatch("1094595152", new Object[]{this}) : new a();
    }

    @Override // com.aliexpress.android.countryregion.sdk.IRegionEntryApplication
    public void onRegionApplicationWillLoad() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-506536982")) {
            iSurgeon.surgeon$dispatch("-506536982", new Object[]{this});
        } else {
            com.aliexpress.module.launcher.monitor.util.a.b(TAG, "onRegionApplicationWillLoad", new Object[0]);
        }
    }

    @Override // com.aliexpress.android.countryregion.sdk.IRegionEntryApplication
    public void onRegionApplicationWillUnload() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-738884495")) {
            iSurgeon.surgeon$dispatch("-738884495", new Object[]{this});
        } else {
            com.aliexpress.module.launcher.monitor.util.a.b(TAG, "onRegionApplicationWillUnload", new Object[0]);
        }
    }

    @Override // com.aliexpress.android.countryregion.sdk.IRegionEntryApplication
    public void onRegisterNavInterceptor() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-77247289")) {
            iSurgeon.surgeon$dispatch("-77247289", new Object[]{this});
        } else {
            com.aliexpress.module.launcher.monitor.util.a.b(TAG, "onRegisterNavInterceptor", new Object[0]);
        }
    }
}
