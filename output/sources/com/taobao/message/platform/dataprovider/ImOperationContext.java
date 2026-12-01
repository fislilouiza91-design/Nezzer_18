package com.taobao.message.platform.dataprovider;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.monitor.ImOperationScene;
import java.util.UUID;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class ImOperationContext {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private ImOperationScene mScene;
    private String traceID;

    public static class Builder {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        private ImOperationContext context;

        public Builder() {
            ImOperationContext imOperationContext = new ImOperationContext();
            this.context = imOperationContext;
            imOperationContext.mScene = ImOperationSceneList.UNKOWN.DEFAULT;
        }

        public ImOperationContext build() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-2101154401") ? (ImOperationContext) iSurgeon.surgeon$dispatch("-2101154401", new Object[]{this}) : this.context;
        }

        public Builder setScene(ImOperationScene imOperationScene) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "145928997")) {
                return (Builder) iSurgeon.surgeon$dispatch("145928997", new Object[]{this, imOperationScene});
            }
            this.context.mScene = imOperationScene;
            return this;
        }
    }

    public static ImOperationContext generateDefaultBuilder() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2105372055") ? (ImOperationContext) iSurgeon.surgeon$dispatch("-2105372055", new Object[0]) : new Builder().build();
    }

    public ImOperationScene getScene() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1176014769") ? (ImOperationScene) iSurgeon.surgeon$dispatch("-1176014769", new Object[]{this}) : this.mScene;
    }

    public String getTraceID() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "232736868") ? (String) iSurgeon.surgeon$dispatch("232736868", new Object[]{this}) : this.traceID;
    }

    private ImOperationContext() {
        this.traceID = UUID.randomUUID().toString();
    }
}
