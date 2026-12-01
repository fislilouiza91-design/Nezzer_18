package ii1;

import android.os.Looper;
import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    @GuardedBy("DynamiteLoaderV2ClassLoader.class")
    public static ClassLoader f55994a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    @GuardedBy("DynamiteLoaderV2ClassLoader.class")
    public static Thread f55995b;

    /* JADX WARN: Code duplicated, block: B:53:0x0093 A[Catch: all -> 0x008f, PHI: r1
      0x0093: PHI (r1v4 java.lang.Thread) = (r1v3 java.lang.Thread), (r1v14 java.lang.Thread) binds: [B:7:0x000a, B:47:0x008c] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #6 {, blocks: (B:4:0x0003, B:6:0x0007, B:8:0x000c, B:46:0x008a, B:61:0x00a2, B:12:0x001f, B:52:0x0092, B:53:0x0093, B:64:0x00a6, B:65:0x00a7, B:54:0x0094, B:60:0x00a1, B:59:0x009e, B:13:0x0020, B:15:0x002d, B:25:0x0046, B:26:0x004d, B:28:0x0058, B:34:0x006d, B:35:0x0074, B:43:0x0085, B:44:0x0088, B:18:0x003c), top: B:80:0x0003, inners: #2, #5 }] */
    /* JADX WARN: Code duplicated, block: B:74:0x0094 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Nullable
    public static synchronized ClassLoader a() {
        SecurityException e12;
        Thread thread;
        ThreadGroup threadGroup;
        if (f55994a == null) {
            Thread thread2 = f55995b;
            ClassLoader contextClassLoader = null;
            if (thread2 != null) {
                synchronized (thread2) {
                    try {
                        contextClassLoader = f55995b.getContextClassLoader();
                    } catch (SecurityException e13) {
                        e13.getMessage();
                    }
                }
                f55994a = contextClassLoader;
            } else {
                ThreadGroup threadGroup2 = Looper.getMainLooper().getThread().getThreadGroup();
                if (threadGroup2 == null) {
                    thread2 = null;
                } else {
                    synchronized (Void.class) {
                        try {
                            try {
                                int iActiveGroupCount = threadGroup2.activeGroupCount();
                                ThreadGroup[] threadGroupArr = new ThreadGroup[iActiveGroupCount];
                                threadGroup2.enumerate(threadGroupArr);
                                int i12 = 0;
                                int i13 = 0;
                                while (true) {
                                    if (i13 >= iActiveGroupCount) {
                                        threadGroup = null;
                                        break;
                                    }
                                    threadGroup = threadGroupArr[i13];
                                    if ("dynamiteLoader".equals(threadGroup.getName())) {
                                        break;
                                    }
                                    i13++;
                                }
                                if (threadGroup == null) {
                                    threadGroup = new ThreadGroup(threadGroup2, "dynamiteLoader");
                                }
                                int iActiveCount = threadGroup.activeCount();
                                Thread[] threadArr = new Thread[iActiveCount];
                                threadGroup.enumerate(threadArr);
                                while (true) {
                                    if (i12 >= iActiveCount) {
                                        thread = null;
                                        break;
                                    }
                                    thread = threadArr[i12];
                                    if ("GmsDynamite".equals(thread.getName())) {
                                        break;
                                    }
                                    i12++;
                                }
                                if (thread == null) {
                                    try {
                                        c cVar = new c(threadGroup, "GmsDynamite");
                                        try {
                                            cVar.setContextClassLoader(null);
                                            cVar.start();
                                            thread = cVar;
                                        } catch (SecurityException e14) {
                                            e12 = e14;
                                            thread = cVar;
                                            e12.getMessage();
                                        }
                                    } catch (SecurityException e15) {
                                        e12 = e15;
                                    }
                                }
                            } catch (SecurityException e16) {
                                e12 = e16;
                                thread = null;
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    thread2 = thread;
                }
                f55995b = thread2;
                if (thread2 != null) {
                    synchronized (thread2) {
                        contextClassLoader = f55995b.getContextClassLoader();
                    }
                }
                f55994a = contextClassLoader;
            }
        }
        return f55994a;
    }
}
