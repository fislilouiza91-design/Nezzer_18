package com.ut.mini.multiprocess;

import android.taobao.windvane.jsbridge.WVApiPlugin;
import com.taobao.process.interaction.BaseEntry;
import com.taobao.process.interaction.common.PRProxy;
import com.taobao.process.interaction.extension.registry.ExtensionMetaInfo;
import com.taobao.process.interaction.lifecycle.MainProcessLifeManager;
import com.ut.mini.UTTracker;
import com.ut.mini.module.process.AbsMultiProcessAdapter;
import com.ut.mini.multiprocess.tbadapter.IUTSubProcessProxy;
import com.ut.mini.multiprocess.tbadapter.UTSubProcessMethodExtension;
import com.ut.mini.multiprocess.tbadapter.UTSubProcessProxyImpl;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public abstract class MultiUiProcessAdapter extends AbsMultiProcessAdapter {
    @Override // com.ut.mini.module.process.AbsMultiProcessAdapter
    public Class<? extends UTTracker> getSubProcessUTTrackerClass() {
        return SubProcessUTTracker.class;
    }

    @Override // com.ut.mini.module.process.AbsMultiProcessAdapter
    public Class<? extends WVApiPlugin> getSubProcessWVApiPluginClass() {
        return SubProcessWVUserTrack.class;
    }

    @Override // com.ut.mini.module.process.AbsMultiProcessAdapter
    public void initProxy() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new ExtensionMetaInfo("UserTracker", UTSubProcessMethodExtension.class.getName(), Collections.singletonList(IUTSubProcessProxy.UTSubProcessMethod.class.getName())));
        BaseEntry.registerExtension(arrayList);
        PRProxy.set(IUTSubProcessProxy.class, new UTSubProcessProxyImpl());
    }

    @Override // com.ut.mini.module.process.AbsMultiProcessAdapter
    public abstract boolean isUiSubProcess();

    @Override // com.ut.mini.module.process.AbsMultiProcessAdapter
    public void registerActivityLifecycleCallbacks() {
        MainProcessLifeManager.getInstance().registerActivityLifecycleCallbacks(new UTMultiProcessLifeCycleCallback());
    }
}
