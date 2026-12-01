package com.aliexpress.android.aeaicart.ui.floor;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.aliexpress.android.aeaicart.ui.base.CartBaseComponent;
import com.aliexpress.android.aeaicart.ui.widget.AddonUniProgressBar;
import com.aliexpress.android.aeaicart.usecase.r;
import com.aliexpress.android.aeaicart.viewmodel.floor.PromotionFloorViewModel;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import dh0.v;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class PromotionComponent extends CartBaseComponent<PromotionFloorViewModel> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aliexpress/android/aeaicart/ui/floor/PromotionComponent$PromotionVH;", "Lcom/aliexpress/android/aeaicart/ui/base/CartBaseComponent$CartBaseViewHolder;", "Lcom/aliexpress/android/aeaicart/viewmodel/floor/PromotionFloorViewModel;", "harness-ae-ai-cart_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class PromotionVH extends CartBaseComponent.CartBaseViewHolder<PromotionFloorViewModel> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final ViewGroup b;

        @Nullable
        public AddonUniProgressBar c;

        @Nullable
        public a9.b d;

        public PromotionVH(@NotNull View view) {
            super(view);
            View viewFindViewById = view.findViewById(2131365202);
            kotlin.jvm.internal.i.e(viewFindViewById, "view.findViewById(R.id.n…addon_progress_container)");
            this.b = (ViewGroup) viewFindViewById;
            dh0.f.j(((RecyclerView.ViewHolder) this).itemView);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setCornerRadii(new float[]{Z(), Z(), Z(), Z(), CommonSearchBar.STYLE_ALPHA_TRANSPARENT, CommonSearchBar.STYLE_ALPHA_TRANSPARENT, CommonSearchBar.STYLE_ALPHA_TRANSPARENT, CommonSearchBar.STYLE_ALPHA_TRANSPARENT});
            ((RecyclerView.ViewHolder) this).itemView.setBackground(gradientDrawable);
            ((RecyclerView.ViewHolder) this).itemView.setClipToOutline(true);
        }

        public static void X(PromotionVH promotionVH, PromotionFloorViewModel promotionFloorViewModel) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2042276701")) {
                iSurgeon.surgeon$dispatch("-2042276701", new Object[]{promotionVH, promotionFloorViewModel});
            } else {
                kotlin.jvm.internal.i.f(promotionVH, "this$0");
                promotionVH.Y(promotionFloorViewModel);
            }
        }

        public final void Y(PromotionFloorViewModel promotionFloorViewModel) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-750840744")) {
                iSurgeon.surgeon$dispatch("-750840744", new Object[]{this, promotionFloorViewModel});
                return;
            }
            if (!promotionFloorViewModel.d1()) {
                ((RecyclerView.ViewHolder) this).itemView.setVisibility(8);
                ((RecyclerView.ViewHolder) this).itemView.getLayoutParams().height = 0;
                return;
            }
            JSONObject jSONObjectB1 = promotionFloorViewModel.b1();
            if (jSONObjectB1 == null) {
                AddonUniProgressBar addonUniProgressBar = this.c;
                if (addonUniProgressBar == null) {
                    return;
                }
                addonUniProgressBar.setVisibility(8);
                return;
            }
            if (this.c == null) {
                ViewGroup viewGroup = this.b;
                viewGroup.removeAllViews();
                Context context = ((RecyclerView.ViewHolder) this).itemView.getContext();
                kotlin.jvm.internal.i.e(context, "itemView.context");
                AddonUniProgressBar addonUniProgressBar2 = new AddonUniProgressBar(context);
                this.c = addonUniProgressBar2;
                viewGroup.addView(addonUniProgressBar2, new ViewGroup.LayoutParams(-1, -2));
            }
            AddonUniProgressBar addonUniProgressBar3 = this.c;
            if (addonUniProgressBar3 != null) {
                JSONObject jSONObject = jSONObjectB1.getJSONObject("guideProgressAtmos");
                final String strA = AddonUniProgressBar.INSTANCE.a(jSONObject != null ? jSONObject.getJSONArray("progressAtmosList") : null);
                final String str = "cart_bottom_progress";
                addonUniProgressBar3.updateData(jSONObjectB1, "cart", "large", r.a.a("cart_bottom_progress", strA) && !addonUniProgressBar3.isAnimating(), new kv1.a<kotlin.l>() { // from class: com.aliexpress.android.aeaicart.ui.floor.PromotionComponent$PromotionVH$bindProgressBar$1$1
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    public /* bridge */ /* synthetic */ Object invoke() {
                        m112invoke();
                        return kotlin.l.a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m112invoke() {
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "392687738")) {
                            iSurgeon2.surgeon$dispatch("392687738", new Object[]{this});
                        } else {
                            r.a.b(str, strA);
                        }
                    }
                });
                addonUniProgressBar3.updateTrackData(promotionFloorViewModel.c1());
            }
        }

        public final float Z() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-876933223") ? ((Float) iSurgeon.surgeon$dispatch("-876933223", new Object[]{this, Float.valueOf(12.0f)})).floatValue() : 12.0f * ((RecyclerView.ViewHolder) this).itemView.getResources().getDisplayMetrics().density;
        }

        @Override // com.aliexpress.android.aeaicart.ui.base.CartBaseComponent.CartBaseViewHolder, com.aliexpress.anc.core.container.vh.ANCHolder
        /* JADX INFO: renamed from: a0, reason: merged with bridge method [inline-methods] */
        public final void onBind(@Nullable PromotionFloorViewModel promotionFloorViewModel) {
            long jLongValue;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1392334963")) {
                iSurgeon.surgeon$dispatch("1392334963", new Object[]{this, promotionFloorViewModel});
                return;
            }
            if (promotionFloorViewModel == null) {
                return;
            }
            ((RecyclerView.ViewHolder) this).itemView.getLayoutParams().height = -2;
            Runnable runnable = this.d;
            if (runnable != null) {
                ((RecyclerView.ViewHolder) this).itemView.removeCallbacks(runnable);
            }
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "327011093")) {
                jLongValue = ((Long) iSurgeon2.surgeon$dispatch("327011093", new Object[]{this})).longValue();
            } else {
                int iA = v.a.a();
                if (iA == 0) {
                    jLongValue = 300;
                } else if (iA != 1) {
                    jLongValue = iA != 2 ? 0L : 100L;
                } else {
                    jLongValue = 200;
                }
            }
            if (jLongValue <= 0) {
                Y(promotionFloorViewModel);
                return;
            }
            Runnable bVar = new a9.b(this, promotionFloorViewModel, 1);
            this.d = bVar;
            ((RecyclerView.ViewHolder) this).itemView.postDelayed(bVar, jLongValue);
        }
    }

    @Override // st.a
    public final ANCHolder create(ViewGroup viewGroup) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1298062159")) {
            return (CartBaseComponent.CartBaseViewHolder) iSurgeon.surgeon$dispatch("1298062159", new Object[]{this, viewGroup});
        }
        View viewB = c8.a.b(2131559477, viewGroup, viewGroup, "parent", false);
        kotlin.jvm.internal.i.e(viewB, "itemView");
        return new PromotionVH(viewB);
    }
}
