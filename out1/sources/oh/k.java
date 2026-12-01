package oh;

import android.content.Context;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.wireless.security.open.SecurityGuardManager;
import com.alibaba.wireless.security.open.dynamicdatastore.IDynamicDataStoreComponent;
import com.alibaba.wireless.security.open.staticdataencrypt.IStaticDataEncryptComponent;
import com.ut.mini.core.sign.UTBaseRequestAuthentication;
import com.ut.mini.core.sign.UTSecurityThridRequestAuthentication;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class k {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static volatile k f15131i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f15132a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f15133b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Method f15134c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f15135d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Method f15136e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Method f15137f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f15138g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f15139h = CodeInputView.EMPTY_TEXT;

    public static k b() {
        k kVar;
        if (f15131i != null) {
            return f15131i;
        }
        synchronized (k.class) {
            try {
                if (f15131i == null) {
                    f15131i = new k();
                    f15131i.c();
                }
                kVar = f15131i;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return kVar;
    }

    public final boolean a() {
        ph.e.f(CodeInputView.EMPTY_TEXT, "mInitSecurityCheck", Boolean.valueOf(this.f15138g));
        return this.f15138g;
    }

    public final synchronized void c() {
        ph.e.d();
        try {
            fh.c cVar = fh.c.E;
            UTSecurityThridRequestAuthentication uTSecurityThridRequestAuthentication = cVar.f13361d;
            if (uTSecurityThridRequestAuthentication instanceof UTBaseRequestAuthentication) {
                this.f15138g = false;
            }
            if (uTSecurityThridRequestAuthentication != null) {
                if (uTSecurityThridRequestAuthentication instanceof UTSecurityThridRequestAuthentication) {
                    this.f15139h = uTSecurityThridRequestAuthentication.getAuthcode();
                }
                this.f15132a = SecurityGuardManager.class.getMethod("getInstance", Context.class).invoke(null, cVar.f13359b);
                this.f15133b = SecurityGuardManager.class.getMethod("getStaticDataEncryptComp", new Class[0]).invoke(this.f15132a, new Object[0]);
                this.f15135d = SecurityGuardManager.class.getMethod("getDynamicDataStoreComp", new Class[0]).invoke(this.f15132a, new Object[0]);
                this.f15134c = IStaticDataEncryptComponent.class.getMethod("staticBinarySafeDecryptNoB64", Integer.TYPE, String.class, byte[].class, String.class);
                this.f15136e = IDynamicDataStoreComponent.class.getMethod("putByteArray", String.class, byte[].class);
                this.f15137f = IDynamicDataStoreComponent.class.getMethod("getByteArray", String.class);
                this.f15138g = true;
            }
        } catch (Throwable th2) {
            this.f15138g = false;
            ph.e.i("initSecurityCheck", "e.getCode", th2.getCause(), th2, th2.getMessage());
        }
    }
}
