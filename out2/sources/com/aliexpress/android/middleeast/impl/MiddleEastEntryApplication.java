package com.aliexpress.android.middleeast.impl;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.countryregion.sdk.IRegionEntryApplication;
import com.aliexpress.module.launcher.task.AeTaggedTask;
import com.taobao.android.job.core.DAGTaskChain;
import g20.b;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class MiddleEastEntryApplication implements IRegionEntryApplication {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final String TAG = "MiddleEastEntryApplication";

    public class a implements IRegionEntryApplication.IRegionTaskInfo {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.aliexpress.android.countryregion.sdk.IRegionEntryApplication.IRegionTaskInfo
        public final HashMap<String, AeTaggedTask> getTask() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-787301461")) {
                return (HashMap) iSurgeon.surgeon$dispatch("-787301461", new Object[]{this});
            }
            b.b(MiddleEastEntryApplication.TAG, "createLaunchTask, getTask", new Object[0]);
            return new HashMap<>();
        }

        @Override // com.aliexpress.android.countryregion.sdk.IRegionEntryApplication.IRegionTaskInfo
        public final void onAppBootFinished(DAGTaskChain<String> dAGTaskChain) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "740495727")) {
                iSurgeon.surgeon$dispatch("740495727", new Object[]{this, dAGTaskChain});
            } else {
                b.b(MiddleEastEntryApplication.TAG, "createLaunchTask, onAppBootFinished", new Object[0]);
            }
        }

        @Override // com.aliexpress.android.countryregion.sdk.IRegionEntryApplication.IRegionTaskInfo
        public final void onAppCreate(DAGTaskChain<String> dAGTaskChain) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "871692791")) {
                iSurgeon.surgeon$dispatch("871692791", new Object[]{this, dAGTaskChain});
            } else {
                b.b(MiddleEastEntryApplication.TAG, "createLaunchTask, onAppCreate", new Object[0]);
            }
        }
    }

    @Override // com.aliexpress.android.countryregion.sdk.IRegionEntryApplication
    public IRegionEntryApplication.IRegionTaskInfo createLaunchTask() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-151293689") ? (IRegionEntryApplication.IRegionTaskInfo) iSurgeon.surgeon$dispatch("-151293689", new Object[]{this}) : new a();
    }

    @Override // com.aliexpress.android.countryregion.sdk.IRegionEntryApplication
    public void onRegionApplicationWillLoad() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "21915617")) {
            iSurgeon.surgeon$dispatch("21915617", new Object[]{this});
        } else {
            b.b(TAG, "onRegionApplicationWillLoad", new Object[0]);
        }
    }

    @Override // com.aliexpress.android.countryregion.sdk.IRegionEntryApplication
    public void onRegionApplicationWillUnload() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "297922216")) {
            iSurgeon.surgeon$dispatch("297922216", new Object[]{this});
        } else {
            b.b(TAG, "onRegionApplicationWillUnload", new Object[0]);
        }
    }

    @Override // com.aliexpress.android.countryregion.sdk.IRegionEntryApplication
    public void onRegisterNavInterceptor() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1651565520")) {
            iSurgeon.surgeon$dispatch("-1651565520", new Object[]{this});
        } else {
            b.b(TAG, "onRegisterNavInterceptor", new Object[0]);
        }
    }
}
