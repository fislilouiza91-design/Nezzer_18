package nv;

import android.content.Intent;
import android.os.IBinder;
import android.os.Message;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.open.nocaptcha.INoCaptchaComponent;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a implements e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @Override // nv.e
    public final void a(Message message) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1201517250")) {
            iSurgeon.surgeon$dispatch("-1201517250", new Object[]{this, message});
            return;
        }
        try {
            Object obj = message.obj;
            Field declaredField = obj.getClass().getDeclaredField(INoCaptchaComponent.token);
            declaredField.setAccessible(true);
            e((IBinder) declaredField.get(obj));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // nv.e
    public final void b(Message message) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "794270084")) {
            iSurgeon.surgeon$dispatch("794270084", new Object[]{this, message});
            return;
        }
        try {
            e((IBinder) message.obj);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // nv.e
    public final void c(Message message) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2047654251")) {
            iSurgeon.surgeon$dispatch("2047654251", new Object[]{this, message});
            return;
        }
        try {
            e((IBinder) message.obj);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // nv.e
    public final void d(Message message) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1625982223")) {
            iSurgeon.surgeon$dispatch("1625982223", new Object[]{this, message});
            return;
        }
        try {
            e((IBinder) message.obj);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void e(IBinder iBinder) throws Exception {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1026719380")) {
            iSurgeon.surgeon$dispatch("1026719380", new Object[]{this, iBinder});
        } else {
            Object objInvoke = Class.forName("android.app.ActivityManagerNative").getDeclaredMethod("getDefault", new Class[0]).invoke(null, new Object[0]);
            objInvoke.getClass().getDeclaredMethod("finishActivity", IBinder.class, Integer.TYPE, Intent.class, Boolean.TYPE).invoke(objInvoke, iBinder, 0, null, Boolean.FALSE);
        }
    }
}
