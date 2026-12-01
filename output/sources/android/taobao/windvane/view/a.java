package android.taobao.windvane.view;

import android.view.View;
import android.widget.PopupWindow;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a implements PopupWindow.OnDismissListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c f1075a;

    public a(c cVar) {
        this.f1075a = cVar;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        c cVar = this.f1075a;
        if (!cVar.f1085h) {
            cVar.f1085h = true;
            return;
        }
        View childAt = cVar.f1083f.getChildAt(cVar.f1086i);
        if (childAt != null) {
            childAt.performClick();
        }
    }
}
