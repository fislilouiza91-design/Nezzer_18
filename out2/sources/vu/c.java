package vu;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeaicart.ui.floor.m;
import com.aliexpress.android.aeaicart.ui.widget.summary.SummaryInfoLayout;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final Context a;

    @Nullable
    public final View b;

    @Nullable
    public final View c;

    @Nullable
    public final FrameLayout d;

    @Nullable
    public PopupWindow e;

    @Nullable
    public m f;

    @Nullable
    public ObjectAnimator g;

    @NotNull
    public final rl0.d h;

    public c(@NotNull Context context, @NotNull View view) {
        i.f(view, "anchorView");
        this.a = context;
        this.b = view;
        View viewInflate = LayoutInflater.from(context).inflate(2131559472, (ViewGroup) null);
        viewInflate.setOnClickListener(new com.aliexpress.android.moduleaidetail.ui.description.e(this, 6));
        this.d = (FrameLayout) viewInflate.findViewById(2131363484);
        this.c = viewInflate;
        this.h = new rl0.d(this, 1);
    }

    public static void a(c cVar, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1174265241")) {
            iSurgeon.surgeon$dispatch("-1174265241", new Object[]{cVar, view});
            return;
        }
        i.f(cVar, "this$0");
        cVar.d();
        m mVar = cVar.f;
        if (mVar != null) {
            mVar.onDismiss();
        }
    }

    public static boolean b(int i, View view, c cVar, View view2, MotionEvent motionEvent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1192726663")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1192726663", new Object[]{Integer.valueOf(i), view, cVar, view2, motionEvent})).booleanValue();
        }
        i.f(view, "$anchorView");
        return motionEvent.getRawY() <= ((float) (view.getHeight() + i)) && motionEvent.getRawY() > ((float) i) && (!com.aliexpress.service.utils.a.p(cVar.a) ? motionEvent.getRawX() <= CommonSearchBar.STYLE_ALPHA_TRANSPARENT : motionEvent.getRawX() <= CommonSearchBar.STYLE_ALPHA_TRANSPARENT);
    }

    public static void c(c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "619113807")) {
            iSurgeon.surgeon$dispatch("619113807", new Object[]{cVar});
            return;
        }
        i.f(cVar, "this$0");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1450051901")) {
            iSurgeon2.surgeon$dispatch("1450051901", new Object[]{cVar});
        } else {
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-218630388")) {
                iSurgeon3.surgeon$dispatch("-218630388", new Object[]{cVar});
            } else {
                ObjectAnimator objectAnimator = cVar.g;
                if (objectAnimator != null) {
                    objectAnimator.cancel();
                }
                cVar.g = null;
            }
            FrameLayout frameLayout = cVar.d;
            if (frameLayout != null) {
                frameLayout.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(frameLayout, "translationY", CommonSearchBar.STYLE_ALPHA_TRANSPARENT, frameLayout.getMeasuredHeight());
                objectAnimatorOfFloat.setDuration(250L);
                objectAnimatorOfFloat.start();
                cVar.g = objectAnimatorOfFloat;
            }
        }
        m mVar = cVar.f;
        if (mVar != null) {
            mVar.onDismiss();
        }
    }

    public static void h(final c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "821889429")) {
            iSurgeon.surgeon$dispatch("821889429", new Object[]{cVar, null});
            return;
        }
        cVar.d();
        if (cVar.e == null) {
            cVar.e = new PopupWindow(cVar.c);
        }
        final View view = cVar.b;
        if (view != null) {
            int[] iArr = new int[2];
            view.getLocationOnScreen(iArr);
            final int i = iArr[1];
            oi.c cVarD = oi.c.d();
            Context context = cVar.a;
            cVarD.e(context);
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1330973413")) {
                iSurgeon2.surgeon$dispatch("1330973413", new Object[]{cVar});
            } else {
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "-218630388")) {
                    iSurgeon3.surgeon$dispatch("-218630388", new Object[]{cVar});
                } else {
                    ObjectAnimator objectAnimator = cVar.g;
                    if (objectAnimator != null) {
                        objectAnimator.cancel();
                    }
                    cVar.g = null;
                }
                FrameLayout frameLayout = cVar.d;
                if (frameLayout != null) {
                    frameLayout.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
                    ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(frameLayout, "translationY", frameLayout.getMeasuredHeight(), CommonSearchBar.STYLE_ALPHA_TRANSPARENT);
                    objectAnimatorOfFloat.setDuration(250L);
                    objectAnimatorOfFloat.start();
                    cVar.g = objectAnimatorOfFloat;
                }
            }
            PopupWindow popupWindow = cVar.e;
            if (popupWindow != null) {
                popupWindow.setWidth(-1);
                popupWindow.setHeight(i);
                popupWindow.setFocusable(false);
                popupWindow.setOutsideTouchable(true);
                popupWindow.setAnimationStyle(0);
                popupWindow.setTouchInterceptor(new View.OnTouchListener() { // from class: vu.a
                    @Override // android.view.View.OnTouchListener
                    public final boolean onTouch(View view2, MotionEvent motionEvent) {
                        return c.b(i, view, cVar, view2, motionEvent);
                    }
                });
                popupWindow.setOnDismissListener(cVar.h);
                popupWindow.setBackgroundDrawable(new ColorDrawable(context.getResources().getColor(2131100367)));
                popupWindow.showAtLocation(view.getRootView(), 0, 0, 0);
            }
            ISurgeon iSurgeon4 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon4, "1664317955")) {
                iSurgeon4.surgeon$dispatch("1664317955", new Object[]{cVar});
                return;
            }
            PopupWindow popupWindow2 = cVar.e;
            i.c(popupWindow2);
            View rootView = popupWindow2.getContentView().getRootView();
            Object systemService = rootView.getContext().getSystemService("window");
            i.d(systemService, "null cannot be cast to non-null type android.view.WindowManager");
            ViewGroup.LayoutParams layoutParams = rootView.getLayoutParams();
            i.d(layoutParams, "null cannot be cast to non-null type android.view.WindowManager.LayoutParams");
            WindowManager.LayoutParams layoutParams2 = (WindowManager.LayoutParams) layoutParams;
            layoutParams2.flags |= 1536;
            ((WindowManager) systemService).updateViewLayout(rootView, layoutParams2);
        }
    }

    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2105482870")) {
            iSurgeon.surgeon$dispatch("2105482870", new Object[]{this});
            return;
        }
        PopupWindow popupWindow = this.e;
        if (popupWindow != null) {
            popupWindow.dismiss();
        }
        this.e = null;
    }

    public final boolean e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-656819863")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-656819863", new Object[]{this})).booleanValue();
        }
        PopupWindow popupWindow = this.e;
        if (popupWindow != null) {
            return popupWindow.isShowing();
        }
        return false;
    }

    public final void f(@Nullable SummaryInfoLayout summaryInfoLayout) {
        float f;
        float f2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "155225412")) {
            iSurgeon.surgeon$dispatch("155225412", new Object[]{this, summaryInfoLayout});
            return;
        }
        FrameLayout frameLayout = this.d;
        if (frameLayout != null) {
            int iA = wa0.c.a();
            if (wa0.c.j()) {
                f = iA;
                f2 = 0.72f;
            } else {
                f = iA;
                f2 = 0.4f;
            }
            frameLayout.getViewTreeObserver().addOnGlobalLayoutListener(new b(frameLayout, (int) (f * f2)));
            frameLayout.addView(summaryInfoLayout, new ViewGroup.LayoutParams(-1, -2));
        }
    }

    public final void g(@NotNull m mVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "782983664")) {
            iSurgeon.surgeon$dispatch("782983664", new Object[]{this, mVar});
        } else {
            this.f = mVar;
        }
    }
}
