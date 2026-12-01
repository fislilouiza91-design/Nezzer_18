package com.aliexpress.android.moduleaisku.ui;

import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.aliexpress.android.moduleaisku.ui.component.AISkuPropertyValueItem;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.google.android.flexbox.FlexboxLayout;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class AISkuNPSuperLinkProvider extends st.a<com.aliexpress.android.moduleaisku.viewmodel.r2> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final com.aliexpress.android.moduleaisku.util.w a;

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aliexpress/android/moduleaisku/ui/AISkuNPSuperLinkProvider$AISkuNPANCSuperLinkVH;", "Lcom/aliexpress/android/moduleaisku/ui/AISkuNativeViewHolder;", "Lcom/aliexpress/android/moduleaisku/viewmodel/r2;", "module-aisku_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class AISkuNPANCSuperLinkVH extends AISkuNativeViewHolder<com.aliexpress.android.moduleaisku.viewmodel.r2> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public FlexboxLayout b;

        @NotNull
        public TextView c;

        public static void T(com.aliexpress.android.moduleaisku.viewmodel.r2 r2Var, AISkuPropertyValueItem aISkuPropertyValueItem, AISkuNPANCSuperLinkVH aISkuNPANCSuperLinkVH, View view) {
            kotlin.l lVar;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1245146047")) {
                iSurgeon.surgeon$dispatch("1245146047", new Object[]{r2Var, aISkuPropertyValueItem, aISkuNPANCSuperLinkVH, view});
                return;
            }
            kotlin.jvm.internal.i.f(r2Var, "$vm");
            kotlin.jvm.internal.i.f(aISkuNPANCSuperLinkVH, "this$0");
            r2Var.O0(aISkuPropertyValueItem);
            try {
                com.aliexpress.android.moduleaisku.util.w wVarS = aISkuNPANCSuperLinkVH.S();
                if (wVarS != null) {
                    com.aliexpress.android.moduleaisku.util.w.c(wVarS, "Page_SKUSelecting_BDG_SKU_chuanyuesku_show", null, "chuanyuesku", null, SecExceptionCode.SEC_ERROR_INIT_EXTRACT_DIR_NOT_EXISTED);
                    lVar = kotlin.l.a;
                } else {
                    lVar = null;
                }
                Result.constructor-impl(lVar);
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
            }
        }

        /* JADX WARN: Code duplicated, block: B:21:0x0069  */
        @Override // com.aliexpress.android.moduleaisku.ui.AISkuNativeViewHolder
        /* JADX INFO: renamed from: U, reason: merged with bridge method [inline-methods] */
        public final void onBind(@Nullable final com.aliexpress.android.moduleaisku.viewmodel.r2 r2Var) {
            String valueName;
            Object next;
            final int i = 0;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-237933988")) {
                iSurgeon.surgeon$dispatch("-237933988", new Object[]{this, r2Var});
                return;
            }
            if (r2Var == null) {
                return;
            }
            FlexboxLayout flexboxLayout = this.b;
            flexboxLayout.removeAllViews();
            StringBuilder sb = new StringBuilder();
            sb.append(r2Var.P0());
            sb.append(": ");
            List<AISkuPropertyValueItem> listS0 = r2Var.S0();
            kotlin.l lVar = null;
            if (listS0 != null) {
                Iterator<T> it = listS0.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!kotlin.jvm.internal.i.a(((AISkuPropertyValueItem) next).getSkuId(), r2Var.T0()));
                AISkuPropertyValueItem aISkuPropertyValueItem = (AISkuPropertyValueItem) next;
                if (aISkuPropertyValueItem == null || (valueName = aISkuPropertyValueItem.getValueName()) == null) {
                    valueName = InitSecurityBridge.BLANK_STRING;
                }
            } else {
                valueName = InitSecurityBridge.BLANK_STRING;
            }
            sb.append(valueName);
            this.c.setText(sb.toString());
            List<AISkuPropertyValueItem> listS1 = r2Var.S0();
            if (listS1 != null) {
                int i2 = 0;
                for (Object obj : listS1) {
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        kotlin.collections.r.l();
                        throw null;
                    }
                    final AISkuPropertyValueItem aISkuPropertyValueItem2 = (AISkuPropertyValueItem) obj;
                    FlexboxLayout.LayoutParams layoutParams = new FlexboxLayout.LayoutParams(-2, com.aliexpress.android.moduleaisku.util.d.a(34));
                    layoutParams.setMargins(0, com.aliexpress.android.moduleaisku.util.d.a(8), com.aliexpress.android.moduleaisku.util.d.a(8), 0);
                    TextView textView = new TextView(((RecyclerView.ViewHolder) this).itemView.getContext());
                    textView.setId(View.generateViewId());
                    textView.setPadding(com.aliexpress.android.moduleaisku.util.d.a(16), 0, com.aliexpress.android.moduleaisku.util.d.a(16), 0);
                    textView.setTextSize(1, 12.0f);
                    textView.setTextColor(Color.parseColor("#191919"));
                    textView.setGravity(8388627);
                    textView.setText(aISkuPropertyValueItem2.getValueName());
                    textView.setMaxLines(2);
                    textView.setEllipsize(TextUtils.TruncateAt.END);
                    textView.setBackground(AppCompatResources.getDrawable(((RecyclerView.ViewHolder) this).itemView.getContext(), kotlin.jvm.internal.i.a(aISkuPropertyValueItem2.getSkuId(), r2Var.T0()) ? 2131231019 : 2131231018));
                    textView.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.android.moduleaisku.ui.l1
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            switch (i) {
                                case 0:
                                    AISkuNPSuperLinkProvider.AISkuNPANCSuperLinkVH.T((com.aliexpress.android.moduleaisku.viewmodel.r2) r2Var, (AISkuPropertyValueItem) aISkuPropertyValueItem2, (AISkuNPSuperLinkProvider.AISkuNPANCSuperLinkVH) this, view);
                                    break;
                                default:
                                    com.aliexpress.module.placeorder.biz.components_v2.order_total.galaxy.a.a.a(r2Var, aISkuPropertyValueItem2, (com.aliexpress.module.placeorder.biz.components_v2.order_total.galaxy.a) this, view);
                                    break;
                            }
                        }
                    });
                    textView.setLayoutParams(layoutParams);
                    flexboxLayout.addView(textView, layoutParams);
                    i2 = i3;
                }
            }
            try {
                com.aliexpress.android.moduleaisku.util.w wVarS = S();
                if (wVarS != null) {
                    com.aliexpress.android.moduleaisku.util.w.a(wVarS, "Page_SKUSelecting_BDG_SKU_chuanyuesku_show", null, "chuanyuesku", null, false, 50);
                    lVar = kotlin.l.a;
                }
                Result.constructor-impl(lVar);
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
            }
        }
    }

    public AISkuNPSuperLinkProvider(@NotNull com.aliexpress.android.moduleaisku.util.w wVar) {
        this.a = wVar;
    }

    @Override // st.a
    public final ANCHolder create(ViewGroup viewGroup) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-457782693")) {
            return (AISkuNPANCSuperLinkVH) iSurgeon.surgeon$dispatch("-457782693", new Object[]{this, viewGroup});
        }
        View viewB = c8.a.b(2131558748, viewGroup, viewGroup, "parent", false);
        kotlin.jvm.internal.i.e(viewB, "view");
        com.aliexpress.android.moduleaisku.util.w wVar = this.a;
        kotlin.jvm.internal.i.f(wVar, "skuTracker");
        AISkuNPANCSuperLinkVH aISkuNPANCSuperLinkVH = new AISkuNPANCSuperLinkVH(viewB, wVar);
        FlexboxLayout flexboxLayoutFindViewById = viewB.findViewById(2131363579);
        kotlin.jvm.internal.i.e(flexboxLayoutFindViewById, "itemView.findViewById(R.id.flexbox)");
        aISkuNPANCSuperLinkVH.b = flexboxLayoutFindViewById;
        View viewFindViewById = viewB.findViewById(2131368062);
        kotlin.jvm.internal.i.e(viewFindViewById, "itemView.findViewById(R.id.tv_title)");
        aISkuNPANCSuperLinkVH.c = (TextView) viewFindViewById;
        return aISkuNPANCSuperLinkVH;
    }
}
