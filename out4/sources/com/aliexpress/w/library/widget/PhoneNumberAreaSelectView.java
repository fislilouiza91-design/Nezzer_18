package com.aliexpress.w.library.widget;

import android.content.Context;
import android.content.res.Resources;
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
import hd1.g1;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u00022\u00020\u0004B\u001d\b\u0007\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ)\u0010\u000f\u001a\u00020\u000e2\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001a\u0010\u001bR#\u0010\"\u001a\n \u001d*\u0004\u0018\u00010\u001c0\u001c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R#\u0010%\u001a\n \u001d*\u0004\u0018\u00010\u001c0\u001c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b#\u0010\u001f\u001a\u0004\b$\u0010!R#\u0010(\u001a\n \u001d*\u0004\u0018\u00010\u001c0\u001c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b&\u0010\u001f\u001a\u0004\b'\u0010!R*\u00100\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010)8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R*\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\u001b\u0010;\u001a\u0002078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b8\u0010\u001f\u001a\u0004\b9\u0010:R!\u0010A\u001a\b\u0012\u0004\u0012\u00020=0<8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b>\u0010\u001f\u001a\u0004\b?\u0010@¨\u0006B"}, d2 = {"Lcom/aliexpress/w/library/widget/PhoneNumberAreaSelectView;", "Landroid/widget/FrameLayout;", "Lhe1/a;", "", "Landroid/widget/PopupWindow$OnDismissListener;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "data", "selectKey", "Lkotlin/l;", "setData", "(Ljava/util/List;Ljava/lang/String;)V", "", "enable", "setEnable", "(Z)V", "itemData", "onItemClick", "(Ljava/lang/String;)V", "getText", "()Ljava/lang/String;", "onDismiss", "()V", "Landroid/graphics/drawable/Drawable;", "kotlin.jvm.PlatformType", "e", "Lkotlin/e;", "getFocusBg", "()Landroid/graphics/drawable/Drawable;", "focusBg", "f", "getNormalBg", "normalBg", "g", "getUnEnable", "unEnable", "Lkotlin/Function0;", "h", "Lkv1/a;", "getOnClick", "()Lkv1/a;", "setOnClick", "(Lkv1/a;)V", "onClick", "i", "Lhe1/a;", "getOnItemClick", "()Lhe1/a;", "setOnItemClick", "(Lhe1/a;)V", "Ltd1/a;", "j", "getAdapter", "()Ltd1/a;", "adapter", "Lcom/aliexpress/w/library/widget/e;", "Ltd1/b;", "k", "getMPopupWindow", "()Lcom/aliexpress/w/library/widget/e;", "mPopupWindow", "module-w_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class PhoneNumberAreaSelectView extends FrameLayout implements he1.a<String>, PopupWindow.OnDismissListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Nullable
    public String a;
    public boolean b;

    @Nullable
    public List<String> c;

    @NotNull
    public final g1 d;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final kotlin.e focusBg;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final kotlin.e normalBg;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final kotlin.e unEnable;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @Nullable
    public kv1.a<kotlin.l> onClick;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @Nullable
    public he1.a<String> onItemClick;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final kotlin.e adapter;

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
            if (InstrumentAPI.support(iSurgeon, "-1150876157")) {
                iSurgeon.surgeon$dispatch("-1150876157", new Object[]{this, view});
                return;
            }
            PhoneNumberAreaSelectView phoneNumberAreaSelectView = PhoneNumberAreaSelectView.this;
            kv1.a<kotlin.l> onClick = phoneNumberAreaSelectView.getOnClick();
            if (onClick != null) {
                onClick.invoke();
            }
            if (phoneNumberAreaSelectView.b) {
                return;
            }
            phoneNumberAreaSelectView.b = true;
            PhoneNumberAreaSelectView.access$showDialog(phoneNumberAreaSelectView);
            phoneNumberAreaSelectView.a();
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    @JvmOverloads
    public PhoneNumberAreaSelectView(@NotNull Context context) {
        kotlin.jvm.internal.i.f(context, "context");
        AttributeSet attributeSet = null;
        this(context, attributeSet, 2, attributeSet);
    }

    public static final void access$showDialog(PhoneNumberAreaSelectView phoneNumberAreaSelectView) {
        phoneNumberAreaSelectView.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1498449899")) {
            iSurgeon.surgeon$dispatch("1498449899", new Object[]{phoneNumberAreaSelectView});
            return;
        }
        List<String> list = phoneNumberAreaSelectView.c;
        if (list == null || list.isEmpty() || TextUtils.isEmpty(phoneNumberAreaSelectView.a)) {
            return;
        }
        td1.a adapter = phoneNumberAreaSelectView.getAdapter();
        List<String> list2 = phoneNumberAreaSelectView.c;
        kotlin.jvm.internal.i.c(list2);
        String str = phoneNumberAreaSelectView.a;
        kotlin.jvm.internal.i.c(str);
        adapter.q(list2, str);
        phoneNumberAreaSelectView.getMPopupWindow().showAsDropDown(phoneNumberAreaSelectView);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final td1.a getAdapter() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1251537867") ? (td1.a) iSurgeon.surgeon$dispatch("1251537867", new Object[]{this}) : (td1.a) this.adapter.getValue();
    }

    private final Drawable getFocusBg() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1305044783") ? (Drawable) iSurgeon.surgeon$dispatch("-1305044783", new Object[]{this}) : (Drawable) this.focusBg.getValue();
    }

    private final e<td1.b> getMPopupWindow() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1539722981") ? (e) iSurgeon.surgeon$dispatch("1539722981", new Object[]{this}) : (e) this.mPopupWindow.getValue();
    }

    private final Drawable getNormalBg() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1262796446") ? (Drawable) iSurgeon.surgeon$dispatch("-1262796446", new Object[]{this}) : (Drawable) this.normalBg.getValue();
    }

    private final Drawable getUnEnable() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "146288466") ? (Drawable) iSurgeon.surgeon$dispatch("146288466", new Object[]{this}) : (Drawable) this.unEnable.getValue();
    }

    public static /* synthetic */ void setData$default(PhoneNumberAreaSelectView phoneNumberAreaSelectView, List list, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        phoneNumberAreaSelectView.setData(list, str);
    }

    public final void a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "114374605")) {
            iSurgeon.surgeon$dispatch("114374605", new Object[]{this});
            return;
        }
        boolean z = this.b;
        g1 g1Var = this.d;
        if (z) {
            setBackground(getFocusBg());
            g1Var.b.setText(getContext().getResources().getString(2131888250));
        } else {
            setBackground(getNormalBg());
            g1Var.b.setText(getContext().getResources().getString(2131888233));
        }
    }

    @Nullable
    public final kv1.a<kotlin.l> getOnClick() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1147230592") ? (kv1.a) iSurgeon.surgeon$dispatch("1147230592", new Object[]{this}) : this.onClick;
    }

    @Nullable
    public final he1.a<String> getOnItemClick() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2032623280") ? (he1.a) iSurgeon.surgeon$dispatch("-2032623280", new Object[]{this}) : this.onItemClick;
    }

    @NotNull
    public final String getText() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1494436329")) {
            return (String) iSurgeon.surgeon$dispatch("1494436329", new Object[]{this});
        }
        String str = this.a;
        return str == null ? "" : str;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1105310543")) {
            iSurgeon.surgeon$dispatch("1105310543", new Object[]{this});
        } else {
            this.b = false;
            a();
        }
    }

    public final void setData(@Nullable List<String> data, @Nullable String selectKey) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-210206103")) {
            iSurgeon.surgeon$dispatch("-210206103", new Object[]{this, data, selectKey});
            return;
        }
        if (data == null) {
            return;
        }
        if (selectKey != null) {
            Iterator<String> it = data.iterator();
            while (it.hasNext()) {
                if (kotlin.jvm.internal.i.a(it.next(), selectKey)) {
                }
            }
            return;
        }
        if (data.isEmpty()) {
            return;
        }
        if (selectKey == null) {
            selectKey = data.get(0);
        }
        this.a = selectKey;
        int size = data.size();
        g1 g1Var = this.d;
        if (size == 1) {
            g1Var.a.setTextColor(androidx.core.content.res.a.b(getResources(), 2131100724, (Resources.Theme) null));
            g1Var.b.setVisibility(8);
            setEnabled(false);
        } else {
            setEnabled(true);
            this.c = data;
            g1Var.a.setTextColor(androidx.core.content.res.a.b(getResources(), 2131100727, (Resources.Theme) null));
            g1Var.b.setVisibility(0);
        }
        g1Var.a.setText("+" + this.a);
    }

    public final void setEnable(boolean enable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1127664321")) {
            iSurgeon.surgeon$dispatch("-1127664321", new Object[]{this, Boolean.valueOf(enable)});
            return;
        }
        g1 g1Var = this.d;
        if (!enable) {
            setBackground(getUnEnable());
            setEnabled(false);
            g1Var.a.setTextColor(androidx.core.content.res.a.b(getResources(), 2131100724, (Resources.Theme) null));
            return;
        }
        setBackground(getNormalBg());
        List<String> list = this.c;
        if (list != null) {
            kotlin.jvm.internal.i.c(list);
            if (list.size() > 1) {
                setEnabled(true);
                g1Var.a.setTextColor(androidx.core.content.res.a.b(getResources(), 2131100727, (Resources.Theme) null));
            }
        }
    }

    public final void setOnClick(@Nullable kv1.a<kotlin.l> aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1018963088")) {
            iSurgeon.surgeon$dispatch("1018963088", new Object[]{this, aVar});
        } else {
            this.onClick = aVar;
        }
    }

    public final void setOnItemClick(@Nullable he1.a<String> aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1079218252")) {
            iSurgeon.surgeon$dispatch("-1079218252", new Object[]{this, aVar});
        } else {
            this.onItemClick = aVar;
        }
    }

    public /* synthetic */ PhoneNumberAreaSelectView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    @Override // he1.a
    public void onItemClick(@NotNull String itemData) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2018728846")) {
            iSurgeon.surgeon$dispatch("2018728846", new Object[]{this, itemData});
            return;
        }
        kotlin.jvm.internal.i.f(itemData, "itemData");
        if (kotlin.jvm.internal.i.a(this.a, itemData)) {
            return;
        }
        he1.a<String> aVar = this.onItemClick;
        if (aVar != null) {
            aVar.onItemClick(itemData);
        }
        this.d.a.setText("+".concat(itemData));
        this.a = itemData;
        if (getMPopupWindow().isShowing()) {
            getMPopupWindow().dismiss();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PhoneNumberAreaSelectView(@NotNull final Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.i.f(context, "context");
        g1 g1VarA = g1.a(LayoutInflater.from(context), this);
        kotlin.jvm.internal.i.e(g1VarA, "inflate(LayoutInflater.from(context),this,true)");
        this.d = g1VarA;
        this.focusBg = kotlin.f.b(new kv1.a<Drawable>() { // from class: com.aliexpress.w.library.widget.PhoneNumberAreaSelectView$focusBg$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final Drawable m42invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-673029207") ? (Drawable) iSurgeon.surgeon$dispatch("-673029207", new Object[]{this}) : context.getResources().getDrawable(2131233085, null);
            }
        });
        this.normalBg = kotlin.f.b(new kv1.a<Drawable>() { // from class: com.aliexpress.w.library.widget.PhoneNumberAreaSelectView$normalBg$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final Drawable m44invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-161343272") ? (Drawable) iSurgeon.surgeon$dispatch("-161343272", new Object[]{this}) : context.getResources().getDrawable(2131233083, null);
            }
        });
        this.unEnable = kotlin.f.b(new kv1.a<Drawable>() { // from class: com.aliexpress.w.library.widget.PhoneNumberAreaSelectView$unEnable$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final Drawable m45invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-817734968") ? (Drawable) iSurgeon.surgeon$dispatch("-817734968", new Object[]{this}) : context.getResources().getDrawable(2131233084, null);
            }
        });
        a aVar = new a();
        this.adapter = kotlin.f.b(new kv1.a<td1.a>() { // from class: com.aliexpress.w.library.widget.PhoneNumberAreaSelectView$adapter$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            @NotNull
            public final td1.a invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                return InstrumentAPI.support(iSurgeon, "-2076796813") ? (td1.a) iSurgeon.surgeon$dispatch("-2076796813", new Object[]{this}) : new td1.a(this.this$0);
            }
        });
        this.mPopupWindow = kotlin.f.b(new kv1.a<e<td1.b>>() { // from class: com.aliexpress.w.library.widget.PhoneNumberAreaSelectView$mPopupWindow$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final e<td1.b> m43invoke() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-2105461777")) {
                    return (e) iSurgeon.surgeon$dispatch("-2105461777", new Object[]{this});
                }
                e<td1.b> eVar = new e<>(context, this.getAdapter());
                PhoneNumberAreaSelectView phoneNumberAreaSelectView = this;
                eVar.setWidth(-1);
                eVar.setHeight(-2);
                eVar.setOnDismissListener(phoneNumberAreaSelectView);
                eVar.setBackgroundDrawable(new ColorDrawable(0));
                return eVar;
            }
        });
        setOnClickListener(aVar);
    }
}
