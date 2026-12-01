package nv;

import android.app.ActivityManager;
import android.app.servertransaction.ClientTransaction;
import android.content.Intent;
import android.os.IBinder;
import android.os.Message;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class d implements e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // nv.e
    public final void a(Message message) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-514793489")) {
            iSurgeon.surgeon$dispatch("-514793489", new Object[]{this, message});
            return;
        }
        try {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "1138984641")) {
                iSurgeon2.surgeon$dispatch("1138984641", new Object[]{this, message});
            } else {
                e(((ClientTransaction) message.obj).getActivityToken());
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
            try {
                ISurgeon iSurgeon3 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon3, "1071977888")) {
                    iSurgeon3.surgeon$dispatch("1071977888", new Object[]{this, message});
                } else {
                    Object obj = message.obj;
                    e((IBinder) obj.getClass().getDeclaredMethod("getActivityToken", new Class[0]).invoke(obj, new Object[0]));
                }
            } catch (Throwable th3) {
                th3.printStackTrace();
                try {
                    ISurgeon iSurgeon4 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon4, "1004971135")) {
                        iSurgeon4.surgeon$dispatch("1004971135", new Object[]{this, message});
                    } else {
                        Object obj2 = message.obj;
                        e((IBinder) obj2.getClass().getDeclaredField("mActivityToken").get(obj2));
                    }
                } catch (Throwable th4) {
                    th4.printStackTrace();
                }
            }
        }
    }

    @Override // nv.e
    public final void b(Message message) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1480993845")) {
            iSurgeon.surgeon$dispatch("1480993845", new Object[]{this, message});
        }
    }

    @Override // nv.e
    public final void c(Message message) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1654164634")) {
            iSurgeon.surgeon$dispatch("1654164634", new Object[]{this, message});
        }
    }

    @Override // nv.e
    public final void d(Message message) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-49278976")) {
            iSurgeon.surgeon$dispatch("-49278976", new Object[]{this, message});
        }
    }

    public final void e(IBinder iBinder) throws Exception {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "715401989")) {
            iSurgeon.surgeon$dispatch("715401989", new Object[]{this, iBinder});
            return;
        }
        Object objInvoke = ActivityManager.class.getDeclaredMethod("getService", new Class[0]).invoke(null, new Object[0]);
        Class<?> cls = objInvoke.getClass();
        Class<?> cls2 = Integer.TYPE;
        Method declaredMethod = cls.getDeclaredMethod("finishActivity", IBinder.class, cls2, Intent.class, cls2);
        declaredMethod.setAccessible(true);
        declaredMethod.invoke(objInvoke, iBinder, 0, null, 0);
    }
}
