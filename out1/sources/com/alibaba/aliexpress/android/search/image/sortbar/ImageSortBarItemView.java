package com.alibaba.aliexpress.android.search.image.sortbar;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.alibaba.aliexpress.android.search.image.sortbar.ImageSortBarItemView;
import com.alibaba.aliexpress.android.search.util.event.SearchEventType;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import db.c;
import fb.a;
import fb.b;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.i;
import kotlin.text.t;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import rb.d;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0010\u0010\u000eJ\r\u0010\u0011\u001a\u00020\f¢\u0006\u0004\b\u0011\u0010\u0012R$\u0010\u001a\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R$\u0010\"\u001a\u0004\u0018\u00010\u001b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!¨\u0006#"}, d2 = {"Lcom/alibaba/aliexpress/android/search/image/sortbar/ImageSortBarItemView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", CodeInputView.EMPTY_TEXT, "sortType", "Lcom/alibaba/aliexpress/android/search/image/sortbar/ImageSortBarItemBean;", "bean", "Lkotlin/l;", "setNormalOrder", "(Ljava/lang/String;Lcom/alibaba/aliexpress/android/search/image/sortbar/ImageSortBarItemBean;)V", "orderType", "setPriceOrder", "clear", "()V", "Lfb/b;", "a", "Lfb/b;", "getModel", "()Lfb/b;", "setModel", "(Lfb/b;)V", "model", "Lfb/a;", "d", "Lfb/a;", "getMFilterClick", "()Lfb/a;", "setMFilterClick", "(Lfb/a;)V", "mFilterClick", "module-search-image_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ImageSortBarItemView extends LinearLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @Nullable
    public b model;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ImageView f7322b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextView f7323c;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @Nullable
    public a mFilterClick;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f7325e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f7326f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f7327g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f7328h;

    /* JADX WARN: Illegal instructions before constructor call */
    @JvmOverloads
    public ImageSortBarItemView(@NotNull Context context) {
        i.f(context, "context");
        AttributeSet attributeSet = null;
        this(context, attributeSet, 2, attributeSet);
    }

    public static void a(ImageSortBarItemView imageSortBarItemView, Ref.BooleanRef booleanRef, Drawable drawable, Drawable drawable2, String str, ImageOrder imageOrder, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-486594207")) {
            iSurgeon.surgeon$dispatch("-486594207", new Object[]{imageSortBarItemView, booleanRef, drawable, drawable2, str, imageOrder, view});
            return;
        }
        imageSortBarItemView.f7326f = true;
        boolean z10 = booleanRef.element;
        String str2 = CodeInputView.EMPTY_TEXT;
        if (z10) {
            TextView textView = imageSortBarItemView.f7323c;
            if (textView == null) {
                i.o("icText");
                throw null;
            }
            textView.setTextColor(imageSortBarItemView.f7328h);
            ImageView imageView = imageSortBarItemView.f7322b;
            if (imageView == null) {
                i.o("icOrder");
                throw null;
            }
            imageView.setImageDrawable(drawable);
            imageSortBarItemView.c(CodeInputView.EMPTY_TEXT, CodeInputView.EMPTY_TEXT);
            return;
        }
        TextView textView2 = imageSortBarItemView.f7323c;
        if (textView2 == null) {
            i.o("icText");
            throw null;
        }
        textView2.setTextColor(imageSortBarItemView.f7327g);
        ImageView imageView2 = imageSortBarItemView.f7322b;
        if (imageView2 == null) {
            i.o("icOrder");
            throw null;
        }
        imageView2.setImageDrawable(drawable2);
        String order = imageOrder.getOrder();
        if (order != null) {
            str2 = order;
        }
        imageSortBarItemView.c(str, str2);
    }

    public static void b(ImageSortBarItemView imageSortBarItemView, ImageOrder imageOrder, Drawable drawable, ImageOrder imageOrder2, Drawable drawable2, ImageOrder imageOrder3, String str, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "426350665")) {
            iSurgeon.surgeon$dispatch("426350665", new Object[]{imageSortBarItemView, imageOrder, drawable, imageOrder2, drawable2, imageOrder3, str, view});
            return;
        }
        i.f(imageOrder, "$ordersBeanDesc");
        i.f(imageOrder3, "$selectBean");
        imageSortBarItemView.f7326f = true;
        TextView textView = imageSortBarItemView.f7323c;
        if (textView == null) {
            i.o("icText");
            throw null;
        }
        textView.setTextColor(imageSortBarItemView.f7327g);
        if (i.a(imageOrder.getSelected(), "true")) {
            ImageView imageView = imageSortBarItemView.f7322b;
            if (imageView == null) {
                i.o("icOrder");
                throw null;
            }
            imageView.setImageDrawable(drawable);
        } else if (i.a(imageOrder2.getSelected(), "true")) {
            ImageView imageView2 = imageSortBarItemView.f7322b;
            if (imageView2 == null) {
                i.o("icOrder");
                throw null;
            }
            imageView2.setImageDrawable(drawable2);
        } else {
            ImageView imageView3 = imageSortBarItemView.f7322b;
            if (imageView3 == null) {
                i.o("icOrder");
                throw null;
            }
            imageView3.setImageDrawable(drawable);
        }
        String order = imageOrder3.getOrder();
        if (order == null) {
            order = CodeInputView.EMPTY_TEXT;
        }
        imageSortBarItemView.c(str, order);
    }

    public final void c(String str, String str2) {
        l<d, kotlin.l> format;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1013149609")) {
            iSurgeon.surgeon$dispatch("-1013149609", new Object[]{this, str, str2});
            return;
        }
        b bVar = this.model;
        if (bVar != null && (format = bVar.getFormat()) != null) {
            format.invoke(new d(SearchEventType.BUS_CARD_REFRESH_REQUEST_FOR_SORT, new c(str, str2), null, new Object[0], 4));
        }
        a aVar = this.mFilterClick;
        if (aVar != null) {
            aVar.R(str, str2);
        }
    }

    public final void clear() {
        ImageView imageView = this.f7322b;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-183034527")) {
            iSurgeon.surgeon$dispatch("-183034527", new Object[]{this});
            return;
        }
        if (this.f7326f) {
            return;
        }
        TextView textView = this.f7323c;
        if (textView == null) {
            i.o("icText");
            throw null;
        }
        textView.setTextColor(this.f7328h);
        if (this.f7325e) {
            if (imageView == null) {
                i.o("icOrder");
                throw null;
            }
            Resources resources = getContext().getResources();
            ThreadLocal<TypedValue> threadLocal = androidx.core.content.res.a.f1827a;
            imageView.setImageDrawable(androidx.core.content.res.a.C0015a.a(resources, 2131232889, null));
            return;
        }
        if (imageView == null) {
            i.o("icOrder");
            throw null;
        }
        Resources resources2 = getContext().getResources();
        ThreadLocal<TypedValue> threadLocal2 = androidx.core.content.res.a.f1827a;
        imageView.setImageDrawable(androidx.core.content.res.a.C0015a.a(resources2, 2131232894, null));
    }

    @Nullable
    public final a getMFilterClick() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1554987684") ? (a) iSurgeon.surgeon$dispatch("1554987684", new Object[]{this}) : this.mFilterClick;
    }

    @Nullable
    public final b getModel() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "322161829") ? (b) iSurgeon.surgeon$dispatch("322161829", new Object[]{this}) : this.model;
    }

    public final void setMFilterClick(@Nullable a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-116408394")) {
            iSurgeon.surgeon$dispatch("-116408394", new Object[]{this, aVar});
        } else {
            this.mFilterClick = aVar;
        }
    }

    public final void setModel(@Nullable b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1586381171")) {
            iSurgeon.surgeon$dispatch("-1586381171", new Object[]{this, bVar});
        } else {
            this.model = bVar;
        }
    }

    public final void setNormalOrder(@NotNull final String sortType, @NotNull ImageSortBarItemBean bean) {
        ImageView imageView = this.f7322b;
        TextView textView = this.f7323c;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2001552006")) {
            iSurgeon.surgeon$dispatch("-2001552006", new Object[]{this, sortType, bean});
            return;
        }
        i.f(sortType, "sortType");
        i.f(bean, "bean");
        List<ImageOrder> sortOrders = bean.getSortOrders();
        if (sortOrders == null || sortOrders.isEmpty()) {
            return;
        }
        if (textView == null) {
            i.o("icText");
            throw null;
        }
        textView.setText(bean.getSortMultiCopy());
        if (imageView == null) {
            i.o("icOrder");
            throw null;
        }
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new LinearLayout.LayoutParams(-2, -1);
        }
        layoutParams.width = com.aliexpress.service.utils.a.a(getContext(), 10.0f);
        layoutParams.height = com.aliexpress.service.utils.a.a(getContext(), 10.0f);
        Resources resources = getContext().getResources();
        ThreadLocal<TypedValue> threadLocal = androidx.core.content.res.a.f1827a;
        final Drawable drawableA = androidx.core.content.res.a.C0015a.a(resources, 2131232895, null);
        final Drawable drawableA2 = androidx.core.content.res.a.C0015a.a(getContext().getResources(), 2131232894, null);
        if (sortOrders.size() == 1) {
            final ImageOrder imageOrder = sortOrders.get(0);
            final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            if (t.m(imageOrder.getSelected(), "true", false)) {
                booleanRef.element = true;
                if (textView == null) {
                    i.o("icText");
                    throw null;
                }
                textView.setTextColor(this.f7327g);
                if (imageView == null) {
                    i.o("icOrder");
                    throw null;
                }
                imageView.setImageDrawable(drawableA);
            } else {
                if (textView == null) {
                    i.o("icText");
                    throw null;
                }
                textView.setTextColor(this.f7328h);
                if (imageView == null) {
                    i.o("icOrder");
                    throw null;
                }
                imageView.setImageDrawable(drawableA2);
            }
            setOnClickListener(new View.OnClickListener() { // from class: fb.c
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ImageSortBarItemView.a(this.f13328a, booleanRef, drawableA2, drawableA, sortType, imageOrder, view);
                }
            });
        }
    }

    public final void setPriceOrder(@NotNull final String orderType, @NotNull ImageSortBarItemBean bean) {
        final ImageOrder imageOrder;
        ImageView imageView = this.f7322b;
        TextView textView = this.f7323c;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-400193750")) {
            iSurgeon.surgeon$dispatch("-400193750", new Object[]{this, orderType, bean});
            return;
        }
        i.f(orderType, "orderType");
        i.f(bean, "bean");
        List<ImageOrder> sortOrders = bean.getSortOrders();
        if (sortOrders == null || sortOrders.isEmpty()) {
            return;
        }
        this.f7325e = true;
        if (textView == null) {
            i.o("icText");
            throw null;
        }
        textView.setText(bean.getSortMultiCopy());
        if (imageView == null) {
            i.o("icOrder");
            throw null;
        }
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new LinearLayout.LayoutParams(-2, -1);
        }
        layoutParams.width = com.aliexpress.service.utils.a.a(getContext(), 10.0f);
        layoutParams.height = com.aliexpress.service.utils.a.a(getContext(), 10.0f);
        Resources resources = getContext().getResources();
        ThreadLocal<TypedValue> threadLocal = androidx.core.content.res.a.f1827a;
        Drawable drawableA = androidx.core.content.res.a.C0015a.a(resources, 2131232889, null);
        final Drawable drawableA2 = androidx.core.content.res.a.C0015a.a(getContext().getResources(), 2131232896, null);
        final Drawable drawableA3 = androidx.core.content.res.a.C0015a.a(getContext().getResources(), 2131232890, null);
        if (sortOrders.size() == 2) {
            final ImageOrder imageOrder2 = sortOrders.get(1);
            final ImageOrder imageOrder3 = sortOrders.get(0);
            boolean zA = i.a(imageOrder2.getSelected(), "true");
            int i10 = this.f7327g;
            if (!zA) {
                if (i.a(imageOrder3.getSelected(), "true")) {
                    if (imageView == null) {
                        i.o("icOrder");
                        throw null;
                    }
                    imageView.setImageDrawable(drawableA2);
                    if (textView == null) {
                        i.o("icText");
                        throw null;
                    }
                    textView.setTextColor(i10);
                } else {
                    if (imageView == null) {
                        i.o("icOrder");
                        throw null;
                    }
                    imageView.setImageDrawable(drawableA);
                    if (textView == null) {
                        i.o("icText");
                        throw null;
                    }
                    textView.setTextColor(this.f7328h);
                }
                imageOrder = imageOrder2;
            } else {
                if (imageView == null) {
                    i.o("icOrder");
                    throw null;
                }
                imageView.setImageDrawable(drawableA3);
                if (textView == null) {
                    i.o("icText");
                    throw null;
                }
                textView.setTextColor(i10);
                imageOrder = imageOrder3;
            }
            setOnClickListener(new View.OnClickListener() { // from class: fb.d
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    String str = orderType;
                    ImageSortBarItemView.b(this.f13334a, imageOrder3, drawableA3, imageOrder2, drawableA2, imageOrder, str, view);
                }
            });
        }
    }

    public /* synthetic */ ImageSortBarItemView(Context context, AttributeSet attributeSet, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i10 & 2) != 0 ? null : attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ImageSortBarItemView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        i.f(context, "context");
        this.f7327g = Color.parseColor("#D3031C");
        this.f7328h = Color.parseColor("#191919");
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "491486400")) {
            iSurgeon.surgeon$dispatch("491486400", new Object[]{this});
            return;
        }
        setOrientation(0);
        setGravity(16);
        this.f7322b = new ImageView(getContext());
        TextView textView = new TextView(getContext());
        textView.setTextSize(13.0f);
        v7.a.C0216a c0216a = v7.a.f16653c;
        Context context2 = textView.getContext();
        i.e(context2, "context");
        c0216a.getClass();
        textView.setTypeface(v7.a.C0216a.c(context2), 1);
        this.f7323c = textView;
        textView.setGravity(16);
        ImageView imageView = this.f7322b;
        if (imageView != null) {
            addView(imageView, new LinearLayout.LayoutParams(-2, -1));
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
            layoutParams.setMarginStart(com.aliexpress.service.utils.a.a(getContext(), 2.0f));
            TextView textView2 = this.f7323c;
            if (textView2 != null) {
                addView(textView2, layoutParams);
                return;
            } else {
                i.o("icText");
                throw null;
            }
        }
        i.o("icOrder");
        throw null;
    }
}
