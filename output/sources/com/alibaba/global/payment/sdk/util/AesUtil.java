package com.alibaba.global.payment.sdk.util;

import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class AesUtil {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public enum AES_CIPHER {
        ECB_PKCS5PADDING("AES/ECB/PKCS5Padding");

        private String cipherName;

        AES_CIPHER(String str) {
            this.cipherName = str;
        }

        public String getCipherName() {
            return this.cipherName;
        }
    }

    public static final byte[] a(byte[] bArr, String str, AES_CIPHER aes_cipher) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "76660428")) {
            return (byte[]) iSurgeon.surgeon$dispatch("76660428", new Object[]{bArr, str, aes_cipher});
        }
        if (bArr != null && !TextUtils.isEmpty(str) && aes_cipher != null) {
            try {
                SecretKeySpec secretKeySpec = new SecretKeySpec(i.a(str), "AES");
                Cipher cipher = Cipher.getInstance(aes_cipher.getCipherName());
                cipher.init(1, secretKeySpec);
                return cipher.doFinal(bArr);
            } catch (Exception e12) {
                e12.printStackTrace();
            }
        }
        return null;
    }
}
