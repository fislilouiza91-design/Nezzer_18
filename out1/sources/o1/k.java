package o1;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.appcompat.widget.ActivityChooserView;
import androidx.core.content.res.FontResourcesParserCompat;
import java.io.File;
import java.io.InputStream;
import java.lang.reflect.Field;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @SuppressLint({"BanConcurrentHashMap"})
    public final ConcurrentHashMap<Long, FontResourcesParserCompat.c> f14941a = new ConcurrentHashMap<>();

    public static long g(@Nullable Typeface typeface) {
        if (typeface == null) {
            return 0L;
        }
        try {
            Field declaredField = Typeface.class.getDeclaredField("native_instance");
            declaredField.setAccessible(true);
            return ((Number) declaredField.get(typeface)).longValue();
        } catch (IllegalAccessException | NoSuchFieldException unused) {
            return 0L;
        }
    }

    @Nullable
    public Typeface a(Context context, FontResourcesParserCompat.c cVar, Resources resources, int i10) {
        throw null;
    }

    @Nullable
    public Typeface b(Context context, @NonNull t1.m[] mVarArr, int i10) {
        throw null;
    }

    public Typeface c(Context context, InputStream inputStream) {
        File fileD = l.d(context);
        if (fileD == null) {
            return null;
        }
        try {
            if (l.c(fileD, inputStream)) {
                return Typeface.createFromFile(fileD.getPath());
            }
            return null;
        } catch (RuntimeException unused) {
            return null;
        } finally {
            fileD.delete();
        }
    }

    @Nullable
    public Typeface d(Context context, Resources resources, int i10, String str, int i11) {
        File fileD = l.d(context);
        if (fileD == null) {
            return null;
        }
        try {
            if (l.b(fileD, resources, i10)) {
                return Typeface.createFromFile(fileD.getPath());
            }
            return null;
        } catch (RuntimeException unused) {
            return null;
        } finally {
            fileD.delete();
        }
    }

    @NonNull
    public Typeface e(@NonNull Context context, @NonNull Typeface typeface) {
        Typeface typefaceA;
        try {
            typefaceA = m.a(this, context, typeface);
        } catch (RuntimeException unused) {
            typefaceA = null;
        }
        return typefaceA == null ? typeface : typefaceA;
    }

    public t1.m f(int i10, t1.m[] mVarArr) {
        int i11 = (i10 & 1) == 0 ? 400 : 700;
        boolean z10 = (i10 & 2) != 0;
        t1.m mVar = null;
        int i12 = ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED;
        for (t1.m mVar2 : mVarArr) {
            int iAbs = (Math.abs(mVar2.f15966c - i11) * 2) + (mVar2.f15967d == z10 ? 0 : 1);
            if (mVar == null || i12 > iAbs) {
                mVar = mVar2;
                i12 = iAbs;
            }
        }
        return mVar;
    }
}
