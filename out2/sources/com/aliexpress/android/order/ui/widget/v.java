package com.aliexpress.android.order.ui.widget;

import android.R;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.placeorder.types.ordertotal.CssStyle;
import kotlin.Metadata;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/aliexpress/android/order/ui/widget/v;", "Landroidx/fragment/app/n;", "<init>", "()V", "harness-order_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public abstract class v extends androidx.fragment.app.n {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static void E2(v vVar, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1728194435")) {
            iSurgeon.surgeon$dispatch("-1728194435", new Object[]{vVar, view});
        } else {
            vVar.F2();
        }
    }

    public final void F2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1435466711")) {
            iSurgeon.surgeon$dispatch("-1435466711", new Object[]{this});
            return;
        }
        try {
            if (isAdded()) {
                dismissAllowingStateLoss();
            }
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
    }

    public final int G2(Context context, int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "177130016") ? ((Integer) iSurgeon.surgeon$dispatch("177130016", new Object[]{this, context, Integer.valueOf(i)})).intValue() : (int) ((i * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    @Nullable
    public abstract View H2(@NotNull Context context);

    public int I2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-638020045")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-638020045", new Object[]{this})).intValue();
        }
        return 8388627;
    }

    @Nullable
    public CharSequence J2() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "998981867")) {
            return (CharSequence) iSurgeon.surgeon$dispatch("998981867", new Object[]{this});
        }
        return null;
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
    @NotNull
    public Dialog onCreateDialog(@Nullable Bundle bundle) {
        View view;
        ScrollView scrollView;
        View view2;
        int dimensionPixelSize;
        View view3;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-152040394")) {
            return (Dialog) iSurgeon.surgeon$dispatch("-152040394", new Object[]{this, bundle});
        }
        final Context contextRequireContext = requireContext();
        kotlin.jvm.internal.i.e(contextRequireContext, "requireContext()");
        Dialog dialog = new Dialog(contextRequireContext);
        dialog.requestWindowFeature(1);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-891460045")) {
            view3 = (View) iSurgeon2.surgeon$dispatch("-891460045", new Object[]{this, contextRequireContext});
        } else {
            LinearLayout linearLayout = new LinearLayout(contextRequireContext);
            linearLayout.setOrientation(1);
            linearLayout.setBackgroundResource(2131230896);
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-2130489561")) {
                view = (View) iSurgeon3.surgeon$dispatch("-2130489561", new Object[]{this, contextRequireContext});
            } else {
                LinearLayout linearLayout2 = new LinearLayout(contextRequireContext);
                linearLayout2.setOrientation(0);
                linearLayout2.setGravity(16);
                linearLayout2.setPaddingRelative(G2(contextRequireContext, 12), 0, 0, 0);
                TextView textView = new TextView(contextRequireContext);
                textView.setText(J2());
                textView.setGravity(I2());
                textView.setTextSize(15.0f);
                textView.setTypeface(null, 1);
                textView.setTextColor(Color.parseColor(CssStyle.DEFAULT_TEXT_COLOR));
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -2, 1.0f);
                layoutParams.setMarginEnd(G2(contextRequireContext, 12));
                kotlin.l lVar = kotlin.l.a;
                linearLayout2.addView(textView, layoutParams);
                ImageButton imageButton = new ImageButton(contextRequireContext);
                imageButton.setImageResource(2131230901);
                imageButton.setBackground(null);
                imageButton.setOnClickListener(new com.alibaba.global.payment.ui.viewholder2.a(this, 4));
                linearLayout2.addView(imageButton, new LinearLayout.LayoutParams(G2(contextRequireContext, 48), G2(contextRequireContext, 48)));
                view = linearLayout2;
            }
            linearLayout.addView(view, new LinearLayout.LayoutParams(-1, G2(contextRequireContext, 48)));
            View view4 = new View(contextRequireContext);
            view4.setBackgroundColor(Color.parseColor("#FFF2F2F2"));
            linearLayout.addView(view4, new LinearLayout.LayoutParams(-1, 1));
            ISurgeon iSurgeon4 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon4, "-561504556")) {
                view2 = (View) iSurgeon4.surgeon$dispatch("-561504556", new Object[]{this, contextRequireContext});
            } else {
                scrollView = new ScrollView(contextRequireContext) { // from class: com.aliexpress.android.order.ui.widget.OrderManagerBaseDialogFragment$buildContentContainer$scroll$1
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    @Override // android.widget.ScrollView, android.widget.FrameLayout, android.view.View
                    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
                        ISurgeon iSurgeon5 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon5, "-968031987")) {
                            iSurgeon5.surgeon$dispatch("-968031987", new Object[]{this, Integer.valueOf(widthMeasureSpec), Integer.valueOf(heightMeasureSpec)});
                        } else {
                            super.onMeasure(widthMeasureSpec, View.MeasureSpec.makeMeasureSpec((int) (getResources().getDisplayMetrics().heightPixels * 0.7f), Integer.MIN_VALUE));
                        }
                    }
                };
                scrollView.setFillViewport(false);
                View viewH2 = H2(contextRequireContext);
                if (viewH2 != null) {
                    view2 = scrollView;
                    scrollView.addView(viewH2, new ViewGroup.LayoutParams(-1, -2));
                    view2 = scrollView;
                }
            }
            view2 = scrollView;
            linearLayout.addView(view2, new LinearLayout.LayoutParams(-1, -2));
            e eVar = e.a;
            if (eVar.g()) {
                eVar.d(linearLayout);
            } else {
                ISurgeon iSurgeon5 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon5, "-803707653")) {
                    dimensionPixelSize = ((Integer) iSurgeon5.surgeon$dispatch("-803707653", new Object[]{this, contextRequireContext})).intValue();
                } else {
                    int identifier = contextRequireContext.getResources().getIdentifier("navigation_bar_height", "dimen", "android");
                    dimensionPixelSize = identifier > 0 ? contextRequireContext.getResources().getDimensionPixelSize(identifier) : 0;
                }
                linearLayout.setPadding(0, 0, 0, dimensionPixelSize);
            }
            view3 = linearLayout;
        }
        dialog.setContentView(view3);
        ISurgeon iSurgeon6 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon6, "-245921649")) {
            iSurgeon6.surgeon$dispatch("-245921649", new Object[]{this, dialog});
            return dialog;
        }
        Window window = dialog.getWindow();
        if (window != null) {
            window.setBackgroundDrawableResource(R.color.transparent);
            window.setGravity(80);
            window.setLayout(-1, -2);
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.dimAmount = 0.4f;
            window.setAttributes(attributes);
        }
        dialog.setCanceledOnTouchOutside(true);
        return dialog;
    }
}
