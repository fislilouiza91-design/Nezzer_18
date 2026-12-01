package ch;

import android.app.Notification;
import android.app.NotificationManager;
import android.os.Build;
import android.service.notification.StatusBarNotification;
import androidx.annotation.NonNull;
import com.alibaba.aliexpresshd.statusbar.NotifyId;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import eu0.i;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final NotificationManager f4726c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f4724a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedHashMap<NotifyId, Notification> f4725b = new LinkedHashMap<>(10);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C0049a f4727d = new C0049a();

    /* JADX INFO: renamed from: ch.a$a, reason: collision with other inner class name */
    public class C0049a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public C0049a() {
        }

        public static boolean a(C0049a c0049a, NotifyId notifyId) {
            c0049a.getClass();
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1436479488")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("1436479488", new Object[]{c0049a, notifyId})).booleanValue();
            }
            try {
                if (Build.VERSION.SDK_INT >= 23) {
                    for (StatusBarNotification statusBarNotification : a.this.f4726c.getActiveNotifications()) {
                        if (notifyId.equals(new NotifyId(statusBarNotification.getTag(), statusBarNotification.getId()))) {
                            return true;
                        }
                    }
                }
            } catch (Throwable th2) {
                i.b("NotificationSDK_contains", th2);
                th2.printStackTrace();
            }
            return false;
        }
    }

    public a(NotificationManager notificationManager) {
        this.f4726c = notificationManager;
    }

    public final boolean a(@NonNull NotifyId notifyId) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-744047608")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-744047608", new Object[]{this, notifyId, null})).booleanValue();
        }
        this.f4725b.put(notifyId, null);
        return true;
    }

    public final boolean b(@NonNull NotifyId notifyId) {
        boolean zBooleanValue;
        boolean zA;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-539584859")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-539584859", new Object[]{this, notifyId})).booleanValue();
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        boolean zSupport = InstrumentAPI.support(iSurgeon2, "-156836928");
        LinkedHashMap<NotifyId, Notification> linkedHashMap = this.f4725b;
        if (zSupport) {
            zA = ((Boolean) iSurgeon2.surgeon$dispatch("-156836928", new Object[]{this, notifyId})).booleanValue();
        } else {
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "1454149262")) {
                zBooleanValue = ((Boolean) iSurgeon3.surgeon$dispatch("1454149262", new Object[]{this})).booleanValue();
            } else {
                zBooleanValue = this.f4724a && Build.VERSION.SDK_INT >= 23;
            }
            zA = zBooleanValue ? C0049a.a(this.f4727d, notifyId) : linkedHashMap.containsKey(notifyId);
        }
        if (!zA) {
            return false;
        }
        linkedHashMap.remove(notifyId);
        return true;
    }

    public final void c(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-891609188")) {
            iSurgeon.surgeon$dispatch("-891609188", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            this.f4724a = z10;
        }
    }
}
