package d90;

import android.content.Context;
import android.view.View;
import com.aliexpress.module.addon.anc.biz.components.checkout.ANCCheckoutVH;
import com.aliexpress.module.view.widgets.remindview.MsgRemindViewImpl;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class a implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f51102a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f51103b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f51104c;

    public /* synthetic */ a(Object obj, Object obj2, int i12) {
        this.f51102a = i12;
        this.f51103b = obj;
        this.f51104c = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f51102a) {
            case 0:
                b.B((b) this.f51103b, (e.a) this.f51104c, view);
                break;
            case 1:
                ANCCheckoutVH.VH.T((ANCCheckoutVH) this.f51103b, (ANCCheckoutVH.VH) this.f51104c, view);
                break;
            default:
                MsgRemindViewImpl.b((MsgRemindViewImpl) this.f51103b, (Context) this.f51104c, view);
                break;
        }
    }
}
