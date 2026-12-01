package com.aliexpress.w.library.page.common.bean;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;
import kotlin.Metadata;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\b¨\u0006\f"}, d2 = {"Lcom/aliexpress/w/library/page/common/bean/ProcessBar;", "Ljava/io/Serializable;", "()V", "currentStep", "", "getCurrentStep", "()I", "setCurrentStep", "(I)V", "totalSteps", "getTotalSteps", "setTotalSteps", "module-w_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ProcessBar implements Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private int currentStep;
    private int totalSteps;

    public final int getCurrentStep() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1001158883") ? ((Integer) iSurgeon.surgeon$dispatch("1001158883", new Object[]{this})).intValue() : this.currentStep;
    }

    public final int getTotalSteps() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-200608059") ? ((Integer) iSurgeon.surgeon$dispatch("-200608059", new Object[]{this})).intValue() : this.totalSteps;
    }

    public final void setCurrentStep(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1891217799")) {
            iSurgeon.surgeon$dispatch("1891217799", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.currentStep = i12;
        }
    }

    public final void setTotalSteps(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1430961789")) {
            iSurgeon.surgeon$dispatch("1430961789", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.totalSteps = i12;
        }
    }
}
