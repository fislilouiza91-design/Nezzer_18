package com.aliexpress.android.moduleaisku.ui.component.propview.horizontal;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.aliexpress.aeui.iconfont.AEIconFontView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.moduleaisku.data.model.AISkuCustomParam;
import com.aliexpress.android.moduleaisku.legacy.detail.data.productdetail.GalaxyProductDetail;
import com.aliexpress.android.moduleaisku.legacy.detail.data.sku.GalaxySKUProperty;
import com.aliexpress.android.moduleaisku.legacy.detail.data.sku.GalaxySKUPropertyValue;
import com.aliexpress.android.placeorder.types.DialogData;
import com.aliexpress.android.placeorder.types.ordertotal.CssStyle;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.service.nav.Nav;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002BH\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012!\u0010\u000b\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u0005\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0014\u001a\u00020\n2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u0012H\u0017¢\u0006\u0004\b\u0017\u0010\u0015¨\u0006\u0018"}, d2 = {"Lcom/aliexpress/android/moduleaisku/ui/component/propview/horizontal/AISkuUSSKUPropertyValuesViewV2;", "Landroid/widget/RelativeLayout;", "Lm70/c;", "Landroid/content/Context;", "context", "Lkotlin/Function1;", "Lcom/aliexpress/android/moduleaisku/legacy/detail/data/sku/GalaxySKUPropertyValue;", "Lkotlin/ParameterName;", "name", "item", "Lkotlin/l;", "selectChange", InitSecurityBridge.BLANK_STRING, "supportsNoStock", "Lcom/aliexpress/android/moduleaisku/data/model/AISkuCustomParam;", "skuCustomParam", "<init>", "(Landroid/content/Context;Lkv1/l;ZLcom/aliexpress/android/moduleaisku/data/model/AISkuCustomParam;)V", "Lcom/aliexpress/android/moduleaisku/legacy/detail/data/sku/GalaxySKUProperty;", "skuProperty", "setData", "(Lcom/aliexpress/android/moduleaisku/legacy/detail/data/sku/GalaxySKUProperty;)V", "src", "refresh", "module-aisku_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
@SuppressLint({"ViewConstructor"})
public final class AISkuUSSKUPropertyValuesViewV2 extends RelativeLayout implements m70.c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final TextView a;

    @NotNull
    public final TextView b;

    @NotNull
    public final View c;

    @NotNull
    public final RecyclerView d;

    @NotNull
    public final TextView e;

    @NotNull
    public final TextView f;

    @NotNull
    public final AEIconFontView g;

    @NotNull
    public final b h;

    public /* synthetic */ AISkuUSSKUPropertyValuesViewV2(Context context, l lVar, boolean z, AISkuCustomParam aISkuCustomParam, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, lVar, (i & 4) != 0 ? true : z, (i & 8) != 0 ? null : aISkuCustomParam);
    }

    public static void a(GalaxySKUProperty galaxySKUProperty, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "792112626")) {
            iSurgeon.surgeon$dispatch("792112626", new Object[]{galaxySKUProperty, view});
            return;
        }
        Bundle bundle = new Bundle();
        GalaxyProductDetail.GalaxySizeInfo sizeInfo = galaxySKUProperty.getSizeInfo();
        bundle.putString(DialogData.ActionBtn.ACTION_URL, sizeInfo != null ? sizeInfo.url : null);
        Nav.d(view.getContext()).C(bundle).z("https://m.aliexpress.com/app/web_view.htm");
    }

    @Override // m70.c
    @SuppressLint({"NotifyDataSetChanged"})
    public void refresh(@NotNull GalaxySKUProperty src) {
        Object next;
        List<GalaxyProductDetail.GalaxySKUPropertySizeInfo> propertySizeChartInfo;
        Spannable spannable;
        int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1894300480")) {
            iSurgeon.surgeon$dispatch("-1894300480", new Object[]{this, src});
            return;
        }
        kotlin.jvm.internal.i.f(src, "src");
        GalaxySKUProperty galaxySKUProperty = new GalaxySKUProperty(src.getSkuPropertyId(), src.getSkuPropertyName(), src.getPropValues(), src.getSizeInfo(), src.getShowTypeColor(), src.getHasSkuImage(), src.getDefaultCountry(), src.getCountryList(), null, null, null, false, 3840, null);
        galaxySKUProperty.setNeedToDisplay(src.getNeedToDisplay());
        List<GalaxySKUPropertyValue> propValues = galaxySKUProperty.getPropValues();
        b bVar = this.h;
        bVar.w(propValues);
        bVar.notifyDataSetChanged();
        ISurgeon iSurgeon2 = $surgeonFlag;
        Object obj = null;
        if (InstrumentAPI.support(iSurgeon2, "-1689725639")) {
            iSurgeon2.surgeon$dispatch("-1689725639", new Object[]{this, galaxySKUProperty});
        } else {
            String skuPropertyName = galaxySKUProperty.getSkuPropertyName();
            TextView textView = this.a;
            textView.setText(skuPropertyName);
            textView.setVisibility(0);
            List<GalaxySKUPropertyValue> propValues2 = galaxySKUProperty.getPropValues();
            boolean z = propValues2 instanceof Collection;
            TextView textView2 = this.b;
            if (!z || !propValues2.isEmpty()) {
                Iterator<T> it = propValues2.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        textView2.setText(InitSecurityBridge.BLANK_STRING);
                        break;
                    }
                    if (((GalaxySKUPropertyValue) it.next()).isSelected()) {
                        Iterator<T> it2 = galaxySKUProperty.getPropValues().iterator();
                        do {
                            if (!it2.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it2.next();
                        } while (!((GalaxySKUPropertyValue) next).isSelected());
                        GalaxySKUPropertyValue galaxySKUPropertyValue = (GalaxySKUPropertyValue) next;
                        if (galaxySKUPropertyValue == null) {
                            break;
                        }
                        textView2.setText(": " + galaxySKUPropertyValue.getName());
                        break;
                    }
                }
            } else {
                textView2.setText(InitSecurityBridge.BLANK_STRING);
                break;
            }
            textView2.setVisibility(0);
            boolean zHasValidSizeInfo = galaxySKUProperty.hasValidSizeInfo();
            View view = this.c;
            if (zHasValidSizeInfo) {
                GalaxyProductDetail.GalaxySizeInfo sizeInfo = galaxySKUProperty.getSizeInfo();
                this.e.setText(sizeInfo != null ? sizeInfo.title : null);
                view.setVisibility(0);
                view.setOnClickListener(new be1.i(galaxySKUProperty, 3));
            } else {
                view.setVisibility(8);
            }
            this.g.setVisibility(8);
        }
        for (Object obj2 : galaxySKUProperty.getPropValues()) {
            if (((GalaxySKUPropertyValue) obj2).isSelected()) {
                obj = obj2;
                break;
            }
        }
        GalaxySKUPropertyValue galaxySKUPropertyValue2 = (GalaxySKUPropertyValue) obj;
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "1370860058")) {
            iSurgeon3.surgeon$dispatch("1370860058", new Object[]{this, galaxySKUProperty, galaxySKUPropertyValue2});
        } else {
            TextView textView3 = this.f;
            if (galaxySKUPropertyValue2 == null || !galaxySKUProperty.hasValidSizeInfo() || !galaxySKUPropertyValue2.isSelected() || (propertySizeChartInfo = galaxySKUPropertyValue2.getPropertySizeChartInfo()) == null || propertySizeChartInfo.isEmpty()) {
                textView3.setVisibility(8);
            } else {
                textView3.setVisibility(0);
                List<GalaxyProductDetail.GalaxySKUPropertySizeInfo> propertySizeChartInfo2 = galaxySKUPropertyValue2.getPropertySizeChartInfo();
                kotlin.jvm.internal.i.c(propertySizeChartInfo2);
                ISurgeon iSurgeon4 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon4, "-734949304")) {
                    spannable = (Spannable) iSurgeon4.surgeon$dispatch("-734949304", new Object[]{this, propertySizeChartInfo2});
                } else {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    for (GalaxyProductDetail.GalaxySKUPropertySizeInfo galaxySKUPropertySizeInfo : propertySizeChartInfo2) {
                        spannableStringBuilder.append((CharSequence) (galaxySKUPropertySizeInfo.name + ":  "));
                        String str = galaxySKUPropertySizeInfo.value;
                        if (str != null) {
                            int length = spannableStringBuilder.length();
                            spannableStringBuilder.append((CharSequence) galaxySKUPropertySizeInfo.value);
                            spannableStringBuilder.setSpan(new StyleSpan(1), length, str.length() + length, 33);
                            spannableStringBuilder.setSpan(new ForegroundColorSpan(Color.parseColor(CssStyle.DEFAULT_TEXT_COLOR)), length, str.length() + length, 33);
                        }
                        spannableStringBuilder.append((CharSequence) "    ");
                    }
                    spannable = spannableStringBuilder;
                }
                textView3.setText(spannable);
            }
        }
        Iterator<GalaxySKUPropertyValue> it3 = galaxySKUProperty.getPropValues().iterator();
        while (true) {
            if (!it3.hasNext()) {
                i = -1;
                break;
            } else if (it3.next().isSelected()) {
                break;
            } else {
                i++;
            }
        }
        if (i != -1) {
            this.d.scrollToPosition(i);
        }
    }

    @Override // m70.c
    public void setData(@Nullable GalaxySKUProperty skuProperty) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1978005743")) {
            iSurgeon.surgeon$dispatch("-1978005743", new Object[]{this, skuProperty});
        } else if (skuProperty != null) {
            refresh(skuProperty);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AISkuUSSKUPropertyValuesViewV2(@NotNull Context context, @NotNull l<? super GalaxySKUPropertyValue, kotlin.l> lVar, boolean z, @Nullable AISkuCustomParam aISkuCustomParam) {
        super(context);
        kotlin.jvm.internal.i.f(context, "context");
        kotlin.jvm.internal.i.f(lVar, "selectChange");
        b bVar = new b(lVar, aISkuCustomParam);
        this.h = bVar;
        setLayoutParams(new RelativeLayout.LayoutParams(-1, -2));
        LayoutInflater.from(context).inflate(2131559906, (ViewGroup) this, true);
        setClipChildren(false);
        setClipToPadding(false);
        View viewFindViewById = findViewById(2131365570);
        kotlin.jvm.internal.i.e(viewFindViewById, "findViewById(R.id.property_group_title)");
        this.a = (TextView) viewFindViewById;
        View viewFindViewById2 = findViewById(2131367880);
        kotlin.jvm.internal.i.e(viewFindViewById2, "findViewById(R.id.tv_selected)");
        this.b = (TextView) viewFindViewById2;
        RecyclerView recyclerViewFindViewById = findViewById(2131362934);
        kotlin.jvm.internal.i.e(recyclerViewFindViewById, "findViewById(R.id.content_container)");
        RecyclerView recyclerView = recyclerViewFindViewById;
        this.d = recyclerView;
        View viewFindViewById3 = findViewById(2131366428);
        kotlin.jvm.internal.i.e(viewFindViewById3, "findViewById(R.id.size_chat_container)");
        this.c = viewFindViewById3;
        View viewFindViewById4 = findViewById(2131367937);
        kotlin.jvm.internal.i.e(viewFindViewById4, "findViewById(R.id.tv_size_info)");
        this.e = (TextView) viewFindViewById4;
        View viewFindViewById5 = findViewById(2131367945);
        kotlin.jvm.internal.i.e(viewFindViewById5, "findViewById(R.id.tv_sku_property_tips)");
        this.f = (TextView) viewFindViewById5;
        AEIconFontView aEIconFontViewFindViewById = findViewById(2131364098);
        kotlin.jvm.internal.i.e(aEIconFontViewFindViewById, "findViewById(R.id.iv_arrow)");
        this.g = aEIconFontViewFindViewById;
        recyclerView.setAdapter(bVar);
    }
}
