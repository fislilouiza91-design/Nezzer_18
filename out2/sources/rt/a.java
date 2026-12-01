package rt;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import java.io.BufferedInputStream;
import java.io.BufferedWriter;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.io.UnsupportedEncodingException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static File a(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1132447818")) {
            return (File) iSurgeon.surgeon$dispatch("-1132447818", new Object[]{str});
        }
        if (b(str)) {
            return null;
        }
        return new File(str);
    }

    public static boolean b(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2102185901")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("2102185901", new Object[]{str})).booleanValue();
        }
        if (str == null) {
            return true;
        }
        int length = str.length();
        for (int i = 0; i < length; i++) {
            if (!Character.isWhitespace(str.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:105:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:20:0x006c A[PHI: r2
      0x006c: PHI (r2v4 ??) = (r2v17 ??), (r2v18 ??) binds: [B:16:0x0063, B:18:0x0069] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:73:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:75:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:84:0x00ec A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.io.ByteArrayOutputStream] */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static String c(String str) throws Throwable {
        ?? r2;
        ?? r3;
        ?? r4;
        ?? r1;
        ByteArrayOutputStream byteArrayOutputStream;
        byte[] byteArray;
        boolean zBooleanValue;
        boolean z = true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1524232500")) {
            return (String) iSurgeon.surgeon$dispatch("-1524232500", new Object[]{str});
        }
        File fileA = a(str);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1140237173")) {
            return (String) iSurgeon2.surgeon$dispatch("1140237173", new Object[]{fileA, null});
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "1726859449")) {
            byteArray = (byte[]) iSurgeon3.surgeon$dispatch("1726859449", new Object[]{fileA});
        } else {
            ISurgeon iSurgeon4 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon4, "-148043448")) {
                zBooleanValue = ((Boolean) iSurgeon4.surgeon$dispatch("-148043448", new Object[]{fileA})).booleanValue();
            } else if (fileA != null) {
                boolean zExists = fileA.exists();
                r3 = zExists;
                r2 = zExists;
                if (!zExists) {
                    z = false;
                    r3 = r2;
                }
            } else {
                z = false;
                r3 = r2;
            }
            if (z) {
                try {
                    try {
                        r2 = iSurgeon4;
                        z = zBooleanValue;
                        r3 = iSurgeon4;
                        BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(fileA), 524288);
                        try {
                            byteArrayOutputStream = new ByteArrayOutputStream();
                            try {
                                byte[] bArr = new byte[524288];
                                while (true) {
                                    int i = bufferedInputStream.read(bArr, 0, 524288);
                                    if (i == -1) {
                                        break;
                                    }
                                    byteArrayOutputStream.write(bArr, 0, i);
                                    e.printStackTrace();
                                    r2 = iSurgeon4;
                                    z = zBooleanValue;
                                    r3 = iSurgeon4;
                                    byteArray = null;
                                }
                                byteArray = byteArrayOutputStream.toByteArray();
                                try {
                                    bufferedInputStream.close();
                                } catch (IOException e) {
                                    e.printStackTrace();
                                }
                                try {
                                    byteArrayOutputStream.close();
                                } catch (IOException e2) {
                                    e2.printStackTrace();
                                }
                            } catch (IOException e3) {
                                e = e3;
                                e.printStackTrace();
                                try {
                                    bufferedInputStream.close();
                                } catch (IOException e4) {
                                    e4.printStackTrace();
                                }
                                if (byteArrayOutputStream != null) {
                                    try {
                                        byteArrayOutputStream.close();
                                    } catch (IOException e5) {
                                        e5.printStackTrace();
                                    }
                                }
                                r2 = iSurgeon4;
                                z = zBooleanValue;
                                r3 = iSurgeon4;
                                byteArray = null;
                                if (byteArray == null) {
                                    return null;
                                }
                                if (!b(null)) {
                                    try {
                                    } catch (UnsupportedEncodingException e6) {
                                        e6.printStackTrace();
                                        return InitSecurityBridge.BLANK_STRING;
                                    }
                                }
                            }
                        } catch (IOException e7) {
                            e = e7;
                            byteArrayOutputStream = null;
                        } catch (Throwable th) {
                            th = th;
                            r4 = 0;
                            r1 = bufferedInputStream;
                            try {
                                r1.close();
                            } catch (IOException e8) {
                                e8.printStackTrace();
                            }
                            if (r4 == 0) {
                                throw th;
                            }
                            try {
                                r4.close();
                                throw th;
                            } catch (IOException e9) {
                                e9.printStackTrace();
                                throw th;
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        r1 = z;
                        r4 = r3;
                    }
                } catch (FileNotFoundException e11) {
                    e11.printStackTrace();
                }
            } else {
                r2 = iSurgeon4;
                z = zBooleanValue;
                r3 = iSurgeon4;
                byteArray = null;
            }
        }
        if (byteArray == null) {
            return null;
        }
        return !b(null) ? new String(byteArray) : new String(byteArray, (String) null);
    }

    public static void d(String str, String str2) throws Throwable {
        boolean zCreateNewFile;
        boolean zBooleanValue = true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-70663107")) {
            ((Boolean) iSurgeon.surgeon$dispatch("-70663107", new Object[]{str, str2})).getClass();
            return;
        }
        File fileA = a(str);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1801516430")) {
            ((Boolean) iSurgeon2.surgeon$dispatch("-1801516430", new Object[]{fileA, str2, Boolean.FALSE})).getClass();
            return;
        }
        if (fileA == null) {
            return;
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-247719213")) {
            zCreateNewFile = ((Boolean) iSurgeon3.surgeon$dispatch("-247719213", new Object[]{fileA})).booleanValue();
        } else if (fileA.exists()) {
            zCreateNewFile = fileA.isFile();
        } else {
            File parentFile = fileA.getParentFile();
            ISurgeon iSurgeon4 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon4, "-1540753724")) {
                zBooleanValue = ((Boolean) iSurgeon4.surgeon$dispatch("-1540753724", new Object[]{parentFile})).booleanValue();
            } else if (parentFile == null || (!parentFile.exists() ? !parentFile.mkdirs() : !parentFile.isDirectory())) {
                zBooleanValue = false;
            }
            if (zBooleanValue) {
                try {
                    zCreateNewFile = fileA.createNewFile();
                } catch (IOException e) {
                    e.printStackTrace();
                    zCreateNewFile = false;
                }
            } else {
                zCreateNewFile = false;
            }
        }
        if (!zCreateNewFile) {
            fileA.toString();
            return;
        }
        BufferedWriter bufferedWriter = null;
        try {
            try {
                try {
                    BufferedWriter bufferedWriter2 = new BufferedWriter(new FileWriter(fileA, false));
                    try {
                        bufferedWriter2.write(str2);
                        bufferedWriter2.close();
                    } catch (IOException e2) {
                        e = e2;
                        bufferedWriter = bufferedWriter2;
                        e.printStackTrace();
                        if (bufferedWriter != null) {
                            bufferedWriter.close();
                        }
                    } catch (Throwable th) {
                        th = th;
                        bufferedWriter = bufferedWriter2;
                        if (bufferedWriter != null) {
                            try {
                                bufferedWriter.close();
                            } catch (IOException e3) {
                                e3.printStackTrace();
                            }
                        }
                        throw th;
                    }
                } catch (IOException e4) {
                    e4.printStackTrace();
                }
            } catch (IOException e5) {
                e = e5;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
