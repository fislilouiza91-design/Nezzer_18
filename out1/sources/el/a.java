package el;

import ag0.i;
import android.content.Context;
import android.content.pm.PackageManager;
import aq0.a0;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.google.android.play.core.splitinstall.internal.d0;
import com.google.android.play.core.splitinstall.internal.f0;
import com.ut.device.UTDevice;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a {
    public static byte[] a(Context context, String str, HashMap map) throws Exception {
        String str2;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        String str3 = bl.b.f4557m.f4561d;
        String str4 = CodeInputView.EMPTY_TEXT;
        if (str3 == null) {
            str3 = CodeInputView.EMPTY_TEXT;
        }
        try {
            str2 = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (PackageManager.NameNotFoundException unused) {
            str2 = "Unknown";
        }
        String str5 = bl.b.f4557m.f4562e;
        if (str5 != null) {
            str4 = str5;
        }
        String utdid = UTDevice.getUtdid(context);
        StringBuilder sbC = i.c("ak=", str, "&av=", str3, "&avsys=");
        com.lazada.msg.ui.component.translationpanel.i.b(sbC, str2, "&c=", str4, "&d=");
        String strB = a0.b(sbC, utdid, "&sv=6.5.1.3");
        if (strB.length() > 0) {
            int length = strB.getBytes().length;
            byteArrayOutputStream.write(new byte[]{(byte) ((length >> 8) & 255), (byte) (length & 255)});
            byteArrayOutputStream.write(strB.getBytes());
        } else {
            byteArrayOutputStream.write(new byte[]{(byte) 0, (byte) 0});
        }
        if (map.size() > 0) {
            for (String str6 : map.keySet()) {
                byteArrayOutputStream.write(d0.d(Integer.valueOf(str6).intValue()));
                String str7 = (String) map.get(str6);
                if (str7 != null) {
                    byteArrayOutputStream.write(d0.d(str7.getBytes().length));
                    byteArrayOutputStream.write(str7.getBytes());
                } else {
                    byteArrayOutputStream.write(d0.d(0));
                }
            }
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        try {
            byteArrayOutputStream.close();
        } catch (IOException e10) {
            e10.toString();
        }
        byte[] bArrC = f0.c(byteArray);
        if (bArrC == null || bArrC.length >= 16777216) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
        byteArrayOutputStream2.write(1);
        int length2 = bArrC.length;
        byteArrayOutputStream2.write(new byte[]{(byte) ((length2 >> 16) & 255), (byte) ((length2 >> 8) & 255), (byte) (length2 & 255)});
        byteArrayOutputStream2.write(1);
        byteArrayOutputStream2.write((byte) 9);
        byteArrayOutputStream2.write(0);
        byteArrayOutputStream2.write(0);
        byteArrayOutputStream2.write(bArrC);
        byte[] byteArray2 = byteArrayOutputStream2.toByteArray();
        try {
            byteArrayOutputStream2.close();
            return byteArray2;
        } catch (IOException e11) {
            e11.toString();
            return byteArray2;
        }
    }
}
