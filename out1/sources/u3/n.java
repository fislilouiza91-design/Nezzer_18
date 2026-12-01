package u3;

import android.content.Context;
import anet.channel.statist.StrategyStatObject;
import anet.channel.util.ALog;
import com.alibaba.analytics.core.model.Log;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.google.android.play.core.splitinstall.internal.t;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.HashMap;
import java.util.HashSet;
import java.util.UUID;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class n implements com.google.android.play.core.splitinstall.internal.m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static File f16378a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f16379b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static int f16380c;

    /* JADX WARN: Code duplicated, block: B:69:0x0127 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static synchronized void c(Serializable serializable, File file, StrategyStatObject strategyStatObject) {
        FileOutputStream fileOutputStream;
        File file2;
        char c10;
        boolean zRenameTo;
        Context contextD;
        int i10 = 1;
        synchronized (n.class) {
            FileOutputStream fileOutputStream2 = null;
            if (serializable == null || file == null) {
                ALog.e("awcn.SerializeHelper", "persist fail. Invalid parameter", null, new Object[0]);
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            try {
                try {
                    String strReplace = UUID.randomUUID().toString().replace("-", CodeInputView.EMPTY_TEXT);
                    if (f16378a == null && (contextD = anet.channel.g.d()) != null) {
                        f16378a = contextD.getCacheDir();
                    }
                    file2 = new File(f16378a, strReplace);
                    try {
                        file2.createNewFile();
                        file2.setReadable(true);
                        fileOutputStream = new FileOutputStream(file2);
                        try {
                            try {
                                ObjectOutputStream objectOutputStream = new ObjectOutputStream(new BufferedOutputStream(fileOutputStream));
                                objectOutputStream.writeObject(serializable);
                                objectOutputStream.flush();
                                objectOutputStream.close();
                                try {
                                    fileOutputStream.close();
                                } catch (IOException unused) {
                                }
                                c10 = 1;
                            } catch (Exception e10) {
                                e = e10;
                                c10 = 1;
                                ALog.d("awcn.SerializeHelper", "persist fail. ", null, e, "file", file.getName());
                                if (strategyStatObject != null) {
                                    strategyStatObject.appendErrorTrace("SerializeHelper.persist()", e);
                                }
                                if (fileOutputStream != null) {
                                    try {
                                        fileOutputStream.close();
                                    } catch (IOException unused2) {
                                    }
                                }
                                i10 = 0;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            fileOutputStream2 = fileOutputStream;
                            if (fileOutputStream2 != null) {
                                try {
                                    fileOutputStream2.close();
                                } catch (IOException unused3) {
                                }
                            }
                            throw th;
                        }
                    } catch (Exception e11) {
                        e = e11;
                        fileOutputStream = null;
                    }
                } catch (Exception e12) {
                    e = e12;
                    fileOutputStream = null;
                    file2 = null;
                }
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                if (strategyStatObject != null) {
                    strategyStatObject.writeTempFilePath = String.valueOf(file2);
                    strategyStatObject.writeStrategyFilePath = String.valueOf(file);
                    strategyStatObject.isTempWriteSucceed = i10;
                    strategyStatObject.writeCostTime = jCurrentTimeMillis2;
                }
                if (i10 != 0) {
                    zRenameTo = file2.renameTo(file);
                    if (zRenameTo) {
                        File absoluteFile = file.getAbsoluteFile();
                        Long lValueOf = Long.valueOf(file.length());
                        Long lValueOf2 = Long.valueOf(jCurrentTimeMillis2);
                        Object[] objArr = new Object[6];
                        objArr[0] = "file";
                        objArr[c10] = absoluteFile;
                        objArr[2] = "size";
                        objArr[3] = lValueOf;
                        objArr[4] = "cost";
                        objArr[5] = lValueOf2;
                        ALog.f("awcn.SerializeHelper", "persist end.", null, objArr);
                    } else {
                        ALog.e("awcn.SerializeHelper", "rename failed. renameTo:" + file.getAbsoluteFile(), null, new Object[0]);
                    }
                    if (strategyStatObject != null) {
                        strategyStatObject.isRenameSucceed = zRenameTo ? 1 : 0;
                        strategyStatObject.isSucceed = zRenameTo ? 1 : 0;
                        y2.a.f17057a.commitStat(strategyStatObject);
                    }
                } else {
                    zRenameTo = false;
                }
                if (i10 == 0 || !zRenameTo) {
                    try {
                        file2.delete();
                    } catch (Exception unused4) {
                        ALog.e("awcn.SerializeHelper", "delete failed.", null, new Object[0]);
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                if (fileOutputStream2 != null) {
                    fileOutputStream2.close();
                }
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0019 A[Catch: all -> 0x002e, TRY_LEAVE, TryCatch #4 {all -> 0x002e, blocks: (B:10:0x0013, B:12:0x0019, B:18:0x0034, B:19:0x0036), top: B:56:0x0013 }] */
    /* JADX WARN: Code duplicated, block: B:17:0x0032 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:18:0x0034 A[Catch: all -> 0x002e, TRY_ENTER, TryCatch #4 {all -> 0x002e, blocks: (B:10:0x0013, B:12:0x0019, B:18:0x0034, B:19:0x0036), top: B:56:0x0013 }] */
    /* JADX WARN: Code duplicated, block: B:23:0x0057 A[Catch: all -> 0x005c, TryCatch #3 {all -> 0x005c, blocks: (B:21:0x004d, B:23:0x0057, B:26:0x005e), top: B:54:0x004d }] */
    public static synchronized Object d(File file, StrategyStatObject strategyStatObject) {
        FileInputStream fileInputStream;
        Object object;
        long jCurrentTimeMillis;
        if (strategyStatObject == null) {
            if (!file.exists()) {
                ALog.h("awcn.SerializeHelper", "file not exist.", null, "file", file.getName());
                return null;
            }
            if (strategyStatObject != null) {
                strategyStatObject.isFileExists = 1;
            }
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            fileInputStream = new FileInputStream(file);
            ObjectInputStream objectInputStream = new ObjectInputStream(new BufferedInputStream(fileInputStream));
            object = objectInputStream.readObject();
            objectInputStream.close();
            jCurrentTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis2;
            if (strategyStatObject != null) {
                strategyStatObject.isReadObjectSucceed = 1;
                strategyStatObject.readCostTime = jCurrentTimeMillis;
            }
            ALog.f("awcn.SerializeHelper", "restore end.", null, "file", file.getAbsoluteFile(), "size", Long.valueOf(file.length()), "cost", Long.valueOf(jCurrentTimeMillis));
            fileInputStream.close();
            return object;
        }
        strategyStatObject.readStrategyFilePath = String.valueOf(file);
        try {
            if (!file.exists()) {
                ALog.h("awcn.SerializeHelper", "file not exist.", null, "file", file.getName());
                return null;
            }
            if (strategyStatObject != null) {
                strategyStatObject.isFileExists = 1;
            }
            long jCurrentTimeMillis3 = System.currentTimeMillis();
            fileInputStream = new FileInputStream(file);
            try {
                ObjectInputStream objectInputStream2 = new ObjectInputStream(new BufferedInputStream(fileInputStream));
                object = objectInputStream2.readObject();
                try {
                    objectInputStream2.close();
                    jCurrentTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis3;
                    if (strategyStatObject != null) {
                        strategyStatObject.isReadObjectSucceed = 1;
                        strategyStatObject.readCostTime = jCurrentTimeMillis;
                    }
                    ALog.f("awcn.SerializeHelper", "restore end.", null, "file", file.getAbsoluteFile(), "size", Long.valueOf(file.length()), "cost", Long.valueOf(jCurrentTimeMillis));
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        ALog.g("awcn.SerializeHelper", "restore file fail.", null, th, new Object[0]);
                        if (strategyStatObject != null) {
                            strategyStatObject.appendErrorTrace("SerializeHelper.restore()", th);
                        }
                        if (fileInputStream != null) {
                        }
                        return object;
                    } catch (Throwable th3) {
                        if (fileInputStream != null) {
                            try {
                                fileInputStream.close();
                            } catch (IOException unused) {
                            }
                        }
                        throw th3;
                    }
                }
            } catch (Throwable th4) {
                th = th4;
                object = null;
            }
            try {
                fileInputStream.close();
            } catch (IOException unused2) {
            }
            return object;
        } catch (Throwable th5) {
            th = th5;
            fileInputStream = null;
            object = null;
        }
        throw th;
    }

    public static void e(long j10) {
        if (com.alibaba.analytics.core.config.p.c().e(19999, "IPV6_DETECT")) {
            HashMap map = new HashMap();
            map.put("type", CodeInputView.EMPTY_TEXT + f16380c);
            map.put(Log.FIELD_NAME_TIME, CodeInputView.EMPTY_TEXT + j10);
            nh.b.f14890f.b(new Log("UT_ANALYTICS", "19999", "IPV6_DETECT", CodeInputView.EMPTY_TEXT, CodeInputView.EMPTY_TEXT, map));
        }
    }

    public boolean a(ClassLoader classLoader, File file, File file2, boolean z10) {
        return t.d(classLoader, file, file2, z10, new com.google.android.play.core.splitinstall.internal.p(), "zip", new com.google.android.play.core.splitinstall.internal.q());
    }

    public void b(ClassLoader classLoader, HashSet hashSet) {
        t.c(classLoader, hashSet);
    }
}
