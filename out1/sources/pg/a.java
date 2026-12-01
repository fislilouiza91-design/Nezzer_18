package pg;

import android.view.ViewTreeObserver;
import com.alibaba.aliexpresshd.notification.headsup.view.HeadsUpViewPresenter;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a implements ViewTreeObserver.OnPreDrawListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15303a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ HeadsUpViewPresenter f15304b;

    public a(HeadsUpViewPresenter headsUpViewPresenter, int i10) {
        this.f15304b = headsUpViewPresenter;
        this.f15303a = i10;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1325189427")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1325189427", new Object[]{this})).booleanValue();
        }
        HeadsUpViewPresenter headsUpViewPresenter = this.f15304b;
        headsUpViewPresenter.f8615e.getViewTreeObserver().removeOnPreDrawListener(this);
        headsUpViewPresenter.f8623m = null;
        HeadsUpViewPresenter.a(headsUpViewPresenter, this.f15303a);
        return false;
    }
}
