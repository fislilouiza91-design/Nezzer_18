package wj1;

import android.os.Build;
import androidx.annotation.RequiresApi;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class n {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Pattern f72166b = Pattern.compile("lib/([^/]+)/(.*\\.so)$");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f72167a;

    public n(f fVar) throws IOException {
        this.f72167a = fVar;
    }

    @RequiresApi(21)
    public static void b(r rVar, k kVar) throws IllegalAccessException, IOException, InvocationTargetException {
        ZipFile zipFile;
        try {
            zipFile = new ZipFile(rVar.a());
            try {
                HashMap map = new HashMap();
                Enumeration<? extends ZipEntry> enumerationEntries = zipFile.entries();
                while (enumerationEntries.hasMoreElements()) {
                    ZipEntry zipEntryNextElement = enumerationEntries.nextElement();
                    Matcher matcher = f72166b.matcher(zipEntryNextElement.getName());
                    if (matcher.matches()) {
                        String strGroup = matcher.group(1);
                        String strGroup2 = matcher.group(2);
                        Set hashSet = (Set) map.get(strGroup);
                        if (hashSet == null) {
                            hashSet = new HashSet();
                            map.put(strGroup, hashSet);
                        }
                        hashSet.add(new m(zipEntryNextElement, strGroup2));
                    }
                }
                HashMap map2 = new HashMap();
                for (String str : Build.SUPPORTED_ABIS) {
                    if (map.containsKey(str)) {
                        for (m mVar : (Set) map.get(str)) {
                            boolean zContainsKey = map2.containsKey(mVar.f72164a);
                            String str2 = mVar.f72164a;
                            if (!zContainsKey) {
                                map2.put(str2, mVar);
                            }
                        }
                    }
                }
                kVar.a(zipFile, new HashSet(map2.values()));
                zipFile.close();
            } catch (IOException e12) {
                e = e12;
                if (zipFile != null) {
                    try {
                        zipFile.close();
                    } catch (IOException e13) {
                        Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(e, e13);
                    }
                }
                throw e;
            }
        } catch (IOException e14) {
            e = e14;
            zipFile = null;
        }
    }

    @RequiresApi(21)
    public final HashSet a() throws IllegalAccessException, IOException, InvocationTargetException {
        f fVar = this.f72167a;
        HashSet<r> hashSetA = fVar.a();
        ArrayList<String> arrayList = new ArrayList();
        File file = new File(fVar.g(), "native-libraries");
        f.e(file);
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                if (file2.isDirectory()) {
                    arrayList.add(file2.getName());
                }
            }
        }
        for (String str : arrayList) {
            Iterator it = hashSetA.iterator();
            do {
                if (!it.hasNext()) {
                    File file3 = new File(fVar.g(), "native-libraries");
                    f.e(file3);
                    File fileD = f.d(file3, str);
                    f.e(fileD);
                    f.c(fileD);
                    break;
                }
            } while (!((r) it.next()).b().equals(str));
        }
        HashSet hashSet = new HashSet();
        for (r rVar : hashSetA) {
            HashSet hashSet2 = new HashSet();
            b(rVar, new i(this, hashSet2, rVar));
            String strB = rVar.b();
            HashSet<File> hashSet3 = new HashSet();
            File file4 = new File(fVar.g(), "native-libraries");
            f.e(file4);
            File fileD2 = f.d(file4, strB);
            f.e(fileD2);
            File[] fileArrListFiles2 = fileD2.listFiles();
            if (fileArrListFiles2 != null) {
                for (File file5 : fileArrListFiles2) {
                    if (file5.isFile()) {
                        hashSet3.add(file5);
                    }
                }
            }
            for (File file6 : hashSet3) {
                if (!hashSet2.contains(file6)) {
                    file6.getAbsolutePath();
                    rVar.a().getAbsolutePath();
                    File parentFile = file6.getParentFile().getParentFile();
                    File file7 = new File(fVar.g(), "native-libraries");
                    f.e(file7);
                    if (!parentFile.equals(file7)) {
                        throw new IllegalStateException("File to remove is not a native library");
                    }
                    f.c(file6);
                }
            }
            hashSet.addAll(hashSet2);
        }
        return hashSet;
    }

    public final void c(r rVar, HashSet hashSet, l lVar) throws IOException {
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            m mVar = (m) it.next();
            String strB = rVar.b();
            String str = mVar.f72164a;
            f fVar = this.f72167a;
            fVar.getClass();
            File file = new File(fVar.g(), "native-libraries");
            f.e(file);
            File fileD = f.d(file, strB);
            f.e(fileD);
            File fileD2 = f.d(fileD, str);
            boolean z12 = false;
            if (fileD2.exists() && fileD2.length() == mVar.f72165b.getSize() && !fileD2.canWrite()) {
                z12 = true;
            }
            lVar.a(mVar, fileD2, z12);
        }
    }
}
