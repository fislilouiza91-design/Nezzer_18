package com.ahe.android.hybridengine.optimize.node;

import androidx.annotation.Nullable;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.ahe.android.hybridengine.widget.a0;
import com.ahe.android.hybridengine.widget.u;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AHEWrapperBuilder implements u {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private a0 optimizeStrategy;
    private u realBuilder;

    public AHEWrapperBuilder(u uVar, a0 a0Var) {
        this.realBuilder = uVar;
        this.optimizeStrategy = a0Var;
    }

    @Override // com.ahe.android.hybridengine.widget.u
    public AHEWidgetNode build(@Nullable Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "60297681")) {
            return (AHEWidgetNode) iSurgeon.surgeon$dispatch("60297681", new Object[]{this, obj});
        }
        AHEWidgetNode aHEWidgetNodeBuild = this.realBuilder.build(obj);
        aHEWidgetNodeBuild.setEnableOptimize(true);
        aHEWidgetNodeBuild.setStrategy(this.optimizeStrategy);
        return aHEWidgetNodeBuild;
    }
}
