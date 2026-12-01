package com.aliexpress.android.moduleaisku.ui.component.desc;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.text.method.LinkMovementMethod;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import com.aliexpress.android.galaxy.common.model.IGalaxyComponent;
import com.aliexpress.android.moduleaisku.ui.AISkuNativeViewHolder;
import com.aliexpress.android.moduleaisku.util.v;
import com.aliexpress.android.moduleaisku.util.w;
import com.aliexpress.component.ahe.pojo.AEDetailRichTextBannerItem;
import com.aliexpress.component.ahe.view.ai.AHEAIRatingWidgetNode;
import com.aliexpress.module.launcher.BaseInitApplication;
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

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aliexpress/android/moduleaisku/ui/component/desc/AISkuBaseTextViewHolder;", "Lcom/aliexpress/android/moduleaisku/ui/AISkuNativeViewHolder;", "Ljt/b;", "module-aisku_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public class AISkuBaseTextViewHolder extends AISkuNativeViewHolder<jt.b> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final TextView b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AISkuBaseTextViewHolder(@NotNull AppCompatTextView appCompatTextView, @NotNull w wVar) {
        super(appCompatTextView, wVar);
        i.f(wVar, "skuTracker");
        this.b = appCompatTextView;
    }

    public final int T(@Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2031116198")) {
            return ((Integer) iSurgeon.surgeon$dispatch("2031116198", new Object[]{this, str})).intValue();
        }
        if (str != null) {
            try {
                if (str.length() != 0) {
                    return Color.parseColor(str);
                }
            } catch (Exception unused) {
            }
        }
        return AHEAIRatingWidgetNode.DEFAULT_FILLED_COLOR;
    }

    @NotNull
    public final TextView U() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-402260431") ? (TextView) iSurgeon.surgeon$dispatch("-402260431", new Object[]{this}) : this.b;
    }

    public final void V(@Nullable TextView textView, @Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-10204386")) {
            iSurgeon.surgeon$dispatch("-10204386", new Object[]{this, textView, str});
            return;
        }
        re0.a.a aVar = re0.a.e;
        if (i.a(str, aVar.c())) {
            if (textView == null) {
                return;
            }
            textView.setTypeface(Typeface.create("sans-serif-medium", 0));
        } else {
            if (!i.a(str, aVar.a()) || textView == null) {
                return;
            }
            textView.setTypeface(Typeface.create("sans-serif-black", 0));
        }
    }

    public final void W(@Nullable TextView textView, @Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "449594324")) {
            iSurgeon.surgeon$dispatch("449594324", new Object[]{this, textView, str});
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
        if (i.a(str, aVar2.e())) {
            if (textView == null) {
                return;
            }
            if (typefaceB == null) {
                typefaceB = Typeface.defaultFromStyle(1);
            }
            textView.setTypeface(typefaceB);
            return;
        }
        if (i.a(str, aVar2.f()) ? true : i.a(str, aVar2.b())) {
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

    public final void X(TextView textView, String str) {
        List listF0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1772171637")) {
            iSurgeon.surgeon$dispatch("-1772171637", new Object[]{this, textView, str});
            return;
        }
        if (str != null && textView != null) {
            List listSplit = new Regex(" ").split(str, 0);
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
                pe0.a aVar = pe0.a.a;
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
        int iA4 = com.aliexpress.service.utils.a.a(((RecyclerView.ViewHolder) this).itemView.getContext(), 12.0f);
        if (textView != null) {
            textView.setPadding(iA4, 0, iA4, 0);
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
    @Override // com.aliexpress.android.moduleaisku.ui.AISkuNativeViewHolder, com.aliexpress.anc.core.container.vh.ANCHolder
    public void onBind(@Nullable jt.b bVar) {
        float fFloatValue;
        float fFloatValue2;
        String string;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2123404718")) {
            iSurgeon.surgeon$dispatch("-2123404718", new Object[]{this, bVar});
            return;
        }
        IGalaxyComponent iGalaxyComponent = null;
        iGalaxyComponent = null;
        if (bVar != null) {
            try {
                IGalaxyComponent data = bVar.getData();
                if (data != null) {
                    JSONObject fields = data.getFields();
                    String string2 = fields != null ? fields.getString(AEDetailRichTextBannerItem.TYPE_TEXT) : null;
                    TextView textView = this.b;
                    if (string2 == null || string2.length() <= 0) {
                        textView.setVisibility(8);
                    } else {
                        JSONObject fields2 = data.getFields();
                        String string3 = fields2 != null ? fields2.getString("textColor") : null;
                        JSONObject fields3 = data.getFields();
                        String string4 = fields3 != null ? fields3.getString("textSize") : null;
                        JSONObject fields4 = data.getFields();
                        String string5 = fields4 != null ? fields4.getString("textStyle") : null;
                        JSONObject fields5 = data.getFields();
                        String string6 = fields5 != null ? fields5.getString("padding") : null;
                        JSONObject fields6 = data.getFields();
                        String string7 = fields6 != null ? fields6.getString("lineSpacing") : null;
                        JSONObject fields7 = data.getFields();
                        boolean zEquals = (fields7 == null || (string = fields7.getString("lineThrough")) == null) ? false : string.equals("true");
                        JSONObject fields8 = data.getFields();
                        String string8 = fields8 != null ? fields8.getString("fontFamily") : null;
                        textView.setMovementMethod(LinkMovementMethod.getInstance());
                        textView.setText(v.a.b(string2));
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "-854958757")) {
                            fFloatValue = ((Float) iSurgeon2.surgeon$dispatch("-854958757", new Object[]{this, string4})).floatValue();
                        } else {
                            fFloatValue = 16.0f;
                            if (string4 != null) {
                                try {
                                    if (string4.length() != 0) {
                                        fFloatValue = Float.parseFloat(string4);
                                    }
                                } catch (NumberFormatException unused) {
                                }
                            }
                        }
                        textView.setTextSize(fFloatValue);
                        textView.setTextColor(T(string3));
                        W(textView, string5);
                        V(textView, string8);
                        X(textView, string6);
                        ISurgeon iSurgeon3 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon3, "2061340646")) {
                            fFloatValue2 = ((Float) iSurgeon3.surgeon$dispatch("2061340646", new Object[]{this, string7})).floatValue();
                        } else {
                            fFloatValue2 = 1.0f;
                            if (string7 != null) {
                                try {
                                    if (string7.length() != 0) {
                                        fFloatValue2 = Float.parseFloat(string7);
                                    }
                                } catch (NumberFormatException unused2) {
                                }
                            }
                        }
                        textView.setLineSpacing(CommonSearchBar.STYLE_ALPHA_TRANSPARENT, fFloatValue2);
                        textView.setVisibility(0);
                        if (zEquals) {
                            textView.setPaintFlags(16);
                        }
                        textView.setVisibility(0);
                    }
                    iGalaxyComponent = data;
                }
            } catch (Throwable th) {
                Result.constructor-impl(g.a(th));
                return;
            }
        }
        Result.constructor-impl(iGalaxyComponent);
    }
}
