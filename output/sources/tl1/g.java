package tl1;

import android.text.TextUtils;
import java.io.UnsupportedEncodingException;
import java.security.GeneralSecurityException;
import java.security.NoSuchAlgorithmException;
import java.security.spec.InvalidKeySpecException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SecretKeySpec f69458a;

    public g(f fVar) {
        try {
            String strA = fVar.a("/code/code1", null);
            String strA2 = fVar.a("/code/code2", null);
            String strA3 = fVar.a("/code/code3", null);
            String strA4 = fVar.a("/code/code4", null);
            if (strA == null || strA2 == null || strA3 == null || strA4 == null) {
                return;
            }
            this.f69458a = j.a(a.a(strA), a.a(strA2), a.a(strA3), a.a(strA4), 10000);
        } catch (IllegalArgumentException | NoSuchAlgorithmException | InvalidKeySpecException unused) {
            this.f69458a = null;
        }
    }

    public static boolean b(String str) {
        return !TextUtils.isEmpty(str) && Pattern.matches("^\\[!([A-Fa-f0-9]*)]", str);
    }

    public static String c(String str) {
        try {
            Matcher matcher = Pattern.compile("^\\[!([A-Fa-f0-9]*)]").matcher(str);
            if (matcher.find()) {
                return matcher.group(1);
            }
        } catch (IllegalStateException | IndexOutOfBoundsException unused) {
        }
        return "";
    }

    public final String a(String str) {
        if (this.f69458a == null || !b(str)) {
            return null;
        }
        try {
            return new String(j.c(this.f69458a, a.a(c(str))), "UTF-8");
        } catch (UnsupportedEncodingException | IllegalArgumentException | GeneralSecurityException unused) {
            return null;
        }
    }
}
