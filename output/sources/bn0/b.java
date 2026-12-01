package bn0;

import android.content.DialogInterface;
import com.aliexpress.module.cointask.service.pojo.CoinTaskBean;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class b implements DialogInterface.OnDismissListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CoinTaskBean f5989a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f f5990b;

    public b(f fVar, CoinTaskBean coinTaskBean) {
        this.f5990b = fVar;
        this.f5989a = coinTaskBean;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        f fVar = this.f5990b;
        fVar.f5996b.post(new e(fVar, this.f5989a));
    }
}
