package dm;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class e {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static String a(String str) throws Exception {
        RSAPublicKey rSAPublicKey;
        byte[] bArrDoFinal;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1062920309")) {
            return (String) iSurgeon.surgeon$dispatch("-1062920309", new Object[]{str});
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "934202151")) {
            rSAPublicKey = (RSAPublicKey) iSurgeon2.surgeon$dispatch("934202151", new Object[]{"MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEA9hAiJlzON4kaCDH8e6UgPrpVEyGjQz/KzGREme72zH0jYVCpL0/yfVCSsQecFmAsqkXQQoTOIzUSzhfzHS8bJ3+ELGkSVKpuJYEjJnoBvA2Jqc4IBiBzaVIfdQpoab31j9Fu9funNenIFTaapRN3H7MX0hA7/kWYtFTVrZ/1Kxiq09tVi3JY4DBwqe93fvUvLX4L64oi3STA8/ZyglnSbpdxmrqgTU/yTfdtwu+zOdXlnRFXBTn+SH7i8MPlNSfgA+irUNfcVfpOxjxdh6sMmgdooW7C8DVKPqGpkHS9Y1jlUM9Vf81tsnSgS3DSm/oX+WABsi5HPctXoXDVTSwVaQIDAQAB"});
        } else {
            try {
                rSAPublicKey = (RSAPublicKey) KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(b.a()));
            } catch (NullPointerException e) {
                j.a("RsaUtilLoadPublicKey", e);
                throw new Exception("公钥数据为空");
            } catch (NoSuchAlgorithmException e2) {
                j.a("RsaUtilLoadPublicKey", e2);
                throw new Exception("无此算法");
            } catch (InvalidKeySpecException e3) {
                j.a("RsaUtilLoadPublicKey", e3);
                throw new Exception("公钥非法");
            }
        }
        byte[] bytes = str.getBytes();
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-1315230434")) {
            bArrDoFinal = (byte[]) iSurgeon3.surgeon$dispatch("-1315230434", new Object[]{rSAPublicKey, bytes});
        } else {
            if (rSAPublicKey == null) {
                throw new Exception("加密公钥为空, 请设置");
            }
            try {
                Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
                cipher.init(1, rSAPublicKey);
                bArrDoFinal = cipher.doFinal(bytes);
            } catch (InvalidKeyException e4) {
                j.a("RsaUtilEncrypt", e4);
                throw new Exception("加密公钥非法,请检查");
            } catch (NoSuchAlgorithmException e5) {
                j.a("RsaUtilEncrypt", e5);
                throw new Exception("无此加密算法");
            } catch (BadPaddingException e6) {
                j.a("RsaUtilEncrypt", e6);
                throw new Exception("明文数据已损坏");
            } catch (IllegalBlockSizeException e7) {
                j.a("RsaUtilEncrypt", e7);
                throw new Exception("明文长度非法");
            } catch (NoSuchPaddingException e8) {
                j.a("RsaUtilEncrypt", e8);
                e8.printStackTrace();
                bArrDoFinal = null;
            }
        }
        return b.b(bArrDoFinal);
    }
}
