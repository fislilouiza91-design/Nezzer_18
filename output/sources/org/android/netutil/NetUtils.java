package org.android.netutil;

import androidx.annotation.Keep;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Keep
public class NetUtils {
    public static String getDefaultGateway(String str) {
        return native_GetDefaultGateway(str);
    }

    public static String getPreferNextHop(String str) {
        return getPreferNextHop(str, 1);
    }

    private static native long native_CreateAndRegister(long j12, NetListener netListener);

    private static native String native_GetDefaultGateway(String str);

    private static native void native_UnRegister(long j12);

    public static boolean registerNetListener(NetListener netListener) {
        if (netListener == null) {
            return false;
        }
        long jNative_CreateAndRegister = native_CreateAndRegister(netListener.netListenerType.getValue(), netListener);
        netListener.native_ptr = jNative_CreateAndRegister;
        return jNative_CreateAndRegister != 0;
    }

    public static void unRegisterNetListener(NetListener netListener) {
        if (netListener != null) {
            long j12 = netListener.native_ptr;
            if (j12 != 0) {
                native_UnRegister(j12);
            }
        }
    }

    public static String getPreferNextHop(String str, int i12) {
        Future<b> futureLaunch = new PingTask(str, 0, 1, 0, i12).launch();
        if (futureLaunch == null) {
            return null;
        }
        try {
            b bVar = futureLaunch.get();
            if (bVar != null) {
                return bVar.f65006b;
            }
            return null;
        } catch (Exception e12) {
            e12.printStackTrace();
            return null;
        }
    }
}
