package com.alibaba.aliexpress.android.search.image.similar;

import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.taobao.windvane.extra.uc.i;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.alibaba.aliexpress.android.search.image.bean.CompareTips;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.LinkedHashMap;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@SourceDebugExtension({"SMAP\nImageSearchAtmosphereHolder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImageSearchAtmosphereHolder.kt\ncom/alibaba/aliexpress/android/search/image/similar/ImageSearchAtmosphereHolder\n+ 2 ViewEx.kt\ncom/alibaba/aliexpress/android/search/util/utils/ViewExKt\n*L\n1#1,123:1\n13#2:124\n*S KotlinDebug\n*F\n+ 1 ImageSearchAtmosphereHolder.kt\ncom/alibaba/aliexpress/android/search/image/similar/ImageSearchAtmosphereHolder\n*L\n31#1:124\n*E\n"})
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final ViewGroup f7313a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final TextView f7314b;

    public b(@NotNull ViewGroup viewGroup) {
        this.f7313a = viewGroup;
        View viewFindViewById = viewGroup.findViewById(2131367066);
        if (viewFindViewById == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.widget.TextView");
        }
        this.f7314b = (TextView) viewFindViewById;
    }

    public final boolean a(@Nullable CompareTips compareTips, @Nullable String str, @Nullable String str2) {
        char c10;
        Object obj;
        Drawable drawable;
        CompareTips.Content content;
        CompareTips.Content content2;
        CompareTips.Content content3;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1280031342")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1280031342", new Object[]{this, compareTips, Boolean.TRUE, str, str2})).booleanValue();
        }
        CompareTips.Atmosphere atmosphere = (compareTips == null || (content3 = compareTips.content) == null) ? null : content3.atmosphere;
        String str3 = (compareTips == null || (content2 = compareTips.content) == null) ? null : content2.tipsContent;
        String str4 = (compareTips == null || (content = compareTips.content) == null) ? null : content.comparePriceType;
        ViewGroup viewGroup = this.f7313a;
        if (atmosphere == null) {
            viewGroup.setVisibility(8);
            return false;
        }
        if (!"LowestPriceTips".equals(str4)) {
            viewGroup.setVisibility(8);
            return false;
        }
        viewGroup.setVisibility(0);
        CompareTips.Content content4 = compareTips.content;
        JSONObject jSONObject = content4 != null ? content4.trace : null;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-178051558")) {
            c10 = 3;
            iSurgeon2.surgeon$dispatch("-178051558", new Object[]{this, str, str2, Boolean.TRUE, jSONObject});
        } else {
            c10 = 3;
            if (str != null && str2 != null) {
                String strB = i.b("a1z65.", str2, ".topheader.0");
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                String string = jSONObject != null ? jSONObject.getString("utLogMap") : null;
                if (string != null) {
                    linkedHashMap.put("utLogMap", string);
                }
                ke.i.e(str, "LowestPrice_ImageSearch_Exposure", strB, linkedHashMap);
            }
        }
        TextView textView = this.f7314b;
        if (str3 != null) {
            textView.setText(str3);
        }
        String str5 = atmosphere.tipsTextColor;
        if (str5 != null) {
            try {
                textView.setTextColor(Color.parseColor(str5));
                obj = Result.constructor-impl(l.a);
            } catch (Throwable th2) {
                obj = Result.constructor-impl(g.a(th2));
            }
            Result.box-impl(obj);
        }
        String str6 = atmosphere.backgroundStartColor;
        String str7 = atmosphere.backgroundEndColor;
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-2043546691")) {
            Object[] objArr = new Object[4];
            objArr[0] = this;
            objArr[1] = str6;
            objArr[2] = str7;
            objArr[c10] = Boolean.TRUE;
            drawable = (Drawable) iSurgeon3.surgeon$dispatch("-2043546691", objArr);
        } else if (str6 == null || str7 == null) {
            drawable = null;
        } else {
            try {
                GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{Color.parseColor(str6), Color.parseColor(str7)});
                float fA = com.aliexpress.service.utils.a.a(viewGroup.getContext(), 8.0f);
                float[] fArr = new float[8];
                fArr[0] = fA;
                fArr[1] = fA;
                fArr[2] = fA;
                fArr[c10] = fA;
                fArr[4] = 0.0f;
                fArr[5] = 0.0f;
                fArr[6] = 0.0f;
                fArr[7] = 0.0f;
                gradientDrawable.setCornerRadii(fArr);
                drawable = gradientDrawable;
            } catch (Throwable th3) {
                Result.constructor-impl(g.a(th3));
                drawable = null;
            }
        }
        if (drawable != null) {
            viewGroup.setBackground(drawable);
        }
        return true;
    }
}
