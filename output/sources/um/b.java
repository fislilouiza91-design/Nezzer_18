package um;

import android.content.Context;
import android.os.Build;
import androidx.core.os.l;
import com.alibaba.surgeon.a.IAClassProvider;
import com.alibaba.surgeon.bridge.Protocol;
import com.braintreepayments.api.g0;
import dalvik.system.DexClassLoader;
import java.io.File;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f70750a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final File f70751b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final File f70752c;

    public b(Context context) {
        this.f70750a = context;
        g0.f41132b = context;
        File file = new File(context.getFilesDir(), "surgeon");
        this.f70751b = file;
        if (!file.isDirectory()) {
            file.mkdirs();
        }
        File file2 = new File(context.getCacheDir(), "surgeon-opt");
        this.f70752c = file2;
        if (file2.isDirectory()) {
            return;
        }
        file2.mkdirs();
    }

    public final boolean a(int i12) {
        boolean z12;
        Exception e12;
        File file = new File(this.f70751b, l.c(i12, "surgeon", ".jar"));
        if (!file.exists()) {
            System.err.println("surgeon, " + ("file is not exist, " + file.getPath()));
            return false;
        }
        if (Build.VERSION.SDK_INT >= 34 && file.canWrite()) {
            file.setReadOnly();
        }
        try {
            DexClassLoader dexClassLoader = new DexClassLoader(file.getPath(), this.f70752c.getPath(), new File(this.f70750a.getFilesDir().getParentFile(), "lib").getPath(), b.class.getClassLoader());
            boolean z13 = false;
            for (String str : ((IAClassProvider) Class.forName(Protocol.A_CLASS_PROVIDER, true, dexClassLoader).newInstance()).aClasses()) {
                try {
                    Object objNewInstance = dexClassLoader.loadClass(str + Protocol.A_CLASS_NAME_SUFFIX).newInstance();
                    Field declaredField = dexClassLoader.loadClass(str).getDeclaredField(Protocol.A_FLAG_FIELD_NAME);
                    declaredField.setAccessible(true);
                    declaredField.set(null, objNewInstance);
                    try {
                        System.out.println("surgeon, " + ("Finish class: " + str));
                        z13 = true;
                    } catch (Exception e13) {
                        e12 = e13;
                        z12 = true;
                        a.a("Exception while handle class: " + str, e12);
                        z13 = z12;
                    }
                } catch (Exception e14) {
                    z12 = z13;
                    e12 = e14;
                }
            }
            return z13;
        } catch (Throwable th2) {
            a.a("Failed to load: " + file.getAbsolutePath(), th2);
            return false;
        }
    }
}
