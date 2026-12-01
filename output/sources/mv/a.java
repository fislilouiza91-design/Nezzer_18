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

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Handler.Callback f62480a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Application f62481b;

    public a(Handler.Callback callback, Application application) {
        this.f62480a = callback;
        this.f62481b = application;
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
        if (b.f62483b != null) {
            int i12 = Build.VERSION.SDK_INT;
            Application application = this.f62481b;
            Handler.Callback callback = this.f62480a;
            if (i12 < 28) {
                int i13 = message.what;
                if (i13 == 104) {
                    if (callback != null) {
                        try {
                            if (callback.handleMessage(message)) {
                                return true;
                            }
                        } catch (Throwable th2) {
                            b.f62482a.d(message);
                            b.a(application, th2);
                        }
                    }
                    return false;
                }
                if (i13 == 107) {
                    if (callback != null) {
                        if (callback.handleMessage(message)) {
                            return true;
                        }
                    }
                    return false;
                }
                if (i13 == 109) {
                    if (callback != null) {
                        try {
                            if (callback.handleMessage(message)) {
                                return true;
                            }
                        } catch (Throwable th3) {
                            b.a(application, th3);
                        }
                    }
                    return false;
                }
                switch (i13) {
                    case 100:
                        if (callback != null) {
                            try {
                                if (callback.handleMessage(message)) {
                                    return true;
                                }
                            } catch (Throwable th4) {
                                b.f62482a.a(message);
                                b.a(application, th4);
                                if (callback != null) {
                                    try {
                                        if (callback.handleMessage(message)) {
                                            return true;
                                        }
                                    } catch (Throwable th5) {
                                        b.f62482a.b(message);
                                        b.a(application, th5);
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
                            } catch (Throwable th6) {
                                b.f62482a.c(message);
                                b.a(application, th6);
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
                } catch (Throwable th7) {
                    b.f62482a.a(message);
                    b.a(application, th7);
                }
            }
        }
        return false;
    }
}
