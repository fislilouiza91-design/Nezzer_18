package o1;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.util.SparseArray;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.appcompat.widget.ActivityChooserView;
import androidx.core.content.res.FontResourcesParserCompat;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Field f14942a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @GuardedBy("sWeightCacheLock")
    public static final androidx.collection.e<SparseArray<Typeface>> f14943b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f14944c;

    static {
        Field declaredField;
        try {
            declaredField = Typeface.class.getDeclaredField("native_instance");
            declaredField.setAccessible(true);
        } catch (Exception unused) {
            declaredField = null;
        }
        f14942a = declaredField;
        f14943b = new androidx.collection.e<>(3);
        f14944c = new Object();
    }

    @Nullable
    public static Typeface a(@NonNull k kVar, @NonNull Context context, @NonNull Typeface typeface) {
        Typeface typefaceCreate;
        Field field = f14942a;
        if (field == null) {
            return null;
        }
        synchronized (f14944c) {
            try {
                try {
                    long jLongValue = ((Number) field.get(typeface)).longValue();
                    androidx.collection.e<SparseArray<Typeface>> eVar = f14943b;
                    SparseArray<Typeface> sparseArray = eVar.get(jLongValue);
                    if (sparseArray == null) {
                        sparseArray = new SparseArray<>(4);
                        eVar.put(jLongValue, sparseArray);
                    } else {
                        Typeface typeface2 = sparseArray.get(1200);
                        if (typeface2 != null) {
                            return typeface2;
                        }
                    }
                    kVar.getClass();
                    long jG = k.g(typeface);
                    long j10 = 0;
                    FontResourcesParserCompat.c cVar = jG == 0 ? null : kVar.f14941a.get(Long.valueOf(jG));
                    if (cVar == null) {
                        typefaceCreate = null;
                    } else {
                        Resources resources = context.getResources();
                        FontResourcesParserCompat.d[] dVarArr = cVar.f1816a;
                        int length = dVarArr.length;
                        int i10 = ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED;
                        int i11 = 0;
                        FontResourcesParserCompat.d dVar = null;
                        while (i11 < length) {
                            FontResourcesParserCompat.d dVar2 = dVarArr[i11];
                            long j11 = j10;
                            int iAbs = (Math.abs(dVar2.f1818b - 600) * 2) + (dVar2.f1819c ? 1 : 0);
                            if (dVar == null || i10 > iAbs) {
                                dVar = dVar2;
                                i10 = iAbs;
                            }
                            i11++;
                            j10 = j11;
                        }
                        long j12 = j10;
                        if (dVar == null) {
                            typefaceCreate = null;
                        } else {
                            int i12 = dVar.f1822f;
                            String str = dVar.f1817a;
                            Typeface typefaceD = e.f14922a.d(context, resources, i12, str, 0);
                            if (typefaceD != null) {
                                e.f14923b.put(e.b(resources, i12, str, 0, 0), typefaceD);
                            }
                            long jG2 = k.g(typefaceD);
                            if (jG2 != j12) {
                                kVar.f14941a.put(Long.valueOf(jG2), cVar);
                            }
                            typefaceCreate = typefaceD;
                        }
                    }
                    if (typefaceCreate == null) {
                        typefaceCreate = Typeface.create(typeface, 1);
                    }
                    sparseArray.put(1200, typefaceCreate);
                    return typefaceCreate;
                } catch (IllegalAccessException e10) {
                    throw new RuntimeException(e10);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
