package com.alibaba.aliexpress.android.search.core.header.rapid_v3;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.credentials.d1;
import com.ahe.android.hybridengine.widget.viewpager.tab.AHETabItemWidgetNode;
import com.alibaba.aliexpress.android.search.core.header.rapid.FilterDTO;
import com.alibaba.aliexpress.android.search.core.header.rapid.FilterItemDTO;
import com.alibaba.aliexpress.android.search.core.header.rapid.SrpRapidFilterBean;
import com.alibaba.aliexpresshd.home.splash.pojo.SplashScreen;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u001b\b&\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH&¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0012\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\t2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H&¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u0014H\u0004¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u001a\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ)\u0010\"\u001a\u00020\f2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001f\u001a\u00020\u001e2\b\u0010!\u001a\u0004\u0018\u00010 ¢\u0006\u0004\b\"\u0010#J\u0017\u0010&\u001a\u00020\f2\b\u0010%\u001a\u0004\u0018\u00010$¢\u0006\u0004\b&\u0010'J\u0017\u0010)\u001a\u00020\f2\b\u0010(\u001a\u0004\u0018\u00010\u001e¢\u0006\u0004\b)\u0010*J9\u0010/\u001a\u00020\f2\b\u0010+\u001a\u0004\u0018\u00010\u00102\b\u0010-\u001a\u0004\u0018\u00010,2\u0006\u0010.\u001a\u00020 2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u000f\u001a\u00020\t¢\u0006\u0004\b/\u00100J;\u00101\u001a\u00020\f2\b\u0010+\u001a\u0004\u0018\u00010\u00102\b\u0010-\u001a\u0004\u0018\u00010,2\u0006\u0010.\u001a\u00020 2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u000f\u001a\u00020\tH\u0004¢\u0006\u0004\b1\u00100J\u0017\u00102\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\u001eH\u0004¢\u0006\u0004\b2\u00103J!\u00104\u001a\u00020\f2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001f\u001a\u00020\u001eH\u0004¢\u0006\u0004\b4\u00105R$\u0010;\u001a\u0004\u0018\u00010$8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010'R$\u0010C\u001a\u0004\u0018\u00010<8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR\"\u0010(\u001a\u00020\u001e8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bD\u0010E\u001a\u0004\b(\u0010F\"\u0004\bG\u0010HR$\u0010N\u001a\u0004\u0018\u00010\u00188\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bI\u0010J\u001a\u0004\bK\u0010L\"\u0004\bM\u0010\u001bR\u001a\u0010S\u001a\u00020\t8\u0004X\u0084\u0004¢\u0006\f\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010RR\u001a\u0010V\u001a\u00020\t8\u0004X\u0084\u0004¢\u0006\f\n\u0004\bT\u0010P\u001a\u0004\bU\u0010R¨\u0006W"}, d2 = {"Lcom/alibaba/aliexpress/android/search/core/header/rapid_v3/RapidParentView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", CodeInputView.EMPTY_TEXT, "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lkotlin/l;", "initView", "()V", "position", "Lcom/alibaba/aliexpress/android/search/core/header/rapid/FilterDTO;", "item", "bind", "(ILcom/alibaba/aliexpress/android/search/core/header/rapid/FilterDTO;)V", "Landroid/view/ViewGroup$LayoutParams;", "containerLp", "setMargin", "(Landroid/view/ViewGroup$LayoutParams;)V", "Lcom/alibaba/aliexpress/android/search/core/header/rapid_v3/a;", "clickListener", "setClickListener", "(Lcom/alibaba/aliexpress/android/search/core/header/rapid_v3/a;)V", "Landroid/view/View;", "view", CodeInputView.EMPTY_TEXT, AHETabItemWidgetNode.TYPE_SELECTED, CodeInputView.EMPTY_TEXT, "content", "initTalBack", "(Landroid/view/View;ZLjava/lang/String;)V", "Lcom/alibaba/aliexpress/android/search/core/header/rapid_v2/b;", "model", "setModel", "(Lcom/alibaba/aliexpress/android/search/core/header/rapid_v2/b;)V", "isAIPage", "setIsAIPage", "(Ljava/lang/Boolean;)V", "filterDTO", "Lcom/alibaba/aliexpress/android/search/core/header/rapid/FilterItemDTO;", "filterItemDTO", "unfold", "trackExposure", "(Lcom/alibaba/aliexpress/android/search/core/header/rapid/FilterDTO;Lcom/alibaba/aliexpress/android/search/core/header/rapid/FilterItemDTO;Ljava/lang/String;ZI)V", "trackClick", "getTextColor", "(Z)I", "changeBg", "(Landroid/view/View;Z)V", "a", "Lcom/alibaba/aliexpress/android/search/core/header/rapid_v2/b;", "getMModel", "()Lcom/alibaba/aliexpress/android/search/core/header/rapid_v2/b;", "setMModel", "mModel", "Lcom/alibaba/aliexpress/android/search/core/header/rapid_v3/AncSrpRapidBarFilterViewV3$a;", "b", "Lcom/alibaba/aliexpress/android/search/core/header/rapid_v3/AncSrpRapidBarFilterViewV3$a;", "getAtmosphere", "()Lcom/alibaba/aliexpress/android/search/core/header/rapid_v3/AncSrpRapidBarFilterViewV3$a;", "setAtmosphere", "(Lcom/alibaba/aliexpress/android/search/core/header/rapid_v3/AncSrpRapidBarFilterViewV3$a;)V", "atmosphere", "c", "Z", "()Z", "setAIPage", "(Z)V", "d", "Lcom/alibaba/aliexpress/android/search/core/header/rapid_v3/a;", "getRapidItemClickListener", "()Lcom/alibaba/aliexpress/android/search/core/header/rapid_v3/a;", "setRapidItemClickListener", "rapidItemClickListener", "e", "I", "getDefaultSelectedTextColor", "()I", "defaultSelectedTextColor", "f", "getDefaultUnSelectedTextColor", "defaultUnSelectedTextColor", "module-search-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRapidParentView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RapidParentView.kt\ncom/alibaba/aliexpress/android/search/core/header/rapid_v3/RapidParentView\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,231:1\n215#2,2:232\n215#2,2:234\n215#2,2:236\n215#2,2:238\n215#2,2:240\n215#2,2:242\n215#2,2:244\n215#2,2:246\n*S KotlinDebug\n*F\n+ 1 RapidParentView.kt\ncom/alibaba/aliexpress/android/search/core/header/rapid_v3/RapidParentView\n*L\n108#1:232,2\n113#1:234,2\n118#1:236,2\n123#1:238,2\n143#1:240,2\n148#1:242,2\n153#1:244,2\n158#1:246,2\n*E\n"})
public abstract class RapidParentView extends LinearLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @Nullable
    public com.alibaba.aliexpress.android.search.core.header.rapid_v2.b mModel;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @Nullable
    public AncSrpRapidBarFilterViewV3.a atmosphere;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public boolean isAIPage;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @Nullable
    public a rapidItemClickListener;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    public final int defaultSelectedTextColor;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    public final int defaultUnSelectedTextColor;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RapidParentView(@NotNull Context context) {
        super(context);
        i.f(context, "context");
        this.defaultSelectedTextColor = Color.parseColor("#F00633");
        this.defaultUnSelectedTextColor = Color.parseColor("#191919");
        initView();
    }

    public static l a(RapidParentView rapidParentView, FilterDTO filterDTO, FilterItemDTO filterItemDTO, String str, boolean z10, int i10, d61.f.e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "192978888")) {
            return (l) iSurgeon.surgeon$dispatch("192978888", new Object[]{rapidParentView, filterDTO, filterItemDTO, str, Boolean.valueOf(z10), Integer.valueOf(i10), eVar});
        }
        try {
            rapidParentView.c(filterDTO, filterItemDTO, str, z10, i10);
        } catch (Exception unused) {
        }
        return l.a;
    }

    public final GradientDrawable b(AncSrpRapidBarFilterViewV3.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "459143054")) {
            return (GradientDrawable) iSurgeon.surgeon$dispatch("459143054", new Object[]{this, bVar});
        }
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setStroke(bVar.c(), bVar.b());
        gradientDrawable.setCornerRadius(bVar.d());
        gradientDrawable.setColor(bVar.a());
        return gradientDrawable;
    }

    public abstract void bind(int position, @Nullable FilterDTO item);

    public final void c(FilterDTO filterDTO, FilterItemDTO filterItemDTO, String str, boolean z10, int i10) {
        String type;
        JSONObject trace;
        JSONObject trace2;
        JSONObject jSONObject;
        JSONObject trace3;
        JSONObject trace4;
        JSONObject jSONObject2;
        com.alibaba.aliexpress.android.search.core.header.rapid_v2.b bVar;
        SrpRapidFilterBean srpRapidFilterBeanN0;
        JSONObject utLogMap;
        SrpRapidFilterBean srpRapidFilterBeanN1;
        w9.b searchResult;
        JSONObject pageInfo;
        JSONObject jSONObject3;
        com.alibaba.aliexpress.android.search.core.header.rapid_v2.b bVar2;
        w9.b searchResult2;
        JSONObject pageInfo2;
        JSONObject jSONObject4;
        JSONObject jSONObject5;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-445998089")) {
            iSurgeon.surgeon$dispatch("-445998089", new Object[]{this, filterDTO, filterItemDTO, str, Boolean.valueOf(z10), Integer.valueOf(i10)});
            return;
        }
        LinkedHashMap linkedHashMapC = d1.c("unfold", str);
        if (filterDTO == null || (type = filterDTO.getType()) == null) {
            type = CodeInputView.EMPTY_TEXT;
        }
        linkedHashMapC.put("type", type);
        linkedHashMapC.put("position", String.valueOf(i10));
        linkedHashMapC.put("selectedStatus", z10 ? SplashScreen.track.spmD : "1");
        linkedHashMapC.put("spm-cnt", "a1z65.productlist.outsideRefine");
        JSONObject jSONObject6 = new JSONObject();
        com.alibaba.aliexpress.android.search.core.header.rapid_v2.b bVar3 = this.mModel;
        if (bVar3 != null && (searchResult = bVar3.getSearchResult()) != null && (pageInfo = searchResult.getPageInfo()) != null && (jSONObject3 = pageInfo.getJSONObject("trace")) != null && jSONObject3.containsKey("utLogMap") && (bVar2 = this.mModel) != null && (searchResult2 = bVar2.getSearchResult()) != null && (pageInfo2 = searchResult2.getPageInfo()) != null && (jSONObject4 = pageInfo2.getJSONObject("trace")) != null && (jSONObject5 = jSONObject4.getJSONObject("utLogMap")) != null) {
            for (Map.Entry<String, Object> entry : jSONObject5.entrySet()) {
                jSONObject6.put(entry.getKey(), entry.getValue());
            }
        }
        com.alibaba.aliexpress.android.search.core.header.rapid_v2.b bVar4 = this.mModel;
        if (((bVar4 == null || (srpRapidFilterBeanN1 = bVar4.N0()) == null) ? null : srpRapidFilterBeanN1.getUtLogMap()) != null && (bVar = this.mModel) != null && (srpRapidFilterBeanN0 = bVar.N0()) != null && (utLogMap = srpRapidFilterBeanN0.getUtLogMap()) != null) {
            for (Map.Entry<String, Object> entry2 : utLogMap.entrySet()) {
                jSONObject6.put(entry2.getKey(), entry2.getValue());
            }
        }
        if (filterDTO != null && (trace3 = filterDTO.getTrace()) != null && trace3.containsKey("utLogMap") && (trace4 = filterDTO.getTrace()) != null && (jSONObject2 = trace4.getJSONObject("utLogMap")) != null) {
            for (Map.Entry<String, Object> entry3 : jSONObject2.entrySet()) {
                jSONObject6.put(entry3.getKey(), entry3.getValue());
            }
        }
        if (z10 && filterItemDTO != null && (trace = filterItemDTO.getTrace()) != null && trace.containsKey("utLogMap") && (trace2 = filterItemDTO.getTrace()) != null && (jSONObject = trace2.getJSONObject("utLogMap")) != null) {
            for (Map.Entry<String, Object> entry4 : jSONObject.entrySet()) {
                jSONObject6.put(entry4.getKey(), entry4.getValue());
            }
        }
        if (!jSONObject6.isEmpty()) {
            String jSONString = jSONObject6.toJSONString();
            i.e(jSONString, "utLogMap.toJSONString()");
            linkedHashMapC.put("utLogMap", jSONString);
        }
        ke.i.f("Page_ProductList", "filter_outer_expo", linkedHashMapC);
        if (filterDTO == null) {
            return;
        }
        filterDTO.setExposure(true);
    }

    public final void changeBg(@Nullable View view, boolean selected) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-630005704")) {
            iSurgeon.surgeon$dispatch("-630005704", new Object[]{this, view, Boolean.valueOf(selected)});
            return;
        }
        if (view == null) {
            return;
        }
        AncSrpRapidBarFilterViewV3.a aVar = this.atmosphere;
        if (aVar == null) {
            if (selected) {
                view.setBackgroundResource(2131233932);
                return;
            } else {
                view.setBackgroundResource(2131233933);
                return;
            }
        }
        if (selected) {
            view.setBackground(b(aVar.c()));
        } else {
            view.setBackground(b(aVar.d()));
        }
    }

    @Nullable
    public final AncSrpRapidBarFilterViewV3.a getAtmosphere() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "911727382") ? (AncSrpRapidBarFilterViewV3.a) iSurgeon.surgeon$dispatch("911727382", new Object[]{this}) : this.atmosphere;
    }

    public final int getDefaultSelectedTextColor() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "726605538") ? ((Integer) iSurgeon.surgeon$dispatch("726605538", new Object[]{this})).intValue() : this.defaultSelectedTextColor;
    }

    public final int getDefaultUnSelectedTextColor() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1887624741") ? ((Integer) iSurgeon.surgeon$dispatch("-1887624741", new Object[]{this})).intValue() : this.defaultUnSelectedTextColor;
    }

    @Nullable
    public final com.alibaba.aliexpress.android.search.core.header.rapid_v2.b getMModel() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "383362294") ? (com.alibaba.aliexpress.android.search.core.header.rapid_v2.b) iSurgeon.surgeon$dispatch("383362294", new Object[]{this}) : this.mModel;
    }

    @Nullable
    public final a getRapidItemClickListener() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1946354137") ? (a) iSurgeon.surgeon$dispatch("1946354137", new Object[]{this}) : this.rapidItemClickListener;
    }

    public final int getTextColor(boolean selected) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1467638916")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1467638916", new Object[]{this, Boolean.valueOf(selected)})).intValue();
        }
        AncSrpRapidBarFilterViewV3.a aVar = this.atmosphere;
        if (aVar == null) {
            return selected ? this.defaultSelectedTextColor : this.defaultUnSelectedTextColor;
        }
        return selected ? aVar.a() : aVar.b();
    }

    public final void initTalBack(@Nullable View view, boolean selected, @Nullable String content) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-467156715")) {
            iSurgeon.surgeon$dispatch("-467156715", new Object[]{this, view, Boolean.valueOf(selected), content});
            return;
        }
        ub.a aVar = ub.a.f16474a;
        aVar.b(view);
        aVar.a(view);
        if (content != null && view != null) {
            view.setContentDescription(content);
        }
        if (view != null) {
            view.setSelected(selected);
        }
        if (view != null) {
            view.setImportantForAccessibility(1);
        }
    }

    public abstract void initView();

    public final boolean isAIPage() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "949181198") ? ((Boolean) iSurgeon.surgeon$dispatch("949181198", new Object[]{this})).booleanValue() : this.isAIPage;
    }

    public final void setAIPage(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "593530222")) {
            iSurgeon.surgeon$dispatch("593530222", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            this.isAIPage = z10;
        }
    }

    public final void setAtmosphere(@Nullable AncSrpRapidBarFilterViewV3.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1204659362")) {
            iSurgeon.surgeon$dispatch("1204659362", new Object[]{this, aVar});
        } else {
            this.atmosphere = aVar;
        }
    }

    public final void setClickListener(@NotNull a clickListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1718452624")) {
            iSurgeon.surgeon$dispatch("1718452624", new Object[]{this, clickListener});
        } else {
            i.f(clickListener, "clickListener");
            this.rapidItemClickListener = clickListener;
        }
    }

    public final void setIsAIPage(@Nullable Boolean isAIPage) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-934647887")) {
            iSurgeon.surgeon$dispatch("-934647887", new Object[]{this, isAIPage});
        } else if (isAIPage != null) {
            this.isAIPage = isAIPage.booleanValue();
        }
    }

    public final void setMModel(@Nullable com.alibaba.aliexpress.android.search.core.header.rapid_v2.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1052531150")) {
            iSurgeon.surgeon$dispatch("1052531150", new Object[]{this, bVar});
        } else {
            this.mModel = bVar;
        }
    }

    public final void setMargin(@NotNull ViewGroup.LayoutParams containerLp) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1150762030")) {
            iSurgeon.surgeon$dispatch("1150762030", new Object[]{this, containerLp});
            return;
        }
        i.f(containerLp, "containerLp");
        if (containerLp instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) containerLp;
            marginLayoutParams.setMarginEnd(com.aliexpress.service.utils.a.a(com.aidc.immortal.a.f6247a, 6.0f));
            marginLayoutParams.setMarginStart(0);
        }
    }

    public final void setModel(@Nullable com.alibaba.aliexpress.android.search.core.header.rapid_v2.b model) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-631291471")) {
            iSurgeon.surgeon$dispatch("-631291471", new Object[]{this, model});
        } else {
            this.mModel = model;
        }
    }

    public final void setRapidItemClickListener(@Nullable a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1174608401")) {
            iSurgeon.surgeon$dispatch("-1174608401", new Object[]{this, aVar});
        } else {
            this.rapidItemClickListener = aVar;
        }
    }

    public final void trackClick(@Nullable FilterDTO filterDTO, @Nullable FilterItemDTO filterItemDTO, @NotNull String unfold, boolean selected, int position) {
        String type;
        JSONObject trace;
        JSONObject trace2;
        JSONObject jSONObject;
        JSONObject trace3;
        JSONObject trace4;
        JSONObject jSONObject2;
        com.alibaba.aliexpress.android.search.core.header.rapid_v2.b bVar;
        SrpRapidFilterBean srpRapidFilterBeanN0;
        JSONObject utLogMap;
        SrpRapidFilterBean srpRapidFilterBeanN1;
        w9.b searchResult;
        JSONObject pageInfo;
        JSONObject jSONObject3;
        com.alibaba.aliexpress.android.search.core.header.rapid_v2.b bVar2;
        w9.b searchResult2;
        JSONObject pageInfo2;
        JSONObject jSONObject4;
        JSONObject jSONObject5;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1218987194")) {
            iSurgeon.surgeon$dispatch("1218987194", new Object[]{this, filterDTO, filterItemDTO, unfold, Boolean.valueOf(selected), Integer.valueOf(position)});
            return;
        }
        i.f(unfold, "unfold");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("unfold", unfold);
        linkedHashMap.put("position", String.valueOf(position));
        if (filterDTO == null || (type = filterDTO.getType()) == null) {
            type = CodeInputView.EMPTY_TEXT;
        }
        linkedHashMap.put("type", type);
        linkedHashMap.put("selectedStatus", selected ? SplashScreen.track.spmD : "1");
        JSONObject jSONObject6 = new JSONObject();
        com.alibaba.aliexpress.android.search.core.header.rapid_v2.b bVar3 = this.mModel;
        if (bVar3 != null && (searchResult = bVar3.getSearchResult()) != null && (pageInfo = searchResult.getPageInfo()) != null && (jSONObject3 = pageInfo.getJSONObject("trace")) != null && jSONObject3.containsKey("utLogMap") && (bVar2 = this.mModel) != null && (searchResult2 = bVar2.getSearchResult()) != null && (pageInfo2 = searchResult2.getPageInfo()) != null && (jSONObject4 = pageInfo2.getJSONObject("trace")) != null && (jSONObject5 = jSONObject4.getJSONObject("utLogMap")) != null) {
            for (Map.Entry<String, Object> entry : jSONObject5.entrySet()) {
                jSONObject6.put(entry.getKey(), entry.getValue());
            }
        }
        com.alibaba.aliexpress.android.search.core.header.rapid_v2.b bVar4 = this.mModel;
        if (((bVar4 == null || (srpRapidFilterBeanN1 = bVar4.N0()) == null) ? null : srpRapidFilterBeanN1.getUtLogMap()) != null && (bVar = this.mModel) != null && (srpRapidFilterBeanN0 = bVar.N0()) != null && (utLogMap = srpRapidFilterBeanN0.getUtLogMap()) != null) {
            for (Map.Entry<String, Object> entry2 : utLogMap.entrySet()) {
                jSONObject6.put(entry2.getKey(), entry2.getValue());
            }
        }
        if (filterDTO != null && (trace3 = filterDTO.getTrace()) != null && trace3.containsKey("utLogMap") && (trace4 = filterDTO.getTrace()) != null && (jSONObject2 = trace4.getJSONObject("utLogMap")) != null) {
            for (Map.Entry<String, Object> entry3 : jSONObject2.entrySet()) {
                jSONObject6.put(entry3.getKey(), entry3.getValue());
            }
        }
        if (selected && filterItemDTO != null && (trace = filterItemDTO.getTrace()) != null && trace.containsKey("utLogMap") && (trace2 = filterItemDTO.getTrace()) != null && (jSONObject = trace2.getJSONObject("utLogMap")) != null) {
            for (Map.Entry<String, Object> entry4 : jSONObject.entrySet()) {
                jSONObject6.put(entry4.getKey(), entry4.getValue());
            }
        }
        if (!jSONObject6.isEmpty()) {
            String jSONString = jSONObject6.toJSONString();
            i.e(jSONString, "utLogMap.toJSONString()");
            linkedHashMap.put("utLogMap", jSONString);
        }
        ke.i.F("Page_ProductList", "filter_outer_clk", linkedHashMap);
    }

    public final void trackExposure(@Nullable final FilterDTO filterDTO, @Nullable final FilterItemDTO filterItemDTO, @NotNull final String unfold, final boolean selected, final int position) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1873039289")) {
            iSurgeon.surgeon$dispatch("1873039289", new Object[]{this, filterDTO, filterItemDTO, unfold, Boolean.valueOf(selected), Integer.valueOf(position)});
            return;
        }
        i.f(unfold, "unfold");
        if (filterDTO == null || !filterDTO.isExposure()) {
            d61.e.b().b(new d61.f.a() { // from class: com.alibaba.aliexpress.android.search.core.header.rapid_v3.e
                public final Object run(d61.f.b bVar) {
                    return RapidParentView.a(this.f7025a, filterDTO, filterItemDTO, unfold, selected, position, (d61.f.e) bVar);
                }
            });
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RapidParentView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        i.f(context, "context");
        this.defaultSelectedTextColor = Color.parseColor("#F00633");
        this.defaultUnSelectedTextColor = Color.parseColor("#191919");
        initView();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RapidParentView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        i.f(context, "context");
        this.defaultSelectedTextColor = Color.parseColor("#F00633");
        this.defaultUnSelectedTextColor = Color.parseColor("#191919");
        initView();
    }
}
