package o1;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.ParcelFileDescriptor;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.core.content.res.FontResourcesParserCompat;
import com.alibaba.fastjson.parser.JSONToken;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@RequiresApi(JSONToken.SET)
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public class f extends k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Class<?> f14925b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static Constructor<?> f14926c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static Method f14927d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static Method f14928e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static boolean f14929f = false;

    public static boolean h(Object obj, String str, int i10, boolean z10) {
        i();
        try {
            try {
                return ((Boolean) f14927d.invoke(obj, str, Integer.valueOf(i10), Boolean.valueOf(z10))).booleanValue();
            } catch (InvocationTargetException e10) {
                e = e10;
                throw new RuntimeException(e);
            }
        } catch (IllegalAccessException | InvocationTargetException e11) {
            e = e11;
        }
    }

    public static void i() {
        Class<?> cls;
        Method method;
        Constructor<?> constructor;
        Method method2;
        if (f14929f) {
            return;
        }
        f14929f = true;
        try {
            cls = Class.forName("android.graphics.FontFamily");
            constructor = cls.getConstructor(new Class[0]);
            method2 = cls.getMethod("addFontWeightStyle", String.class, Integer.TYPE, Boolean.TYPE);
            method = Typeface.class.getMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass());
        } catch (ClassNotFoundException | NoSuchMethodException unused) {
            cls = null;
            method = null;
            constructor = null;
            method2 = null;
        }
        f14926c = constructor;
        f14925b = cls;
        f14927d = method2;
        f14928e = method;
    }

    @Override // o1.k
    public Typeface a(Context context, FontResourcesParserCompat.c cVar, Resources resources, int i10) {
        i();
        try {
            Object objNewInstance = f14926c.newInstance(new Object[0]);
            for (FontResourcesParserCompat.d dVar : cVar.f1816a) {
                File fileD = l.d(context);
                if (fileD == null) {
                    return null;
                }
                try {
                    if (!l.b(fileD, resources, dVar.f1822f)) {
                        return null;
                    }
                    if (!h(objNewInstance, fileD.getPath(), dVar.f1818b, dVar.f1819c)) {
                        return null;
                    }
                    fileD.delete();
                } catch (RuntimeException unused) {
                    return null;
                } finally {
                    fileD.delete();
                }
            }
            i();
            try {
                Object objNewInstance2 = Array.newInstance(f14925b, 1);
                Array.set(objNewInstance2, 0, objNewInstance);
                return (Typeface) f14928e.invoke(null, objNewInstance2);
            } catch (IllegalAccessException | InvocationTargetException e10) {
                throw new RuntimeException(e10);
            }
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException e11) {
            throw new RuntimeException(e11);
        }
    }

    @Override // o1.k
    public Typeface b(Context context, @NonNull t1.m[] mVarArr, int i10) {
        File file;
        if (mVarArr.length >= 1) {
            try {
                ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(f(i10, mVarArr).f15964a, "r", null);
                if (parcelFileDescriptorOpenFileDescriptor != null) {
                    try {
                        try {
                            String str = Os.readlink("/proc/self/fd/" + parcelFileDescriptorOpenFileDescriptor.getFd());
                            file = OsConstants.S_ISREG(Os.stat(str).st_mode) ? new File(str) : null;
                        } catch (Throwable th2) {
                            try {
                                parcelFileDescriptorOpenFileDescriptor.close();
                            } catch (Throwable th3) {
                                th2.addSuppressed(th3);
                            }
                            throw th2;
                        }
                    } catch (ErrnoException unused) {
                    }
                    if (file != null && file.canRead()) {
                        Typeface typefaceCreateFromFile = Typeface.createFromFile(file);
                        parcelFileDescriptorOpenFileDescriptor.close();
                        return typefaceCreateFromFile;
                    }
                    FileInputStream fileInputStream = new FileInputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                    try {
                        Typeface typefaceC = c(context, fileInputStream);
                        fileInputStream.close();
                        parcelFileDescriptorOpenFileDescriptor.close();
                        return typefaceC;
                    } catch (Throwable th4) {
                        try {
                            fileInputStream.close();
                        } catch (Throwable th5) {
                            th4.addSuppressed(th5);
                        }
                        throw th4;
                    }
                }
                if (parcelFileDescriptorOpenFileDescriptor != null) {
                    parcelFileDescriptorOpenFileDescriptor.close();
                    return null;
                }
            } catch (IOException unused2) {
            }
        }
        return null;
    }

    @Override // o1.k
    @NonNull
    public Typeface e(@NonNull Context context, @NonNull Typeface typeface) {
        Typeface typefaceB;
        try {
            typefaceB = n.b(typeface);
        } catch (RuntimeException unused) {
            typefaceB = null;
        }
        return typefaceB == null ? super.e(context, typeface) : typefaceB;
    }
}
