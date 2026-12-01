package mv;

import android.app.Application;
import android.os.Build;
import android.os.Handler;
import android.os.Message;
import androidx.annotation.NonNull;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a implements Handler.Callback {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public final /* synthetic */ Handler.Callback a;
    public final /* synthetic */ Application b;

    public a(Handler.Callback callback, Application application) {
        this.a = callback;
        this.b = application;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:30:0x0062 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:70:0x006e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:79:? A[RETURN, SYNTHETIC] */
    @Override // android.os.Handler.Callback
    public final boolean handleMessage(@NonNull Message message) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1715000153")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1715000153", new Object[]{this, message})).booleanValue();
        }
        if (b.b != null) {
            int i = Build.VERSION.SDK_INT;
            Application application = this.b;
            Handler.Callback callback = this.a;
            if (i < 28) {
                int i2 = message.what;
                if (i2 == 104) {
                    if (callback != null) {
                        try {
                            if (callback.handleMessage(message)) {
                                return true;
                            }
                        } catch (Throwable th) {
                            b.a.d(message);
                            b.a(application, th);
                        }
                    }
                    return false;
                }
                if (i2 == 107) {
                    if (callback != null) {
                        if (callback.handleMessage(message)) {
                            return true;
                        }
                    }
                    return false;
                }
                if (i2 == 109) {
                    if (callback != null) {
                        try {
                            if (callback.handleMessage(message)) {
                                return true;
                            }
                        } catch (Throwable th2) {
                            b.a(application, th2);
                        }
                    }
                    return false;
                }
                switch (i2) {
                    case 100:
                        if (callback != null) {
                            try {
                                if (callback.handleMessage(message)) {
                                    return true;
                                }
                            } catch (Throwable th3) {
                                b.a.a(message);
                                b.a(application, th3);
                                if (callback != null) {
                                    try {
                                        if (callback.handleMessage(message)) {
                                            return true;
                                        }
                                    } catch (Throwable th4) {
                                        b.a.b(message);
                                        b.a(application, th4);
                                    }
                                    break;
                                }
                                return false;
                            }
                        }
                        break;
                    case 101:
                    case 102:
                        if (callback != null) {
                            try {
                                if (callback.handleMessage(message)) {
                                    return true;
                                }
                            } catch (Throwable th5) {
                                b.a.c(message);
                                b.a(application, th5);
                            }
                            break;
                        }
                        return false;
                }
            } else if (message.what == 159 && callback != null) {
                try {
                    if (callback.handleMessage(message)) {
                        return true;
                    }
                } catch (Throwable th6) {
                    b.a.a(message);
                    b.a(application, th6);
                }
            }
        }
        return false;
    }
}
