package iw0;

import android.R;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import androidx.appcompat.app.AppCompatActivity;
import androidx.p003activity.OnBackPressedDispatcher;
import androidx.p003activity.n;
import av0.k;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.android.abilitykit.ability.LoadingAbility;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final Context f56647a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final View f56648b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final View f56649c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final FrameLayout f56650d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public iw0.a f56651e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public ObjectAnimator f56652f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final c f56653g;

    public static final class a extends n {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
            super(true);
        }

        @Override // androidx.p003activity.n
        public final void a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1128361172")) {
                iSurgeon.surgeon$dispatch("1128361172", new Object[]{this});
                return;
            }
            d dVar = d.this;
            try {
                if (dVar.f()) {
                    dVar.e();
                }
                Result.m197constructorimpl(l.f58020a);
            } catch (Throwable th2) {
                Result.m197constructorimpl(g.a(th2));
            }
            c(false);
        }
    }

    /* JADX WARN: Type inference failed for: r2v5, types: [iw0.c] */
    public d(@NotNull Context context, @NotNull View anchorView) {
        i.f(context, "context");
        i.f(anchorView, "anchorView");
        this.f56647a = context;
        this.f56648b = anchorView;
        View viewInflate = LayoutInflater.from(context).inflate(2131560525, (ViewGroup) null);
        this.f56649c = viewInflate;
        i.c(viewInflate);
        viewInflate.setOnClickListener(new k(this, 7));
        this.f56650d = (FrameLayout) viewInflate.findViewById(2131363527);
        this.f56653g = new PopupWindow.OnDismissListener() { // from class: iw0.c
            @Override // android.widget.PopupWindow.OnDismissListener
            public final void onDismiss() {
                d.b(this.f56646a);
            }
        };
    }

    public static void a(d this$0, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1310167166")) {
            iSurgeon.surgeon$dispatch("-1310167166", new Object[]{this$0, view});
        } else {
            i.f(this$0, "this$0");
            this$0.e();
        }
    }

    public static void b(d this$0) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1139108924")) {
            iSurgeon.surgeon$dispatch("-1139108924", new Object[]{this$0});
            return;
        }
        i.f(this$0, "this$0");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "141844208")) {
            iSurgeon2.surgeon$dispatch("141844208", new Object[]{this$0});
            return;
        }
        this$0.d();
        FrameLayout frameLayout = this$0.f56650d;
        i.c(frameLayout);
        frameLayout.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(frameLayout, "translationY", 0.0f, frameLayout.getMeasuredHeight());
        this$0.f56652f = objectAnimatorOfFloat;
        if (objectAnimatorOfFloat != null) {
            objectAnimatorOfFloat.setDuration(250L);
        }
        ObjectAnimator objectAnimator = this$0.f56652f;
        if (objectAnimator != null) {
            objectAnimator.start();
        }
    }

    public static boolean c(View view, MotionEvent motionEvent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1139580212")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1139580212", new Object[]{view, motionEvent})).booleanValue();
        }
        return false;
    }

    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-971301313")) {
            iSurgeon.surgeon$dispatch("-971301313", new Object[]{this});
            return;
        }
        ObjectAnimator objectAnimator = this.f56652f;
        if (objectAnimator != null) {
            i.c(objectAnimator);
            objectAnimator.cancel();
            this.f56652f = null;
        }
    }

    public final void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1247099433")) {
            iSurgeon.surgeon$dispatch("1247099433", new Object[]{this});
            return;
        }
        iw0.a aVar = this.f56651e;
        if (aVar != null) {
            aVar.dismiss();
            this.f56651e = null;
        }
    }

    public final boolean f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-929581988")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-929581988", new Object[]{this})).booleanValue();
        }
        iw0.a aVar = this.f56651e;
        if (aVar != null) {
            return aVar.isShowing();
        }
        return false;
    }

    public final void g(@Nullable View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1997119287")) {
            iSurgeon.surgeon$dispatch("1997119287", new Object[]{this, view});
            return;
        }
        FrameLayout frameLayout = this.f56650d;
        i.c(frameLayout);
        frameLayout.removeAllViews();
        frameLayout.addView(view, new ViewGroup.LayoutParams(-1, -1));
    }

    public final void h() {
        Resources resources;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1805726054")) {
            iSurgeon.surgeon$dispatch("-1805726054", new Object[]{this});
            return;
        }
        ke.i.D("MarketingPopupWindow", LoadingAbility.API_SHOW);
        e();
        if (this.f56651e == null) {
            this.f56651e = new iw0.a(this.f56649c);
        }
        View view = this.f56648b;
        if (view == null) {
            return;
        }
        oi.c cVarD = oi.c.d();
        Context context = this.f56647a;
        int iE = cVarD.e(context);
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        int i12 = iArr[1];
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1583788370")) {
            iSurgeon2.surgeon$dispatch("1583788370", new Object[]{this});
        } else {
            d();
            FrameLayout frameLayout = this.f56650d;
            i.c(frameLayout);
            frameLayout.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(frameLayout, "translationY", frameLayout.getMeasuredHeight(), 0.0f);
            this.f56652f = objectAnimatorOfFloat;
            if (objectAnimatorOfFloat != null) {
                objectAnimatorOfFloat.setDuration(250L);
            }
            ObjectAnimator objectAnimator = this.f56652f;
            if (objectAnimator != null) {
                objectAnimator.start();
            }
        }
        iw0.a aVar = this.f56651e;
        i.c(aVar);
        aVar.setWidth(-1);
        iw0.a aVar2 = this.f56651e;
        i.c(aVar2);
        aVar2.setHeight(i12 - iE);
        iw0.a aVar3 = this.f56651e;
        i.c(aVar3);
        aVar3.setFocusable(false);
        iw0.a aVar4 = this.f56651e;
        i.c(aVar4);
        aVar4.setOutsideTouchable(true);
        iw0.a aVar5 = this.f56651e;
        i.c(aVar5);
        aVar5.setAnimationStyle(2131952012);
        iw0.a aVar6 = this.f56651e;
        i.c(aVar6);
        aVar6.setAnimationStyle(0);
        iw0.a aVar7 = this.f56651e;
        i.c(aVar7);
        aVar7.setInputMethodMode(2);
        iw0.a aVar8 = this.f56651e;
        i.c(aVar8);
        aVar8.setTouchInterceptor(new b());
        iw0.a aVar9 = this.f56651e;
        i.c(aVar9);
        aVar9.setOnDismissListener(this.f56653g);
        iw0.a aVar10 = this.f56651e;
        i.c(aVar10);
        Integer numValueOf = (context == null || (resources = context.getResources()) == null) ? null : Integer.valueOf(resources.getColor(R.color.transparent));
        i.c(numValueOf);
        aVar10.setBackgroundDrawable(new ColorDrawable(numValueOf.intValue()));
        iw0.a aVar11 = this.f56651e;
        i.c(aVar11);
        iw0.a aVar12 = this.f56651e;
        i.c(aVar12);
        aVar11.showAsDropDown(view, 0, -(view.getHeight() + aVar12.getHeight()));
        if (context instanceof AppCompatActivity) {
            a aVar13 = new a();
            OnBackPressedDispatcher onBackPressedDispatcher = ((AppCompatActivity) context).getOnBackPressedDispatcher();
            onBackPressedDispatcher.getClass();
            onBackPressedDispatcher.b(aVar13);
        }
    }
}
