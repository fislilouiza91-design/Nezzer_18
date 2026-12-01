package o20;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.taobao.android.ultron.common.ValidateResult;
import com.taobao.android.ultron.common.model.IDMComponent;
import w20.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a extends ValidateResult {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public String a;
    public boolean b = true;
    public IGalaxyComponent c;

    public final void a(IGalaxyComponent iGalaxyComponent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1678587923")) {
            iSurgeon.surgeon$dispatch("-1678587923", new Object[]{this, iGalaxyComponent});
        } else {
            this.c = iGalaxyComponent;
        }
    }

    public final IDMComponent getValidateFailedComponent() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "402550973") ? (IGalaxyComponent) iSurgeon.surgeon$dispatch("402550973", new Object[]{this}) : this.c;
    }

    public final String getValidateFailedMsg() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "746407898") ? (String) iSurgeon.surgeon$dispatch("746407898", new Object[]{this}) : this.a;
    }

    public final boolean getValidateState() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "454501981") ? ((Boolean) iSurgeon.surgeon$dispatch("454501981", new Object[]{this})).booleanValue() : this.b;
    }

    @Deprecated
    public final void setValidateFailedComponent(IDMComponent iDMComponent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1420175870")) {
            iSurgeon.surgeon$dispatch("1420175870", new Object[]{this, iDMComponent});
        } else if (iDMComponent instanceof IGalaxyComponent) {
            a((IGalaxyComponent) iDMComponent);
        } else {
            b.b("setValidateFailedComponent(IGalaxyComponent)");
        }
    }

    public final void setValidateFailedMsg(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1620164132")) {
            iSurgeon.surgeon$dispatch("-1620164132", new Object[]{this, str});
        } else {
            this.a = str;
        }
    }

    public final void setValidateState(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "593781775")) {
            iSurgeon.surgeon$dispatch("593781775", new Object[]{this, Boolean.valueOf(z)});
        } else {
            this.b = z;
        }
    }
}
