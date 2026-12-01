package com.alibaba.aliexpress.android.search.core.header.rapid_v3;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.alibaba.aliexpress.android.search.core.header.rapid.FilterDTO;
import com.alibaba.aliexpresshd.home.splash.pojo.SplashScreen;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u0010\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/alibaba/aliexpress/android/search/core/header/rapid_v3/RapidTabItemView;", "Lcom/alibaba/aliexpress/android/search/core/header/rapid_v3/RapidParentView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", CodeInputView.EMPTY_TEXT, "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lkotlin/l;", "initView", "()V", "position", "Lcom/alibaba/aliexpress/android/search/core/header/rapid/FilterDTO;", "item", "bind", "(ILcom/alibaba/aliexpress/android/search/core/header/rapid/FilterDTO;)V", "module-search-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRapidTabItemView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RapidTabItemView.kt\ncom/alibaba/aliexpress/android/search/core/header/rapid_v3/RapidTabItemView\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,143:1\n215#2,2:144\n215#2,2:146\n*S KotlinDebug\n*F\n+ 1 RapidTabItemView.kt\ncom/alibaba/aliexpress/android/search/core/header/rapid_v3/RapidTabItemView\n*L\n111#1:144,2\n83#1:146,2\n*E\n"})
public final class RapidTabItemView extends RapidParentView {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public RapidTabItemView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        i.f(context, "context");
    }

    public static void d(FilterDTO filterDTO, RapidTabItemView rapidTabItemView, View view) {
        w9.b searchResult;
        JSONObject pageInfo;
        JSONObject jSONObject;
        com.alibaba.aliexpress.android.search.core.header.rapid_v2.b mModel;
        w9.b searchResult2;
        JSONObject pageInfo2;
        JSONObject jSONObject2;
        JSONObject jSONObject3;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1927828615")) {
            iSurgeon.surgeon$dispatch("1927828615", new Object[]{filterDTO, rapidTabItemView, view});
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        JSONObject jSONObject4 = new JSONObject();
        com.alibaba.aliexpress.android.search.core.header.rapid_v2.b mModel2 = rapidTabItemView.getMModel();
        if (mModel2 != null && (searchResult = mModel2.getSearchResult()) != null && (pageInfo = searchResult.getPageInfo()) != null && (jSONObject = pageInfo.getJSONObject("trace")) != null && jSONObject.containsKey("utLogMap") && (mModel = rapidTabItemView.getMModel()) != null && (searchResult2 = mModel.getSearchResult()) != null && (pageInfo2 = searchResult2.getPageInfo()) != null && (jSONObject2 = pageInfo2.getJSONObject("trace")) != null && (jSONObject3 = jSONObject2.getJSONObject("utLogMap")) != null) {
            for (Map.Entry<String, Object> entry : jSONObject3.entrySet()) {
                jSONObject4.put(entry.getKey(), entry.getValue());
            }
        }
        String jSONString = jSONObject4.toJSONString();
        i.e(jSONString, "utLogMap.toJSONString()");
        linkedHashMap.put("utLogMap", jSONString);
        l lVar = l.a;
        ke.i.F("Page_ProductList", "Page_ProductList_Refine_button", linkedHashMap);
        filterDTO.setExpand(true ^ filterDTO.isExpand());
        a rapidItemClickListener = rapidTabItemView.getRapidItemClickListener();
        if (rapidItemClickListener != null) {
            i.e(view, "it");
            rapidItemClickListener.c();
        }
    }

    @Override // com.alibaba.aliexpress.android.search.core.header.rapid_v3.RapidParentView
    public void bind(int position, @Nullable FilterDTO item) {
        w9.b searchResult;
        JSONObject pageInfo;
        JSONObject jSONObject;
        com.alibaba.aliexpress.android.search.core.header.rapid_v2.b mModel;
        w9.b searchResult2;
        JSONObject pageInfo2;
        JSONObject jSONObject2;
        JSONObject jSONObject3;
        w9.b searchResult3;
        JSONObject pageInfo3;
        w9.b searchResult4;
        JSONObject pageInfo4;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-950032725")) {
            iSurgeon.surgeon$dispatch("-950032725", new Object[]{this, Integer.valueOf(position), item});
            return;
        }
        if (item != null) {
            Context context = getContext();
            i.e(context, "context");
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1917908040")) {
                iSurgeon2.surgeon$dispatch("-1917908040", new Object[]{this, item, context});
                return;
            }
            removeAllViews();
            int iA = com.aliexpress.service.utils.a.a(com.aidc.immortal.a.f6247a, 12.0f);
            setPadding(iA, 0, iA, 0);
            setOrientation(0);
            setGravity(16);
            ImageView imageView = new ImageView(context);
            TextView textView = new TextView(context);
            com.alibaba.aliexpress.android.search.core.header.rapid_v2.b mModel2 = getMModel();
            Object obj = null;
            String string = (mModel2 == null || (searchResult4 = mModel2.getSearchResult()) == null || (pageInfo4 = searchResult4.getPageInfo()) == null) ? null : pageInfo4.getString("selectedFilterCount");
            if (string == null || string.length() == 0 || string.equals(SplashScreen.track.spmD)) {
                textView.setText(context.getResources().getString(2131890622));
            } else {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(context.getResources().getString(2131890622));
                sb2.append('(');
                com.alibaba.aliexpress.android.search.core.header.rapid_v2.b mModel3 = getMModel();
                if (mModel3 != null && (searchResult3 = mModel3.getSearchResult()) != null && (pageInfo3 = searchResult3.getPageInfo()) != null) {
                    obj = pageInfo3.get("selectedFilterCount");
                }
                sb2.append(obj);
                sb2.append(')');
                textView.setText(sb2.toString());
            }
            textView.setTextSize(12.0f);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
            layoutParams.setMarginStart(com.aliexpress.service.utils.a.a(com.aidc.immortal.a.f6247a, 4.0f));
            int iA2 = com.aliexpress.service.utils.a.a(com.aidc.immortal.a.f6247a, 17.0f);
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(iA2, iA2);
            if (dh0.f.d()) {
                dh0.f.j(imageView);
                imageView.setImageResource(2131232892);
            } else {
                imageView.setImageResource(2131233909);
            }
            v7.a.f16653c.getClass();
            textView.setTypeface(v7.a.C0216a.c(context), 0);
            textView.setTextColor(getDefaultUnSelectedTextColor());
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "1216736756")) {
                iSurgeon3.surgeon$dispatch("1216736756", new Object[]{this, this, Boolean.FALSE, item});
            } else if (item.isExpand()) {
                setBackgroundResource(0);
            } else {
                setBackgroundResource(2131233933);
            }
            setOnClickListener(new az0.c(item, this, 1));
            addView(imageView, layoutParams2);
            addView(textView, layoutParams);
            LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -1);
            layoutParams3.setMarginStart(com.aliexpress.service.utils.a.a(com.aidc.immortal.a.f6247a, 12.0f));
            layoutParams3.setMarginEnd(com.aliexpress.service.utils.a.a(com.aidc.immortal.a.f6247a, 6.0f));
            setLayoutParams(layoutParams3);
            if (!item.isExposure()) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                JSONObject jSONObject4 = new JSONObject();
                com.alibaba.aliexpress.android.search.core.header.rapid_v2.b mModel4 = getMModel();
                if (mModel4 != null && (searchResult = mModel4.getSearchResult()) != null && (pageInfo = searchResult.getPageInfo()) != null && (jSONObject = pageInfo.getJSONObject("trace")) != null && jSONObject.containsKey("utLogMap") && (mModel = getMModel()) != null && (searchResult2 = mModel.getSearchResult()) != null && (pageInfo2 = searchResult2.getPageInfo()) != null && (jSONObject2 = pageInfo2.getJSONObject("trace")) != null && (jSONObject3 = jSONObject2.getJSONObject("utLogMap")) != null) {
                    for (Map.Entry<String, Object> entry : jSONObject3.entrySet()) {
                        jSONObject4.put(entry.getKey(), entry.getValue());
                    }
                }
                String jSONString = jSONObject4.toJSONString();
                i.e(jSONString, "utLogMap.toJSONString()");
                linkedHashMap.put("utLogMap", jSONString);
                l lVar = l.a;
                ke.i.f("Page_ProductList", "refine_entrance_expo", linkedHashMap);
                item.setExposure(true);
            }
            initTalBack(this, false, "Filter");
        }
    }

    @Override // com.alibaba.aliexpress.android.search.core.header.rapid_v3.RapidParentView
    public void initView() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1834880492")) {
            iSurgeon.surgeon$dispatch("1834880492", new Object[]{this});
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public RapidTabItemView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        i.f(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public RapidTabItemView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        i.f(context, "context");
    }

    public /* synthetic */ RapidTabItemView(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }
}
