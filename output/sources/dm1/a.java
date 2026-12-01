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

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Uri f51401a = Uri.parse("content://com.huawei.hwid");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String[] f51402b = {"B92825C2BD5D6D6D1E7F39EECD17843B7D9016F611136B75441BC6F4D3F00F05", "E49D5C2C0E11B3B1B96CA56C6DE2A14EC7DAB5CCC3B5F300D03E5B4DBA44F539"};

    public static String a(Context context) {
        if (Build.VERSION.SDK_INT >= 24) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(context.createDeviceProtectedStorageContext().getFilesDir());
            return a0.b(sb2, File.separator, "aegis");
        }
        StringBuilder sb3 = new StringBuilder();
        sb3.append(context.getApplicationContext().getFilesDir());
        return a0.b(sb3, File.separator, "aegis");
    }

    public static String b(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        for (byte b12 : bArr) {
            String hexString = Integer.toHexString(b12 & Draft_75.END_OF_FRAME);
            if (hexString.length() == 1) {
                sb2.append('0');
            }
            sb2.append(hexString);
        }
        return sb2.toString();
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
                byte[] bArr = new byte[2048];
                while (true) {
                    int i12 = byteArrayInputStream.read(bArr, 0, 2048);
                    if (i12 == -1) {
                        f.a(fileOutputStream2);
                        return;
                    }
                    fileOutputStream2.write(bArr, 0, i12);
                }
            } catch (IOException unused) {
                fileOutputStream = fileOutputStream2;
                f.a(fileOutputStream);
            } catch (Throwable th2) {
                th = th2;
                fileOutputStream = fileOutputStream2;
                f.a(fileOutputStream);
                throw th;
            }
        } catch (IOException unused2) {
        } catch (Throwable th3) {
            th = th3;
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
        } catch (PackageManager.NameNotFoundException e12) {
            e12.getMessage();
        } catch (Exception e13) {
            e13.getMessage();
        }
        return new byte[0];
    }

    public static boolean e(String str) {
        int i12;
        if (!TextUtils.isEmpty(str)) {
            String[] strArrSplit = str.split("\\.");
            String[] strArrSplit2 = "4.0.2.300".split("\\.");
            int length = strArrSplit.length;
            int length2 = strArrSplit2.length;
            int iMax = Math.max(length, length2);
            int i13 = 0;
            while (i13 < iMax) {
                if (i13 < length) {
                    try {
                        i12 = Integer.parseInt(strArrSplit[i13]);
                    } catch (Exception e12) {
                        e12.getMessage();
                        return i13 >= length2;
                    }
                } else {
                    i12 = 0;
                }
                int i14 = i13 < length2 ? Integer.parseInt(strArrSplit2[i13]) : 0;
                if (i12 >= i14) {
                    if (i12 > i14) {
                        break;
                    }
                    i13++;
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
            } catch (NoSuchAlgorithmException e12) {
                e12.getMessage();
            }
        }
        return "";
    }

    public static boolean g(Context context) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(a(context));
        return u.c(a0.b(sb2, File.separator, "hmsrootcas.bks"));
    }

    public static synchronized FileInputStream h(Context context) {
        ByteArrayInputStream byteArrayInputStream;
        InputStream inputStreamOpenInputStream;
        ByteArrayInputStream byteArrayInputStream2;
        String strB;
        if (context != null) {
            if (android.taobao.windvane.connect.b.f792x == null) {
                android.taobao.windvane.connect.b.f792x = context.getApplicationContext();
            }
        }
        Context context2 = android.taobao.windvane.connect.b.f792x;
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
        String[] strArr = f51402b;
        int length = strArr.length;
        int i12 = 0;
        while (true) {
            if (i12 >= length) {
                if ("E49D5C2C0E11B3B1B96CA56C6DE2A14EC7DAB5CCC3B5F300D03E5B4DBA44F539".equalsIgnoreCase(f(d(context2, PackageConstants.SERVICES_PACKAGE_ALL_SCENE)))) {
                    break;
                }
                return null;
            }
            if (strArr[i12].equalsIgnoreCase(f(bArrD))) {
                break;
            }
            i12++;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            inputStreamOpenInputStream = context2.getContentResolver().openInputStream(Uri.withAppendedPath(f51401a, "files/hmsrootcas.bks"));
            try {
                try {
                    byte[] bArr = new byte[1024];
                    try {
                        while (true) {
                            int i13 = inputStreamOpenInputStream.read(bArr);
                            if (i13 <= -1) {
                                break;
                            }
                            byteArrayOutputStream.write(bArr, 0, i13);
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
                    } catch (Exception e12) {
                        e = e12;
                        byteArrayInputStream3 = byteArrayInputStream2;
                        e.getMessage();
                        f.a(inputStreamOpenInputStream);
                        f.a(byteArrayOutputStream);
                        f.a(byteArrayInputStream3);
                    } catch (Throwable th2) {
                        th = th2;
                        f.a(inputStreamOpenInputStream);
                        f.a(byteArrayOutputStream);
                        f.a(byteArrayInputStream2);
                        throw th;
                    }
                    byteArrayOutputStream.flush();
                    byteArrayInputStream2 = new ByteArrayInputStream(byteArrayOutputStream.toByteArray());
                } catch (Exception e13) {
                    e = e13;
                }
            } catch (Throwable th3) {
                th = th3;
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
        } catch (Exception e14) {
            e = e14;
            inputStreamOpenInputStream = null;
        } catch (Throwable th4) {
            th = th4;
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
