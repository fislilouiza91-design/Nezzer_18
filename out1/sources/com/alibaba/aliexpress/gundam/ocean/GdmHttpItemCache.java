package com.alibaba.aliexpress.gundam.ocean;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.utils.x;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class GdmHttpItemCache {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Cache<b> f7779a = new Cache<>();

    public static void a(int i10, long j10, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1752383521")) {
            iSurgeon.surgeon$dispatch("-1752383521", new Object[]{str, Long.valueOf(j10), Integer.valueOf(i10)});
            return;
        }
        b bVar = new b();
        bVar.f7782a = str;
        bVar.f7783b = String.valueOf(j10);
        bVar.f7784c = String.valueOf(i10);
        f7779a.add(bVar);
    }

    public static void b(String str, long j10, int i10, long j11) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1510716101")) {
            iSurgeon.surgeon$dispatch("1510716101", new Object[]{str, Long.valueOf(j10), Integer.valueOf(i10), Long.valueOf(j11)});
            return;
        }
        b bVar = new b();
        bVar.f7782a = str;
        bVar.f7783b = String.valueOf(j10);
        bVar.f7784c = String.valueOf(i10);
        bVar.f7785d = String.valueOf(j11);
        f7779a.add(bVar);
    }

    public static String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1548979194")) {
            return (String) iSurgeon.surgeon$dispatch("1548979194", new Object[0]);
        }
        List<b> listPollBatch = f7779a.pollBatch();
        if (listPollBatch == null || listPollBatch.size() <= 0) {
            return null;
        }
        return d(listPollBatch);
    }

    public static String d(List<b> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-792162634")) {
            return (String) iSurgeon.surgeon$dispatch("-792162634", new Object[]{list});
        }
        Object[] array = list.toArray();
        Pattern pattern = x.a;
        StringBuffer stringBuffer = new StringBuffer();
        for (int i10 = 0; i10 < array.length; i10++) {
            if (i10 > 0) {
                stringBuffer.append(",");
            }
            stringBuffer.append(array[i10]);
        }
        return stringBuffer.toString();
    }

    public static String e(ec.g.a aVar, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1751732243")) {
            return (String) iSurgeon.surgeon$dispatch("1751732243", new Object[]{aVar, str});
        }
        aVar.a("rid", str);
        List<b> listPollBatch = f7779a.pollBatch();
        if (listPollBatch != null && listPollBatch.size() > 0) {
            aVar.a("rts", d(listPollBatch));
        }
        return str;
    }

    public static class Cache<T> extends ConcurrentLinkedQueue<T> {
        private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
        private static final int BATCH_SIZE = 1;
        private static final int DEFAULT_CAPACITY = 50;
        private static final int MAX_CAPACITY = 500;
        int capacity;

        public Cache(int i10) {
            this.capacity = i10;
        }

        @Override // java.util.concurrent.ConcurrentLinkedQueue, java.util.AbstractQueue, java.util.AbstractCollection, java.util.Collection, java.util.Queue
        public boolean add(T t7) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "501986027")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("501986027", new Object[]{this, t7})).booleanValue();
            }
            if (size() >= MAX_CAPACITY) {
                clear();
            }
            if (size() >= this.capacity) {
                poll();
            }
            return super.add(t7);
        }

        public List<T> pollBatch() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1658805238")) {
                return (List) iSurgeon.surgeon$dispatch("1658805238", new Object[]{this});
            }
            if (size() < 1) {
                return null;
            }
            synchronized (this) {
                try {
                    if (size() < 1) {
                        return null;
                    }
                    ArrayList arrayList = new ArrayList();
                    T tPoll = poll();
                    if (tPoll != null) {
                        arrayList.add(tPoll);
                    }
                    return arrayList;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        public Cache() {
            this.capacity = 50;
        }
    }
}
