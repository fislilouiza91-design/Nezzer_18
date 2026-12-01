package com.alibaba.aliexpress.android.search.core.header.sortbar;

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
import androidx.annotation.DrawableRes;
import androidx.fragment.app.FragmentActivity;
import com.ahe.android.hybridengine.widget.viewpager.tab.AHETabItemWidgetNode;
import com.alibaba.aliexpress.android.search.core.header.sortbar.SrpSortBarItemViewV2;
import com.alibaba.aliexpress.android.search.core.monitor.optimize.HeaderViewPreInflateManager;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import h9.a;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\nJ\u0017\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0018\u0010\u0016J\r\u0010\u0019\u001a\u00020\u000e¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001d\u001a\u00020\u000e2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b\u001d\u0010\u001eR$\u0010&\u001a\u0004\u0018\u00010\u001f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\"\u0010-\u001a\u00020\u001b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R$\u0010\r\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u0010\u0010¨\u00063"}, d2 = {"Lcom/alibaba/aliexpress/android/search/core/header/sortbar/SrpSortBarItemViewV2;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", CodeInputView.EMPTY_TEXT, "getSelectColor", "()I", "getUnSelectColor", "Ll8/a;", "searchViewAdapter", "Lkotlin/l;", "setViewAdapter", "(Ll8/a;)V", CodeInputView.EMPTY_TEXT, "sortType", "Lcom/alibaba/fastjson/JSONObject;", "bean", "setNormalOrder", "(Ljava/lang/String;Lcom/alibaba/fastjson/JSONObject;)V", "orderType", "setPriceOrder", "clear", "()V", CodeInputView.EMPTY_TEXT, "isAIPage", "setIsAIPage", "(Ljava/lang/Boolean;)V", "Lh9/a;", "d", "Lh9/a;", "getMFilterClick", "()Lh9/a;", "setMFilterClick", "(Lh9/a;)V", "mFilterClick", "f", "Z", "getCurrentSelect", "()Z", "setCurrentSelect", "(Z)V", "currentSelect", "k", "Ll8/a;", "getSearchViewAdapter", "()Ll8/a;", "setSearchViewAdapter", "module-search-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class SrpSortBarItemViewV2 extends LinearLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f7034a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ImageView f7035b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextView f7036c;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @Nullable
    public a mFilterClick;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f7038e;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    public boolean currentSelect;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f7040g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f7041h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f7042i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f7043j;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    @Nullable
    public l8.a searchViewAdapter;

    /* JADX WARN: Illegal instructions before constructor call */
    @JvmOverloads
    public SrpSortBarItemViewV2(@NotNull Context context) {
        i.f(context, "context");
        AttributeSet attributeSet = null;
        this(context, attributeSet, 2, attributeSet);
    }

    public static void a(SrpSortBarItemViewV2 srpSortBarItemViewV2, JSONObject jSONObject, Drawable drawable, JSONObject jSONObject2, Drawable drawable2, String str, JSONObject jSONObject3, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1833665009")) {
            iSurgeon.surgeon$dispatch("1833665009", new Object[]{srpSortBarItemViewV2, jSONObject, drawable, jSONObject2, drawable2, str, jSONObject3, view});
            return;
        }
        srpSortBarItemViewV2.currentSelect = true;
        TextView textView = srpSortBarItemViewV2.f7036c;
        if (textView == null) {
            i.o("icText");
            throw null;
        }
        textView.setTextColor(srpSortBarItemViewV2.getSelectColor());
        if (i.a(jSONObject.getString(AHETabItemWidgetNode.TYPE_SELECTED), "true")) {
            ImageView imageView = srpSortBarItemViewV2.f7035b;
            if (imageView == null) {
                i.o("icOrder");
                throw null;
            }
            imageView.setImageDrawable(drawable);
        } else if (i.a(jSONObject2.getString(AHETabItemWidgetNode.TYPE_SELECTED), "true")) {
            ImageView imageView2 = srpSortBarItemViewV2.f7035b;
            if (imageView2 == null) {
                i.o("icOrder");
                throw null;
            }
            imageView2.setImageDrawable(drawable2);
        } else {
            ImageView imageView3 = srpSortBarItemViewV2.f7035b;
            if (imageView3 == null) {
                i.o("icOrder");
                throw null;
            }
            imageView3.setImageDrawable(drawable);
        }
        a aVar = srpSortBarItemViewV2.mFilterClick;
        if (aVar != null) {
            jSONObject3.getString("order");
            aVar.a();
        }
    }

    public static void b(SrpSortBarItemViewV2 srpSortBarItemViewV2, Ref.BooleanRef booleanRef, Drawable drawable, Drawable drawable2, String str, JSONObject jSONObject, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1968369263")) {
            iSurgeon.surgeon$dispatch("-1968369263", new Object[]{srpSortBarItemViewV2, booleanRef, drawable, drawable2, str, jSONObject, view});
            return;
        }
        srpSortBarItemViewV2.currentSelect = true;
        if (booleanRef.element) {
            TextView textView = srpSortBarItemViewV2.f7036c;
            if (textView == null) {
                i.o("icText");
                throw null;
            }
            textView.setTextColor(srpSortBarItemViewV2.getUnSelectColor());
            ImageView imageView = srpSortBarItemViewV2.f7035b;
            if (imageView == null) {
                i.o("icOrder");
                throw null;
            }
            imageView.setImageDrawable(drawable);
            a aVar = srpSortBarItemViewV2.mFilterClick;
            if (aVar != null) {
                aVar.a();
                return;
            }
            return;
        }
        TextView textView2 = srpSortBarItemViewV2.f7036c;
        if (textView2 == null) {
            i.o("icText");
            throw null;
        }
        textView2.setTextColor(srpSortBarItemViewV2.getSelectColor());
        ImageView imageView2 = srpSortBarItemViewV2.f7035b;
        if (imageView2 == null) {
            i.o("icOrder");
            throw null;
        }
        imageView2.setImageDrawable(drawable2);
        a aVar2 = srpSortBarItemViewV2.mFilterClick;
        if (aVar2 != null) {
            jSONObject.getString("order");
            aVar2.a();
        }
    }

    private final int getSelectColor() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1343043111")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1343043111", new Object[]{this})).intValue();
        }
        return this.f7034a ? this.f7042i : this.f7040g;
    }

    private final int getUnSelectColor() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1397612846")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1397612846", new Object[]{this})).intValue();
        }
        return this.f7034a ? this.f7043j : this.f7041h;
    }

    public static /* synthetic */ void setIsAIPage$default(SrpSortBarItemViewV2 srpSortBarItemViewV2, Boolean bool, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            bool = Boolean.FALSE;
        }
        srpSortBarItemViewV2.setIsAIPage(bool);
    }

    public final Drawable c(@DrawableRes int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2139332238")) {
            return (Drawable) iSurgeon.surgeon$dispatch("2139332238", new Object[]{this, Integer.valueOf(i10)});
        }
        Resources resources = getContext().getResources();
        ThreadLocal<TypedValue> threadLocal = androidx.core.content.res.a.f1827a;
        return androidx.core.content.res.a.C0015a.a(resources, i10, null);
    }

    public final void clear() {
        ImageView imageView = this.f7035b;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1136511706")) {
            iSurgeon.surgeon$dispatch("-1136511706", new Object[]{this});
            return;
        }
        if (this.currentSelect) {
            return;
        }
        TextView textView = this.f7036c;
        if (textView == null) {
            i.o("icText");
            throw null;
        }
        textView.setTextColor(getUnSelectColor());
        if (this.f7038e) {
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

    public final Drawable d(@DrawableRes int i10) {
        HeaderViewPreInflateManager headerViewPreInflateManagerB;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-539500074")) {
            return (Drawable) iSurgeon.surgeon$dispatch("-539500074", new Object[]{this, Integer.valueOf(i10)});
        }
        if (getContext() instanceof FragmentActivity) {
            l8.a aVar = this.searchViewAdapter;
            Drawable drawableB = (aVar == null || (headerViewPreInflateManagerB = aVar.b()) == null) ? null : headerViewPreInflateManagerB.b(i10);
            if (drawableB != null) {
                return drawableB;
            }
        }
        Resources resources = getContext().getResources();
        ThreadLocal<TypedValue> threadLocal = androidx.core.content.res.a.f1827a;
        return androidx.core.content.res.a.C0015a.a(resources, i10, null);
    }

    public final void e(JSONObject jSONObject, boolean z10, boolean z11) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1923127836")) {
            iSurgeon.surgeon$dispatch("1923127836", new Object[]{this, jSONObject, Boolean.valueOf(z10), Boolean.valueOf(z11)});
            return;
        }
        setImportantForAccessibility(1);
        setSelected(z10);
        boolean z12 = this.f7038e;
        String str = CodeInputView.EMPTY_TEXT;
        if (!z12) {
            String string = jSONObject.getString("sortMultiCopy");
            if (string != null) {
                str = string;
            }
            setContentDescription(str);
            return;
        }
        if (!z10) {
            String string2 = jSONObject.getString("sortMultiCopy");
            if (string2 != null) {
                str = string2;
            }
            setContentDescription(str);
            return;
        }
        if (z11) {
            Context context = getContext();
            setContentDescription(context != null ? context.getString(2131886431) : null);
        } else {
            Context context2 = getContext();
            setContentDescription(context2 != null ? context2.getString(2131886432) : null);
        }
    }

    public final boolean getCurrentSelect() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-20231908") ? ((Boolean) iSurgeon.surgeon$dispatch("-20231908", new Object[]{this})).booleanValue() : this.currentSelect;
    }

    @Nullable
    public final a getMFilterClick() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-928792483") ? (a) iSurgeon.surgeon$dispatch("-928792483", new Object[]{this}) : this.mFilterClick;
    }

    @Nullable
    public final l8.a getSearchViewAdapter() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "90390338") ? (l8.a) iSurgeon.surgeon$dispatch("90390338", new Object[]{this}) : this.searchViewAdapter;
    }

    public final void setCurrentSelect(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1238066896")) {
            iSurgeon.surgeon$dispatch("-1238066896", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            this.currentSelect = z10;
        }
    }

    public final void setIsAIPage(@Nullable Boolean isAIPage) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "976787229")) {
            iSurgeon.surgeon$dispatch("976787229", new Object[]{this, isAIPage});
        } else {
            this.f7034a = isAIPage != null ? isAIPage.booleanValue() : false;
        }
    }

    public final void setMFilterClick(@Nullable a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1483496187")) {
            iSurgeon.surgeon$dispatch("-1483496187", new Object[]{this, aVar});
        } else {
            this.mFilterClick = aVar;
        }
    }

    public final void setNormalOrder(@NotNull final String sortType, @NotNull JSONObject bean) {
        TextView textView = this.f7036c;
        ImageView imageView = this.f7035b;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "866726420")) {
            iSurgeon.surgeon$dispatch("866726420", new Object[]{this, sortType, bean});
            return;
        }
        i.f(sortType, "sortType");
        i.f(bean, "bean");
        if (textView == null) {
            i.o("icText");
            throw null;
        }
        String string = bean.getString("sortMultiCopy");
        if (string == null) {
            string = CodeInputView.EMPTY_TEXT;
        }
        textView.setText(string);
        if (imageView == null) {
            i.o("icOrder");
            throw null;
        }
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new LinearLayout.LayoutParams(-2, -2);
        }
        layoutParams.width = com.aliexpress.service.utils.a.a(getContext(), 10.0f);
        layoutParams.height = com.aliexpress.service.utils.a.a(getContext(), 10.0f);
        Drawable drawableC = this.f7034a ? c(2131233926) : d(2131232895);
        Drawable drawableC2 = this.f7034a ? c(2131233927) : d(2131232894);
        if (sortType.equals("orders")) {
            if (i.a(bean.getString("hideSortIcon"), "true")) {
                if (imageView == null) {
                    i.o("icOrder");
                    throw null;
                }
                imageView.setVisibility(8);
            } else {
                if (imageView == null) {
                    i.o("icOrder");
                    throw null;
                }
                imageView.setVisibility(0);
            }
        }
        if (bean.getJSONArray("sortOrders").size() == 1) {
            final JSONObject jSONObject = bean.getJSONArray("sortOrders").getJSONObject(0);
            final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            if (jSONObject.getString(AHETabItemWidgetNode.TYPE_SELECTED).equals("true")) {
                booleanRef.element = true;
                if (textView == null) {
                    i.o("icText");
                    throw null;
                }
                textView.setTextColor(getSelectColor());
                if (imageView == null) {
                    i.o("icOrder");
                    throw null;
                }
                imageView.setImageDrawable(drawableC);
            } else {
                if (textView == null) {
                    i.o("icText");
                    throw null;
                }
                textView.setTextColor(getUnSelectColor());
                if (imageView == null) {
                    i.o("icOrder");
                    throw null;
                }
                imageView.setImageDrawable(drawableC2);
            }
            final Drawable drawable = drawableC;
            final Drawable drawable2 = drawableC2;
            setOnClickListener(new View.OnClickListener() { // from class: h9.c
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SrpSortBarItemViewV2.b(this.f13721a, booleanRef, drawable2, drawable, sortType, jSONObject, view);
                }
            });
            e(bean, booleanRef.element, false);
        }
    }

    public final void setPriceOrder(@NotNull final String orderType, @NotNull JSONObject bean) {
        final JSONObject jSONObject;
        final JSONObject jSONObject2;
        boolean z10;
        boolean z11;
        ImageView imageView = this.f7035b;
        TextView textView = this.f7036c;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "409727290")) {
            iSurgeon.surgeon$dispatch("409727290", new Object[]{this, orderType, bean});
            return;
        }
        i.f(orderType, "orderType");
        i.f(bean, "bean");
        this.f7038e = true;
        if (textView == null) {
            i.o("icText");
            throw null;
        }
        String string = bean.getString("sortMultiCopy");
        if (string == null) {
            string = CodeInputView.EMPTY_TEXT;
        }
        textView.setText(string);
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
        Drawable drawableC = this.f7034a ? c(2131233923) : d(2131232889);
        Drawable drawableC2 = this.f7034a ? c(2131233928) : d(2131232896);
        Drawable drawableC3 = this.f7034a ? c(2131233925) : d(2131232890);
        if (bean.getJSONArray("sortOrders").size() == 2) {
            JSONObject jSONObject3 = bean.getJSONArray("sortOrders").getJSONObject(0);
            final JSONObject jSONObject4 = bean.getJSONArray("sortOrders").getJSONObject(1);
            if (!i.a(jSONObject3.getString(AHETabItemWidgetNode.TYPE_SELECTED), "true")) {
                if (i.a(jSONObject4.getString(AHETabItemWidgetNode.TYPE_SELECTED), "true")) {
                    if (imageView == null) {
                        i.o("icOrder");
                        throw null;
                    }
                    imageView.setImageDrawable(drawableC2);
                    if (textView == null) {
                        i.o("icText");
                        throw null;
                    }
                    textView.setTextColor(getSelectColor());
                    jSONObject = jSONObject3;
                    jSONObject2 = jSONObject;
                    z10 = true;
                } else {
                    if (imageView == null) {
                        i.o("icOrder");
                        throw null;
                    }
                    imageView.setImageDrawable(drawableC);
                    if (textView == null) {
                        i.o("icText");
                        throw null;
                    }
                    textView.setTextColor(getUnSelectColor());
                    jSONObject = jSONObject3;
                    jSONObject2 = jSONObject;
                    z10 = false;
                }
                z11 = false;
            } else {
                if (imageView == null) {
                    i.o("icOrder");
                    throw null;
                }
                imageView.setImageDrawable(drawableC3);
                if (textView == null) {
                    i.o("icText");
                    throw null;
                }
                textView.setTextColor(getSelectColor());
                i.e(jSONObject4, "{\n                    is…eanDesc\n                }");
                jSONObject = jSONObject3;
                jSONObject2 = jSONObject4;
                z10 = true;
                z11 = true;
            }
            final Drawable drawable = drawableC2;
            final Drawable drawable2 = drawableC3;
            setOnClickListener(new View.OnClickListener() { // from class: h9.b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    String str = orderType;
                    JSONObject jSONObject5 = jSONObject2;
                    SrpSortBarItemViewV2.a(this.f13714a, jSONObject4, drawable2, jSONObject, drawable, str, jSONObject5, view);
                }
            });
            e(bean, z10, z11);
        }
    }

    public final void setSearchViewAdapter(@Nullable l8.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1452668782")) {
            iSurgeon.surgeon$dispatch("1452668782", new Object[]{this, aVar});
        } else {
            this.searchViewAdapter = aVar;
        }
    }

    public final void setViewAdapter(@Nullable l8.a searchViewAdapter) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "243642534")) {
            iSurgeon.surgeon$dispatch("243642534", new Object[]{this, searchViewAdapter});
        } else {
            this.searchViewAdapter = searchViewAdapter;
        }
    }

    public /* synthetic */ SrpSortBarItemViewV2(Context context, AttributeSet attributeSet, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i10 & 2) != 0 ? null : attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SrpSortBarItemViewV2(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        i.f(context, "context");
        this.f7040g = Color.parseColor("#D3031C");
        this.f7041h = Color.parseColor("#191919");
        this.f7042i = Color.parseColor("#191919");
        this.f7043j = Color.parseColor("#606472");
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "998464923")) {
            iSurgeon.surgeon$dispatch("998464923", new Object[]{this});
            return;
        }
        setOrientation(0);
        setGravity(16);
        this.f7035b = new ImageView(getContext());
        TextView textView = new TextView(getContext());
        textView.setTextSize(13.0f);
        v7.a.C0216a c0216a = v7.a.f16653c;
        Context context2 = textView.getContext();
        i.e(context2, "context");
        c0216a.getClass();
        textView.setTypeface(v7.a.C0216a.c(context2), 1);
        this.f7036c = textView;
        textView.setGravity(16);
        ImageView imageView = this.f7035b;
        if (imageView != null) {
            addView(imageView, new LinearLayout.LayoutParams(-2, -2));
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
            layoutParams.setMarginStart(com.aliexpress.service.utils.a.a(getContext(), 2.0f));
            TextView textView2 = this.f7036c;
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
