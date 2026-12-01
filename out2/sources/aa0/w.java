package aa0;

import android.app.Application;
import android.graphics.Bitmap;
import com.alibaba.fastjson.JSONObject;
import com.aliexpress.android.aeaicart.ui.recommend.AddOnRecommendListPage;
import com.aliexpress.module.cart.dynamic_island.DynamicIslandImpl;
import com.aliexpress.module.home.kr.anc.tab.KRHomeFragmentV5;
import com.facebook.login.widget.ToolTipPopup;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class w implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ w(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                z.d((Application) this.b);
                break;
            case 1:
                AddOnRecommendListPage.d((AddOnRecommendListPage) this.b);
                break;
            case 2:
                DynamicIslandImpl.b((DynamicIslandImpl.initIslandBarView.3) this.b);
                break;
            case 3:
                KRHomeFragmentV5.O2((KRHomeFragmentV5) this.b);
                break;
            case 4:
                ToolTipPopup toolTipPopup = (ToolTipPopup) this.b;
                if (!dh1.a.b(ToolTipPopup.class)) {
                    try {
                        kotlin.jvm.internal.i.f(toolTipPopup, "this$0");
                        toolTipPopup.a();
                    } catch (Throwable th) {
                        dh1.a.a(ToolTipPopup.class, th);
                        return;
                    }
                    break;
                }
                break;
            case 5:
                nr.a.a((Bitmap) this.b);
                break;
            default:
                ur.b.b((JSONObject) this.b);
                break;
        }
    }
}
