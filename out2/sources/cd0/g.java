package cd0;

import android.widget.TextView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.alibaba.global.payment.ui.widgets.KlarnaView;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.countrypickerv3.SelectCountryFragmentV2;
import com.aliexpress.component.countrypickerv3.weight.RegionListView;
import com.aliexpress.module.global.payment.test.AEFrontPaymentSceneTestFragment;
import com.aliexpress.module.home.kr.anc.tab.KRHomeFragmentV5;
import com.aliexpress.module.qrcode.view.QRCodeImageSearchActivity;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class g implements d61.f.a, mk.a.a, yu1.g, SwipeRefreshLayout.g, RegionListView.a {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ g(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // com.aliexpress.component.countrypickerv3.weight.RegionListView.a
    public void a(RegionListView.c cVar, HashMap map) {
        SelectCountryFragmentV2 selectCountryFragmentV2 = (SelectCountryFragmentV2) this.b;
        selectCountryFragmentV2.d.setText(InitSecurityBridge.BLANK_STRING);
        selectCountryFragmentV2.m.o(cVar, map);
    }

    public void accept(Object obj) {
        com.aliexpress.module.global.payment.test.b.L2((AEFrontPaymentSceneTestFragment.startMockTest.2) this.b, obj);
    }

    public void c(TextView textView) {
        KlarnaView.f((KlarnaView) this.b, textView);
    }

    public void onRefresh() {
        KRHomeFragmentV5.P2((KRHomeFragmentV5) this.b);
    }

    public Object run(d61.f.b bVar) {
        switch (this.a) {
            case 0:
                return h.g((i) this.b, (d61.f.e) bVar);
            default:
                QRCodeImageSearchActivity.o((QRCodeImageSearchActivity) this.b);
                return null;
        }
    }
}
