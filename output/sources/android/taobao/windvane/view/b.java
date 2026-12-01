package android.taobao.windvane.view;

import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b implements View.OnTouchListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Button f1076a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c f1077b;

    public b(c cVar, Button button) {
        this.f1077b = cVar;
        this.f1076a = button;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        int top = this.f1077b.f1083f.getTop();
        int y12 = (int) motionEvent.getY();
        if (motionEvent.getAction() == 1 && y12 < top) {
            this.f1076a.performClick();
        }
        return true;
    }
}
