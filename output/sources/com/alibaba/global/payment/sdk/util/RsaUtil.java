package com.alibaba.global.payment.sdk.util;

import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.android.tlog.protocol.utils.RSAUtils;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.security.KeyFactory;
import java.security.PublicKey;
import java.security.spec.X509EncodedKeySpec;
import javax.crypto.Cipher;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class RsaUtil {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public enum RSA_CIPHER {
        ECB_PKCS1PADDING("RSA/ECB/PKCS1Padding");

        private String cipherName;

        RSA_CIPHER(String str) {
            this.cipherName = str;
        }

        public String getCipherName() {
            return this.cipherName;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v1, types: [java.io.Closeable[]] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r5v0, types: [boolean] */
    public static byte[] a(byte[] bArr, String str) throws Throwable {
        ByteArrayOutputStream byteArrayOutputStream;
        byte[] bArrDoFinal;
        ISurgeon iSurgeon = $surgeonFlag;
        ?? Support = InstrumentAPI.support(iSurgeon, "308944032");
        if (Support != 0) {
            return (byte[]) iSurgeon.surgeon$dispatch("308944032", new Object[]{bArr, str});
        }
        ?? r6 = 0;
        try {
            if (!TextUtils.isEmpty(str)) {
                try {
                    PublicKey publicKeyGeneratePublic = KeyFactory.getInstance(RSAUtils.KEY_ALGORITHM).generatePublic(new X509EncodedKeySpec(i.a(str)));
                    Cipher cipher = Cipher.getInstance("RSA/None/PKCS1Padding");
                    cipher.init(1, publicKeyGeneratePublic);
                    int length = bArr.length;
                    byteArrayOutputStream = new ByteArrayOutputStream();
                    int i12 = 0;
                    int i13 = 0;
                    while (length > i12) {
                        int i14 = length - i12;
                        if (i14 > 245) {
                            try {
                                bArrDoFinal = cipher.doFinal(bArr, i12, 245);
                            } catch (Exception e12) {
                                e = e12;
                                e.printStackTrace();
                                l.a(byteArrayOutputStream);
                                return null;
                            }
                        } else {
                            bArrDoFinal = cipher.doFinal(bArr, i12, i14);
                        }
                        byteArrayOutputStream.write(bArrDoFinal, 0, bArrDoFinal.length);
                        i13++;
                        i12 = i13 * 245;
                    }
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    l.a(byteArrayOutputStream);
                    return byteArray;
                } catch (Exception e13) {
                    e = e13;
                    byteArrayOutputStream = null;
                } catch (Throwable th2) {
                    th = th2;
                    l.a(new Closeable[]{r6});
                    throw th;
                }
            }
            return null;
        } catch (Throwable th3) {
            th = th3;
            r6 = Support;
        }
    }

    public static byte[] b(byte[] bArr, String str, RSA_CIPHER rsa_cipher) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2105595029")) {
            return (byte[]) iSurgeon.surgeon$dispatch("2105595029", new Object[]{bArr, str, rsa_cipher});
        }
        if (bArr != null && !TextUtils.isEmpty(str) && rsa_cipher != null) {
            try {
                Cipher cipher = Cipher.getInstance(rsa_cipher.getCipherName());
                cipher.init(1, KeyFactory.getInstance(RSAUtils.KEY_ALGORITHM).generatePublic(new X509EncodedKeySpec(i.a(str))));
                return cipher.doFinal(bArr);
            } catch (Exception e12) {
                e12.printStackTrace();
            }
        }
        return null;
    }
}
