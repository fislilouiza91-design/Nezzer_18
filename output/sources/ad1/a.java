package ad1;

import android.view.View;
import com.aliexpress.module.cart.manage.d;
import com.aliexpress.module.cart.manage.data.ReachLimitProduct;
import com.aliexpress.w.counter.CounterActivity;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final /* synthetic */ class a implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f486a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f487b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f488c;

    public /* synthetic */ a(Object obj, Object obj2, int i12) {
        this.f486a = i12;
        this.f487b = obj;
        this.f488c = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f486a) {
            case 0:
                CounterActivity.o(view, (CounterActivity) this.f488c, (kv1.a) this.f487b);
                break;
            default:
                d.a.C0250a.C0251a.S((d.a.C0250a) this.f487b, (ReachLimitProduct) this.f488c, view);
                break;
        }
    }
}
