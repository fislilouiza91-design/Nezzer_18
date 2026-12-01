package uk;

import android.util.Base64;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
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
    public static final c f16541a = new c();

    @NotNull
    public final byte[] a(@NotNull byte[] bArr, @NotNull String str) throws Exception {
        byte[] bArrDoFinal;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1780345294")) {
            return (byte[]) iSurgeon.surgeon$dispatch("1780345294", new Object[]{this, bArr, str});
        }
        i.f(str, "publicKey");
        Cipher cipher = Cipher.getInstance("RSA/None/PKCS1Padding");
        cipher.init(1, KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode(str, 2))));
        l lVar = l.a;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "148165112")) {
            return (byte[]) iSurgeon2.surgeon$dispatch("148165112", new Object[]{this, bArr, cipher, 117});
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            int length = bArr.length;
            int i10 = 0;
            int i11 = 0;
            while (true) {
                int i12 = length - i10;
                if (i12 <= 0) {
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    byteArrayOutputStream.close();
                    i.e(byteArray, "ByteArrayOutputStream().…ByteArray()\n            }");
                    return byteArray;
                }
                if (i12 > 117) {
                    bArrDoFinal = cipher.doFinal(bArr, i10, 117);
                    i.e(bArrDoFinal, "{\n                      …ck)\n                    }");
                } else {
                    bArrDoFinal = cipher.doFinal(bArr, i10, i12);
                    i.e(bArrDoFinal, "{\n                      …et)\n                    }");
                }
                byteArrayOutputStream.write(bArrDoFinal, 0, bArrDoFinal.length);
                i11++;
                i10 = i11 * 117;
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
    public final String b(@NotNull String str, @NotNull String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "978113064")) {
            return (String) iSurgeon.surgeon$dispatch("978113064", new Object[]{this, str, str2});
        }
        i.f(str2, "publicKey");
        try {
            byte[] bytes = str.getBytes(d.b);
            i.e(bytes, "this as java.lang.String).getBytes(charset)");
            String strEncodeToString = Base64.encodeToString(a(bytes, str2), 2);
            i.e(strEncodeToString, "{\n                Base64…64.NO_WRAP)\n            }");
            return strEncodeToString;
        } catch (Exception e10) {
            e10.printStackTrace();
            return CodeInputView.EMPTY_TEXT;
        }
    }
}
