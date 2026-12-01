package ss;

import com.aliexpress.alg.uniapi.device.Device;
import com.aliexpress.service.utils.NetWorkUtil;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final /* synthetic */ class a {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[Device.MobileNetworkType.values().length];
        a = iArr;
        iArr[Device.MobileNetworkType.MOBILE_NETWORK_TYPE_2G.ordinal()] = 1;
        iArr[Device.MobileNetworkType.MOBILE_NETWORK_TYPE_3G.ordinal()] = 2;
        iArr[Device.MobileNetworkType.MOBILE_NETWORK_TYPE_4G.ordinal()] = 3;
        iArr[Device.MobileNetworkType.MOBILE_NETWORK_TYPE_5G.ordinal()] = 4;
        iArr[Device.MobileNetworkType.MOBILE_NETWORK_TYPE_OTHER.ordinal()] = 5;
        int[] iArr2 = new int[NetWorkUtil.MobileNetworkType.values().length];
        iArr2[NetWorkUtil.MobileNetworkType.MOBILE_NETWORK_TYPE_4G.ordinal()] = 1;
        iArr2[NetWorkUtil.MobileNetworkType.MOBILE_NETWORK_TYPE_3G.ordinal()] = 2;
        iArr2[NetWorkUtil.MobileNetworkType.MOBILE_NETWORK_TYPE_2G.ordinal()] = 3;
    }
}
