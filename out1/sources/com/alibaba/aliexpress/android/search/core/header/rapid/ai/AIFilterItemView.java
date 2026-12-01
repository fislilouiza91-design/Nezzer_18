package com.alibaba.aliexpress.android.search.core.header.rapid.ai;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import be1.d;
import com.alibaba.aliexpress.android.search.core.header.rapid.AIFilter;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.i;
import kv1.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00132\u00020\u0001:\u0001\u0014B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000eJ%\u0010\u0011\u001a\u00020\f2\u0016\u0010\u0010\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0015"}, d2 = {"Lcom/alibaba/aliexpress/android/search/core/header/rapid/ai/AIFilterItemView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", CodeInputView.EMPTY_TEXT, "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lcom/alibaba/aliexpress/android/search/core/header/rapid/AIFilter;", "filterBean", "Lkotlin/l;", "setFilterName", "(Lcom/alibaba/aliexpress/android/search/core/header/rapid/AIFilter;)V", "Lkotlin/Function1;", "listener", "setClickListener", "(Lkv1/l;)V", "Companion", "a", "module-search-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class AIFilterItemView extends LinearLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;

    @NotNull
    public static final String TYPE_AI = "type_ai";

    @NotNull
    public static final String TYPE_SELECT = "type_select";

    @NotNull
    public static final String TYPE_UNSELECT = "type_unselect";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final TextView f6990a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public l<? super AIFilter, kotlin.l> f6991b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public AIFilter f6992c;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AIFilterItemView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        i.f(context, "context");
    }

    public static void a(AIFilterItemView aIFilterItemView, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1202977713")) {
            iSurgeon.surgeon$dispatch("-1202977713", new Object[]{aIFilterItemView, view});
            return;
        }
        l<? super AIFilter, kotlin.l> lVar = aIFilterItemView.f6991b;
        if (lVar != null) {
            lVar.invoke(aIFilterItemView.f6992c);
        }
    }

    public final void setClickListener(@Nullable l<? super AIFilter, kotlin.l> listener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "167223104")) {
            iSurgeon.surgeon$dispatch("167223104", new Object[]{this, listener});
        } else {
            this.f6991b = listener;
        }
    }

    public final void setFilterName(@Nullable AIFilter filterBean) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2068012528")) {
            iSurgeon.surgeon$dispatch("-2068012528", new Object[]{this, filterBean});
            return;
        }
        this.f6992c = filterBean;
        TextView textView = this.f6990a;
        if (textView == null) {
            return;
        }
        textView.setText(filterBean != null ? filterBean.getClkType() : null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AIFilterItemView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        i.f(context, "context");
    }

    public /* synthetic */ AIFilterItemView(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public AIFilterItemView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        i.f(context, "context");
        LayoutInflater.from(context).inflate(2131560608, (ViewGroup) this, true);
        View viewFindViewById = findViewById(2131367379);
        this.f6990a = viewFindViewById instanceof TextView ? (TextView) viewFindViewById : null;
        boolean z10 = findViewById(2131364162) instanceof ImageView;
        setOnClickListener(new d(this, 3));
    }
}
