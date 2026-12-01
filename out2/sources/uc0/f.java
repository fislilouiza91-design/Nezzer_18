package uc0;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.aliexpress.common.util.ToastUtil;
import com.aliexpress.component.marketing.MarketingPopupFragment;
import com.aliexpress.component.marketing.pojo.PromoCode;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class f extends a implements View.OnClickListener {
    public final TextView e;
    public final TextView f;
    public String g;

    public f(View view, MarketingPopupFragment marketingPopupFragment) {
        super(view, marketingPopupFragment);
        this.e = (TextView) view.findViewById(2131367233);
        this.f = (TextView) view.findViewById(2131367234);
        ((ViewGroup) view.findViewById(2131364794)).setOnClickListener(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // uc0.a
    public final void S(pc0.a aVar) {
        PromoCode promoCode;
        if (aVar.b != 7 || (promoCode = (PromoCode) aVar.a) == null) {
            return;
        }
        String str = promoCode.promoCode;
        this.g = str;
        this.e.setText(str);
        this.f.setText(promoCode.promoCodeText);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (TextUtils.isEmpty(this.g)) {
            return;
        }
        ClipboardManager clipboardManager = (ClipboardManager) com.aidc.immortal.a.a.getSystemService("clipboard");
        if (clipboardManager != null) {
            clipboardManager.setPrimaryClip(ClipData.newPlainText(null, this.g));
        }
        ToastUtil.b(((RecyclerView.ViewHolder) this).itemView.getContext(), 0, this.b.getContext().getString(2131891338));
        MarketingPopupFragment marketingPopupFragment = this.a;
        if (marketingPopupFragment != null) {
            marketingPopupFragment.J2("promoCodeCopied", null);
        }
    }
}
