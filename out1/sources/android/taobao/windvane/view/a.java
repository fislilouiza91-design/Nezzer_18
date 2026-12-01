package android.taobao.windvane.view;

import android.view.View;
import android.widget.PopupWindow;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a implements PopupWindow.OnDismissListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c f549a;

    public a(c cVar) {
        this.f549a = cVar;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        c cVar = this.f549a;
        if (!cVar.f559h) {
            cVar.f559h = true;
            return;
        }
        View childAt = cVar.f557f.getChildAt(cVar.f560i);
        if (childAt != null) {
            childAt.performClick();
        }
    }
}
