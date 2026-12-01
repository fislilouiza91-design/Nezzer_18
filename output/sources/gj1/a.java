package gj1;

import android.R;
import android.app.Dialog;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class a implements View.OnTouchListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final Dialog f53739a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f53740b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f53741c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f53742d;

    public a(@NonNull Dialog dialog, @NonNull Rect rect) {
        this.f53739a = dialog;
        this.f53740b = rect.left;
        this.f53741c = rect.top;
        this.f53742d = ViewConfiguration.get(dialog.getContext()).getScaledWindowTouchSlop();
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(@NonNull View view, @NonNull MotionEvent motionEvent) {
        View viewFindViewById = view.findViewById(R.id.content);
        int left = viewFindViewById.getLeft() + this.f53740b;
        int width = viewFindViewById.getWidth() + left;
        int top = viewFindViewById.getTop() + this.f53741c;
        if (new RectF(left, top, width, viewFindViewById.getHeight() + top).contains(motionEvent.getX(), motionEvent.getY())) {
            return false;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        if (motionEvent.getAction() == 1) {
            motionEventObtain.setAction(4);
        }
        if (Build.VERSION.SDK_INT < 28) {
            motionEventObtain.setAction(0);
            int i12 = this.f53742d;
            motionEventObtain.setLocation((-i12) - 1, (-i12) - 1);
        }
        view.performClick();
        return this.f53739a.onTouchEvent(motionEventObtain);
    }
}
