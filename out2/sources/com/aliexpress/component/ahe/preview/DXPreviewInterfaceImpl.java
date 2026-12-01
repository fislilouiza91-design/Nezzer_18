package com.aliexpress.component.ahe.preview;

import androidx.annotation.Keep;
import com.ahe.android.hybridengine.x0;
import com.ahe.android.preview.AHETemplatePreviewActivity;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Keep
public class DXPreviewInterfaceImpl implements AHETemplatePreviewActivity.AHEPreviewInterface {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public void previewEngineDidInitialized(x0 x0Var) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-206450853")) {
            iSurgeon.surgeon$dispatch("-206450853", new Object[]{this, x0Var});
        }
    }
}
