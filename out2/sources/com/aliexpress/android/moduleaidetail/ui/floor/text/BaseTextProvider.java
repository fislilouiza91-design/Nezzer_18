package com.aliexpress.android.moduleaidetail.ui.floor.text;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.text.method.LinkMovementMethod;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.aliexpress.android.moduleaidetail.ui.base.AIDetailBaseHolder;
import com.aliexpress.android.moduleaidetail.ui.c0;
import com.aliexpress.component.ahe.pojo.AEDetailRichTextBannerItem;
import com.aliexpress.component.ahe.view.ai.AHEAIRatingWidgetNode;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import q50.c;
import st.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class BaseTextProvider extends a<c0> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aliexpress/android/moduleaidetail/ui/floor/text/BaseTextProvider$BaseTextHolder;", "Lcom/aliexpress/android/moduleaidetail/ui/base/AIDetailBaseHolder;", "Lcom/aliexpress/android/moduleaidetail/ui/c0;", "module-aidetail_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class BaseTextHolder extends AIDetailBaseHolder<c0> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @NotNull
        public final TextView e;

        public BaseTextHolder(@NotNull AppCompatTextView appCompatTextView) {
            super(appCompatTextView, null);
            this.e = appCompatTextView;
        }

        @Override // com.aliexpress.android.moduleaidetail.ui.base.AIDetailBaseHolder
        public final void V(dt.a aVar) {
            c0 c0Var = (c0) aVar;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1291396358")) {
                iSurgeon.surgeon$dispatch("-1291396358", new Object[]{this, c0Var});
                return;
            }
            if (c0Var == null) {
                return;
            }
            try {
                X(c0Var);
                Result.constructor-impl(l.a);
            } catch (Throwable th) {
                Result.constructor-impl(g.a(th));
            }
        }

        /* JADX WARN: Code duplicated, block: B:104:0x0284  */
        /* JADX WARN: Code duplicated, block: B:50:0x011e  */
        /* JADX WARN: Code duplicated, block: B:76:0x0198 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:77:0x019a  */
        /* JADX WARN: Code duplicated, block: B:79:0x01a2 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:80:0x01a4  */
        public final void X(c0 c0Var) {
            Float fValueOf;
            Object obj;
            float fFloatValue;
            Object obj2;
            Integer numValueOf;
            int iIntValue;
            Float fValueOf2;
            Object obj3;
            float fFloatValue2;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "352863358")) {
                iSurgeon.surgeon$dispatch("352863358", new Object[]{this, c0Var});
                return;
            }
            JSONObject fields = c0Var.getData().getFields();
            TextView textView = this.e;
            if (fields == null) {
                textView.setVisibility(8);
                return;
            }
            String string = fields.getString(AEDetailRichTextBannerItem.TYPE_TEXT);
            if (string == null || string.length() == 0) {
                textView.setVisibility(8);
                return;
            }
            String string2 = fields.getString("textColor");
            String string3 = fields.getString("textSize");
            String string4 = fields.getString("textStyle");
            String string5 = fields.getString("padding");
            String string6 = fields.getString("lineSpacing");
            boolean zA = i.a(fields.getString("lineThrough"), "true");
            String string7 = fields.getString("fontFamily");
            textView.setMovementMethod(LinkMovementMethod.getInstance());
            textView.setText(c.a.a(string));
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-2066602082")) {
                fFloatValue = ((Float) iSurgeon2.surgeon$dispatch("-2066602082", new Object[]{this, string3})).floatValue();
            } else {
                if (string3 != null) {
                    try {
                        fValueOf = Float.valueOf(Float.parseFloat(string3));
                    } catch (Throwable th) {
                        obj = Result.constructor-impl(g.a(th));
                    }
                } else {
                    fValueOf = null;
                }
                obj = Result.constructor-impl(fValueOf);
                if (Result.isFailure-impl(obj)) {
                    obj = null;
                }
                Float f = (Float) obj;
                fFloatValue = f != null ? f.floatValue() : 16.0f;
            }
            textView.setTextSize(fFloatValue);
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "1064020946")) {
                iIntValue = ((Integer) iSurgeon3.surgeon$dispatch("1064020946", new Object[]{this, string2})).intValue();
            } else if (string2 != null) {
                try {
                    int color = string2.length() == 0 ? AHEAIRatingWidgetNode.DEFAULT_FILLED_COLOR : Color.parseColor(string2);
                    obj2 = Result.constructor-impl(Integer.valueOf(color));
                } catch (Throwable th2) {
                    obj2 = Result.constructor-impl(g.a(th2));
                }
                numValueOf = Integer.valueOf(AHEAIRatingWidgetNode.DEFAULT_FILLED_COLOR);
                if (Result.isFailure-impl(obj2)) {
                    obj2 = numValueOf;
                }
                iIntValue = ((Number) obj2).intValue();
            } else {
                obj2 = Result.constructor-impl(Integer.valueOf(color));
                numValueOf = Integer.valueOf(AHEAIRatingWidgetNode.DEFAULT_FILLED_COLOR);
                if (Result.isFailure-impl(obj2)) {
                    obj2 = numValueOf;
                }
                iIntValue = ((Number) obj2).intValue();
            }
            textView.setTextColor(iIntValue);
            ISurgeon iSurgeon4 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon4, "1994624095")) {
                iSurgeon4.surgeon$dispatch("1994624095", new Object[]{this, textView, string4});
            } else {
                Context context = textView.getContext();
                v7.a.a aVar = v7.a.c;
                i.e(context, "context");
                aVar.getClass();
                Typeface typefaceB = v7.a.a.b(1, context);
                Typeface typefaceB2 = v7.a.a.b(2, context);
                Typeface typefaceB3 = v7.a.a.b(0, context);
                if (string4 == null) {
                    if (typefaceB3 == null) {
                        typefaceB3 = Typeface.defaultFromStyle(0);
                    }
                    textView.setTypeface(typefaceB3);
                } else {
                    int iHashCode = string4.hashCode();
                    if (iHashCode != -1178781136) {
                        if (iHashCode != 3029637) {
                            if (iHashCode == 1778427724 && string4.equals("italicRegular")) {
                                if (typefaceB2 == null) {
                                    typefaceB2 = Typeface.defaultFromStyle(2);
                                }
                                textView.setTypeface(typefaceB2);
                            }
                        } else if (string4.equals("bold")) {
                            if (typefaceB == null) {
                                typefaceB = Typeface.defaultFromStyle(1);
                            }
                            textView.setTypeface(typefaceB);
                        }
                        if (typefaceB3 == null) {
                            typefaceB3 = Typeface.defaultFromStyle(0);
                        }
                        textView.setTypeface(typefaceB3);
                    } else if (string4.equals("italic")) {
                        if (typefaceB2 == null) {
                            typefaceB2 = Typeface.defaultFromStyle(2);
                        }
                        textView.setTypeface(typefaceB2);
                    } else {
                        if (typefaceB3 == null) {
                            typefaceB3 = Typeface.defaultFromStyle(0);
                        }
                        textView.setTypeface(typefaceB3);
                    }
                }
            }
            ISurgeon iSurgeon5 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon5, "842764714")) {
                iSurgeon5.surgeon$dispatch("842764714", new Object[]{this, textView, string7});
            } else if (i.a(string7, "medium")) {
                textView.setTypeface(Typeface.create("sans-serif-medium", 0));
            } else if (i.a(string7, "extrabold")) {
                textView.setTypeface(Typeface.create("sans-serif-black", 0));
            }
            ISurgeon iSurgeon6 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon6, "-2009158228")) {
                iSurgeon6.surgeon$dispatch("-2009158228", new Object[]{this, textView, string5});
            } else if (string5 != null) {
                List listM = w.M(string5, new String[]{" "}, 0, 6);
                ArrayList arrayList = new ArrayList();
                for (Object obj4 : listM) {
                    if (((String) obj4).length() > 0) {
                        arrayList.add(obj4);
                    }
                }
                if (arrayList.size() >= 4) {
                    pe0.a aVar2 = pe0.a.a;
                    Context context2 = textView.getContext();
                    i.e(context2, "tv.context");
                    int iA = aVar2.a(context2, 12, (String) arrayList.get(0));
                    Context context3 = textView.getContext();
                    i.e(context3, "tv.context");
                    int iA2 = aVar2.a(context3, 0, (String) arrayList.get(1));
                    Context context4 = textView.getContext();
                    i.e(context4, "tv.context");
                    int iA3 = aVar2.a(context4, 12, (String) arrayList.get(2));
                    Context context5 = textView.getContext();
                    i.e(context5, "tv.context");
                    textView.setPadding(iA, iA2, iA3, aVar2.a(context5, 0, (String) arrayList.get(3)));
                } else {
                    int iA4 = com.aliexpress.service.utils.a.a(textView.getContext(), 12.0f);
                    textView.setPadding(iA4, 0, iA4, 0);
                }
            } else {
                int iA5 = com.aliexpress.service.utils.a.a(textView.getContext(), 12.0f);
                textView.setPadding(iA5, 0, iA5, 0);
            }
            ISurgeon iSurgeon7 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon7, "900201155")) {
                fFloatValue2 = ((Float) iSurgeon7.surgeon$dispatch("900201155", new Object[]{this, string6})).floatValue();
            } else {
                if (string6 != null) {
                    try {
                        fValueOf2 = Float.valueOf(Float.parseFloat(string6));
                    } catch (Throwable th3) {
                        obj3 = Result.constructor-impl(g.a(th3));
                    }
                } else {
                    fValueOf2 = null;
                }
                obj3 = Result.constructor-impl(fValueOf2);
                Float f2 = (Float) (Result.isFailure-impl(obj3) ? null : obj3);
                fFloatValue2 = f2 != null ? f2.floatValue() : 1.0f;
            }
            textView.setLineSpacing(CommonSearchBar.STYLE_ALPHA_TRANSPARENT, fFloatValue2);
            if (zA) {
                textView.setPaintFlags(textView.getPaintFlags() | 16);
            }
            textView.setVisibility(0);
        }
    }

    @Override // st.a
    public final ANCHolder create(ViewGroup viewGroup) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1687426953")) {
            return (BaseTextHolder) iSurgeon.surgeon$dispatch("1687426953", new Object[]{this, viewGroup});
        }
        i.f(viewGroup, "parent");
        AppCompatTextView appCompatTextView = new AppCompatTextView(viewGroup.getContext());
        appCompatTextView.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        return new BaseTextHolder(appCompatTextView);
    }
}
