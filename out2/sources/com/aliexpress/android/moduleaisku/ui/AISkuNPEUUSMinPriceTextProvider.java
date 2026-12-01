package com.aliexpress.android.moduleaisku.ui;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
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
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.Metadata;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class AISkuNPEUUSMinPriceTextProvider extends st.a<com.aliexpress.android.moduleaisku.viewmodel.h> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final com.aliexpress.android.moduleaisku.util.w a;

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aliexpress/android/moduleaisku/ui/AISkuNPEUUSMinPriceTextProvider$AISkuNPAncMinPriceTextViewHolder;", "Lcom/aliexpress/android/moduleaisku/ui/AISkuNativeViewHolder;", "Lcom/aliexpress/android/moduleaisku/viewmodel/h;", "module-aisku_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class AISkuNPAncMinPriceTextViewHolder extends AISkuNativeViewHolder<com.aliexpress.android.moduleaisku.viewmodel.h> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        public final TextView b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AISkuNPAncMinPriceTextViewHolder(@NotNull View view, @NotNull com.aliexpress.android.moduleaisku.util.w wVar) {
            super(view, wVar);
            kotlin.jvm.internal.i.f(wVar, "skuTracker");
            this.b = (TextView) view.findViewById(2131367591);
        }

        public static void T(com.aliexpress.android.moduleaisku.viewmodel.h hVar, AISkuNPAncMinPriceTextViewHolder aISkuNPAncMinPriceTextViewHolder, View view) {
            FragmentManager supportFragmentManager;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "770080946")) {
                iSurgeon.surgeon$dispatch("770080946", new Object[]{hVar, aISkuNPAncMinPriceTextViewHolder, view});
                return;
            }
            kotlin.jvm.internal.i.f(aISkuNPAncMinPriceTextViewHolder, "this$0");
            try {
                com.aliexpress.android.moduleaisku.ui.component.a aVarA = new com.aliexpress.android.moduleaisku.ui.component.a.C0068a().c(hVar.getTitle()).b(hVar.getContent()).a();
                FragmentActivity context = ((RecyclerView.ViewHolder) aISkuNPAncMinPriceTextViewHolder).itemView.getContext();
                FragmentManager fragmentManager = null;
                FragmentActivity fragmentActivity = context instanceof FragmentActivity ? context : null;
                if (fragmentActivity != null && (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) != null) {
                    aVarA.J2(supportFragmentManager);
                    fragmentManager = supportFragmentManager;
                }
                Result.constructor-impl(fragmentManager);
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
            }
        }

        public final CharSequence U(com.aliexpress.android.moduleaisku.viewmodel.h hVar, Context context) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1024970032")) {
                return (CharSequence) iSurgeon.surgeon$dispatch("-1024970032", new Object[]{this, hVar, context});
            }
            String strS0 = hVar.S0();
            String strO0 = hVar.O0();
            if (TextUtils.isEmpty(strO0) || TextUtils.isEmpty(strS0)) {
                return InitSecurityBridge.BLANK_STRING;
            }
            String str = strS0 + ' ';
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
            spannableStringBuilder.append((CharSequence) strO0);
            spannableStringBuilder.append((CharSequence) " ");
            kotlin.jvm.internal.i.c(str);
            int length = str.length();
            int length2 = spannableStringBuilder.length();
            spannableStringBuilder.setSpan(new StrikethroughSpan(), length, length2, 33);
            spannableStringBuilder.setSpan(new StyleSpan(1), length, length2, 33);
            spannableStringBuilder.append(context.getText(2131888477));
            spannableStringBuilder.setSpan(new ForegroundColorSpan(context.getResources().getColor(2131099803)), length2, spannableStringBuilder.length(), 33);
            return spannableStringBuilder;
        }

        @Override // com.aliexpress.android.moduleaisku.ui.AISkuNativeViewHolder
        /* JADX INFO: renamed from: V, reason: merged with bridge method [inline-methods] */
        public final void onBind(@Nullable final com.aliexpress.android.moduleaisku.viewmodel.h hVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1149450060")) {
                iSurgeon.surgeon$dispatch("-1149450060", new Object[]{this, hVar});
                return;
            }
            if (hVar == null) {
                return;
            }
            try {
                boolean zP0 = hVar.P0();
                TextView textView = this.b;
                if (zP0) {
                    textView.setVisibility(0);
                    Context context = ((RecyclerView.ViewHolder) this).itemView.getContext();
                    kotlin.jvm.internal.i.e(context, "itemView.context");
                    textView.setText(U(hVar, context));
                    textView.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.android.moduleaisku.ui.b1
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            AISkuNPEUUSMinPriceTextProvider.AISkuNPAncMinPriceTextViewHolder.T(hVar, this, view);
                        }
                    });
                } else {
                    textView.setVisibility(8);
                }
                Result.constructor-impl(kotlin.l.a);
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
            }
        }
    }

    public AISkuNPEUUSMinPriceTextProvider(@NotNull com.aliexpress.android.moduleaisku.util.w wVar) {
        this.a = wVar;
    }

    @Override // st.a
    public final ANCHolder create(ViewGroup viewGroup) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2138208851")) {
            return (AISkuNPAncMinPriceTextViewHolder) iSurgeon.surgeon$dispatch("-2138208851", new Object[]{this, viewGroup});
        }
        View viewB = c8.a.b(2131558729, viewGroup, viewGroup, "parent", false);
        kotlin.jvm.internal.i.e(viewB, "view");
        return new AISkuNPAncMinPriceTextViewHolder(viewB, this.a);
    }
}
