package com.alibaba.aliexpress.android.search.image.rapid;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.aliexpresshd.home.splash.pojo.SplashScreen;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.i0;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.i;
import kotlin.l;
import kotlin.text.s;
import kv1.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u0000 \u00142\u00020\u0001:\u0001\u0015B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005JK\u0010\u0012\u001a\u00020\u00102\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2 \u0010\u0011\u001a\u001c\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\f¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0016"}, d2 = {"Lcom/alibaba/aliexpress/android/search/image/rapid/ImageSearchRapidItemView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Lcom/alibaba/aliexpress/android/search/image/rapid/b;", "displayItem", CodeInputView.EMPTY_TEXT, "position", "Lcom/alibaba/aliexpress/android/search/image/rapid/d;", "model", "Lkotlin/Function3;", "Lcom/alibaba/aliexpress/android/search/image/rapid/ImageSearchRapidFilterDTO;", "Lcom/alibaba/aliexpress/android/search/image/rapid/ImageSearchRapidFilterItemDTO;", "Landroid/view/View;", "Lkotlin/l;", "clickListener", "bind", "(Lcom/alibaba/aliexpress/android/search/image/rapid/b;ILcom/alibaba/aliexpress/android/search/image/rapid/d;Lkv1/q;)V", "Companion", "a", "module-search-image_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nImageSearchRapidViewDelegate.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImageSearchRapidViewDelegate.kt\ncom/alibaba/aliexpress/android/search/image/rapid/ImageSearchRapidItemView\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,398:1\n288#2,2:399\n215#3,2:401\n215#3,2:403\n215#3,2:405\n215#3,2:407\n*S KotlinDebug\n*F\n+ 1 ImageSearchRapidViewDelegate.kt\ncom/alibaba/aliexpress/android/search/image/rapid/ImageSearchRapidItemView\n*L\n309#1:399,2\n377#1:401,2\n380#1:403,2\n381#1:405,2\n382#1:407,2\n*E\n"})
public final class ImageSearchRapidItemView extends LinearLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f7271c = Color.parseColor("#F00633");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f7272d = Color.parseColor("#191919");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f7273e = Color.parseColor("#1A1A1A");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final RemoteImageView f7274a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final TextView f7275b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageSearchRapidItemView(@NotNull Context context) {
        super(context);
        i.f(context, "context");
        RemoteImageView remoteImageView = new RemoteImageView(context);
        this.f7274a = remoteImageView;
        TextView textView = new TextView(context);
        this.f7275b = textView;
        setOrientation(0);
        setGravity(16);
        int iA = com.aliexpress.service.utils.a.a(context, 12.0f);
        setPaddingRelative(iA, 0, iA, 0);
        textView.setMaxLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTextSize(12.0f);
        v7.a.f16653c.getClass();
        textView.setTypeface(v7.a.C0216a.c(context));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.setMarginEnd(com.aliexpress.service.utils.a.a(context, 4.0f));
        l lVar = l.a;
        addView(remoteImageView, layoutParams);
        addView(textView, new LinearLayout.LayoutParams(-2, -2));
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-2, com.aliexpress.service.utils.a.a(context, 28.0f));
        marginLayoutParams.setMarginEnd(com.aliexpress.service.utils.a.a(context, 6.0f));
        setLayoutParams(marginLayoutParams);
    }

    public static void a(ImageSearchRapidItemView imageSearchRapidItemView, ImageSearchRapidFilterDTO imageSearchRapidFilterDTO, ImageSearchRapidFilterItemDTO imageSearchRapidFilterItemDTO, int i10, boolean z10, d dVar, q qVar, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1194334816")) {
            iSurgeon.surgeon$dispatch("-1194334816", new Object[]{imageSearchRapidItemView, imageSearchRapidFilterDTO, imageSearchRapidFilterItemDTO, Integer.valueOf(i10), Boolean.valueOf(z10), dVar, qVar, view});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "323509053")) {
            iSurgeon2.surgeon$dispatch("323509053", new Object[]{imageSearchRapidItemView, imageSearchRapidFilterDTO, imageSearchRapidFilterItemDTO, Integer.valueOf(i10), Boolean.valueOf(z10), dVar});
        } else {
            ke.i.F("Page_ProductList", "filter_outer_clk", imageSearchRapidItemView.b(imageSearchRapidFilterDTO, imageSearchRapidFilterItemDTO, i10, z10, dVar));
        }
        qVar.invoke(imageSearchRapidFilterDTO, imageSearchRapidFilterItemDTO, imageSearchRapidItemView);
    }

    public final Map<String, String> b(ImageSearchRapidFilterDTO imageSearchRapidFilterDTO, ImageSearchRapidFilterItemDTO imageSearchRapidFilterItemDTO, int i10, boolean z10, d dVar) {
        JSONObject trace;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        ImageSearchRapidFilterBean imageSearchRapidFilterBeanN0;
        JSONObject utLogMap;
        w9.b searchResult;
        JSONObject pageInfo;
        JSONObject jSONObject3;
        JSONObject jSONObject4;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2023676782")) {
            return (Map) iSurgeon.surgeon$dispatch("-2023676782", new Object[]{this, imageSearchRapidFilterDTO, imageSearchRapidFilterItemDTO, Integer.valueOf(i10), Boolean.valueOf(z10), dVar});
        }
        JSONObject jSONObject5 = new JSONObject();
        if (dVar != null && (searchResult = dVar.getSearchResult()) != null && (pageInfo = searchResult.getPageInfo()) != null && (jSONObject3 = pageInfo.getJSONObject("trace")) != null && (jSONObject4 = jSONObject3.getJSONObject("utLogMap")) != null) {
            for (Map.Entry<String, Object> entry : jSONObject4.entrySet()) {
                jSONObject5.put(entry.getKey(), entry.getValue());
            }
        }
        if (dVar != null && (imageSearchRapidFilterBeanN0 = dVar.N0()) != null && (utLogMap = imageSearchRapidFilterBeanN0.getUtLogMap()) != null) {
            for (Map.Entry<String, Object> entry2 : utLogMap.entrySet()) {
                jSONObject5.put(entry2.getKey(), entry2.getValue());
            }
        }
        JSONObject trace2 = imageSearchRapidFilterDTO.getTrace();
        if (trace2 != null && (jSONObject2 = trace2.getJSONObject("utLogMap")) != null) {
            for (Map.Entry<String, Object> entry3 : jSONObject2.entrySet()) {
                jSONObject5.put(entry3.getKey(), entry3.getValue());
            }
        }
        if (imageSearchRapidFilterItemDTO != null && (trace = imageSearchRapidFilterItemDTO.getTrace()) != null && (jSONObject = trace.getJSONObject("utLogMap")) != null) {
            for (Map.Entry<String, Object> entry4 : jSONObject.entrySet()) {
                jSONObject5.put(entry4.getKey(), entry4.getValue());
            }
        }
        Pair pair = new Pair("unfold", "false");
        String type = imageSearchRapidFilterDTO.getType();
        if (type == null) {
            type = CodeInputView.EMPTY_TEXT;
        }
        return i0.k(new Pair[]{pair, new Pair("type", type), new Pair("position", String.valueOf(i10)), new Pair("selectedStatus", z10 ? SplashScreen.track.spmD : "1"), new Pair("utLogMap", jSONObject5.toJSONString())});
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:106:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:108:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:110:0x01ef A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:111:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:36:0x0093  */
    /* JADX WARN: Code duplicated, block: B:89:0x0151  */
    /* JADX WARN: Code duplicated, block: B:91:0x0157  */
    /* JADX WARN: Code duplicated, block: B:94:0x0160  */
    /* JADX WARN: Code duplicated, block: B:95:0x0162  */
    /* JADX WARN: Code duplicated, block: B:98:0x0171  */
    /* JADX WARN: Code duplicated, block: B:99:0x0182  */
    public final void bind(@Nullable b displayItem, final int position, @Nullable final d model, @NotNull final q<? super ImageSearchRapidFilterDTO, ? super ImageSearchRapidFilterItemDTO, ? super View, l> clickListener) {
        String title;
        Object next;
        char c10;
        LinearLayout.LayoutParams layoutParams;
        Integer numH;
        Integer numH2;
        String imageUrlSelected;
        boolean zHasSelectedItem;
        final boolean z10;
        int i10;
        int i11;
        ISurgeon iSurgeon;
        GradientDrawable gradientDrawable;
        ImageSearchRapidFilterItemDTO imageSearchRapidFilterItemDTO;
        ImageSearchRapidFilterDTO imageSearchRapidFilterDTO;
        ISurgeon iSurgeon2;
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-1017205031")) {
            iSurgeon3.surgeon$dispatch("-1017205031", new Object[]{this, displayItem, Integer.valueOf(position), model, clickListener});
            return;
        }
        i.f(clickListener, "clickListener");
        final ImageSearchRapidFilterDTO imageSearchRapidFilterDTOA = displayItem != null ? displayItem.a() : null;
        final ImageSearchRapidFilterItemDTO imageSearchRapidFilterItemDTOB = displayItem != null ? displayItem.b() : null;
        if (imageSearchRapidFilterDTOA == null) {
            setVisibility(8);
            return;
        }
        setVisibility(0);
        ISurgeon iSurgeon4 = $surgeonFlag;
        boolean zSupport = InstrumentAPI.support(iSurgeon4, "-115356002");
        TextView textView = this.f7275b;
        if (zSupport) {
            iSurgeon4.surgeon$dispatch("-115356002", new Object[]{this, imageSearchRapidFilterDTOA, imageSearchRapidFilterItemDTOB});
        } else {
            if (imageSearchRapidFilterItemDTOB == null || (title = imageSearchRapidFilterItemDTOB.getText()) == null) {
                List<ImageSearchRapidFilterItemDTO> content = imageSearchRapidFilterDTOA.getContent();
                if (content != null) {
                    Iterator<T> it = content.iterator();
                    do {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (!((ImageSearchRapidFilterItemDTO) next).isSelect());
                    ImageSearchRapidFilterItemDTO imageSearchRapidFilterItemDTO2 = (ImageSearchRapidFilterItemDTO) next;
                    if (imageSearchRapidFilterItemDTO2 != null) {
                        title = imageSearchRapidFilterItemDTO2.getText();
                    } else {
                        title = null;
                    }
                } else {
                    title = null;
                }
                if (title == null && (title = imageSearchRapidFilterDTOA.getTitle()) == null) {
                    title = CodeInputView.EMPTY_TEXT;
                }
            }
            textView.setText(title);
        }
        ISurgeon iSurgeon5 = $surgeonFlag;
        if (!InstrumentAPI.support(iSurgeon5, "1030767600")) {
            RemoteImageView remoteImageView = this.f7274a;
            if (imageSearchRapidFilterItemDTOB == null) {
                remoteImageView.setVisibility(8);
            } else {
                String imageUrl = (!imageSearchRapidFilterItemDTOB.isSelect() || (imageUrlSelected = imageSearchRapidFilterItemDTOB.getImageUrlSelected()) == null || imageUrlSelected.length() == 0) ? imageSearchRapidFilterItemDTOB.getImageUrl() : imageSearchRapidFilterItemDTOB.getImageUrlSelected();
                if (imageUrl == null || imageUrl.length() == 0) {
                    c10 = 4;
                    remoteImageView.setVisibility(8);
                } else {
                    String imageHeight = imageSearchRapidFilterItemDTOB.getImageHeight();
                    int iIntValue = (imageHeight == null || (numH2 = s.h(imageHeight)) == null) ? 0 : numH2.intValue();
                    String imageWidth = imageSearchRapidFilterItemDTOB.getImageWidth();
                    int iIntValue2 = (imageWidth == null || (numH = s.h(imageWidth)) == null) ? 0 : numH.intValue();
                    if (iIntValue <= 0 || iIntValue2 <= 0) {
                        c10 = 4;
                        remoteImageView.setVisibility(8);
                    } else {
                        int iA = com.aliexpress.service.utils.a.a(getContext(), 16.0f);
                        ViewGroup.LayoutParams layoutParams2 = remoteImageView.getLayoutParams();
                        c10 = 4;
                        LinearLayout.LayoutParams layoutParams3 = layoutParams2 instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams2 : null;
                        if (layoutParams3 != null) {
                            layoutParams3.width = (iIntValue2 * iA) / iIntValue;
                            layoutParams3.height = iA;
                            layoutParams = layoutParams3;
                        } else {
                            layoutParams = null;
                        }
                        remoteImageView.setLayoutParams(layoutParams);
                        remoteImageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
                        remoteImageView.setVisibility(0);
                        remoteImageView.load(imageUrl);
                    }
                }
            }
            if (imageSearchRapidFilterItemDTOB != null) {
                zHasSelectedItem = imageSearchRapidFilterItemDTOB.isSelect();
            } else {
                zHasSelectedItem = imageSearchRapidFilterDTOA.hasSelectedItem();
            }
            z10 = zHasSelectedItem;
            i10 = f7271c;
            if (z10) {
                i11 = i10;
            } else {
                i11 = f7272d;
            }
            textView.setTextColor(i11);
            iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1067337968")) {
                gradientDrawable = (GradientDrawable) iSurgeon.surgeon$dispatch("-1067337968", new Object[]{this, Boolean.valueOf(z10)});
            } else {
                GradientDrawable gradientDrawable2 = new GradientDrawable();
                gradientDrawable2.setCornerRadius(com.aliexpress.service.utils.a.a(getContext(), 8.0f));
                int iA2 = com.aliexpress.service.utils.a.a(getContext(), 1.0f);
                if (!z10) {
                    i10 = f7273e;
                }
                gradientDrawable2.setStroke(iA2, i10);
                gradientDrawable2.setColor(-1);
                gradientDrawable = gradientDrawable2;
            }
            setBackground(gradientDrawable);
            View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.alibaba.aliexpress.android.search.image.rapid.c
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    q qVar = clickListener;
                    ImageSearchRapidItemView.a(this.f7285a, imageSearchRapidFilterDTOA, imageSearchRapidFilterItemDTOB, position, z10, model, qVar, view);
                }
            };
            imageSearchRapidFilterItemDTO = imageSearchRapidFilterItemDTOB;
            imageSearchRapidFilterDTO = imageSearchRapidFilterDTOA;
            setOnClickListener(onClickListener);
            iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1933756944")) {
                if (imageSearchRapidFilterDTO.isExposure()) {
                    return;
                }
                ke.i.f("Page_ProductList", "filter_outer_expo", b(imageSearchRapidFilterDTO, imageSearchRapidFilterItemDTO, position, z10, model));
                imageSearchRapidFilterDTO.setExposure(true);
                return;
            }
            Integer numValueOf = Integer.valueOf(position);
            Boolean boolValueOf = Boolean.valueOf(z10);
            Object[] objArr = new Object[6];
            objArr[0] = this;
            objArr[1] = imageSearchRapidFilterDTO;
            objArr[2] = imageSearchRapidFilterItemDTO;
            objArr[3] = numValueOf;
            objArr[c10] = boolValueOf;
            objArr[5] = model;
            iSurgeon2.surgeon$dispatch("-1933756944", objArr);
        }
        iSurgeon5.surgeon$dispatch("1030767600", new Object[]{this, imageSearchRapidFilterItemDTOB});
        c10 = 4;
        if (imageSearchRapidFilterItemDTOB != null) {
            zHasSelectedItem = imageSearchRapidFilterItemDTOB.isSelect();
        } else {
            zHasSelectedItem = imageSearchRapidFilterDTOA.hasSelectedItem();
        }
        z10 = zHasSelectedItem;
        i10 = f7271c;
        if (z10) {
            i11 = i10;
        } else {
            i11 = f7272d;
        }
        textView.setTextColor(i11);
        iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1067337968")) {
            gradientDrawable = (GradientDrawable) iSurgeon.surgeon$dispatch("-1067337968", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            GradientDrawable gradientDrawable3 = new GradientDrawable();
            gradientDrawable3.setCornerRadius(com.aliexpress.service.utils.a.a(getContext(), 8.0f));
            int iA3 = com.aliexpress.service.utils.a.a(getContext(), 1.0f);
            if (!z10) {
                i10 = f7273e;
            }
            gradientDrawable3.setStroke(iA3, i10);
            gradientDrawable3.setColor(-1);
            gradientDrawable = gradientDrawable3;
        }
        setBackground(gradientDrawable);
        View.OnClickListener onClickListener2 = new View.OnClickListener() { // from class: com.alibaba.aliexpress.android.search.image.rapid.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                q qVar = clickListener;
                ImageSearchRapidItemView.a(this.f7285a, imageSearchRapidFilterDTOA, imageSearchRapidFilterItemDTOB, position, z10, model, qVar, view);
            }
        };
        imageSearchRapidFilterItemDTO = imageSearchRapidFilterItemDTOB;
        imageSearchRapidFilterDTO = imageSearchRapidFilterDTOA;
        setOnClickListener(onClickListener2);
        iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1933756944")) {
            if (imageSearchRapidFilterDTO.isExposure()) {
                return;
            }
            ke.i.f("Page_ProductList", "filter_outer_expo", b(imageSearchRapidFilterDTO, imageSearchRapidFilterItemDTO, position, z10, model));
            imageSearchRapidFilterDTO.setExposure(true);
            return;
        }
        Integer numValueOf2 = Integer.valueOf(position);
        Boolean boolValueOf2 = Boolean.valueOf(z10);
        Object[] objArr2 = new Object[6];
        objArr2[0] = this;
        objArr2[1] = imageSearchRapidFilterDTO;
        objArr2[2] = imageSearchRapidFilterItemDTO;
        objArr2[3] = numValueOf2;
        objArr2[c10] = boolValueOf2;
        objArr2[5] = model;
        iSurgeon2.surgeon$dispatch("-1933756944", objArr2);
    }
}
