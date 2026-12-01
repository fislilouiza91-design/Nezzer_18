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
import androidx.appcompat.app.AppCompatActivity;
import androidx.p003activity.OnBackPressedDispatcher;
import androidx.p003activity.n;
import com.ahe.jscore.sdk.render.common.Constants;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.android.abilitykit.ability.LoadingAbility;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Context f64084a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final View f64085b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public FrameLayout f64086c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public View f64087d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public o80.a f64088e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public ObjectAnimator f64089f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final c f64090g;

    public static final class a extends n {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
            super(true);
        }

        @Override // androidx.p003activity.n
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
                Result.m197constructorimpl(kotlin.l.f58020a);
            } catch (Throwable th2) {
                Result.m197constructorimpl(kotlin.g.a(th2));
            }
            c(false);
        }
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [o80.c] */
    public e(@NotNull Context context, @NotNull View anchorView) {
        kotlin.jvm.internal.i.f(anchorView, "anchorView");
        this.f64084a = context;
        this.f64085b = anchorView;
        this.f64090g = new PopupWindow.OnDismissListener() { // from class: o80.c
            @Override // android.widget.PopupWindow.OnDismissListener
            public final void onDismiss() {
                e.c(this.f64083a);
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

    public static void c(e this$0) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1452244548")) {
            iSurgeon.surgeon$dispatch("-1452244548", new Object[]{this$0});
            return;
        }
        kotlin.jvm.internal.i.f(this$0, "this$0");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "558851451")) {
            iSurgeon2.surgeon$dispatch("558851451", new Object[]{this$0});
            return;
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-419618230")) {
            iSurgeon3.surgeon$dispatch("-419618230", new Object[]{this$0});
        } else {
            ObjectAnimator objectAnimator = this$0.f64089f;
            if (objectAnimator != null) {
                objectAnimator.cancel();
            }
            this$0.f64089f = null;
        }
        View view = this$0.f64087d;
        if (view == null) {
            return;
        }
        view.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "translationY", 0.0f, view.getMeasuredHeight());
        objectAnimatorOfFloat.setDuration(250L);
        objectAnimatorOfFloat.start();
        this$0.f64089f = objectAnimatorOfFloat;
    }

    public static void d(e this$0, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "352486575")) {
            iSurgeon.surgeon$dispatch("352486575", new Object[]{this$0, view});
        } else {
            kotlin.jvm.internal.i.f(this$0, "this$0");
            this$0.e();
        }
    }

    public final void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1567405748")) {
            iSurgeon.surgeon$dispatch("1567405748", new Object[]{this});
            return;
        }
        o80.a aVar = this.f64088e;
        if (aVar != null) {
            aVar.dismiss();
        }
        this.f64088e = null;
    }

    public final boolean f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1942108711")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1942108711", new Object[]{this})).booleanValue();
        }
        o80.a aVar = this.f64088e;
        return aVar != null && aVar.isShowing();
    }

    public final void g(@NotNull View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1367198718")) {
            iSurgeon.surgeon$dispatch("-1367198718", new Object[]{this, view});
            return;
        }
        FrameLayout frameLayout = new FrameLayout(this.f64084a);
        frameLayout.setBackgroundColor(Color.parseColor("#66000000"));
        frameLayout.setOnClickListener(new com.aliexpress.module.qrcode.view.b(this, 1));
        view.setOnClickListener(new d());
        frameLayout.addView(view, new FrameLayout.LayoutParams(-1, -2, 80));
        this.f64086c = frameLayout;
        this.f64087d = view;
    }

    public final void h() {
        int dimensionPixelSize;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "633640431")) {
            iSurgeon.surgeon$dispatch("633640431", new Object[]{this});
            return;
        }
        ke.i.D("MarketingPopupWindow", LoadingAbility.API_SHOW);
        e();
        FrameLayout frameLayout = this.f64086c;
        if (frameLayout == null) {
            return;
        }
        this.f64088e = new o80.a(frameLayout);
        ISurgeon iSurgeon2 = $surgeonFlag;
        boolean zSupport = InstrumentAPI.support(iSurgeon2, "-522709139");
        Context context = this.f64084a;
        if (zSupport) {
            dimensionPixelSize = ((Integer) iSurgeon2.surgeon$dispatch("-522709139", new Object[]{this})).intValue();
        } else {
            int identifier = context.getResources().getIdentifier("status_bar_height", Constants.DefType.DEF_TYPE_DIMEN, "android");
            dimensionPixelSize = identifier > 0 ? context.getResources().getDimensionPixelSize(identifier) : 0;
        }
        int[] iArr = new int[2];
        View view = this.f64085b;
        view.getLocationOnScreen(iArr);
        int i12 = iArr[1] - dimensionPixelSize;
        o80.a aVar = this.f64088e;
        kotlin.jvm.internal.i.c(aVar);
        aVar.setWidth(-1);
        aVar.setHeight(i12);
        aVar.setFocusable(false);
        aVar.setOutsideTouchable(true);
        aVar.setAnimationStyle(0);
        aVar.setInputMethodMode(2);
        aVar.setTouchInterceptor(new b());
        aVar.setOnDismissListener(this.f64090g);
        aVar.setBackgroundDrawable(new ColorDrawable(context.getResources().getColor(R.color.transparent)));
        aVar.showAsDropDown(view, 0, -(view.getHeight() + i12));
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-2139193369")) {
            iSurgeon3.surgeon$dispatch("-2139193369", new Object[]{this});
        } else {
            ISurgeon iSurgeon4 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon4, "-419618230")) {
                iSurgeon4.surgeon$dispatch("-419618230", new Object[]{this});
            } else {
                ObjectAnimator objectAnimator = this.f64089f;
                if (objectAnimator != null) {
                    objectAnimator.cancel();
                }
                this.f64089f = null;
            }
            View view2 = this.f64087d;
            if (view2 != null) {
                view2.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, "translationY", view2.getMeasuredHeight(), 0.0f);
                objectAnimatorOfFloat.setDuration(250L);
                objectAnimatorOfFloat.start();
                this.f64089f = objectAnimatorOfFloat;
            }
        }
        if (context instanceof AppCompatActivity) {
            a aVar2 = new a();
            OnBackPressedDispatcher onBackPressedDispatcher = ((AppCompatActivity) context).getOnBackPressedDispatcher();
            onBackPressedDispatcher.getClass();
            onBackPressedDispatcher.b(aVar2);
        }
    }
}
