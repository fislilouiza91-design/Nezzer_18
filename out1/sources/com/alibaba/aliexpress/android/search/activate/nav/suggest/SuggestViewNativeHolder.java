package com.alibaba.aliexpress.android.search.activate.nav.suggest;

import a9.a;
import android.graphics.Color;
import android.os.Build;
import android.text.Html;
import android.text.Layout;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.ActivityChooserView;
import com.alibaba.aliexpress.android.search.activate.bean.NativeSuggestCellTypeBean;
import com.alibaba.aliexpress.android.search.util.event.SearchEventType;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.aliexpresshd.home.splash.pojo.SplashScreen;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.adapter.multitype.BaseViewHolder;
import d8.f;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kotlin.l;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import rb.d;
import wa0.c;
import xa.j;
import z7.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002J\u0019\u0010\u0006\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/alibaba/aliexpress/android/search/activate/nav/suggest/SuggestViewNativeHolder;", "Lcom/aliexpress/anc/adapter/multitype/BaseViewHolder;", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lkotlin/l;", SearchEventType.BUS_CARD_ON_CLICK, "(Landroid/view/View;)V", "module-search-activate_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSuggestViewNativeHolder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SuggestViewNativeHolder.kt\ncom/alibaba/aliexpress/android/search/activate/nav/suggest/SuggestViewNativeHolder\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,306:1\n1855#2,2:307\n*S KotlinDebug\n*F\n+ 1 SuggestViewNativeHolder.kt\ncom/alibaba/aliexpress/android/search/activate/nav/suggest/SuggestViewNativeHolder\n*L\n77#1:307,2\n*E\n"})
public class SuggestViewNativeHolder extends BaseViewHolder implements View.OnClickListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final a f6694a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final RemoteImageView f6695b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final TextView f6696c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final LinearLayout f6697d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public NativeSuggestCellTypeBean f6698e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f6699f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final ArrayList f6700g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    public final String f6701h;

    public SuggestViewNativeHolder(@NotNull View view, @Nullable a aVar) {
        super(view);
        this.f6694a = aVar;
        View viewFindViewById = view.findViewById(2131364263);
        i.d(viewFindViewById, "null cannot be cast to non-null type com.alibaba.aliexpress.painter.widget.RemoteImageView");
        this.f6695b = (RemoteImageView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(2131367211);
        i.d(viewFindViewById2, "null cannot be cast to non-null type android.widget.TextView");
        this.f6696c = (TextView) viewFindViewById2;
        View viewFindViewById3 = view.findViewById(2131366697);
        i.d(viewFindViewById3, "null cannot be cast to non-null type android.widget.LinearLayout");
        this.f6697d = (LinearLayout) viewFindViewById3;
        this.f6700g = new ArrayList();
        this.f6701h = CodeInputView.EMPTY_TEXT;
    }

    public final void S(@Nullable NativeSuggestCellTypeBean nativeSuggestCellTypeBean) {
        JSONObject utLogMap;
        CharSequence charSequenceX;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "325468479")) {
            iSurgeon.surgeon$dispatch("325468479", new Object[]{this, nativeSuggestCellTypeBean});
            return;
        }
        if (nativeSuggestCellTypeBean != null) {
            String iconUrl = nativeSuggestCellTypeBean.getIconUrl();
            String displayKeyWord = nativeSuggestCellTypeBean.getDisplayKeyWord();
            String inputQuery = nativeSuggestCellTypeBean.getInputQuery();
            if (iconUrl == null || displayKeyWord == null || inputQuery == null) {
                return;
            }
            this.f6695b.load(iconUrl);
            this.itemView.setOnClickListener(this);
            T(nativeSuggestCellTypeBean);
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1432610297")) {
                iSurgeon2.surgeon$dispatch("-1432610297", new Object[]{this});
            } else if (this.f6698e != null) {
                try {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("spm-cnt", "a1z65.search.searchguidequery." + this.f6699f);
                    NativeSuggestCellTypeBean nativeSuggestCellTypeBean2 = this.f6698e;
                    String jSONString = (nativeSuggestCellTypeBean2 == null || (utLogMap = nativeSuggestCellTypeBean2.getUtLogMap()) == null) ? null : utLogMap.toJSONString();
                    if (jSONString == null) {
                        jSONString = CodeInputView.EMPTY_TEXT;
                    }
                    linkedHashMap.put("utLogMap", jSONString);
                    NativeSuggestCellTypeBean nativeSuggestCellTypeBean3 = this.f6698e;
                    linkedHashMap.put("queryType", nativeSuggestCellTypeBean3 != null ? i.a(nativeSuggestCellTypeBean3.getAiQuery(), Boolean.TRUE) : false ? SplashScreen.track.spmD : "1");
                    String str = this.f6701h;
                    if (str == null) {
                        str = "Page_Search";
                    }
                    ke.i.f(str, "AutoSuggestQueryShow", linkedHashMap);
                    Result.constructor-impl(l.a);
                } catch (Throwable th2) {
                    Result.constructor-impl(g.a(th2));
                }
            }
            boolean zEquals = displayKeyWord.equals(inputQuery);
            TextView textView = this.f6696c;
            if (zEquals) {
                textView.setText(displayKeyWord);
                W(nativeSuggestCellTypeBean, displayKeyWord);
                return;
            }
            if (!w.u(displayKeyWord, inputQuery, false)) {
                if (i.a(nativeSuggestCellTypeBean.getAiQuery(), Boolean.TRUE)) {
                    Spanned spannedFromHtml = Html.fromHtml("<font color=\"#3b62ff\"><b>" + displayKeyWord + "</b></font>");
                    i.e(spannedFromHtml, "fromHtml(\"<font color=\\\"…b>${content}</b></font>\")");
                    charSequenceX = w.X(spannedFromHtml);
                } else {
                    Spanned spannedFromHtml2 = Html.fromHtml("<font><b>" + displayKeyWord + "</b></font>");
                    i.e(spannedFromHtml2, "fromHtml(\"<font><b>${content}</b></font>\")");
                    charSequenceX = w.X(spannedFromHtml2);
                }
                textView.setText(charSequenceX);
                W(nativeSuggestCellTypeBean, charSequenceX);
                return;
            }
            List<String> listM = w.M(displayKeyWord, new String[]{inputQuery}, 0, 6);
            if (listM.isEmpty()) {
                textView.setText(displayKeyWord);
                W(nativeSuggestCellTypeBean, displayKeyWord);
                return;
            }
            StringBuilder sb2 = new StringBuilder();
            for (String str2 : listM) {
                if (!TextUtils.isEmpty(str2)) {
                    sb2.append(inputQuery);
                    if (i.a(nativeSuggestCellTypeBean.getAiQuery(), Boolean.TRUE)) {
                        ah0.a.a("<font color=\"#3b62ff\"><b>", str2, "</b></font>", sb2);
                    } else {
                        ah0.a.a("<font><b>", str2, "</b></font>", sb2);
                    }
                }
            }
            Spanned spannedFromHtml3 = Html.fromHtml(sb2.toString());
            i.e(spannedFromHtml3, "fromHtml(builder.toString())");
            CharSequence charSequenceX2 = w.X(spannedFromHtml3);
            textView.setText(charSequenceX2);
            W(nativeSuggestCellTypeBean, charSequenceX2);
        }
    }

    public void T(@NotNull NativeSuggestCellTypeBean nativeSuggestCellTypeBean) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1975998891")) {
            iSurgeon.surgeon$dispatch("1975998891", new Object[]{this, nativeSuggestCellTypeBean});
        } else {
            i.f(nativeSuggestCellTypeBean, "bean");
        }
    }

    @Nullable
    public final NativeSuggestCellTypeBean U() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1015939946") ? (NativeSuggestCellTypeBean) iSurgeon.surgeon$dispatch("1015939946", new Object[]{this}) : this.f6698e;
    }

    public final void V(@Nullable NativeSuggestCellTypeBean nativeSuggestCellTypeBean) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-235965658")) {
            iSurgeon.surgeon$dispatch("-235965658", new Object[]{this, nativeSuggestCellTypeBean});
        } else {
            this.f6698e = nativeSuggestCellTypeBean;
        }
    }

    public final void W(@Nullable NativeSuggestCellTypeBean nativeSuggestCellTypeBean, @NotNull CharSequence charSequence) {
        JSONArray tags;
        JSONArray jSONArray;
        int i10;
        int i11;
        float f10;
        boolean z10;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-777135381")) {
            iSurgeon.surgeon$dispatch("-777135381", new Object[]{this, nativeSuggestCellTypeBean, charSequence});
            return;
        }
        i.f(charSequence, "showContent");
        LinearLayout linearLayout = this.f6697d;
        linearLayout.removeAllViews();
        ArrayList arrayList = this.f6700g;
        arrayList.clear();
        if (nativeSuggestCellTypeBean == null || (tags = nativeSuggestCellTypeBean.getTags()) == null || tags.isEmpty()) {
            return;
        }
        float fMeasureText = this.f6696c.getPaint().measureText(charSequence, 0, charSequence.length());
        int iA = com.aliexpress.service.utils.a.a(this.itemView.getContext(), 16.0f);
        int iA2 = com.aliexpress.service.utils.a.a(this.itemView.getContext(), 8.0f);
        int iD = c.d();
        ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
        i.d(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
        layoutParams2.removeRule(16);
        layoutParams2.addRule(21);
        linearLayout.setLayoutParams(layoutParams2);
        float f11 = iD;
        if ((iA * 3) + fMeasureText >= f11) {
            return;
        }
        float f12 = (iA * 2) + fMeasureText;
        float f13 = iA2;
        float f14 = ((f11 - (f12 + f13)) - (iA2 * 2)) - f13;
        int iA3 = com.aliexpress.service.utils.a.a(this.itemView.getContext(), 4.0f);
        int size = tags.size();
        int i12 = 0;
        boolean z11 = false;
        int i13 = 0;
        while (true) {
            if (i12 >= size) {
                jSONArray = tags;
                break;
            }
            JSONObject jSONObject = tags.getJSONObject(i12);
            if (jSONObject == null) {
                i10 = size;
                i11 = i12;
                jSONArray = tags;
                f10 = f14;
                z10 = z11;
            } else {
                String string = jSONObject.getString("business_tag_type");
                if (string == null) {
                    i10 = size;
                    i11 = i12;
                    jSONArray = tags;
                } else {
                    i10 = size;
                    if ("ICON".equals(string) || "AI_ICON".equals(string)) {
                        i11 = i12;
                        jSONArray = tags;
                        f10 = f14;
                        z10 = z11;
                        int intValue = jSONObject.getIntValue("business_tag_width");
                        int intValue2 = jSONObject.getIntValue("business_tag_height");
                        String string2 = jSONObject.getString("business_tag_url");
                        if (intValue2 > 0 && intValue > 0) {
                            int iA4 = com.aliexpress.service.utils.a.a(this.itemView.getContext(), 16.0f) * (intValue / intValue2);
                            LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(iA4, iA);
                            RemoteImageView remoteImageView = new RemoteImageView(this.itemView.getContext());
                            remoteImageView.setLayoutParams(layoutParams3);
                            if (!z10) {
                                i13 += iA4;
                                if (i13 > f10) {
                                    break;
                                }
                                layoutParams3.setMarginStart(iA2);
                                arrayList.add(remoteImageView);
                                remoteImageView.load(string2);
                            } else {
                                if (i13 + iA4 + iA3 > f10) {
                                    break;
                                }
                                layoutParams3.setMarginStart(iA3);
                                i13 = iA4 + iA3 + i13;
                                arrayList.add(remoteImageView);
                                remoteImageView.load(string2);
                            }
                            z11 = true;
                        }
                    } else {
                        i11 = i12;
                        jSONArray = tags;
                        if ("TEXT".equals(string)) {
                            String string3 = jSONObject.getString("business_tag_text");
                            if (!TextUtils.isEmpty(string3)) {
                                LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, com.aliexpress.service.utils.a.a(this.itemView.getContext(), 32.0f));
                                TextView textView = new TextView(this.itemView.getContext());
                                textView.setLayoutParams(layoutParams4);
                                String string4 = jSONObject.getString("business_tag_text_color");
                                textView.setTextColor(Color.parseColor(TextUtils.isEmpty(string4) ? "#757575" : string4));
                                textView.setGravity(16);
                                textView.setTextSize(12.0f);
                                textView.setText(string3);
                                TextPaint paint = textView.getPaint();
                                if (paint != null) {
                                    float fMeasureText2 = paint.measureText(string3);
                                    if (z11) {
                                        if (i13 + fMeasureText2 + iA3 > f14) {
                                            break;
                                        }
                                        layoutParams4.setMarginStart(iA3);
                                        i13 = ((int) fMeasureText2) + iA3 + i13;
                                        arrayList.add(textView);
                                        f10 = f14;
                                    } else {
                                        if (i13 + fMeasureText2 > f14) {
                                            break;
                                        }
                                        layoutParams4.setMarginStart(iA2);
                                        i13 += (int) fMeasureText2;
                                        arrayList.add(textView);
                                        f10 = f14;
                                    }
                                    z11 = true;
                                }
                            }
                        } else if ("HTML".equals(string)) {
                            String strA = j.a(jSONObject.getString("business_tag_text"));
                            if (strA == null) {
                                strA = jSONObject.getString("business_tag_text");
                            }
                            if (!TextUtils.isEmpty(strA)) {
                                int intValue3 = jSONObject.getIntValue("business_tag_width");
                                int intValue4 = jSONObject.getIntValue("business_tag_height");
                                if (intValue4 > 0 && intValue3 > 0) {
                                    LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-2, -2);
                                    TextView textView2 = new TextView(this.itemView.getContext());
                                    textView2.setLayoutParams(layoutParams5);
                                    int iA5 = com.aliexpress.service.utils.a.a(this.itemView.getContext(), 16.0f) * (intValue3 / intValue4);
                                    String string5 = jSONObject.getString("business_tag_text_color");
                                    textView2.setTextColor(Color.parseColor(TextUtils.isEmpty(string5) ? "#757575" : string5));
                                    textView2.setGravity(16);
                                    textView2.setTextSize(12.0f);
                                    Spanned spannedFromHtml = Html.fromHtml(strA, new f(textView2, iA5, iA), null);
                                    StaticLayout staticLayoutBuild = Build.VERSION.SDK_INT >= 23 ? StaticLayout.Builder.obtain(spannedFromHtml, 0, spannedFromHtml.length(), textView2.getPaint(), ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED).build() : new StaticLayout(spannedFromHtml, textView2.getPaint(), ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                                    int lineCount = staticLayoutBuild.getLineCount();
                                    float fMax = 0.0f;
                                    int i14 = 0;
                                    while (i14 < lineCount) {
                                        fMax = (float) Math.max(fMax, staticLayoutBuild.getLineWidth(i14));
                                        i14++;
                                        f14 = f14;
                                        z11 = z11;
                                        staticLayoutBuild = staticLayoutBuild;
                                    }
                                    f10 = f14;
                                    boolean z12 = z11;
                                    i.e(spannedFromHtml, "spanned");
                                    textView2.setText(w.X(spannedFromHtml));
                                    if (z12) {
                                        if (i13 + fMax + iA3 > f10) {
                                            break;
                                        }
                                        layoutParams5.setMarginStart(iA3);
                                        i13 = ((int) fMax) + iA3 + i13;
                                        arrayList.add(textView2);
                                    } else {
                                        if (i13 + fMax > f10) {
                                            break;
                                        }
                                        layoutParams5.setMarginStart(iA2);
                                        i13 += (int) fMax;
                                        arrayList.add(textView2);
                                    }
                                    z11 = true;
                                }
                            }
                        }
                    }
                    i12 = i11 + 1;
                    size = i10;
                    f14 = f10;
                    tags = jSONArray;
                }
                f10 = f14;
                z10 = z11;
            }
            z11 = z10;
            i12 = i11 + 1;
            size = i10;
            f14 = f10;
            tags = jSONArray;
        }
        if (jSONArray.size() >= arrayList.size()) {
            int size2 = arrayList.size();
            for (int i15 = 0; i15 < size2; i15++) {
                linearLayout.addView((View) arrayList.get(i15));
            }
        }
    }

    public void bind(@Nullable dt.a aVar, int i10, @Nullable List<? extends Object> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-862828011")) {
            iSurgeon.surgeon$dispatch("-862828011", new Object[]{this, aVar, Integer.valueOf(i10), list});
            return;
        }
        this.f6699f = i10;
        if (aVar instanceof y7.a) {
            NativeSuggestCellTypeBean nativeSuggestCellTypeBeanN0 = ((y7.a) aVar).N0();
            this.f6698e = nativeSuggestCellTypeBeanN0;
            S(nativeSuggestCellTypeBeanN0);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@Nullable View v10) {
        NativeSuggestCellTypeBean nativeSuggestCellTypeBean;
        a aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1136618929")) {
            iSurgeon.surgeon$dispatch("-1136618929", new Object[]{this, v10});
        } else {
            if (v10 != this.itemView || (nativeSuggestCellTypeBean = this.f6698e) == null || (aVar = this.f6694a) == null) {
                return;
            }
            aVar.c(new d(SearchEventType.ACT_SUGGEST_QUERY_CLICK_V2, new b(nativeSuggestCellTypeBean, this.f6699f), null, new Object[0], 4));
        }
    }
}
