package kh;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyManager;
import android.text.TextUtils;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static String f14453a = "Unknown";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static SubscriptionManager f14454b;

    public static class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Context f14455a;

        public a(Context context) {
            this.f14455a = context;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Context context = this.f14455a;
            synchronized (c.class) {
                if (Build.VERSION.SDK_INT < 22) {
                    return;
                }
                if (c.f14454b == null) {
                    try {
                        SubscriptionManager subscriptionManagerA = kh.a.a(context.getSystemService("telephony_subscription_service"));
                        c.f14454b = subscriptionManagerA;
                        if (subscriptionManagerA == null) {
                            ph.e.f("NetworkOperatorUtil", "SubscriptionManager is null");
                        } else {
                            c.f14454b.addOnSubscriptionsChangedListener(new d(context));
                            ph.e.f("NetworkOperatorUtil", "addOnSubscriptionsChangedListener");
                        }
                    } catch (Throwable th2) {
                        ph.e.h("NetworkOperatorUtil", th2, new Object[0]);
                    }
                }
            }
        }
    }

    public static class b extends Handler {
        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            try {
                Object obj = message.obj;
                if (obj != null && (obj instanceof Runnable)) {
                    try {
                        ((Runnable) obj).run();
                    } catch (Throwable th2) {
                        ph.e.h("NetworkOperatorUtil", th2, new Object[0]);
                    }
                }
            } catch (Throwable th3) {
                ph.e.h("NetworkOperatorUtil", th3, new Object[0]);
            }
            super.handleMessage(message);
        }
    }

    public static synchronized void a(Context context) throws Exception {
        if (Build.VERSION.SDK_INT < 22) {
            return;
        }
        if (f14454b == null) {
            b bVar = new b(Looper.getMainLooper());
            a aVar = new a(context);
            ph.e.d();
            try {
                Message messageObtain = Message.obtain();
                messageObtain.what = 1;
                messageObtain.obj = aVar;
                bVar.sendMessage(messageObtain);
            } catch (Throwable unused) {
            }
        }
    }

    public static synchronized void b(Context context) {
        ph.e.f("NetworkOperatorUtil", "updateNetworkOperatorName");
        try {
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            if (telephonyManager == null) {
                f14453a = "Unknown";
                return;
            }
            if (telephonyManager.getSimState() == 5) {
                String simOperator = telephonyManager.getSimOperator();
                if (TextUtils.isEmpty(simOperator)) {
                    String simOperatorName = telephonyManager.getSimOperatorName();
                    if (TextUtils.isEmpty(simOperatorName)) {
                        f14453a = "Unknown";
                        return;
                    } else {
                        f14453a = simOperatorName;
                        return;
                    }
                }
                if (!simOperator.equals("46000") && !simOperator.equals("46002") && !simOperator.equals("46007") && !simOperator.equals("46008")) {
                    if (!simOperator.equals("46001") && !simOperator.equals("46006") && !simOperator.equals("46009")) {
                        if (!simOperator.equals("46003") && !simOperator.equals("46005") && !simOperator.equals("46011")) {
                            String simOperatorName2 = telephonyManager.getSimOperatorName();
                            if (TextUtils.isEmpty(simOperatorName2)) {
                                f14453a = "Unknown";
                                return;
                            } else {
                                f14453a = simOperatorName2;
                                return;
                            }
                        }
                        f14453a = "中国电信";
                        return;
                    }
                    f14453a = "中国联通";
                    return;
                }
                f14453a = "中国移动";
                return;
            }
            f14453a = "Unknown";
        } catch (Exception e10) {
            ph.e.h("NetworkOperatorUtil", e10, new Object[0]);
        }
    }
}
