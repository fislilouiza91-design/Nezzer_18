package c1;

import android.content.res.Resources;
import com.ahe.android.hybridengine.feature.snapshot.model.AHESnapshotModel;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f4582a = false;

    public static int a(float f10) {
        return (int) ((f10 * Resources.getSystem().getDisplayMetrics().density) + 0.5f);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0053  */
    public static void b(String str, String str2, String str3) {
        byte b10;
        if (f4582a) {
            return;
        }
        try {
            if (com.aidc.netdetect.a.f6315i) {
                int iHashCode = str.hashCode();
                if (iHashCode != 100) {
                    if (iHashCode != 101) {
                        if (iHashCode != 105) {
                            if (iHashCode == 119 && str.equals(AHESnapshotModel.KEY_W)) {
                                b10 = 2;
                            } else {
                                b10 = -1;
                            }
                        } else if (str.equals("i")) {
                            b10 = 1;
                        } else {
                            b10 = -1;
                        }
                    } else if (str.equals("e")) {
                        b10 = 3;
                    } else {
                        b10 = -1;
                    }
                } else if (str.equals("d")) {
                    b10 = 0;
                } else {
                    b10 = -1;
                }
                if (b10 == 0) {
                    System.out.println("[D] " + str2 + " " + str3);
                    return;
                }
                if (b10 == 1) {
                    System.out.println("[I] " + str2 + " " + str3);
                    return;
                }
                if (b10 == 2) {
                    System.out.println("[W] " + str2 + " " + str3);
                    return;
                }
                if (b10 != 3) {
                    return;
                }
                System.out.println("[E] " + str2 + " " + str3);
            }
        } catch (Throwable unused) {
            f4582a = true;
        }
    }
}
