package gg0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.File;
import java.io.FileFilter;
import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import javax.net.ssl.HttpsURLConnection;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    static {
        System.getProperty("line.separator");
    }

    public static boolean a(File file) {
        boolean zBooleanValue = true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "55085441")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("55085441", new Object[]{file})).booleanValue();
        }
        if (file == null) {
            return false;
        }
        if (file.exists()) {
            return file.isFile();
        }
        File parentFile = file.getParentFile();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "547224150")) {
            zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("547224150", new Object[]{parentFile})).booleanValue();
        } else if (parentFile == null || (!parentFile.exists() ? !parentFile.mkdirs() : !parentFile.isDirectory())) {
            zBooleanValue = false;
        }
        if (!zBooleanValue) {
            return false;
        }
        try {
            return file.createNewFile();
        } catch (IOException e12) {
            e12.printStackTrace();
            return false;
        }
    }

    public static boolean b(File file) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1828059053")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1828059053", new Object[]{file})).booleanValue();
        }
        if (file.isDirectory()) {
            return d(file);
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1329499375")) {
            return ((Boolean) iSurgeon2.surgeon$dispatch("-1329499375", new Object[]{file})).booleanValue();
        }
        return !file.exists() || (file.isFile() && file.delete());
    }

    public static boolean c(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1816573895")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1816573895", new Object[]{str})).booleanValue();
        }
        File fileG = g(str);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1707666074")) {
            return ((Boolean) iSurgeon2.surgeon$dispatch("-1707666074", new Object[]{fileG})).booleanValue();
        }
        e eVar = new e();
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-1715982883")) {
            return ((Boolean) iSurgeon3.surgeon$dispatch("-1715982883", new Object[]{fileG, eVar})).booleanValue();
        }
        if (fileG != null) {
            if (fileG.exists()) {
                if (fileG.isDirectory()) {
                    File[] fileArrListFiles = fileG.listFiles();
                    if (fileArrListFiles != null && fileArrListFiles.length != 0) {
                        for (File file : fileArrListFiles) {
                            if (eVar.accept(file)) {
                                if (file.isFile()) {
                                    if (!file.delete()) {
                                    }
                                } else if (!file.isDirectory() || d(file)) {
                                }
                            }
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public static boolean d(File file) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1298555194")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1298555194", new Object[]{file})).booleanValue();
        }
        if (!file.exists()) {
            return true;
        }
        if (file.isDirectory()) {
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles != null && fileArrListFiles.length != 0) {
                for (File file2 : fileArrListFiles) {
                    if (file2.isFile()) {
                        if (file2.delete()) {
                        }
                    } else if (!file2.isDirectory() || d(file2)) {
                    }
                }
            }
            return file.delete();
        }
        return false;
    }

    public static long e(File file) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1303176597")) {
            return ((Long) iSurgeon.surgeon$dispatch("-1303176597", new Object[]{file})).longValue();
        }
        if (!m(file)) {
            return -1L;
        }
        File[] fileArrListFiles = file.listFiles();
        long jE = 0;
        if (fileArrListFiles != null && fileArrListFiles.length != 0) {
            for (File file2 : fileArrListFiles) {
                jE = (file2.isDirectory() ? e(file2) : file2.length()) + jE;
            }
        }
        return jE;
    }

    public static long f(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2056078658") ? ((Long) iSurgeon.surgeon$dispatch("-2056078658", new Object[]{str})).longValue() : e(g(str));
    }

    public static File g(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2040131228")) {
            return (File) iSurgeon.surgeon$dispatch("-2040131228", new Object[]{str});
        }
        if (m.e(str)) {
            return null;
        }
        return new File(str);
    }

    public static String h(File file) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "185775705")) {
            return (String) iSurgeon.surgeon$dispatch("185775705", new Object[]{file});
        }
        String path = file.getPath();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1031586202")) {
            return (String) iSurgeon2.surgeon$dispatch("-1031586202", new Object[]{path});
        }
        if (m.e(path)) {
            return "";
        }
        int iLastIndexOf = path.lastIndexOf(46);
        return (iLastIndexOf == -1 || path.lastIndexOf(File.separator) >= iLastIndexOf) ? "" : path.substring(iLastIndexOf + 1);
    }

    public static long i(File file) {
        boolean zBooleanValue = false;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-473391904")) {
            return ((Long) iSurgeon.surgeon$dispatch("-473391904", new Object[]{file})).longValue();
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1916926734")) {
            zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("-1916926734", new Object[]{file})).booleanValue();
        } else if (file != null && file.exists() && file.isFile()) {
            zBooleanValue = true;
        }
        if (zBooleanValue) {
            return file.length();
        }
        return -1L;
    }

    public static long j(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "583531187")) {
            return ((Long) iSurgeon.surgeon$dispatch("583531187", new Object[]{str})).longValue();
        }
        if (str.matches("[a-zA-z]+://[^\\s]*")) {
            try {
                HttpsURLConnection httpsURLConnection = (HttpsURLConnection) new URL(str).openConnection();
                httpsURLConnection.setRequestProperty("Accept-Encoding", "identity");
                httpsURLConnection.connect();
                if (httpsURLConnection.getResponseCode() == 200) {
                    return httpsURLConnection.getContentLength();
                }
                return -1L;
            } catch (IOException e12) {
                e12.printStackTrace();
            }
        }
        return i(g(str));
    }

    public static long k(List<File> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1355590587")) {
            return ((Long) iSurgeon.surgeon$dispatch("1355590587", new Object[]{list})).longValue();
        }
        long jE = 0;
        if (list != null && list.size() > 0) {
            for (File file : list) {
                if (file != null) {
                    jE = (file.isDirectory() ? e(file) : file.length()) + jE;
                }
            }
        }
        return jE;
    }

    public static String l(File file) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-701315981")) {
            return (String) iSurgeon.surgeon$dispatch("-701315981", new Object[]{file});
        }
        if (file.isDirectory()) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-1119292124")) {
                return (String) iSurgeon2.surgeon$dispatch("-1119292124", new Object[]{file});
            }
            long jE = e(file);
            return jE == -1 ? "" : m.a(jE);
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-41313777")) {
            return (String) iSurgeon3.surgeon$dispatch("-41313777", new Object[]{file});
        }
        long jI = i(file);
        return jI == -1 ? "" : m.a(jI);
    }

    public static boolean m(File file) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-624767803")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-624767803", new Object[]{file})).booleanValue();
        }
        return file != null && file.exists() && file.isDirectory();
    }

    public static boolean n(File file) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-333081994")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-333081994", new Object[]{file})).booleanValue();
        }
        return file != null && file.exists();
    }

    public static List<File> o(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "589591631")) {
            return (List) iSurgeon.surgeon$dispatch("589591631", new Object[]{str});
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1611450186")) {
            return (List) iSurgeon2.surgeon$dispatch("-1611450186", new Object[]{str, null});
        }
        File fileG = g(str);
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "1978198168")) {
            return (List) iSurgeon3.surgeon$dispatch("1978198168", new Object[]{fileG, Boolean.FALSE});
        }
        ISurgeon iSurgeon4 = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon4, "1766678591") ? (List) iSurgeon4.surgeon$dispatch("1766678591", new Object[]{fileG, Boolean.FALSE, null}) : p(fileG, new f(), false);
    }

    public static List p(File file, FileFilter fileFilter, boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1160629728") ? (List) iSurgeon.surgeon$dispatch("-1160629728", new Object[]{file, fileFilter, Boolean.valueOf(z12), null}) : r(file, fileFilter, z12);
    }

    public static List<File> q(String str, FileFilter fileFilter, boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1634743308")) {
            return (List) iSurgeon.surgeon$dispatch("1634743308", new Object[]{str, fileFilter, Boolean.valueOf(z12)});
        }
        File fileG = g(str);
        ISurgeon iSurgeon2 = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon2, "-1703913159") ? (List) iSurgeon2.surgeon$dispatch("-1703913159", new Object[]{fileG, fileFilter, Boolean.valueOf(z12)}) : p(fileG, fileFilter, z12);
    }

    public static List<File> r(File file, FileFilter fileFilter, boolean z12) {
        File[] fileArrListFiles;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2146401107")) {
            return (List) iSurgeon.surgeon$dispatch("-2146401107", new Object[]{file, fileFilter, Boolean.valueOf(z12)});
        }
        ArrayList arrayList = new ArrayList();
        if (m(file) && (fileArrListFiles = file.listFiles()) != null && fileArrListFiles.length != 0) {
            for (File file2 : fileArrListFiles) {
                if (fileFilter.accept(file2)) {
                    arrayList.add(file2);
                }
                if (z12 && file2.isDirectory()) {
                    arrayList.addAll(r(file2, fileFilter, true));
                }
            }
        }
        return arrayList;
    }
}
