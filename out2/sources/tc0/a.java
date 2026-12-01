package tc0;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.aliexpress.component.marketing.MarketingPopupFragment;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import uc0.c;
import uc0.d;
import uc0.e;
import uc0.f;
import uc0.g;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a extends oc0.a {

    @NotNull
    public b c;

    @Override // oc0.a
    public final int getItemViewType(int i) {
        Object obj = this.a.get(i);
        i.b(obj, "mItems.get(position)");
        this.c.getClass();
        int i2 = ((pc0.a) obj).b;
        if (i2 == 0) {
            return 2131559934;
        }
        if (i2 == 1) {
            return 2131559933;
        }
        if (i2 == 2) {
            return 2131559928;
        }
        if (i2 == 3) {
            return 2131559930;
        }
        if (i2 == 4) {
            return 2131559929;
        }
        if (i2 != 5) {
            return i2 != 7 ? 2131559929 : 2131559927;
        }
        return 2131559931;
    }

    @Override // oc0.a
    @NotNull
    /* JADX INFO: renamed from: p */
    public final uc0.a onCreateViewHolder(@NotNull ViewGroup viewGroup, int i) {
        i.g(viewGroup, "parent");
        MarketingPopupFragment marketingPopupFragment = this.b;
        i.b(marketingPopupFragment, "mAdapterListener");
        this.c.getClass();
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(i, viewGroup, false);
        if (i == 2131559934) {
            return new g(viewInflate, marketingPopupFragment);
        }
        if (i == 2131559929) {
            return new d(viewInflate, marketingPopupFragment);
        }
        if (i == 2131559930) {
            return new c(viewInflate, marketingPopupFragment);
        }
        if (i == 2131559933) {
            return new uc0.i(viewInflate, marketingPopupFragment);
        }
        if (i == 2131559928) {
            return new uc0.b(viewInflate, marketingPopupFragment);
        }
        if (i == 2131559931) {
            return new e(viewInflate, marketingPopupFragment);
        }
        return i == 2131559927 ? new f(viewInflate, marketingPopupFragment) : new d(viewInflate, marketingPopupFragment);
    }
}
