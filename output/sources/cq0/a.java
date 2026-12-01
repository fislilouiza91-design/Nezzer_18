package cq0;

import android.view.View;
import com.alibaba.aliexpress.android.search.core.dsa.DSAPopupActivityV2;
import com.aliexpress.module.home.homev3.view.dialog.HomeBenefitSheetFragment;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final /* synthetic */ class a implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f50372a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f50373b;

    public /* synthetic */ a(Object obj, int i12) {
        this.f50372a = i12;
        this.f50373b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f50372a) {
            case 0:
                HomeBenefitSheetFragment.E2((HomeBenefitSheetFragment) this.f50373b, view);
                break;
            case 1:
                xk0.a.F2((xk0.a) this.f50373b, view);
                break;
            default:
                DSAPopupActivityV2.n((DSAPopupActivityV2) this.f50373b, view);
                break;
        }
    }
}
