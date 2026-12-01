package com.aliexpress.w.library.widget;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\b¢\u0006\u0004\b\u000f\u0010\u0010R!\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Lcom/aliexpress/w/library/widget/IndicatorView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "selectPosition", "count", "Lkotlin/l;", "initIndex", "(II)V", ProtocolConst.KEY_POSITION, "changeIndicator", "(I)V", "", "Landroid/view/View;", "b", "Lkotlin/e;", "getMChild", "()Ljava/util/List;", "mChild", "module-w_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class IndicatorView extends LinearLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public int a;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final kotlin.e mChild;

    /* JADX WARN: Illegal instructions before constructor call */
    @JvmOverloads
    public IndicatorView(@NotNull Context context) {
        kotlin.jvm.internal.i.f(context, "context");
        AttributeSet attributeSet = null;
        this(context, attributeSet, 2, attributeSet);
    }

    private final List<View> getMChild() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1584438397") ? (List) iSurgeon.surgeon$dispatch("-1584438397", new Object[]{this}) : (List) this.mChild.getValue();
    }

    public static /* synthetic */ void initIndex$default(IndicatorView indicatorView, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = 0;
        }
        indicatorView.initIndex(i, i2);
    }

    public final void a(View view, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1386841458")) {
            iSurgeon.surgeon$dispatch("-1386841458", new Object[]{this, view, Boolean.valueOf(z)});
            return;
        }
        if (z) {
            Resources resources = getResources();
            ThreadLocal threadLocal = androidx.core.content.res.a.a;
            view.setBackground(androidx.core.content.res.a.a.a(resources, 2131233089, (Resources.Theme) null));
        } else {
            Resources resources2 = getResources();
            ThreadLocal threadLocal2 = androidx.core.content.res.a.a;
            view.setBackground(androidx.core.content.res.a.a.a(resources2, 2131233090, (Resources.Theme) null));
        }
    }

    public final void changeIndicator(int position) {
        int i;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-951505959")) {
            iSurgeon.surgeon$dispatch("-951505959", new Object[]{this, Integer.valueOf(position)});
            return;
        }
        if (position < 0 || position >= getMChild().size() || (i = this.a) == position || i < 0 || i >= getMChild().size()) {
            return;
        }
        a(getMChild().get(this.a), false);
        this.a = position;
        a(getMChild().get(this.a), true);
    }

    public final void initIndex(int selectPosition, int count) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "393484743")) {
            iSurgeon.surgeon$dispatch("393484743", new Object[]{this, Integer.valueOf(selectPosition), Integer.valueOf(count)});
            return;
        }
        if (count <= 1) {
            setVisibility(8);
            return;
        }
        getMChild().clear();
        removeAllViews();
        if (selectPosition != 0) {
            this.a = selectPosition;
        }
        setOrientation(0);
        getLayoutParams().width = -1;
        getLayoutParams().height = com.aliexpress.service.utils.a.a(getContext(), 10.0f);
        setGravity(17);
        for (int i = 0; i < count; i++) {
            View view = new View(getContext());
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(com.aliexpress.service.utils.a.a(getContext(), 8.0f), com.aliexpress.service.utils.a.a(getContext(), 8.0f));
            if (i != 0) {
                layoutParams.setMarginStart(com.aliexpress.service.utils.a.a(getContext(), 8.0f));
            }
            if (i == this.a) {
                a(view, true);
            } else {
                a(view, false);
            }
            addView(view, layoutParams);
            getMChild().add(view);
        }
    }

    public /* synthetic */ IndicatorView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public IndicatorView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.i.f(context, "context");
        this.mChild = kotlin.f.b(new kv1.a<List<View>>() { // from class: com.aliexpress.w.library.widget.IndicatorView$mChild$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @NotNull
            public final List<View> invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "218971449") ? (List) iSurgeon.surgeon$dispatch("218971449", new Object[]{this}) : new ArrayList();
            }
        });
    }
}
