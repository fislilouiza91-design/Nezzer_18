package com.aliexpress.component.ahe.view.widgets;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatButton;
import androidx.core.content.ContextCompat;
import com.alibaba.aliexpresshd.push.o;
import com.alibaba.felin.optional.dialog.MaterialDialog;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.common.util.ToastUtil;
import com.aliexpress.module.home.debug.v;
import com.google.android.material.textview.MaterialTextView;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Ref;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 >2\u00020\u0001:\u0002,?B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0012\u0010\u0011J\u001f\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0015\u0010\u0016J7\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001f\u0010\rJ\u0015\u0010!\u001a\u00020\u000b2\u0006\u0010 \u001a\u00020\u0006¢\u0006\u0004\b!\u0010\rJ\u0015\u0010!\u001a\u00020\u000b2\u0006\u0010 \u001a\u00020\"¢\u0006\u0004\b!\u0010#J\u0015\u0010%\u001a\u00020\u000b2\u0006\u0010$\u001a\u00020\u0006¢\u0006\u0004\b%\u0010\rJ\u0015\u0010'\u001a\u00020\u000b2\u0006\u0010&\u001a\u00020\"¢\u0006\u0004\b'\u0010#J\u001d\u0010*\u001a\u00020\u000b2\u0006\u0010(\u001a\u00020\u00062\u0006\u0010)\u001a\u00020\u0006¢\u0006\u0004\b*\u0010\u0016R\"\u00102\u001a\u00020+8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R$\u0010:\u001a\u0004\u0018\u0001038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\u0015\u0010=\u001a\u00020\u0006*\u00020+8F¢\u0006\u0006\u001a\u0004\b;\u0010<¨\u0006@"}, d2 = {"Lcom/aliexpress/component/ahe/view/widgets/ShopCounterView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", InitSecurityBridge.BLANK_STRING, "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "quantity", "Lkotlin/l;", "setQuantity", "(I)V", InitSecurityBridge.BLANK_STRING, "enable", "setMinusEditable", "(Z)V", "setPlusEditable", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "(II)V", "changed", "left", "top", "right", "bottom", "onLayout", "(ZIIII)V", "color", "setBackgroundColor", "radius", "setCornerRadius", InitSecurityBridge.BLANK_STRING, "(F)V", "borderColor", "setBorderColor", "borderWidth", "setBorderWidth", "quantityMin", "quantityMax", "setMinMaxQuantity", InitSecurityBridge.BLANK_STRING, "a", "Ljava/lang/String;", "getMaxLimitTip", "()Ljava/lang/String;", "setMaxLimitTip", "(Ljava/lang/String;)V", "maxLimitTip", "Lcom/aliexpress/component/ahe/view/widgets/ShopCounterView$b;", "k", "Lcom/aliexpress/component/ahe/view/widgets/ShopCounterView$b;", "getQuantityListener", "()Lcom/aliexpress/component/ahe/view/widgets/ShopCounterView$b;", "setQuantityListener", "(Lcom/aliexpress/component/ahe/view/widgets/ShopCounterView$b;)V", "quantityListener", "getToSafeInt", "(Ljava/lang/String;)I", "toSafeInt", "Companion", "b", "component_ahe_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class ShopCounterView extends LinearLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public String maxLimitTip;
    public int b;
    public int c;
    public int d;
    public int e;
    public final boolean f;

    @NotNull
    public final com.alibaba.aliexpress.res.widget.rounded.a g;

    @NotNull
    public final AppCompatButton h;

    @NotNull
    public final AppCompatButton i;

    @NotNull
    public final TextView j;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @Nullable
    public b quantityListener;

    @Nullable
    public final Drawable l;

    @Nullable
    public final Drawable m;

    @Nullable
    public final Drawable n;

    @Nullable
    public final Drawable o;
    public boolean p;
    public boolean q;

    /* JADX INFO: renamed from: com.aliexpress.component.ahe.view.widgets.ShopCounterView$a, reason: from kotlin metadata */
    public static final class Companion {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public static final boolean a(Companion companion) {
            companion.getClass();
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1241066810") ? ((Boolean) iSurgeon.surgeon$dispatch("1241066810", new Object[]{companion})).booleanValue() : o.b("ae_cart_counter", "talkback", "true");
        }
    }

    public interface b {
        void onDelete();

        void onQuantityChanged(int i, @NotNull String str);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ShopCounterView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        kotlin.jvm.internal.i.f(context, "context");
    }

    public static void a(ShopCounterView shopCounterView, Context context, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1441399393")) {
            iSurgeon.surgeon$dispatch("1441399393", new Object[]{shopCounterView, context, view});
            return;
        }
        if (!shopCounterView.p) {
            if (shopCounterView.getMaxLimitTip().length() > 0) {
                ToastUtil.b(context, 0, shopCounterView.getMaxLimitTip());
                return;
            }
            return;
        }
        int i = shopCounterView.b + 1;
        if (i > shopCounterView.c) {
            if (shopCounterView.getMaxLimitTip().length() > 0) {
                ToastUtil.b(context, 0, shopCounterView.getMaxLimitTip());
            }
        } else {
            shopCounterView.b = i;
            shopCounterView.j.setText(String.valueOf(i));
            b quantityListener = shopCounterView.getQuantityListener();
            if (quantityListener == null) {
                return;
            }
            quantityListener.onQuantityChanged(shopCounterView.b, "plus");
        }
    }

    public static void b(Activity activity, EditText editText, DialogInterface dialogInterface) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "638907835")) {
            iSurgeon.surgeon$dispatch("638907835", new Object[]{activity, editText, dialogInterface});
        } else {
            com.aliexpress.service.utils.a.m(activity, editText);
        }
    }

    public static void c(ShopCounterView shopCounterView, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1637987142")) {
            iSurgeon.surgeon$dispatch("-1637987142", new Object[]{shopCounterView, view});
            return;
        }
        if (shopCounterView.q) {
            int i = shopCounterView.b;
            if (i - 1 <= shopCounterView.e) {
                b quantityListener = shopCounterView.getQuantityListener();
                if (quantityListener == null) {
                    return;
                }
                quantityListener.onDelete();
                return;
            }
            int i2 = i - 1;
            shopCounterView.b = i2;
            shopCounterView.j.setText(String.valueOf(i2));
            b quantityListener2 = shopCounterView.getQuantityListener();
            if (quantityListener2 == null) {
                return;
            }
            quantityListener2.onQuantityChanged(shopCounterView.b, "minus");
        }
    }

    public static void d(DialogInterface dialogInterface, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1891769878")) {
            iSurgeon.surgeon$dispatch("-1891769878", new Object[]{dialogInterface, Integer.valueOf(i)});
            return;
        }
        if (dialogInterface == null) {
            return;
        }
        try {
            dialogInterface.dismiss();
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    public static void e(EditText editText, ShopCounterView shopCounterView, DialogInterface dialogInterface, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1029616942")) {
            iSurgeon.surgeon$dispatch("-1029616942", new Object[]{editText, shopCounterView, dialogInterface, Integer.valueOf(i)});
            return;
        }
        if (dialogInterface == null) {
            return;
        }
        String string = editText.getText().toString();
        if (string == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.CharSequence");
        }
        String string2 = w.X(string).toString();
        if (string2.length() > 0) {
            if (shopCounterView.getToSafeInt(string2) < shopCounterView.d) {
                b quantityListener = shopCounterView.getQuantityListener();
                if (quantityListener != null) {
                    quantityListener.onDelete();
                }
            } else if (shopCounterView.getToSafeInt(string2) >= shopCounterView.d) {
                shopCounterView.j.setText(editText.getText().toString());
                shopCounterView.b = Integer.parseInt(editText.getText().toString());
                b quantityListener2 = shopCounterView.getQuantityListener();
                if (quantityListener2 != null) {
                    quantityListener2.onQuantityChanged(shopCounterView.getToSafeInt(editText.getText().toString()), "edit");
                }
            }
        }
        dialogInterface.dismiss();
    }

    public static void f(final ShopCounterView shopCounterView, View view) {
        final int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-854608167")) {
            iSurgeon.surgeon$dispatch("-854608167", new Object[]{shopCounterView, view});
            return;
        }
        if (shopCounterView.f) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-288526897")) {
                iSurgeon2.surgeon$dispatch("-288526897", new Object[]{shopCounterView});
                return;
            }
            final Activity activityF = kb0.a.c().f();
            if (activityF == null || activityF.isFinishing() || activityF.isDestroyed()) {
                return;
            }
            com.alibaba.felin.optional.dialog.b bVar = new com.alibaba.felin.optional.dialog.b(activityF);
            String string = activityF.getResources().getString(2131888819);
            MaterialDialog.b bVar2 = bVar.a;
            bVar2.b = string;
            bVar2.B = false;
            View viewInflate = LayoutInflater.from(activityF).inflate(2131560724, (ViewGroup) null);
            View viewFindViewById = viewInflate.findViewById(2131363279);
            kotlin.jvm.internal.i.e(viewFindViewById, "view.findViewById(R.id.et_dialog_quantity)");
            final EditText editText = (EditText) viewFindViewById;
            View viewFindViewById2 = viewInflate.findViewById(2131367582);
            kotlin.jvm.internal.i.e(viewFindViewById2, "view.findViewById(R.id.tv_max_limit_tip)");
            TextView textView = (TextView) viewFindViewById2;
            TextView textView2 = shopCounterView.j;
            editText.setText(textView2.getText());
            if (textView2.getText() != null) {
                editText.setSelection(editText.getText().length());
            }
            editText.addTextChangedListener(new m(new Ref.BooleanRef(), textView, shopCounterView, editText));
            bVar.d(2131887146, new j());
            try {
                bVar.f(2131889876, new DialogInterface.OnClickListener() { // from class: com.aliexpress.component.ahe.view.widgets.k
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i2) {
                        switch (i) {
                            case 0:
                                ShopCounterView.e((EditText) editText, (ShopCounterView) shopCounterView, dialogInterface, i2);
                                break;
                            default:
                                v.q(i2, (Activity) editText, dialogInterface, (String) shopCounterView);
                                break;
                        }
                    }
                });
                Result.constructor-impl(bVar);
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
            }
            bVar.h(viewInflate);
            MaterialDialog materialDialogA = bVar.a();
            try {
                com.aliexpress.service.utils.a.w(materialDialogA);
                materialDialogA.show();
                materialDialogA.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.aliexpress.component.ahe.view.widgets.l
                    @Override // android.content.DialogInterface.OnDismissListener
                    public final void onDismiss(DialogInterface dialogInterface) {
                        ShopCounterView.b(activityF, editText, dialogInterface);
                    }
                });
                Result.constructor-impl(kotlin.l.a);
            } catch (Throwable th2) {
                Result.constructor-impl(kotlin.g.a(th2));
            }
        }
    }

    public void _$_clearFindViewByIdCache() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "402614042")) {
            iSurgeon.surgeon$dispatch("402614042", new Object[]{this});
        }
    }

    @NotNull
    public final String getMaxLimitTip() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1786142083") ? (String) iSurgeon.surgeon$dispatch("-1786142083", new Object[]{this}) : this.maxLimitTip;
    }

    @Nullable
    public final b getQuantityListener() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2145672328") ? (b) iSurgeon.surgeon$dispatch("2145672328", new Object[]{this}) : this.quantityListener;
    }

    public final int getToSafeInt(@NotNull String str) {
        Object obj;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1196803613")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1196803613", new Object[]{this, str})).intValue();
        }
        kotlin.jvm.internal.i.f(str, "<this>");
        try {
            obj = Result.constructor-impl(Integer.valueOf(Integer.parseInt(str)));
        } catch (Throwable th) {
            obj = Result.constructor-impl(kotlin.g.a(th));
        }
        if (Result.exceptionOrNull-impl(obj) != null) {
            obj = 1;
        }
        return ((Number) obj).intValue();
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean changed, int left, int top, int right, int bottom) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "545419692")) {
            iSurgeon.surgeon$dispatch("545419692", new Object[]{this, Boolean.valueOf(changed), Integer.valueOf(left), Integer.valueOf(top), Integer.valueOf(right), Integer.valueOf(bottom)});
            return;
        }
        super.onLayout(changed, left, top, right, bottom);
        com.alibaba.aliexpress.res.widget.rounded.a aVar = this.g;
        if (aVar.r) {
            aVar.c(getHeight() / 2.0f);
        } else {
            aVar.b();
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1986128390")) {
            iSurgeon.surgeon$dispatch("-1986128390", new Object[]{this, Integer.valueOf(widthMeasureSpec), Integer.valueOf(heightMeasureSpec)});
            return;
        }
        if (!this.g.s || getWidth() <= 0 || getHeight() <= 0) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.max(getWidth(), getHeight()), 1073741824);
            super.onMeasure(iMakeMeasureSpec, iMakeMeasureSpec);
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int color) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1920087365")) {
            iSurgeon.surgeon$dispatch("1920087365", new Object[]{this, Integer.valueOf(color)});
        } else {
            this.g.a(color);
        }
    }

    public final void setBorderColor(int borderColor) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1795832569")) {
            iSurgeon.surgeon$dispatch("-1795832569", new Object[]{this, Integer.valueOf(borderColor)});
            return;
        }
        com.alibaba.aliexpress.res.widget.rounded.a aVar = this.g;
        aVar.o = borderColor;
        aVar.b();
    }

    public final void setBorderWidth(float borderWidth) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "466669223")) {
            iSurgeon.surgeon$dispatch("466669223", new Object[]{this, Float.valueOf(borderWidth)});
            return;
        }
        com.alibaba.aliexpress.res.widget.rounded.a aVar = this.g;
        aVar.n = (int) ((borderWidth * aVar.b.getResources().getDisplayMetrics().density) + 0.5f);
        aVar.b();
    }

    public final void setCornerRadius(int radius) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-37446029")) {
            iSurgeon.surgeon$dispatch("-37446029", new Object[]{this, Integer.valueOf(radius)});
        } else {
            this.g.c(radius);
        }
    }

    public final void setMaxLimitTip(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1835780967")) {
            iSurgeon.surgeon$dispatch("-1835780967", new Object[]{this, str});
        } else {
            kotlin.jvm.internal.i.f(str, "<set-?>");
            this.maxLimitTip = str;
        }
    }

    public final void setMinMaxQuantity(int quantityMin, int quantityMax) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1401785114")) {
            iSurgeon.surgeon$dispatch("1401785114", new Object[]{this, Integer.valueOf(quantityMin), Integer.valueOf(quantityMax)});
            return;
        }
        this.d = quantityMin;
        this.e = quantityMin - 1;
        this.c = quantityMax;
    }

    public final void setMinusEditable(boolean enable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "947677749")) {
            iSurgeon.surgeon$dispatch("947677749", new Object[]{this, Boolean.valueOf(enable)});
        } else {
            this.q = enable;
            this.h.setBackground(enable ? this.l : this.m);
        }
    }

    public final void setPlusEditable(boolean enable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-777369189")) {
            iSurgeon.surgeon$dispatch("-777369189", new Object[]{this, Boolean.valueOf(enable)});
        } else {
            this.p = enable;
            this.i.setBackground(enable ? this.n : this.o);
        }
    }

    public final void setQuantity(int quantity) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1800517815")) {
            iSurgeon.surgeon$dispatch("1800517815", new Object[]{this, Integer.valueOf(quantity)});
        } else {
            this.b = quantity;
            this.j.setText(String.valueOf(quantity));
        }
    }

    public final void setQuantityListener(@Nullable b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1046391460")) {
            iSurgeon.surgeon$dispatch("-1046391460", new Object[]{this, bVar});
        } else {
            this.quantityListener = bVar;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ShopCounterView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        kotlin.jvm.internal.i.f(context, "context");
    }

    public final void setCornerRadius(float radius) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-37448912")) {
            iSurgeon.surgeon$dispatch("-37448912", new Object[]{this, Float.valueOf(radius)});
        } else {
            this.g.c(radius);
        }
    }

    public /* synthetic */ ShopCounterView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ShopCounterView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        final Context context2;
        MaterialTextView textView;
        super(context, attributeSet, i);
        int i2 = 0;
        kotlin.jvm.internal.i.f(context, "context");
        this.maxLimitTip = InitSecurityBridge.BLANK_STRING;
        this.b = 1;
        this.c = 1;
        this.d = 1;
        this.f = true;
        com.alibaba.aliexpress.res.widget.rounded.a aVar = new com.alibaba.aliexpress.res.widget.rounded.a(context, this, attributeSet);
        this.g = aVar;
        View appCompatButton = new AppCompatButton(context);
        this.h = appCompatButton;
        View appCompatButton2 = new AppCompatButton(context);
        this.i = appCompatButton2;
        if (Companion.a(INSTANCE)) {
            context2 = context;
            textView = new ActionTextView(context2, null, 0, 0, 14, null);
        } else {
            context2 = context;
            textView = new TextView(context2);
        }
        this.j = textView;
        Drawable drawableB = ContextCompat.c.b(context2, 2131233469);
        this.l = drawableB;
        this.m = ContextCompat.c.b(context2, 2131233468);
        Drawable drawableB2 = ContextCompat.c.b(context2, 2131233467);
        this.n = drawableB2;
        this.o = ContextCompat.c.b(context2, 2131233466);
        this.p = true;
        this.q = true;
        setOrientation(0);
        setGravity(16);
        aVar.r = true;
        aVar.b();
        appCompatButton.setBackground(drawableB2);
        addView(appCompatButton, new LinearLayout.LayoutParams(com.aliexpress.service.utils.a.a(context2, 24.0f), com.aliexpress.service.utils.a.a(context2, 24.0f)));
        textView.setBackgroundColor(0);
        textView.setMinWidth(com.aliexpress.service.utils.a.a(context2, 21.0f));
        textView.setGravity(17);
        textView.setTextColor(Color.parseColor("#191919"));
        textView.setTextSize(12.0f);
        textView.setTypeface(Typeface.DEFAULT_BOLD);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -1);
        layoutParams.weight = 1.0f;
        kotlin.l lVar = kotlin.l.a;
        addView((View) textView, (ViewGroup.LayoutParams) layoutParams);
        appCompatButton2.setBackground(drawableB);
        addView(appCompatButton2, new LinearLayout.LayoutParams(com.aliexpress.service.utils.a.a(context2, 24.0f), com.aliexpress.service.utils.a.a(context2, 24.0f)));
        appCompatButton2.setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.component.ahe.view.widgets.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ShopCounterView.a(this.a, context2, view);
            }
        });
        appCompatButton.setOnClickListener(new com.aliexpress.anc.recyclerview.a(this, 2));
        textView.setOnClickListener(new i(this, i2));
    }
}
