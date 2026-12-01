package bq0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.home.homev3.view.SplashAnimateTitleView;
import kotlin.jvm.internal.Ref$IntRef;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class c implements Runnable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Ref$IntRef f6100a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ char[] f6101b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ StringBuffer f6102c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SplashAnimateTitleView f6103d;

    public c(Ref$IntRef ref$IntRef, char[] cArr, StringBuffer stringBuffer, SplashAnimateTitleView splashAnimateTitleView) {
        this.f6100a = ref$IntRef;
        this.f6101b = cArr;
        this.f6102c = stringBuffer;
        this.f6103d = splashAnimateTitleView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-496685766")) {
            iSurgeon.surgeon$dispatch("-496685766", new Object[]{this});
            return;
        }
        Ref$IntRef ref$IntRef = this.f6100a;
        int i12 = ref$IntRef.element;
        char[] cArr = this.f6101b;
        if (i12 < cArr.length) {
            ref$IntRef.element = 1 + i12;
            char c12 = cArr[i12];
            StringBuffer stringBuffer = this.f6102c;
            stringBuffer.append(c12);
            String string = stringBuffer.toString();
            SplashAnimateTitleView splashAnimateTitleView = this.f6103d;
            splashAnimateTitleView.setText(string);
            splashAnimateTitleView.f31358a.postDelayed(this, splashAnimateTitleView.getTime());
        }
    }
}
