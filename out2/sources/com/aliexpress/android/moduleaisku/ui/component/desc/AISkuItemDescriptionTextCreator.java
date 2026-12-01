package com.aliexpress.android.moduleaisku.ui.component.desc;

import android.content.Context;
import android.graphics.Typeface;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.android.moduleaisku.util.w;
import com.aliexpress.module.productdesc.service.pojo.TextBlock;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class AISkuItemDescriptionTextCreator extends st.a<jt.b> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final w a;

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/aliexpress/android/moduleaisku/ui/component/desc/AISkuItemDescriptionTextCreator$AISkuAncItemDescriptionTextViewHolder;", "Lcom/aliexpress/android/moduleaisku/ui/component/desc/AISkuBaseTextViewHolder;", "module-aisku_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class AISkuAncItemDescriptionTextViewHolder extends AISkuBaseTextViewHolder {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code duplicated, block: B:27:0x006b  */
        /* JADX WARN: Code duplicated, block: B:43:0x00ad  */
        /* JADX WARN: Code duplicated, block: B:88:0x0164  */
        /* JADX WARN: Code duplicated, block: B:90:0x016c  */
        /* JADX WARN: Code duplicated, block: B:91:0x016f  */
        /* JADX WARN: Code duplicated, block: B:93:0x0174  */
        /* JADX WARN: Code duplicated, block: B:95:0x017c  */
        /* JADX WARN: Code duplicated, block: B:96:0x017f  */
        @Override // com.aliexpress.android.moduleaisku.ui.component.desc.AISkuBaseTextViewHolder, com.aliexpress.android.moduleaisku.ui.AISkuNativeViewHolder, com.aliexpress.anc.core.container.vh.ANCHolder
        public final void onBind(@Nullable jt.b bVar) {
            IGalaxyComponent data;
            float fFloatValue;
            float fFloatValue2;
            TextBlock.Style style;
            String str;
            String str2;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1036140137")) {
                iSurgeon.surgeon$dispatch("1036140137", new Object[]{this, bVar});
                return;
            }
            super.onBind(bVar);
            if (bVar == null || (data = bVar.getData()) == null) {
                return;
            }
            JSONObject fields = data.getFields();
            Object obj = fields != null ? fields.get("textInfo") : null;
            if (!(obj instanceof TextBlock)) {
                U().setVisibility(8);
                return;
            }
            TextBlock textBlock = (TextBlock) obj;
            U().setText(textBlock.content);
            Context context = ((RecyclerView.ViewHolder) this).itemView.getContext();
            TextBlock.Style style2 = textBlock.style;
            if (style2 != null) {
                Float fValueOf = Float.valueOf(style2.paddingLeft);
                if (!(fValueOf.floatValue() > CommonSearchBar.STYLE_ALPHA_TRANSPARENT)) {
                    fValueOf = null;
                }
                if (fValueOf != null) {
                    fFloatValue = fValueOf.floatValue();
                } else {
                    fFloatValue = 16.0f;
                }
            } else {
                fFloatValue = 16.0f;
            }
            int iA = com.aliexpress.service.utils.a.a(context, fFloatValue);
            Context context2 = ((RecyclerView.ViewHolder) this).itemView.getContext();
            TextBlock.Style style3 = textBlock.style;
            int iA2 = com.aliexpress.service.utils.a.a(context2, style3 != null ? style3.paddingTop : 12.0f);
            Context context3 = ((RecyclerView.ViewHolder) this).itemView.getContext();
            TextBlock.Style style4 = textBlock.style;
            if (style4 != null) {
                Float fValueOf2 = Float.valueOf(style4.paddingRight);
                if (!(fValueOf2.floatValue() > CommonSearchBar.STYLE_ALPHA_TRANSPARENT)) {
                    fValueOf2 = null;
                }
                if (fValueOf2 != null) {
                    fFloatValue2 = fValueOf2.floatValue();
                } else {
                    fFloatValue2 = 16.0f;
                }
            } else {
                fFloatValue2 = 16.0f;
            }
            int iA3 = com.aliexpress.service.utils.a.a(context3, fFloatValue2);
            Context context4 = ((RecyclerView.ViewHolder) this).itemView.getContext();
            TextBlock.Style style5 = textBlock.style;
            U().setPadding(iA, iA2, iA3, com.aliexpress.service.utils.a.a(context4, style5 != null ? style5.paddingBottom : 12.0f));
            TextBlock.Style style6 = textBlock.style;
            float f = style6 != null ? style6.fontSize : CommonSearchBar.STYLE_ALPHA_TRANSPARENT;
            if (f > CommonSearchBar.STYLE_ALPHA_TRANSPARENT) {
                U().setTextSize(f);
            } else {
                U().setTextSize(16.0f);
            }
            TextBlock.Style style7 = textBlock.style;
            String str3 = style7 != null ? style7.fontWeight : null;
            re0.a.a aVar = re0.a.e;
            if (str3 != null) {
                switch (str3) {
                    case "italic":
                        TextView textViewU = U();
                        TextBlock.Style style8 = textBlock.style;
                        if (style8 != null) {
                            str2 = style8.fontWeight;
                        } else {
                            str2 = null;
                        }
                        W(textViewU, str2);
                        break;
                    case "medium":
                        V(U(), aVar.c());
                        break;
                    case "italicExtraBold":
                        TextView textViewU2 = U();
                        if (textViewU2 != null) {
                            textViewU2.setTypeface(Typeface.create("sans-serif-black", 2));
                        }
                        break;
                    case "extrabold":
                        V(U(), aVar.a());
                        break;
                    case "bold":
                    case "italicRegular":
                        TextView textViewU3 = U();
                        TextBlock.Style style9 = textBlock.style;
                        if (style9 != null) {
                            str2 = style9.fontWeight;
                        } else {
                            str2 = null;
                        }
                        W(textViewU3, str2);
                        break;
                    default:
                        TextView textViewU4 = U();
                        style = textBlock.style;
                        if (style != null) {
                            str = style.fontWeight;
                        } else {
                            str = null;
                        }
                        W(textViewU4, str);
                        V(U(), aVar.d());
                        break;
                }
            } else {
                TextView textViewU5 = U();
                style = textBlock.style;
                if (style != null) {
                    str = style.fontWeight;
                } else {
                    str = null;
                }
                W(textViewU5, str);
                V(U(), aVar.d());
            }
            TextView textViewU6 = U();
            TextBlock.Style style10 = textBlock.style;
            String str4 = style10 != null ? style10.align : null;
            textViewU6.setGravity(i.a(str4, "right") ? 8388613 : i.a(str4, "center") ? 17 : 8388611);
            TextView textViewU7 = U();
            TextBlock.Style style11 = textBlock.style;
            textViewU7.setTextColor(T(style11 != null ? style11.color : null));
            TextView textViewU8 = U();
            TextBlock.Style style12 = textBlock.style;
            String str5 = style12 != null ? style12.backgroundColor : null;
            if (str5 == null) {
                str5 = CommonSearchBar.FOREGROUND_LIGHT;
            }
            textViewU8.setBackgroundColor(T(str5));
            U().setVisibility(0);
        }
    }

    public AISkuItemDescriptionTextCreator(@NotNull w wVar) {
        this.a = wVar;
    }

    @Override // st.a
    public final ANCHolder create(ViewGroup viewGroup) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1154852227")) {
            return (AISkuAncItemDescriptionTextViewHolder) iSurgeon.surgeon$dispatch("-1154852227", new Object[]{this, viewGroup});
        }
        i.f(viewGroup, "parent");
        AppCompatTextView appCompatTextView = new AppCompatTextView(viewGroup.getContext());
        appCompatTextView.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        w wVar = this.a;
        i.f(wVar, "skuTracker");
        return new AISkuAncItemDescriptionTextViewHolder(appCompatTextView, wVar);
    }
}
