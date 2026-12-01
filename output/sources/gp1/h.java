package gp1;

import android.text.Editable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.component.inputpanel.InputPanelPresenter;
import com.lazada.msg.ui.quickandautoreply.sellerquickreplypanel.SellerQuickReplyPanel;
import com.taobao.message.opensdk.component.BasePresenter;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class h implements BasePresenter, InputPanelPresenter.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public SellerQuickReplyPanel f53831a;

    @Override // com.lazada.msg.ui.component.inputpanel.InputPanelPresenter.a
    public final boolean a(Editable editable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-870350532")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-870350532", new Object[]{this, editable})).booleanValue();
        }
        return false;
    }

    @Override // com.lazada.msg.ui.component.inputpanel.InputPanelPresenter.a
    public final boolean b(int i12, int i13, int i14, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "314893518")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("314893518", new Object[]{this, str, Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14)})).booleanValue();
        }
        SellerQuickReplyPanel sellerQuickReplyPanel = this.f53831a;
        if (sellerQuickReplyPanel != null) {
            sellerQuickReplyPanel.doFilterQuickReplyKeyWork(str);
        }
        return false;
    }

    @Override // com.taobao.message.opensdk.component.BasePresenter
    public final /* synthetic */ void destroy() {
        tr1.a.a(this);
    }

    @Override // com.taobao.message.opensdk.component.BasePresenter
    public final void start() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2136671995")) {
            iSurgeon.surgeon$dispatch("-2136671995", new Object[]{this});
        }
    }

    @Override // com.taobao.message.opensdk.component.BasePresenter
    public final /* synthetic */ void stop() {
        tr1.a.b(this);
    }
}
