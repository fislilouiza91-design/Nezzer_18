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

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final c f55924a = new c();

    @NotNull
    public final byte[] a(@NotNull byte[] bArr, @NotNull String str) throws Exception {
        byte[] bArrDoFinal;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-206436866")) {
            return (byte[]) iSurgeon.surgeon$dispatch("-206436866", new Object[]{this, bArr, str});
        }
        Cipher cipher = Cipher.getInstance("RSA/None/PKCS1Padding");
        cipher.init(1, KeyFactory.getInstance(RSAUtils.KEY_ALGORITHM).generatePublic(new X509EncodedKeySpec(Base64.decode(str, 2))));
        l lVar = l.f58020a;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1838617048")) {
            return (byte[]) iSurgeon2.surgeon$dispatch("-1838617048", new Object[]{this, bArr, cipher, 117});
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            int length = bArr.length;
            int i12 = 0;
            int i13 = 0;
            while (true) {
                int i14 = length - i12;
                if (i14 <= 0) {
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    byteArrayOutputStream.close();
                    i.e(byteArray, "ByteArrayOutputStream().…ByteArray()\n            }");
                    return byteArray;
                }
                if (i14 > 117) {
                    bArrDoFinal = cipher.doFinal(bArr, i12, 117);
                    i.e(bArrDoFinal, "{\n                      …ck)\n                    }");
                } else {
                    bArrDoFinal = cipher.doFinal(bArr, i12, i14);
                    i.e(bArrDoFinal, "{\n                      …et)\n                    }");
                }
                byteArrayOutputStream.write(bArrDoFinal, 0, bArrDoFinal.length);
                i13++;
                i12 = i13 * 117;
            }
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                kotlin.io.b.a(byteArrayOutputStream, th2);
                throw th3;
            }
        }
    }

    @NotNull
    public final String b(@NotNull String data, @NotNull String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1480103928")) {
            return (String) iSurgeon.surgeon$dispatch("1480103928", new Object[]{this, data, str});
        }
        i.f(data, "data");
        try {
            byte[] bytes = data.getBytes(d.f59761b);
            i.e(bytes, "this as java.lang.String).getBytes(charset)");
            String strEncodeToString = Base64.encodeToString(a(bytes, str), 2);
            i.e(strEncodeToString, "{\n                Base64…64.NO_WRAP)\n            }");
            return strEncodeToString;
        } catch (Exception e12) {
            e12.printStackTrace();
            return "";
        }
    }
}
