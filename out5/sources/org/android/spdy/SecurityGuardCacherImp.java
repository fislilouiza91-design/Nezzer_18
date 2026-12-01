package org.android.spdy;

import android.content.Context;
import com.taobao.wireless.security.sdk.SecurityGuardManager;
import com.taobao.wireless.security.sdk.dynamicdatastore.IDynamicDataStoreComponent;
import java.lang.reflect.Method;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class SecurityGuardCacherImp implements QuicCacher {
    static final int XQC_SESSION_CACHE = 2;
    static final int XQC_TOKEN_CACHE = 1;
    static final int XQC_TRANS_PARA_CACHE = 3;
    private Class IDynamicDataStoreComponent;
    private Class SecurityGuardManager;
    private Object ddsComp;
    private Method getDynamicDataStoreComp;
    private Method getInstance;
    private Method getStringDDpEx;
    private Method putStringDDpEx;
    private Method removeStringDDpEx;
    private Object sgMgr;
    private final AtomicBoolean isInit = new AtomicBoolean(false);
    private volatile boolean init_ok = false;

    private boolean checkNotAllowUse() {
        if (iz1.e.a()) {
            if (SpdyAgent.isInAllowLaunchTimePass(iz1.e.L)) {
                return true;
            }
            if (!this.init_ok) {
                init(null);
            }
        }
        return !this.init_ok;
    }

    @Override // org.android.spdy.QuicCacher
    public synchronized void init(Context context) {
        if (this.init_ok) {
            return;
        }
        try {
            if (iz1.e.a() && SpdyAgent.isInAllowLaunchTimePass(iz1.e.L)) {
                return;
            }
            if (context == null) {
                context = SpdyAgent.getContext();
            }
            if (this.isInit.compareAndSet(false, true)) {
                this.SecurityGuardManager = SecurityGuardManager.class;
                Method declaredMethod = SecurityGuardManager.class.getDeclaredMethod("getInstance", Context.class);
                this.getInstance = declaredMethod;
                Object objInvoke = declaredMethod.invoke(null, context);
                this.sgMgr = objInvoke;
                if (objInvoke == null) {
                    return;
                }
                Method declaredMethod2 = this.SecurityGuardManager.getDeclaredMethod("getDynamicDataStoreComp", new Class[0]);
                this.getDynamicDataStoreComp = declaredMethod2;
                Object objInvoke2 = declaredMethod2.invoke(this.sgMgr, new Object[0]);
                this.ddsComp = objInvoke2;
                if (objInvoke2 == null) {
                    return;
                }
                this.IDynamicDataStoreComponent = IDynamicDataStoreComponent.class;
                Class<?> cls = Integer.TYPE;
                this.putStringDDpEx = IDynamicDataStoreComponent.class.getDeclaredMethod("putStringDDpEx", String.class, String.class, cls);
                this.getStringDDpEx = this.IDynamicDataStoreComponent.getDeclaredMethod("getStringDDpEx", String.class, cls);
                this.removeStringDDpEx = this.IDynamicDataStoreComponent.getDeclaredMethod("removeStringDDpEx", String.class, cls);
                this.init_ok = true;
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // org.android.spdy.QuicCacher
    public byte[] load(String str) {
        String str2;
        try {
            if (!checkNotAllowUse() && (str2 = (String) this.getStringDDpEx.invoke(this.ddsComp, str, 0)) != null) {
                return str2.getBytes("ISO-8859-1");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override // org.android.spdy.QuicCacher
    public void remove(String str) {
        try {
            if (checkNotAllowUse()) {
                return;
            }
            this.removeStringDDpEx.invoke(this.ddsComp, str, 0);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // org.android.spdy.QuicCacher
    public boolean store(String str, String str2) {
        try {
            if (checkNotAllowUse()) {
                return false;
            }
            this.putStringDDpEx.invoke(this.ddsComp, str, str2, 0);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
