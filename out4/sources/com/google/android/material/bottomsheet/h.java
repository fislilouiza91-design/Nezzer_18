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
import com.google.android.material.shape.MaterialShapeDrawable;
import com.taobao.accs.data.Message;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class h extends AppCompatDialog {
    public static final /* synthetic */ int k = 0;
    public BottomSheetBehavior<FrameLayout> a;
    public FrameLayout b;
    public CoordinatorLayout c;
    public FrameLayout d;
    public boolean e;
    public boolean f;
    public boolean g;
    public b h;
    public final boolean i;

    @NonNull
    public final a j;

    public class a extends BottomSheetBehavior.d {
        public a() {
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.d
        public final void a(@NonNull View view, float f) {
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.d
        public final void b(@NonNull View view, int i) {
            if (i == 5) {
                h.this.cancel();
            }
        }
    }

    public static class b extends BottomSheetBehavior.d {
        public final boolean a;
        public final boolean b;
        public final WindowInsetsCompat c;

        public b(View view, WindowInsetsCompat windowInsetsCompat) {
            ColorStateList colorStateListG;
            this.c = windowInsetsCompat;
            boolean z = Build.VERSION.SDK_INT >= 23 && (view.getSystemUiVisibility() & Message.FLAG_REQ_BIT2) != 0;
            this.b = z;
            MaterialShapeDrawable materialShapeDrawable = BottomSheetBehavior.D(view).i;
            if (materialShapeDrawable != null) {
                colorStateListG = materialShapeDrawable.getFillColor();
            } else {
                WeakHashMap weakHashMap = ViewCompat.a;
                colorStateListG = ViewCompat.i.g(view);
            }
            if (colorStateListG != null) {
                this.a = fj1.a.d(colorStateListG.getDefaultColor());
            } else if (view.getBackground() instanceof ColorDrawable) {
                this.a = fj1.a.d(((ColorDrawable) view.getBackground()).getColor());
            } else {
                this.a = z;
            }
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.d
        public final void a(@NonNull View view, float f) {
            c(view);
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.d
        public final void b(@NonNull View view, int i) {
            c(view);
        }

        public final void c(View view) {
            int top = view.getTop();
            WindowInsetsCompat windowInsetsCompat = this.c;
            if (top < windowInsetsCompat.d()) {
                int i = h.k;
                if (Build.VERSION.SDK_INT >= 23) {
                    int systemUiVisibility = view.getSystemUiVisibility();
                    view.setSystemUiVisibility(this.a ? systemUiVisibility | Message.FLAG_REQ_BIT2 : systemUiVisibility & (-8193));
                }
                view.setPadding(view.getPaddingLeft(), windowInsetsCompat.d() - view.getTop(), view.getPaddingRight(), view.getPaddingBottom());
                return;
            }
            if (view.getTop() != 0) {
                int i2 = h.k;
                if (Build.VERSION.SDK_INT >= 23) {
                    int systemUiVisibility2 = view.getSystemUiVisibility();
                    view.setSystemUiVisibility(this.b ? systemUiVisibility2 | Message.FLAG_REQ_BIT2 : systemUiVisibility2 & (-8193));
                }
                view.setPadding(view.getPaddingLeft(), 0, view.getPaddingRight(), view.getPaddingBottom());
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public h(@NonNull Context context) {
        this(context, 0);
        this.i = getContext().getTheme().obtainStyledAttributes(new int[]{2130969248}).getBoolean(0, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b() {
        if (this.b == null) {
            FrameLayout frameLayout = (FrameLayout) View.inflate(getContext(), 2131559057, null);
            this.b = frameLayout;
            this.c = frameLayout.findViewById(2131362966);
            FrameLayout frameLayout2 = (FrameLayout) this.b.findViewById(2131363070);
            this.d = frameLayout2;
            BottomSheetBehavior<FrameLayout> bottomSheetBehaviorD = BottomSheetBehavior.D(frameLayout2);
            this.a = bottomSheetBehaviorD;
            a aVar = this.j;
            ArrayList<BottomSheetBehavior.d> arrayList = bottomSheetBehaviorD.P;
            if (!arrayList.contains(aVar)) {
                arrayList.add(aVar);
            }
            this.a.F(this.e);
        }
    }

    @NonNull
    public final BottomSheetBehavior<FrameLayout> c() {
        if (this.a == null) {
            b();
        }
        return this.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void cancel() {
        c();
        super/*android.app.Dialog*/.cancel();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final FrameLayout d(@Nullable View view, int i, @Nullable ViewGroup.LayoutParams layoutParams) {
        b();
        CoordinatorLayout coordinatorLayoutFindViewById = this.b.findViewById(2131362966);
        if (i != 0 && view == null) {
            view = getLayoutInflater().inflate(i, (ViewGroup) coordinatorLayoutFindViewById, false);
        }
        if (this.i) {
            FrameLayout frameLayout = this.d;
            d dVar = new d(this);
            WeakHashMap weakHashMap = ViewCompat.a;
            ViewCompat.i.u(frameLayout, dVar);
        }
        this.d.removeAllViews();
        if (layoutParams == null) {
            this.d.addView(view);
        } else {
            this.d.addView(view, layoutParams);
        }
        coordinatorLayoutFindViewById.findViewById(2131366927).setOnClickListener(new e(this));
        ViewCompat.p(this.d, new f(this));
        this.d.setOnTouchListener(new g());
        return this.b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void onAttachedToWindow() {
        super/*android.app.Dialog*/.onAttachedToWindow();
        Window window = getWindow();
        if (window != null) {
            boolean z = this.i && Color.alpha(window.getNavigationBarColor()) < 255;
            FrameLayout frameLayout = this.b;
            if (frameLayout != null) {
                frameLayout.setFitsSystemWindows(!z);
            }
            CoordinatorLayout coordinatorLayout = this.c;
            if (coordinatorLayout != null) {
                coordinatorLayout.setFitsSystemWindows(!z);
            }
            if (z) {
                window.getDecorView().setSystemUiVisibility(768);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null) {
            int i = Build.VERSION.SDK_INT;
            window.setStatusBarColor(0);
            window.addFlags(Integer.MIN_VALUE);
            if (i < 23) {
                window.addFlags(67108864);
            }
            window.setLayout(-1, -1);
        }
    }

    public void onStart() {
        super/*androidx.activity.j*/.onStart();
        BottomSheetBehavior<FrameLayout> bottomSheetBehavior = this.a;
        if (bottomSheetBehavior == null || bottomSheetBehavior.F != 5) {
            return;
        }
        bottomSheetBehavior.H(4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setCancelable(boolean z) {
        super/*android.app.Dialog*/.setCancelable(z);
        if (this.e != z) {
            this.e = z;
            BottomSheetBehavior<FrameLayout> bottomSheetBehavior = this.a;
            if (bottomSheetBehavior != null) {
                bottomSheetBehavior.F(z);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setCanceledOnTouchOutside(boolean z) {
        super/*android.app.Dialog*/.setCanceledOnTouchOutside(z);
        if (z && !this.e) {
            this.e = true;
        }
        this.f = z;
        this.g = true;
    }

    public final void setContentView(@LayoutRes int i) {
        super.setContentView(d(null, i, null));
    }

    public final void setContentView(View view) {
        super.setContentView(d(view, 0, null));
    }

    public final void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        super.setContentView(d(view, 0, layoutParams));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public h(@NonNull Context context, @StyleRes int i) {
        if (i == 0) {
            TypedValue typedValue = new TypedValue();
            i = context.getTheme().resolveAttribute(2130968761, typedValue, true) ? typedValue.resourceId : 2131952597;
        }
        super(context, i);
        this.e = true;
        this.f = true;
        this.j = new a();
        supportRequestWindowFeature(1);
        this.i = getContext().getTheme().obtainStyledAttributes(new int[]{2130969248}).getBoolean(0, false);
    }
}
