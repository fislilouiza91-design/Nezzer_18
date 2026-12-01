package or1;

import android.app.Application;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import androidx.annotation.NonNull;
import dr1.i;
import java.io.File;
import java.io.IOException;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.Iterator;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class a {
    public static int a = -1;

    @NonNull
    public static int a() {
        if (b(i.g) != 8) {
            String str = Build.SUPPORTED_ABIS[0];
            if (!str.toLowerCase().startsWith("arm64") && !str.toLowerCase().startsWith("x86_64") && !str.toLowerCase().startsWith("mips64")) {
                return (str.toLowerCase().startsWith("armeabi") || str.toLowerCase().startsWith("armeabi-v7a") || str.toLowerCase().startsWith("x86")) ? 7 : -1;
            }
        }
        return 8;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x003b  */
    public static int b(Application application) throws Throwable {
        int i;
        File parentFile;
        int i2 = a;
        if (i2 != -1) {
            return i2;
        }
        String str = application.getApplicationInfo().nativeLibraryDir;
        int i3 = 7;
        if (str == null) {
            i = -1;
        } else {
            File file = new File(str);
            if (file.isDirectory()) {
                String lowerCase = file.getName().toLowerCase();
                if (lowerCase.startsWith("arm64")) {
                    i = 8;
                } else if (lowerCase.equals("arm")) {
                    i = 7;
                } else {
                    i = -1;
                }
            } else {
                i = -1;
            }
        }
        if (i == -1) {
            ApplicationInfo applicationInfo = application.getApplicationInfo();
            HashSet hashSet = new HashSet();
            hashSet.add(applicationInfo.sourceDir);
            String[] strArr = applicationInfo.splitSourceDirs;
            if (strArr != null) {
                hashSet.addAll(Arrays.asList(strArr));
            }
            HashSet<String> hashSet2 = new HashSet();
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                ZipFile zipFile = null;
                try {
                    try {
                        ZipFile zipFile2 = new ZipFile((String) it.next());
                        try {
                            Enumeration<? extends ZipEntry> enumerationEntries = zipFile2.entries();
                            while (enumerationEntries.hasMoreElements()) {
                                String name = enumerationEntries.nextElement().getName();
                                if (!name.contains("../") && (parentFile = new File(name).getParentFile()) != null && parentFile.getPath().startsWith("lib/")) {
                                    hashSet2.add(parentFile.getName());
                                }
                            }
                            try {
                                zipFile2.close();
                            } catch (IOException e) {
                                e.printStackTrace();
                            }
                        } catch (IOException e2) {
                            e = e2;
                            zipFile = zipFile2;
                            e.printStackTrace();
                            if (zipFile != null) {
                                zipFile.close();
                            }
                        } catch (Throwable th) {
                            th = th;
                            zipFile = zipFile2;
                            if (zipFile != null) {
                                try {
                                    zipFile.close();
                                } catch (IOException e3) {
                                    e3.printStackTrace();
                                }
                            }
                            throw th;
                        }
                    } catch (IOException e4) {
                        e = e4;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            }
            if (Build.SUPPORTED_64_BIT_ABIS.length != 0) {
                if (hashSet2.isEmpty()) {
                    i3 = 8;
                    break;
                }
                for (String str2 : hashSet2) {
                    if ("arm64-v8a".endsWith(str2) || "x86_64".equals(str2) || "mips64".equals(str2)) {
                        i3 = 8;
                        break;
                    }
                }
            }
            i = i3;
        }
        a = i;
        return i;
    }
}
