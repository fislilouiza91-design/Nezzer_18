package com.facebook.result.widget;

import aa0.w;
import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.alibaba.global.payment.ui.widgets.d1;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class ToolTipPopup {

    @NotNull
    public final String a;

    @NotNull
    public final WeakReference<View> b;

    @NotNull
    public final Context c;

    @Nullable
    public a d;

    @Nullable
    public PopupWindow e;

    @NotNull
    public Style f;
    public long g;

    @NotNull
    public final com.facebook.result.widget.a h;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/facebook/login/widget/ToolTipPopup$Style;", "", "(Ljava/lang/String;I)V", "BLUE", "BLACK", "facebook-login_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public enum Style {
        BLUE,
        BLACK;

        /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
        public static Style[] valuesCustom() {
            Style[] styleArrValuesCustom = values();
            return (Style[]) Arrays.copyOf(styleArrValuesCustom, styleArrValuesCustom.length);
        }
    }

    public final class a extends FrameLayout {

        @NotNull
        public final ImageView a;

        @NotNull
        public final ImageView b;

        @NotNull
        public final View c;

        @NotNull
        public final ImageView d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull ToolTipPopup toolTipPopup, Context context) {
            super(context);
            i.f(toolTipPopup, "this$0");
            i.f(context, "context");
            LayoutInflater.from(context).inflate(2131558976, this);
            View viewFindViewById = findViewById(2131362843);
            if (viewFindViewById == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.widget.ImageView");
            }
            this.a = (ImageView) viewFindViewById;
            View viewFindViewById2 = findViewById(2131362841);
            if (viewFindViewById2 == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.widget.ImageView");
            }
            this.b = (ImageView) viewFindViewById2;
            View viewFindViewById3 = findViewById(2131362834);
            i.e(viewFindViewById3, "findViewById(R.id.com_facebook_body_frame)");
            this.c = viewFindViewById3;
            View viewFindViewById4 = findViewById(2131362835);
            if (viewFindViewById4 == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.widget.ImageView");
            }
            this.d = (ImageView) viewFindViewById4;
        }
    }

    /* JADX WARN: Type inference failed for: r1v5, types: [com.facebook.login.widget.a] */
    public ToolTipPopup(@NotNull String str, @NotNull LoginButton loginButton) {
        this.a = str;
        this.b = new WeakReference<>(loginButton);
        Context context = loginButton.getContext();
        i.e(context, "anchor.context");
        this.c = context;
        this.f = Style.BLUE;
        this.g = 6000L;
        this.h = new ViewTreeObserver.OnScrollChangedListener() { // from class: com.facebook.login.widget.a
            @Override // android.view.ViewTreeObserver.OnScrollChangedListener
            public final void onScrollChanged() {
                PopupWindow popupWindow;
                ToolTipPopup toolTipPopup = this.a;
                if (dh1.a.b(ToolTipPopup.class)) {
                    return;
                }
                try {
                    i.f(toolTipPopup, "this$0");
                    if (toolTipPopup.b.get() == null || (popupWindow = toolTipPopup.e) == null || !popupWindow.isShowing()) {
                        return;
                    }
                    if (popupWindow.isAboveAnchor()) {
                        ToolTipPopup.a aVar = toolTipPopup.d;
                        if (aVar == null) {
                            return;
                        }
                        aVar.a.setVisibility(4);
                        aVar.b.setVisibility(0);
                        return;
                    }
                    ToolTipPopup.a aVar2 = toolTipPopup.d;
                    if (aVar2 == null) {
                        return;
                    }
                    aVar2.a.setVisibility(0);
                    aVar2.b.setVisibility(4);
                } catch (Throwable th) {
                    dh1.a.a(ToolTipPopup.class, th);
                }
            }
        };
    }

    public final void a() {
        if (dh1.a.b(this)) {
            return;
        }
        try {
            c();
            PopupWindow popupWindow = this.e;
            if (popupWindow == null) {
                return;
            }
            popupWindow.dismiss();
        } catch (Throwable th) {
            dh1.a.a(this, th);
        }
    }

    public final void b() {
        ViewTreeObserver viewTreeObserver;
        Context context = this.c;
        if (dh1.a.b(this)) {
            return;
        }
        WeakReference<View> weakReference = this.b;
        try {
            if (weakReference.get() != null) {
                a aVar = new a(this, context);
                ImageView imageView = aVar.d;
                ImageView imageView2 = aVar.a;
                ImageView imageView3 = aVar.b;
                View view = aVar.c;
                this.d = aVar;
                View viewFindViewById = aVar.findViewById(2131362842);
                if (viewFindViewById == null) {
                    throw new NullPointerException("null cannot be cast to non-null type android.widget.TextView");
                }
                ((TextView) viewFindViewById).setText(this.a);
                if (this.f == Style.BLUE) {
                    view.setBackgroundResource(2131231595);
                    imageView3.setImageResource(2131231596);
                    imageView2.setImageResource(2131231597);
                    imageView.setImageResource(2131231598);
                } else {
                    view.setBackgroundResource(2131231591);
                    imageView3.setImageResource(2131231592);
                    imageView2.setImageResource(2131231593);
                    imageView.setImageResource(2131231594);
                }
                View decorView = ((Activity) context).getWindow().getDecorView();
                i.e(decorView, "window.decorView");
                int width = decorView.getWidth();
                int height = decorView.getHeight();
                if (!dh1.a.b(this)) {
                    try {
                        c();
                        View view2 = weakReference.get();
                        if (view2 != null && (viewTreeObserver = view2.getViewTreeObserver()) != null) {
                            viewTreeObserver.addOnScrollChangedListener(this.h);
                        }
                    } catch (Throwable th) {
                        dh1.a.a(this, th);
                    }
                }
                aVar.measure(View.MeasureSpec.makeMeasureSpec(width, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(height, Integer.MIN_VALUE));
                PopupWindow popupWindow = new PopupWindow(aVar, aVar.getMeasuredWidth(), aVar.getMeasuredHeight());
                this.e = popupWindow;
                popupWindow.showAsDropDown(weakReference.get());
                if (!dh1.a.b(this)) {
                    try {
                        PopupWindow popupWindow2 = this.e;
                        if (popupWindow2 != null && popupWindow2.isShowing()) {
                            if (popupWindow2.isAboveAnchor()) {
                                a aVar2 = this.d;
                                if (aVar2 != null) {
                                    aVar2.a.setVisibility(4);
                                    aVar2.b.setVisibility(0);
                                }
                            } else {
                                a aVar3 = this.d;
                                if (aVar3 != null) {
                                    aVar3.a.setVisibility(0);
                                    aVar3.b.setVisibility(4);
                                }
                            }
                        }
                    } catch (Throwable th2) {
                        dh1.a.a(this, th2);
                    }
                }
                long j = this.g;
                if (j > 0) {
                    aVar.postDelayed(new w(this, 4), j);
                }
                popupWindow.setTouchable(true);
                aVar.setOnClickListener(new d1(this, 2));
            }
        } catch (Throwable th3) {
            dh1.a.a(this, th3);
        }
    }

    public final void c() {
        ViewTreeObserver viewTreeObserver;
        if (dh1.a.b(this)) {
            return;
        }
        try {
            View view = this.b.get();
            if (view == null || (viewTreeObserver = view.getViewTreeObserver()) == null) {
                return;
            }
            viewTreeObserver.removeOnScrollChangedListener(this.h);
        } catch (Throwable th) {
            dh1.a.a(this, th);
        }
    }
}
