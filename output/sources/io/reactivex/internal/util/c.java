package io.reactivex.internal.util;

import android.taobao.windvane.extra.uc.m;
import io.reactivex.exceptions.ProtocolViolationException;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class c {
    public static void a(Class cls) {
        String name = cls.getName();
        bv1.a.b(new ProtocolViolationException(m.a("It is not allowed to subscribe with a(n) ", name, " multiple times. Please create a fresh instance of ", name, " and subscribe that to the target source instead.")));
    }

    public static void b(String str, String str2) throws Throwable {
        FileWriter fileWriter;
        BufferedWriter bufferedWriter = null;
        try {
            try {
                fileWriter = new FileWriter(new File(str));
                try {
                    BufferedWriter bufferedWriter2 = new BufferedWriter(fileWriter);
                    try {
                        bufferedWriter2.write(str2);
                        bufferedWriter2.flush();
                        try {
                            bufferedWriter2.close();
                        } catch (Exception e12) {
                            ph.e.h("", e12, new Object[0]);
                        }
                        try {
                            fileWriter.close();
                        } catch (Exception e13) {
                            ph.e.h("", e13, new Object[0]);
                        }
                    } catch (Exception e14) {
                        e = e14;
                        bufferedWriter = bufferedWriter2;
                        ph.e.h("", e, new Object[0]);
                        if (bufferedWriter != null) {
                            try {
                                bufferedWriter.close();
                            } catch (Exception e15) {
                                ph.e.h("", e15, new Object[0]);
                            }
                        }
                        if (fileWriter != null) {
                            try {
                                fileWriter.close();
                            } catch (Exception e16) {
                                ph.e.h("", e16, new Object[0]);
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        bufferedWriter = bufferedWriter2;
                        if (bufferedWriter != null) {
                            try {
                                bufferedWriter.close();
                            } catch (Exception e17) {
                                ph.e.h("", e17, new Object[0]);
                            }
                        }
                        if (fileWriter == null) {
                            throw th;
                        }
                        try {
                            fileWriter.close();
                            throw th;
                        } catch (Exception e18) {
                            ph.e.h("", e18, new Object[0]);
                            throw th;
                        }
                    }
                } catch (Exception e19) {
                    e = e19;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Exception e22) {
            e = e22;
            fileWriter = null;
        } catch (Throwable th4) {
            th = th4;
            fileWriter = null;
        }
    }
}
