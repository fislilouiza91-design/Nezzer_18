package dm;

import android.content.ContextWrapper;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.util.Base64;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a extends ContextWrapper {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static String b(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1933652546")) {
            return (String) iSurgeon.surgeon$dispatch("-1933652546", new Object[]{str, str2});
        }
        String strA = com.aliexpress.framework.base.a.a(str, " ", str2);
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            messageDigest.update(strA.getBytes(StandardCharsets.UTF_8));
            String strSubstring = Base64.encodeToString(Arrays.copyOfRange(messageDigest.digest(), 0, 9), 3).substring(0, 11);
            StringBuilder sb2 = new StringBuilder("pkg: ");
            sb2.append(str);
            sb2.append(" -- hash: ");
            sb2.append(strSubstring);
            return strSubstring;
        } catch (NoSuchAlgorithmException e12) {
            j.a("AppSignatureHelper_hash", e12);
            return null;
        }
    }

    public final ArrayList<String> a() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1182778736")) {
            return (ArrayList) iSurgeon.surgeon$dispatch("1182778736", new Object[]{this});
        }
        ArrayList<String> arrayList = new ArrayList<>();
        try {
            String packageName = getPackageName();
            for (Signature signature : getPackageManager().getPackageInfo(packageName, 64).signatures) {
                String strB = b(packageName, signature.toCharsString());
                if (strB != null) {
                    arrayList.add(strB);
                }
            }
        } catch (PackageManager.NameNotFoundException e12) {
            j.a("AppSignatureHelper_getAppSignatures", e12);
        }
        return arrayList;
    }
}
