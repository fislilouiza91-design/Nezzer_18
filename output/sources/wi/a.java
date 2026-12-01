package wi;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.view.MotionEvent;
import z41.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a extends Dialog {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f72100b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public b f72101a;

    @Override // android.app.Dialog
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        b bVar = this.f72101a;
        if (bVar == null || !bVar.onTouch(getWindow().getDecorView(), motionEvent)) {
            if (motionEvent.getAction() != 0) {
                return super.onTouchEvent(motionEvent);
            }
            Context context = getContext();
            if (context == null || !(context instanceof Activity)) {
                if (isShowing()) {
                    cancel();
                }
            } else if (!((Activity) context).isFinishing() && isShowing()) {
                cancel();
                return true;
            }
        }
        return true;
    }
}
