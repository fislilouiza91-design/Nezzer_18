package of;

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.TouchDelegate;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a extends TouchDelegate {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Rect f15082c = new Rect();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ArrayList<TouchDelegate> f15083a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public TouchDelegate f15084b;

    public final void a(TouchDelegate touchDelegate) {
        if (this.f15083a == null) {
            this.f15083a = new ArrayList<>();
        }
        this.f15083a.add(touchDelegate);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0014  */
    @Override // android.view.TouchDelegate
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        TouchDelegate touchDelegate = null;
        if (action == 0) {
            ArrayList<TouchDelegate> arrayList = this.f15083a;
            if (arrayList != null) {
                for (TouchDelegate touchDelegate2 : arrayList) {
                    if (touchDelegate2 != null && touchDelegate2.onTouchEvent(motionEvent)) {
                        this.f15084b = touchDelegate2;
                        return true;
                    }
                }
            }
        } else if (action == 1) {
            TouchDelegate touchDelegate3 = this.f15084b;
            this.f15084b = null;
            touchDelegate = touchDelegate3;
        } else if (action == 2) {
            touchDelegate = this.f15084b;
        } else if (action == 3) {
            TouchDelegate touchDelegate4 = this.f15084b;
            this.f15084b = null;
            touchDelegate = touchDelegate4;
        }
        return touchDelegate != null && touchDelegate.onTouchEvent(motionEvent);
    }
}
