package com.aliexpress.android.moduleaidetail.ui.floor.price;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.aliexpress.android.aeaicart.ui.floor.o;
import com.aliexpress.android.moduleaidetail.ui.base.AIDetailBaseHolder;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import st.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class MinPrice30DProvider extends a<y60.a> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aliexpress/android/moduleaidetail/ui/floor/price/MinPrice30DProvider$MinPrice30DHolder;", "Lcom/aliexpress/android/moduleaidetail/ui/base/AIDetailBaseHolder;", "Ly60/a;", "module-aidetail_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class MinPrice30DHolder extends AIDetailBaseHolder<y60.a> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final TextView e;

        public MinPrice30DHolder(@NotNull View view) {
            super(view, null);
            View viewFindViewById = view.findViewById(2131367591);
            i.e(viewFindViewById, "itemView.findViewById(R.id.tv_min_price_text)");
            this.e = (TextView) viewFindViewById;
        }

        public static void X(MinPrice30DHolder minPrice30DHolder, y60.a aVar, View view) {
            FragmentManager supportFragmentManager;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-247861414")) {
                iSurgeon.surgeon$dispatch("-247861414", new Object[]{minPrice30DHolder, aVar, view});
                return;
            }
            i.f(minPrice30DHolder, "this$0");
            i.f(aVar, "$vm");
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-305564349")) {
                iSurgeon2.surgeon$dispatch("-305564349", new Object[]{minPrice30DHolder, aVar});
                return;
            }
            try {
                u50.a aVarA = new u50.a.C0212a().c(aVar.getTitle()).b(aVar.getContent()).a();
                FragmentActivity context = ((RecyclerView.ViewHolder) minPrice30DHolder).itemView.getContext();
                FragmentManager fragmentManager = null;
                FragmentActivity fragmentActivity = context instanceof FragmentActivity ? context : null;
                if (fragmentActivity != null && (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) != null) {
                    aVarA.J2(supportFragmentManager);
                    fragmentManager = supportFragmentManager;
                }
                Result.constructor-impl(fragmentManager);
            } catch (Throwable th) {
                Result.constructor-impl(g.a(th));
            }
        }

        @Override // com.aliexpress.android.moduleaidetail.ui.base.AIDetailBaseHolder
        public final void V(dt.a aVar) {
            CharSequence charSequence;
            y60.a aVar2 = (y60.a) aVar;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "857153949")) {
                iSurgeon.surgeon$dispatch("857153949", new Object[]{this, aVar2});
                return;
            }
            if (aVar2 == null) {
                return;
            }
            boolean zU0 = aVar2.U0();
            TextView textView = this.e;
            if (!zU0) {
                textView.setVisibility(8);
                return;
            }
            textView.setVisibility(0);
            Context context = ((RecyclerView.ViewHolder) this).itemView.getContext();
            i.e(context, "itemView.context");
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-33670977")) {
                charSequence = (CharSequence) iSurgeon2.surgeon$dispatch("-33670977", new Object[]{this, aVar2, context});
            } else {
                String strV0 = aVar2.V0();
                String strT0 = aVar2.T0();
                if (strT0 == null || strT0.length() == 0 || strV0 == null || strV0.length() == 0) {
                    charSequence = InitSecurityBridge.BLANK_STRING;
                } else {
                    String strConcat = strV0.concat(" ");
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(strConcat);
                    spannableStringBuilder.append((CharSequence) strT0);
                    spannableStringBuilder.append((CharSequence) " ");
                    int length = strConcat.length();
                    int length2 = spannableStringBuilder.length();
                    spannableStringBuilder.setSpan(new StrikethroughSpan(), length, length2, 33);
                    spannableStringBuilder.setSpan(new StyleSpan(1), length, length2, 33);
                    spannableStringBuilder.append(context.getText(2131888477));
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(context.getResources().getColor(2131099803)), length2, spannableStringBuilder.length(), 33);
                    charSequence = spannableStringBuilder;
                }
            }
            textView.setText(charSequence);
            textView.setOnClickListener(new o(this, aVar2, 1));
        }
    }

    @Override // st.a
    public final ANCHolder create(ViewGroup viewGroup) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1868012105")) {
            return (MinPrice30DHolder) iSurgeon.surgeon$dispatch("1868012105", new Object[]{this, viewGroup});
        }
        View viewB = c8.a.b(2131559765, viewGroup, viewGroup, "parent", false);
        i.e(viewB, "view");
        return new MinPrice30DHolder(viewB);
    }
}
