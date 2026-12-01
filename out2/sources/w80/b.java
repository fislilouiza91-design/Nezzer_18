package w80;

import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.TextView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.placeorder.types.promocode.CouponCodePromotionV3Info;
import com.aliexpress.android.placeorder.ui.popup.code_popup.CouponCodeDialogV3Fragment;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b implements TextWatcher {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ CouponCodeDialogV3Fragment a;

    public b(CouponCodeDialogV3Fragment couponCodeDialogV3Fragment) {
        this.a = couponCodeDialogV3Fragment;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(@NotNull Editable editable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1222961527")) {
            iSurgeon.surgeon$dispatch("1222961527", new Object[]{this, editable});
        } else {
            i.f(editable, "s");
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(@NotNull CharSequence charSequence, int i, int i2, int i3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-424991444")) {
            iSurgeon.surgeon$dispatch("-424991444", new Object[]{this, charSequence, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3)});
        } else {
            i.f(charSequence, "s");
        }
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(@NotNull CharSequence charSequence, int i, int i2, int i3) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "292442060")) {
            iSurgeon.surgeon$dispatch("292442060", new Object[]{this, charSequence, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3)});
            return;
        }
        i.f(charSequence, "s");
        int length = charSequence.length();
        CouponCodeDialogV3Fragment couponCodeDialogV3Fragment = this.a;
        if (length == 0) {
            TextView textView = couponCodeDialogV3Fragment.q;
            if (textView == null) {
                i.o("bt_update_coupon_code_ok");
                throw null;
            }
            textView.setEnabled(false);
            TextView textView2 = couponCodeDialogV3Fragment.q;
            if (textView2 == null) {
                i.o("bt_update_coupon_code_ok");
                throw null;
            }
            textView2.setBackgroundResource(2131233725);
            View view = couponCodeDialogV3Fragment.t;
            if (view != null) {
                view.setVisibility(8);
                return;
            } else {
                i.o("fl_coupon_code_clear_icon");
                throw null;
            }
        }
        TextView textView3 = couponCodeDialogV3Fragment.q;
        if (textView3 == null) {
            i.o("bt_update_coupon_code_ok");
            throw null;
        }
        textView3.setEnabled(true);
        TextView textView4 = couponCodeDialogV3Fragment.q;
        if (textView4 == null) {
            i.o("bt_update_coupon_code_ok");
            throw null;
        }
        textView4.setBackgroundResource(2131233654);
        View view2 = couponCodeDialogV3Fragment.t;
        if (view2 == null) {
            i.o("fl_coupon_code_clear_icon");
            throw null;
        }
        view2.setVisibility(0);
        CouponCodePromotionV3Info couponCodePromotionV3Info = couponCodeDialogV3Fragment.u;
        couponCodeDialogV3Fragment.U2(couponCodePromotionV3Info != null ? couponCodePromotionV3Info.defaultTips : null, false);
    }
}
