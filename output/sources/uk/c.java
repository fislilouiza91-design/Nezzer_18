package uk;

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

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final c f70710a = new c();

    @NotNull
    public final byte[] a(@NotNull byte[] bArr, @NotNull String publicKey) throws Exception {
        byte[] bArrDoFinal;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1780345294")) {
            return (byte[]) iSurgeon.surgeon$dispatch("1780345294", new Object[]{this, bArr, publicKey});
        }
        i.f(publicKey, "publicKey");
        Cipher cipher = Cipher.getInstance("RSA/None/PKCS1Padding");
        cipher.init(1, KeyFactory.getInstance(RSAUtils.KEY_ALGORITHM).generatePublic(new X509EncodedKeySpec(Base64.decode(publicKey, 2))));
        l lVar = l.f58020a;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "148165112")) {
            return (byte[]) iSurgeon2.surgeon$dispatch("148165112", new Object[]{this, bArr, cipher, 117});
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
    public final String b(@NotNull String str, @NotNull String publicKey) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "978113064")) {
            return (String) iSurgeon.surgeon$dispatch("978113064", new Object[]{this, str, publicKey});
        }
        i.f(publicKey, "publicKey");
        try {
            byte[] bytes = str.getBytes(d.f59761b);
            i.e(bytes, "this as java.lang.String).getBytes(charset)");
            String strEncodeToString = Base64.encodeToString(a(bytes, publicKey), 2);
            i.e(strEncodeToString, "{\n                Base64…64.NO_WRAP)\n            }");
            return strEncodeToString;
        } catch (Exception e12) {
            e12.printStackTrace();
            return "";
        }
    }
}
