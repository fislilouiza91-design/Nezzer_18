package androidx.p001activity;

import android.app.Application;
import androidx.fragment.app.strictmode.Violation;
import com.alibaba.aliexpresshd.home.ui.MainActivity;
import com.alibaba.aliexpresshd.home.ui.MainActivity$registerHomeTabCmd$1;
import com.aliexpress.adc.ssr.chunk.FirstChunkProcessor;
import com.aliexpress.android.moduleaidetail.ui.bottombar.AIDetailBottomBarHelper;
import com.aliexpress.android.moduleaisku.ui.component.propview.flat.AISkuNPSKUFlatStylePropertyValuesView;
import com.aliexpress.module.home.kr.anc.tab.KRHomeFragmentV5;
import com.aliexpress.module.qrcode.view.QRScanActivity;
import com.aliexpress.sky.user.ui.newloginandregister.view.SkyLoginOrRegisterFragment;
import com.aliexpress.sky.user.ui.newloginandregister.view.u0;
import ut.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class i implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f658a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f659b;

    public /* synthetic */ i(Object obj, int i10) {
        this.f658a = i10;
        this.f659b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f658a) {
            case 0:
                j.onBackPressedDispatcher$lambda$1((j) this.f659b);
                return;
            case 1:
                MainActivity$registerHomeTabCmd$1.c((MainActivity) this.f659b);
                return;
            case 2:
                FirstChunkProcessor.d((FirstChunkProcessor) this.f659b);
                return;
            case 3:
                AIDetailBottomBarHelper.e((AIDetailBottomBarHelper) this.f659b);
                return;
            case 4:
                AISkuNPSKUFlatStylePropertyValuesView.a((AISkuNPSKUFlatStylePropertyValuesView) this.f659b);
                return;
            case 5:
                KRHomeFragmentV5.g3((KRHomeFragmentV5) this.f659b);
                return;
            case 6:
                QRScanActivity qRScanActivity = (QRScanActivity) this.f659b;
                if (qRScanActivity.h) {
                    return;
                }
                qRScanActivity.f.setVisibility(8);
                qRScanActivity.g.setVisibility(8);
                return;
            case 7:
                u0.c((SkyLoginOrRegisterFragment) this.f659b);
                return;
            case 8:
                Violation violation = (Violation) this.f659b;
                kotlin.jvm.internal.i.f(violation, "$violation");
                throw violation;
            case 9:
                lv.i.a((Application) this.f659b);
                return;
            default:
                c.a((c) this.f659b);
                return;
        }
    }

    public /* synthetic */ i(String str, Violation violation) {
        this.f658a = 8;
        this.f659b = violation;
    }
}
