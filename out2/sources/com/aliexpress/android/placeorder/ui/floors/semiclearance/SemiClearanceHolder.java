package com.aliexpress.android.placeorder.ui.floors.semiclearance;

import android.text.SpannableStringBuilder;
import android.text.style.StyleSpan;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.global.verifysdk.sms.a;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.aliexpress.android.aeaicart.ui.widget.choicebar.CartChoiceBarView;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import u1.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aliexpress/android/placeorder/ui/floors/semiclearance/SemiClearanceHolder;", "Lcom/aliexpress/anc/core/container/vh/ANCHolder;", "Lcom/aliexpress/android/placeorder/ui/floors/semiclearance/SemiClearanceViewModel;", "harness-placeorder_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class SemiClearanceHolder extends ANCHolder<SemiClearanceViewModel> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final TextView a;

    @NotNull
    public final AppCompatTextView b;

    @NotNull
    public final TextView c;

    public SemiClearanceHolder(@NotNull View view) {
        super(view);
        View viewFindViewById = view.findViewById(2131365454);
        i.e(viewFindViewById, "itemView.findViewById(R.…i_semi_clearance_content)");
        this.a = (TextView) viewFindViewById;
        AppCompatTextView appCompatTextViewFindViewById = view.findViewById(2131365453);
        i.e(appCompatTextViewFindViewById, "itemView.findViewById(R.…emi_semi_clearance_arrow)");
        this.b = appCompatTextViewFindViewById;
        View viewFindViewById2 = view.findViewById(2131365455);
        i.e(viewFindViewById2, "itemView.findViewById(R.…mi_clearance_retain_hint)");
        this.c = (TextView) viewFindViewById2;
    }

    public static void S(SemiClearanceViewModel semiClearanceViewModel, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1200302104")) {
            iSurgeon.surgeon$dispatch("1200302104", new Object[]{semiClearanceViewModel, view});
            return;
        }
        i.f(semiClearanceViewModel, "$vm");
        semiClearanceViewModel.c1();
        semiClearanceViewModel.b1();
    }

    public final void T(SemiClearanceViewModel semiClearanceViewModel) {
        SpannableStringBuilder spannableStringBuilder;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1053820283")) {
            iSurgeon.surgeon$dispatch("-1053820283", new Object[]{this, semiClearanceViewModel});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1884465948")) {
            iSurgeon2.surgeon$dispatch("-1884465948", new Object[]{this, semiClearanceViewModel});
        } else {
            String title = semiClearanceViewModel.getTitle();
            String content = semiClearanceViewModel.getContent();
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "1506589775")) {
                spannableStringBuilder = (SpannableStringBuilder) iSurgeon3.surgeon$dispatch("1506589775", new Object[]{this, title, content});
            } else {
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                if (title != null) {
                    int length = spannableStringBuilder2.length();
                    spannableStringBuilder2.append((CharSequence) title);
                    spannableStringBuilder2.setSpan(new StyleSpan(1), length, spannableStringBuilder2.length(), 33);
                }
                if (title != null && content != null) {
                    spannableStringBuilder2.append((CharSequence) CartChoiceBarView.spaceAfterAmount);
                }
                if (content != null) {
                    spannableStringBuilder2.append((CharSequence) content);
                }
                spannableStringBuilder = spannableStringBuilder2;
            }
            int length2 = spannableStringBuilder.length();
            TextView textView = this.a;
            if (length2 == 0) {
                textView.setVisibility(8);
                textView.setOnClickListener(null);
                textView.setClickable(false);
            } else {
                textView.setVisibility(0);
                textView.setText(spannableStringBuilder);
                textView.setOnClickListener(new a(semiClearanceViewModel, 2));
            }
        }
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "840913390")) {
            iSurgeon4.surgeon$dispatch("840913390", new Object[]{this});
        } else {
            this.b.setText(com.aliexpress.service.utils.a.p(((RecyclerView.ViewHolder) this).itemView.getContext()) ? ((RecyclerView.ViewHolder) this).itemView.getContext().getString(2131888415) : ((RecyclerView.ViewHolder) this).itemView.getContext().getString(2131888419));
        }
        ISurgeon iSurgeon5 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon5, "-494332103")) {
            iSurgeon5.surgeon$dispatch("-494332103", new Object[]{this, semiClearanceViewModel});
        } else {
            String strA1 = semiClearanceViewModel.a1();
            TextView textView2 = this.c;
            if (strA1 == null) {
                textView2.setVisibility(8);
            } else {
                textView2.setVisibility(0);
                textView2.setText(b.a(strA1));
            }
        }
        semiClearanceViewModel.d1();
    }

    @Override // com.aliexpress.anc.core.container.vh.ANCHolder
    public final void onBind(dt.a aVar) {
        Object obj;
        SemiClearanceViewModel semiClearanceViewModel = (SemiClearanceViewModel) aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1818370726")) {
            iSurgeon.surgeon$dispatch("1818370726", new Object[]{this, semiClearanceViewModel});
            return;
        }
        if (semiClearanceViewModel == null) {
            return;
        }
        try {
            T(semiClearanceViewModel);
            obj = Result.constructor-impl(l.a);
        } catch (Throwable th) {
            obj = Result.constructor-impl(g.a(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            com.aliexpress.android.placeorder.viewmodel.i.b.a(th2);
        }
    }
}
