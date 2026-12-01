package oc0;

import ag0.i;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.aliexpress.component.marketing.MarketingPopupFragment;
import com.aliexpress.service.nav.Nav;
import com.aliexpress.service.utils.l;
import java.util.ArrayList;
import uc0.b;
import uc0.c;
import uc0.d;
import uc0.e;
import uc0.f;
import uc0.g;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class a extends RecyclerView.Adapter<uc0.a> implements View.OnClickListener {
    public ArrayList a;
    public MarketingPopupFragment b;

    public final int getItemCount() {
        return this.a.size();
    }

    public int getItemViewType(int i) {
        return ((pc0.a) this.a.get(i)).b;
    }

    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        ((uc0.a) viewHolder).S((pc0.a) this.a.get(i));
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        try {
            if (view.getId() == 2131368458 && (view.getTag() instanceof String)) {
                Nav.d(this.b.getActivity()).z((String) view.getTag());
                l.c("MarketingPopupAdapter", "Unexpected Click Listener Invoked", new Object[0]);
            }
        } catch (Exception e) {
            l.d("MarketingPopupAdapter", e, new Object[0]);
        }
    }

    @Override // 
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public uc0.a onCreateViewHolder(ViewGroup viewGroup, int i) {
        MarketingPopupFragment marketingPopupFragment = this.b;
        if (i == 0) {
            return new g(i.a(viewGroup, 2131559934, viewGroup, false), marketingPopupFragment);
        }
        if (i == 1) {
            return new uc0.i(i.a(viewGroup, 2131559932, viewGroup, false), marketingPopupFragment);
        }
        if (i == 2) {
            return new b(i.a(viewGroup, 2131559928, viewGroup, false), marketingPopupFragment);
        }
        if (i == 3) {
            return new c(i.a(viewGroup, 2131559930, viewGroup, false), marketingPopupFragment);
        }
        if (i == 4) {
            return new d(i.a(viewGroup, 2131559929, viewGroup, false), marketingPopupFragment);
        }
        if (i == 5) {
            return new e(i.a(viewGroup, 2131559928, viewGroup, false), marketingPopupFragment);
        }
        if (i != 7) {
            return null;
        }
        return new f(i.a(viewGroup, 2131559927, viewGroup, false), marketingPopupFragment);
    }
}
