package com.alibaba.global.payment.ui.widgets;

import android.R;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class j0 {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public Context f14474a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public BottomSectionView f14475b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public View f14476c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public FrameLayout f14477d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public PopupWindow f14478e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public u f14479f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ObjectAnimator f14480g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public a f14481h;

    public class a implements PopupWindow.OnDismissListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public final void onDismiss() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-681637842")) {
                iSurgeon.surgeon$dispatch("-681637842", new Object[]{this});
                return;
            }
            j0 j0Var = j0.this;
            j0.a(j0Var);
            u uVar = j0Var.f14479f;
            if (uVar != null) {
                uVar.onDismiss();
            }
        }
    }

    public class b implements View.OnTouchListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1977037841")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1977037841", new Object[]{this, view, motionEvent})).booleanValue();
            }
            return false;
        }
    }

    public static void a(j0 j0Var) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1230441576")) {
            iSurgeon.surgeon$dispatch("1230441576", new Object[]{j0Var});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1600174153")) {
            iSurgeon2.surgeon$dispatch("-1600174153", new Object[]{j0Var});
        } else {
            ObjectAnimator objectAnimator = j0Var.f14480g;
            if (objectAnimator != null) {
                objectAnimator.cancel();
                j0Var.f14480g = null;
            }
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0);
        FrameLayout frameLayout = j0Var.f14477d;
        frameLayout.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(frameLayout, "translationY", 0.0f, frameLayout.getMeasuredHeight());
        j0Var.f14480g = objectAnimatorOfFloat;
        objectAnimatorOfFloat.setDuration(250L);
        j0Var.f14480g.start();
    }

    public final void b() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1181865889")) {
            iSurgeon.surgeon$dispatch("1181865889", new Object[]{this});
            return;
        }
        PopupWindow popupWindow = this.f14478e;
        if (popupWindow != null) {
            popupWindow.dismiss();
            this.f14478e = null;
        }
    }

    public final boolean c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "805491668")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("805491668", new Object[]{this})).booleanValue();
        }
        PopupWindow popupWindow = this.f14478e;
        if (popupWindow != null) {
            return popupWindow.isShowing();
        }
        return false;
    }

    public final void d(SummaryInfoLayout summaryInfoLayout) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-580135249")) {
            iSurgeon.surgeon$dispatch("-580135249", new Object[]{this, summaryInfoLayout});
            return;
        }
        FrameLayout frameLayout = this.f14477d;
        frameLayout.removeAllViews();
        frameLayout.addView(summaryInfoLayout, new ViewGroup.LayoutParams(-1, -2));
    }

    public final void e(u uVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1729376741")) {
            iSurgeon.surgeon$dispatch("1729376741", new Object[]{this, uVar});
        } else {
            this.f14479f = uVar;
        }
    }

    public final void f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-85203934")) {
            iSurgeon.surgeon$dispatch("-85203934", new Object[]{this});
            return;
        }
        b();
        if (this.f14478e == null) {
            this.f14478e = new PopupWindow(this.f14476c);
        }
        int[] iArr = new int[2];
        BottomSectionView bottomSectionView = this.f14475b;
        bottomSectionView.getLocationOnScreen(iArr);
        int i12 = iArr[1];
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-2038728486")) {
            iSurgeon2.surgeon$dispatch("-2038728486", new Object[]{this});
        } else {
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-1600174153")) {
                iSurgeon3.surgeon$dispatch("-1600174153", new Object[]{this});
            } else {
                ObjectAnimator objectAnimator = this.f14480g;
                if (objectAnimator != null) {
                    objectAnimator.cancel();
                    this.f14480g = null;
                }
            }
            int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
            int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0);
            FrameLayout frameLayout = this.f14477d;
            frameLayout.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(frameLayout, "translationY", frameLayout.getMeasuredHeight(), 0.0f);
            this.f14480g = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setDuration(250L);
            this.f14480g.start();
        }
        this.f14478e.setWidth(-1);
        this.f14478e.setHeight(i12 - bottomSectionView.getHeight());
        this.f14478e.setFocusable(true);
        this.f14478e.setOutsideTouchable(true);
        this.f14478e.setAnimationStyle(2131953182);
        this.f14478e.setAnimationStyle(0);
        this.f14478e.setTouchInterceptor(new b());
        this.f14478e.setOnDismissListener(this.f14481h);
        this.f14478e.setBackgroundDrawable(new ColorDrawable(this.f14474a.getResources().getColor(R.color.transparent)));
        this.f14478e.showAsDropDown(bottomSectionView);
    }
}
