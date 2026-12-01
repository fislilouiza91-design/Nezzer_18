package com.google.android.material.bottomsheet;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.annotation.LayoutRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StyleRes;
import androidx.appcompat.app.AppCompatDialog;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.d1;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.uc.crashsdk.export.LogType;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class h extends AppCompatDialog {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ int f44983k = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public BottomSheetBehavior<FrameLayout> f44984a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public FrameLayout f44985b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public CoordinatorLayout f44986c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public FrameLayout f44987d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f44988e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f44989f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f44990g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public b f44991h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f44992i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NonNull
    public final a f44993j;

    public class a extends BottomSheetBehavior.d {
        public a() {
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.d
        public final void a(@NonNull View view, float f12) {
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.d
        public final void b(@NonNull View view, int i12) {
            if (i12 == 5) {
                h.this.cancel();
            }
        }
    }

    public static class b extends BottomSheetBehavior.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f44995a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f44996b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final WindowInsetsCompat f44997c;

        public b(View view, WindowInsetsCompat windowInsetsCompat) {
            ColorStateList colorStateListG;
            this.f44997c = windowInsetsCompat;
            boolean z12 = Build.VERSION.SDK_INT >= 23 && (view.getSystemUiVisibility() & 8192) != 0;
            this.f44996b = z12;
            MaterialShapeDrawable materialShapeDrawable = BottomSheetBehavior.D(view).f44947i;
            if (materialShapeDrawable != null) {
                colorStateListG = materialShapeDrawable.getFillColor();
            } else {
                WeakHashMap<View, d1> weakHashMap = ViewCompat.f2417a;
                colorStateListG = ViewCompat.i.g(view);
            }
            if (colorStateListG != null) {
                this.f44995a = fj1.a.d(colorStateListG.getDefaultColor());
            } else if (view.getBackground() instanceof ColorDrawable) {
                this.f44995a = fj1.a.d(((ColorDrawable) view.getBackground()).getColor());
            } else {
                this.f44995a = z12;
            }
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.d
        public final void a(@NonNull View view, float f12) {
            c(view);
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.d
        public final void b(@NonNull View view, int i12) {
            c(view);
        }

        public final void c(View view) {
            int top = view.getTop();
            WindowInsetsCompat windowInsetsCompat = this.f44997c;
            if (top < windowInsetsCompat.d()) {
                int i12 = h.f44983k;
                if (Build.VERSION.SDK_INT >= 23) {
                    int systemUiVisibility = view.getSystemUiVisibility();
                    view.setSystemUiVisibility(this.f44995a ? systemUiVisibility | 8192 : systemUiVisibility & (-8193));
                }
                view.setPadding(view.getPaddingLeft(), windowInsetsCompat.d() - view.getTop(), view.getPaddingRight(), view.getPaddingBottom());
                return;
            }
            if (view.getTop() != 0) {
                int i13 = h.f44983k;
                if (Build.VERSION.SDK_INT >= 23) {
                    int systemUiVisibility2 = view.getSystemUiVisibility();
                    view.setSystemUiVisibility(this.f44996b ? systemUiVisibility2 | 8192 : systemUiVisibility2 & (-8193));
                }
                view.setPadding(view.getPaddingLeft(), 0, view.getPaddingRight(), view.getPaddingBottom());
            }
        }
    }

    public h(@NonNull Context context) {
        this(context, 0);
        this.f44992i = getContext().getTheme().obtainStyledAttributes(new int[]{2130969248}).getBoolean(0, false);
    }

    public final void b() {
        if (this.f44985b == null) {
            FrameLayout frameLayout = (FrameLayout) View.inflate(getContext(), 2131559057, null);
            this.f44985b = frameLayout;
            this.f44986c = (CoordinatorLayout) frameLayout.findViewById(2131362966);
            FrameLayout frameLayout2 = (FrameLayout) this.f44985b.findViewById(2131363070);
            this.f44987d = frameLayout2;
            BottomSheetBehavior<FrameLayout> bottomSheetBehaviorD = BottomSheetBehavior.D(frameLayout2);
            this.f44984a = bottomSheetBehaviorD;
            a aVar = this.f44993j;
            ArrayList<BottomSheetBehavior.d> arrayList = bottomSheetBehaviorD.P;
            if (!arrayList.contains(aVar)) {
                arrayList.add(aVar);
            }
            this.f44984a.F(this.f44988e);
        }
    }

    @NonNull
    public final BottomSheetBehavior<FrameLayout> c() {
        if (this.f44984a == null) {
            b();
        }
        return this.f44984a;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void cancel() {
        c();
        super.cancel();
    }

    public final FrameLayout d(@Nullable View view, int i12, @Nullable ViewGroup.LayoutParams layoutParams) {
        b();
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) this.f44985b.findViewById(2131362966);
        if (i12 != 0 && view == null) {
            view = getLayoutInflater().inflate(i12, (ViewGroup) coordinatorLayout, false);
        }
        if (this.f44992i) {
            FrameLayout frameLayout = this.f44987d;
            d dVar = new d(this);
            WeakHashMap<View, d1> weakHashMap = ViewCompat.f2417a;
            ViewCompat.i.u(frameLayout, dVar);
        }
        this.f44987d.removeAllViews();
        if (layoutParams == null) {
            this.f44987d.addView(view);
        } else {
            this.f44987d.addView(view, layoutParams);
        }
        coordinatorLayout.findViewById(2131366927).setOnClickListener(new e(this));
        ViewCompat.p(this.f44987d, new f(this));
        this.f44987d.setOnTouchListener(new g());
        return this.f44985b;
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        Window window = getWindow();
        if (window != null) {
            boolean z12 = this.f44992i && Color.alpha(window.getNavigationBarColor()) < 255;
            FrameLayout frameLayout = this.f44985b;
            if (frameLayout != null) {
                frameLayout.setFitsSystemWindows(!z12);
            }
            CoordinatorLayout coordinatorLayout = this.f44986c;
            if (coordinatorLayout != null) {
                coordinatorLayout.setFitsSystemWindows(!z12);
            }
            if (z12) {
                window.getDecorView().setSystemUiVisibility(LogType.UNEXP_OTHER);
            }
        }
    }

    @Override // androidx.appcompat.app.AppCompatDialog, androidx.p003activity.j, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null) {
            int i12 = Build.VERSION.SDK_INT;
            window.setStatusBarColor(0);
            window.addFlags(Integer.MIN_VALUE);
            if (i12 < 23) {
                window.addFlags(67108864);
            }
            window.setLayout(-1, -1);
        }
    }

    @Override // androidx.p003activity.j, android.app.Dialog
    public void onStart() {
        super.onStart();
        BottomSheetBehavior<FrameLayout> bottomSheetBehavior = this.f44984a;
        if (bottomSheetBehavior == null || bottomSheetBehavior.F != 5) {
            return;
        }
        bottomSheetBehavior.H(4);
    }

    @Override // android.app.Dialog
    public void setCancelable(boolean z12) {
        super.setCancelable(z12);
        if (this.f44988e != z12) {
            this.f44988e = z12;
            BottomSheetBehavior<FrameLayout> bottomSheetBehavior = this.f44984a;
            if (bottomSheetBehavior != null) {
                bottomSheetBehavior.F(z12);
            }
        }
    }

    @Override // android.app.Dialog
    public final void setCanceledOnTouchOutside(boolean z12) {
        super.setCanceledOnTouchOutside(z12);
        if (z12 && !this.f44988e) {
            this.f44988e = true;
        }
        this.f44989f = z12;
        this.f44990g = true;
    }

    @Override // androidx.appcompat.app.AppCompatDialog, androidx.p003activity.j, android.app.Dialog
    public final void setContentView(@LayoutRes int i12) {
        super.setContentView(d(null, i12, null));
    }

    @Override // androidx.appcompat.app.AppCompatDialog, androidx.p003activity.j, android.app.Dialog
    public final void setContentView(View view) {
        super.setContentView(d(view, 0, null));
    }

    @Override // androidx.appcompat.app.AppCompatDialog, androidx.p003activity.j, android.app.Dialog
    public final void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        super.setContentView(d(view, 0, layoutParams));
    }

    public h(@NonNull Context context, @StyleRes int i12) {
        if (i12 == 0) {
            TypedValue typedValue = new TypedValue();
            i12 = context.getTheme().resolveAttribute(2130968761, typedValue, true) ? typedValue.resourceId : 2131952597;
        }
        super(context, i12);
        this.f44988e = true;
        this.f44989f = true;
        this.f44993j = new a();
        supportRequestWindowFeature(1);
        this.f44992i = getContext().getTheme().obtainStyledAttributes(new int[]{2130969248}).getBoolean(0, false);
    }
}
