package com.aliexpress.app.optimize.startup.abtest;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.ju.track.param.BaseParamBuilder;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class LaunchScene implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private final int maxHash;
    private final int minHash;
    private final boolean newLaunch;
    private final String scene;
    private final String sceneIdentify;

    public LaunchScene(String str, String str2, int i12, int i13, boolean z12) {
        this.scene = str;
        this.sceneIdentify = str2;
        this.minHash = i12;
        this.maxHash = i13;
        this.newLaunch = z12;
    }

    public String getLaunchIdentify() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-248794069")) {
            return (String) iSurgeon.surgeon$dispatch("-248794069", new Object[]{this});
        }
        return this.sceneIdentify + BaseParamBuilder.DIVIDER + this.minHash + BaseParamBuilder.DIVIDER + this.maxHash + BaseParamBuilder.DIVIDER + this.newLaunch;
    }

    public int getMaxHash() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "14932119") ? ((Integer) iSurgeon.surgeon$dispatch("14932119", new Object[]{this})).intValue() : this.maxHash;
    }

    public int getMinHash() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1808035863") ? ((Integer) iSurgeon.surgeon$dispatch("-1808035863", new Object[]{this})).intValue() : this.minHash;
    }

    public String getScene() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2063270710") ? (String) iSurgeon.surgeon$dispatch("2063270710", new Object[]{this}) : this.scene;
    }

    public boolean isNewLaunch() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2086954437") ? ((Boolean) iSurgeon.surgeon$dispatch("2086954437", new Object[]{this})).booleanValue() : this.newLaunch;
    }
}
