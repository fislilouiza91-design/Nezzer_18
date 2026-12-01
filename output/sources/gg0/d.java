package gg0;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.uc.webview.export.extension.SettingKeys;
import java.io.BufferedInputStream;
import java.io.BufferedWriter;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.io.UnsupportedEncodingException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class d {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public interface a {
        void a(IOException iOException);
    }

    /* JADX WARN: Code duplicated, block: B:105:0x0123 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:122:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:93:0x0116 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r0v8, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r0v9, types: [java.io.BufferedInputStream, java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.io.ByteArrayOutputStream] */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r7v2 */
    public static String a(String str, a aVar) throws Throwable {
        ?? r1;
        ?? r6;
        ByteArrayOutputStream byteArrayOutputStream;
        ?? r12;
        byte[] byteArray;
        ?? r13 = 1;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-840753370")) {
            return (String) iSurgeon.surgeon$dispatch("-840753370", new Object[]{str, aVar});
        }
        File fileC = m.c(str);
        ISurgeon iSurgeon2 = $surgeonFlag;
        ?? r14 = 0;
        if (InstrumentAPI.support(iSurgeon2, "-1437015409")) {
            return (String) iSurgeon2.surgeon$dispatch("-1437015409", new Object[]{fileC, null, aVar});
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-998237165")) {
            byteArray = (byte[]) iSurgeon3.surgeon$dispatch("-998237165", new Object[]{fileC, null, aVar});
        } else {
            ?? D = m.d(fileC);
            try {
                if (D == 0) {
                    byteArray = null;
                } else {
                    try {
                        D = new BufferedInputStream(new FileInputStream(fileC), SettingKeys.CREATE_FLAG_RENDER_STRATEGY_ONLY_VALID_ONCE);
                        try {
                            byteArrayOutputStream = new ByteArrayOutputStream();
                            try {
                                byte[] bArr = new byte[SettingKeys.CREATE_FLAG_RENDER_STRATEGY_ONLY_VALID_ONCE];
                                while (true) {
                                    int i12 = D.read(bArr, 0, SettingKeys.CREATE_FLAG_RENDER_STRATEGY_ONLY_VALID_ONCE);
                                    if (i12 == -1) {
                                        break;
                                    }
                                    byteArrayOutputStream.write(bArr, 0, i12);
                                }
                                byteArray = byteArrayOutputStream.toByteArray();
                                try {
                                    D.close();
                                } catch (IOException e12) {
                                    aVar.a(e12);
                                    e12.printStackTrace();
                                }
                                try {
                                    byteArrayOutputStream.close();
                                } catch (IOException e13) {
                                    aVar.a(e13);
                                    e13.printStackTrace();
                                }
                            } catch (FileNotFoundException e14) {
                                e = e14;
                                r12 = D;
                                aVar.a(e);
                                e.printStackTrace();
                                if (r12 != 0) {
                                    try {
                                        r12.close();
                                    } catch (IOException e15) {
                                        aVar.a(e15);
                                        e15.printStackTrace();
                                    }
                                }
                                if (byteArrayOutputStream != null) {
                                    try {
                                        byteArrayOutputStream.close();
                                    } catch (IOException e16) {
                                        e = e16;
                                        aVar.a(e);
                                        e.printStackTrace();
                                    }
                                }
                                byteArray = null;
                            } catch (IOException e17) {
                                e = e17;
                                r6 = D;
                                aVar.a(e);
                                e.printStackTrace();
                                if (r6 != 0) {
                                    try {
                                        r6.close();
                                    } catch (IOException e18) {
                                        aVar.a(e18);
                                        e18.printStackTrace();
                                    }
                                }
                                if (byteArrayOutputStream != null) {
                                    try {
                                        byteArrayOutputStream.close();
                                    } catch (IOException e19) {
                                        e = e19;
                                        aVar.a(e);
                                        e.printStackTrace();
                                    }
                                }
                                byteArray = null;
                            }
                        } catch (FileNotFoundException e22) {
                            e = e22;
                            byteArrayOutputStream = null;
                            r12 = D;
                        } catch (IOException e23) {
                            e = e23;
                            byteArrayOutputStream = null;
                            r6 = D;
                        } catch (Throwable th2) {
                            th = th2;
                            r13 = 0;
                            r14 = D;
                            r1 = r13;
                            if (r14 != 0) {
                                try {
                                    r14.close();
                                } catch (IOException e24) {
                                    aVar.a(e24);
                                    e24.printStackTrace();
                                }
                            }
                            if (r1 != 0) {
                                throw th;
                            }
                            try {
                                r1.close();
                                throw th;
                            } catch (IOException e25) {
                                aVar.a(e25);
                                e25.printStackTrace();
                                throw th;
                            }
                        }
                    } catch (FileNotFoundException e26) {
                        e = e26;
                        r12 = 0;
                        byteArrayOutputStream = null;
                    } catch (IOException e27) {
                        e = e27;
                        r6 = 0;
                        byteArrayOutputStream = null;
                    } catch (Throwable th3) {
                        th = th3;
                        r1 = 0;
                        if (r14 != 0) {
                            r14.close();
                        }
                        if (r1 != 0) {
                            throw th;
                        }
                        r1.close();
                        throw th;
                    }
                }
            } catch (Throwable th4) {
                th = th4;
            }
        }
        if (byteArray == null) {
            return null;
        }
        if (m.e(null)) {
            return new String(byteArray);
        }
        try {
            return new String(byteArray, (String) null);
        } catch (UnsupportedEncodingException e28) {
            aVar.a(e28);
            e28.printStackTrace();
            return "";
        }
    }

    public static boolean b(String str, String str2, a aVar) throws Throwable {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1913912739")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1913912739", new Object[]{str, str2, aVar})).booleanValue();
        }
        File fileC = m.c(str);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1960210368")) {
            return ((Boolean) iSurgeon2.surgeon$dispatch("-1960210368", new Object[]{fileC, str2, Boolean.FALSE, aVar})).booleanValue();
        }
        if (fileC == null || str2 == null) {
            return false;
        }
        if (!m.b(fileC)) {
            fileC.toString();
            return false;
        }
        BufferedWriter bufferedWriter = null;
        try {
            try {
                BufferedWriter bufferedWriter2 = new BufferedWriter(new FileWriter(fileC, false));
                try {
                    bufferedWriter2.write(str2);
                    try {
                        bufferedWriter2.close();
                        return true;
                    } catch (IOException e12) {
                        aVar.a(e12);
                        e12.printStackTrace();
                        return true;
                    }
                } catch (IOException e13) {
                    e = e13;
                    bufferedWriter = bufferedWriter2;
                    aVar.a(e);
                    e.printStackTrace();
                    if (bufferedWriter != null) {
                        try {
                            bufferedWriter.close();
                        } catch (IOException e14) {
                            aVar.a(e14);
                            e14.printStackTrace();
                        }
                    }
                    return false;
                } catch (Throwable th2) {
                    th = th2;
                    bufferedWriter = bufferedWriter2;
                    if (bufferedWriter != null) {
                        try {
                            bufferedWriter.close();
                        } catch (IOException e15) {
                            aVar.a(e15);
                            e15.printStackTrace();
                        }
                    }
                    throw th;
                }
            } catch (IOException e16) {
                e = e16;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }
}
