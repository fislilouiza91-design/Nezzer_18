package com.aliexpress.w.library.widget;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.w.library.page.common.bean.CountryConfig;
import hd1.r0;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u00022\u00020\u0004B\u001d\b\u0007\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ'\u0010\u0010\u001a\u00020\u000f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010\u0017\u001a\u00020\u0015¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u001c\u0010\u001dR#\u0010$\u001a\n \u001f*\u0004\u0018\u00010\u001e0\u001e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R#\u0010'\u001a\n \u001f*\u0004\u0018\u00010\u001e0\u001e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b%\u0010!\u001a\u0004\b&\u0010#R#\u0010*\u001a\n \u001f*\u0004\u0018\u00010\u001e0\u001e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b(\u0010!\u001a\u0004\b)\u0010#R*\u00101\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R*\u00109\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u0001028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\u001b\u0010>\u001a\u00020:8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b;\u0010!\u001a\u0004\b<\u0010=R!\u0010D\u001a\b\u0012\u0004\u0012\u00020@0?8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bA\u0010!\u001a\u0004\bB\u0010C¨\u0006E"}, d2 = {"Lcom/aliexpress/w/library/widget/CountrySelectView;", "Landroid/widget/FrameLayout;", "Lhe1/a;", "", "Landroid/widget/PopupWindow$OnDismissListener;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "Lcom/aliexpress/w/library/page/common/bean/CountryConfig;", "data", "selectKey", "Lkotlin/l;", "setData", "(Ljava/util/List;Ljava/lang/String;)V", "itemData", "onItemClick", "(Ljava/lang/String;)V", "", "enable", "hideArrow", "setEnable", "(ZZ)V", "getCountry", "()Ljava/lang/String;", "onDismiss", "()V", "Landroid/graphics/drawable/Drawable;", "kotlin.jvm.PlatformType", "b", "Lkotlin/e;", "getFocusBg", "()Landroid/graphics/drawable/Drawable;", "focusBg", "c", "getNormalBg", "normalBg", "d", "getUnEnableBg", "unEnableBg", "h", "Lhe1/a;", "getOnItemAction", "()Lhe1/a;", "setOnItemAction", "(Lhe1/a;)V", "onItemAction", "Lkotlin/Function0;", "i", "Lkv1/a;", "getOnClick", "()Lkv1/a;", "setOnClick", "(Lkv1/a;)V", "onClick", "Ltd1/d;", "j", "getMAdapter", "()Ltd1/d;", "mAdapter", "Lcom/aliexpress/w/library/widget/e;", "Ltd1/e;", "k", "getMPopupWindow", "()Lcom/aliexpress/w/library/widget/e;", "mPopupWindow", "module-w_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class CountrySelectView extends FrameLayout implements he1.a<String>, PopupWindow.OnDismissListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final r0 a;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final kotlin.e focusBg;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final kotlin.e normalBg;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final kotlin.e unEnableBg;

    @Nullable
    public String e;
    public boolean f;

    @Nullable
    public List<CountryConfig> g;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @Nullable
    public he1.a<String> onItemAction;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @Nullable
    public kv1.a<kotlin.l> onClick;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final kotlin.e mAdapter;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final kotlin.e mPopupWindow;

    public static final class a implements View.OnClickListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(@Nullable View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "717399473")) {
                iSurgeon.surgeon$dispatch("717399473", new Object[]{this, view});
                return;
            }
            CountrySelectView countrySelectView = CountrySelectView.this;
            kv1.a<kotlin.l> onClick = countrySelectView.getOnClick();
            if (onClick != null) {
                onClick.invoke();
            }
            if (countrySelectView.f) {
                countrySelectView.getMPopupWindow().dismiss();
                return;
            }
            countrySelectView.f = true;
            CountrySelectView.access$showDialog(countrySelectView);
            countrySelectView.a();
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    @JvmOverloads
    public CountrySelectView(@NotNull Context context) {
        kotlin.jvm.internal.i.f(context, "context");
        AttributeSet attributeSet = null;
        this(context, attributeSet, 2, attributeSet);
    }

    public static final void access$showDialog(CountrySelectView countrySelectView) {
        countrySelectView.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "27616537")) {
            iSurgeon.surgeon$dispatch("27616537", new Object[]{countrySelectView});
            return;
        }
        List<CountryConfig> list = countrySelectView.g;
        if (list == null || list.isEmpty() || TextUtils.isEmpty(countrySelectView.e)) {
            return;
        }
        td1.d mAdapter = countrySelectView.getMAdapter();
        List<CountryConfig> list2 = countrySelectView.g;
        kotlin.jvm.internal.i.c(list2);
        String str = countrySelectView.e;
        kotlin.jvm.internal.i.c(str);
        mAdapter.q(list2, str);
        countrySelectView.getMPopupWindow().dismiss();
        countrySelectView.getMPopupWindow().showAsDropDown(countrySelectView);
    }

    private final Drawable getFocusBg() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "6864099") ? (Drawable) iSurgeon.surgeon$dispatch("6864099", new Object[]{this}) : (Drawable) this.focusBg.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final td1.d getMAdapter() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "706281639") ? (td1.d) iSurgeon.surgeon$dispatch("706281639", new Object[]{this}) : (td1.d) this.mAdapter.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final e<td1.e> getMPopupWindow() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "37729783") ? (e) iSurgeon.surgeon$dispatch("37729783", new Object[]{this}) : (e) this.mPopupWindow.getValue();
    }

    private final Drawable getNormalBg() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "751673232") ? (Drawable) iSurgeon.surgeon$dispatch("751673232", new Object[]{this}) : (Drawable) this.normalBg.getValue();
    }

    private final Drawable getUnEnableBg() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2026682213") ? (Drawable) iSurgeon.surgeon$dispatch("2026682213", new Object[]{this}) : (Drawable) this.unEnableBg.getValue();
    }

    public static /* synthetic */ void setData$default(CountrySelectView countrySelectView, List list, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        countrySelectView.setData(list, str);
    }

    public static /* synthetic */ void setEnable$default(CountrySelectView countrySelectView, boolean z, boolean z2, int i, Object obj) {
        if ((i & 2) != 0) {
            z2 = false;
        }
        countrySelectView.setEnable(z, z2);
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-225958945")) {
            iSurgeon.surgeon$dispatch("-225958945", new Object[]{this});
            return;
        }
        boolean z = this.f;
        r0 r0Var = this.a;
        if (z) {
            setBackground(getFocusBg());
            r0Var.c.setText(getContext().getResources().getString(2131888250));
        } else {
            setBackground(getNormalBg());
            r0Var.c.setText(getContext().getResources().getString(2131888233));
        }
    }

    @NotNull
    public final String getCountry() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2013767198")) {
            return (String) iSurgeon.surgeon$dispatch("-2013767198", new Object[]{this});
        }
        String str = this.e;
        return str == null ? "" : str;
    }

    @Nullable
    public final kv1.a<kotlin.l> getOnClick() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1319348590") ? (kv1.a) iSurgeon.surgeon$dispatch("-1319348590", new Object[]{this}) : this.onClick;
    }

    @Nullable
    public final he1.a<String> getOnItemAction() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1535972210") ? (he1.a) iSurgeon.surgeon$dispatch("-1535972210", new Object[]{this}) : this.onItemAction;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "503674977")) {
            iSurgeon.surgeon$dispatch("503674977", new Object[]{this});
        } else {
            this.f = false;
            a();
        }
    }

    public final void setData(@NotNull List<CountryConfig> data, @Nullable String selectKey) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1618182011")) {
            iSurgeon.surgeon$dispatch("1618182011", new Object[]{this, data, selectKey});
            return;
        }
        kotlin.jvm.internal.i.f(data, "data");
        if (data.isEmpty()) {
            return;
        }
        int size = data.size();
        r0 r0Var = this.a;
        if (size == 1) {
            setEnabled(false);
            r0Var.c.setVisibility(8);
        } else {
            setEnabled(true);
            this.g = data;
            r0Var.c.setVisibility(0);
        }
        if (selectKey == null) {
            selectKey = data.get(0).getCountryCode();
        }
        this.e = selectKey;
        if (selectKey == null) {
            return;
        }
        tg0.e eVarQ = tg0.e.q();
        String str = this.e;
        kotlin.jvm.internal.i.c(str);
        String upperCase = str.toUpperCase();
        kotlin.jvm.internal.i.e(upperCase, "this as java.lang.String).toUpperCase()");
        String strN = eVarQ.n(getContext(), upperCase);
        String str2 = this.e;
        kotlin.jvm.internal.i.c(str2);
        String lowerCase = str2.toLowerCase();
        kotlin.jvm.internal.i.e(lowerCase, "this as java.lang.String).toLowerCase()");
        String strConcat = "national_".concat(lowerCase);
        Context context = getContext();
        Drawable drawableA = context != null ? id1.a.a(context, strConcat) : null;
        if (drawableA != null) {
            r0Var.a.setImageDrawable(drawableA);
        }
        r0Var.b.setText(strN);
    }

    public final void setEnable(boolean enable, boolean hideArrow) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1050996231")) {
            iSurgeon.surgeon$dispatch("1050996231", new Object[]{this, Boolean.valueOf(enable), Boolean.valueOf(hideArrow)});
            return;
        }
        if (!enable) {
            if (hideArrow) {
                this.a.c.setVisibility(8);
            }
            setBackground(getUnEnableBg());
            setEnabled(enable);
            return;
        }
        setBackground(getNormalBg());
        List<CountryConfig> list = this.g;
        if (list != null) {
            kotlin.jvm.internal.i.c(list);
            if (list.size() > 1) {
                setEnabled(enable);
            }
        }
    }

    public final void setOnClick(@Nullable kv1.a<kotlin.l> aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1864419774")) {
            iSurgeon.surgeon$dispatch("1864419774", new Object[]{this, aVar});
        } else {
            this.onClick = aVar;
        }
    }

    public final void setOnItemAction(@Nullable he1.a<String> aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1940049358")) {
            iSurgeon.surgeon$dispatch("1940049358", new Object[]{this, aVar});
        } else {
            this.onItemAction = aVar;
        }
    }

    public /* synthetic */ CountrySelectView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    @Override // he1.a
    public void onItemClick(@NotNull String itemData) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2091115424")) {
            iSurgeon.surgeon$dispatch("2091115424", new Object[]{this, itemData});
            return;
        }
        kotlin.jvm.internal.i.f(itemData, "itemData");
        if (getMPopupWindow().isShowing()) {
            getMPopupWindow().dismiss();
        }
        if (kotlin.jvm.internal.i.a(this.e, itemData)) {
            return;
        }
        this.e = itemData;
        String lowerCase = itemData.toLowerCase();
        kotlin.jvm.internal.i.e(lowerCase, "this as java.lang.String).toLowerCase()");
        tg0.e eVarQ = tg0.e.q();
        String str = this.e;
        kotlin.jvm.internal.i.c(str);
        String upperCase = str.toUpperCase();
        kotlin.jvm.internal.i.e(upperCase, "this as java.lang.String).toUpperCase()");
        String strN = eVarQ.n(getContext(), upperCase);
        r0 r0Var = this.a;
        r0Var.b.setText(strN);
        String strConcat = "national_".concat(lowerCase);
        Context context = getContext();
        Drawable drawableA = context != null ? id1.a.a(context, strConcat) : null;
        if (drawableA != null) {
            r0Var.a.setImageDrawable(drawableA);
        }
        he1.a<String> aVar = this.onItemAction;
        if (aVar != null) {
            aVar.onItemClick(itemData);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CountrySelectView(@NotNull final Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.i.f(context, "context");
        r0 r0VarA = r0.a(LayoutInflater.from(context), this);
        kotlin.jvm.internal.i.e(r0VarA, "inflate(LayoutInflater.from(context), this, true)");
        this.a = r0VarA;
        this.focusBg = kotlin.f.b(new kv1.a<Drawable>() { // from class: com.aliexpress.w.library.widget.CountrySelectView$focusBg$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final Drawable m33invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "1360638523") ? (Drawable) iSurgeon.surgeon$dispatch("1360638523", new Object[]{this}) : context.getResources().getDrawable(2131233085, null);
            }
        });
        this.normalBg = kotlin.f.b(new kv1.a<Drawable>() { // from class: com.aliexpress.w.library.widget.CountrySelectView$normalBg$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final Drawable m36invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-1542153082") ? (Drawable) iSurgeon.surgeon$dispatch("-1542153082", new Object[]{this}) : context.getResources().getDrawable(2131233083, null);
            }
        });
        this.unEnableBg = kotlin.f.b(new kv1.a<Drawable>() { // from class: com.aliexpress.w.library.widget.CountrySelectView$unEnableBg$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final Drawable m37invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-1289508261") ? (Drawable) iSurgeon.surgeon$dispatch("-1289508261", new Object[]{this}) : context.getResources().getDrawable(2131233084, null);
            }
        });
        setOnClickListener(new a());
        this.mAdapter = kotlin.f.b(new kv1.a<td1.d>() { // from class: com.aliexpress.w.library.widget.CountrySelectView$mAdapter$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            @NotNull
            public final td1.d invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "1506858781") ? (td1.d) iSurgeon.surgeon$dispatch("1506858781", new Object[]{this}) : new td1.d(this.this$0);
            }
        });
        this.mPopupWindow = kotlin.f.b(new kv1.a<e<td1.e>>() { // from class: com.aliexpress.w.library.widget.CountrySelectView$mPopupWindow$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final e<td1.e> m35invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "71402881")) {
                    return (e) iSurgeon.surgeon$dispatch("71402881", new Object[]{this});
                }
                e<td1.e> eVar = new e<>(context, this.getMAdapter());
                CountrySelectView countrySelectView = this;
                eVar.setWidth(-1);
                eVar.setHeight(-2);
                eVar.setOnDismissListener(countrySelectView);
                eVar.setBackgroundDrawable(new ColorDrawable(0));
                return eVar;
            }
        });
    }
}
