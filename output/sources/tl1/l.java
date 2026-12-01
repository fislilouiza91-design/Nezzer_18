package tl1;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import com.ahe.jscore.sdk.render.common.Constants;
import java.io.UnsupportedEncodingException;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.spec.InvalidKeySpecException;
import java.util.HashMap;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class l extends k {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f69463c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f69464d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final h f69465e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f69466f;

    public l(Context context, String str) {
        super(context, str);
        this.f69463c = new HashMap();
        this.f69464d = new Object();
        this.f69466f = true;
        try {
            String strB = b("/AD91D45E3E72DB6989DDCB13287E75061FABCB933D886E6C6ABEF0939B577138");
            String strB2 = b("/B314B3BF013DF5AC4134E880AF3D2B7C9FFBE8F0305EAC1C898145E2BCF1F21C");
            String strB3 = b("/C767BD8FDF53E53D059BE95B09E2A71056F5F180AECC62836B287ACA5793421B");
            String strB4 = b("/DCB3E6D4C2CF80F30D89CDBC412C964DA8381BB84668769391FBCC3E329AD0FD");
            if (strB == null || strB2 == null || strB3 == null || strB4 == null) {
                this.f69466f = false;
            } else {
                this.f69465e = new h(strB, strB2, strB3, strB4);
            }
        } catch (IllegalArgumentException | NoSuchAlgorithmException | InvalidKeySpecException unused) {
            this.f69465e = null;
        }
    }

    @Override // tl1.f
    public final String a(String str, String str2) {
        String str3 = null;
        if (!this.f69466f) {
            String strB = b(str);
            if (strB != null) {
                return strB;
            }
        } else if (this.f69465e != null) {
            synchronized (this.f69464d) {
                try {
                    String str4 = (String) this.f69463c.get(str);
                    if (str4 != null) {
                        return str4;
                    }
                    String strB2 = b(str);
                    if (strB2 == null) {
                        return null;
                    }
                    SecretKeySpec secretKeySpec = this.f69465e.f69459a;
                    if (secretKeySpec == null) {
                        str3 = strB2;
                    } else {
                        try {
                            str3 = new String(j.c(secretKeySpec, a.a(strB2)), "UTF-8");
                        } catch (UnsupportedEncodingException | IllegalArgumentException | GeneralSecurityException unused) {
                        }
                    }
                    this.f69463c.put(str, str3);
                    return str3;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return null;
    }

    public final String b(String str) {
        String str2 = "";
        try {
            str2 = "agc_" + a.b(MessageDigest.getInstance("SHA-256").digest(str.getBytes("UTF-8")));
        } catch (UnsupportedEncodingException | NoSuchAlgorithmException unused) {
        }
        if (!TextUtils.isEmpty(str2)) {
            Context context = this.f69461a;
            int identifier = context.getResources().getIdentifier(str2, Constants.DefType.DEF_TYPE_STRING, this.f69462b);
            if (identifier != 0) {
                try {
                    return context.getResources().getString(identifier);
                } catch (Resources.NotFoundException unused2) {
                }
            }
        }
        return null;
    }

    public final String toString() {
        return androidx.recyclerview.widget.c.c(new StringBuilder("SecurityResourcesReader{mKey=, encrypt="), this.f69466f, '}');
    }
}
