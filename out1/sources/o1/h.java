package o1;

import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.fonts.FontVariationAxis;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.core.content.res.FontResourcesParserCompat;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@RequiresApi(26)
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public class h extends f {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Class<?> f14934g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Constructor<?> f14935h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Method f14936i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Method f14937j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Method f14938k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Method f14939l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Method f14940m;

    public h() {
        Class<?> cls;
        Method method;
        Constructor<?> constructor;
        Method methodO;
        Method method2;
        Method method3;
        Method methodP;
        try {
            cls = Class.forName("android.graphics.FontFamily");
            constructor = cls.getConstructor(new Class[0]);
            methodO = o(cls);
            Class<?> cls2 = Integer.TYPE;
            method2 = cls.getMethod("addFontFromBuffer", ByteBuffer.class, cls2, FontVariationAxis[].class, cls2, cls2);
            method3 = cls.getMethod("freeze", new Class[0]);
            method = cls.getMethod("abortCreation", new Class[0]);
            methodP = p(cls);
        } catch (ClassNotFoundException | NoSuchMethodException unused) {
            cls = null;
            method = null;
            constructor = null;
            methodO = null;
            method2 = null;
            method3 = null;
            methodP = null;
        }
        this.f14934g = cls;
        this.f14935h = constructor;
        this.f14936i = methodO;
        this.f14937j = method2;
        this.f14938k = method3;
        this.f14939l = method;
        this.f14940m = methodP;
    }

    public static Method o(Class cls) throws NoSuchMethodException {
        Class<?> cls2 = Integer.TYPE;
        return cls.getMethod("addFontFromAssetManager", AssetManager.class, String.class, cls2, Boolean.TYPE, cls2, cls2, cls2, FontVariationAxis[].class);
    }

    @Override // o1.f, o1.k
    @Nullable
    public final Typeface a(Context context, FontResourcesParserCompat.c cVar, Resources resources, int i10) {
        if (this.f14936i == null) {
            return super.a(context, cVar, resources, i10);
        }
        Object objN = n();
        if (objN != null) {
            FontResourcesParserCompat.d[] dVarArr = cVar.f1816a;
            int length = dVarArr.length;
            int i11 = 0;
            while (i11 < length) {
                FontResourcesParserCompat.d dVar = dVarArr[i11];
                String str = dVar.f1817a;
                FontVariationAxis[] fontVariationAxisArrFromFontVariationSettings = FontVariationAxis.fromFontVariationSettings(dVar.f1820d);
                Context context2 = context;
                if (!k(context2, objN, str, dVar.f1821e, dVar.f1818b, dVar.f1819c ? 1 : 0, fontVariationAxisArrFromFontVariationSettings)) {
                    j(objN);
                    return null;
                }
                i11++;
                context = context2;
            }
            if (m(objN)) {
                return l(objN);
            }
        }
        return null;
    }

    @Override // o1.f, o1.k
    @Nullable
    public final Typeface b(Context context, @NonNull t1.m[] mVarArr, int i10) {
        Typeface typefaceL;
        boolean zBooleanValue;
        if (mVarArr.length >= 1) {
            if (this.f14936i != null) {
                HashMap map = new HashMap();
                for (t1.m mVar : mVarArr) {
                    if (mVar.f15968e == 0) {
                        Uri uri = mVar.f15964a;
                        if (!map.containsKey(uri)) {
                            map.put(uri, l.e(context, uri));
                        }
                    }
                }
                Map mapUnmodifiableMap = Collections.unmodifiableMap(map);
                Object objN = n();
                if (objN != null) {
                    boolean z10 = false;
                    for (t1.m mVar2 : mVarArr) {
                        ByteBuffer byteBuffer = (ByteBuffer) mapUnmodifiableMap.get(mVar2.f15964a);
                        if (byteBuffer != null) {
                            try {
                                zBooleanValue = ((Boolean) this.f14937j.invoke(objN, byteBuffer, Integer.valueOf(mVar2.f15965b), null, Integer.valueOf(mVar2.f15966c), Integer.valueOf(mVar2.f15967d ? 1 : 0))).booleanValue();
                            } catch (IllegalAccessException | InvocationTargetException unused) {
                                zBooleanValue = false;
                            }
                            if (!zBooleanValue) {
                                j(objN);
                                return null;
                            }
                            z10 = true;
                        }
                    }
                    if (!z10) {
                        j(objN);
                        return null;
                    }
                    if (m(objN) && (typefaceL = l(objN)) != null) {
                        return Typeface.create(typefaceL, i10);
                    }
                }
            } else {
                t1.m mVarF = f(i10, mVarArr);
                try {
                    ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(mVarF.f15964a, "r", null);
                    if (parcelFileDescriptorOpenFileDescriptor != null) {
                        try {
                            Typeface typefaceBuild = new Typeface.Builder(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor()).setWeight(mVarF.f15966c).setItalic(mVarF.f15967d).build();
                            parcelFileDescriptorOpenFileDescriptor.close();
                            return typefaceBuild;
                        } catch (Throwable th2) {
                            try {
                                parcelFileDescriptorOpenFileDescriptor.close();
                            } catch (Throwable th3) {
                                th2.addSuppressed(th3);
                            }
                            throw th2;
                        }
                    }
                    if (parcelFileDescriptorOpenFileDescriptor != null) {
                        parcelFileDescriptorOpenFileDescriptor.close();
                        return null;
                    }
                } catch (IOException unused2) {
                }
            }
        }
        return null;
    }

    @Override // o1.k
    @Nullable
    public final Typeface d(Context context, Resources resources, int i10, String str, int i11) {
        if (this.f14936i == null) {
            return super.d(context, resources, i10, str, i11);
        }
        Object objN = n();
        if (objN != null) {
            if (!k(context, objN, str, 0, -1, -1, null)) {
                j(objN);
                return null;
            }
            if (m(objN)) {
                return l(objN);
            }
        }
        return null;
    }

    @Override // o1.f, o1.k
    @NonNull
    public Typeface e(@NonNull Context context, @NonNull Typeface typeface) throws IllegalAccessException, InstantiationException, InvocationTargetException {
        Typeface typefaceA;
        try {
            typefaceA = o.a(typeface);
        } catch (RuntimeException unused) {
            typefaceA = null;
        }
        return typefaceA == null ? super.e(context, typeface) : typefaceA;
    }

    public final void j(Object obj) {
        try {
            this.f14939l.invoke(obj, new Object[0]);
        } catch (IllegalAccessException | InvocationTargetException unused) {
        }
    }

    public final boolean k(Context context, Object obj, String str, int i10, int i11, int i12, @Nullable FontVariationAxis[] fontVariationAxisArr) {
        try {
            return ((Boolean) this.f14936i.invoke(obj, context.getAssets(), str, 0, Boolean.FALSE, Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), fontVariationAxisArr)).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    @Nullable
    public Typeface l(Object obj) {
        try {
            Object objNewInstance = Array.newInstance(this.f14934g, 1);
            Array.set(objNewInstance, 0, obj);
            return (Typeface) this.f14940m.invoke(null, objNewInstance, -1, -1);
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    public final boolean m(Object obj) {
        try {
            return ((Boolean) this.f14938k.invoke(obj, new Object[0])).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    @Nullable
    public final Object n() {
        try {
            return this.f14935h.newInstance(new Object[0]);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            return null;
        }
    }

    public Method p(Class<?> cls) throws NoSuchMethodException {
        Class cls2 = Integer.TYPE;
        Method declaredMethod = Typeface.class.getDeclaredMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass(), cls2, cls2);
        declaredMethod.setAccessible(true);
        return declaredMethod;
    }
}
