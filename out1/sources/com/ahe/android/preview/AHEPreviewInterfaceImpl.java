package com.ahe.android.preview;

import android.widget.Toast;
import androidx.annotation.Keep;
import com.ahe.android.hybridengine.AHEAbsEventHandler;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.x0;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Keep
public class AHEPreviewInterfaceImpl implements AHETemplatePreviewActivity.AHEPreviewInterface {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // com.ahe.android.preview.AHETemplatePreviewActivity.AHEPreviewInterface
    public void previewEngineDidInitialized(final x0 x0Var) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1775206455")) {
            iSurgeon.surgeon$dispatch("-1775206455", new Object[]{this, x0Var});
        } else {
            x0Var.n(r5.a.a(), new AHEAbsEventHandler() { // from class: com.ahe.android.preview.AHEPreviewInterfaceImpl.1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                @Override // com.ahe.android.hybridengine.AHEAbsEventHandler, com.ahe.android.hybridengine.a1
                public void handleEvent(p4.c cVar, Object[] objArr, AHERuntimeContext aHERuntimeContext) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-1415152170")) {
                        iSurgeon2.surgeon$dispatch("-1415152170", new Object[]{this, cVar, objArr, aHERuntimeContext});
                        return;
                    }
                    if (cVar instanceof p4.a) {
                        ((p4.a) cVar).j();
                    }
                    String string = objArr != null ? objArr.toString() : null;
                    Toast.makeText(x0.g(), "收到点击 参数为: " + string, 0).show();
                }
            });
        }
    }
}
