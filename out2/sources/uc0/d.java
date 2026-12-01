package uc0;

import android.view.View;
import android.widget.TextView;
import com.aliexpress.component.marketing.MarketingPopupFragment;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d extends a {
    public final TextView e;

    public d(View view, MarketingPopupFragment marketingPopupFragment) {
        super(view, marketingPopupFragment);
        this.e = (TextView) view.findViewById(2131367358);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // uc0.a
    public final void S(pc0.a aVar) {
        if (aVar.b == 4) {
            String str = ((pc0.a.C0182a) aVar.a).a;
            TextView textView = this.e;
            textView.setText(str);
            textView.setVisibility(0);
        }
    }
}
