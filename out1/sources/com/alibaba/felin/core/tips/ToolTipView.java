package com.alibaba.felin.core.tips;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import androidx.core.view.d1;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class ToolTipView extends LinearLayout implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f10246a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f10247b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f10248c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ImageView f10249d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final View f10250e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ViewGroup f10251f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final TextView f10252g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final View f10253h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ImageView f10254i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final View f10255j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final com.alibaba.felin.core.tips.a f10256k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final WeakReference<View> f10257l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f10258m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f10259n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public PopupWindow f10260o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public PopupWindow.OnDismissListener f10261p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final b f10262q;

    public class a implements PopupWindow.OnDismissListener {
        public a() {
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public final void onDismiss() {
            ToolTipView toolTipView = ToolTipView.this;
            toolTipView.b();
            ToolTipView.access$100(toolTipView);
        }
    }

    public class b implements ViewTreeObserver.OnScrollChangedListener {
        public b() {
        }

        @Override // android.view.ViewTreeObserver.OnScrollChangedListener
        public final void onScrollChanged() {
            ToolTipView toolTipView = ToolTipView.this;
            if (toolTipView.f10257l.get() == null || toolTipView.f10260o == null || !toolTipView.f10260o.isShowing()) {
                return;
            }
            if (toolTipView.f10247b) {
                toolTipView.a();
            } else {
                toolTipView.dismiss();
            }
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ToolTipView.this.dismiss();
        }
    }

    public interface d {
    }

    public interface e {
    }

    public ToolTipView(Context context, com.alibaba.felin.core.tips.a aVar, View view) {
        super(context);
        this.f10246a = 0L;
        this.f10247b = true;
        this.f10248c = false;
        this.f10261p = new a();
        this.f10262q = new b();
        setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        setOrientation(1);
        LayoutInflater.from(getContext()).inflate(2131560829, (ViewGroup) this, true);
        this.f10249d = (ImageView) findViewById(2131366883);
        this.f10250e = findViewById(2131366885);
        this.f10251f = (ViewGroup) findViewById(2131366880);
        this.f10252g = (TextView) findViewById(2131366881);
        this.f10253h = findViewById(2131366879);
        this.f10254i = (ImageView) findViewById(2131366882);
        this.f10255j = findViewById(2131366884);
        setOnClickListener(this);
        this.f10256k = aVar;
        this.f10257l = new WeakReference<>(view);
        this.f10256k.getClass();
        this.f10256k.getClass();
        this.f10256k.getClass();
        int i10 = this.f10256k.f10290b;
        if (i10 != 0) {
            this.f10252g.setTextColor(i10);
        }
        int i11 = this.f10256k.f10289a;
        if (i11 != 0) {
            setColor(i11);
        }
        View view2 = this.f10256k.f10291c;
        if (view2 != null) {
            setContentView(view2);
        }
        this.f10256k.getClass();
        this.f10255j.setVisibility(8);
        setDisplayTime(this.f10256k.f10292d);
        setmIsAutoScroll(this.f10256k.f10293e);
        this.f10248c = this.f10256k.f10294f;
    }

    public static /* synthetic */ e access$100(ToolTipView toolTipView) {
        toolTipView.getClass();
        return null;
    }

    private int getActionBarHeight() {
        return 52;
    }

    private void setColor(int i10) {
        ImageView imageView = this.f10249d;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        imageView.setColorFilter(i10, mode);
        this.f10250e.getBackground().setColorFilter(i10, mode);
        this.f10254i.setColorFilter(i10, mode);
        this.f10253h.getBackground().setColorFilter(i10, mode);
        this.f10251f.setBackgroundColor(i10);
    }

    private void setContentView(View view) {
        this.f10251f.removeAllViews();
        this.f10251f.addView(view);
    }

    private void setDisplayTime(long j10) {
        this.f10246a = j10;
    }

    private void setmIsAutoScroll(boolean z10) {
        this.f10247b = z10;
    }

    public final void a() {
        int i10;
        int i11;
        ImageView imageView = this.f10254i;
        ImageView imageView2 = this.f10249d;
        WeakReference<View> weakReference = this.f10257l;
        if (weakReference.get() == null) {
            return;
        }
        View view = weakReference.get();
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        Rect rect = new Rect();
        view.getWindowVisibleDisplayFrame(rect);
        int width = view.getWidth();
        int height = view.getHeight();
        int i12 = Integer.parseInt(getContext().getResources().getDisplayMetrics().widthPixels + CodeInputView.EMPTY_TEXT);
        int i13 = Integer.parseInt(getContext().getResources().getDisplayMetrics().heightPixels + CodeInputView.EMPTY_TEXT);
        try {
            i10 = (int) ((32.0f * getContext().getResources().getDisplayMetrics().density) + 0.5f);
        } catch (Exception unused) {
            i10 = (int) 32.5f;
        }
        try {
            i11 = (int) ((16.0f * getContext().getResources().getDisplayMetrics().density) + 0.5f);
        } catch (Exception unused2) {
            i11 = (int) 16.5f;
        }
        measure(View.MeasureSpec.makeMeasureSpec(i12 - (i10 * 2), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(i13, Integer.MIN_VALUE));
        this.f10258m = this.f10251f.getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        this.f10259n = measuredHeight;
        int i14 = iArr[0];
        int i15 = iArr[1];
        int i16 = (width / 2) + i14;
        int i17 = i15 - measuredHeight;
        int iMax = Math.max(0, i15 + height);
        int iMax2 = Math.max(i11, i16 - (this.f10258m / 2));
        int i18 = this.f10258m;
        int i19 = iMax2 + i18;
        int i20 = rect.right - i11;
        if (i19 > i20) {
            iMax2 = i20 - i18;
        }
        float fMax = (i16 - (Math.max(imageView2.getMeasuredWidth(), imageView.getMeasuredWidth()) / 2)) - iMax2;
        WeakHashMap<View, d1> weakHashMap = ViewCompat.f1889a;
        imageView2.setX(fMax);
        imageView.setX(fMax);
        boolean z10 = i17 < (rect.top + getActionBarHeight()) + i11;
        imageView2.setVisibility(z10 ? 0 : 8);
        imageView.setVisibility(z10 ? 8 : 0);
        if (z10) {
            i17 = iMax;
        }
        PopupWindow popupWindow = this.f10260o;
        if (popupWindow != null) {
            if (i17 >= rect.bottom) {
                dismiss();
                return;
            } else {
                popupWindow.update(iMax2, i17, -1, -1);
                return;
            }
        }
        b();
        if (weakReference.get() != null) {
            weakReference.get().getViewTreeObserver().addOnScrollChangedListener(this.f10262q);
        }
        try {
            ViewGroup viewGroup = (ViewGroup) getParent();
            if (viewGroup != null) {
                viewGroup.removeView(this);
            }
        } catch (Exception unused3) {
        }
        PopupWindow popupWindow2 = new PopupWindow(this, this.f10258m, this.f10259n);
        this.f10260o = popupWindow2;
        if (!this.f10247b) {
            popupWindow2.setOutsideTouchable(true);
        }
        PopupWindow.OnDismissListener onDismissListener = this.f10261p;
        if (onDismissListener != null) {
            this.f10260o.setOnDismissListener(onDismissListener);
        }
        long j10 = this.f10246a;
        if (j10 > 0) {
            postDelayed(new c(), j10);
        }
        this.f10260o.setTouchable(true);
        if (this.f10248c) {
            this.f10260o.setFocusable(true);
        }
        this.f10260o.showAtLocation(view, 0, iMax2, i17);
    }

    public final void b() {
        if (this.f10257l.get() != null) {
            this.f10257l.get().getViewTreeObserver().removeOnScrollChangedListener(this.f10262q);
        }
    }

    public void dismiss() {
        try {
            b();
            PopupWindow popupWindow = this.f10260o;
            if (popupWindow != null) {
                popupWindow.dismiss();
            }
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        dismiss();
    }

    public void setOnDismissListener(PopupWindow.OnDismissListener onDismissListener) {
        this.f10261p = onDismissListener;
    }

    public void setOnToolTipViewClickedListener(d dVar) {
    }

    public void show() {
        a();
    }
}
