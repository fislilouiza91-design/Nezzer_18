package o1;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.core.content.res.FontResourcesParserCompat;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@RequiresApi(24)
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public final class g extends k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Class<?> f14930b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Constructor<?> f14931c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Method f14932d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Method f14933e;

    static {
        Class<?> cls;
        Method method;
        Constructor<?> constructor;
        Method method2;
        try {
            cls = Class.forName("android.graphics.FontFamily");
            constructor = cls.getConstructor(new Class[0]);
            Class<?> cls2 = Integer.TYPE;
            method2 = cls.getMethod("addFontWeightStyle", ByteBuffer.class, cls2, List.class, cls2, Boolean.TYPE);
            method = Typeface.class.getMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass());
        } catch (ClassNotFoundException | NoSuchMethodException unused) {
            cls = null;
            method = null;
            constructor = null;
            method2 = null;
        }
        f14931c = constructor;
        f14930b = cls;
        f14932d = method2;
        f14933e = method;
    }

    public static boolean h(Object obj, ByteBuffer byteBuffer, int i10, int i11, boolean z10) {
        try {
            return ((Boolean) f14932d.invoke(obj, byteBuffer, Integer.valueOf(i10), null, Integer.valueOf(i11), Boolean.valueOf(z10))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    public static Typeface i(Object obj) {
        try {
            Object objNewInstance = Array.newInstance(f14930b, 1);
            Array.set(objNewInstance, 0, obj);
            return (Typeface) f14933e.invoke(null, objNewInstance);
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x005d  */
    /* JADX WARN: Code duplicated, block: B:36:0x006a A[LOOP:0: B:9:0x0016->B:36:0x006a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:54:0x0069 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x0069 A[SYNTHETIC] */
    @Override // o1.k
    @Nullable
    public final Typeface a(Context context, FontResourcesParserCompat.c cVar, Resources resources, int i10) {
        Object objNewInstance;
        MappedByteBuffer map;
        try {
            objNewInstance = f14931c.newInstance(new Object[0]);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            objNewInstance = null;
        }
        if (objNewInstance != null) {
            for (FontResourcesParserCompat.d dVar : cVar.f1816a) {
                int i11 = dVar.f1822f;
                File fileD = l.d(context);
                if (fileD != null) {
                    try {
                        if (l.b(fileD, resources, i11)) {
                            try {
                                FileInputStream fileInputStream = new FileInputStream(fileD);
                                try {
                                    FileChannel channel = fileInputStream.getChannel();
                                    map = channel.map(FileChannel.MapMode.READ_ONLY, 0L, channel.size());
                                    fileInputStream.close();
                                    fileD.delete();
                                } catch (Throwable th2) {
                                    try {
                                        fileInputStream.close();
                                    } catch (Throwable th3) {
                                        th2.addSuppressed(th3);
                                    }
                                    throw th2;
                                }
                            } catch (IOException unused2) {
                                map = null;
                            }
                        } else {
                            fileD.delete();
                        }
                        if (map == null) {
                            if (!h(objNewInstance, map, dVar.f1821e, dVar.f1818b, dVar.f1819c)) {
                            }
                        }
                    } catch (Throwable th4) {
                        fileD.delete();
                        throw th4;
                    }
                }
                map = null;
                if (map == null) {
                    if (!h(objNewInstance, map, dVar.f1821e, dVar.f1818b, dVar.f1819c)) {
                    }
                }
            }
            return i(objNewInstance);
        }
        return null;
    }

    @Override // o1.k
    @Nullable
    public final Typeface b(Context context, @NonNull t1.m[] mVarArr, int i10) {
        Object objNewInstance;
        try {
            objNewInstance = f14931c.newInstance(new Object[0]);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            objNewInstance = null;
        }
        if (objNewInstance != null) {
            androidx.collection.h hVar = new androidx.collection.h();
            for (t1.m mVar : mVarArr) {
                Uri uri = mVar.f15964a;
                ByteBuffer byteBufferE = (ByteBuffer) hVar.get(uri);
                if (byteBufferE == null) {
                    byteBufferE = l.e(context, uri);
                    hVar.put(uri, byteBufferE);
                }
                if (byteBufferE != null) {
                    if (h(objNewInstance, byteBufferE, mVar.f15965b, mVar.f15966c, mVar.f15967d)) {
                    }
                }
            }
            Typeface typefaceI = i(objNewInstance);
            if (typefaceI != null) {
                return Typeface.create(typefaceI, i10);
            }
        }
        return null;
    }

    @Override // o1.k
    @NonNull
    public final Typeface e(@NonNull Context context, @NonNull Typeface typeface) {
        Typeface typefaceB;
        try {
            typefaceB = n.b(typeface);
        } catch (RuntimeException unused) {
            typefaceB = null;
        }
        return typefaceB == null ? super.e(context, typeface) : typefaceB;
    }
}
