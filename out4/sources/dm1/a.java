package dm1;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.taobao.windvane.extra.uc.u;
import android.text.TextUtils;
import aq0.a0;
import ax1.f;
import com.alipay.android.phone.mobilesdk.socketcraft.drafts.Draft_75;
import com.huawei.hms.common.PackageConstants;
import com.taobao.accs.data.Message;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a {
    public static final Uri a = Uri.parse("content://com.huawei.hwid");
    public static final String[] b = {"B92825C2BD5D6D6D1E7F39EECD17843B7D9016F611136B75441BC6F4D3F00F05", "E49D5C2C0E11B3B1B96CA56C6DE2A14EC7DAB5CCC3B5F300D03E5B4DBA44F539"};

    public static String a(Context context) {
        if (Build.VERSION.SDK_INT >= 24) {
            StringBuilder sb = new StringBuilder();
            sb.append(androidx.profileinstaller.a.a(context).getFilesDir());
            return a0.b(sb, File.separator, "aegis");
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(context.getApplicationContext().getFilesDir());
        return a0.b(sb2, File.separator, "aegis");
    }

    public static String b(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (byte b2 : bArr) {
            String hexString = Integer.toHexString(b2 & Draft_75.END_OF_FRAME);
            if (hexString.length() == 1) {
                sb.append('0');
            }
            sb.append(hexString);
        }
        return sb.toString();
    }

    public static void c(ByteArrayInputStream byteArrayInputStream, Context context) throws Throwable {
        String strA = a(context);
        if (!u.c(strA) && !TextUtils.isEmpty(strA)) {
            File file = new File(strA);
            if (!file.exists()) {
                file.mkdirs();
            }
        }
        File file2 = new File(strA, "hmsrootcas.bks");
        if (file2.exists()) {
            file2.delete();
        }
        FileOutputStream fileOutputStream = null;
        try {
            FileOutputStream fileOutputStream2 = new FileOutputStream(file2);
            try {
                byte[] bArr = new byte[Message.FLAG_RET];
                while (true) {
                    int i = byteArrayInputStream.read(bArr, 0, Message.FLAG_RET);
                    if (i == -1) {
                        f.a(fileOutputStream2);
                        return;
                    }
                    fileOutputStream2.write(bArr, 0, i);
                }
            } catch (IOException unused) {
                fileOutputStream = fileOutputStream2;
                f.a(fileOutputStream);
            } catch (Throwable th) {
                th = th;
                fileOutputStream = fileOutputStream2;
                f.a(fileOutputStream);
                throw th;
            }
        } catch (IOException unused2) {
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static byte[] d(Context context, String str) {
        PackageInfo packageInfo;
        if (TextUtils.isEmpty(str)) {
            return new byte[0];
        }
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager != null && (packageInfo = packageManager.getPackageInfo(str, 64)) != null) {
                return packageInfo.signatures[0].toByteArray();
            }
        } catch (PackageManager.NameNotFoundException e) {
            e.getMessage();
        } catch (Exception e2) {
            e2.getMessage();
        }
        return new byte[0];
    }

    public static boolean e(String str) {
        int i;
        if (!TextUtils.isEmpty(str)) {
            String[] strArrSplit = str.split("\\.");
            String[] strArrSplit2 = "4.0.2.300".split("\\.");
            int length = strArrSplit.length;
            int length2 = strArrSplit2.length;
            int iMax = Math.max(length, length2);
            int i2 = 0;
            while (i2 < iMax) {
                if (i2 < length) {
                    try {
                        i = Integer.parseInt(strArrSplit[i2]);
                    } catch (Exception e) {
                        e.getMessage();
                        return i2 >= length2;
                    }
                } else {
                    i = 0;
                }
                int i3 = i2 < length2 ? Integer.parseInt(strArrSplit2[i2]) : 0;
                if (i >= i3) {
                    if (i > i3) {
                        break;
                    }
                    i2++;
                }
            }
            return true;
        }
        return false;
    }

    public static String f(byte[] bArr) {
        if (bArr != null && bArr.length != 0) {
            try {
                return b(MessageDigest.getInstance("SHA-256").digest(bArr));
            } catch (NoSuchAlgorithmException e) {
                e.getMessage();
            }
        }
        return "";
    }

    public static boolean g(Context context) {
        StringBuilder sb = new StringBuilder();
        sb.append(a(context));
        return u.c(a0.b(sb, File.separator, "hmsrootcas.bks"));
    }

    public static synchronized FileInputStream h(Context context) {
        ByteArrayInputStream byteArrayInputStream;
        InputStream inputStreamOpenInputStream;
        ByteArrayInputStream byteArrayInputStream2;
        String strB;
        if (context != null) {
            if (android.taobao.windvane.connect.b.x == null) {
                android.taobao.windvane.connect.b.x = context.getApplicationContext();
            }
        }
        Context context2 = android.taobao.windvane.connect.b.x;
        InputStream inputStream = null;
        byteArrayInputStream = null;
        byteArrayInputStream = null;
        ByteArrayInputStream byteArrayInputStream3 = null;
        if (context2 == null) {
            return null;
        }
        if (!e(c.a("com.huawei.hwid")) && !e(c.a(PackageConstants.SERVICES_PACKAGE_ALL_SCENE))) {
            c.a("com.huawei.hwid");
            return null;
        }
        byte[] bArrD = d(context2, "com.huawei.hwid");
        String[] strArr = b;
        int length = strArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                if ("E49D5C2C0E11B3B1B96CA56C6DE2A14EC7DAB5CCC3B5F300D03E5B4DBA44F539".equalsIgnoreCase(f(d(context2, PackageConstants.SERVICES_PACKAGE_ALL_SCENE)))) {
                    break;
                }
                return null;
            }
            if (strArr[i].equalsIgnoreCase(f(bArrD))) {
                break;
            }
            i++;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            inputStreamOpenInputStream = context2.getContentResolver().openInputStream(Uri.withAppendedPath(a, "files/hmsrootcas.bks"));
            try {
                try {
                    byte[] bArr = new byte[1024];
                    try {
                        while (true) {
                            int i2 = inputStreamOpenInputStream.read(bArr);
                            if (i2 <= -1) {
                                break;
                            }
                            byteArrayOutputStream.write(bArr, 0, i2);
                            e.getMessage();
                            f.a(inputStreamOpenInputStream);
                            f.a(byteArrayOutputStream);
                            f.a(byteArrayInputStream3);
                            return i(context2);
                        }
                        String string = d.a(context2).getString("bks_hash", "");
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        if (byteArray == null) {
                            strB = "";
                        } else {
                            try {
                                MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                                messageDigest.update(byteArray);
                                strB = b(messageDigest.digest());
                            } catch (NoSuchAlgorithmException unused) {
                                strB = "";
                            }
                        }
                        if (!g(context2) || !string.equals(strB)) {
                            c(byteArrayInputStream2, context2);
                            d.a(context2).edit().putString("bks_hash", strB).apply();
                        }
                        f.a(inputStreamOpenInputStream);
                        f.a(byteArrayOutputStream);
                        f.a(byteArrayInputStream2);
                    } catch (Exception e) {
                        e = e;
                        byteArrayInputStream3 = byteArrayInputStream2;
                        e.getMessage();
                        f.a(inputStreamOpenInputStream);
                        f.a(byteArrayOutputStream);
                        f.a(byteArrayInputStream3);
                    } catch (Throwable th) {
                        th = th;
                        f.a(inputStreamOpenInputStream);
                        f.a(byteArrayOutputStream);
                        f.a(byteArrayInputStream2);
                        throw th;
                    }
                    byteArrayOutputStream.flush();
                    byteArrayInputStream2 = new ByteArrayInputStream(byteArrayOutputStream.toByteArray());
                } catch (Exception e2) {
                    e = e2;
                }
            } catch (Throwable th2) {
                th = th2;
                InputStream inputStream2 = inputStreamOpenInputStream;
                byteArrayInputStream = byteArrayInputStream3;
                inputStream = inputStream2;
                byteArrayInputStream2 = byteArrayInputStream;
                inputStreamOpenInputStream = inputStream;
                f.a(inputStreamOpenInputStream);
                f.a(byteArrayOutputStream);
                f.a(byteArrayInputStream2);
                throw th;
            }
        } catch (Exception e3) {
            e = e3;
            inputStreamOpenInputStream = null;
        } catch (Throwable th3) {
            th = th3;
            byteArrayInputStream = null;
            byteArrayInputStream2 = byteArrayInputStream;
            inputStreamOpenInputStream = inputStream;
            f.a(inputStreamOpenInputStream);
            f.a(byteArrayOutputStream);
            f.a(byteArrayInputStream2);
            throw th;
        }
        return i(context2);
    }

    public static FileInputStream i(Context context) {
        if (!g(context)) {
            return null;
        }
        try {
            return new FileInputStream(a(context) + File.separator + "hmsrootcas.bks");
        } catch (FileNotFoundException unused) {
            return null;
        }
    }
}
