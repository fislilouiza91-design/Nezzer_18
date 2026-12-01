package io.reactivex.internal.util;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import uu1.q;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class d {
    public static byte[] a(byte[] bArr) throws Throwable {
        ByteArrayOutputStream byteArrayOutputStream;
        GZIPOutputStream gZIPOutputStream;
        if (bArr == null || bArr.length == 0) {
            return bArr;
        }
        byte[] byteArray = null;
        byteArray = null;
        byteArray = null;
        gZIPOutputStream = null;
        GZIPOutputStream gZIPOutputStream2 = null;
        try {
            try {
                try {
                    byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream, bArr.length);
                        try {
                            gZIPOutputStream.write(bArr);
                            gZIPOutputStream.finish();
                            byteArray = byteArrayOutputStream.toByteArray();
                            try {
                                gZIPOutputStream.close();
                            } catch (IOException e12) {
                                e12.printStackTrace();
                            }
                            byteArrayOutputStream.close();
                        } catch (Exception e13) {
                            e = e13;
                            e.printStackTrace();
                            if (gZIPOutputStream != null) {
                                try {
                                    gZIPOutputStream.close();
                                } catch (IOException e14) {
                                    e14.printStackTrace();
                                }
                            }
                            if (byteArrayOutputStream != null) {
                                byteArrayOutputStream.close();
                            }
                            return byteArray;
                        }
                    } catch (Exception e15) {
                        e = e15;
                        gZIPOutputStream = null;
                    } catch (Throwable th2) {
                        th = th2;
                        if (gZIPOutputStream2 != null) {
                            try {
                                gZIPOutputStream2.close();
                            } catch (IOException e16) {
                                e16.printStackTrace();
                            }
                        }
                        if (byteArrayOutputStream == null) {
                            throw th;
                        }
                        try {
                            byteArrayOutputStream.close();
                            throw th;
                        } catch (IOException e17) {
                            e17.printStackTrace();
                            throw th;
                        }
                    }
                } catch (IOException e18) {
                    e18.printStackTrace();
                }
            } catch (Exception e19) {
                e = e19;
                byteArrayOutputStream = null;
                gZIPOutputStream = null;
            } catch (Throwable th3) {
                th = th3;
                byteArrayOutputStream = null;
            }
            return byteArray;
        } catch (Throwable th4) {
            th = th4;
            gZIPOutputStream2 = gZIPOutputStream;
        }
    }

    public static void b(oz1.c cVar, AtomicInteger atomicInteger, AtomicThrowable atomicThrowable) {
        if (atomicInteger.getAndIncrement() == 0) {
            Throwable thTerminate = atomicThrowable.terminate();
            if (thTerminate != null) {
                cVar.onError(thTerminate);
            } else {
                cVar.onComplete();
            }
        }
    }

    public static void c(q qVar, AtomicInteger atomicInteger, AtomicThrowable atomicThrowable) {
        if (atomicInteger.getAndIncrement() == 0) {
            Throwable thTerminate = atomicThrowable.terminate();
            if (thTerminate != null) {
                qVar.onError(thTerminate);
            } else {
                qVar.onComplete();
            }
        }
    }

    public static void d(oz1.c cVar, Throwable th2, AtomicInteger atomicInteger, AtomicThrowable atomicThrowable) {
        if (!atomicThrowable.addThrowable(th2)) {
            bv1.a.b(th2);
        } else if (atomicInteger.getAndIncrement() == 0) {
            cVar.onError(atomicThrowable.terminate());
        }
    }

    public static void e(q qVar, Throwable th2, AtomicInteger atomicInteger, AtomicThrowable atomicThrowable) {
        if (!atomicThrowable.addThrowable(th2)) {
            bv1.a.b(th2);
        } else if (atomicInteger.getAndIncrement() == 0) {
            qVar.onError(atomicThrowable.terminate());
        }
    }

    public static void f(oz1.c cVar, Object obj, AtomicInteger atomicInteger, AtomicThrowable atomicThrowable) {
        if (atomicInteger.get() == 0 && atomicInteger.compareAndSet(0, 1)) {
            cVar.onNext(obj);
            if (atomicInteger.decrementAndGet() != 0) {
                Throwable thTerminate = atomicThrowable.terminate();
                if (thTerminate != null) {
                    cVar.onError(thTerminate);
                } else {
                    cVar.onComplete();
                }
            }
        }
    }

    public static void g(q qVar, Object obj, AtomicInteger atomicInteger, AtomicThrowable atomicThrowable) {
        if (atomicInteger.get() == 0 && atomicInteger.compareAndSet(0, 1)) {
            qVar.onNext(obj);
            if (atomicInteger.decrementAndGet() != 0) {
                Throwable thTerminate = atomicThrowable.terminate();
                if (thTerminate != null) {
                    qVar.onError(thTerminate);
                } else {
                    qVar.onComplete();
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:63:0x0050 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:67:0x005e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:69:0x0057 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:80:? A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    public static byte[] h(byte[] bArr) throws Throwable {
        ByteArrayInputStream byteArrayInputStream;
        ByteArrayOutputStream byteArrayOutputStream;
        GZIPInputStream gZIPInputStream;
        Throwable th2;
        GZIPInputStream gZIPInputStream2;
        byte[] byteArray = null;
        try {
            byteArrayInputStream = new ByteArrayInputStream(bArr);
            try {
                GZIPInputStream gZIPInputStream3 = new GZIPInputStream(byteArrayInputStream);
                try {
                    byte[] bArr2 = new byte[1024];
                    byteArrayOutputStream = new ByteArrayOutputStream();
                    while (true) {
                        try {
                            int i12 = gZIPInputStream3.read(bArr2, 0, 1024);
                            if (i12 == -1) {
                                break;
                            }
                            byteArrayOutputStream.write(bArr2, 0, i12);
                        } catch (Exception unused) {
                            gZIPInputStream = gZIPInputStream3;
                            if (byteArrayOutputStream != null) {
                                try {
                                    byteArrayOutputStream.close();
                                } catch (Exception unused2) {
                                }
                            }
                            if (gZIPInputStream != null) {
                                try {
                                    gZIPInputStream.close();
                                } catch (IOException unused3) {
                                }
                            }
                            if (byteArrayInputStream != null) {
                            }
                            return byteArray;
                        } catch (Throwable th3) {
                            th2 = th3;
                            gZIPInputStream2 = gZIPInputStream3;
                            if (byteArrayOutputStream != null) {
                                try {
                                    byteArrayOutputStream.close();
                                } catch (Exception unused4) {
                                }
                            }
                            if (gZIPInputStream2 != 0) {
                                try {
                                    gZIPInputStream2.close();
                                } catch (IOException unused5) {
                                }
                            }
                            if (byteArrayInputStream != null) {
                                throw th2;
                            }
                            try {
                                byteArrayInputStream.close();
                                throw th2;
                            } catch (IOException unused6) {
                                throw th2;
                            }
                        }
                    }
                    byteArrayOutputStream.flush();
                    byteArray = byteArrayOutputStream.toByteArray();
                    try {
                        byteArrayOutputStream.close();
                    } catch (Exception unused7) {
                    }
                    try {
                        gZIPInputStream3.close();
                    } catch (IOException unused8) {
                    }
                } catch (Exception unused9) {
                    byteArrayOutputStream = null;
                    gZIPInputStream = gZIPInputStream3;
                } catch (Throwable th4) {
                    byteArrayOutputStream = null;
                    th2 = th4;
                    gZIPInputStream2 = gZIPInputStream3;
                }
            } catch (Exception unused10) {
                gZIPInputStream = null;
                byteArrayOutputStream = null;
            } catch (Throwable th5) {
                th = th5;
                byteArrayOutputStream = null;
                th2 = th;
                gZIPInputStream2 = byteArrayOutputStream;
                if (byteArrayOutputStream != null) {
                    byteArrayOutputStream.close();
                }
                if (gZIPInputStream2 != 0) {
                    gZIPInputStream2.close();
                }
                if (byteArrayInputStream != null) {
                    throw th2;
                }
                byteArrayInputStream.close();
                throw th2;
            }
        } catch (Exception unused11) {
            gZIPInputStream = null;
            byteArrayInputStream = null;
            byteArrayOutputStream = null;
        } catch (Throwable th6) {
            th = th6;
            byteArrayInputStream = null;
            byteArrayOutputStream = null;
        }
        try {
            byteArrayInputStream.close();
        } catch (IOException unused12) {
        }
        return byteArray;
    }
}
