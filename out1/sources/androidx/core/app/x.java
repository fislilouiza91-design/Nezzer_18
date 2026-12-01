package androidx.core.app;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.util.TypedValue;
import android.widget.RemoteViews;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.core.graphics.drawable.IconCompat;
import java.io.InputStream;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public abstract class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public v f1760a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public CharSequence f1761b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public CharSequence f1762c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f1763d = false;

    @RequiresApi(16)
    public static class a {
        @DoNotInline
        public static void a(RemoteViews remoteViews, int i10, int i11, float f10) {
            remoteViews.setTextViewTextSize(i10, i11, f10);
        }

        @DoNotInline
        public static void b(RemoteViews remoteViews, int i10, int i11, int i12, int i13, int i14) {
            remoteViews.setViewPadding(i10, i11, i12, i13, i14);
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public abstract void a(y yVar);

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:27:0x00c2  */
    public final Bitmap b(@NonNull IconCompat iconCompat, int i10, int i11) {
        Drawable bitmapDrawable;
        Drawable drawableA;
        Drawable drawableE;
        Context context = this.f1760a.f1734a;
        iconCompat.a(context);
        int i12 = Build.VERSION.SDK_INT;
        if (i12 >= 23) {
            drawableE = IconCompat.a.e(iconCompat.k(context), context);
        } else {
            switch (iconCompat.f1836a) {
                case 1:
                    bitmapDrawable = new BitmapDrawable(context.getResources(), (Bitmap) iconCompat.f1837b);
                    break;
                case 2:
                    String strF = iconCompat.f();
                    if (TextUtils.isEmpty(strF)) {
                        strF = context.getPackageName();
                    }
                    Resources resourcesG = IconCompat.g(context, strF);
                    try {
                        int i13 = iconCompat.f1840e;
                        Resources.Theme theme = context.getTheme();
                        ThreadLocal<TypedValue> threadLocal = androidx.core.content.res.a.f1827a;
                        drawableA = androidx.core.content.res.a.C0015a.a(resourcesG, i13, theme);
                        bitmapDrawable = drawableA;
                    } catch (RuntimeException unused) {
                        String.format("Unable to load resource 0x%08x from pkg=%s", Integer.valueOf(iconCompat.f1840e), iconCompat.f1837b);
                        bitmapDrawable = null;
                    }
                    break;
                case 3:
                    bitmapDrawable = new BitmapDrawable(context.getResources(), BitmapFactory.decodeByteArray((byte[]) iconCompat.f1837b, iconCompat.f1840e, iconCompat.f1841f));
                    break;
                case 4:
                    InputStream inputStreamJ = iconCompat.j(context);
                    if (inputStreamJ == null) {
                        bitmapDrawable = null;
                    } else {
                        bitmapDrawable = new BitmapDrawable(context.getResources(), BitmapFactory.decodeStream(inputStreamJ));
                    }
                    break;
                case 5:
                    bitmapDrawable = new BitmapDrawable(context.getResources(), IconCompat.b((Bitmap) iconCompat.f1837b, false));
                    break;
                case 6:
                    InputStream inputStreamJ2 = iconCompat.j(context);
                    if (inputStreamJ2 == null) {
                        bitmapDrawable = null;
                    } else if (i12 < 26) {
                        bitmapDrawable = new BitmapDrawable(context.getResources(), IconCompat.b(BitmapFactory.decodeStream(inputStreamJ2), false));
                    } else {
                        drawableA = IconCompat.b.a(null, new BitmapDrawable(context.getResources(), BitmapFactory.decodeStream(inputStreamJ2)));
                        bitmapDrawable = drawableA;
                    }
                    break;
                default:
                    bitmapDrawable = null;
                    break;
            }
            if (bitmapDrawable != null && (iconCompat.f1842g != null || iconCompat.f1843h != IconCompat.f1835k)) {
                bitmapDrawable.mutate();
                p1.a.b.h(bitmapDrawable, iconCompat.f1842g);
                p1.a.b.i(bitmapDrawable, iconCompat.f1843h);
            }
            drawableE = bitmapDrawable;
        }
        int intrinsicWidth = i11 == 0 ? drawableE.getIntrinsicWidth() : i11;
        if (i11 == 0) {
            i11 = drawableE.getIntrinsicHeight();
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(intrinsicWidth, i11, Bitmap.Config.ARGB_8888);
        drawableE.setBounds(0, 0, intrinsicWidth, i11);
        if (i10 != 0) {
            drawableE.mutate().setColorFilter(new PorterDuffColorFilter(i10, PorterDuff.Mode.SRC_IN));
        }
        drawableE.draw(new Canvas(bitmapCreateBitmap));
        return bitmapCreateBitmap;
    }

    public final Bitmap c(int i10, int i11, int i12, int i13) {
        if (i13 == 0) {
            i13 = 0;
        }
        Context context = this.f1760a.f1734a;
        PorterDuff.Mode mode = IconCompat.f1835k;
        context.getClass();
        Bitmap bitmapB = b(IconCompat.c(context.getResources(), context.getPackageName(), 2131233544), i13, i11);
        Canvas canvas = new Canvas(bitmapB);
        Drawable drawableMutate = this.f1760a.f1734a.getResources().getDrawable(i10).mutate();
        drawableMutate.setFilterBitmap(true);
        int i14 = (i11 - i12) / 2;
        int i15 = i12 + i14;
        drawableMutate.setBounds(i14, i14, i15, i15);
        drawableMutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_ATOP));
        drawableMutate.draw(canvas);
        return bitmapB;
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public abstract String d();

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public RemoteViews e() {
        return null;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public RemoteViews f() {
        return null;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public RemoteViews g() {
        return null;
    }
}
