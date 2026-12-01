package com.aliexpress.android.placeorder.ui.floors.semitotal;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import com.aliexpress.android.placeorder.types.half.SemiTotalFloorData;
import com.aliexpress.android.placeorder.types.ordertotal.ContentData;
import com.aliexpress.android.placeorder.types.ordertotal.PriceItem;
import com.aliexpress.android.placeorder.types.ordertotal.TitleData;
import com.aliexpress.android.placeorder.usecase.floors.SemiTotalArrowMode;
import com.aliexpress.android.placeorder.usecase.floors.o;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.service.nav.Nav;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.collections.r;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/aliexpress/android/placeorder/ui/floors/semitotal/SemiOrderTotalHolder;", "Lcom/aliexpress/anc/core/container/vh/ANCHolder;", "Lcom/aliexpress/android/placeorder/ui/floors/semitotal/h;", "harness-placeorder_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class SemiOrderTotalHolder extends ANCHolder<h> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final LinkedHashSet a;

    @NotNull
    public final LinearLayout b;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[SemiTotalArrowMode.values().length];
            iArr[SemiTotalArrowMode.SHOW.ordinal()] = 1;
            iArr[SemiTotalArrowMode.HIDDEN_KEEP_SPACE.ordinal()] = 2;
            iArr[SemiTotalArrowMode.NONE.ordinal()] = 3;
            a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SemiOrderTotalHolder(@NotNull View view, @NotNull LinkedHashSet linkedHashSet) {
        super(view);
        kotlin.jvm.internal.i.f(linkedHashSet, "exposedKeys");
        this.a = linkedHashSet;
        View viewFindViewById = view.findViewById(2131365461);
        kotlin.jvm.internal.i.e(viewFindViewById, "itemView.findViewById(R.…emi_total_rows_container)");
        this.b = (LinearLayout) viewFindViewById;
    }

    public static void S(h hVar, SemiOrderTotalHolder semiOrderTotalHolder, View view, o oVar, View view2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-709739935")) {
            iSurgeon.surgeon$dispatch("-709739935", new Object[]{hVar, semiOrderTotalHolder, view, oVar, view2});
            return;
        }
        kotlin.jvm.internal.i.f(hVar, "$viewModel");
        kotlin.jvm.internal.i.f(semiOrderTotalHolder, "this$0");
        ke.i.H("PlaceOrder", "AllTotalContentClick", "PlaceOrder", hVar.b1());
        try {
            Nav navD = Nav.d(view.getContext());
            Bundle bundle = new Bundle();
            String strA = oVar.a();
            if (strA == null) {
                strA = InitSecurityBridge.BLANK_STRING;
            }
            bundle.putString("floatFragDataKey", strA);
            Result.constructor-impl(Boolean.valueOf(navD.C(bundle).z(oVar.b())));
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    public final RemoteImageView T(Context context, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2047368255")) {
            return (RemoteImageView) iSurgeon.surgeon$dispatch("-2047368255", new Object[]{this, context, str});
        }
        RemoteImageView remoteImageView = new RemoteImageView(context);
        remoteImageView.setLayoutParams(new LinearLayout.LayoutParams(e.c(16, context), e.c(16, context)));
        remoteImageView.load(str);
        return remoteImageView;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r25v1, types: [java.lang.Throwable] */
    @Override // com.aliexpress.anc.core.container.vh.ANCHolder
    public final void onBind(dt.a aVar) throws NoWhenBranchMatchedException {
        String str;
        int iC;
        Iterator it;
        TextView textView;
        LinearLayout linearLayout;
        SpannableStringBuilder spannableStringBuilder;
        Object obj;
        TextView textView2;
        LinearLayout linearLayout2;
        int i = 4;
        int i2 = 3;
        int i3 = 0;
        char c = 2;
        char c2 = 1;
        final h hVar = (h) aVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "360114278")) {
            iSurgeon.surgeon$dispatch("360114278", new Object[]{this, hVar});
            return;
        }
        LinearLayout linearLayout3 = this.b;
        linearLayout3.removeAllViews();
        if (hVar == null) {
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        String str2 = null;
        if (InstrumentAPI.support(iSurgeon2, "1176271895")) {
            iSurgeon2.surgeon$dispatch("1176271895", new Object[]{this, hVar});
        } else {
            String strE1 = hVar.e1();
            if (strE1 != null && this.a.add(SemiTotalFloorData.COMP_NAME)) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.putAll(hVar.d1());
                ke.i.e("PlaceOrder", strE1, (String) null, linkedHashMap);
            }
        }
        String strF = i.f(hVar);
        i.a(hVar, strF);
        i.c(hVar, strF);
        List<PriceItem> listI1 = hVar.i1();
        if (listI1.isEmpty()) {
            return;
        }
        Iterator it2 = listI1.iterator();
        int i4 = 0;
        while (it2.hasNext()) {
            Object next = it2.next();
            int i5 = i4 + 1;
            if (i4 < 0) {
                ?? r25 = str2;
                r.l();
                throw r25;
            }
            PriceItem priceItem = (PriceItem) next;
            boolean z = i4 == 0;
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-1121441832")) {
                Boolean boolValueOf = Boolean.valueOf(z);
                Object[] objArr = new Object[i];
                objArr[i3] = this;
                objArr[c2] = hVar;
                objArr[c] = priceItem;
                objArr[i2] = boolValueOf;
                linearLayout = (LinearLayout) iSurgeon3.surgeon$dispatch("-1121441832", objArr);
                it = it2;
                str = str2;
            } else {
                Context context = ((RecyclerView.ViewHolder) this).itemView.getContext();
                LinearLayout linearLayout4 = new LinearLayout(context);
                linearLayout4.setOrientation(i3);
                linearLayout4.setGravity(16);
                str = str2;
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
                if (z) {
                    iC = 0;
                } else {
                    kotlin.jvm.internal.i.e(context, "context");
                    iC = e.c(i, context);
                }
                layoutParams.topMargin = iC;
                linearLayout4.setLayoutParams(layoutParams);
                TitleData titleData = priceItem.title;
                String str3 = InitSecurityBridge.BLANK_STRING;
                if (titleData != null) {
                    ISurgeon iSurgeon4 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon4, "6109123")) {
                        Object[] objArr2 = new Object[i2];
                        objArr2[i3] = this;
                        objArr2[1] = hVar;
                        objArr2[2] = priceItem;
                        linearLayout2 = (LinearLayout) iSurgeon4.surgeon$dispatch("6109123", objArr2);
                    } else {
                        Context context2 = ((RecyclerView.ViewHolder) this).itemView.getContext();
                        final LinearLayout linearLayout5 = new LinearLayout(context2);
                        linearLayout5.setId(2131365460);
                        linearLayout5.setOrientation(i3);
                        linearLayout5.setGravity(16);
                        TextView textView3 = new TextView(context2);
                        TitleData titleData2 = priceItem.title;
                        String str4 = titleData2 != null ? titleData2.title : str;
                        if (str4 == null) {
                            str4 = InitSecurityBridge.BLANK_STRING;
                        }
                        textView3.setText(str4);
                        textView3.setMaxLines(1);
                        textView3.setEllipsize(TextUtils.TruncateAt.END);
                        e.b(textView3, hVar.q1(priceItem));
                        TitleData titleData3 = priceItem.title;
                        String str5 = titleData3 != null ? titleData3.icon : str;
                        if (str5 == null || w.E(str5)) {
                            linearLayout5.addView(textView3);
                        } else if (i.d(hVar, priceItem)) {
                            kotlin.jvm.internal.i.e(context2, "context");
                            linearLayout5.addView(T(context2, str5));
                            linearLayout5.addView(textView3, e.a(context2));
                        } else {
                            linearLayout5.addView(textView3);
                            kotlin.jvm.internal.i.e(context2, "context");
                            linearLayout5.addView((View) T(context2, str5), (ViewGroup.LayoutParams) e.a(context2));
                        }
                        final o oVarV1 = hVar.v1(priceItem);
                        if (oVarV1 != null) {
                            ISurgeon iSurgeon5 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon5, "-1266600560")) {
                                Object[] objArr3 = new Object[4];
                                objArr3[i3] = this;
                                objArr3[1] = linearLayout5;
                                objArr3[2] = hVar;
                                objArr3[3] = oVarV1;
                                iSurgeon5.surgeon$dispatch("-1266600560", objArr3);
                            } else {
                                linearLayout5.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.android.placeorder.ui.floors.semitotal.f
                                    @Override // android.view.View.OnClickListener
                                    public final void onClick(View view) {
                                        SemiOrderTotalHolder.S(hVar, this, linearLayout5, oVarV1, view);
                                    }
                                });
                            }
                        }
                        linearLayout2 = linearLayout5;
                    }
                    linearLayout4.addView(linearLayout2);
                }
                if (priceItem.content != null) {
                    LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(i3, -2);
                    layoutParams2.weight = 1.0f;
                    ISurgeon iSurgeon6 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon6, "454752531")) {
                        Object[] objArr4 = new Object[3];
                        objArr4[i3] = this;
                        objArr4[1] = hVar;
                        objArr4[2] = priceItem;
                        textView2 = (TextView) iSurgeon6.surgeon$dispatch("454752531", objArr4);
                        it = it2;
                    } else {
                        final TextView textView4 = new TextView(((RecyclerView.ViewHolder) this).itemView.getContext());
                        textView4.setId(2131365459);
                        textView4.setGravity(8388613);
                        ISurgeon iSurgeon7 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon7, "-165969471")) {
                            Object[] objArr5 = new Object[2];
                            objArr5[i3] = this;
                            objArr5[1] = priceItem;
                            spannableStringBuilder = (SpannableStringBuilder) iSurgeon7.surgeon$dispatch("-165969471", objArr5);
                            it = it2;
                        } else {
                            ContentData contentData = priceItem.content;
                            String str6 = contentData != null ? contentData.content : str;
                            if (str6 != null) {
                                str3 = str6;
                            }
                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(str3);
                            Long l = priceItem.coinNumber;
                            if (l == null) {
                                l = 0L;
                            }
                            long jLongValue = l.longValue();
                            if (jLongValue > 0) {
                                ISurgeon iSurgeon8 = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon8, "1691613340")) {
                                    it = it2;
                                    iSurgeon8.surgeon$dispatch("1691613340", new Object[]{this, spannableStringBuilder2, Long.valueOf(jLongValue)});
                                } else {
                                    it = it2;
                                    try {
                                        obj = Result.constructor-impl(((RecyclerView.ViewHolder) this).itemView.getContext().getResources().getDrawable(2131232545));
                                    } catch (Throwable th) {
                                        obj = Result.constructor-impl(kotlin.g.a(th));
                                    }
                                    if (Result.isFailure-impl(obj)) {
                                        obj = str;
                                    }
                                    Drawable drawable = (Drawable) obj;
                                    if (drawable != null) {
                                        drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
                                        spannableStringBuilder2.append((CharSequence) " ").append((CharSequence) "+ ");
                                        int length = spannableStringBuilder2.length();
                                        spannableStringBuilder2.append((CharSequence) "[icon]");
                                        int length2 = spannableStringBuilder2.length();
                                        spannableStringBuilder2.append((CharSequence) " ").append((CharSequence) String.valueOf(jLongValue));
                                        spannableStringBuilder2.setSpan(new c90.a(drawable, 1), length, length2, 33);
                                    }
                                }
                            } else {
                                it = it2;
                            }
                            spannableStringBuilder = spannableStringBuilder2;
                        }
                        textView4.setText(spannableStringBuilder);
                        e.b(textView4, hVar.p1(priceItem));
                        final o oVarC1 = hVar.c1(priceItem);
                        if (oVarC1 != null) {
                            ISurgeon iSurgeon9 = $surgeonFlag;
                            if (InstrumentAPI.support(iSurgeon9, "-1266600560")) {
                                iSurgeon9.surgeon$dispatch("-1266600560", new Object[]{this, textView4, hVar, oVarC1});
                            } else {
                                textView4.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.android.placeorder.ui.floors.semitotal.f
                                    @Override // android.view.View.OnClickListener
                                    public final void onClick(View view) {
                                        SemiOrderTotalHolder.S(hVar, this, textView4, oVarC1, view);
                                    }
                                });
                            }
                        }
                        textView2 = textView4;
                    }
                    linearLayout4.addView(textView2, layoutParams2);
                } else {
                    it = it2;
                }
                ISurgeon iSurgeon10 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon10, "-265118314")) {
                    textView = (TextView) iSurgeon10.surgeon$dispatch("-265118314", new Object[]{this, hVar, priceItem});
                } else {
                    Context context3 = ((RecyclerView.ViewHolder) this).itemView.getContext();
                    kotlin.jvm.internal.i.e(context3, "context");
                    TextView textViewA = c90.b.a(context3);
                    textViewA.setId(2131365458);
                    LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(e.c(16, context3), -2);
                    int i6 = 8;
                    layoutParams3.setMarginStart(e.c(8, context3));
                    textViewA.setLayoutParams(layoutParams3);
                    textViewA.setGravity(17);
                    textViewA.setTextSize(1, 12.0f);
                    textViewA.setText(com.aliexpress.service.utils.a.p(context3) ? context3.getString(2131888415) : context3.getString(2131888419));
                    textViewA.setTextColor(Color.parseColor("#191919"));
                    int i7 = a.a[hVar.a1(priceItem).ordinal()];
                    if (i7 == 1) {
                        i6 = 0;
                    } else if (i7 == 2) {
                        i6 = 4;
                    } else if (i7 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    textViewA.setVisibility(i6);
                    textView = textViewA;
                }
                linearLayout4.addView(textView);
                linearLayout = linearLayout4;
            }
            linearLayout3.addView(linearLayout);
            str2 = str;
            i4 = i5;
            it2 = it;
            i = 4;
            i2 = 3;
            i3 = 0;
            c = 2;
            c2 = 1;
        }
    }
}
