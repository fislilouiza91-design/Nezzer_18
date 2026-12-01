package com.alibaba.global.payment.ui.widgets;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.appcompat.widget.LinearLayoutCompat;
import com.ahe.android.hybridengine.widget.AHEScrollableLayout;
import com.alibaba.global.payment.sdk.pojo.RadioItem;
import com.alibaba.global.payment.ui.pojo.IconTextData;
import com.alibaba.global.payment.ui.pojo.RadioSelectList;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\u0015B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Lcom/alibaba/global/payment/ui/widgets/RadioSelectListView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", CodeInputView.EMPTY_TEXT, "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lcom/alibaba/global/payment/ui/pojo/RadioSelectList;", "selectList", "Lkotlin/l;", "setData", "(Lcom/alibaba/global/payment/ui/pojo/RadioSelectList;)V", "getSelectedList", "()Lcom/alibaba/global/payment/ui/pojo/RadioSelectList;", "Lcom/alibaba/global/payment/ui/widgets/RadioSelectListView$a;", "listener", "setOnSelectedChangeListener", "(Lcom/alibaba/global/payment/ui/widgets/RadioSelectListView$a;)V", "a", "global-payment-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRadioSelectListView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RadioSelectListView.kt\ncom/alibaba/global/payment/ui/widgets/RadioSelectListView\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,96:1\n1855#2,2:97\n*S KotlinDebug\n*F\n+ 1 RadioSelectListView.kt\ncom/alibaba/global/payment/ui/widgets/RadioSelectListView\n*L\n36#1:97,2\n*E\n"})
public final class RadioSelectListView extends FrameLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final LinearLayout f12186a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public RadioSelectList f12187b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public a f12188c;

    public interface a {
        void a(@Nullable RadioSelectList.Item item);
    }

    public static final class b implements RadioItemView.c {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ RadioSelectList.Item f12190b;

        public b(RadioSelectList.Item item) {
            this.f12190b = item;
        }

        @Override // com.alibaba.global.payment.ui.widgets.RadioItemView.c
        public final void a(@NotNull RadioItem radioItem) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "207906934")) {
                iSurgeon.surgeon$dispatch("207906934", new Object[]{this, radioItem});
            } else {
                kotlin.jvm.internal.i.f(radioItem, AHEScrollableLayout.MSG_PROPERTY_data);
            }
        }

        @Override // com.alibaba.global.payment.ui.widgets.RadioItemView.c
        public final boolean b(@NotNull RadioItem radioItem, @Nullable IconTextData iconTextData, @NotNull String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "-1764448660") ? ((Boolean) iSurgeon.surgeon$dispatch("-1764448660", new Object[]{this, radioItem, iconTextData, str})).booleanValue() : RadioItemView.c.a.a(this, radioItem, iconTextData, str);
        }

        @Override // com.alibaba.global.payment.ui.widgets.RadioItemView.c
        public final void c(@Nullable Context context, @NotNull RadioItem radioItem) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "476335945")) {
                iSurgeon.surgeon$dispatch("476335945", new Object[]{this, radioItem, context});
            } else {
                kotlin.jvm.internal.i.f(radioItem, "item");
            }
        }

        @Override // com.alibaba.global.payment.ui.widgets.RadioItemView.c
        public final void d(@NotNull RadioItem radioItem, @Nullable RadioItem radioItem2) {
            a aVar;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1184525112")) {
                iSurgeon.surgeon$dispatch("-1184525112", new Object[]{this, radioItem, radioItem2});
                return;
            }
            kotlin.jvm.internal.i.f(radioItem, AHEScrollableLayout.MSG_PROPERTY_data);
            if (j1.b(radioItem) || (aVar = RadioSelectListView.this.f12188c) == null) {
                return;
            }
            aVar.a(this.f12190b);
        }

        @Override // com.alibaba.global.payment.ui.widgets.RadioItemView.c
        public final void e(boolean z10, @NotNull RadioItem radioItem, @Nullable Context context) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1556141109")) {
                iSurgeon.surgeon$dispatch("1556141109", new Object[]{this, Boolean.valueOf(z10), radioItem, context});
            } else {
                kotlin.jvm.internal.i.f(radioItem, "mRadioItem");
            }
        }

        @Override // com.alibaba.global.payment.ui.widgets.RadioItemView.c
        public final void f(@Nullable RadioItem radioItem) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-665880167")) {
                iSurgeon.surgeon$dispatch("-665880167", new Object[]{this, radioItem});
            }
        }

        @Override // com.alibaba.global.payment.ui.widgets.RadioItemView.c
        public final void g(@NotNull IconTextData iconTextData, @NotNull RadioItem radioItem, @Nullable Context context) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-441124150")) {
                iSurgeon.surgeon$dispatch("-441124150", new Object[]{this, iconTextData, radioItem, context});
            } else {
                kotlin.jvm.internal.i.f(iconTextData, "infoItem");
                kotlin.jvm.internal.i.f(radioItem, "mRadioItem");
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public RadioSelectListView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        kotlin.jvm.internal.i.f(context, "context");
    }

    @Nullable
    public final RadioSelectList getSelectedList() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-79020408") ? (RadioSelectList) iSurgeon.surgeon$dispatch("-79020408", new Object[]{this}) : this.f12187b;
    }

    public final void setData(@Nullable RadioSelectList selectList) {
        List<RadioSelectList.Item> list;
        List<RadioSelectList.Item> list2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1430322483")) {
            iSurgeon.surgeon$dispatch("-1430322483", new Object[]{this, selectList});
            return;
        }
        this.f12187b = selectList;
        LinearLayout linearLayout = this.f12186a;
        if (selectList == null || (list = selectList.selectItemList) == null || !(!list.isEmpty())) {
            linearLayout.removeAllViews();
            return;
        }
        linearLayout.removeAllViews();
        RadioSelectList radioSelectList = this.f12187b;
        if (radioSelectList == null || (list2 = radioSelectList.selectItemList) == null) {
            return;
        }
        for (RadioSelectList.Item item : list2) {
            Context context = getContext();
            kotlin.jvm.internal.i.e(context, "context");
            RadioItemView radioItemView = new RadioItemView(context, null, 0, null, 14, null);
            RadioItem radioItem = new RadioItem();
            radioItem.setId(item.id);
            radioItem.iconList = kotlin.collections.q.b(item.icon);
            radioItem.setTitle(item.title);
            radioItem.setDisable(item.disable);
            radioItem.setDisableTip(item.disableTip);
            RadioSelectList radioSelectList2 = this.f12187b;
            radioItem.setSelectedId(radioSelectList2 != null ? radioSelectList2.selectedId : null);
            radioItemView.bindData(radioItem);
            radioItemView.setItemClickListener(new b(item));
            LinearLayoutCompat.LayoutParams layoutParams = new LinearLayoutCompat.LayoutParams(-1, -2);
            Context context2 = getContext();
            kotlin.jvm.internal.i.e(context2, "context");
            ((LinearLayout.LayoutParams) layoutParams).topMargin = com.alibaba.global.payment.sdk.util.h.a(context2, 8.0f);
            Context context3 = getContext();
            kotlin.jvm.internal.i.e(context3, "context");
            ((LinearLayout.LayoutParams) layoutParams).bottomMargin = com.alibaba.global.payment.sdk.util.h.a(context3, 8.0f);
            kotlin.l lVar = kotlin.l.a;
            linearLayout.addView(radioItemView, layoutParams);
        }
    }

    public final void setOnSelectedChangeListener(@Nullable a listener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "840739451")) {
            iSurgeon.surgeon$dispatch("840739451", new Object[]{this, listener});
        } else {
            this.f12188c = listener;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public RadioSelectListView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        kotlin.jvm.internal.i.f(context, "context");
    }

    public /* synthetic */ RadioSelectListView(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public RadioSelectListView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        kotlin.jvm.internal.i.f(context, "context");
        LayoutInflater.from(context).inflate(2131560405, (ViewGroup) this, true);
        View viewFindViewById = findViewById(2131364635);
        kotlin.jvm.internal.i.e(viewFindViewById, "findViewById<LinearLayout>(R.id.ll_container)");
        this.f12186a = (LinearLayout) viewFindViewById;
    }
}
