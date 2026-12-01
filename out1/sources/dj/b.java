package dj;

import android.os.Handler;
import android.view.View;
import android.view.ViewTreeObserver;
import com.alibaba.felin.core.seekbar.FelinHintSeekBar;
import com.alibaba.felin.core.seekbar.FelinProgressHintDelegate;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b implements ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a f12961a;

    public b(a aVar) {
        this.f12961a = aVar;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        a aVar = this.f12961a;
        if (aVar.f10044a.getVisibility() != 0) {
            aVar.a();
            return;
        }
        boolean z10 = aVar.f10050g;
        aVar.f10050g = z10;
        if (z10) {
            Handler handler = aVar.f10056m;
            handler.removeCallbacksAndMessages(null);
            handler.post(new c(aVar));
            FelinProgressHintDelegate.c cVar = aVar.f10055l;
            FelinHintSeekBar felinHintSeekBar = aVar.f10044a;
            cVar.onProgressChanged(felinHintSeekBar, felinHintSeekBar.getProgress(), false);
        } else if (!aVar.f10057n) {
            aVar.a();
        }
        boolean z11 = aVar.f10051h;
        aVar.f10051h = z11;
        View view = aVar.f10046c;
        if (view != null) {
            view.setOnTouchListener(z11 ? aVar.f10058o : null);
        }
    }
}
