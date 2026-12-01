package androidx.core.graphics.drawable;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Shader;
import android.graphics.drawable.AdaptiveIconDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.Build;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.DoNotInline;
import androidx.annotation.DrawableRes;
import androidx.annotation.IdRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.versionedparcelable.CustomVersionedParcelable;
import com.aliexpress.module.global.payment.wallet.widget.MMYYInputEditText;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import com.taobao.alivfsadapter.MonitorCacheEvent;
import com.taobao.analysis.v3.Constants;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.reflect.InvocationTargetException;
import java.util.Objects;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class IconCompat extends CustomVersionedParcelable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final PorterDuff.Mode f2363k = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public int f2364a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f2365b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public byte[] f2366c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public Parcelable f2367d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public int f2368e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public int f2369f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public ColorStateList f2370g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public PorterDuff.Mode f2371h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public String f2372i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public String f2373j;

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public @interface IconType {
    }

    @RequiresApi(23)
    public static class a {
        @DrawableRes
        @IdRes
        public static int a(@NonNull Object obj) {
            if (Build.VERSION.SDK_INT >= 28) {
                return c.a(obj);
            }
            try {
                return ((Integer) obj.getClass().getMethod("getResId", new Class[0]).invoke(obj, new Object[0])).intValue();
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
                return 0;
            }
        }

        @Nullable
        public static String b(@NonNull Object obj) {
            if (Build.VERSION.SDK_INT >= 28) {
                return c.b(obj);
            }
            try {
                return (String) obj.getClass().getMethod("getResPackage", new Class[0]).invoke(obj, new Object[0]);
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
                return null;
            }
        }

        public static int c(@NonNull Object obj) {
            if (Build.VERSION.SDK_INT >= 28) {
                return c.c(obj);
            }
            try {
                return ((Integer) obj.getClass().getMethod("getType", new Class[0]).invoke(obj, new Object[0])).intValue();
            } catch (IllegalAccessException unused) {
                Objects.toString(obj);
                return -1;
            } catch (NoSuchMethodException unused2) {
                Objects.toString(obj);
                return -1;
            } catch (InvocationTargetException unused3) {
                Objects.toString(obj);
                return -1;
            }
        }

        @Nullable
        @DoNotInline
        public static Uri d(@NonNull Object obj) {
            if (Build.VERSION.SDK_INT >= 28) {
                return c.d(obj);
            }
            try {
                return (Uri) obj.getClass().getMethod("getUri", new Class[0]).invoke(obj, new Object[0]);
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
                return null;
            }
        }

        @DoNotInline
        public static Drawable e(Icon icon, Context context) {
            return icon.loadDrawable(context);
        }

        @DoNotInline
        public static Icon f(IconCompat iconCompat, Context context) {
            Icon iconCreateWithBitmap;
            switch (iconCompat.f2364a) {
                case -1:
                    return (Icon) iconCompat.f2365b;
                case 0:
                default:
                    throw new IllegalArgumentException("Unknown type");
                case 1:
                    iconCreateWithBitmap = Icon.createWithBitmap((Bitmap) iconCompat.f2365b);
                    break;
                case 2:
                    iconCreateWithBitmap = Icon.createWithResource(iconCompat.f(), iconCompat.f2368e);
                    break;
                case 3:
                    iconCreateWithBitmap = Icon.createWithData((byte[]) iconCompat.f2365b, iconCompat.f2368e, iconCompat.f2369f);
                    break;
                case 4:
                    iconCreateWithBitmap = Icon.createWithContentUri((String) iconCompat.f2365b);
                    break;
                case 5:
                    iconCreateWithBitmap = Build.VERSION.SDK_INT < 26 ? Icon.createWithBitmap(IconCompat.b((Bitmap) iconCompat.f2365b, false)) : b.b((Bitmap) iconCompat.f2365b);
                    break;
                case 6:
                    int i12 = Build.VERSION.SDK_INT;
                    if (i12 >= 30) {
                        iconCreateWithBitmap = d.a(iconCompat.i());
                    } else {
                        if (context == null) {
                            throw new IllegalArgumentException("Context is required to resolve the file uri of the icon: " + iconCompat.i());
                        }
                        InputStream inputStreamJ = iconCompat.j(context);
                        if (inputStreamJ == null) {
                            throw new IllegalStateException("Cannot load adaptive icon from uri: " + iconCompat.i());
                        }
                        if (i12 < 26) {
                            iconCreateWithBitmap = Icon.createWithBitmap(IconCompat.b(BitmapFactory.decodeStream(inputStreamJ), false));
                        } else {
                            iconCreateWithBitmap = b.b(BitmapFactory.decodeStream(inputStreamJ));
                        }
                    }
                    break;
            }
            ColorStateList colorStateList = iconCompat.f2370g;
            if (colorStateList != null) {
                iconCreateWithBitmap.setTintList(colorStateList);
            }
            PorterDuff.Mode mode = iconCompat.f2371h;
            if (mode != IconCompat.f2363k) {
                iconCreateWithBitmap.setTintMode(mode);
            }
            return iconCreateWithBitmap;
        }
    }

    @RequiresApi(26)
    public static class b {
        @DoNotInline
        public static Drawable a(Drawable drawable, Drawable drawable2) {
            return new AdaptiveIconDrawable(drawable, drawable2);
        }

        @DoNotInline
        public static Icon b(Bitmap bitmap) {
            return Icon.createWithAdaptiveBitmap(bitmap);
        }
    }

    @RequiresApi(28)
    public static class c {
        @DoNotInline
        public static int a(Object obj) {
            return ((Icon) obj).getResId();
        }

        @DoNotInline
        public static String b(Object obj) {
            return ((Icon) obj).getResPackage();
        }

        @DoNotInline
        public static int c(Object obj) {
            return ((Icon) obj).getType();
        }

        @DoNotInline
        public static Uri d(Object obj) {
            return ((Icon) obj).getUri();
        }
    }

    @RequiresApi(30)
    public static class d {
        @DoNotInline
        public static Icon a(Uri uri) {
            return Icon.createWithAdaptiveBitmapContentUri(uri);
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public IconCompat() {
        this.f2364a = -1;
        this.f2366c = null;
        this.f2367d = null;
        this.f2368e = 0;
        this.f2369f = 0;
        this.f2370g = null;
        this.f2371h = f2363k;
        this.f2372i = null;
    }

    @VisibleForTesting
    public static Bitmap b(Bitmap bitmap, boolean z12) {
        int iMin = (int) (Math.min(bitmap.getWidth(), bitmap.getHeight()) * 0.6666667f);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iMin, iMin, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint(3);
        float f12 = iMin;
        float f13 = 0.5f * f12;
        float f14 = 0.9166667f * f13;
        if (z12) {
            float f15 = 0.010416667f * f12;
            paint.setColor(0);
            paint.setShadowLayer(f15, 0.0f, f12 * 0.020833334f, 1023410176);
            canvas.drawCircle(f13, f13, f14, paint);
            paint.setShadowLayer(f15, 0.0f, 0.0f, 503316480);
            canvas.drawCircle(f13, f13, f14, paint);
            paint.clearShadowLayer();
        }
        paint.setColor(-16777216);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
        Matrix matrix = new Matrix();
        matrix.setTranslate((-(bitmap.getWidth() - iMin)) / 2.0f, (-(bitmap.getHeight() - iMin)) / 2.0f);
        bitmapShader.setLocalMatrix(matrix);
        paint.setShader(bitmapShader);
        canvas.drawCircle(f13, f13, f14, paint);
        canvas.setBitmap(null);
        return bitmapCreateBitmap;
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public static IconCompat c(@Nullable Resources resources, @NonNull String str, @DrawableRes int i12) {
        str.getClass();
        if (i12 == 0) {
            throw new IllegalArgumentException("Drawable resource ID must not be 0");
        }
        IconCompat iconCompat = new IconCompat(2);
        iconCompat.f2368e = i12;
        if (resources != null) {
            try {
                iconCompat.f2365b = resources.getResourceName(i12);
            } catch (Resources.NotFoundException unused) {
                throw new IllegalArgumentException("Icon resource cannot be found");
            }
        } else {
            iconCompat.f2365b = str;
        }
        iconCompat.f2373j = str;
        return iconCompat;
    }

    public static Resources g(Context context, String str) {
        if ("android".equals(str)) {
            return Resources.getSystem();
        }
        PackageManager packageManager = context.getPackageManager();
        try {
            ApplicationInfo applicationInfo = packageManager.getApplicationInfo(str, 8192);
            if (applicationInfo != null) {
                return packageManager.getResourcesForApplication(applicationInfo);
            }
            return null;
        } catch (PackageManager.NameNotFoundException unused) {
            StringBuilder sb2 = new StringBuilder("Unable to find pkg=");
            sb2.append(str);
            sb2.append(" for icon");
            return null;
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public final void a(@NonNull Context context) {
        Object obj;
        int identifier;
        if (this.f2364a != 2 || (obj = this.f2365b) == null) {
            return;
        }
        String str = (String) obj;
        if (str.contains(Constants.Symbol.COLON)) {
            String str2 = str.split(Constants.Symbol.COLON, -1)[1];
            String str3 = str2.split(MMYYInputEditText.Separator, -1)[0];
            String str4 = str2.split(MMYYInputEditText.Separator, -1)[1];
            String str5 = str.split(Constants.Symbol.COLON, -1)[0];
            if ("0_resource_name_obfuscated".equals(str4) || this.f2368e == (identifier = g(context, f()).getIdentifier(str4, str3, str5))) {
                return;
            }
            this.f2368e = identifier;
        }
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public final Bitmap d() {
        int i12 = this.f2364a;
        if (i12 == -1 && Build.VERSION.SDK_INT >= 23) {
            Object obj = this.f2365b;
            if (obj instanceof Bitmap) {
                return (Bitmap) obj;
            }
            return null;
        }
        if (i12 == 1) {
            return (Bitmap) this.f2365b;
        }
        if (i12 == 5) {
            return b((Bitmap) this.f2365b, true);
        }
        throw new IllegalStateException("called getBitmap() on " + this);
    }

    @DrawableRes
    public final int e() {
        int i12 = this.f2364a;
        if (i12 == -1 && Build.VERSION.SDK_INT >= 23) {
            return a.a(this.f2365b);
        }
        if (i12 == 2) {
            return this.f2368e;
        }
        throw new IllegalStateException("called getResId() on " + this);
    }

    @NonNull
    public final String f() {
        int i12 = this.f2364a;
        if (i12 == -1 && Build.VERSION.SDK_INT >= 23) {
            return a.b(this.f2365b);
        }
        if (i12 == 2) {
            String str = this.f2373j;
            return (str == null || TextUtils.isEmpty(str)) ? ((String) this.f2365b).split(Constants.Symbol.COLON, -1)[0] : this.f2373j;
        }
        throw new IllegalStateException("called getResPackage() on " + this);
    }

    public final int h() {
        int i12 = this.f2364a;
        return (i12 != -1 || Build.VERSION.SDK_INT < 23) ? i12 : a.c(this.f2365b);
    }

    @NonNull
    public final Uri i() {
        int i12 = this.f2364a;
        if (i12 == -1 && Build.VERSION.SDK_INT >= 23) {
            return a.d(this.f2365b);
        }
        if (i12 == 4 || i12 == 6) {
            return Uri.parse((String) this.f2365b);
        }
        throw new IllegalStateException("called getUri() on " + this);
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public final InputStream j(@NonNull Context context) {
        Uri uriI = i();
        String scheme = uriI.getScheme();
        if ("content".equals(scheme) || MonitorCacheEvent.CACHE_FILE.equals(scheme)) {
            try {
                return context.getContentResolver().openInputStream(uriI);
            } catch (Exception unused) {
                uriI.toString();
                return null;
            }
        }
        try {
            return new FileInputStream(new File((String) this.f2365b));
        } catch (FileNotFoundException unused2) {
            uriI.toString();
            return null;
        }
    }

    @NonNull
    @RequiresApi(23)
    public final Icon k(@Nullable Context context) {
        if (Build.VERSION.SDK_INT >= 23) {
            return a.f(this, context);
        }
        throw new UnsupportedOperationException("This method is only supported on API level 23+");
    }

    @NonNull
    public final String toString() {
        String str;
        if (this.f2364a == -1) {
            return String.valueOf(this.f2365b);
        }
        StringBuilder sb2 = new StringBuilder("Icon(typ=");
        switch (this.f2364a) {
            case 1:
                str = "BITMAP";
                break;
            case 2:
                str = "RESOURCE";
                break;
            case 3:
                str = "DATA";
                break;
            case 4:
                str = "URI";
                break;
            case 5:
                str = "BITMAP_MASKABLE";
                break;
            case 6:
                str = "URI_MASKABLE";
                break;
            default:
                str = GrsBaseInfo.CountryCodeSource.UNKNOWN;
                break;
        }
        sb2.append(str);
        switch (this.f2364a) {
            case 1:
            case 5:
                sb2.append(" size=");
                sb2.append(((Bitmap) this.f2365b).getWidth());
                sb2.append("x");
                sb2.append(((Bitmap) this.f2365b).getHeight());
                break;
            case 2:
                sb2.append(" pkg=");
                sb2.append(this.f2373j);
                sb2.append(" id=");
                sb2.append(String.format("0x%08x", Integer.valueOf(e())));
                break;
            case 3:
                sb2.append(" len=");
                sb2.append(this.f2368e);
                if (this.f2369f != 0) {
                    sb2.append(" off=");
                    sb2.append(this.f2369f);
                }
                break;
            case 4:
            case 6:
                sb2.append(" uri=");
                sb2.append(this.f2365b);
                break;
        }
        if (this.f2370g != null) {
            sb2.append(" tint=");
            sb2.append(this.f2370g);
        }
        if (this.f2371h != f2363k) {
            sb2.append(" mode=");
            sb2.append(this.f2371h);
        }
        sb2.append(")");
        return sb2.toString();
    }

    public IconCompat(int i12) {
        this.f2366c = null;
        this.f2367d = null;
        this.f2368e = 0;
        this.f2369f = 0;
        this.f2370g = null;
        this.f2371h = f2363k;
        this.f2372i = null;
        this.f2364a = i12;
    }
}
