package iy;

import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.annotation.IdRes;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeaicart.ui.dialog.n;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import kotlin.Result;
import kotlin.g;
import kotlin.jvm.internal.i;
import kotlin.l;
import kotlin.text.t;
import kotlin.text.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final View a;

    @NotNull
    public final SparseArray<View> b;

    public a(@NotNull View view) {
        i.f(view, "rootView");
        this.a = view;
        this.b = new SparseArray<>();
    }

    public static void a(View view, kv1.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-89088479")) {
            iSurgeon.surgeon$dispatch("-89088479", new Object[]{aVar, view});
        } else {
            aVar.invoke();
        }
    }

    @Nullable
    public final <T extends View> T b(@IdRes int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "549547673")) {
            return (T) iSurgeon.surgeon$dispatch("549547673", new Object[]{this, Integer.valueOf(i)});
        }
        SparseArray<View> sparseArray = this.b;
        T t = (T) sparseArray.get(i);
        if (t == null && (t = (T) this.a.findViewById(i)) != null) {
            sparseArray.put(i, t);
        }
        if (t != null) {
            return t;
        }
        return null;
    }

    @NotNull
    public final View c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1567575013") ? (View) iSurgeon.surgeon$dispatch("1567575013", new Object[]{this}) : this.a;
    }

    public final String d(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1212599027")) {
            return (String) iSurgeon.surgeon$dispatch("1212599027", new Object[]{this, str});
        }
        String string = w.X(str).toString();
        return t.t(string, "#", false) ? string : "#".concat(string);
    }

    public final void e(float f) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "777710891")) {
            iSurgeon.surgeon$dispatch("777710891", new Object[]{this, 2131362918, Float.valueOf(f)});
            return;
        }
        View viewB = b(2131362918);
        if (viewB == null) {
            return;
        }
        viewB.setAlpha(f);
    }

    public final void f(@Nullable Drawable drawable) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-836828425")) {
            iSurgeon.surgeon$dispatch("-836828425", new Object[]{this, 2131362918, drawable});
            return;
        }
        View viewB = b(2131362918);
        if (viewB == null) {
            return;
        }
        viewB.setBackground(drawable);
    }

    public final void g(@NotNull String str) {
        l lVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1021500086")) {
            iSurgeon.surgeon$dispatch("1021500086", new Object[]{this, 2131362670, str});
            return;
        }
        try {
            int color = Color.parseColor(d(str));
            View viewB = b(2131362670);
            if (viewB != null) {
                viewB.setBackgroundColor(color);
                lVar = l.a;
            } else {
                lVar = null;
            }
            Result.constructor-impl(lVar);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }

    public final void h(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1531005866")) {
            iSurgeon.surgeon$dispatch("1531005866", new Object[]{this, 2131362672, Boolean.valueOf(z)});
            return;
        }
        TextView textView = (TextView) b(2131362672);
        if (textView != null) {
            textView.setTypeface(null, z ? 1 : 0);
        }
    }

    public final void i(@ColorInt int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "662222321")) {
            iSurgeon.surgeon$dispatch("662222321", new Object[]{this, 2131362480, Integer.valueOf(i)});
            return;
        }
        ImageView imageView = (ImageView) b(2131362480);
        if (imageView != null) {
            imageView.setColorFilter(i);
        }
    }

    public final void j(@NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1774624612")) {
            iSurgeon.surgeon$dispatch("-1774624612", new Object[]{this, 2131362480, str});
            return;
        }
        try {
            PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(Color.parseColor(d(str)), PorterDuff.Mode.SRC_IN);
            ImageView imageView = (ImageView) b(2131362480);
            if (imageView != null) {
                imageView.setColorFilter(porterDuffColorFilter);
            }
            Result.constructor-impl(l.a);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }

    public final void k(@IdRes int i, @Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-743915470")) {
            iSurgeon.surgeon$dispatch("-743915470", new Object[]{this, Integer.valueOf(i), str});
            return;
        }
        View viewB = b(i);
        if (viewB == null) {
            return;
        }
        viewB.setContentDescription(str);
    }

    public final void l(@IdRes int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1194055544")) {
            iSurgeon.surgeon$dispatch("-1194055544", new Object[]{this, Integer.valueOf(i), Boolean.FALSE});
            return;
        }
        View viewB = b(i);
        if (viewB == null || Build.VERSION.SDK_INT < 29) {
            return;
        }
        try {
            View.class.getMethod("setForceDarkAllowed", Boolean.TYPE).invoke(viewB, Boolean.FALSE);
        } catch (Exception unused) {
        }
    }

    public final void m() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1354357731")) {
            iSurgeon.surgeon$dispatch("1354357731", new Object[]{this, 2131362918, 0, 0});
            return;
        }
        View viewB = b(2131362918);
        if (viewB != null) {
            float f = com.alibaba.felin.core.popup.a.c(viewB).density;
            ViewGroup.LayoutParams layoutParams = viewB.getLayoutParams();
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                int i = (int) (0 * f);
                marginLayoutParams.setMarginStart(i);
                marginLayoutParams.setMarginEnd(i);
                viewB.setLayoutParams(layoutParams);
            }
        }
    }

    public final void n() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1725271956")) {
            iSurgeon.surgeon$dispatch("1725271956", new Object[]{this, 2131364395, null});
            return;
        }
        ImageView imageView = (ImageView) b(2131364395);
        if (imageView != null) {
            imageView.setImageDrawable(null);
        }
    }

    public final void o(@IdRes int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "761429795")) {
            iSurgeon.surgeon$dispatch("761429795", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)});
            return;
        }
        ImageView imageView = (ImageView) b(i);
        if (imageView != null) {
            imageView.setImageResource(i2);
        }
    }

    public final void p(@IdRes int i, @NotNull kv1.a<l> aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-554107589")) {
            iSurgeon.surgeon$dispatch("-554107589", new Object[]{this, Integer.valueOf(i), aVar});
            return;
        }
        View viewB = b(i);
        if (viewB != null) {
            viewB.setOnClickListener(new n(aVar));
        }
    }

    public final void q(@IdRes int i, @Nullable String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1783346268")) {
            iSurgeon.surgeon$dispatch("1783346268", new Object[]{this, Integer.valueOf(i), str});
            return;
        }
        TextView textView = (TextView) b(i);
        if (textView == null) {
            return;
        }
        if (str == null) {
            str = InitSecurityBridge.BLANK_STRING;
        }
        textView.setText(str);
    }

    public final void r(@IdRes int i, @ColorInt int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1697337578")) {
            iSurgeon.surgeon$dispatch("-1697337578", new Object[]{this, Integer.valueOf(i), Integer.valueOf(i2)});
            return;
        }
        TextView textView = (TextView) b(i);
        if (textView != null) {
            textView.setTextColor(i2);
        }
    }

    public final void s(@IdRes int i, @NotNull String str) {
        l lVar;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "843331095")) {
            iSurgeon.surgeon$dispatch("843331095", new Object[]{this, Integer.valueOf(i), str});
            return;
        }
        try {
            int color = Color.parseColor(d(str));
            TextView textView = (TextView) b(i);
            if (textView != null) {
                textView.setTextColor(color);
                lVar = l.a;
            } else {
                lVar = null;
            }
            Result.constructor-impl(lVar);
        } catch (Throwable th) {
            Result.constructor-impl(g.a(th));
        }
    }

    public final void t(@IdRes int i, boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-828075907")) {
            iSurgeon.surgeon$dispatch("-828075907", new Object[]{this, Integer.valueOf(i), Boolean.valueOf(z)});
            return;
        }
        View viewB = b(i);
        if (viewB == null) {
            return;
        }
        viewB.setVisibility(z ? 0 : 8);
    }
}
