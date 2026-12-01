package of;

import android.graphics.Rect;
import android.view.TouchDelegate;
import android.view.View;
import com.alibaba.aliexpress.res.widget.iconfont.IconView;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ IconView f15085a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f15086b;

    public b(IconView iconView, int i10) {
        this.f15085a = iconView;
        this.f15086b = i10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Rect rect = new Rect();
        IconView iconView = this.f15085a;
        iconView.getHitRect(rect);
        int iWidth = rect.width();
        int i10 = this.f15086b;
        int i11 = (i10 - iWidth) / 2;
        int iHeight = (i10 - rect.height()) / 2;
        rect.left -= i11;
        rect.top -= iHeight;
        rect.right += i11;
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
            a aVar = new a(a.f15082c, view);
            aVar.a(touchDelegate);
            aVar.a(new TouchDelegate(rect, iconView));
            view.setTouchDelegate(aVar);
        }
    }
}
