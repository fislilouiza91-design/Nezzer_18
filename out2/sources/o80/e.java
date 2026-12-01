package o80;

import android.R;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import androidx.activity.OnBackPressedDispatcher;
import androidx.activity.n;
import androidx.appcompat.app.AppCompatActivity;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final Context a;

    @NotNull
    public final View b;

    @Nullable
    public FrameLayout c;

    @Nullable
    public View d;

    @Nullable
    public o80.a e;

    @Nullable
    public ObjectAnimator f;

    @NotNull
    public final c g;

    public static final class a extends n {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
            super(true);
        }

        public final void a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2129132255")) {
                iSurgeon.surgeon$dispatch("2129132255", new Object[]{this});
                return;
            }
            e eVar = e.this;
            try {
                if (eVar.f()) {
                    eVar.e();
                }
                Result.constructor-impl(kotlin.l.a);
            } catch (Throwable th) {
                Result.constructor-impl(kotlin.g.a(th));
            }
            c(false);
        }
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [o80.c] */
    public e(@NotNull Context context, @NotNull View view) {
        kotlin.jvm.internal.i.f(view, "anchorView");
        this.a = context;
        this.b = view;
        this.g = new PopupWindow.OnDismissListener() { // from class: o80.c
            @Override // android.widget.PopupWindow.OnDismissListener
            public final void onDismiss() {
                e.c(this.a);
            }
        };
    }

    public static void a(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1953115112")) {
            iSurgeon.surgeon$dispatch("1953115112", new Object[]{view});
        }
    }

    public static boolean b(View view, MotionEvent motionEvent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-122981")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-122981", new Object[]{view, motionEvent})).booleanValue();
        }
        return false;
    }

    public static void c(e eVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1452244548")) {
            iSurgeon.surgeon$dispatch("-1452244548", new Object[]{eVar});
            return;
        }
        kotlin.jvm.internal.i.f(eVar, "this$0");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "558851451")) {
            iSurgeon2.surgeon$dispatch("558851451", new Object[]{eVar});
            return;
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-419618230")) {
            iSurgeon3.surgeon$dispatch("-419618230", new Object[]{eVar});
        } else {
            ObjectAnimator objectAnimator = eVar.f;
            if (objectAnimator != null) {
                objectAnimator.cancel();
            }
            eVar.f = null;
        }
        View view = eVar.d;
        if (view == null) {
            return;
        }
        view.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "translationY", CommonSearchBar.STYLE_ALPHA_TRANSPARENT, view.getMeasuredHeight());
        objectAnimatorOfFloat.setDuration(250L);
        objectAnimatorOfFloat.start();
        eVar.f = objectAnimatorOfFloat;
    }

    public static void d(e eVar, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "352486575")) {
            iSurgeon.surgeon$dispatch("352486575", new Object[]{eVar, view});
        } else {
            kotlin.jvm.internal.i.f(eVar, "this$0");
            eVar.e();
        }
    }

    public final void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1567405748")) {
            iSurgeon.surgeon$dispatch("1567405748", new Object[]{this});
            return;
        }
        o80.a aVar = this.e;
        if (aVar != null) {
            aVar.dismiss();
        }
        this.e = null;
    }

    public final boolean f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1942108711")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1942108711", new Object[]{this})).booleanValue();
        }
        o80.a aVar = this.e;
        return aVar != null && aVar.isShowing();
    }

    public final void g(@NotNull View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1367198718")) {
            iSurgeon.surgeon$dispatch("-1367198718", new Object[]{this, view});
            return;
        }
        FrameLayout frameLayout = new FrameLayout(this.a);
        frameLayout.setBackgroundColor(Color.parseColor("#66000000"));
        frameLayout.setOnClickListener(new com.aliexpress.module.qrcode.view.b(this, 1));
        view.setOnClickListener(new d());
        frameLayout.addView(view, new FrameLayout.LayoutParams(-1, -2, 80));
        this.c = frameLayout;
        this.d = view;
    }

    public final void h() {
        int dimensionPixelSize;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "633640431")) {
            iSurgeon.surgeon$dispatch("633640431", new Object[]{this});
            return;
        }
        ke.i.D("MarketingPopupWindow", "show");
        e();
        FrameLayout frameLayout = this.c;
        if (frameLayout == null) {
            return;
        }
        this.e = new o80.a(frameLayout);
        ISurgeon iSurgeon2 = $surgeonFlag;
        boolean zSupport = InstrumentAPI.support(iSurgeon2, "-522709139");
        AppCompatActivity appCompatActivity = this.a;
        if (zSupport) {
            dimensionPixelSize = ((Integer) iSurgeon2.surgeon$dispatch("-522709139", new Object[]{this})).intValue();
        } else {
            int identifier = appCompatActivity.getResources().getIdentifier("status_bar_height", "dimen", "android");
            dimensionPixelSize = identifier > 0 ? appCompatActivity.getResources().getDimensionPixelSize(identifier) : 0;
        }
        int[] iArr = new int[2];
        View view = this.b;
        view.getLocationOnScreen(iArr);
        int i = iArr[1] - dimensionPixelSize;
        o80.a aVar = this.e;
        kotlin.jvm.internal.i.c(aVar);
        aVar.setWidth(-1);
        aVar.setHeight(i);
        aVar.setFocusable(false);
        aVar.setOutsideTouchable(true);
        aVar.setAnimationStyle(0);
        aVar.setInputMethodMode(2);
        aVar.setTouchInterceptor(new b());
        aVar.setOnDismissListener(this.g);
        aVar.setBackgroundDrawable(new ColorDrawable(appCompatActivity.getResources().getColor(R.color.transparent)));
        aVar.showAsDropDown(view, 0, -(view.getHeight() + i));
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-2139193369")) {
            iSurgeon3.surgeon$dispatch("-2139193369", new Object[]{this});
        } else {
            ISurgeon iSurgeon4 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon4, "-419618230")) {
                iSurgeon4.surgeon$dispatch("-419618230", new Object[]{this});
            } else {
                ObjectAnimator objectAnimator = this.f;
                if (objectAnimator != null) {
                    objectAnimator.cancel();
                }
                this.f = null;
            }
            View view2 = this.d;
            if (view2 != null) {
                view2.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, "translationY", view2.getMeasuredHeight(), CommonSearchBar.STYLE_ALPHA_TRANSPARENT);
                objectAnimatorOfFloat.setDuration(250L);
                objectAnimatorOfFloat.start();
                this.f = objectAnimatorOfFloat;
            }
        }
        if (appCompatActivity instanceof AppCompatActivity) {
            a aVar2 = new a();
            OnBackPressedDispatcher onBackPressedDispatcher = appCompatActivity.getOnBackPressedDispatcher();
            onBackPressedDispatcher.getClass();
            onBackPressedDispatcher.b(aVar2);
        }
    }
}
