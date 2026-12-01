package nv;

import android.app.ActivityManager;
import android.content.Intent;
import android.os.IBinder;
import android.os.Message;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.ut.mini.behavior.edgecomputing.datacollector.core.UTDataCollectorNodeColumn;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class c implements e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // nv.e
    public final void a(Message message) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1851901105")) {
            iSurgeon.surgeon$dispatch("1851901105", new Object[]{this, message});
            return;
        }
        try {
            Object obj = message.obj;
            Field declaredField = obj.getClass().getDeclaredField("token");
            declaredField.setAccessible(true);
            e((IBinder) declaredField.get(obj));
        } catch (Exception e12) {
            e12.printStackTrace();
        }
    }

    @Override // nv.e
    public final void b(Message message) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-447278857")) {
            iSurgeon.surgeon$dispatch("-447278857", new Object[]{this, message});
        } else {
            f(message);
        }
    }

    @Override // nv.e
    public final void c(Message message) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "760678296")) {
            iSurgeon.surgeon$dispatch("760678296", new Object[]{this, message});
        } else {
            f(message);
        }
    }

    @Override // nv.e
    public final void d(Message message) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2000108866")) {
            iSurgeon.surgeon$dispatch("2000108866", new Object[]{this, message});
        } else {
            f(message);
        }
    }

    public final void e(IBinder iBinder) throws Exception {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "440642375")) {
            iSurgeon.surgeon$dispatch("440642375", new Object[]{this, iBinder});
            return;
        }
        Object objInvoke = ActivityManager.class.getDeclaredMethod("getService", new Class[0]).invoke(null, new Object[0]);
        Class<?> cls = objInvoke.getClass();
        Class<?> cls2 = Integer.TYPE;
        Method declaredMethod = cls.getDeclaredMethod("finishActivity", IBinder.class, cls2, Intent.class, cls2);
        declaredMethod.setAccessible(true);
        declaredMethod.invoke(objInvoke, iBinder, 0, null, 0);
    }

    public final void f(Message message) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "207233026")) {
            iSurgeon.surgeon$dispatch("207233026", new Object[]{this, message});
            return;
        }
        try {
            Object obj = message.obj;
            Field declaredField = obj.getClass().getDeclaredField(UTDataCollectorNodeColumn.ARG1);
            declaredField.setAccessible(true);
            e((IBinder) declaredField.get(obj));
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }
}
