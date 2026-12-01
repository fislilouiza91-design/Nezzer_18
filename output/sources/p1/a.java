package p1;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.DrawableContainer;
import android.graphics.drawable.InsetDrawable;
import android.os.Build;
import android.util.AttributeSet;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import java.io.IOException;
import java.lang.reflect.Method;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Method f65374a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f65375b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static Method f65376c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static boolean f65377d;

    /* JADX INFO: renamed from: p1.a$a, reason: collision with other inner class name */
    @RequiresApi(19)
    public static class C0840a {
        @DoNotInline
        public static int a(Drawable drawable) {
            return drawable.getAlpha();
        }

        @DoNotInline
        public static Drawable b(DrawableContainer.DrawableContainerState drawableContainerState, int i12) {
            return drawableContainerState.getChild(i12);
        }

        @DoNotInline
        public static Drawable c(InsetDrawable insetDrawable) {
            return insetDrawable.getDrawable();
        }

        @DoNotInline
        public static boolean d(Drawable drawable) {
            return drawable.isAutoMirrored();
        }

        @DoNotInline
        public static void e(Drawable drawable, boolean z12) {
            drawable.setAutoMirrored(z12);
        }
    }

    @RequiresApi(21)
    public static class b {
        @DoNotInline
        public static void a(Drawable drawable, Resources.Theme theme) {
            drawable.applyTheme(theme);
        }

        @DoNotInline
        public static boolean b(Drawable drawable) {
            return drawable.canApplyTheme();
        }

        @DoNotInline
        public static ColorFilter c(Drawable drawable) {
            return drawable.getColorFilter();
        }

        @DoNotInline
        public static void d(Drawable drawable, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
            drawable.inflate(resources, xmlPullParser, attributeSet, theme);
        }

        @DoNotInline
        public static void e(Drawable drawable, float f12, float f13) {
            drawable.setHotspot(f12, f13);
        }

        @DoNotInline
        public static void f(Drawable drawable, int i12, int i13, int i14, int i15) {
            drawable.setHotspotBounds(i12, i13, i14, i15);
        }

        @DoNotInline
        public static void g(Drawable drawable, int i12) {
            drawable.setTint(i12);
        }

        @DoNotInline
        public static void h(Drawable drawable, ColorStateList colorStateList) {
            drawable.setTintList(colorStateList);
        }

        @DoNotInline
        public static void i(Drawable drawable, PorterDuff.Mode mode) {
            drawable.setTintMode(mode);
        }
    }

    @RequiresApi(23)
    public static class c {
        @DoNotInline
        public static int a(Drawable drawable) {
            return drawable.getLayoutDirection();
        }

        @DoNotInline
        public static boolean b(Drawable drawable, int i12) {
            return drawable.setLayoutDirection(i12);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void a(@NonNull Drawable drawable) {
        DrawableContainer.DrawableContainerState drawableContainerState;
        if (Build.VERSION.SDK_INT >= 23) {
            drawable.clearColorFilter();
            return;
        }
        drawable.clearColorFilter();
        if (drawable instanceof InsetDrawable) {
            a(C0840a.c((InsetDrawable) drawable));
            return;
        }
        if (drawable instanceof f) {
            a(((f) drawable).a());
            return;
        }
        if (!(drawable instanceof DrawableContainer) || (drawableContainerState = (DrawableContainer.DrawableContainerState) ((DrawableContainer) drawable).getConstantState()) == null) {
            return;
        }
        int childCount = drawableContainerState.getChildCount();
        for (int i12 = 0; i12 < childCount; i12++) {
            Drawable drawableB = C0840a.b(drawableContainerState, i12);
            if (drawableB != null) {
                a(drawableB);
            }
        }
    }

    public static int b(@NonNull Drawable drawable) {
        if (Build.VERSION.SDK_INT >= 23) {
            return c.a(drawable);
        }
        if (!f65377d) {
            try {
                Method declaredMethod = Drawable.class.getDeclaredMethod("getLayoutDirection", new Class[0]);
                f65376c = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (NoSuchMethodException unused) {
            }
            f65377d = true;
        }
        Method method = f65376c;
        if (method != null) {
            try {
                return ((Integer) method.invoke(drawable, new Object[0])).intValue();
            } catch (Exception unused2) {
                f65376c = null;
            }
        }
        return 0;
    }

    public static boolean c(@NonNull Drawable drawable, int i12) {
        if (Build.VERSION.SDK_INT >= 23) {
            return c.b(drawable, i12);
        }
        if (!f65375b) {
            try {
                Method declaredMethod = Drawable.class.getDeclaredMethod("setLayoutDirection", Integer.TYPE);
                f65374a = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (NoSuchMethodException unused) {
            }
            f65375b = true;
        }
        Method method = f65374a;
        if (method != null) {
            try {
                method.invoke(drawable, Integer.valueOf(i12));
                return true;
            } catch (Exception unused2) {
                f65374a = null;
            }
        }
        return false;
    }

    @NonNull
    public static Drawable d(@NonNull Drawable drawable) {
        if (Build.VERSION.SDK_INT >= 23 || (drawable instanceof e)) {
            return drawable;
        }
        h hVar = new h();
        hVar.f65395d = hVar.d();
        hVar.b(drawable);
        if (h.f65398h == null) {
            try {
                h.f65398h = Drawable.class.getDeclaredMethod("isProjected", new Class[0]);
            } catch (Exception unused) {
            }
        }
        return hVar;
    }
}
