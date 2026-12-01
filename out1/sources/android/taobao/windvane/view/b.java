package android.taobao.windvane.view;

import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b implements View.OnTouchListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Button f550a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c f551b;

    public b(c cVar, Button button) {
        this.f551b = cVar;
        this.f550a = button;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        int top = this.f551b.f557f.getTop();
        int y10 = (int) motionEvent.getY();
        if (motionEvent.getAction() == 1 && y10 < top) {
            this.f550a.performClick();
        }
        return true;
    }
}
