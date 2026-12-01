package com.aliexpress.android.spain;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.countryregion.sdk.IRegionEntryApplication;
import com.aliexpress.module.launcher.task.AeTaggedTask;
import com.taobao.android.job.core.DAGTaskChain;
import g20.b;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class SpainEntryApplication implements IRegionEntryApplication {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final String TAG = "SpainEntryApplication";

    public class a implements IRegionEntryApplication.IRegionTaskInfo {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.aliexpress.android.countryregion.sdk.IRegionEntryApplication.IRegionTaskInfo
        public final HashMap<String, AeTaggedTask> getTask() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2092237681")) {
                return (HashMap) iSurgeon.surgeon$dispatch("-2092237681", new Object[]{this});
            }
            b.b(SpainEntryApplication.TAG, "createLaunchTask, getTask", new Object[0]);
            return new HashMap<>();
        }

        @Override // com.aliexpress.android.countryregion.sdk.IRegionEntryApplication.IRegionTaskInfo
        public final void onAppBootFinished(DAGTaskChain<String> dAGTaskChain) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "425072979")) {
                iSurgeon.surgeon$dispatch("425072979", new Object[]{this, dAGTaskChain});
            } else {
                b.b(SpainEntryApplication.TAG, "createLaunchTask, onAppBootFinished", new Object[0]);
            }
        }

        @Override // com.aliexpress.android.countryregion.sdk.IRegionEntryApplication.IRegionTaskInfo
        public final void onAppCreate(DAGTaskChain<String> dAGTaskChain) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1502298917")) {
                iSurgeon.surgeon$dispatch("-1502298917", new Object[]{this, dAGTaskChain});
            } else {
                b.b(SpainEntryApplication.TAG, "createLaunchTask, onAppCreate", new Object[0]);
            }
        }
    }

    @Override // com.aliexpress.android.countryregion.sdk.IRegionEntryApplication
    public IRegionEntryApplication.IRegionTaskInfo createLaunchTask() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1628481813") ? (IRegionEntryApplication.IRegionTaskInfo) iSurgeon.surgeon$dispatch("-1628481813", new Object[]{this}) : new a();
    }

    @Override // com.aliexpress.android.countryregion.sdk.IRegionEntryApplication
    public void onRegionApplicationWillLoad() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1283020603")) {
            iSurgeon.surgeon$dispatch("-1283020603", new Object[]{this});
        } else {
            b.b(TAG, "onRegionApplicationWillLoad", new Object[0]);
        }
    }

    @Override // com.aliexpress.android.countryregion.sdk.IRegionEntryApplication
    public void onRegionApplicationWillUnload() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "384665228")) {
            iSurgeon.surgeon$dispatch("384665228", new Object[]{this});
        } else {
            b.b(TAG, "onRegionApplicationWillUnload", new Object[0]);
        }
    }

    @Override // com.aliexpress.android.countryregion.sdk.IRegionEntryApplication
    public void onRegisterNavInterceptor() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1307911628")) {
            iSurgeon.surgeon$dispatch("1307911628", new Object[]{this});
        } else {
            b.b(TAG, "onRegisterNavInterceptor", new Object[0]);
        }
    }
}
