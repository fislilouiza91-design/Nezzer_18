package c1;

import android.content.res.Resources;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f6254a = false;

    public static int a(float f12) {
        return (int) ((f12 * Resources.getSystem().getDisplayMetrics().density) + 0.5f);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0053  */
    public static void b(String str, String str2, String str3) {
        byte b12;
        if (f6254a) {
            return;
        }
        try {
            if (com.aidc.netdetect.a.f8419i) {
                int iHashCode = str.hashCode();
                if (iHashCode != 100) {
                    if (iHashCode != 101) {
                        if (iHashCode != 105) {
                            if (iHashCode == 119 && str.equals("w")) {
                                b12 = 2;
                            } else {
                                b12 = -1;
                            }
                        } else if (str.equals("i")) {
                            b12 = 1;
                        } else {
                            b12 = -1;
                        }
                    } else if (str.equals("e")) {
                        b12 = 3;
                    } else {
                        b12 = -1;
                    }
                } else if (str.equals("d")) {
                    b12 = 0;
                } else {
                    b12 = -1;
                }
                if (b12 == 0) {
                    System.out.println("[D] " + str2 + " " + str3);
                    return;
                }
                if (b12 == 1) {
                    System.out.println("[I] " + str2 + " " + str3);
                    return;
                }
                if (b12 == 2) {
                    System.out.println("[W] " + str2 + " " + str3);
                    return;
                }
                if (b12 != 3) {
                    return;
                }
                System.out.println("[E] " + str2 + " " + str3);
            }
        } catch (Throwable unused) {
            f6254a = true;
        }
    }
}
