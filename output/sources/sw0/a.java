package sw0;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import com.aliexpress.module.placeorder.biz.pickup.galaxy.ShippingPickupVH$create$1;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final /* synthetic */ class a implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f68594a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f68595b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f68596c;

    public /* synthetic */ a(Object obj, Object obj2, int i12) {
        this.f68594a = i12;
        this.f68595b = obj;
        this.f68596c = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f68594a) {
            case 0:
                ShippingPickupVH$create$1.W((c) this.f68595b, (ViewGroup) this.f68596c, view);
                break;
            default:
                zg.b.a((Activity) this.f68595b, (zg.b) this.f68596c, view);
                break;
        }
    }
}
