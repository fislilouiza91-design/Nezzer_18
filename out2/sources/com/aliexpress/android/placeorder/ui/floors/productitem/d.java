package com.aliexpress.android.placeorder.ui.floors.productitem;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.text.Html;
import android.text.Spanned;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.placeorder.types.productitem.CssStyle;
import com.aliexpress.android.placeorder.types.productitem.Price;
import com.aliexpress.android.placeorder.types.productitem.ProductPriceContainer;
import com.aliexpress.android.placeorder.types.productitem.TagContainer;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.l;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void a(TextView textView, CssStyle cssStyle) {
        String str;
        Object obj;
        Integer num;
        ISurgeon iSurgeon = $surgeonFlag;
        Integer num2 = 13;
        if (InstrumentAPI.support(iSurgeon, "-613544611")) {
            iSurgeon.surgeon$dispatch("-613544611", new Object[]{textView, cssStyle, "#191919", num2});
            return;
        }
        if (cssStyle != null) {
            try {
                str = cssStyle.color;
                if (str == null) {
                    str = "#191919";
                }
                obj = Result.constructor-impl(Integer.valueOf(Color.parseColor(str)));
            } catch (Throwable th) {
                obj = Result.constructor-impl(kotlin.g.a(th));
            }
        } else {
            str = "#191919";
            obj = Result.constructor-impl(Integer.valueOf(Color.parseColor(str)));
        }
        Integer numValueOf = Integer.valueOf(Color.parseColor("#191919"));
        if (Result.isFailure-impl(obj)) {
            obj = numValueOf;
        }
        textView.setTextColor(((Number) obj).intValue());
        if (cssStyle != null && (num = cssStyle.fontSize) != null) {
            num2 = num;
        }
        textView.setTextSize(num2.intValue());
        textView.setTypeface(cssStyle != null ? kotlin.jvm.internal.i.a(cssStyle.bold, Boolean.TRUE) : false ? Typeface.DEFAULT_BOLD : Typeface.DEFAULT);
        if (!(cssStyle != null ? kotlin.jvm.internal.i.a(cssStyle.strikethrough, Boolean.TRUE) : false)) {
            if (!(cssStyle != null ? kotlin.jvm.internal.i.a(cssStyle.strikeThru, Boolean.TRUE) : false)) {
                return;
            }
        }
        textView.setPaintFlags(textView.getPaintFlags() | 16);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void b(@NotNull ViewGroup viewGroup, @Nullable ProductPriceContainer productPriceContainer) {
        Price price;
        View view;
        ?? r2 = 1;
        int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-172844411")) {
            iSurgeon.surgeon$dispatch("-172844411", new Object[]{viewGroup, productPriceContainer});
            return;
        }
        kotlin.jvm.internal.i.f(viewGroup, "container");
        if (productPriceContainer == null) {
            return;
        }
        viewGroup.removeAllViews();
        viewGroup.setLayoutDirection(3);
        List<String> list = productPriceContainer.displayPriceKeys;
        if (list != null) {
            for (String str : list) {
                Map<String, Price> map = productPriceContainer.children;
                if (map != null && (price = map.get(str)) != null) {
                    Context context = viewGroup.getContext();
                    kotlin.jvm.internal.i.e(context, "container.context");
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "1503226215")) {
                        Object[] objArr = new Object[2];
                        objArr[i] = context;
                        objArr[r2] = price;
                        view = (LinearLayout) iSurgeon2.surgeon$dispatch("1503226215", objArr);
                    } else {
                        LinearLayout linearLayout = new LinearLayout(context);
                        linearLayout.setOrientation(i);
                        linearLayout.setGravity(16);
                        linearLayout.setLayoutDirection(3);
                        String str2 = price.icon;
                        if (str2 != null && str2.length() != 0) {
                            RemoteImageView remoteImageView = new RemoteImageView(context);
                            remoteImageView.setAdjustViewBounds(r2);
                            remoteImageView.load(price.icon);
                            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, com.aliexpress.service.utils.a.a(context, 12.0f));
                            layoutParams.rightMargin = 2;
                            linearLayout.addView((View) remoteImageView, (ViewGroup.LayoutParams) layoutParams);
                        }
                        String str3 = price.formattedAmount;
                        if (str3 != null && str3.length() != 0) {
                            TextView textView = new TextView(context);
                            String str4 = price.code;
                            textView.setText((str4 == null || str4.length() == 0) ? price.formattedAmount : price.code + ' ' + price.formattedAmount);
                            textView.setTextDirection(5);
                            a(textView, price.cssStyle);
                            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
                            layoutParams2.rightMargin = 4;
                            linearLayout.addView(textView, layoutParams2);
                        }
                        Long l = price.coinNumber;
                        if (l != null && l.longValue() > 0) {
                            View remoteImageView2 = new RemoteImageView(context);
                            remoteImageView2.load("https://img.alicdn.com/tfs/TB1GgTxorr1gK0jSZR0XXbP8XXa-72-72.png");
                            int iA = com.aliexpress.service.utils.a.a(context, 15.0f);
                            LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(iA, iA);
                            layoutParams3.rightMargin = 4;
                            linearLayout.addView(remoteImageView2, layoutParams3);
                            TextView textView2 = new TextView(context);
                            textView2.setText(l.toString());
                            textView2.setTextDirection(5);
                            a(textView2, price.cssStyle);
                            LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, -2);
                            layoutParams4.rightMargin = 4;
                            linearLayout.addView(textView2, layoutParams4);
                        }
                        String str5 = price.formattedOriginalAmount;
                        if (str5 != null && str5.length() != 0) {
                            TextView textView3 = new TextView(context);
                            textView3.setText(price.formattedOriginalAmount);
                            textView3.setTextSize(10.0f);
                            textView3.setTextColor(Color.parseColor("#CCCCCC"));
                            textView3.setPaintFlags(textView3.getPaintFlags() | 16);
                            textView3.setTextDirection(5);
                            LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-2, -2);
                            layoutParams5.setMarginStart(16);
                            textView3.setLayoutParams(layoutParams5);
                            linearLayout.addView(textView3);
                        }
                        view = linearLayout;
                    }
                    viewGroup.addView(view);
                }
                r2 = 1;
                i = 0;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:105:0x01ab  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void c(@NotNull ViewGroup viewGroup, @Nullable TagContainer tagContainer) {
        List<TagContainer.Tag> list;
        Object obj;
        Object obj2;
        String str;
        Integer num;
        Integer num2;
        Integer num3;
        int i = 2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2076152636")) {
            iSurgeon.surgeon$dispatch("-2076152636", new Object[]{viewGroup, tagContainer});
            return;
        }
        kotlin.jvm.internal.i.f(viewGroup, "container");
        viewGroup.setVisibility(8);
        if (tagContainer == null || (list = tagContainer.tags) == null || list.isEmpty()) {
            return;
        }
        viewGroup.removeAllViews();
        viewGroup.setVisibility(0);
        viewGroup.setLayoutDirection(3);
        for (TagContainer.Tag tag : list) {
            kotlin.jvm.internal.i.e(tag, "tag");
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "865556254")) {
                Object[] objArr = new Object[i];
                objArr[0] = viewGroup;
                objArr[1] = tag;
                iSurgeon2.surgeon$dispatch("865556254", objArr);
            } else {
                Context context = viewGroup.getContext();
                CssStyle cssStyle = tag.cssStyle;
                String str2 = tag.icon;
                String str3 = tag.richText;
                boolean z = str3 == null || w.E(str3);
                String str4 = tag.text;
                boolean z2 = str4 == null || str4.length() == 0;
                if ((str2 != null && !w.E(str2)) || !z || !z2) {
                    LinearLayout linearLayout = new LinearLayout(context);
                    linearLayout.setOrientation(0);
                    linearLayout.setGravity(16);
                    if (str2 != null && !w.E(str2)) {
                        RemoteImageView remoteImageView = new RemoteImageView(context);
                        if (cssStyle == null || (num2 = cssStyle.width) == null) {
                            num2 = 16;
                        }
                        int iA = com.aliexpress.service.utils.a.a(context, num2.intValue());
                        if (cssStyle == null || (num3 = cssStyle.height) == null) {
                            num3 = 16;
                        }
                        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(iA, com.aliexpress.service.utils.a.a(context, num3.intValue()));
                        layoutParams.rightMargin = com.aliexpress.service.utils.a.a(context, 2.0f);
                        remoteImageView.load(str2);
                        linearLayout.addView((View) remoteImageView, (ViewGroup.LayoutParams) layoutParams);
                    }
                    if (!z || !z2) {
                        TextView textView = new TextView(context);
                        textView.setTextDirection(5);
                        textView.setTextSize((cssStyle == null || (num = cssStyle.fontSize) == null) ? 12.0f : num.intValue());
                        if (z) {
                            textView.setText(tag.text);
                            if (cssStyle != null) {
                                try {
                                    str = cssStyle.color;
                                } catch (Throwable th) {
                                    obj2 = Result.constructor-impl(kotlin.g.a(th));
                                }
                            } else {
                                str = null;
                            }
                            obj2 = Result.constructor-impl(Integer.valueOf(Color.parseColor(str)));
                            Integer numValueOf = Integer.valueOf(Color.parseColor("#979797"));
                            if (Result.isFailure-impl(obj2)) {
                                obj2 = numValueOf;
                            }
                            textView.setTextColor(((Number) obj2).intValue());
                            if (cssStyle != null ? kotlin.jvm.internal.i.a(cssStyle.bold, Boolean.TRUE) : false) {
                                textView.setTypeface(Typeface.DEFAULT_BOLD);
                            }
                            if (cssStyle != null ? kotlin.jvm.internal.i.a(cssStyle.strikethrough, Boolean.TRUE) : false) {
                                textView.setPaintFlags(textView.getPaintFlags() | 16);
                            } else if (cssStyle != null ? kotlin.jvm.internal.i.a(cssStyle.strikeThru, Boolean.TRUE) : false) {
                                textView.setPaintFlags(textView.getPaintFlags() | 16);
                            }
                        } else {
                            try {
                                obj = Result.constructor-impl(Html.fromHtml(tag.richText));
                            } catch (Throwable th2) {
                                obj = Result.constructor-impl(kotlin.g.a(th2));
                            }
                            if (Result.isFailure-impl(obj)) {
                                obj = null;
                            }
                            CharSequence charSequence = (Spanned) obj;
                            if (charSequence == null) {
                                charSequence = tag.richText;
                            }
                            textView.setText(charSequence);
                        }
                        Integer num4 = tag.maxLines;
                        if (num4 != null) {
                            int iIntValue = num4.intValue();
                            if (1 <= iIntValue && iIntValue < 5) {
                                textView.setMaxLines(num4.intValue());
                                textView.setEllipsize(TextUtils.TruncateAt.END);
                            }
                        }
                        linearLayout.addView(textView);
                    }
                    String str5 = cssStyle != null ? cssStyle.bgColor : null;
                    if (!(str5 == null || w.E(str5))) {
                        try {
                            GradientDrawable gradientDrawable = new GradientDrawable();
                            gradientDrawable.setCornerRadius(com.aliexpress.service.utils.a.a(context, 4.0f));
                            gradientDrawable.setColor(Color.parseColor(str5));
                            linearLayout.setBackground(gradientDrawable);
                            int iA2 = com.aliexpress.service.utils.a.a(context, 2.0f);
                            linearLayout.setPadding(iA2, 0, iA2, 0);
                            Result.constructor-impl(l.a);
                        } catch (Throwable th3) {
                            Result.constructor-impl(kotlin.g.a(th3));
                        }
                    }
                    viewGroup.addView(linearLayout);
                }
            }
            i = 2;
        }
    }
}
