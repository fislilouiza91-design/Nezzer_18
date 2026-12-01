package com.aliexpress.w.library.widget;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.CompoundButton;
import android.widget.PopupWindow;
import androidx.appcompat.widget.AppCompatCheckBox;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.w.library.page.bonus.bean.FilterItem;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u00022\u00020\u0004B\u001d\b\u0007\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ'\u0010\u0010\u001a\u00020\u000f2\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R*\u0010 \u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001b\u0010&\u001a\u00020!8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R!\u0010,\u001a\b\u0012\u0004\u0012\u00020(0'8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b)\u0010#\u001a\u0004\b*\u0010+¨\u0006-"}, d2 = {"Lcom/aliexpress/w/library/widget/FilterView;", "Landroidx/appcompat/widget/AppCompatCheckBox;", "Lhe1/a;", "Lcom/aliexpress/w/library/page/bonus/bean/FilterItem;", "Landroid/widget/PopupWindow$OnDismissListener;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", FirebaseAnalytics.Param.ITEMS, "", "force", "Lkotlin/l;", "setData", "(Ljava/util/List;Z)V", "", "getFilterText", "()Ljava/lang/String;", "onDismiss", "()V", "itemData", "onItemClick", "(Lcom/aliexpress/w/library/page/bonus/bean/FilterItem;)V", "c", "Lhe1/a;", "getOnItemAction", "()Lhe1/a;", "setOnItemAction", "(Lhe1/a;)V", "onItemAction", "Ltd1/f;", "f", "Lkotlin/e;", "getAdapter", "()Ltd1/f;", "adapter", "Lcom/aliexpress/w/library/widget/e;", "Ltd1/g;", "g", "getMPopupWindow", "()Lcom/aliexpress/w/library/widget/e;", "mPopupWindow", "module-w_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class FilterView extends AppCompatCheckBox implements he1.a<FilterItem>, PopupWindow.OnDismissListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final ArrayList a;

    @Nullable
    public String b;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    public he1.a<FilterItem> onItemAction;
    public final Drawable d;
    public final Drawable e;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final kotlin.e adapter;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final kotlin.e mPopupWindow;

    /* JADX WARN: Illegal instructions before constructor call */
    @JvmOverloads
    public FilterView(@NotNull Context context) {
        kotlin.jvm.internal.i.f(context, "context");
        AttributeSet attributeSet = null;
        this(context, attributeSet, 2, attributeSet);
    }

    public static void a(FilterView filterView, CompoundButton compoundButton, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "694352424")) {
            iSurgeon.surgeon$dispatch("694352424", new Object[]{filterView, compoundButton, Boolean.valueOf(z)});
            return;
        }
        if (!z) {
            filterView.setCompoundDrawables((Drawable) null, (Drawable) null, filterView.d, (Drawable) null);
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1275378321")) {
            iSurgeon2.surgeon$dispatch("1275378321", new Object[]{filterView});
        } else {
            ArrayList arrayList = filterView.a;
            if (!arrayList.isEmpty() && !TextUtils.isEmpty(filterView.b)) {
                td1.f adapter = filterView.getAdapter();
                String str = filterView.b;
                kotlin.jvm.internal.i.c(str);
                adapter.q(arrayList, str);
                filterView.getMPopupWindow().showAsDropDown(filterView);
            }
        }
        filterView.setCompoundDrawables((Drawable) null, (Drawable) null, filterView.e, (Drawable) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final td1.f getAdapter() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-819013395") ? (td1.f) iSurgeon.surgeon$dispatch("-819013395", new Object[]{this}) : (td1.f) this.adapter.getValue();
    }

    private final e<td1.g> getMPopupWindow() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-738485889") ? (e) iSurgeon.surgeon$dispatch("-738485889", new Object[]{this}) : (e) this.mPopupWindow.getValue();
    }

    public static /* synthetic */ void setData$default(FilterView filterView, List list, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        filterView.setData(list, z);
    }

    public final void b(List<FilterItem> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "445515479")) {
            iSurgeon.surgeon$dispatch("445515479", new Object[]{this, list});
            return;
        }
        ArrayList arrayList = this.a;
        arrayList.clear();
        arrayList.addAll(list);
        FilterItem filterItem = (FilterItem) arrayList.get(0);
        this.b = filterItem.getKey();
        setText(filterItem.getDisplayText());
    }

    @NotNull
    public final String getFilterText() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "640654439")) {
            return (String) iSurgeon.surgeon$dispatch("640654439", new Object[]{this});
        }
        String str = this.b;
        return str == null ? "" : str;
    }

    @Nullable
    public final he1.a<FilterItem> getOnItemAction() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1710373866") ? (he1.a) iSurgeon.surgeon$dispatch("-1710373866", new Object[]{this}) : this.onItemAction;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "405378025")) {
            iSurgeon.surgeon$dispatch("405378025", new Object[]{this});
        } else {
            setChecked(false);
        }
    }

    public final void setData(@Nullable List<FilterItem> items, boolean force) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-957021061")) {
            iSurgeon.surgeon$dispatch("-957021061", new Object[]{this, items, Boolean.valueOf(force)});
            return;
        }
        if (items == null || items.isEmpty()) {
            return;
        }
        if (force) {
            b(items);
        } else {
            if (this.a.size() > 0) {
                return;
            }
            b(items);
        }
    }

    public final void setOnItemAction(@Nullable he1.a<FilterItem> aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "828565318")) {
            iSurgeon.surgeon$dispatch("828565318", new Object[]{this, aVar});
        } else {
            this.onItemAction = aVar;
        }
    }

    public /* synthetic */ FilterView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    @Override // he1.a
    public void onItemClick(@NotNull FilterItem itemData) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1869873106")) {
            iSurgeon.surgeon$dispatch("-1869873106", new Object[]{this, itemData});
            return;
        }
        kotlin.jvm.internal.i.f(itemData, "itemData");
        if (kotlin.jvm.internal.i.a(itemData.getKey(), this.b)) {
            return;
        }
        setText(itemData.getDisplayText());
        this.b = itemData.getKey();
        if (getMPopupWindow().isShowing()) {
            getMPopupWindow().dismiss();
        }
        he1.a<FilterItem> aVar = this.onItemAction;
        if (aVar != null) {
            aVar.onItemClick(itemData);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public FilterView(@NotNull final Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.i.f(context, "context");
        this.a = new ArrayList();
        Drawable drawable = getResources().getDrawable(2131233060, null);
        drawable.setBounds(5, 2, com.aliexpress.service.utils.a.a(context, 12.0f), com.aliexpress.service.utils.a.a(context, 12.0f));
        this.d = drawable;
        Drawable drawable2 = getResources().getDrawable(2131233061, null);
        drawable2.setBounds(5, 2, com.aliexpress.service.utils.a.a(context, 12.0f), com.aliexpress.service.utils.a.a(context, 12.0f));
        this.e = drawable2;
        this.adapter = kotlin.f.b(new kv1.a<td1.f>() { // from class: com.aliexpress.w.library.widget.FilterView$adapter$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            @NotNull
            public final td1.f invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-871972411") ? (td1.f) iSurgeon.surgeon$dispatch("-871972411", new Object[]{this}) : new td1.f(this.this$0);
            }
        });
        this.mPopupWindow = kotlin.f.b(new kv1.a<e<td1.g>>() { // from class: com.aliexpress.w.library.widget.FilterView$mPopupWindow$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final e<td1.g> m39invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1634295031")) {
                    return (e) iSurgeon.surgeon$dispatch("-1634295031", new Object[]{this});
                }
                e<td1.g> eVar = new e<>(context, this.getAdapter());
                FilterView filterView = this;
                eVar.setWidth(-1);
                eVar.setHeight(-2);
                eVar.setOnDismissListener(filterView);
                eVar.setBackgroundDrawable(new ColorDrawable(0));
                return eVar;
            }
        });
        setCompoundDrawables((Drawable) null, (Drawable) null, drawable, (Drawable) null);
        setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.aliexpress.w.library.widget.f
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                FilterView.a(this.a, compoundButton, z);
            }
        });
    }
}
