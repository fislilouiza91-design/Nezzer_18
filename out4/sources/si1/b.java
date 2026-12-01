package si1;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import androidx.annotation.Nullable;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.common.internal.g;
import com.google.android.gms.common.j;
import com.google.android.gms.common.k;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.maps.internal.zze;
import com.google.android.gms.maps.internal.zzf;
import com.google.android.gms.maps.model.RuntimeRemoteException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class b {

    @Nullable
    @SuppressLint({"StaticFieldLeak"})
    public static Context a;
    public static zze b;

    public static zze a(Context context) throws GooglePlayServicesNotAvailableException {
        zze zzfVar;
        g.i(context);
        zze zzeVar = b;
        if (zzeVar != null) {
            return zzeVar;
        }
        int i = j.e;
        int iC = k.c(13400000, context);
        if (iC != 0) {
            throw new GooglePlayServicesNotAvailableException(iC);
        }
        ClassLoader classLoader = c(context).getClassLoader();
        try {
            g.i(classLoader);
            IBinder iBinder = (IBinder) b(classLoader.loadClass("com.google.android.gms.maps.internal.CreatorImpl"));
            if (iBinder == null) {
                zzfVar = null;
            } else {
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.maps.internal.ICreator");
                zzfVar = iInterfaceQueryLocalInterface instanceof zze ? (zze) iInterfaceQueryLocalInterface : new zzf(iBinder);
            }
            b = zzfVar;
            try {
                zzfVar.zza(ObjectWrapper.wrap(c(context).getResources()), 12451000);
                return b;
            } catch (RemoteException e) {
                throw new RuntimeRemoteException(e);
            }
        } catch (ClassNotFoundException unused) {
            throw new IllegalStateException("Unable to find dynamic class ".concat("com.google.android.gms.maps.internal.CreatorImpl"));
        }
    }

    public static <T> T b(Class<?> cls) {
        try {
            return (T) cls.newInstance();
        } catch (IllegalAccessException unused) {
            String name = cls.getName();
            throw new IllegalStateException(name.length() != 0 ? "Unable to call the default constructor of ".concat(name) : new String("Unable to call the default constructor of "));
        } catch (InstantiationException unused2) {
            String name2 = cls.getName();
            throw new IllegalStateException(name2.length() != 0 ? "Unable to instantiate the dynamic class ".concat(name2) : new String("Unable to instantiate the dynamic class "));
        }
    }

    @Nullable
    public static Context c(Context context) {
        Context contextCreatePackageContext;
        Context context2 = a;
        if (context2 != null) {
            return context2;
        }
        try {
            contextCreatePackageContext = DynamiteModule.c(context, DynamiteModule.b, "com.google.android.gms.maps_dynamite").a;
        } catch (Exception unused) {
            int i = j.e;
            try {
                contextCreatePackageContext = context.createPackageContext("com.google.android.gms", 3);
            } catch (PackageManager.NameNotFoundException unused2) {
                contextCreatePackageContext = null;
            }
        }
        a = contextCreatePackageContext;
        return contextCreatePackageContext;
    }
}
