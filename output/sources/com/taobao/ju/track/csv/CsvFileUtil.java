package com.taobao.ju.track.csv;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Array;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class CsvFileUtil {
    private static final char CHAR = ',';
    private static final Charset CHARSET = Charset.forName("UTF-8");
    private static final String FILE_EXTENSIONS = ".*.csv";

    private static File createFile(String str) throws IOException {
        File file = new File(str);
        if (!file.exists()) {
            File parentFile = file.getParentFile();
            if (parentFile != null) {
                parentFile.mkdirs();
            }
            file.createNewFile();
        }
        return file;
    }

    public static boolean isCSV(File file) {
        return file != null && isCSV(file.getName());
    }

    public static List<String[]> read(String str) {
        if (str == null) {
            return null;
        }
        return read(new File(str));
    }

    public static String[][] readAsArray(String str) {
        if (str == null) {
            return null;
        }
        return readAsArray(new File(str));
    }

    public static String[] readHeaders(String str) {
        if (str == null) {
            return null;
        }
        return readHeaders(new File(str));
    }

    public static File write(File file, List<Object> list) {
        return write(file, CHARSET, list);
    }

    public static boolean isCSV(String str) {
        return str != null && str.matches(FILE_EXTENSIONS);
    }

    public static List<String[]> read(File file) {
        return read(file, CHARSET);
    }

    public static String[][] readAsArray(File file) {
        return readAsArray(file, CHARSET);
    }

    public static String[] readHeaders(File file) {
        return readHeaders(file, CHARSET);
    }

    public static File write(File file, Charset charset, List<Object> list) {
        if (file != null) {
            write(file.getPath(), charset, (List<?>) list);
        }
        return file;
    }

    public static List<String[]> read(String str, Charset charset) {
        if (str == null) {
            return null;
        }
        return read(new File(str), charset);
    }

    public static String[][] readAsArray(String str, Charset charset) {
        if (str == null) {
            return null;
        }
        return readAsArray(new File(str), charset);
    }

    public static String[] readHeaders(String str, Charset charset) {
        if (str == null) {
            return null;
        }
        return readHeaders(new File(str), charset);
    }

    public static File write(String str, List<Object> list) {
        return write(str, CHARSET, (List<?>) list);
    }

    public static List<String[]> read(File file, Charset charset) {
        if (file == null || !file.exists()) {
            return null;
        }
        try {
            return read(new FileInputStream(file), charset);
        } catch (FileNotFoundException e12) {
            e12.printStackTrace();
            return null;
        }
    }

    public static String[][] readAsArray(File file, Charset charset) {
        List<String[]> list = read(file, charset);
        if (list == null || list.size() <= 0 || list.get(0).length <= 0) {
            return null;
        }
        String[][] strArr = (String[][]) Array.newInstance((Class<?>) String.class, list.size(), list.get(0).length);
        list.toArray(strArr);
        return strArr;
    }

    public static String[] readHeaders(File file, Charset charset) {
        if (file == null || !file.exists()) {
            return null;
        }
        try {
            return readHeaders(new FileInputStream(file), charset);
        } catch (FileNotFoundException e12) {
            e12.printStackTrace();
            return null;
        }
    }

    public static File write(String str, Charset charset, List<?> list) {
        File fileCreateFile;
        try {
            fileCreateFile = createFile(str);
        } catch (IOException e12) {
            e12.printStackTrace();
            fileCreateFile = null;
        }
        if (fileCreateFile != null && str != null && list != null) {
            CsvWriter csvWriter = new CsvWriter(str, ',', charset);
            try {
                try {
                    if (list.size() > 0 && (list.get(0) instanceof Map)) {
                        Set setKeySet = ((Map) list.get(0)).keySet();
                        int size = setKeySet.size();
                        String[] strArr = new String[size];
                        setKeySet.toArray(strArr);
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(strArr);
                        Iterator<?> it = list.iterator();
                        while (it.hasNext()) {
                            String[] strArr2 = new String[size];
                            Map map = (Map) it.next();
                            for (int i12 = 0; i12 < size; i12++) {
                                strArr2[i12] = (String) map.get(strArr[i12]);
                            }
                            arrayList.add(strArr2);
                        }
                        write(str, charset, arrayList);
                    } else {
                        for (Object obj : list) {
                            if (obj instanceof String[]) {
                                csvWriter.writeRecord((String[]) obj);
                            } else {
                                csvWriter.write(String.valueOf(obj));
                            }
                        }
                    }
                } catch (IOException e13) {
                    e13.printStackTrace();
                }
                csvWriter.close();
            } catch (Throwable th2) {
                csvWriter.close();
                throw th2;
            }
        }
        return fileCreateFile;
    }

    public static List<String[]> read(InputStream inputStream) {
        return read(inputStream, CHARSET);
    }

    public static String[] readHeaders(InputStream inputStream) {
        return readHeaders(inputStream, CHARSET);
    }

    /* JADX WARN: Not initialized variable reg: 1, insn: 0x0021: MOVE (r0 I:??[OBJECT, ARRAY]) = (r1 I:??[OBJECT, ARRAY]), block:B:11:0x0021 */
    public static List<String[]> read(InputStream inputStream, Charset charset) throws Throwable {
        CsvReader csvReader;
        CsvReader csvReader2;
        CsvReader csvReader3 = null;
        try {
            if (inputStream != null) {
                try {
                    csvReader2 = new CsvReader(inputStream, ',', charset);
                    try {
                        csvReader2.readHeaders();
                        ArrayList arrayList = new ArrayList();
                        while (csvReader2.readRecord()) {
                            arrayList.add(csvReader2.getValues());
                        }
                        csvReader2.close();
                        return arrayList;
                    } catch (Exception e12) {
                        e = e12;
                        e.printStackTrace();
                        if (csvReader2 != null) {
                            csvReader2.close();
                        }
                        return null;
                    }
                } catch (Exception e13) {
                    e = e13;
                    csvReader2 = null;
                } catch (Throwable th2) {
                    th = th2;
                    if (csvReader3 != null) {
                        csvReader3.close();
                    }
                    throw th;
                }
            }
            return null;
        } catch (Throwable th3) {
            th = th3;
            csvReader3 = csvReader;
        }
    }

    /* JADX WARN: Not initialized variable reg: 1, insn: 0x0016: MOVE (r0 I:??[OBJECT, ARRAY]) = (r1 I:??[OBJECT, ARRAY]), block:B:9:0x0016 */
    public static String[] readHeaders(InputStream inputStream, Charset charset) throws Throwable {
        CsvReader csvReader;
        CsvReader csvReader2;
        CsvReader csvReader3 = null;
        try {
            if (inputStream != null) {
                try {
                    csvReader2 = new CsvReader(inputStream, ',', charset);
                    try {
                        csvReader2.readHeaders();
                        String[] headers = csvReader2.getHeaders();
                        csvReader2.close();
                        return headers;
                    } catch (Exception e12) {
                        e = e12;
                        e.printStackTrace();
                        if (csvReader2 != null) {
                            csvReader2.close();
                        }
                        return null;
                    }
                } catch (Exception e13) {
                    e = e13;
                    csvReader2 = null;
                } catch (Throwable th2) {
                    th = th2;
                    if (csvReader3 != null) {
                        csvReader3.close();
                    }
                    throw th;
                }
            }
            return null;
        } catch (Throwable th3) {
            th = th3;
            csvReader3 = csvReader;
        }
    }
}
