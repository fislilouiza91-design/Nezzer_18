package androidx.core.content.res;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.SparseArray;
import android.util.TypedValue;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.DoNotInline;
import androidx.annotation.FontRes;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import com.alibaba.fastjson.parser.JSONToken;
import com.aliexpress.component.ahe.view.widgets.f;
import java.io.IOException;
import java.util.WeakHashMap;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ThreadLocal<TypedValue> f1827a = new ThreadLocal<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @GuardedBy("sColorStateCacheLock")
    public static final WeakHashMap<d, SparseArray<c>> f1828b = new WeakHashMap<>(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f1829c = new Object();

    /* JADX INFO: renamed from: androidx.core.content.res.a$a, reason: collision with other inner class name */
    @RequiresApi(JSONToken.SET)
    public static class C0015a {
        @DoNotInline
        public static Drawable a(Resources resources, int i10, Resources.Theme theme) {
            return resources.getDrawable(i10, theme);
        }

        @DoNotInline
        public static Drawable b(Resources resources, int i10, int i11, Resources.Theme theme) {
            return resources.getDrawableForDensity(i10, i11, theme);
        }
    }

    @RequiresApi(23)
    public static class b {
        @DoNotInline
        public static int a(Resources resources, int i10, Resources.Theme theme) {
            return resources.getColor(i10, theme);
        }

        @NonNull
        @DoNotInline
        public static ColorStateList b(@NonNull Resources resources, @ColorRes int i10, @Nullable Resources.Theme theme) {
            return resources.getColorStateList(i10, theme);
        }
    }

    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ColorStateList f1830a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Configuration f1831b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f1832c;

        public c(@NonNull ColorStateList colorStateList, @NonNull Configuration configuration, @Nullable Resources.Theme theme) {
            this.f1830a = colorStateList;
            this.f1831b = configuration;
            this.f1832c = theme == null ? 0 : theme.hashCode();
        }
    }

    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Resources f1833a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Resources.Theme f1834b;

        public d(@NonNull Resources resources, @Nullable Resources.Theme theme) {
            this.f1833a = resources;
            this.f1834b = theme;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && d.class == obj.getClass()) {
                d dVar = (d) obj;
                if (this.f1833a.equals(dVar.f1833a) && androidx.core.util.b.a(this.f1834b, dVar.f1834b)) {
                    return true;
                }
            }
            return false;
        }

        public final int hashCode() {
            return androidx.core.util.b.b(this.f1833a, this.f1834b);
        }
    }

    public static abstract class e {
        @NonNull
        @RestrictTo({RestrictTo.Scope.LIBRARY})
        public static Handler getHandler(@Nullable Handler handler) {
            return handler == null ? new Handler(Looper.getMainLooper()) : handler;
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        public final void callbackFailAsync(final int i10, @Nullable Handler handler) {
            getHandler(handler).post(new Runnable() { // from class: n1.f
                @Override // java.lang.Runnable
                public final void run() {
                    this.f14783a.lambda$callbackFailAsync$1(i10);
                }
            });
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        public final void callbackSuccessAsync(@NonNull Typeface typeface, @Nullable Handler handler) {
            getHandler(handler).post(new f(this, typeface, 2));
        }

        /* JADX INFO: renamed from: onFontRetrievalFailed, reason: merged with bridge method [inline-methods] */
        public abstract void lambda$callbackFailAsync$1(int i10);

        /* JADX INFO: renamed from: onFontRetrieved, reason: merged with bridge method [inline-methods] */
        public abstract void lambda$callbackSuccessAsync$0(@NonNull Typeface typeface);
    }

    public static void a(@NonNull d dVar, @ColorRes int i10, @NonNull ColorStateList colorStateList, @Nullable Resources.Theme theme) {
        synchronized (f1829c) {
            try {
                WeakHashMap<d, SparseArray<c>> weakHashMap = f1828b;
                SparseArray<c> sparseArray = weakHashMap.get(dVar);
                if (sparseArray == null) {
                    sparseArray = new SparseArray<>();
                    weakHashMap.put(dVar, sparseArray);
                }
                sparseArray.append(i10, new c(colorStateList, dVar.f1833a.getConfiguration(), theme));
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @ColorInt
    public static int b(@NonNull Resources resources, @ColorRes int i10, @Nullable Resources.Theme theme) throws Resources.NotFoundException {
        return Build.VERSION.SDK_INT >= 23 ? b.a(resources, i10, theme) : resources.getColor(i10);
    }

    @Nullable
    public static Typeface c(@FontRes int i10, @NonNull Context context) throws Resources.NotFoundException {
        if (context.isRestricted()) {
            return null;
        }
        return d(context, i10, new TypedValue(), 0, null, false, false);
    }

    public static Typeface d(@NonNull Context context, int i10, @NonNull TypedValue typedValue, int i11, @Nullable e eVar, boolean z10, boolean z11) {
        Resources resources = context.getResources();
        resources.getValue(i10, typedValue, true);
        CharSequence charSequence = typedValue.string;
        if (charSequence == null) {
            throw new Resources.NotFoundException("Resource \"" + resources.getResourceName(i10) + "\" (" + Integer.toHexString(i10) + ") is not a Font: " + typedValue);
        }
        String string = charSequence.toString();
        Typeface typefaceA = null;
        if (string.startsWith("res/")) {
            int i12 = typedValue.assetCookie;
            androidx.collection.f<String, Typeface> fVar = o1.e.f14923b;
            Typeface typeface = fVar.get(o1.e.b(resources, i10, string, i12, i11));
            if (typeface != null) {
                if (eVar != null) {
                    eVar.callbackSuccessAsync(typeface, null);
                }
                typefaceA = typeface;
            } else if (!z11) {
                try {
                    if (string.toLowerCase().endsWith(".xml")) {
                        FontResourcesParserCompat.b bVarA = FontResourcesParserCompat.a(resources.getXml(i10), resources);
                        if (bVarA != null) {
                            typefaceA = o1.e.a(context, bVarA, resources, i10, string, typedValue.assetCookie, i11, eVar, z10);
                        } else if (eVar != null) {
                            eVar.callbackFailAsync(-3, null);
                        }
                    } else {
                        int i13 = typedValue.assetCookie;
                        Typeface typefaceD = o1.e.f14922a.d(context, resources, i10, string, i11);
                        if (typefaceD != null) {
                            fVar.put(o1.e.b(resources, i10, string, i13, i11), typefaceD);
                        }
                        if (eVar != null) {
                            if (typefaceD != null) {
                                eVar.callbackSuccessAsync(typefaceD, null);
                            } else {
                                eVar.callbackFailAsync(-3, null);
                            }
                        }
                        typefaceA = typefaceD;
                    }
                } catch (IOException | XmlPullParserException unused) {
                    if (eVar != null) {
                        eVar.callbackFailAsync(-3, null);
                    }
                }
            }
        } else if (eVar != null) {
            eVar.callbackFailAsync(-3, null);
        }
        if (typefaceA != null || eVar != null || z11) {
            return typefaceA;
        }
        throw new Resources.NotFoundException("Font resource ID #0x" + Integer.toHexString(i10) + " could not be retrieved.");
    }
}
