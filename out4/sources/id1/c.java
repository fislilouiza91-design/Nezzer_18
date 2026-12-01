package id1;

import android.util.Base64;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.android.tlog.protocol.utils.RSAUtils;
import java.io.ByteArrayOutputStream;
import java.security.KeyFactory;
import java.security.spec.X509EncodedKeySpec;
import javax.crypto.Cipher;
import kotlin.jvm.internal.i;
import kotlin.l;
import kotlin.text.d;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public static final c a = new c();

    @NotNull
    public final byte[] a(@NotNull byte[] bArr, @NotNull String str) throws Exception {
        byte[] bArrDoFinal;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-206436866")) {
            return (byte[]) iSurgeon.surgeon$dispatch("-206436866", new Object[]{this, bArr, str});
        }
        Cipher cipher = Cipher.getInstance("RSA/None/PKCS1Padding");
        cipher.init(1, KeyFactory.getInstance(RSAUtils.KEY_ALGORITHM).generatePublic(new X509EncodedKeySpec(Base64.decode(str, 2))));
        l lVar = l.a;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1838617048")) {
            return (byte[]) iSurgeon2.surgeon$dispatch("-1838617048", new Object[]{this, bArr, cipher, 117});
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            int length = bArr.length;
            int i = 0;
            int i2 = 0;
            while (true) {
                int i3 = length - i;
                if (i3 <= 0) {
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    byteArrayOutputStream.close();
                    i.e(byteArray, "ByteArrayOutputStream().…ByteArray()\n            }");
                    return byteArray;
                }
                if (i3 > 117) {
                    bArrDoFinal = cipher.doFinal(bArr, i, 117);
                    i.e(bArrDoFinal, "{\n                      …ck)\n                    }");
                } else {
                    bArrDoFinal = cipher.doFinal(bArr, i, i3);
                    i.e(bArrDoFinal, "{\n                      …et)\n                    }");
                }
                byteArrayOutputStream.write(bArrDoFinal, 0, bArrDoFinal.length);
                i2++;
                i = i2 * 117;
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                kotlin.io.b.a(byteArrayOutputStream, th);
                throw th2;
            }
        }
    }

    @NotNull
    public final String b(@NotNull String str, @NotNull String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1480103928")) {
            return (String) iSurgeon.surgeon$dispatch("1480103928", new Object[]{this, str, str2});
        }
        i.f(str, "data");
        try {
            byte[] bytes = str.getBytes(d.b);
            i.e(bytes, "this as java.lang.String).getBytes(charset)");
            String strEncodeToString = Base64.encodeToString(a(bytes, str2), 2);
            i.e(strEncodeToString, "{\n                Base64…64.NO_WRAP)\n            }");
            return strEncodeToString;
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }
}
