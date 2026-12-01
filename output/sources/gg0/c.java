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
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static String a(File file) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "216331411") ? (String) iSurgeon.surgeon$dispatch("216331411", new Object[]{file}) : c(file);
    }

    public static String b(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-130560096") ? (String) iSurgeon.surgeon$dispatch("-130560096", new Object[]{str}) : c(m.c(str));
    }

    /* JADX WARN: Code duplicated, block: B:64:0x00bf A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:65:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:67:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:79:0x00cc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.io.ByteArrayOutputStream] */
    /* JADX WARN: Type inference failed for: r1v3 */
    public static String c(File file) throws Throwable {
        ?? r1;
        ByteArrayOutputStream byteArrayOutputStream;
        byte[] byteArray;
        ?? r6 = 1;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1588355401")) {
            return (String) iSurgeon.surgeon$dispatch("1588355401", new Object[]{file, null});
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-378585243")) {
            byteArray = (byte[]) iSurgeon2.surgeon$dispatch("-378585243", new Object[]{file});
        } else {
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "2130024033")) {
                byteArray = (byte[]) iSurgeon3.surgeon$dispatch("2130024033", new Object[]{file, null});
            } else {
                boolean zD = m.d(file);
                if (zD) {
                    try {
                        try {
                            BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file), SettingKeys.CREATE_FLAG_RENDER_STRATEGY_ONLY_VALID_ONCE);
                            try {
                                byteArrayOutputStream = new ByteArrayOutputStream();
                                try {
                                    byte[] bArr = new byte[SettingKeys.CREATE_FLAG_RENDER_STRATEGY_ONLY_VALID_ONCE];
                                    while (true) {
                                        int i12 = bufferedInputStream.read(bArr, 0, SettingKeys.CREATE_FLAG_RENDER_STRATEGY_ONLY_VALID_ONCE);
                                        if (i12 == -1) {
                                            break;
                                        }
                                        byteArrayOutputStream.write(bArr, 0, i12);
                                        e.printStackTrace();
                                        byteArray = null;
                                    }
                                    byteArray = byteArrayOutputStream.toByteArray();
                                    try {
                                        bufferedInputStream.close();
                                    } catch (IOException e12) {
                                        e12.printStackTrace();
                                    }
                                    try {
                                        byteArrayOutputStream.close();
                                    } catch (IOException e13) {
                                        e13.printStackTrace();
                                    }
                                } catch (IOException e14) {
                                    e = e14;
                                    e.printStackTrace();
                                    try {
                                        bufferedInputStream.close();
                                    } catch (IOException e15) {
                                        e15.printStackTrace();
                                    }
                                    if (byteArrayOutputStream != null) {
                                        try {
                                            byteArrayOutputStream.close();
                                        } catch (IOException e16) {
                                            e16.printStackTrace();
                                        }
                                    }
                                    byteArray = null;
                                    if (byteArray == null) {
                                        return null;
                                    }
                                    if (!m.e(null)) {
                                        try {
                                        } catch (UnsupportedEncodingException e17) {
                                            e17.printStackTrace();
                                            return "";
                                        }
                                    }
                                }
                            } catch (IOException e18) {
                                e = e18;
                                byteArrayOutputStream = null;
                            } catch (Throwable th2) {
                                th = th2;
                                r6 = 0;
                                r1 = bufferedInputStream;
                                try {
                                    r1.close();
                                } catch (IOException e19) {
                                    e19.printStackTrace();
                                }
                                if (r6 == 0) {
                                    throw th;
                                }
                                try {
                                    r6.close();
                                    throw th;
                                } catch (IOException e22) {
                                    e22.printStackTrace();
                                    throw th;
                                }
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            r1 = zD;
                        }
                    } catch (FileNotFoundException e23) {
                        e23.printStackTrace();
                    }
                } else {
                    byteArray = null;
                }
            }
        }
        if (byteArray == null) {
            return null;
        }
        return !m.e(null) ? new String(byteArray) : new String(byteArray, (String) null);
    }

    public static boolean d(File file, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "334603990") ? ((Boolean) iSurgeon.surgeon$dispatch("334603990", new Object[]{file, str})).booleanValue() : f(file, str);
    }

    public static boolean e(String str, String str2) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-141334551") ? ((Boolean) iSurgeon.surgeon$dispatch("-141334551", new Object[]{str, str2})).booleanValue() : f(m.c(str), str2);
    }

    public static boolean f(File file, String str) throws Throwable {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1782834758")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1782834758", new Object[]{file, str, Boolean.FALSE})).booleanValue();
        }
        if (file != null && str != null) {
            if (!m.b(file)) {
                file.toString();
                return false;
            }
            BufferedWriter bufferedWriter = null;
            try {
                try {
                    BufferedWriter bufferedWriter2 = new BufferedWriter(new FileWriter(file, false));
                    try {
                        bufferedWriter2.write(str);
                        try {
                            bufferedWriter2.close();
                            return true;
                        } catch (IOException e12) {
                            e12.printStackTrace();
                            return true;
                        }
                    } catch (IOException e13) {
                        e = e13;
                        bufferedWriter = bufferedWriter2;
                        e.printStackTrace();
                        if (bufferedWriter != null) {
                            try {
                                bufferedWriter.close();
                            } catch (IOException e14) {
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
        return false;
    }
}
