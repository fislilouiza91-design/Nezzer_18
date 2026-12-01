package androidx.p002lifecycle;

import android.app.Application;
import com.alibaba.aliexpress.android.search.activate.nav.view.bar.ActivateSearchBarLayout;
import com.alibaba.aliexpresshd.home.splash.a0;
import com.aliexpress.android.aehome.modules.floorList.FloorListModule;
import com.aliexpress.module.launcher.biz.task.InitEmojiCompat;
import com.facebook.LoggingBehavior;
import com.facebook.internal.d0;
import com.facebook.internal.r;
import i40.a;
import java.io.File;
import java.io.FilenameFilter;
import java.util.PriorityQueue;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.i;
import kotlin.l;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final /* synthetic */ class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2897a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2898b;

    public /* synthetic */ e(Object obj, int i10) {
        this.f2897a = i10;
        this.f2898b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long j10;
        int i10 = 1;
        int i11 = 0;
        Object obj = this.f2898b;
        switch (this.f2897a) {
            case 0:
                f fVar = (f) obj;
                i.f(fVar, "this$0");
                boolean zE = fVar.f2901b.e();
                if (fVar.f2902c.compareAndSet(false, true) && zE) {
                    fVar.f2900a.execute(fVar.f2904e);
                    return;
                }
                return;
            case 1:
                a0.t((a0) obj);
                return;
            case 2:
                FloorListModule.q((FloorListModule) obj);
                return;
            case 3:
                InitEmojiCompat.a((Application) obj);
                return;
            case 4:
                r rVar = (r) obj;
                i.f(rVar, "this$0");
                Condition condition = rVar.e;
                ReentrantLock reentrantLock = rVar.d;
                reentrantLock.lock();
                try {
                    rVar.c = false;
                    l lVar = l.a;
                    reentrantLock.unlock();
                    try {
                        d0.a aVar = d0.d;
                        d0.a.a(LoggingBehavior.CACHE, "r", "trim started");
                        PriorityQueue priorityQueue = new PriorityQueue();
                        File[] fileArrListFiles = rVar.b.listFiles((FilenameFilter) r.a.a);
                        long length = 0;
                        if (fileArrListFiles != null) {
                            int length2 = fileArrListFiles.length;
                            j10 = 0;
                            while (i11 < length2) {
                                File file = fileArrListFiles[i11];
                                int i12 = i11 + i10;
                                i.e(file, "file");
                                r.e eVar = new r.e(file);
                                priorityQueue.add(eVar);
                                d0.a aVar2 = d0.d;
                                d0.a.a(LoggingBehavior.CACHE, "r", "  trim considering time=" + Long.valueOf(eVar.b) + " name=" + ((Object) file.getName()));
                                length += file.length();
                                j10++;
                                i11 = i12;
                                i10 = 1;
                            }
                        } else {
                            j10 = 0;
                        }
                        while (true) {
                            if (length <= 1048576 && j10 <= 1024) {
                                reentrantLock.lock();
                                try {
                                    condition.signalAll();
                                    l lVar2 = l.a;
                                    return;
                                } finally {
                                    reentrantLock.unlock();
                                }
                            }
                            File file2 = ((r.e) priorityQueue.remove()).a;
                            d0.a aVar3 = d0.d;
                            d0.a.a(LoggingBehavior.CACHE, "r", i.l(file2.getName(), "  trim removing "));
                            length -= file2.length();
                            j10--;
                            file2.delete();
                        }
                    } catch (Throwable th2) {
                        reentrantLock.lock();
                        try {
                            condition.signalAll();
                            l lVar3 = l.a;
                            throw th2;
                        } finally {
                            reentrantLock.unlock();
                        }
                    }
                } catch (Throwable th3) {
                    reentrantLock.unlock();
                    throw th3;
                }
                break;
            case 5:
                ActivateSearchBarLayout.a((ActivateSearchBarLayout) obj);
                return;
            default:
                ((a) obj).e();
                return;
        }
    }
}
