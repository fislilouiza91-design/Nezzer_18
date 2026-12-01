package of;

import android.graphics.Rect;
import android.view.TouchDelegate;
import android.view.View;
import com.alibaba.aliexpress.res.widget.iconfont.IconView;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ IconView f64197a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f64198b;

    public b(IconView iconView, int i12) {
        this.f64197a = iconView;
        this.f64198b = i12;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Rect rect = new Rect();
        IconView iconView = this.f64197a;
        iconView.getHitRect(rect);
        int iWidth = rect.width();
        int i12 = this.f64198b;
        int i13 = (i12 - iWidth) / 2;
        int iHeight = (i12 - rect.height()) / 2;
        rect.left -= i13;
        rect.top -= iHeight;
        rect.right += i13;
        rect.bottom += iHeight;
        Object parent = iconView.getParent();
        if (parent instanceof View) {
            View view = (View) parent;
            TouchDelegate touchDelegate = view.getTouchDelegate();
            if (touchDelegate instanceof a) {
                ((a) touchDelegate).a(new TouchDelegate(rect, iconView));
                return;
            }
            if (touchDelegate == null) {
                view.setTouchDelegate(new TouchDelegate(rect, iconView));
                return;
            }
            a aVar = new a(a.f64194c, view);
            aVar.a(touchDelegate);
            aVar.a(new TouchDelegate(rect, iconView));
            view.setTouchDelegate(aVar);
        }
    }
}
