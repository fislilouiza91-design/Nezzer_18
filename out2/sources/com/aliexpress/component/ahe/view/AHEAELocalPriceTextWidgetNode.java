package com.aliexpress.component.ahe.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.Spannable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.ahe.android.hybridengine.AHERuntimeContext;
import com.ahe.android.hybridengine.AHEngine;
import com.ahe.android.hybridengine.view.AHEMeasuredTextView;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.view.ai.AHEAIRatingWidgetNode;
import com.aliexpress.component.photopicker.PhotoPickerActivity;
import com.aliexpress.localprice.api.Template;
import com.aliexpress.module.launcher.BaseInitApplication;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.collections.i0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\t\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\u0005\u0018\u0000 X2\u00020\u0001:\u0001XB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0014\u001a\u00020\u0013*\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0013\u0010\u0017\u001a\u00020\t*\u00020\u0016H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0013\u0010\u001a\u001a\u00020\u0019*\u00020\u0016H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001e\u001a\u00020\u00012\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0019\u0010#\u001a\u00020\"2\b\u0010!\u001a\u0004\u0018\u00010 H\u0014¢\u0006\u0004\b#\u0010$J\u001f\u0010%\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\fH\u0015¢\u0006\u0004\b%\u0010&J!\u0010'\u001a\u00020\u00062\u0006\u0010!\u001a\u00020 2\b\u0010\u0005\u001a\u0004\u0018\u00010\"H\u0014¢\u0006\u0004\b'\u0010(J!\u0010+\u001a\u00020\u00062\b\u0010)\u001a\u0004\u0018\u00010\u00012\u0006\u0010*\u001a\u00020\tH\u0016¢\u0006\u0004\b+\u0010,J\u001f\u00100\u001a\u00020\u00062\u0006\u0010.\u001a\u00020-2\u0006\u0010/\u001a\u00020\u0016H\u0014¢\u0006\u0004\b0\u00101J\u001f\u00102\u001a\u00020\u00062\u0006\u0010.\u001a\u00020-2\u0006\u0010/\u001a\u00020\fH\u0014¢\u0006\u0004\b2\u00103R\u0016\u00104\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u0016\u00106\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00105R\u0016\u00107\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00105R\u0016\u00108\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00105R\u0016\u00109\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0016\u0010;\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u00105R\u0016\u0010<\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010:R\u0016\u0010=\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u00105R\u0016\u0010>\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010:R\u0016\u0010?\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u00105R\u0016\u0010@\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u00105R\u0016\u0010A\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010:R\u0016\u0010B\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010:R\u0016\u0010C\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u00105R\u0016\u0010D\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u00105R\u0016\u0010E\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010:R\u0016\u0010F\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010:R\u0016\u0010G\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u00105R\u0018\u0010I\u001a\u0004\u0018\u00010H8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010JR\u0018\u0010L\u001a\u0004\u0018\u00010K8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010MR\u0018\u0010N\u001a\u00020\t*\u00020\f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bN\u0010OR\u0018\u0010R\u001a\u00020\f*\u00020\f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bP\u0010QR\u0018\u0010S\u001a\u00020\t*\u00020\u00168BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bS\u0010\u0018R\u0018\u0010W\u001a\u00020\f*\u00020T8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bU\u0010V¨\u0006Y"}, d2 = {"Lcom/aliexpress/component/ahe/view/AHEAELocalPriceTextWidgetNode;", "Lcom/ahe/android/hybridengine/widget/AHEWidgetNode;", "<init>", "()V", "Landroid/widget/TextView;", "weakView", "Lkotlin/l;", "bindView", "(Landroid/widget/TextView;)V", InitSecurityBridge.BLANK_STRING, "isEnableHomeImageAsyncRender", "()Z", InitSecurityBridge.BLANK_STRING, "widthMeasureSpec", "heightMeasureSpec", "Lcom/ahe/android/hybridengine/view/AHEMeasuredTextView;", "makeHelperTextView", "(II)Lcom/ahe/android/hybridengine/view/AHEMeasuredTextView;", "Lkotlin/Pair;", "Landroid/view/ViewGroup$LayoutParams;", "toLayoutParams", "(Lkotlin/Pair;)Landroid/view/ViewGroup$LayoutParams;", InitSecurityBridge.BLANK_STRING, "tryToBoolean", "(Ljava/lang/String;)Z", "Lcom/aliexpress/localprice/api/Template;", "toTemplate", "(Ljava/lang/String;)Lcom/aliexpress/localprice/api/Template;", InitSecurityBridge.BLANK_STRING, "object", "build", "(Ljava/lang/Object;)Lcom/ahe/android/hybridengine/widget/AHEWidgetNode;", "Landroid/content/Context;", "context", "Landroid/view/View;", "onCreateView", "(Landroid/content/Context;)Landroid/view/View;", "onMeasure", "(II)V", "onRenderView", "(Landroid/content/Context;Landroid/view/View;)V", "widgetNode", "deepClone", "onClone", "(Lcom/ahe/android/hybridengine/widget/AHEWidgetNode;Z)V", InitSecurityBridge.BLANK_STRING, "key", "attr", "onSetStringAttribute", "(JLjava/lang/String;)V", "onSetIntAttribute", "(JI)V", PhotoPickerActivity.BIZ_CODE, "Ljava/lang/String;", "priceExpression", "adjustsFontSize", "currencyBold", "currencyColor", "I", "decimalBold", "decimalSize", "integerBold", "priceColor", "templateType", "priceStructureConfig", "downgradeFontSize", "downgradeTextColor", "underlinePrice", "useOriginalWidth", "maxWidth", "maxLine", "includeFontPadding", "Lvh0/d;", "parser", "Lvh0/d;", "Lvh0/a;", "builder", "Lvh0/a;", "isExactly", "(I)Z", "getMeasureSpecSize", "(I)I", "measureSpecSize", "isFalse", InitSecurityBridge.BLANK_STRING, "getCeil", "(F)I", "ceil", "Companion", "component_ahe_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class AHEAELocalPriceTextWidgetNode extends AHEWidgetNode {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long DXAELOCALPRICETEXT_ADJUSTSFONTSIZE = 8601920746028839231L;
    public static final long DXAELOCALPRICETEXT_AELOCALPRICETEXT = 4121252261980165913L;
    public static final long DXAELOCALPRICETEXT_BIZCODE = 4692571841309926215L;
    public static final long DXAELOCALPRICETEXT_CURRENCYBOLD = 2412535155058914296L;
    public static final long DXAELOCALPRICETEXT_CURRENCYCOLOR = 14553725184321655L;
    public static final long DXAELOCALPRICETEXT_DECIMALBOLD = -8437878763924425637L;
    public static final long DXAELOCALPRICETEXT_DECIMALSIZE = -8437878173453059723L;
    public static final long DXAELOCALPRICETEXT_DOWNGRADEFONTSIZE = 1178906371745050622L;
    public static final long DXAELOCALPRICETEXT_DOWNGRADETEXTCOLOR = -6604423305429506447L;
    public static final long DXAELOCALPRICETEXT_INCLUDEFONTPADDING = 2754438693562732868L;
    public static final long DXAELOCALPRICETEXT_INTEGERBOLD = 6770673189087470458L;
    public static final long DXAELOCALPRICETEXT_MAXLINE = 5100279833464345941L;
    public static final long DXAELOCALPRICETEXT_MAXWIDTH = 4685059378591825230L;
    public static final long DXAELOCALPRICETEXT_PRICECOLOR = 6354929676267037212L;
    public static final long DXAELOCALPRICETEXT_PRICEEXPRESSION = -7211712437522253742L;
    public static final long DXAELOCALPRICETEXT_PRICESTRUCTURECONFIG = -5091998338301596338L;
    public static final long DXAELOCALPRICETEXT_TEMPLATETYPE = -1464632889804330998L;
    public static final long DXAELOCALPRICETEXT_UNDERLINEPRICE = 2437183182647949767L;
    public static final long DXAELOCALPRICETEXT_USEORIGINALWIDTH = -4901405016020541806L;

    @Nullable
    private vh0.a builder;
    private int maxWidth;

    @Nullable
    private vh0.d parser;

    @NotNull
    private String bizCode = "DinamicX";

    @NotNull
    private String priceExpression = InitSecurityBridge.BLANK_STRING;

    @NotNull
    private String adjustsFontSize = "false";

    @NotNull
    private String currencyBold = "false";
    private int currencyColor = AHEAIRatingWidgetNode.DEFAULT_FILLED_COLOR;

    @NotNull
    private String decimalBold = "false";
    private int decimalSize = 12;

    @NotNull
    private String integerBold = "false";
    private int priceColor = AHEAIRatingWidgetNode.DEFAULT_FILLED_COLOR;

    @NotNull
    private String templateType = "DEFAULT";

    @NotNull
    private String priceStructureConfig = InitSecurityBridge.BLANK_STRING;
    private int downgradeFontSize = 12;
    private int downgradeTextColor = AHEAIRatingWidgetNode.DEFAULT_FILLED_COLOR;

    @NotNull
    private String underlinePrice = "false";

    @NotNull
    private String useOriginalWidth = "false";
    private int maxLine = 1;

    @NotNull
    private String includeFontPadding = "true";

    private final void bindView(TextView weakView) {
        int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1123174876")) {
            iSurgeon.surgeon$dispatch("1123174876", new Object[]{this, weakView});
            return;
        }
        if (weakView == null) {
            return;
        }
        if (getMeasuredWidth() > 0 && getMeasuredHeight() > 0 && isEnableHomeImageAsyncRender()) {
            vh0.a aVar = this.builder;
            if (aVar == null) {
                return;
            }
            aVar.e(weakView, tryToBoolean(this.adjustsFontSize));
            return;
        }
        if (weakView.getMeasuredWidth() < getMeasuredWidth()) {
            weakView.post(new e(this, weakView, i));
            return;
        }
        vh0.a aVar2 = this.builder;
        if (aVar2 == null) {
            return;
        }
        aVar2.e(weakView, tryToBoolean(this.adjustsFontSize));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: bindView$lambda-2, reason: not valid java name */
    public static final void m961bindView$lambda2(AHEAELocalPriceTextWidgetNode aHEAELocalPriceTextWidgetNode, TextView textView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1976576016")) {
            iSurgeon.surgeon$dispatch("-1976576016", new Object[]{aHEAELocalPriceTextWidgetNode, textView});
        } else {
            kotlin.jvm.internal.i.f(aHEAELocalPriceTextWidgetNode, "this$0");
            aHEAELocalPriceTextWidgetNode.bindView(textView);
        }
    }

    private final int getCeil(float f) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1490341746") ? ((Integer) iSurgeon.surgeon$dispatch("-1490341746", new Object[]{this, Float.valueOf(f)})).intValue() : (int) Math.ceil(f);
    }

    private final int getMeasureSpecSize(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "542800624") ? ((Integer) iSurgeon.surgeon$dispatch("542800624", new Object[]{this, Integer.valueOf(i)})).intValue() : View.MeasureSpec.getSize(i);
    }

    private final boolean isEnableHomeImageAsyncRender() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1425130763")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1425130763", new Object[]{this})).booleanValue();
        }
        if (ar1.e.a) {
            AHERuntimeContext aHERuntimeContext = getAHERuntimeContext();
            if ("homepage".equals(aHERuntimeContext == null ? null : aHERuntimeContext.m())) {
                return true;
            }
        }
        return false;
    }

    private final boolean isExactly(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1824969193")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1824969193", new Object[]{this, Integer.valueOf(i)})).booleanValue();
        }
        return View.MeasureSpec.getMode(i) == 1073741824;
    }

    private final boolean isFalse(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1062186101") ? ((Boolean) iSurgeon.surgeon$dispatch("1062186101", new Object[]{this, str})).booleanValue() : kotlin.jvm.internal.i.a(str, "false");
    }

    private final AHEMeasuredTextView makeHelperTextView(int widthMeasureSpec, int heightMeasureSpec) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-370090929")) {
            return (AHEMeasuredTextView) iSurgeon.surgeon$dispatch("-370090929", new Object[]{this, Integer.valueOf(widthMeasureSpec), Integer.valueOf(heightMeasureSpec)});
        }
        AHEMeasuredTextView aHEMeasuredTextView = new AHEMeasuredTextView(AHEngine.p());
        aHEMeasuredTextView.setLayoutParams(toLayoutParams(new Pair<>(Integer.valueOf(widthMeasureSpec), Integer.valueOf(heightMeasureSpec))));
        TextPaint paint = aHEMeasuredTextView.getPaint();
        v7.a.a aVar = v7.a.c;
        BaseInitApplication baseInitApplication = com.aidc.immortal.a.a;
        kotlin.jvm.internal.i.e(baseInitApplication, "getContext()");
        aVar.getClass();
        paint.setTypeface(v7.a.a.b(0, baseInitApplication));
        return aHEMeasuredTextView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: onRenderView$lambda-1, reason: not valid java name */
    public static final void m962onRenderView$lambda1(View view, AHEAELocalPriceTextWidgetNode aHEAELocalPriceTextWidgetNode) {
        String strF;
        String strF2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2125210847")) {
            iSurgeon.surgeon$dispatch("2125210847", new Object[]{view, aHEAELocalPriceTextWidgetNode});
            return;
        }
        kotlin.jvm.internal.i.f(aHEAELocalPriceTextWidgetNode, "this$0");
        TextView textView = (TextView) view;
        if (textView == null) {
            return;
        }
        Object tag = textView.getTag();
        vh0.d dVar = aHEAELocalPriceTextWidgetNode.parser;
        String str = "EMPTY_FORMAT_TEXT";
        if (dVar == null || (strF = dVar.f()) == null) {
            strF = "EMPTY_FORMAT_TEXT";
        }
        if (kotlin.jvm.internal.i.a(tag, strF)) {
            CharSequence text = textView.getText();
            String string = (text == null || text.length() == 0) ? "EMPTY_VIEW_TEXT" : textView.getText().toString();
            vh0.d dVar2 = aHEAELocalPriceTextWidgetNode.parser;
            if (dVar2 != null && (strF2 = dVar2.f()) != null) {
                str = strF2;
            }
            if (kotlin.jvm.internal.i.a(string, str)) {
                return;
            }
            ke.i.u("DxLocalPriceError", i0.k(new Pair[]{new Pair("bizName", aHEAELocalPriceTextWidgetNode.bizCode), new Pair("viewText", string), new Pair(str, str)}));
        }
    }

    private final ViewGroup.LayoutParams toLayoutParams(Pair<Integer, Integer> pair) {
        int size;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1848457017")) {
            return (ViewGroup.LayoutParams) iSurgeon.surgeon$dispatch("-1848457017", new Object[]{this, pair});
        }
        if (isExactly(((Number) pair.getFirst()).intValue())) {
            size = View.MeasureSpec.getSize(((Number) pair.getFirst()).intValue());
        } else {
            size = this.maxWidth;
            if (size == 0) {
                size = -2;
            }
        }
        return new ViewGroup.LayoutParams(size, isExactly(((Number) pair.getSecond()).intValue()) ? View.MeasureSpec.getSize(((Number) pair.getSecond()).intValue()) : -2);
    }

    private final Template toTemplate(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1942418539")) {
            return (Template) iSurgeon.surgeon$dispatch("-1942418539", new Object[]{this, str});
        }
        int iHashCode = str.hashCode();
        if (iHashCode != -2032180703) {
            if (iHashCode != -320743435) {
                if (iHashCode == -59373463 && str.equals("SMALL_CURRENCY")) {
                    return Template.SMALL_ONLY_CURRENCY;
                }
            } else if (str.equals("INTEGER_STRESS")) {
                return Template.INTEGER_STRESS;
            }
        } else if (str.equals("DEFAULT")) {
            return Template.DEFAULT;
        }
        return vh0.b.h.a().i();
    }

    private final boolean tryToBoolean(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1802599546")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1802599546", new Object[]{this, str})).booleanValue();
        }
        try {
            return Boolean.parseBoolean(str);
        } catch (Exception unused) {
            return false;
        }
    }

    @NotNull
    public AHEWidgetNode build(@Nullable Object object) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "3707988") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("3707988", new Object[]{this, object}) : new AHEAELocalPriceTextWidgetNode();
    }

    public void onClone(@Nullable AHEWidgetNode widgetNode, boolean deepClone) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1631361824")) {
            iSurgeon.surgeon$dispatch("-1631361824", new Object[]{this, widgetNode, Boolean.valueOf(deepClone)});
            return;
        }
        if (widgetNode == null || !(widgetNode instanceof AHEAELocalPriceTextWidgetNode)) {
            return;
        }
        super.onClone(widgetNode, deepClone);
        AHEAELocalPriceTextWidgetNode aHEAELocalPriceTextWidgetNode = (AHEAELocalPriceTextWidgetNode) widgetNode;
        this.adjustsFontSize = aHEAELocalPriceTextWidgetNode.adjustsFontSize;
        this.currencyBold = aHEAELocalPriceTextWidgetNode.currencyBold;
        this.currencyColor = aHEAELocalPriceTextWidgetNode.currencyColor;
        this.decimalBold = aHEAELocalPriceTextWidgetNode.decimalBold;
        this.decimalSize = aHEAELocalPriceTextWidgetNode.decimalSize;
        this.downgradeFontSize = aHEAELocalPriceTextWidgetNode.downgradeFontSize;
        this.downgradeTextColor = aHEAELocalPriceTextWidgetNode.downgradeTextColor;
        this.integerBold = aHEAELocalPriceTextWidgetNode.integerBold;
        this.priceColor = aHEAELocalPriceTextWidgetNode.priceColor;
        this.priceStructureConfig = aHEAELocalPriceTextWidgetNode.priceStructureConfig;
        this.templateType = aHEAELocalPriceTextWidgetNode.templateType;
        this.underlinePrice = aHEAELocalPriceTextWidgetNode.underlinePrice;
        this.maxWidth = aHEAELocalPriceTextWidgetNode.maxWidth;
        this.bizCode = aHEAELocalPriceTextWidgetNode.bizCode;
        this.priceExpression = aHEAELocalPriceTextWidgetNode.priceExpression;
        this.maxLine = aHEAELocalPriceTextWidgetNode.maxLine;
        this.useOriginalWidth = aHEAELocalPriceTextWidgetNode.useOriginalWidth;
        this.includeFontPadding = aHEAELocalPriceTextWidgetNode.includeFontPadding;
    }

    @NotNull
    public View onCreateView(@Nullable Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1487182368")) {
            return (View) iSurgeon.surgeon$dispatch("1487182368", new Object[]{this, context});
        }
        TextView textView = new TextView(context);
        v7.a.a aVar = v7.a.c;
        BaseInitApplication baseInitApplication = com.aidc.immortal.a.a;
        kotlin.jvm.internal.i.e(baseInitApplication, "getContext()");
        aVar.getClass();
        textView.setTypeface(v7.a.a.b(0, baseInitApplication));
        return textView;
    }

    @SuppressLint({"WrongCall"})
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        vh0.a aVarD;
        vh0.a color;
        vh0.a aVarF;
        vh0.a aVarB;
        vh0.a aVarG;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-961023583")) {
            iSurgeon.surgeon$dispatch("-961023583", new Object[]{this, Integer.valueOf(widthMeasureSpec), Integer.valueOf(heightMeasureSpec)});
            return;
        }
        if (this.parser == null || this.builder == null) {
            vh0.d dVar = new vh0.d(this.bizCode, this.priceStructureConfig, this.priceExpression);
            this.parser = dVar;
            vh0.a aVarE = dVar.e();
            this.builder = (aVarE == null || (aVarD = aVarE.d((float) this.decimalSize)) == null || (color = aVarD.setColor(this.priceColor)) == null || (aVarF = color.f(tryToBoolean(this.decimalBold))) == null || (aVarB = aVarF.b(tryToBoolean(this.integerBold))) == null || (aVarG = aVarB.g(this.currencyColor)) == null) ? null : aVarG.a(toTemplate(this.templateType));
        }
        vh0.d dVar2 = this.parser;
        if (dVar2 == null || !dVar2.g()) {
            AHEMeasuredTextView aHEMeasuredTextViewMakeHelperTextView = makeHelperTextView(widthMeasureSpec, heightMeasureSpec);
            int i = this.maxLine;
            if (i != 0) {
                aHEMeasuredTextViewMakeHelperTextView.setMaxLines(i);
                aHEMeasuredTextViewMakeHelperTextView.setEllipsize(TextUtils.TruncateAt.END);
            }
            aHEMeasuredTextViewMakeHelperTextView.setIncludeFontPadding(true ^ isFalse(this.includeFontPadding));
            vh0.d dVar3 = this.parser;
            aHEMeasuredTextViewMakeHelperTextView.setText(dVar3 != null ? dVar3.f() : null);
            aHEMeasuredTextViewMakeHelperTextView.setTextSize(0, this.downgradeFontSize);
            aHEMeasuredTextViewMakeHelperTextView.setTextColor(this.downgradeTextColor);
            aHEMeasuredTextViewMakeHelperTextView.onMeasure(widthMeasureSpec, heightMeasureSpec);
            setMeasuredDimension(aHEMeasuredTextViewMakeHelperTextView.getMeasuredWidth(), aHEMeasuredTextViewMakeHelperTextView.getMeasuredHeight());
            return;
        }
        if (!tryToBoolean(this.adjustsFontSize)) {
            AHEMeasuredTextView aHEMeasuredTextViewMakeHelperTextView2 = makeHelperTextView(widthMeasureSpec, heightMeasureSpec);
            aHEMeasuredTextViewMakeHelperTextView2.setMaxLines(this.maxLine);
            aHEMeasuredTextViewMakeHelperTextView2.setEllipsize(TextUtils.TruncateAt.END);
            aHEMeasuredTextViewMakeHelperTextView2.setIncludeFontPadding(true ^ isFalse(this.includeFontPadding));
            vh0.a aVar = this.builder;
            if (aVar != null) {
                aVar.e(aHEMeasuredTextViewMakeHelperTextView2, false);
            }
            aHEMeasuredTextViewMakeHelperTextView2.onMeasure(widthMeasureSpec, heightMeasureSpec);
            setMeasuredDimension(aHEMeasuredTextViewMakeHelperTextView2.getMeasuredWidth(), aHEMeasuredTextViewMakeHelperTextView2.getMeasuredHeight());
            return;
        }
        if (isExactly(widthMeasureSpec)) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
            return;
        }
        int i2 = this.maxWidth;
        if (i2 <= 0) {
            i2 = com.aliexpress.service.utils.a.i(AHEngine.p());
        }
        int measureSpecSize = getMeasureSpecSize(widthMeasureSpec);
        if (i2 > measureSpecSize) {
            i2 = measureSpecSize;
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i2, 1073741824);
        AHEMeasuredTextView aHEMeasuredTextViewMakeHelperTextView3 = makeHelperTextView(iMakeMeasureSpec, heightMeasureSpec);
        aHEMeasuredTextViewMakeHelperTextView3.onMeasure(iMakeMeasureSpec, heightMeasureSpec);
        wh0.c cVar = this.builder;
        wh0.c cVar2 = cVar instanceof wh0.c ? cVar : null;
        Triple tripleL = cVar2 == null ? null : cVar2.l(aHEMeasuredTextViewMakeHelperTextView3, aHEMeasuredTextViewMakeHelperTextView3.getMeasuredWidth());
        Spannable spannable = tripleL == null ? null : (Spannable) tripleL.getFirst();
        AHEMeasuredTextView aHEMeasuredTextViewMakeHelperTextView4 = makeHelperTextView(iMakeMeasureSpec, heightMeasureSpec);
        int i3 = this.maxLine;
        if (i3 != 0) {
            aHEMeasuredTextViewMakeHelperTextView4.setMaxLines(i3);
            aHEMeasuredTextViewMakeHelperTextView4.setEllipsize(TextUtils.TruncateAt.END);
        }
        aHEMeasuredTextViewMakeHelperTextView4.setIncludeFontPadding(true ^ isFalse(this.includeFontPadding));
        aHEMeasuredTextViewMakeHelperTextView4.setText(spannable);
        aHEMeasuredTextViewMakeHelperTextView4.onMeasure(iMakeMeasureSpec, heightMeasureSpec);
        Float f = tripleL == null ? null : (Float) tripleL.getSecond();
        float measuredWidth = f == null ? aHEMeasuredTextViewMakeHelperTextView4.getMeasuredWidth() : f.floatValue();
        int measuredHeight = aHEMeasuredTextViewMakeHelperTextView4.getMeasuredHeight();
        if (!tryToBoolean(this.useOriginalWidth)) {
            if (measuredWidth <= i2) {
                setMeasuredDimension(getCeil(measuredWidth), measuredHeight);
                return;
            } else {
                setMeasuredDimension(aHEMeasuredTextViewMakeHelperTextView4.getMeasuredWidth(), measuredHeight);
                return;
            }
        }
        wh0.c cVar3 = this.builder;
        wh0.c cVar4 = cVar3 instanceof wh0.c ? cVar3 : null;
        Triple tripleL2 = cVar4 == null ? null : cVar4.l(aHEMeasuredTextViewMakeHelperTextView3, com.aliexpress.service.utils.a.i(AHEngine.p()));
        Float f2 = tripleL2 != null ? (Float) tripleL2.getSecond() : null;
        float measuredWidth2 = f2 == null ? aHEMeasuredTextViewMakeHelperTextView4.getMeasuredWidth() : f2.floatValue();
        if (measuredWidth2 >= aHEMeasuredTextViewMakeHelperTextView4.getMeasuredWidth()) {
            measuredWidth2 = aHEMeasuredTextViewMakeHelperTextView4.getMeasuredWidth();
        }
        setMeasuredDimension(getCeil(measuredWidth2), measuredHeight);
    }

    public void onRenderView(@NotNull Context context, @Nullable View weakView) {
        String strF;
        int i = 1;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "840708058")) {
            iSurgeon.surgeon$dispatch("840708058", new Object[]{this, context, weakView});
            return;
        }
        kotlin.jvm.internal.i.f(context, "context");
        if (weakView == null || !(weakView instanceof TextView)) {
            return;
        }
        TextView textView = (TextView) weakView;
        TextPaint paint = textView.getPaint();
        v7.a.a aVar = v7.a.c;
        BaseInitApplication baseInitApplication = com.aidc.immortal.a.a;
        kotlin.jvm.internal.i.e(baseInitApplication, "getContext()");
        aVar.getClass();
        paint.setTypeface(v7.a.a.b(0, baseInitApplication));
        if (tryToBoolean(this.underlinePrice)) {
            textView.getPaint().setFlags(16);
            textView.getPaint().setAntiAlias(true);
        }
        textView.setIncludeFontPadding(!isFalse(this.includeFontPadding));
        vh0.d dVar = this.parser;
        if (dVar == null || dVar.g()) {
            int i2 = this.maxLine;
            if (i2 != 0) {
                textView.setMaxLines(i2);
                textView.setEllipsize(TextUtils.TruncateAt.END);
            }
            bindView(textView);
        } else {
            int i3 = this.maxLine;
            if (i3 != 0) {
                textView.setMaxLines(i3);
                textView.setEllipsize(TextUtils.TruncateAt.END);
            }
            vh0.d dVar2 = this.parser;
            textView.setText(dVar2 == null ? null : dVar2.f());
            textView.setTextSize(0, this.downgradeFontSize);
            textView.setTextColor(this.downgradeTextColor);
        }
        vh0.d dVar3 = this.parser;
        String str = "EMPTY_FORMAT_TEXT";
        if (dVar3 != null && (strF = dVar3.f()) != null) {
            str = strF;
        }
        textView.setTag(str);
        textView.postDelayed(new com.aliexpress.anc.core.container.j(weakView, this, i), 100L);
    }

    public void onSetIntAttribute(long key, int attr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1919260431")) {
            iSurgeon.surgeon$dispatch("1919260431", new Object[]{this, Long.valueOf(key), Integer.valueOf(attr)});
            return;
        }
        if (key == -8437878173453059723L) {
            this.decimalSize = attr;
            return;
        }
        if (key == DXAELOCALPRICETEXT_DOWNGRADEFONTSIZE) {
            this.downgradeFontSize = attr;
            return;
        }
        if (key == 4685059378591825230L) {
            this.maxWidth = attr;
            return;
        }
        if (key == DXAELOCALPRICETEXT_MAXLINE) {
            this.maxLine = attr;
            return;
        }
        if (key == DXAELOCALPRICETEXT_DOWNGRADETEXTCOLOR) {
            this.downgradeTextColor = attr;
            return;
        }
        if (key == DXAELOCALPRICETEXT_PRICECOLOR) {
            this.priceColor = attr;
        } else if (key == DXAELOCALPRICETEXT_CURRENCYCOLOR) {
            this.currencyColor = attr;
        } else {
            super.onSetIntAttribute(key, attr);
        }
    }

    public void onSetStringAttribute(long key, @NotNull String attr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "283728044")) {
            iSurgeon.surgeon$dispatch("283728044", new Object[]{this, Long.valueOf(key), attr});
            return;
        }
        kotlin.jvm.internal.i.f(attr, "attr");
        if (key == DXAELOCALPRICETEXT_PRICESTRUCTURECONFIG) {
            this.priceStructureConfig = attr;
            return;
        }
        if (key == 4692571841309926215L) {
            this.bizCode = attr;
            return;
        }
        if (key == DXAELOCALPRICETEXT_PRICEEXPRESSION) {
            this.priceExpression = attr;
            return;
        }
        if (key == DXAELOCALPRICETEXT_ADJUSTSFONTSIZE) {
            this.adjustsFontSize = attr;
            return;
        }
        if (key == DXAELOCALPRICETEXT_CURRENCYBOLD) {
            this.currencyBold = attr;
            return;
        }
        if (key == DXAELOCALPRICETEXT_DECIMALBOLD) {
            this.decimalBold = attr;
            return;
        }
        if (key == DXAELOCALPRICETEXT_INTEGERBOLD) {
            this.integerBold = attr;
            return;
        }
        if (key == DXAELOCALPRICETEXT_TEMPLATETYPE) {
            this.templateType = attr;
            return;
        }
        if (key == DXAELOCALPRICETEXT_UNDERLINEPRICE) {
            this.underlinePrice = attr;
            return;
        }
        if (key == DXAELOCALPRICETEXT_USEORIGINALWIDTH) {
            this.useOriginalWidth = attr;
        } else if (key == DXAELOCALPRICETEXT_INCLUDEFONTPADDING) {
            this.includeFontPadding = attr;
        } else {
            super.onSetStringAttribute(key, attr);
        }
    }
}
