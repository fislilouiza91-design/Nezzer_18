package com.aliexpress.component.ahe.view;

import android.content.Context;
import android.graphics.Typeface;
import android.text.SpannableStringBuilder;
import android.widget.TextView;
import bc0.o;
import bc0.p;
import bc0.q;
import com.ahe.android.hybridengine.widget.AHEOptimizeTextWidgetNode;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.ahe.android.hybridengine.widget.u;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AHEOptimizeCategoryPriceLabelWidgetNode extends AHEOptimizeTextWidgetNode {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHEAECATEGORYPRICELABEL_ROUNDOFFZERO = 1017615655124845551L;
    public static final long DXAECATEGORYPRICELABEL_AECATEGORYPRICELABEL = -3875347475239391573L;
    public static final long DXAECATEGORYPRICELABEL_COMMASTYLE = 921678626121215784L;
    public static final long DXAECATEGORYPRICELABEL_CURRENCYCODE = 2412535224595402482L;
    public static final long DXAECATEGORYPRICELABEL_CURRENCYSIZE = 2412536335713470738L;
    public static final long DXAECATEGORYPRICELABEL_CURRENCYSYMBOL = -4294121039767016465L;
    public static final long DXAECATEGORYPRICELABEL_CURRENCYTEXTSTYLE = -4072842430058837198L;
    public static final long DXAECATEGORYPRICELABEL_DECIMALPOINT = 1173920126526033893L;
    public static final long DXAECATEGORYPRICELABEL_DECIMALSIZE = -8437878173453059723L;
    public static final long DXAECATEGORYPRICELABEL_INTEGERSIZE = 6770673779558836372L;
    public static final long DXAECATEGORYPRICELABEL_ISCURRENCYLTR = -6262752788664607962L;
    public static final long DXAECATEGORYPRICELABEL_ISINCLUDEFONTPADDING = -2823321345956782334L;
    public static final long DXAECATEGORYPRICELABEL_NUMBERTEXTSTYLE = 2008378901268242254L;
    public static final long DXAECATEGORYPRICELABEL_PRICE = 19050247891224L;
    public static final long DXAECATEGORYPRICELABEL_PRICETYPE = -632784430723185218L;
    public static final long DXAECATEGORYPRICELABEL_SYMBOLPOSITION = 2424700398820827385L;
    private String commaStyle;
    private String currencyCode;
    private int currencySize;
    private String currencySymbol;
    private String currencyTextStyle;
    private String decimalPoint;
    private int decimalSize;
    private int integerSize;
    private boolean isCurrencyLTR;
    boolean isIncludeFontPadding;
    private String numberTextStyle;
    private String price;
    private String priceType;
    private boolean roundOffZero;
    SpannableStringBuilder spannableStringBuilder;
    private String symbolPosition;

    public static class Builder implements u {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public AHEWidgetNode build(Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "361469730") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("361469730", new Object[]{this, obj}) : new AHEOptimizeCategoryPriceLabelWidgetNode((Context) obj);
        }
    }

    public AHEOptimizeCategoryPriceLabelWidgetNode(Context context) {
        super(context);
        this.isIncludeFontPadding = true;
        this.roundOffZero = false;
    }

    public AHEWidgetNode build(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "660716939") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("660716939", new Object[]{this, obj}) : new AHEOptimizeCategoryPriceLabelWidgetNode((Context) obj);
    }

    public void measureWithOptimize(int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2125385750")) {
            iSurgeon.surgeon$dispatch("2125385750", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)});
        } else {
            super.measureWithOptimize(i, i2);
        }
    }

    public void onClone(AHEWidgetNode aHEWidgetNode, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "788195927")) {
            iSurgeon.surgeon$dispatch("788195927", new Object[]{this, aHEWidgetNode, Boolean.valueOf(z)});
            return;
        }
        if (aHEWidgetNode == null || !(aHEWidgetNode instanceof AHEOptimizeCategoryPriceLabelWidgetNode)) {
            return;
        }
        super/*com.ahe.android.hybridengine.widget.AHETextViewWidgetNode*/.onClone(aHEWidgetNode, z);
        AHEOptimizeCategoryPriceLabelWidgetNode aHEOptimizeCategoryPriceLabelWidgetNode = (AHEOptimizeCategoryPriceLabelWidgetNode) aHEWidgetNode;
        this.commaStyle = aHEOptimizeCategoryPriceLabelWidgetNode.commaStyle;
        this.priceType = aHEOptimizeCategoryPriceLabelWidgetNode.priceType;
        this.currencyCode = aHEOptimizeCategoryPriceLabelWidgetNode.currencyCode;
        this.currencySize = aHEOptimizeCategoryPriceLabelWidgetNode.currencySize;
        this.currencySymbol = aHEOptimizeCategoryPriceLabelWidgetNode.currencySymbol;
        this.currencyTextStyle = aHEOptimizeCategoryPriceLabelWidgetNode.currencyTextStyle;
        this.decimalPoint = aHEOptimizeCategoryPriceLabelWidgetNode.decimalPoint;
        this.decimalSize = aHEOptimizeCategoryPriceLabelWidgetNode.decimalSize;
        this.integerSize = aHEOptimizeCategoryPriceLabelWidgetNode.integerSize;
        this.isCurrencyLTR = aHEOptimizeCategoryPriceLabelWidgetNode.isCurrencyLTR;
        this.numberTextStyle = aHEOptimizeCategoryPriceLabelWidgetNode.numberTextStyle;
        this.price = aHEOptimizeCategoryPriceLabelWidgetNode.price;
        this.symbolPosition = aHEOptimizeCategoryPriceLabelWidgetNode.symbolPosition;
        this.roundOffZero = aHEOptimizeCategoryPriceLabelWidgetNode.roundOffZero;
        this.isIncludeFontPadding = aHEOptimizeCategoryPriceLabelWidgetNode.isIncludeFontPadding;
    }

    public void onSetIntAttribute(long j, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "340860806")) {
            iSurgeon.surgeon$dispatch("340860806", new Object[]{this, Long.valueOf(j), Integer.valueOf(i)});
            return;
        }
        if (j == 2412536335713470738L) {
            this.currencySize = i;
            return;
        }
        if (j == -8437878173453059723L) {
            this.decimalSize = i;
            return;
        }
        if (j == 6770673779558836372L) {
            this.integerSize = i;
            return;
        }
        if (j == -6262752788664607962L) {
            this.isCurrencyLTR = i != 0;
            return;
        }
        if (j == -2823321345956782334L) {
            this.isIncludeFontPadding = i == 1;
        } else if (j == 1017615655124845551L) {
            this.roundOffZero = i != 0;
        } else {
            super.onSetIntAttribute(j, i);
        }
    }

    public void onSetStringAttribute(long j, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1394933853")) {
            iSurgeon.surgeon$dispatch("-1394933853", new Object[]{this, Long.valueOf(j), str});
            return;
        }
        if (j == 921678626121215784L) {
            this.commaStyle = str;
            return;
        }
        if (j == -632784430723185218L) {
            this.priceType = str;
            return;
        }
        if (j == 2412535224595402482L) {
            this.currencyCode = str;
            return;
        }
        if (j == -4294121039767016465L) {
            this.currencySymbol = str;
            return;
        }
        if (j == -4072842430058837198L) {
            this.currencyTextStyle = str;
            return;
        }
        if (j == 1173920126526033893L) {
            this.decimalPoint = str;
            return;
        }
        if (j == 2008378901268242254L) {
            this.numberTextStyle = str;
            return;
        }
        if (j == 2424700398820827385L) {
            this.symbolPosition = str;
        } else if (j == 19050247891224L) {
            this.price = str;
        } else {
            super/*com.ahe.android.hybridengine.widget.AHETextViewWidgetNode*/.onSetStringAttribute(j, str);
        }
    }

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
    public void setNativeText(TextView textView, CharSequence charSequence) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-972896233")) {
            iSurgeon.surgeon$dispatch("-972896233", new Object[]{this, textView, charSequence});
            return;
        }
        textView.setIncludeFontPadding(this.isIncludeFontPadding);
        SpannableStringBuilder spannableStringBuilderA = p.a(new q.a().q(this.priceType).n(getTextSize()).k(this.price).b(this.commaStyle).c(this.currencySymbol).g(this.decimalPoint).m(this.symbolPosition).d(this.currencyCode).i(this.integerSize).h(this.decimalSize).e(this.currencySize).f(this.currencyTextStyle).j(this.numberTextStyle).l(this.roundOffZero).p(this.isCurrencyLTR).o(o.g()).a());
        this.spannableStringBuilder = spannableStringBuilderA;
        if (spannableStringBuilderA == null) {
            super/*com.ahe.android.hybridengine.widget.AHETextViewWidgetNode*/.setNativeText(textView, charSequence);
            return;
        }
        try {
            textView.setText(spannableStringBuilderA);
            setText(this.spannableStringBuilder);
        } catch (Exception e) {
            com.aliexpress.service.utils.l.d("DXAeTextViewWidgetNode", e, new Object[0]);
            super/*com.ahe.android.hybridengine.widget.AHETextViewWidgetNode*/.setNativeText(textView, charSequence);
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002e  */
    public void setNativeTextStyle(TextView textView, int i) {
        int i2 = 2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1478857095")) {
            iSurgeon.surgeon$dispatch("1478857095", new Object[]{this, textView, Integer.valueOf(i)});
            return;
        }
        super/*com.ahe.android.hybridengine.widget.AHETextViewWidgetNode*/.setNativeTextStyle(textView, i);
        textView.setIncludeFontPadding(this.isIncludeFontPadding);
        if (i == 0) {
            i2 = 0;
        } else if (i == 1) {
            i2 = 1;
        } else if (i != 2) {
            if (i != 3) {
                i2 = 0;
            } else {
                i2 = 3;
            }
        }
        Typeface typefaceC = bc0.j.a.c(textView.getContext(), i2, "regular");
        if (typefaceC != null) {
            textView.setTypeface(typefaceC);
        }
    }
}
