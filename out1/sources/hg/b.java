package hg;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.utils.l;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a f13782a;

    public b(a aVar) {
        this.f13782a = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        a aVar = this.f13782a;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1218981228")) {
            iSurgeon.surgeon$dispatch("-1218981228", new Object[]{this});
            return;
        }
        try {
            a.f(aVar, this);
        } catch (Exception e10) {
            l.b("AESplash.AnimationListSplashViewPagerAdapter", "startImageAnimation, imageOnComplete error, position: " + aVar.f13775i, e10, new Object[0]);
        }
    }
}
