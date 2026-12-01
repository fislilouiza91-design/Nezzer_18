package com.aliexpress.android.moduleaisku.ui;

import android.content.Context;
import android.graphics.Typeface;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.aliexpress.painter.image.request.RequestParams;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.aliexpress.android.aeaicart.ui.widget.choicebar.CartChoiceBarView;
import com.aliexpress.android.moduleaisku.ui.component.AISkuFoldableTextViewUS;
import com.aliexpress.android.moduleaisku.ui.view.AISkuFoldableTextViewUSReal;
import com.aliexpress.component.ahe.pojo.AEDetailRichTextBannerItem;
import com.aliexpress.component.ahe.view.ai.AHEAIRatingWidgetNode;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class AISkuNPUSTitleProvider extends st.a<com.aliexpress.android.moduleaisku.viewmodel.t2> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final com.aliexpress.android.moduleaisku.util.w a;

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aliexpress/android/moduleaisku/ui/AISkuNPUSTitleProvider$AISkuNPANCTitleViewHolder;", "Lcom/aliexpress/android/moduleaisku/ui/AISkuNativeViewHolder;", "Lcom/aliexpress/android/moduleaisku/viewmodel/t2;", "module-aisku_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class AISkuNPANCTitleViewHolder extends AISkuNativeViewHolder<com.aliexpress.android.moduleaisku.viewmodel.t2> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final AISkuFoldableTextViewUS b;

        public static final class a implements AISkuFoldableTextViewUSReal.b {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;
            public final /* synthetic */ com.aliexpress.android.moduleaisku.viewmodel.t2 a;

            public a(com.aliexpress.android.moduleaisku.viewmodel.t2 t2Var) {
                this.a = t2Var;
            }

            @Override // com.aliexpress.android.moduleaisku.ui.view.AISkuFoldableTextViewUSReal.b
            public final void a(@NotNull AISkuFoldableTextViewUSReal.State state) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1524766063")) {
                    iSurgeon.surgeon$dispatch("-1524766063", new Object[]{this, state});
                } else if (state == AISkuFoldableTextViewUSReal.State.EXPANDED) {
                    this.a.N0().y3();
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AISkuNPANCTitleViewHolder(@NotNull View view, @NotNull com.aliexpress.android.moduleaisku.util.w wVar) {
            super(view, wVar);
            kotlin.jvm.internal.i.f(wVar, "skuTracker");
            View viewFindViewById = view.findViewById(2131368073);
            kotlin.jvm.internal.i.e(viewFindViewById, "itemView.findViewById<AI…ewUS>(R.id.tv_title_view)");
            this.b = (AISkuFoldableTextViewUS) viewFindViewById;
        }

        /* JADX WARN: Code duplicated, block: B:62:0x013a A[Catch: all -> 0x00f1, TryCatch #0 {all -> 0x00f1, blocks: (B:34:0x00d1, B:36:0x00d7, B:38:0x00dd, B:42:0x00ec, B:45:0x00f4, B:47:0x00fd, B:49:0x0103, B:51:0x010f, B:52:0x0113, B:53:0x011c, B:55:0x012a, B:60:0x0134, B:63:0x0147, B:64:0x0151, B:66:0x0157, B:68:0x015f, B:70:0x0163, B:72:0x0170, B:75:0x019b, B:76:0x019e, B:62:0x013a, B:77:0x019f), top: B:81:0x00d1 }] */
        @Override // com.aliexpress.android.moduleaisku.ui.AISkuNativeViewHolder
        /* JADX INFO: renamed from: T, reason: merged with bridge method [inline-methods] */
        public final void onBind(@Nullable com.aliexpress.android.moduleaisku.viewmodel.t2 t2Var) {
            int iA;
            int i;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1524862795")) {
                iSurgeon.surgeon$dispatch("-1524862795", new Object[]{this, t2Var});
                return;
            }
            if (t2Var == null || t2Var.T0() == null) {
                return;
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            String strP0 = t2Var.P0();
            int iIntValue = AHEAIRatingWidgetNode.DEFAULT_FILLED_COLOR;
            if (strP0 != null && strP0.length() > 0) {
                String strP1 = t2Var.P0();
                Integer numS0 = t2Var.S0();
                spannableStringBuilder.append(strP1, new ForegroundColorSpan(numS0 != null ? numS0.intValue() : AHEAIRatingWidgetNode.DEFAULT_FILLED_COLOR), 33);
                spannableStringBuilder.append((CharSequence) " ");
            }
            String strT0 = t2Var.T0();
            if (strT0 != null && strT0.length() > 0) {
                spannableStringBuilder.append((CharSequence) t2Var.T0());
            }
            AISkuFoldableTextViewUS aISkuFoldableTextViewUS = this.b;
            aISkuFoldableTextViewUS.setText(spannableStringBuilder);
            aISkuFoldableTextViewUS.setStateChangeListener(new a(t2Var));
            if (kotlin.jvm.internal.i.a(t2Var.V0(), Boolean.TRUE)) {
                v7.a.a aVar = v7.a.c;
                Context context = ((RecyclerView.ViewHolder) this).itemView.getContext();
                kotlin.jvm.internal.i.e(context, "itemView.context");
                aVar.getClass();
                Typeface typefaceB = v7.a.a.b(1, context);
                if (typefaceB != null) {
                    aISkuFoldableTextViewUS.setTextTypeface(typefaceB);
                }
            } else {
                v7.a.a aVar2 = v7.a.c;
                Context context2 = ((RecyclerView.ViewHolder) this).itemView.getContext();
                kotlin.jvm.internal.i.e(context2, "itemView.context");
                aVar2.getClass();
                Typeface typefaceB2 = v7.a.a.b(0, context2);
                if (typefaceB2 != null) {
                    aISkuFoldableTextViewUS.setTextTypeface(typefaceB2);
                }
            }
            aISkuFoldableTextViewUS.setCollapsedLines(t2Var.O0());
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "828206960")) {
                iSurgeon2.surgeon$dispatch("828206960", new Object[]{this, t2Var});
                return;
            }
            try {
                JSONArray jSONArrayU0 = t2Var.U0();
                if (jSONArrayU0 != null && jSONArrayU0.size() > 0) {
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                    int size = jSONArrayU0.size();
                    for (int i2 = 0; i2 < size; i2++) {
                        spannableStringBuilder2.append((CharSequence) CartChoiceBarView.spaceAfterAmount);
                    }
                    spannableStringBuilder2.append((CharSequence) CartChoiceBarView.spaceAfterAmount);
                    String strP2 = t2Var.P0();
                    if (strP2 != null && strP2.length() > 0) {
                        String strP3 = t2Var.P0();
                        Integer numS1 = t2Var.S0();
                        if (numS1 != null) {
                            iIntValue = numS1.intValue();
                        }
                        spannableStringBuilder2.append(strP3, new ForegroundColorSpan(iIntValue), 33);
                        spannableStringBuilder2.append((CharSequence) " ");
                    }
                    spannableStringBuilder2.append((CharSequence) t2Var.T0());
                    Integer lineHeight = aISkuFoldableTextViewUS.getLineHeight();
                    if (lineHeight == null) {
                        iA = com.aliexpress.service.utils.a.a(((RecyclerView.ViewHolder) this).itemView.getContext(), 16.0f);
                    } else {
                        if (lineHeight.intValue() <= 0) {
                            lineHeight = null;
                        }
                        if (lineHeight != null) {
                            iA = lineHeight.intValue();
                        } else {
                            iA = com.aliexpress.service.utils.a.a(((RecyclerView.ViewHolder) this).itemView.getContext(), 16.0f);
                        }
                    }
                    Ref.IntRef intRef = new Ref.IntRef();
                    int i3 = 0;
                    for (Object obj : jSONArrayU0) {
                        int i4 = i3 + 1;
                        if (i3 < 0) {
                            kotlin.collections.r.l();
                            throw null;
                        }
                        if (!(obj instanceof JSONObject) || TextUtils.isEmpty(((JSONObject) obj).getString(AEDetailRichTextBannerItem.TYPE_ICON))) {
                            i = iA;
                        } else {
                            i = iA;
                            te.g.n().q(new n1(spannableStringBuilder2, this, i, intRef, i3, jSONArrayU0, ((RecyclerView.ViewHolder) this).itemView.getContext()), RequestParams.p().O0(((JSONObject) obj).getString(AEDetailRichTextBannerItem.TYPE_ICON)).e(true));
                        }
                        iA = i;
                        i3 = i4;
                    }
                }
                Result.constructor-impl(kotlin.l.a);
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
            }
        }
    }

    public AISkuNPUSTitleProvider(@NotNull com.aliexpress.android.moduleaisku.util.w wVar) {
        this.a = wVar;
    }

    @Override // st.a
    public final ANCHolder create(ViewGroup viewGroup) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1307284633")) {
            return (AISkuNPANCTitleViewHolder) iSurgeon.surgeon$dispatch("1307284633", new Object[]{this, viewGroup});
        }
        View viewB = c8.a.b(2131558723, viewGroup, viewGroup, "parent", false);
        kotlin.jvm.internal.i.e(viewB, "view");
        return new AISkuNPANCTitleViewHolder(viewB, this.a);
    }
}
