package com.alibaba.aliexpress.android.search.image.rapid;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.Toast;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.ahe.android.hybridengine.AHERenderOptions;
import com.ahe.android.hybridengine.AHERootView;
import com.ahe.android.hybridengine.AHEngine;
import com.ahe.android.hybridengine.f0;
import com.ahe.android.hybridengine.template.download.AHETemplateItem;
import com.ahe.android.hybridengine.x0;
import com.alibaba.aliexpress.android.search.util.event.SearchEventType;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.i;
import kotlin.l;
import kv1.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/alibaba/aliexpress/android/search/image/rapid/ImageSearchRapidBarView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Ll8/a;", "searchViewAdapter", "<init>", "(Landroid/content/Context;Ll8/a;)V", "Lcom/alibaba/aliexpress/android/search/image/rapid/d;", "viewModel", "Lkotlin/l;", "bindData", "(Lcom/alibaba/aliexpress/android/search/image/rapid/d;)V", "module-search-image_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ImageSearchRapidBarView extends FrameLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final l8.a f7267a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final a f7268b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public d f7269c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public PopupWindow f7270d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r1v0, types: [com.alibaba.aliexpress.android.search.image.rapid.ImageSearchRapidBarView$adapter$1] */
    public ImageSearchRapidBarView(@NotNull Context context, @Nullable l8.a aVar) {
        super(context);
        i.f(context, "context");
        this.f7267a = aVar;
        RecyclerView recyclerView = new RecyclerView(context);
        a aVar2 = new a(new q<ImageSearchRapidFilterDTO, ImageSearchRapidFilterItemDTO, View, l>() { // from class: com.alibaba.aliexpress.android.search.image.rapid.ImageSearchRapidBarView$adapter$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(3);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                invoke((ImageSearchRapidFilterDTO) obj, (ImageSearchRapidFilterItemDTO) obj2, (View) obj3);
                return l.a;
            }

            public final void invoke(@NotNull ImageSearchRapidFilterDTO imageSearchRapidFilterDTO, @Nullable ImageSearchRapidFilterItemDTO imageSearchRapidFilterItemDTO, @NotNull View view) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-505294597")) {
                    iSurgeon.surgeon$dispatch("-505294597", new Object[]{this, imageSearchRapidFilterDTO, imageSearchRapidFilterItemDTO, view});
                    return;
                }
                i.f(imageSearchRapidFilterDTO, "filter");
                i.f(view, "anchor");
                ImageSearchRapidBarView.access$onFilterClick(this.this$0, imageSearchRapidFilterDTO, imageSearchRapidFilterItemDTO, view);
            }
        });
        this.f7268b = aVar2;
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(-1);
        gradientDrawable.setCornerRadii(new float[]{0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f});
        setBackground(gradientDrawable);
        int iA = com.aliexpress.service.utils.a.a(context, 46.0f);
        setLayoutParams(new ViewGroup.LayoutParams(-1, iA));
        recyclerView.setLayoutManager(new LinearLayoutManager(context, 0, false));
        recyclerView.setAdapter(aVar2);
        recyclerView.setItemAnimator(null);
        recyclerView.setOverScrollMode(2);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, iA);
        layoutParams.gravity = 16;
        l lVar = l.a;
        addView(recyclerView, layoutParams);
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
    public static final void access$onFilterClick(final ImageSearchRapidBarView imageSearchRapidBarView, ImageSearchRapidFilterDTO imageSearchRapidFilterDTO, ImageSearchRapidFilterItemDTO imageSearchRapidFilterItemDTO, final View view) {
        char c10;
        kv1.l<rb.d, l> lVarF;
        ImageSearchRapidFilterBean imageSearchRapidFilterBeanN0;
        ImageSearchRapidFilterResource resource;
        JSONArray contentJSON;
        final x0 x0VarC;
        final JSONObject jSONObject;
        AHETemplateItem aHETemplateItemM;
        ConcurrentHashMap<String, AHETemplateItem> aheTemplateMap;
        imageSearchRapidBarView.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1283688186")) {
            iSurgeon.surgeon$dispatch("1283688186", new Object[]{imageSearchRapidBarView, imageSearchRapidFilterDTO, imageSearchRapidFilterItemDTO, view});
            return;
        }
        JSONObject jSONObjectA = null;
        AHETemplateItem aHETemplateItemL = null;
        l8.a aVar = imageSearchRapidBarView.f7267a;
        if (imageSearchRapidFilterItemDTO == null) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1330758650")) {
                iSurgeon2.surgeon$dispatch("1330758650", new Object[]{imageSearchRapidBarView, imageSearchRapidFilterDTO, view});
                return;
            }
            d dVar = imageSearchRapidBarView.f7269c;
            if (dVar == null || (imageSearchRapidFilterBeanN0 = dVar.N0()) == null || (resource = imageSearchRapidFilterBeanN0.getResource()) == null || (contentJSON = resource.getContentJSON()) == null || imageSearchRapidFilterDTO.getIndex() < 0 || imageSearchRapidFilterDTO.getIndex() >= contentJSON.size() || aVar == null || (x0VarC = aVar.c()) == null) {
                return;
            }
            JSONObject style = resource.getStyle();
            String string = style != null ? style.getString("tItemType") : null;
            if (string == null) {
                return;
            }
            AHETemplateItem aHETemplateItemH = v8.b.f16656a.h(x0VarC, string, dVar.getSearchResult());
            if (aHETemplateItemH == null) {
                w9.b searchResult = dVar.getSearchResult();
                aHETemplateItemH = (searchResult == null || (aheTemplateMap = searchResult.getAheTemplateMap()) == null) ? null : aheTemplateMap.get(string);
            }
            if (aHETemplateItemH == null || (jSONObject = contentJSON.getJSONObject(imageSearchRapidFilterDTO.getIndex())) == null) {
                return;
            }
            jSONObject.put("globalTrace", resource.getTrace());
            final kv1.l<AHETemplateItem, l> lVar = new kv1.l<AHETemplateItem, l>() { // from class: com.alibaba.aliexpress.android.search.image.rapid.ImageSearchRapidBarView$showAHEFilterCard$renderAction$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((AHETemplateItem) obj);
                    return l.a;
                }

                public final void invoke(@NotNull AHETemplateItem aHETemplateItem) {
                    AHERootView aHERootView;
                    ISurgeon iSurgeon3 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon3, "1845817708")) {
                        iSurgeon3.surgeon$dispatch("1845817708", new Object[]{this, aHETemplateItem});
                        return;
                    }
                    i.f(aHETemplateItem, "templateItem");
                    f0<AHERootView> f0VarK = x0VarC.k(imageSearchRapidBarView.getContext(), aHETemplateItem);
                    if (f0VarK.c() || (aHERootView = f0VarK.f5124a) == null) {
                        return;
                    }
                    ImageSearchRapidBarView.access$renderAHEPopup(imageSearchRapidBarView, aHERootView, jSONObject, view);
                }
            };
            AHEngine aHEngineH = x0VarC.h();
            if (aHEngineH == null || (aHETemplateItemM = aHEngineH.m(aHETemplateItemH)) == null) {
                AHEngine aHEngineH2 = x0VarC.h();
                if (aHEngineH2 != null) {
                    aHETemplateItemL = aHEngineH2.l(aHETemplateItemH);
                }
            } else {
                aHETemplateItemL = aHETemplateItemM;
            }
            if (aHETemplateItemL != null) {
                lVar.invoke(aHETemplateItemL);
                return;
            } else {
                com.alibaba.aliexpress.android.search.core.header.ahe.a.f6975a.b(x0VarC, aHETemplateItemH, new kv1.l<AHETemplateItem, l>() { // from class: com.alibaba.aliexpress.android.search.image.rapid.ImageSearchRapidBarView$showAHEFilterCard$1
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((AHETemplateItem) obj);
                        return l.a;
                    }

                    public final void invoke(@Nullable AHETemplateItem aHETemplateItem) {
                        ISurgeon iSurgeon3 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon3, "-520509006")) {
                            iSurgeon3.surgeon$dispatch("-520509006", new Object[]{this, aHETemplateItem});
                        } else if (aHETemplateItem != null) {
                            lVar.invoke(aHETemplateItem);
                        }
                    }
                });
                return;
            }
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-616933429")) {
            iSurgeon3.surgeon$dispatch("-616933429", new Object[]{imageSearchRapidBarView, imageSearchRapidFilterDTO, imageSearchRapidFilterItemDTO});
            return;
        }
        String paramName = imageSearchRapidFilterDTO.getParamName();
        String selectedValue = imageSearchRapidFilterItemDTO.getSelectedValue();
        if (paramName == null || paramName.length() == 0 || selectedValue == null || selectedValue.length() == 0) {
            return;
        }
        boolean zIsSelect = imageSearchRapidFilterItemDTO.isSelect();
        if (!zIsSelect) {
            ImageSearchRapidFilterBean.Companion companion = ImageSearchRapidFilterBean.INSTANCE;
            d dVar2 = imageSearchRapidBarView.f7269c;
            jSONObjectA = companion.a(dVar2 != null ? dVar2.N0() : null, imageSearchRapidFilterItemDTO);
        }
        JSONObject jSONObject2 = jSONObjectA;
        String displayTime = imageSearchRapidFilterItemDTO.getDisplayTime();
        String toastDisplayTimes = imageSearchRapidFilterItemDTO.getToastDisplayTimes();
        String filterKey = imageSearchRapidFilterItemDTO.getFilterKey();
        String desc = imageSearchRapidFilterItemDTO.getDesc();
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "78983796")) {
            c10 = 2;
            iSurgeon4.surgeon$dispatch("78983796", new Object[]{imageSearchRapidBarView, displayTime, toastDisplayTimes, filterKey, desc});
        } else {
            c10 = 2;
            if (displayTime != null && displayTime.length() != 0 && toastDisplayTimes != null && toastDisplayTimes.length() != 0 && filterKey != null && filterKey.length() != 0 && desc != null && desc.length() != 0) {
                Toast.makeText(imageSearchRapidBarView.getContext(), desc, 0).show();
            }
        }
        if (aVar == null || (lVarF = aVar.f()) == null) {
            return;
        }
        Boolean boolValueOf = Boolean.valueOf(zIsSelect);
        Object[] objArr = new Object[3];
        objArr[0] = paramName;
        objArr[1] = selectedValue;
        objArr[c10] = boolValueOf;
        lVarF.invoke(new rb.d(SearchEventType.BUS_CARD_REFRESH_REQUEST_FOR_RAPID, jSONObject2, null, objArr, 4));
    }

    public static final void access$renderAHEPopup(ImageSearchRapidBarView imageSearchRapidBarView, AHERootView aHERootView, JSONObject jSONObject, View view) {
        l8.a aVar;
        x0 x0VarC;
        imageSearchRapidBarView.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "972041134")) {
            iSurgeon.surgeon$dispatch("972041134", new Object[]{imageSearchRapidBarView, aHERootView, jSONObject, view});
            return;
        }
        if (aHERootView == null || (aVar = imageSearchRapidBarView.f7267a) == null || (x0VarC = aVar.c()) == null) {
            return;
        }
        Context context = imageSearchRapidBarView.getContext();
        AHERenderOptions.a aVar2 = new AHERenderOptions.a();
        d dVar = imageSearchRapidBarView.f7269c;
        f0<AHERootView> f0VarS = x0VarC.s(context, jSONObject, aHERootView, 0, aVar2.j(dVar != null ? dVar.getUserContext() : null).a());
        if (f0VarS == null || !f0VarS.c()) {
            PopupWindow popupWindow = imageSearchRapidBarView.f7270d;
            if (popupWindow != null) {
                popupWindow.dismiss();
            }
            FrameLayout frameLayout = new FrameLayout(imageSearchRapidBarView.getContext());
            frameLayout.setBackgroundColor(-1);
            frameLayout.addView(aHERootView, new FrameLayout.LayoutParams(-1, -2));
            PopupWindow popupWindow2 = new PopupWindow((View) frameLayout, -1, -2, true);
            popupWindow2.setOutsideTouchable(true);
            popupWindow2.setBackgroundDrawable(new ColorDrawable(0));
            popupWindow2.showAsDropDown(view);
            imageSearchRapidBarView.f7270d = popupWindow2;
        }
    }

    public final void bindData(@Nullable d viewModel) {
        ImageSearchRapidFilterBean imageSearchRapidFilterBeanN0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "368669691")) {
            iSurgeon.surgeon$dispatch("368669691", new Object[]{this, viewModel});
            return;
        }
        this.f7269c = viewModel;
        ImageSearchRapidFilterResource resource = (viewModel == null || (imageSearchRapidFilterBeanN0 = viewModel.N0()) == null) ? null : imageSearchRapidFilterBeanN0.getResource();
        List<ImageSearchRapidFilterDTO> content = resource != null ? resource.getContent() : null;
        if (content == null || content.isEmpty()) {
            setVisibility(8);
            return;
        }
        setVisibility(0);
        List<ImageSearchRapidFilterDTO> content2 = resource != null ? resource.getContent() : null;
        if (content2 == null) {
            content2 = EmptyList.INSTANCE;
        }
        this.f7268b.p(content2, viewModel);
    }
}
