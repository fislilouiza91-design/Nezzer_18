package of;

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.TouchDelegate;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a extends TouchDelegate {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Rect f64194c = new Rect();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ArrayList<TouchDelegate> f64195a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public TouchDelegate f64196b;

    public final void a(TouchDelegate touchDelegate) {
        if (this.f64195a == null) {
            this.f64195a = new ArrayList<>();
        }
        this.f64195a.add(touchDelegate);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0014  */
    @Override // android.view.TouchDelegate
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        TouchDelegate touchDelegate = null;
        if (action == 0) {
            ArrayList<TouchDelegate> arrayList = this.f64195a;
            if (arrayList != null) {
                for (TouchDelegate touchDelegate2 : arrayList) {
                    if (touchDelegate2 != null && touchDelegate2.onTouchEvent(motionEvent)) {
                        this.f64196b = touchDelegate2;
                        return true;
                    }
                }
            }
        } else if (action == 1) {
            TouchDelegate touchDelegate3 = this.f64196b;
            this.f64196b = null;
            touchDelegate = touchDelegate3;
        } else if (action == 2) {
            touchDelegate = this.f64196b;
        } else if (action == 3) {
            TouchDelegate touchDelegate4 = this.f64196b;
            this.f64196b = null;
            touchDelegate = touchDelegate4;
        }
        return touchDelegate != null && touchDelegate.onTouchEvent(motionEvent);
    }
}
