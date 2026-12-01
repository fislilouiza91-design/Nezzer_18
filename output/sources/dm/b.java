package dm;

import android.text.TextUtils;
import android.util.Base64;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static byte[] a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1038859304")) {
            return (byte[]) iSurgeon.surgeon$dispatch("1038859304", new Object[]{"MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEA9hAiJlzON4kaCDH8e6UgPrpVEyGjQz/KzGREme72zH0jYVCpL0/yfVCSsQecFmAsqkXQQoTOIzUSzhfzHS8bJ3+ELGkSVKpuJYEjJnoBvA2Jqc4IBiBzaVIfdQpoab31j9Fu9funNenIFTaapRN3H7MX0hA7/kWYtFTVrZ/1Kxiq09tVi3JY4DBwqe93fvUvLX4L64oi3STA8/ZyglnSbpdxmrqgTU/yTfdtwu+zOdXlnRFXBTn+SH7i8MPlNSfgA+irUNfcVfpOxjxdh6sMmgdooW7C8DVKPqGpkHS9Y1jlUM9Vf81tsnSgS3DSm/oX+WABsi5HPctXoXDVTSwVaQIDAQAB", 2});
        }
        if (TextUtils.isEmpty("MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEA9hAiJlzON4kaCDH8e6UgPrpVEyGjQz/KzGREme72zH0jYVCpL0/yfVCSsQecFmAsqkXQQoTOIzUSzhfzHS8bJ3+ELGkSVKpuJYEjJnoBvA2Jqc4IBiBzaVIfdQpoab31j9Fu9funNenIFTaapRN3H7MX0hA7/kWYtFTVrZ/1Kxiq09tVi3JY4DBwqe93fvUvLX4L64oi3STA8/ZyglnSbpdxmrqgTU/yTfdtwu+zOdXlnRFXBTn+SH7i8MPlNSfgA+irUNfcVfpOxjxdh6sMmgdooW7C8DVKPqGpkHS9Y1jlUM9Vf81tsnSgS3DSm/oX+WABsi5HPctXoXDVTSwVaQIDAQAB")) {
            return null;
        }
        try {
            return Base64.decode("MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEA9hAiJlzON4kaCDH8e6UgPrpVEyGjQz/KzGREme72zH0jYVCpL0/yfVCSsQecFmAsqkXQQoTOIzUSzhfzHS8bJ3+ELGkSVKpuJYEjJnoBvA2Jqc4IBiBzaVIfdQpoab31j9Fu9funNenIFTaapRN3H7MX0hA7/kWYtFTVrZ/1Kxiq09tVi3JY4DBwqe93fvUvLX4L64oi3STA8/ZyglnSbpdxmrqgTU/yTfdtwu+zOdXlnRFXBTn+SH7i8MPlNSfgA+irUNfcVfpOxjxdh6sMmgdooW7C8DVKPqGpkHS9Y1jlUM9Vf81tsnSgS3DSm/oX+WABsi5HPctXoXDVTSwVaQIDAQAB", 2);
        } catch (Exception e12) {
            j.a("decode2OriginalArr", e12);
            e12.printStackTrace();
            return null;
        }
    }

    public static String b(byte[] bArr) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1089678648")) {
            return (String) iSurgeon.surgeon$dispatch("1089678648", new Object[]{bArr, 2});
        }
        try {
            return Base64.encodeToString(bArr, 2);
        } catch (Exception e12) {
            j.a("encrypt2Base64", e12);
            e12.printStackTrace();
            return null;
        }
    }
}
