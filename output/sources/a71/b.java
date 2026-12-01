package a71;

import android.view.View;
import com.aliexpress.module.cart.anc.biz.components.summary_tab.UsSummaryTabVH;
import com.aliexpress.sky.user.ui.relocate.CheckIPResultPojo;
import com.aliexpress.sky.user.ui.relocate.CountryConfirmBottomDialog;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final /* synthetic */ class b implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f273a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f274b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f275c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f276d;

    public /* synthetic */ b(int i12, Object obj, Object obj2, Object obj3) {
        this.f273a = i12;
        this.f274b = obj;
        this.f275c = obj2;
        this.f276d = obj3;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f273a) {
            case 0:
                CountryConfirmBottomDialog.G2((CountryConfirmBottomDialog) this.f274b, (String) this.f275c, (CheckIPResultPojo.CountryCheckInfo) this.f276d, view);
                break;
            default:
                UsSummaryTabVH.AEGCartSummaryViewHolder.X((UsSummaryTabVH.AEGCartSummaryViewHolder) this.f274b, (View) this.f275c, (im0.a) this.f276d, view);
                break;
        }
    }
}
