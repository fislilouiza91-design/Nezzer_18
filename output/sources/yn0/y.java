package yn0;

import android.view.View;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.feedback.pojo.ProductEvaluationItem;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class y implements View.OnClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ProductEvaluationItem f74750a;

    public y(ProductEvaluationItem productEvaluationItem) {
        this.f74750a = productEvaluationItem;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1201295883")) {
            iSurgeon.surgeon$dispatch("1201295883", new Object[]{this, view});
            return;
        }
        HashMap map = new HashMap();
        map.put("id", this.f74750a.skuId);
        EventCenter.b().d(EventBean.build(EventType.build("go_to_sku_from_evaluate", 1801), map));
    }
}
