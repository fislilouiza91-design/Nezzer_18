package uc0;

import android.view.View;
import android.widget.TextView;
import com.aliexpress.component.marketing.MarketingPopupFragment;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class g extends a {
    public final TextView e;

    public g(View view, MarketingPopupFragment marketingPopupFragment) {
        super(view, marketingPopupFragment);
        this.e = (TextView) view.findViewById(2131366812);
        view.findViewById(2131363849);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // uc0.a
    public final void S(pc0.a aVar) {
        pc0.a.b bVar;
        if (aVar.b != 0 || (bVar = (pc0.a.b) aVar.a) == null) {
            return;
        }
        TextView textView = this.e;
        if (textView.getContext() != null) {
            textView.setText(bVar.a);
        }
    }
}
