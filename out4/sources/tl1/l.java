package tl1;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import java.io.UnsupportedEncodingException;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.spec.InvalidKeySpecException;
import java.util.HashMap;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class l extends k {
    public final HashMap c;
    public final Object d;
    public final h e;
    public final boolean f;

    public l(Context context, String str) {
        super(context, str);
        this.c = new HashMap();
        this.d = new Object();
        this.f = true;
        try {
            String strB = b("/AD91D45E3E72DB6989DDCB13287E75061FABCB933D886E6C6ABEF0939B577138");
            String strB2 = b("/B314B3BF013DF5AC4134E880AF3D2B7C9FFBE8F0305EAC1C898145E2BCF1F21C");
            String strB3 = b("/C767BD8FDF53E53D059BE95B09E2A71056F5F180AECC62836B287ACA5793421B");
            String strB4 = b("/DCB3E6D4C2CF80F30D89CDBC412C964DA8381BB84668769391FBCC3E329AD0FD");
            if (strB == null || strB2 == null || strB3 == null || strB4 == null) {
                this.f = false;
            } else {
                this.e = new h(strB, strB2, strB3, strB4);
            }
        } catch (IllegalArgumentException | NoSuchAlgorithmException | InvalidKeySpecException unused) {
            this.e = null;
        }
    }

    @Override // tl1.f
    public final String a(String str, String str2) {
        String str3 = null;
        if (!this.f) {
            String strB = b(str);
            if (strB != null) {
                return strB;
            }
        } else if (this.e != null) {
            synchronized (this.d) {
                try {
                    String str4 = (String) this.c.get(str);
                    if (str4 != null) {
                        return str4;
                    }
                    String strB2 = b(str);
                    if (strB2 == null) {
                        return null;
                    }
                    SecretKeySpec secretKeySpec = this.e.a;
                    if (secretKeySpec == null) {
                        str3 = strB2;
                    } else {
                        try {
                            str3 = new String(j.c(secretKeySpec, a.a(strB2)), "UTF-8");
                        } catch (UnsupportedEncodingException | IllegalArgumentException | GeneralSecurityException unused) {
                        }
                    }
                    this.c.put(str, str3);
                    return str3;
                } catch (Throwable th) {
                    throw th;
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
            Context context = this.a;
            int identifier = context.getResources().getIdentifier(str2, "string", this.b);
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
        return androidx.recyclerview.widget.c.c(new StringBuilder("SecurityResourcesReader{mKey=, encrypt="), this.f, '}');
    }
}
