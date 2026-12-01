package dj;

import android.os.Handler;
import android.view.View;
import android.view.ViewTreeObserver;
import com.alibaba.felin.core.seekbar.FelinHintSeekBar;
import com.alibaba.felin.core.seekbar.FelinProgressHintDelegate;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b implements ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a f51374a;

    public b(a aVar) {
        this.f51374a = aVar;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        a aVar = this.f51374a;
        if (aVar.f12153a.getVisibility() != 0) {
            aVar.a();
            return;
        }
        boolean z12 = aVar.f12159g;
        aVar.f12159g = z12;
        if (z12) {
            Handler handler = aVar.f12165m;
            handler.removeCallbacksAndMessages(null);
            handler.post(new c(aVar));
            FelinProgressHintDelegate.c cVar = aVar.f12164l;
            FelinHintSeekBar felinHintSeekBar = aVar.f12153a;
            cVar.onProgressChanged(felinHintSeekBar, felinHintSeekBar.getProgress(), false);
        } else if (!aVar.f12166n) {
            aVar.a();
        }
        boolean z13 = aVar.f12160h;
        aVar.f12160h = z13;
        View view = aVar.f12155c;
        if (view != null) {
            view.setOnTouchListener(z13 ? aVar.f12167o : null);
        }
    }
}
