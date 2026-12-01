package rl0;

import android.widget.PopupWindow;
import com.aliexpress.module.cart.c4.C4CartChoiceBarView;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final /* synthetic */ class d implements PopupWindow.OnDismissListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f67520a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f67521b;

    public /* synthetic */ d(Object obj, int i12) {
        this.f67520a = i12;
        this.f67521b = obj;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        switch (this.f67520a) {
            case 0:
                C4CartChoiceBarView.f((C4CartChoiceBarView) this.f67521b);
                break;
            default:
                vu.c.c((vu.c) this.f67521b);
                break;
        }
    }
}
