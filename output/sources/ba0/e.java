package ba0;

import android.view.View;
import com.aliexpress.module.cart.dynamic_island.CartIslandViewModel;
import com.aliexpress.module.cart.dynamic_island.CartIslandViewModel$refresh$1;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class e implements e20.b, yu1.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f5726a;

    public /* synthetic */ e(Object obj) {
        this.f5726a = obj;
    }

    @Override // yu1.g
    public void accept(Object obj) {
        CartIslandViewModel.I1((CartIslandViewModel$refresh$1) this.f5726a, obj);
    }

    @Override // e20.b
    public void onInflateFinished(int i12, View view) {
        f.g((f) this.f5726a, view, i12);
    }
}
