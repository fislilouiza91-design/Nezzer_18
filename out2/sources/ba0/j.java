package ba0;

import android.view.View;
import com.aliexpress.module.myae.anc.ANCMyAEMainViewModel;
import com.aliexpress.module.qrcode.view.QRCodeImageSearchActivity;
import com.aliexpress.module.qrcode.view.r;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class j implements e20.b, yu1.g, com.aliexpress.module.imagesearch.adpater.c {
    public final /* synthetic */ Object a;

    public void accept(Object obj) {
        ANCMyAEMainViewModel.p1((ANCMyAEMainViewModel.refresh.1) this.a, obj);
    }

    public void c(r.b bVar) {
        int i = QRCodeImageSearchActivity.ARSCAN_INDEX;
        QRCodeImageSearchActivity qRCodeImageSearchActivity = (QRCodeImageSearchActivity) this.a;
        qRCodeImageSearchActivity.E("recentpic");
        long jC = wf1.d.a().c(bVar.c, bVar.a);
        ox0.a aVar = qRCodeImageSearchActivity.x;
        aVar.d(qRCodeImageSearchActivity, new ox0.a.d(jC, bVar.a), false, aVar.g(), "recentpic", bVar.c);
        if (qRCodeImageSearchActivity.o.isOpen()) {
            ge0.b.e(qRCodeImageSearchActivity.getPage(), "album_pic_click", qRCodeImageSearchActivity.getSPM_A() + "." + qRCodeImageSearchActivity.getSPM_B() + ".album_pic.0");
            return;
        }
        ge0.b.e(qRCodeImageSearchActivity.getPage(), "bottom_album_pic_click", qRCodeImageSearchActivity.getSPM_A() + "." + qRCodeImageSearchActivity.getSPM_B() + ".bottom_album_pic.0");
    }

    @Override // e20.b
    public void onInflateFinished(int i, View view) {
        k.f((k) this.a, view, i);
    }
}
