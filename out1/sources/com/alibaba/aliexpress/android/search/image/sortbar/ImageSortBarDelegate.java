package com.alibaba.aliexpress.android.search.image.sortbar;

import android.R;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.anc.core.container.vh.ANCHolder;
import fb.b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import ke.i;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import st.a;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class ImageSortBarDelegate extends a<b> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final String f7315a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final String f7316b;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003¨\u0006\u0004"}, d2 = {"Lcom/alibaba/aliexpress/android/search/image/sortbar/ImageSortBarDelegate$ImageSorBarHolder;", "Lcom/aliexpress/anc/core/container/vh/ANCHolder;", "Lfb/b;", "Lfb/a;", "module-search-image_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nImageSortBarDelegate.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImageSortBarDelegate.kt\ncom/alibaba/aliexpress/android/search/image/sortbar/ImageSortBarDelegate$ImageSorBarHolder\n+ 2 ViewEx.kt\ncom/alibaba/aliexpress/android/search/util/utils/ViewExKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,110:1\n13#2:111\n1855#3,2:112\n*S KotlinDebug\n*F\n+ 1 ImageSortBarDelegate.kt\ncom/alibaba/aliexpress/android/search/image/sortbar/ImageSortBarDelegate$ImageSorBarHolder\n*L\n47#1:111\n79#1:112,2\n*E\n"})
    public final class ImageSorBarHolder extends ANCHolder<b> implements fb.a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f7317a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public final ArrayList f7318b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public ViewGroup f7319c;

        public ImageSorBarHolder(ViewGroup viewGroup) {
            super(viewGroup);
            this.f7318b = new ArrayList();
        }

        @Override // fb.a
        public final void R(@NotNull String str, @NotNull String str2) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1851746201")) {
                iSurgeon.surgeon$dispatch("1851746201", new Object[]{this, str, str2});
                return;
            }
            Iterator it = this.f7318b.iterator();
            while (it.hasNext()) {
                ((ImageSortBarItemView) it.next()).clear();
            }
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1856758342")) {
                iSurgeon2.surgeon$dispatch("1856758342", new Object[]{this, str, str2});
                return;
            }
            ImageSortBarDelegate imageSortBarDelegate = ImageSortBarDelegate.this;
            if (TextUtils.isEmpty(imageSortBarDelegate.t()) || TextUtils.isEmpty(imageSortBarDelegate.s())) {
                return;
            }
            String str3 = "a1z65." + imageSortBarDelegate.t() + ".imagesearchsortbar.0";
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(str + '_' + str2, "y");
            linkedHashMap.put("spm-cnt", str3);
            i.F(imageSortBarDelegate.s(), "Image_Search_Sort_Bar_Click", linkedHashMap);
        }

        public final boolean isStaggered() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "97082781") ? ((Boolean) iSurgeon.surgeon$dispatch("97082781", new Object[]{this})).booleanValue() : this.f7317a;
        }

        public final void onBind(dt.a aVar) {
            List<ImageSortBarItemBean> content;
            int i10 = 2;
            b bVar = (b) aVar;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1740621205")) {
                iSurgeon.surgeon$dispatch("-1740621205", new Object[]{this, bVar});
                return;
            }
            this.itemView.setBackgroundResource((bVar == null || !bVar.O0()) ? R.color.white : 2131232740);
            View view = this.itemView;
            kotlin.jvm.internal.i.e(view, "itemView");
            View viewFindViewById = view.findViewById(2131364864);
            if (viewFindViewById == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup");
            }
            this.f7319c = (ViewGroup) viewFindViewById;
            AttributeSet attributeSet = null;
            ImageSortBarBean imageSortBarBeanN0 = bVar != null ? bVar.N0() : null;
            ViewGroup viewGroup = this.f7319c;
            if (viewGroup == null) {
                kotlin.jvm.internal.i.o("mSortBarItemContainer");
                throw null;
            }
            viewGroup.removeAllViews();
            if (imageSortBarBeanN0 == null || (content = imageSortBarBeanN0.getContent()) == null) {
                return;
            }
            int size = content.size();
            for (int i11 = 0; i11 < size; i11++) {
                ImageSortBarItemBean imageSortBarItemBean = content.get(i11);
                Context context = this.itemView.getContext();
                kotlin.jvm.internal.i.e(context, "itemView.context");
                ImageSortBarItemView imageSortBarItemView = new ImageSortBarItemView(context, attributeSet, i10, attributeSet);
                imageSortBarItemView.setModel(bVar);
                String sortType = imageSortBarItemBean.getSortType();
                if (sortType == null) {
                    sortType = "price";
                }
                if (kotlin.jvm.internal.i.a(imageSortBarItemBean.getSortType(), "price")) {
                    imageSortBarItemView.setPriceOrder(sortType, imageSortBarItemBean);
                } else {
                    imageSortBarItemView.setNormalOrder(sortType, imageSortBarItemBean);
                }
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                if (i11 != 0) {
                    layoutParams.setMarginStart(com.aliexpress.service.utils.a.a(this.itemView.getContext(), 12.0f));
                }
                ViewGroup viewGroup2 = this.f7319c;
                if (viewGroup2 == null) {
                    kotlin.jvm.internal.i.o("mSortBarItemContainer");
                    throw null;
                }
                viewGroup2.addView(imageSortBarItemView, layoutParams);
                imageSortBarItemView.setMFilterClick(this);
                this.f7318b.add(imageSortBarItemView);
            }
        }

        public final void setStaggered(boolean z10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1460795729")) {
                iSurgeon.surgeon$dispatch("-1460795729", new Object[]{this, Boolean.valueOf(z10)});
            } else {
                this.f7317a = z10;
            }
        }

        public final void visibleChanged(boolean z10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1640200121")) {
                iSurgeon.surgeon$dispatch("-1640200121", new Object[]{this, Boolean.valueOf(z10)});
                return;
            }
            super/*com.aliexpress.anc.adapter.base.AbstractVH*/.visibleChanged(z10);
            if (z10) {
                ImageSortBarDelegate imageSortBarDelegate = ImageSortBarDelegate.this;
                if (TextUtils.isEmpty(imageSortBarDelegate.s()) || TextUtils.isEmpty(imageSortBarDelegate.t())) {
                    return;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("spm-cnt", "a1z65." + imageSortBarDelegate.t() + ".imagesearchsortbar.0");
                i.f(imageSortBarDelegate.s(), "Image_Search_Sort_Bar_Exp", linkedHashMap);
            }
        }
    }

    public ImageSortBarDelegate(@Nullable String str, @Nullable String str2) {
        this.f7315a = str;
        this.f7316b = str2;
    }

    @NotNull
    public final ANCHolder<b> create(@NotNull ViewGroup viewGroup) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1978954808")) {
            return (ANCHolder) iSurgeon.surgeon$dispatch("1978954808", new Object[]{this, viewGroup});
        }
        View viewB = c8.a.b(2131559556, viewGroup, viewGroup, "parent", false);
        kotlin.jvm.internal.i.d(viewB, "null cannot be cast to non-null type android.view.ViewGroup");
        return new ImageSorBarHolder((ViewGroup) viewB);
    }

    @Nullable
    public final String s() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "972800501") ? (String) iSurgeon.surgeon$dispatch("972800501", new Object[]{this}) : this.f7315a;
    }

    @Nullable
    public final String t() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1635539763") ? (String) iSurgeon.surgeon$dispatch("-1635539763", new Object[]{this}) : this.f7316b;
    }
}
