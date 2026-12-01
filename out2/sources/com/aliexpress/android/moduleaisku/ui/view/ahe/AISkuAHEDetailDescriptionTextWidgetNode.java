package com.aliexpress.android.moduleaisku.ui.view.ahe;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.ahe.android.hybridengine.widget.u;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.aliexpress.android.moduleaisku.util.v;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.ahe.ext.AHEWrapperView;
import com.aliexpress.component.ahe.pojo.AEDetailRichTextBannerItem;
import com.aliexpress.component.ahe.view.ai.AHEAIRatingWidgetNode;
import com.aliexpress.module.launcher.BaseInitApplication;
import com.aliexpress.module.productdesc.service.pojo.TextBlock;
import java.util.List;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.collections.EmptyList;
import kotlin.collections.y;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pe0.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 92\u00020\u0001:\u0002:;B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\n\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\n\u0010\bJ#\u0010\u000f\u001a\u00020\u000e2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0013\u001a\u00020\u00012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0018\u001a\u00020\u000e2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u001aH\u0014¢\u0006\u0004\b\u001d\u0010\u001eJ!\u0010 \u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u001a2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001cH\u0014¢\u0006\u0004\b \u0010!J)\u0010$\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u001a2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001c2\u0006\u0010#\u001a\u00020\"H\u0014¢\u0006\u0004\b$\u0010%J\u001f\u0010)\u001a\u00020\u000e2\u0006\u0010'\u001a\u00020&2\u0006\u0010(\u001a\u00020&H\u0014¢\u0006\u0004\b)\u0010*J\u001f\u0010-\u001a\u00020\u000e2\u0006\u0010+\u001a\u00020\"2\u0006\u0010,\u001a\u00020\u0011H\u0014¢\u0006\u0004\b-\u0010.J\u0017\u00100\u001a\u00020&2\b\u0010/\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b0\u00101J!\u00103\u001a\u00020\u000e2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u00102\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b3\u0010\u0010J!\u00105\u001a\u00020\u000e2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u00104\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b5\u0010\u0010R\u0018\u00107\u001a\u0004\u0018\u0001068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108¨\u0006<"}, d2 = {"Lcom/aliexpress/android/moduleaisku/ui/view/ahe/AISkuAHEDetailDescriptionTextWidgetNode;", "Lcom/ahe/android/hybridengine/widget/AHEWidgetNode;", "<init>", "()V", InitSecurityBridge.BLANK_STRING, "lineSpace", InitSecurityBridge.BLANK_STRING, "getLineSpacing", "(Ljava/lang/String;)F", "textSizeStr", "getTextSize", "Landroid/widget/TextView;", "textView", "paddingGroup", "Lkotlin/l;", "setTextPadding", "(Landroid/widget/TextView;Ljava/lang/String;)V", InitSecurityBridge.BLANK_STRING, "object", "build", "(Ljava/lang/Object;)Lcom/ahe/android/hybridengine/widget/AHEWidgetNode;", "widgetNode", InitSecurityBridge.BLANK_STRING, "deepClone", "onClone", "(Lcom/ahe/android/hybridengine/widget/AHEWidgetNode;Z)V", "Landroid/content/Context;", "context", "Landroid/view/View;", "onCreateView", "(Landroid/content/Context;)Landroid/view/View;", "weakView", "onRenderView", "(Landroid/content/Context;Landroid/view/View;)V", InitSecurityBridge.BLANK_STRING, "eventId", "onBindEvent", "(Landroid/content/Context;Landroid/view/View;J)V", InitSecurityBridge.BLANK_STRING, "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "(II)V", "key", "value", "onSetObjAttribute", "(JLjava/lang/Object;)V", "textColor", "getParsedColor", "(Ljava/lang/String;)I", "textStyle", "setNativeTextStyle", "fontFamily", "setFontFamily", "Lcom/alibaba/fastjson/JSONObject;", AHEWrapperView.DATA, "Lcom/alibaba/fastjson/JSONObject;", "Companion", "Builder", "a", "module-aisku_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class AISkuAHEDetailDescriptionTextWidgetNode extends AHEWidgetNode {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHEDETAILDESCRIPTIONTEXT_DATA = 33556442494L;
    public static final long AHE_WIDGET_DETAILDESCRIPTIONTEXT = -5638408658915298415L;

    @Nullable
    private JSONObject data;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/aliexpress/android/moduleaisku/ui/view/ahe/AISkuAHEDetailDescriptionTextWidgetNode$Builder;", "Lcom/ahe/android/hybridengine/widget/u;", "<init>", "()V", InitSecurityBridge.BLANK_STRING, "object", "Lcom/ahe/android/hybridengine/widget/AHEWidgetNode;", "build", "(Ljava/lang/Object;)Lcom/ahe/android/hybridengine/widget/AHEWidgetNode;", "module-aisku_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Builder implements u {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public AHEWidgetNode build(@Nullable Object object) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1165628468") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("1165628468", new Object[]{this, object}) : new AISkuAHEDetailDescriptionTextWidgetNode();
        }
    }

    private final float getLineSpacing(String lineSpace) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "749451106")) {
            return ((Float) iSurgeon.surgeon$dispatch("749451106", new Object[]{this, lineSpace})).floatValue();
        }
        if (lineSpace != null) {
            try {
                if (lineSpace.length() != 0) {
                    return Float.parseFloat(lineSpace);
                }
            } catch (NumberFormatException unused) {
            }
        }
        return 1.0f;
    }

    private final float getTextSize(String textSizeStr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-124926113")) {
            return ((Float) iSurgeon.surgeon$dispatch("-124926113", new Object[]{this, textSizeStr})).floatValue();
        }
        if (textSizeStr != null) {
            try {
                if (textSizeStr.length() != 0) {
                    return Float.parseFloat(textSizeStr);
                }
            } catch (NumberFormatException unused) {
            }
        }
        return 16.0f;
    }

    private final void setTextPadding(TextView textView, String paddingGroup) {
        List listF0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-381760881")) {
            iSurgeon.surgeon$dispatch("-381760881", new Object[]{this, textView, paddingGroup});
            return;
        }
        if (paddingGroup != null && textView != null) {
            List listSplit = new Regex(" ").split(paddingGroup, 0);
            if (!listSplit.isEmpty()) {
                ListIterator listIterator = listSplit.listIterator(listSplit.size());
                while (true) {
                    if (!listIterator.hasPrevious()) {
                        listF0 = EmptyList.INSTANCE;
                        break;
                    } else if (((String) listIterator.previous()).length() != 0) {
                        listF0 = y.f0(listSplit, listIterator.nextIndex() + 1);
                        break;
                    }
                }
            } else {
                listF0 = EmptyList.INSTANCE;
                break;
            }
            String[] strArr = (String[]) listF0.toArray(new String[0]);
            if (strArr.length >= 4) {
                a aVar = a.a;
                Context context = textView.getContext();
                i.e(context, "textView.context");
                int iA = aVar.a(context, 12, strArr[0]);
                Context context2 = textView.getContext();
                i.e(context2, "textView.context");
                int iA2 = aVar.a(context2, 0, strArr[1]);
                Context context3 = textView.getContext();
                i.e(context3, "textView.context");
                int iA3 = aVar.a(context3, 12, strArr[2]);
                Context context4 = textView.getContext();
                i.e(context4, "textView.context");
                textView.setPadding(iA, iA2, iA3, aVar.a(context4, 0, strArr[3]));
                return;
            }
        }
        int iA4 = com.aliexpress.service.utils.a.a(getAHERuntimeContext().q(), 12.0f);
        if (textView != null) {
            textView.setPadding(iA4, 0, iA4, 0);
        }
    }

    @NotNull
    public AHEWidgetNode build(@Nullable Object object) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1348506467") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("-1348506467", new Object[]{this, object}) : new AISkuAHEDetailDescriptionTextWidgetNode();
    }

    public final int getParsedColor(@Nullable String textColor) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "719226658")) {
            return ((Integer) iSurgeon.surgeon$dispatch("719226658", new Object[]{this, textColor})).intValue();
        }
        if (textColor != null) {
            try {
                if (textColor.length() != 0) {
                    return Color.parseColor(textColor);
                }
            } catch (Exception unused) {
            }
        }
        return AHEAIRatingWidgetNode.DEFAULT_FILLED_COLOR;
    }

    public void onBindEvent(@NotNull Context context, @Nullable View weakView, long eventId) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1137616849")) {
            iSurgeon.surgeon$dispatch("-1137616849", new Object[]{this, context, weakView, Long.valueOf(eventId)});
        } else {
            i.f(context, "context");
            super.onBindEvent(context, weakView, eventId);
        }
    }

    public void onClone(@Nullable AHEWidgetNode widgetNode, boolean deepClone) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1737785577")) {
            iSurgeon.surgeon$dispatch("1737785577", new Object[]{this, widgetNode, Boolean.valueOf(deepClone)});
        } else if (widgetNode instanceof AISkuAHEDetailDescriptionTextWidgetNode) {
            super.onClone(widgetNode, deepClone);
            this.data = ((AISkuAHEDetailDescriptionTextWidgetNode) widgetNode).data;
        }
    }

    @NotNull
    public View onCreateView(@NotNull Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1838210391")) {
            return (View) iSurgeon.surgeon$dispatch("-1838210391", new Object[]{this, context});
        }
        i.f(context, "context");
        AppCompatTextView appCompatTextView = new AppCompatTextView(context);
        appCompatTextView.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        return appCompatTextView;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:33:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:49:0x0130  */
    /* JADX WARN: Code duplicated, block: B:91:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:93:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:94:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:96:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:98:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:99:0x01d6  */
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        float fFloatValue;
        float fFloatValue2;
        TextBlock.Style style;
        String str;
        int i;
        String str2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1969314902")) {
            iSurgeon.surgeon$dispatch("-1969314902", new Object[]{this, Integer.valueOf(widthMeasureSpec), Integer.valueOf(heightMeasureSpec)});
            return;
        }
        AppCompatTextView appCompatTextView = new AppCompatTextView(getAHERuntimeContext().q());
        Context contextQ = getAHERuntimeContext().q();
        JSONObject jSONObject = this.data;
        if (jSONObject != null) {
            String string = jSONObject.getString(AEDetailRichTextBannerItem.TYPE_TEXT);
            if (string == null || string.length() <= 0) {
                Object obj = jSONObject.get("textInfo");
                if (obj instanceof TextBlock) {
                    TextBlock textBlock = (TextBlock) obj;
                    appCompatTextView.setText(textBlock.content);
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
                    int iA = com.aliexpress.service.utils.a.a(contextQ, fFloatValue);
                    TextBlock.Style style3 = textBlock.style;
                    int iA2 = com.aliexpress.service.utils.a.a(contextQ, style3 != null ? style3.paddingTop : 12.0f);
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
                    int iA3 = com.aliexpress.service.utils.a.a(contextQ, fFloatValue2);
                    TextBlock.Style style5 = textBlock.style;
                    appCompatTextView.setPadding(iA, iA2, iA3, com.aliexpress.service.utils.a.a(contextQ, style5 != null ? style5.paddingBottom : 12.0f));
                    TextBlock.Style style6 = textBlock.style;
                    float f = style6 != null ? style6.fontSize : CommonSearchBar.STYLE_ALPHA_TRANSPARENT;
                    if (f > CommonSearchBar.STYLE_ALPHA_TRANSPARENT) {
                        appCompatTextView.setTextSize(f);
                    } else {
                        appCompatTextView.setTextSize(16.0f);
                    }
                    TextBlock.Style style7 = textBlock.style;
                    String str3 = style7 != null ? style7.fontWeight : null;
                    re0.a.a aVar = re0.a.e;
                    if (str3 != null) {
                        switch (str3) {
                            case "italic":
                                TextBlock.Style style8 = textBlock.style;
                                if (style8 != null) {
                                    str2 = style8.fontWeight;
                                } else {
                                    str2 = null;
                                }
                                setNativeTextStyle(appCompatTextView, str2);
                                break;
                            case "medium":
                                setFontFamily(appCompatTextView, aVar.c());
                                break;
                            case "italicExtraBold":
                                appCompatTextView.setTypeface(Typeface.create("sans-serif-black", 2));
                                break;
                            case "extrabold":
                                setFontFamily(appCompatTextView, aVar.a());
                                break;
                            case "bold":
                            case "italicRegular":
                                TextBlock.Style style9 = textBlock.style;
                                if (style9 != null) {
                                    str2 = style9.fontWeight;
                                } else {
                                    str2 = null;
                                }
                                setNativeTextStyle(appCompatTextView, str2);
                                break;
                            default:
                                style = textBlock.style;
                                if (style != null) {
                                    str = style.fontWeight;
                                } else {
                                    str = null;
                                }
                                setNativeTextStyle(appCompatTextView, str);
                                setFontFamily(appCompatTextView, aVar.d());
                                break;
                        }
                    } else {
                        style = textBlock.style;
                        if (style != null) {
                            str = style.fontWeight;
                        } else {
                            str = null;
                        }
                        setNativeTextStyle(appCompatTextView, str);
                        setFontFamily(appCompatTextView, aVar.d());
                    }
                    TextBlock.Style style10 = textBlock.style;
                    String str4 = style10 != null ? style10.align : null;
                    if (i.a(str4, "right")) {
                        i = 8388613;
                    } else {
                        i = i.a(str4, "center") ? 17 : 8388611;
                    }
                    appCompatTextView.setGravity(i);
                    TextBlock.Style style11 = textBlock.style;
                    appCompatTextView.setTextColor(getParsedColor(style11 != null ? style11.color : null));
                    TextBlock.Style style12 = textBlock.style;
                    String str5 = style12 != null ? style12.backgroundColor : null;
                    if (str5 == null) {
                        str5 = CommonSearchBar.FOREGROUND_LIGHT;
                    }
                    appCompatTextView.setBackgroundColor(getParsedColor(str5));
                    appCompatTextView.setVisibility(0);
                } else {
                    appCompatTextView.setVisibility(8);
                }
            } else {
                String string2 = jSONObject.getString("textColor");
                String string3 = jSONObject.getString("textSize");
                String string4 = jSONObject.getString("textStyle");
                String string5 = jSONObject.getString("padding");
                String string6 = jSONObject.getString("lineSpacing");
                String string7 = jSONObject.getString("lineThrough");
                boolean zEquals = string7 != null ? string7.equals("true") : false;
                String string8 = jSONObject.getString("fontFamily");
                appCompatTextView.setMovementMethod(LinkMovementMethod.getInstance());
                appCompatTextView.setText(v.a.b(string));
                appCompatTextView.setTextSize(getTextSize(string3));
                appCompatTextView.setTextColor(getParsedColor(string2));
                setNativeTextStyle(appCompatTextView, string4);
                setFontFamily(appCompatTextView, string8);
                setTextPadding(appCompatTextView, string5);
                appCompatTextView.setLineSpacing(CommonSearchBar.STYLE_ALPHA_TRANSPARENT, getLineSpacing(string6));
                appCompatTextView.setVisibility(0);
                if (zEquals) {
                    appCompatTextView.setPaintFlags(16);
                }
                appCompatTextView.setVisibility(0);
            }
        }
        appCompatTextView.measure(View.MeasureSpec.makeMeasureSpec(AHEWidgetNode.resolveSize(widthMeasureSpec, widthMeasureSpec), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(0, 0));
        setMeasuredDimension(appCompatTextView.getMeasuredWidth(), appCompatTextView.getMeasuredHeight());
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01d2 A[Catch: all -> 0x0028, TryCatch #0 {all -> 0x0028, blocks: (B:7:0x0020, B:9:0x0025, B:14:0x002e, B:16:0x0032, B:18:0x003c, B:20:0x0042, B:22:0x006e, B:24:0x0077, B:26:0x00b1, B:27:0x00b6, B:28:0x00bb, B:30:0x00c6, B:32:0x00d7, B:37:0x00e6, B:39:0x00ed, B:41:0x00fa, B:43:0x0100, B:45:0x010b, B:50:0x011a, B:52:0x0121, B:54:0x012c, B:55:0x012f, B:57:0x013d, B:61:0x0146, B:63:0x014d, B:65:0x0154, B:70:0x015c, B:71:0x0160, B:73:0x0165, B:94:0x01bc, B:96:0x01c3, B:98:0x01c7, B:104:0x01e0, B:106:0x01e7, B:108:0x01eb, B:115:0x0207, B:117:0x0211, B:119:0x0215, B:121:0x0222, B:124:0x0228, B:111:0x01f8, B:76:0x016f, B:79:0x0179, B:82:0x0183, B:83:0x018b, B:86:0x0195, B:87:0x01a0, B:90:0x01aa, B:91:0x01b2, B:99:0x01cb, B:101:0x01d2, B:103:0x01d6, B:62:0x014a, B:125:0x0233, B:127:0x0239), top: B:131:0x0020 }] */
    /* JADX WARN: Code duplicated, block: B:102:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:38:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:51:0x011f  */
    /* JADX WARN: Code duplicated, block: B:94:0x01bc A[Catch: all -> 0x0028, TryCatch #0 {all -> 0x0028, blocks: (B:7:0x0020, B:9:0x0025, B:14:0x002e, B:16:0x0032, B:18:0x003c, B:20:0x0042, B:22:0x006e, B:24:0x0077, B:26:0x00b1, B:27:0x00b6, B:28:0x00bb, B:30:0x00c6, B:32:0x00d7, B:37:0x00e6, B:39:0x00ed, B:41:0x00fa, B:43:0x0100, B:45:0x010b, B:50:0x011a, B:52:0x0121, B:54:0x012c, B:55:0x012f, B:57:0x013d, B:61:0x0146, B:63:0x014d, B:65:0x0154, B:70:0x015c, B:71:0x0160, B:73:0x0165, B:94:0x01bc, B:96:0x01c3, B:98:0x01c7, B:104:0x01e0, B:106:0x01e7, B:108:0x01eb, B:115:0x0207, B:117:0x0211, B:119:0x0215, B:121:0x0222, B:124:0x0228, B:111:0x01f8, B:76:0x016f, B:79:0x0179, B:82:0x0183, B:83:0x018b, B:86:0x0195, B:87:0x01a0, B:90:0x01aa, B:91:0x01b2, B:99:0x01cb, B:101:0x01d2, B:103:0x01d6, B:62:0x014a, B:125:0x0233, B:127:0x0239), top: B:131:0x0020 }] */
    /* JADX WARN: Code duplicated, block: B:96:0x01c3 A[Catch: all -> 0x0028, TryCatch #0 {all -> 0x0028, blocks: (B:7:0x0020, B:9:0x0025, B:14:0x002e, B:16:0x0032, B:18:0x003c, B:20:0x0042, B:22:0x006e, B:24:0x0077, B:26:0x00b1, B:27:0x00b6, B:28:0x00bb, B:30:0x00c6, B:32:0x00d7, B:37:0x00e6, B:39:0x00ed, B:41:0x00fa, B:43:0x0100, B:45:0x010b, B:50:0x011a, B:52:0x0121, B:54:0x012c, B:55:0x012f, B:57:0x013d, B:61:0x0146, B:63:0x014d, B:65:0x0154, B:70:0x015c, B:71:0x0160, B:73:0x0165, B:94:0x01bc, B:96:0x01c3, B:98:0x01c7, B:104:0x01e0, B:106:0x01e7, B:108:0x01eb, B:115:0x0207, B:117:0x0211, B:119:0x0215, B:121:0x0222, B:124:0x0228, B:111:0x01f8, B:76:0x016f, B:79:0x0179, B:82:0x0183, B:83:0x018b, B:86:0x0195, B:87:0x01a0, B:90:0x01aa, B:91:0x01b2, B:99:0x01cb, B:101:0x01d2, B:103:0x01d6, B:62:0x014a, B:125:0x0233, B:127:0x0239), top: B:131:0x0020 }] */
    /* JADX WARN: Code duplicated, block: B:97:0x01c6  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public void onRenderView(@NotNull Context context, @Nullable View weakView) {
        float fFloatValue;
        float fFloatValue2;
        TextBlock.Style style;
        String str;
        TextBlock.Style style2;
        String str2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "832747633")) {
            iSurgeon.surgeon$dispatch("832747633", new Object[]{this, context, weakView});
            return;
        }
        i.f(context, "context");
        try {
            AppCompatTextView appCompatTextView = null;
            AppCompatTextView appCompatTextView2 = weakView instanceof AppCompatTextView ? (AppCompatTextView) weakView : null;
            if (appCompatTextView2 != null) {
                JSONObject jSONObject = this.data;
                if (jSONObject != null) {
                    String string = jSONObject.getString(AEDetailRichTextBannerItem.TYPE_TEXT);
                    if (string == null || string.length() <= 0) {
                        Object obj = jSONObject.get("textInfo");
                        if (obj instanceof TextBlock) {
                            appCompatTextView2.setText(((TextBlock) obj).content);
                            TextBlock.Style style3 = ((TextBlock) obj).style;
                            if (style3 != null) {
                                float f = style3.paddingLeft;
                                Float fValueOf = Float.valueOf(f);
                                if (f <= CommonSearchBar.STYLE_ALPHA_TRANSPARENT) {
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
                            TextBlock.Style style4 = ((TextBlock) obj).style;
                            int iA2 = com.aliexpress.service.utils.a.a(context, style4 != null ? style4.paddingTop : 12.0f);
                            TextBlock.Style style5 = ((TextBlock) obj).style;
                            if (style5 != null) {
                                float f2 = style5.paddingRight;
                                Float fValueOf2 = Float.valueOf(f2);
                                if (f2 <= CommonSearchBar.STYLE_ALPHA_TRANSPARENT) {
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
                            int iA3 = com.aliexpress.service.utils.a.a(context, fFloatValue2);
                            TextBlock.Style style6 = ((TextBlock) obj).style;
                            appCompatTextView2.setPadding(iA, iA2, iA3, com.aliexpress.service.utils.a.a(context, style6 != null ? style6.paddingBottom : 12.0f));
                            TextBlock.Style style7 = ((TextBlock) obj).style;
                            float f3 = style7 != null ? style7.fontSize : CommonSearchBar.STYLE_ALPHA_TRANSPARENT;
                            if (f3 > CommonSearchBar.STYLE_ALPHA_TRANSPARENT) {
                                appCompatTextView2.setTextSize(f3);
                            } else {
                                appCompatTextView2.setTextSize(16.0f);
                            }
                            TextBlock.Style style8 = ((TextBlock) obj).style;
                            String str3 = style8 != null ? style8.fontWeight : null;
                            re0.a.a aVar = re0.a.e;
                            if (str3 != null) {
                                switch (str3.hashCode()) {
                                    case -1178781136:
                                        if (!str3.equals("italic")) {
                                            style = ((TextBlock) obj).style;
                                            if (style != null) {
                                                str = style.fontWeight;
                                            } else {
                                                str = null;
                                            }
                                            setNativeTextStyle(appCompatTextView2, str);
                                            setFontFamily(appCompatTextView2, aVar.d());
                                        } else {
                                            style2 = ((TextBlock) obj).style;
                                            if (style2 != null) {
                                                str2 = style2.fontWeight;
                                            } else {
                                                str2 = null;
                                            }
                                            setNativeTextStyle(appCompatTextView2, str2);
                                        }
                                        break;
                                    case -1078030475:
                                        if (!str3.equals("medium")) {
                                            style = ((TextBlock) obj).style;
                                            if (style != null) {
                                                str = style.fontWeight;
                                            } else {
                                                str = null;
                                            }
                                            setNativeTextStyle(appCompatTextView2, str);
                                            setFontFamily(appCompatTextView2, aVar.d());
                                        } else {
                                            setFontFamily(appCompatTextView2, aVar.c());
                                        }
                                        break;
                                    case -996534683:
                                        if (!str3.equals("italicExtraBold")) {
                                            style = ((TextBlock) obj).style;
                                            if (style != null) {
                                                str = style.fontWeight;
                                            } else {
                                                str = null;
                                            }
                                            setNativeTextStyle(appCompatTextView2, str);
                                            setFontFamily(appCompatTextView2, aVar.d());
                                        } else {
                                            appCompatTextView2.setTypeface(Typeface.create("sans-serif-black", 2));
                                        }
                                        break;
                                    case -252885355:
                                        if (!str3.equals("extrabold")) {
                                            style = ((TextBlock) obj).style;
                                            if (style != null) {
                                                str = style.fontWeight;
                                            } else {
                                                str = null;
                                            }
                                            setNativeTextStyle(appCompatTextView2, str);
                                            setFontFamily(appCompatTextView2, aVar.d());
                                        } else {
                                            setFontFamily(appCompatTextView2, aVar.a());
                                        }
                                        break;
                                    case 3029637:
                                        if (!str3.equals("bold")) {
                                            style = ((TextBlock) obj).style;
                                            if (style != null) {
                                                str = style.fontWeight;
                                            } else {
                                                str = null;
                                            }
                                            setNativeTextStyle(appCompatTextView2, str);
                                            setFontFamily(appCompatTextView2, aVar.d());
                                        } else {
                                            style2 = ((TextBlock) obj).style;
                                            if (style2 != null) {
                                                str2 = style2.fontWeight;
                                            } else {
                                                str2 = null;
                                            }
                                            setNativeTextStyle(appCompatTextView2, str2);
                                        }
                                        break;
                                    case 1778427724:
                                        if (!str3.equals("italicRegular")) {
                                            style = ((TextBlock) obj).style;
                                            if (style != null) {
                                                str = style.fontWeight;
                                            } else {
                                                str = null;
                                            }
                                            setNativeTextStyle(appCompatTextView2, str);
                                            setFontFamily(appCompatTextView2, aVar.d());
                                        } else {
                                            style2 = ((TextBlock) obj).style;
                                            if (style2 != null) {
                                                str2 = style2.fontWeight;
                                            } else {
                                                str2 = null;
                                            }
                                            setNativeTextStyle(appCompatTextView2, str2);
                                        }
                                        break;
                                    default:
                                        style = ((TextBlock) obj).style;
                                        if (style != null) {
                                            str = style.fontWeight;
                                        } else {
                                            str = null;
                                        }
                                        setNativeTextStyle(appCompatTextView2, str);
                                        setFontFamily(appCompatTextView2, aVar.d());
                                        break;
                                }
                            } else {
                                style = ((TextBlock) obj).style;
                                if (style != null) {
                                    str = style.fontWeight;
                                } else {
                                    str = null;
                                }
                                setNativeTextStyle(appCompatTextView2, str);
                                setFontFamily(appCompatTextView2, aVar.d());
                            }
                            TextBlock.Style style9 = ((TextBlock) obj).style;
                            String str4 = style9 != null ? style9.align : null;
                            appCompatTextView2.setGravity(i.a(str4, "right") ? 8388613 : i.a(str4, "center") ? 17 : 8388611);
                            TextBlock.Style style10 = ((TextBlock) obj).style;
                            appCompatTextView2.setTextColor(getParsedColor(style10 != null ? style10.color : null));
                            TextBlock.Style style11 = ((TextBlock) obj).style;
                            appCompatTextView = style11 != null ? style11.backgroundColor : null;
                            if (appCompatTextView == null) {
                                appCompatTextView = CommonSearchBar.FOREGROUND_LIGHT;
                            }
                            appCompatTextView2.setBackgroundColor(getParsedColor(appCompatTextView));
                            appCompatTextView2.setVisibility(0);
                        } else {
                            appCompatTextView2.setVisibility(8);
                        }
                    } else {
                        String string2 = jSONObject.getString("textColor");
                        String string3 = jSONObject.getString("textSize");
                        String string4 = jSONObject.getString("textStyle");
                        String string5 = jSONObject.getString("padding");
                        String string6 = jSONObject.getString("lineSpacing");
                        String string7 = jSONObject.getString("lineThrough");
                        boolean zEquals = string7 != null ? string7.equals("true") : false;
                        String string8 = jSONObject.getString("fontFamily");
                        appCompatTextView2.setMovementMethod(LinkMovementMethod.getInstance());
                        appCompatTextView2.setText(v.a.b(string));
                        appCompatTextView2.setTextSize(getTextSize(string3));
                        appCompatTextView2.setTextColor(getParsedColor(string2));
                        setNativeTextStyle(appCompatTextView2, string4);
                        setFontFamily(appCompatTextView2, string8);
                        setTextPadding(appCompatTextView2, string5);
                        appCompatTextView2.setLineSpacing(CommonSearchBar.STYLE_ALPHA_TRANSPARENT, getLineSpacing(string6));
                        appCompatTextView2.setVisibility(0);
                        if (zEquals) {
                            appCompatTextView2.setPaintFlags(16);
                        }
                        appCompatTextView2.setVisibility(0);
                    }
                }
                appCompatTextView = appCompatTextView2;
            }
            Result.constructor-impl(appCompatTextView);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }

    public void onSetObjAttribute(long key, @NotNull Object value) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1574262433")) {
            iSurgeon.surgeon$dispatch("-1574262433", new Object[]{this, Long.valueOf(key), value});
            return;
        }
        i.f(value, "value");
        if (key == 33556442494L && (value instanceof JSONObject)) {
            this.data = (JSONObject) value;
        }
    }

    public final void setFontFamily(@Nullable TextView textView, @Nullable String fontFamily) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "173194906")) {
            iSurgeon.surgeon$dispatch("173194906", new Object[]{this, textView, fontFamily});
            return;
        }
        re0.a.a aVar = re0.a.e;
        if (i.a(fontFamily, aVar.c())) {
            if (textView == null) {
                return;
            }
            textView.setTypeface(Typeface.create("sans-serif-medium", 0));
        } else {
            if (!i.a(fontFamily, aVar.a()) || textView == null) {
                return;
            }
            textView.setTypeface(Typeface.create("sans-serif-black", 0));
        }
    }

    public final void setNativeTextStyle(@Nullable TextView textView, @Nullable String textStyle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-981033512")) {
            iSurgeon.surgeon$dispatch("-981033512", new Object[]{this, textView, textStyle});
            return;
        }
        v7.a.a aVar = v7.a.c;
        BaseInitApplication baseInitApplication = com.aidc.immortal.a.a;
        i.e(baseInitApplication, "getContext()");
        aVar.getClass();
        Typeface typefaceB = v7.a.a.b(1, baseInitApplication);
        BaseInitApplication baseInitApplication2 = com.aidc.immortal.a.a;
        i.e(baseInitApplication2, "getContext()");
        Typeface typefaceB2 = v7.a.a.b(2, baseInitApplication2);
        BaseInitApplication baseInitApplication3 = com.aidc.immortal.a.a;
        i.e(baseInitApplication3, "getContext()");
        Typeface typefaceB3 = v7.a.a.b(0, baseInitApplication3);
        re0.a.a aVar2 = re0.a.e;
        if (i.a(textStyle, aVar2.e())) {
            if (textView == null) {
                return;
            }
            if (typefaceB == null) {
                typefaceB = Typeface.defaultFromStyle(1);
            }
            textView.setTypeface(typefaceB);
            return;
        }
        if (i.a(textStyle, aVar2.f()) ? true : i.a(textStyle, aVar2.b())) {
            if (textView == null) {
                return;
            }
            if (typefaceB2 == null) {
                typefaceB2 = Typeface.defaultFromStyle(2);
            }
            textView.setTypeface(typefaceB2);
            return;
        }
        if (textView == null) {
            return;
        }
        if (typefaceB3 == null) {
            typefaceB3 = Typeface.defaultFromStyle(0);
        }
        textView.setTypeface(typefaceB3);
    }
}
