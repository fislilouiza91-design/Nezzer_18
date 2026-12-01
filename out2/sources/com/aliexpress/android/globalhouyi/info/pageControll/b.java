package com.aliexpress.android.globalhouyi.info.pageControll;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.globalhouyi.trigger.BaseConfigItem;
import com.aliexpress.android.globalhouyi.trigger.Event;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b implements com.aliexpress.android.globalhouyi.info.pageControll.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static class a {
        public static final b a = new b();
    }

    public static com.aliexpress.android.globalhouyi.info.pageControll.a b() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2114232352") ? (com.aliexpress.android.globalhouyi.info.pageControll.a) iSurgeon.surgeon$dispatch("-2114232352", new Object[0]) : a.a;
    }

    @Override // com.aliexpress.android.globalhouyi.info.pageControll.a
    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1836634133")) {
            iSurgeon.surgeon$dispatch("-1836634133", new Object[]{this});
        }
    }

    @Override // com.aliexpress.android.globalhouyi.info.pageControll.a
    public final boolean checkPageFreq(BaseConfigItem baseConfigItem, Event event) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "913397568") ? ((Boolean) iSurgeon.surgeon$dispatch("913397568", new Object[]{this, baseConfigItem, event})).booleanValue() : y20.a.X().h(baseConfigItem, event);
    }

    @Override // com.aliexpress.android.globalhouyi.info.pageControll.a
    public final void clearAll() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-725266317")) {
            iSurgeon.surgeon$dispatch("-725266317", new Object[]{this});
        }
    }

    @Override // com.aliexpress.android.globalhouyi.info.pageControll.a
    public final void e(CopyOnWriteArrayList<PopPageControlManager.PageControlInfo> copyOnWriteArrayList) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "491944715")) {
            iSurgeon.surgeon$dispatch("491944715", new Object[]{this, copyOnWriteArrayList});
        }
    }

    @Override // com.aliexpress.android.globalhouyi.info.pageControll.a
    public final void updatePageFreq(BaseConfigItem baseConfigItem, Event event) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1477350375")) {
            iSurgeon.surgeon$dispatch("-1477350375", new Object[]{this, baseConfigItem, event});
        } else {
            y20.a.X().J0(baseConfigItem, event);
        }
    }
}
