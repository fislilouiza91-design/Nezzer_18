package ht0;

import android.widget.PopupWindow;
import com.aliexpress.android.aeaicart.ui.widget.choicebar.UniCartChoiceBarView;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final /* synthetic */ class a implements PopupWindow.OnDismissListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f55284a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f55285b;

    public /* synthetic */ a(Object obj, int i12) {
        this.f55284a = i12;
        this.f55285b = obj;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        switch (this.f55284a) {
            case 0:
                b.a((b) this.f55285b);
                break;
            default:
                UniCartChoiceBarView.d((UniCartChoiceBarView) this.f55285b);
                break;
        }
    }
}
