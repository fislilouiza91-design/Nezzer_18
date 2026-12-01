package com.aliexpress.app.init.region;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.countryregion.sdk.IRegionEntryApplication;
import com.aliexpress.module.launcher.task.AeTaggedTask;
import com.taobao.android.job.core.DAGTaskChain;
import java.util.HashMap;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u000b2\u00020\u0001:\u0001\fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\u0003J\u000f\u0010\t\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u0003¨\u0006\r"}, d2 = {"Lcom/aliexpress/app/init/region/GlobalRegionEntryApplication;", "Lcom/aliexpress/android/countryregion/sdk/IRegionEntryApplication;", "<init>", "()V", "Lcom/aliexpress/android/countryregion/sdk/IRegionEntryApplication$IRegionTaskInfo;", "createLaunchTask", "()Lcom/aliexpress/android/countryregion/sdk/IRegionEntryApplication$IRegionTaskInfo;", "Lkotlin/l;", "onRegisterNavInterceptor", "onRegionApplicationWillLoad", "onRegionApplicationWillUnload", "Companion", "a", "61001@AliExpress-v8.180.1-80005998_playRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GlobalRegionEntryApplication implements IRegionEntryApplication {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    @NotNull
    private static final String TAG = "GlobalRegionEntryApplication";

    public static final class b implements IRegionEntryApplication.IRegionTaskInfo {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.aliexpress.android.countryregion.sdk.IRegionEntryApplication.IRegionTaskInfo
        public final HashMap<String, AeTaggedTask> getTask() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1535950598")) {
                return (HashMap) iSurgeon.surgeon$dispatch("1535950598", new Object[]{this});
            }
            g20.b.b(GlobalRegionEntryApplication.TAG, "createLaunchTask, getTask", new Object[0]);
            return new HashMap<>();
        }

        @Override // com.aliexpress.android.countryregion.sdk.IRegionEntryApplication.IRegionTaskInfo
        public final void onAppBootFinished(DAGTaskChain<String> dAGTaskChain) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1318552054")) {
                iSurgeon.surgeon$dispatch("-1318552054", new Object[]{this, dAGTaskChain});
            } else {
                g20.b.b(GlobalRegionEntryApplication.TAG, "createLaunchTask, onAppBootFinished", new Object[0]);
            }
        }

        @Override // com.aliexpress.android.countryregion.sdk.IRegionEntryApplication.IRegionTaskInfo
        public final void onAppCreate(DAGTaskChain<String> dAGTaskChain) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1115862738")) {
                iSurgeon.surgeon$dispatch("1115862738", new Object[]{this, dAGTaskChain});
            } else {
                g20.b.b(GlobalRegionEntryApplication.TAG, "createLaunchTask, onAppCreate", new Object[0]);
            }
        }
    }

    @Override // com.aliexpress.android.countryregion.sdk.IRegionEntryApplication
    @NotNull
    public IRegionEntryApplication.IRegionTaskInfo createLaunchTask() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "739711812") ? (IRegionEntryApplication.IRegionTaskInfo) iSurgeon.surgeon$dispatch("739711812", new Object[]{this}) : new b();
    }

    @Override // com.aliexpress.android.countryregion.sdk.IRegionEntryApplication
    public void onRegionApplicationWillLoad() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-814732322")) {
            iSurgeon.surgeon$dispatch("-814732322", new Object[]{this});
        } else {
            g20.b.b(TAG, "onRegionApplicationWillLoad", new Object[0]);
        }
    }

    @Override // com.aliexpress.android.countryregion.sdk.IRegionEntryApplication
    public void onRegionApplicationWillUnload() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-561862811")) {
            iSurgeon.surgeon$dispatch("-561862811", new Object[]{this});
        } else {
            g20.b.b(TAG, "onRegionApplicationWillUnload", new Object[0]);
        }
    }

    @Override // com.aliexpress.android.countryregion.sdk.IRegionEntryApplication
    public void onRegisterNavInterceptor() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1162027347")) {
            iSurgeon.surgeon$dispatch("1162027347", new Object[]{this});
        } else {
            g20.b.b(TAG, "onRegisterNavInterceptor", new Object[0]);
        }
    }
}
