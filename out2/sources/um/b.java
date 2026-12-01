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
    public final Context a;
    public final File b;
    public final File c;

    public b(Context context) {
        this.a = context;
        g0.b = context;
        File file = new File(context.getFilesDir(), "surgeon");
        this.b = file;
        if (!file.isDirectory()) {
            file.mkdirs();
        }
        File file2 = new File(context.getCacheDir(), "surgeon-opt");
        this.c = file2;
        if (file2.isDirectory()) {
            return;
        }
        file2.mkdirs();
    }

    public final boolean a(int i) {
        boolean z;
        Exception e;
        File file = new File(this.b, l.c(i, "surgeon", ".jar"));
        if (!file.exists()) {
            System.err.println("surgeon, " + ("file is not exist, " + file.getPath()));
            return false;
        }
        if (Build.VERSION.SDK_INT >= 34 && file.canWrite()) {
            file.setReadOnly();
        }
        try {
            DexClassLoader dexClassLoader = new DexClassLoader(file.getPath(), this.c.getPath(), new File(this.a.getFilesDir().getParentFile(), "lib").getPath(), b.class.getClassLoader());
            boolean z2 = false;
            for (String str : ((IAClassProvider) Class.forName(Protocol.A_CLASS_PROVIDER, true, dexClassLoader).newInstance()).aClasses()) {
                try {
                    Object objNewInstance = dexClassLoader.loadClass(str + Protocol.A_CLASS_NAME_SUFFIX).newInstance();
                    Field declaredField = dexClassLoader.loadClass(str).getDeclaredField(Protocol.A_FLAG_FIELD_NAME);
                    declaredField.setAccessible(true);
                    declaredField.set(null, objNewInstance);
                    try {
                        System.out.println("surgeon, " + ("Finish class: " + str));
                        z2 = true;
                    } catch (Exception e2) {
                        e = e2;
                        z = true;
                        a.a("Exception while handle class: " + str, e);
                        z2 = z;
                    }
                } catch (Exception e3) {
                    z = z2;
                    e = e3;
                }
            }
            return z2;
        } catch (Throwable th) {
            a.a("Failed to load: " + file.getAbsolutePath(), th);
            return false;
        }
    }
}
