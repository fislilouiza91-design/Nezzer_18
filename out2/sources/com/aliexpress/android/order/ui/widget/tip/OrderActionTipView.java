package com.aliexpress.android.order.ui.widget.tip;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.n;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.order.types.OrderBottomActionButtonModel;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import kv1.a;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001bB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u001b\u0010\u0018\u001a\u00020\u000b2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0016¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001c"}, d2 = {"Lcom/aliexpress/android/order/ui/widget/tip/OrderActionTipView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/widget/ImageView;", "createIconView", "(Landroid/content/Context;)Landroid/widget/ImageView;", "Lcom/aliexpress/android/order/types/OrderBottomActionButtonModel$ActionTip;", "tip", "Lkotlin/l;", "setTip", "(Lcom/aliexpress/android/order/types/OrderBottomActionButtonModel$ActionTip;)V", InitSecurityBridge.BLANK_STRING, "px", "setAvailableWidth", "(I)V", InitSecurityBridge.BLANK_STRING, "isRtl", "setRtl", "(Z)V", "Lkotlin/Function0;", "listener", "setOnCloseListener", "(Lkv1/a;)V", "Companion", "a", "harness-order_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public class OrderActionTipView extends LinearLayout {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    @NotNull
    public final ImageView a;

    @NotNull
    public final TextView b;

    @NotNull
    public final TextView c;

    @NotNull
    public final ImageView d;

    @NotNull
    public final LinearLayout e;

    @Nullable
    public a<l> f;

    /* JADX INFO: renamed from: com.aliexpress.android.order.ui.widget.tip.OrderActionTipView$a, reason: from kotlin metadata */
    public static final class Companion {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public static final TextView a(Companion companion, Context context) {
            Object textView;
            companion.getClass();
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-113331421")) {
                return (TextView) iSurgeon.surgeon$dispatch("-113331421", new Object[]{companion, context});
            }
            try {
                textView = Result.constructor-impl(new TextView(context, null, 0, 2131952405));
            } catch (Throwable th) {
                textView = Result.constructor-impl(g.a(th));
            }
            if (Result.exceptionOrNull-impl(textView) != null) {
                textView = new TextView(context);
            }
            return (TextView) textView;
        }

        public static final void b(Companion companion, View view) {
            companion.getClass();
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2007207396")) {
                iSurgeon.surgeon$dispatch("-2007207396", new Object[]{companion, view});
            } else if (Build.VERSION.SDK_INT >= 29) {
                try {
                    Result.constructor-impl(View.class.getMethod("setForceDarkAllowed", Boolean.TYPE).invoke(view, Boolean.FALSE));
                } catch (Throwable th) {
                    Result.constructor-impl(g.a(th));
                }
            }
        }

        public static final Drawable c(Companion companion, OrderActionTipView orderActionTipView) {
            Object obj;
            companion.getClass();
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-2099035912")) {
                return (Drawable) iSurgeon.surgeon$dispatch("-2099035912", new Object[]{companion, orderActionTipView});
            }
            try {
                obj = Result.constructor-impl(orderActionTipView.getContext().getDrawable(2131233558));
            } catch (Throwable th) {
                obj = Result.constructor-impl(g.a(th));
            }
            if (Result.isFailure-impl(obj)) {
                obj = null;
            }
            Drawable drawable = (Drawable) obj;
            if (drawable != null) {
                return drawable;
            }
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(0);
            gradientDrawable.setCornerRadius(orderActionTipView.getResources().getDisplayMetrics().density * 6);
            gradientDrawable.setColor(-434562791);
            return gradientDrawable;
        }

        public static final int d(Companion companion, Context context, int i, int i2) {
            Object obj;
            companion.getClass();
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-336891139")) {
                return ((Integer) iSurgeon.surgeon$dispatch("-336891139", new Object[]{companion, context, Integer.valueOf(i), Integer.valueOf(i2)})).intValue();
            }
            try {
                obj = Result.constructor-impl(Integer.valueOf(n.a(i, context)));
            } catch (Throwable th) {
                obj = Result.constructor-impl(g.a(th));
            }
            Integer numValueOf = Integer.valueOf(i2);
            if (Result.isFailure-impl(obj)) {
                obj = numValueOf;
            }
            return ((Number) obj).intValue();
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        public static final String e(Companion companion, Context context, int i, String str) {
            Object obj;
            companion.getClass();
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "818995427")) {
                return (String) iSurgeon.surgeon$dispatch("818995427", new Object[]{companion, context, Integer.valueOf(i), str});
            }
            try {
                obj = Result.constructor-impl(context.getString(i));
            } catch (Throwable th) {
                obj = Result.constructor-impl(g.a(th));
            }
            Object obj2 = str;
            if (!Result.isFailure-impl(obj)) {
                obj2 = obj;
            }
            return (String) obj2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OrderActionTipView(@NotNull Context context) {
        super(context);
        i.f(context, "context");
        setId(2131362028);
        setOrientation(1);
        setClickable(true);
        setImportantForAccessibility(4);
        float f = getResources().getDisplayMetrics().density;
        int i = (int) (12 * f);
        int i2 = (int) (8 * f);
        Companion companion = INSTANCE;
        Companion.b(companion, this);
        Drawable drawableC = Companion.c(companion, this);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setBackground(drawableC);
        linearLayout.setPadding(i, i2, i, i2);
        linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        Companion.b(companion, linearLayout);
        this.e = linearLayout;
        ImageView imageViewCreateIconView = createIconView(context);
        imageViewCreateIconView.setId(2131362027);
        int i3 = (int) (16 * f);
        imageViewCreateIconView.setLayoutParams(new LinearLayout.LayoutParams(i3, i3));
        Companion.b(companion, imageViewCreateIconView);
        imageViewCreateIconView.setColorFilter(-1294336);
        this.a = imageViewCreateIconView;
        TextView textView = new TextView(context);
        textView.setId(2131362029);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, (int) (18.0f * f));
        int i4 = (int) (6 * f);
        layoutParams.setMarginStart(i4);
        layoutParams.setMarginEnd(i4);
        textView.setLayoutParams(layoutParams);
        Companion.b(companion, textView);
        textView.setTextColor(Companion.d(companion, context, 2131099820, -1));
        textView.setTextSize(1, 14.0f);
        textView.setIncludeFontPadding(false);
        textView.setMaxLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity(16);
        this.b = textView;
        TextView textViewA = Companion.a(companion, context);
        textViewA.setId(2131362026);
        textViewA.setLayoutParams(new LinearLayout.LayoutParams(i, i));
        Companion.b(companion, textViewA);
        textViewA.setTextSize(1, 12.0f);
        textViewA.setText(Companion.e(companion, context, 2131888426, "✕"));
        textViewA.setGravity(17);
        textViewA.setTextColor(Companion.d(companion, context, 2131099819, -7434079));
        textViewA.setContentDescription(Companion.e(companion, context, 2131886714, "Close tip"));
        textViewA.setOnClickListener(new com.aliexpress.android.aeaicart.ui.widget.combineorder.a(this, 3));
        this.c = textViewA;
        ImageView imageView = new ImageView(context);
        imageView.setId(2131362025);
        try {
            imageView.setImageResource(2131233557);
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams((int) (10 * f), (int) (5 * f));
        layoutParams2.topMargin = (int) (0 * f);
        layoutParams2.rightMargin = i;
        layoutParams2.gravity = 5;
        imageView.setLayoutParams(layoutParams2);
        Companion.b(INSTANCE, imageView);
        this.d = imageView;
        this.e.addView(this.a);
        this.e.addView(this.b);
        this.e.addView(this.c);
        addView(this.e);
        addView(imageView);
    }

    public static void a(OrderActionTipView orderActionTipView, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "10389201")) {
            iSurgeon.surgeon$dispatch("10389201", new Object[]{orderActionTipView, view});
            return;
        }
        a<l> aVar = orderActionTipView.f;
        if (aVar != null) {
            aVar.invoke();
        }
    }

    @NotNull
    public ImageView createIconView(@NotNull Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "251891845")) {
            return (ImageView) iSurgeon.surgeon$dispatch("251891845", new Object[]{this, context});
        }
        i.f(context, "context");
        return new RemoteImageView(context);
    }

    public final void setAvailableWidth(int px2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-711988529")) {
            iSurgeon.surgeon$dispatch("-711988529", new Object[]{this, Integer.valueOf(px2)});
            return;
        }
        float f = getResources().getDisplayMetrics().density;
        LinearLayout linearLayout = this.e;
        int paddingRight = px2 - ((((int) (6 * f)) * 2) + (((linearLayout.getPaddingRight() + linearLayout.getPaddingLeft()) + ((int) (16 * f))) + ((int) (12 * f))));
        this.b.setMaxWidth(paddingRight >= 0 ? paddingRight : 0);
    }

    public final void setOnCloseListener(@NotNull a<l> listener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1931872563")) {
            iSurgeon.surgeon$dispatch("1931872563", new Object[]{this, listener});
        } else {
            i.f(listener, "listener");
            this.f = listener;
        }
    }

    public final void setRtl(boolean isRtl) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-946333883")) {
            iSurgeon.surgeon$dispatch("-946333883", new Object[]{this, Boolean.valueOf(isRtl)});
            return;
        }
        int i = (int) (12 * getResources().getDisplayMetrics().density);
        this.e.setLayoutDirection(isRtl ? 1 : 0);
        ImageView imageView = this.d;
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        i.d(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
        layoutParams2.gravity = isRtl ? 3 : 5;
        layoutParams2.leftMargin = isRtl ? i : 0;
        layoutParams2.rightMargin = isRtl ? 0 : i;
        imageView.setLayoutParams(layoutParams2);
        requestLayout();
    }

    public final void setTip(@NotNull OrderBottomActionButtonModel.ActionTip tip) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "844010196")) {
            iSurgeon.surgeon$dispatch("844010196", new Object[]{this, tip});
            return;
        }
        i.f(tip, "tip");
        TextView textView = this.b;
        textView.setText(tip.getText());
        textView.setContentDescription(tip.getText());
        RemoteImageView remoteImageView = this.a;
        if (remoteImageView instanceof RemoteImageView) {
            remoteImageView.load(tip.getIcon());
        }
    }
}
