package tu;

import android.R;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aesearch.common.searchbar.ui.CommonSearchBar;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class k {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final Context a;

    @NotNull
    public final View b;

    @NotNull
    public final View c;

    @NotNull
    public final FrameLayout d;

    @Nullable
    public PopupWindow e;

    @Nullable
    public PopupWindow.OnDismissListener f;

    @Nullable
    public ObjectAnimator g;

    public k(@NotNull Context context, @NotNull View view) {
        kotlin.jvm.internal.i.f(view, "mAnchorView");
        this.a = context;
        this.b = view;
        View viewInflate = LayoutInflater.from(context).inflate(2131559443, (ViewGroup) null);
        kotlin.jvm.internal.i.e(viewInflate, "from(mContext).inflate(R…_bottom_pop_layout, null)");
        this.c = viewInflate;
        View viewFindViewById = viewInflate.findViewById(2131363487);
        kotlin.jvm.internal.i.e(viewFindViewById, "contentView.findViewById(R.id.fl_container)");
        this.d = (FrameLayout) viewFindViewById;
        viewInflate.setOnClickListener(new com.aliexpress.w.library.page.mobile.changephone.b(this, 2));
    }

    public static void a(k kVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "33999508")) {
            iSurgeon.surgeon$dispatch("33999508", new Object[]{kVar});
            return;
        }
        PopupWindow.OnDismissListener onDismissListener = kVar.f;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    public static void b(k kVar, View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "885825180")) {
            iSurgeon.surgeon$dispatch("885825180", new Object[]{kVar, view});
        } else {
            kotlin.jvm.internal.i.f(kVar, "this$0");
            kVar.c();
        }
    }

    public void c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "319154093")) {
            iSurgeon.surgeon$dispatch("319154093", new Object[]{this});
            return;
        }
        PopupWindow popupWindow = this.e;
        if (popupWindow != null) {
            popupWindow.dismiss();
        }
    }

    @NotNull
    public final FrameLayout d() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1944062235") ? (FrameLayout) iSurgeon.surgeon$dispatch("-1944062235", new Object[]{this}) : this.d;
    }

    public final boolean e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "668143840")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("668143840", new Object[]{this})).booleanValue();
        }
        PopupWindow popupWindow = this.e;
        return popupWindow != null && popupWindow.isShowing();
    }

    public void f(@Nullable View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "433631163")) {
            iSurgeon.surgeon$dispatch("433631163", new Object[]{this, view});
            return;
        }
        FrameLayout frameLayout = this.d;
        frameLayout.removeAllViews();
        if (view != null) {
            frameLayout.addView(view, new ViewGroup.LayoutParams(-1, -1));
        }
    }

    public final void g(@NotNull PopupWindow.OnDismissListener onDismissListener) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "853781081")) {
            iSurgeon.surgeon$dispatch("853781081", new Object[]{this, onDismissListener});
        } else {
            this.f = onDismissListener;
        }
    }

    public void h() {
        View contentView;
        PopupWindow popupWindow;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1104457622")) {
            iSurgeon.surgeon$dispatch("1104457622", new Object[]{this});
            return;
        }
        if (this.e == null) {
            this.e = new PopupWindow(this.c);
        }
        int[] iArr = new int[2];
        View view = this.b;
        view.getLocationOnScreen(iArr);
        int i = iArr[1];
        ISurgeon iSurgeon2 = $surgeonFlag;
        boolean zSupport = InstrumentAPI.support(iSurgeon2, "1276193102");
        View rootView = null;
        FrameLayout frameLayout = this.d;
        if (zSupport) {
            iSurgeon2.surgeon$dispatch("1276193102", new Object[]{this});
        } else {
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-1916820029")) {
                iSurgeon3.surgeon$dispatch("-1916820029", new Object[]{this});
            } else {
                ObjectAnimator objectAnimator = this.g;
                if (objectAnimator != null) {
                    objectAnimator.cancel();
                }
                this.g = null;
            }
            frameLayout.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(frameLayout, "translationY", frameLayout.getMeasuredHeight(), CommonSearchBar.STYLE_ALPHA_TRANSPARENT);
            this.g = objectAnimatorOfFloat;
            if (objectAnimatorOfFloat != null) {
                objectAnimatorOfFloat.setDuration(250L);
            }
            ObjectAnimator objectAnimator2 = this.g;
            if (objectAnimator2 != null) {
                objectAnimator2.start();
            }
        }
        PopupWindow popupWindow2 = this.e;
        if (popupWindow2 != null) {
            popupWindow2.setWidth(-1);
            popupWindow2.setHeight(i);
            popupWindow2.setOutsideTouchable(true);
            popupWindow2.setAnimationStyle(0);
            popupWindow2.setInputMethodMode(2);
            popupWindow2.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: tu.j
                @Override // android.widget.PopupWindow.OnDismissListener
                public final void onDismiss() {
                    k.a(this.a);
                }
            });
            popupWindow2.setBackgroundDrawable(new ColorDrawable(this.a.getResources().getColor(R.color.transparent)));
        }
        frameLayout.setFocusable(true);
        frameLayout.setFocusableInTouchMode(true);
        try {
            View rootView2 = view.getRootView();
            if (rootView2.isAttachedToWindow() && (popupWindow = this.e) != null) {
                popupWindow.showAtLocation(rootView2, 0, 0, 0);
            }
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th) {
            Result.constructor-impl(kotlin.g.a(th));
        }
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "1580613114")) {
            iSurgeon4.surgeon$dispatch("1580613114", new Object[]{this});
            return;
        }
        try {
            PopupWindow popupWindow3 = this.e;
            if (popupWindow3 != null && (contentView = popupWindow3.getContentView()) != null) {
                rootView = contentView.getRootView();
            }
            if (rootView == null) {
                return;
            }
            Object systemService = rootView.getContext().getSystemService("window");
            kotlin.jvm.internal.i.d(systemService, "null cannot be cast to non-null type android.view.WindowManager");
            ViewGroup.LayoutParams layoutParams = rootView.getLayoutParams();
            kotlin.jvm.internal.i.d(layoutParams, "null cannot be cast to non-null type android.view.WindowManager.LayoutParams");
            WindowManager.LayoutParams layoutParams2 = (WindowManager.LayoutParams) layoutParams;
            layoutParams2.flags |= 1536;
            ((WindowManager) systemService).updateViewLayout(rootView, layoutParams2);
            Result.constructor-impl(kotlin.l.a);
        } catch (Throwable th2) {
            Result.constructor-impl(kotlin.g.a(th2));
        }
    }
}
