package ad1;

import android.view.View;
import com.aliexpress.android.moduleaisku.ui.AISkuNPANCBottomBarVHV2;
import com.aliexpress.module.addon.anc.biz.components.search.SearchExploreItems;
import com.aliexpress.w.counter.CounterActivity;
import i70.c;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final /* synthetic */ class b implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f489a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f490b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f491c;

    public /* synthetic */ b(Object obj, Object obj2, int i12) {
        this.f489a = i12;
        this.f490b = obj;
        this.f491c = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f489a) {
            case 0:
                CounterActivity.n(view, (CounterActivity) this.f490b, (kv1.a) this.f491c);
                break;
            case 1:
                AISkuNPANCBottomBarVHV2.T(view, (AISkuNPANCBottomBarVHV2) this.f491c, (c.a) this.f490b);
                break;
            default:
                oi0.b.a.S((oi0.b) this.f490b, (SearchExploreItems) this.f491c, view);
                break;
        }
    }
}
