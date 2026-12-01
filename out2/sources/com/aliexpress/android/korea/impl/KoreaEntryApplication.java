package com.aliexpress.android.korea.impl;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.countryregion.sdk.IRegionEntryApplication;
import com.aliexpress.module.launcher.task.AeTaggedTask;
import com.taobao.android.job.core.DAGTaskChain;
import g20.b;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class KoreaEntryApplication implements IRegionEntryApplication {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final String TAG = "SpainEntryApplication";

    public class a implements IRegionEntryApplication.IRegionTaskInfo {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.aliexpress.android.countryregion.sdk.IRegionEntryApplication.IRegionTaskInfo
        public final HashMap<String, AeTaggedTask> getTask() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "639793959")) {
                return (HashMap) iSurgeon.surgeon$dispatch("639793959", new Object[]{this});
            }
            b.b(KoreaEntryApplication.TAG, "createLaunchTask, getTask", new Object[0]);
            return new HashMap<>();
        }

        @Override // com.aliexpress.android.countryregion.sdk.IRegionEntryApplication.IRegionTaskInfo
        public final void onAppBootFinished(DAGTaskChain<String> dAGTaskChain) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "92271083")) {
                iSurgeon.surgeon$dispatch("92271083", new Object[]{this, dAGTaskChain});
            } else {
                b.b(KoreaEntryApplication.TAG, "createLaunchTask, onAppBootFinished", new Object[0]);
            }
        }

        @Override // com.aliexpress.android.countryregion.sdk.IRegionEntryApplication.IRegionTaskInfo
        public final void onAppCreate(DAGTaskChain<String> dAGTaskChain) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "179496819")) {
                iSurgeon.surgeon$dispatch("179496819", new Object[]{this, dAGTaskChain});
            } else {
                b.b(KoreaEntryApplication.TAG, "createLaunchTask, onAppCreate", new Object[0]);
            }
        }
    }

    @Override // com.aliexpress.android.countryregion.sdk.IRegionEntryApplication
    public IRegionEntryApplication.IRegionTaskInfo createLaunchTask() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1330461821") ? (IRegionEntryApplication.IRegionTaskInfo) iSurgeon.surgeon$dispatch("-1330461821", new Object[]{this}) : new a();
    }

    @Override // com.aliexpress.android.countryregion.sdk.IRegionEntryApplication
    public void onRegionApplicationWillLoad() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1449011037")) {
            iSurgeon.surgeon$dispatch("1449011037", new Object[]{this});
        } else {
            b.b(TAG, "onRegionApplicationWillLoad", new Object[0]);
        }
    }

    @Override // com.aliexpress.android.countryregion.sdk.IRegionEntryApplication
    public void onRegionApplicationWillUnload() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1642053412")) {
            iSurgeon.surgeon$dispatch("1642053412", new Object[]{this});
        } else {
            b.b(TAG, "onRegionApplicationWillUnload", new Object[0]);
        }
    }

    @Override // com.aliexpress.android.countryregion.sdk.IRegionEntryApplication
    public void onRegisterNavInterceptor() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1324871220")) {
            iSurgeon.surgeon$dispatch("1324871220", new Object[]{this});
        } else {
            b.b(TAG, "onRegisterNavInterceptor", new Object[0]);
        }
    }
}
