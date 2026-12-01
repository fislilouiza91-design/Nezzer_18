package uc0;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.aliexpress.component.marketing.MarketingPopupFragment;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public abstract class a extends RecyclerView.ViewHolder implements eg0.e {
    public final MarketingPopupFragment a;
    public final View b;
    public Object c;
    public int d;

    public a(View view, MarketingPopupFragment marketingPopupFragment) {
        super(view);
        this.b = view;
        this.a = marketingPopupFragment;
    }

    public abstract void S(pc0.a aVar);

    public final void T(TextView textView) {
        Context context = textView.getContext();
        int i = this.d;
        if (i != 0) {
            textView.setWidth(i);
            return;
        }
        String string = context.getString(2131887575);
        String string2 = context.getString(2131887577);
        String string3 = context.getString(2131887546);
        if (string.length() < string2.length()) {
            string = string2;
        }
        if (string.length() >= string3.length()) {
            string3 = string;
        }
        Rect rect = new Rect();
        textView.getPaint().getTextBounds(string3, 0, string3.length(), rect);
        int iA = com.aliexpress.service.utils.a.a(context, 2.0f) + rect.width();
        this.d = iA;
        if (iA > com.aliexpress.service.utils.a.a(context, 135.0f)) {
            this.d = com.aliexpress.service.utils.a.a(context, 135.0f);
        }
        textView.setWidth(this.d);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [eg0.e, java.lang.Object] */
    public final boolean dispatch(eg0.a<?> aVar) {
        ?? r0 = this.c;
        return r0 != 0 && r0.dispatch(aVar);
    }

    public final boolean handleEvent(eg0.a<?> aVar) {
        return false;
    }

    public final void setDispatchHandler(eg0.e eVar) {
        this.c = eVar;
    }
}
