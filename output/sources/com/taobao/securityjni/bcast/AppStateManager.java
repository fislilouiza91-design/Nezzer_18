package com.taobao.securityjni.bcast;

import android.content.Intent;
import aq0.a0;
import com.alipay.android.phone.mobilesdk.socketcraft.drafts.Draft_75;
import java.lang.reflect.Array;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@Deprecated
public class AppStateManager {
    public static final String DNS_ACTION = "setaobao.bbox.DNS";
    public static final String EXTRA_DNS_IP = "IPAddress";
    public static final String EXTRA_DNS_LOCAL = "DNSinfolocal";
    public static final String EXTRA_DNS_NET = "DNSinfonet";
    public static final String EXTRA_RT = "RTinfo";
    public static final String EXTRA_SPITEP = "SPITEPinfo";
    private static final int IPV4_SIZE = 4;
    public static int Init = 0;
    public static final String RT_ACTION = "setaobao.bbox.RT";
    public static final int RT_VALUE_100_PERMISSION = 10;
    public static final int RT_VALUE_INVALID = -1;
    public static final int RT_VALUE_LIKELY_1 = 1;
    public static final int RT_VALUE_LIKELY_2 = 2;
    public static final int RT_VALUE_LIKELY_3 = 3;
    public static final int RT_VALUE_LIKELY_4 = 4;
    public static final int RT_VALUE_LIKELY_5 = 5;
    public static final int RT_VALUE_LIKELY_6 = 6;
    public static final int RT_VALUE_LIKELY_7 = 7;
    public static final int RT_VALUE_LIKELY_8 = 8;
    public static final int RT_VALUE_LIKELY_9 = 9;
    public static final int RT_VALUE_UNDETECTABLE = 0;
    public static final String SPITEP_ACTION = "setaobao.bbox.SPITEP";
    public static final int SPITEP_VALUE_NS_0 = 0;
    public static final int SPITEP_VALUE_NS_1 = 1;
    public static final int SPITEP_VALUE_NS_2 = 2;
    public static final int SPITEP_VALUE_NS_3 = 3;

    public static class DoaminIP {

        /* JADX INFO: renamed from: ip, reason: collision with root package name */
        public byte[][] f48980ip;
        public String name;

        private String IpToString() {
            StringBuilder sb2 = new StringBuilder();
            if (this.f48980ip == null) {
                return "null";
            }
            int i12 = 0;
            while (true) {
                byte[][] bArr = this.f48980ip;
                if (i12 >= bArr.length) {
                    return sb2.toString();
                }
                byte[] bArr2 = bArr[i12];
                sb2.append("ip[");
                sb2.append(i12);
                sb2.append("]=");
                if (bArr2 != null) {
                    for (int i13 = 0; i13 < bArr2.length; i13++) {
                        sb2.append(bArr2[i13] & Draft_75.END_OF_FRAME);
                        if (i13 != bArr2.length - 1) {
                            sb2.append(':');
                        }
                    }
                } else {
                    sb2.append("null");
                }
                sb2.append("  ");
                i12++;
            }
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder("DoaminIP [name=");
            sb2.append(this.name);
            sb2.append(", ip=");
            return a0.b(sb2, IpToString(), "]");
        }
    }

    public static final ArrayList<DoaminIP> parserDomainIP(Intent intent) {
        byte[] byteArrayExtra = intent.getByteArrayExtra(EXTRA_DNS_IP);
        byte[][] bArr = null;
        if (byteArrayExtra == null) {
            return null;
        }
        ArrayList<DoaminIP> arrayList = new ArrayList<>();
        int i12 = 0;
        while (i12 < byteArrayExtra.length) {
            int i13 = byteArrayExtra[i12] & Draft_75.END_OF_FRAME;
            String str = new String(byteArrayExtra, i12 + 1, i13);
            int i14 = i12 + i13;
            int i15 = i14 + 1;
            int i16 = byteArrayExtra[i15] & Draft_75.END_OF_FRAME;
            int i17 = i15 + i16;
            if (i17 > byteArrayExtra.length - 1) {
                break;
            }
            int i18 = i16 / 4;
            if (i18 > 0) {
                bArr = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, i18, 4);
                for (int i19 = 0; i19 < i18; i19++) {
                    System.arraycopy(byteArrayExtra, (i19 * 4) + i14 + 2, bArr[i19], 0, 4);
                }
            }
            i12 = i17 + 1;
            DoaminIP doaminIP = new DoaminIP();
            doaminIP.name = str;
            doaminIP.f48980ip = bArr;
            arrayList.add(doaminIP);
        }
        return arrayList;
    }
}
