package ph;

import android.content.Context;
import android.content.SharedPreferences;
import java.io.UnsupportedEncodingException;
import java.util.Random;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Random f65691a = new Random();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f65692b = "";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f65693c = "";

    public static String a(Context context) {
        String strC;
        if (context != null) {
            try {
                String string = context.getSharedPreferences("UTCommon", 0).getString("_ie", "");
                if (!m.e(string)) {
                    String str = new String(b.a(string.getBytes()), "UTF-8");
                    if (!m.e(str)) {
                        return str;
                    }
                }
            } catch (Exception unused) {
            }
            synchronized (i.class) {
                strC = f65692b;
            }
        } else {
            strC = null;
        }
        if (m.e(strC)) {
            strC = c();
        }
        if (context != null) {
            try {
                SharedPreferences.Editor editorEdit = context.getSharedPreferences("UTCommon", 0).edit();
                editorEdit.putString("_ie", new String(b.b(strC.getBytes("UTF-8"))));
                editorEdit.commit();
            } catch (UnsupportedEncodingException e12) {
                e12.printStackTrace();
            }
        }
        return strC;
    }

    public static String b(Context context) {
        String strC;
        if (context != null) {
            try {
                String string = context.getSharedPreferences("UTCommon", 0).getString("_is", "");
                if (!m.e(string)) {
                    String str = new String(b.a(string.getBytes()), "UTF-8");
                    if (!m.e(str)) {
                        return str;
                    }
                }
            } catch (Exception unused) {
            }
            synchronized (i.class) {
                strC = f65693c;
            }
        } else {
            strC = null;
        }
        if (m.e(strC)) {
            strC = c();
        }
        if (context != null) {
            try {
                SharedPreferences.Editor editorEdit = context.getSharedPreferences("UTCommon", 0).edit();
                editorEdit.putString("_is", new String(b.b(strC.getBytes("UTF-8"))));
                editorEdit.commit();
            } catch (UnsupportedEncodingException e12) {
                e12.printStackTrace();
            }
        }
        return strC;
    }

    public static final String c() {
        int iCurrentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        int iNanoTime = (int) System.nanoTime();
        Random random = f65691a;
        int iNextInt = random.nextInt();
        int iNextInt2 = random.nextInt();
        byte[] bArrA = bn.a.a(iCurrentTimeMillis);
        byte[] bArrA2 = bn.a.a(iNanoTime);
        byte[] bArrA3 = bn.a.a(iNextInt);
        byte[] bArrA4 = bn.a.a(iNextInt2);
        byte[] bArr = new byte[16];
        System.arraycopy(bArrA, 0, bArr, 0, 4);
        System.arraycopy(bArrA2, 0, bArr, 4, 4);
        System.arraycopy(bArrA3, 0, bArr, 8, 4);
        System.arraycopy(bArrA4, 0, bArr, 12, 4);
        try {
            return new String(b.b(bArr), "US-ASCII");
        } catch (UnsupportedEncodingException e12) {
            throw new AssertionError(e12);
        }
    }
}
