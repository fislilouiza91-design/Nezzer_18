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
    public static final Cache<b> f9884a = new Cache<>();

    public static void a(int i12, long j12, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1752383521")) {
            iSurgeon.surgeon$dispatch("-1752383521", new Object[]{str, Long.valueOf(j12), Integer.valueOf(i12)});
            return;
        }
        b bVar = new b();
        bVar.f9887a = str;
        bVar.f9888b = String.valueOf(j12);
        bVar.f9889c = String.valueOf(i12);
        f9884a.add(bVar);
    }

    public static void b(String str, long j12, int i12, long j13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1510716101")) {
            iSurgeon.surgeon$dispatch("1510716101", new Object[]{str, Long.valueOf(j12), Integer.valueOf(i12), Long.valueOf(j13)});
            return;
        }
        b bVar = new b();
        bVar.f9887a = str;
        bVar.f9888b = String.valueOf(j12);
        bVar.f9889c = String.valueOf(i12);
        bVar.f9890d = String.valueOf(j13);
        f9884a.add(bVar);
    }

    public static String c() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1548979194")) {
            return (String) iSurgeon.surgeon$dispatch("1548979194", new Object[0]);
        }
        List<b> listPollBatch = f9884a.pollBatch();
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
        Pattern pattern = x.f39323a;
        StringBuffer stringBuffer = new StringBuffer();
        for (int i12 = 0; i12 < array.length; i12++) {
            if (i12 > 0) {
                stringBuffer.append(",");
            }
            stringBuffer.append(array[i12]);
        }
        return stringBuffer.toString();
    }

    public static String e(ec.g.a aVar, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1751732243")) {
            return (String) iSurgeon.surgeon$dispatch("1751732243", new Object[]{aVar, str});
        }
        aVar.a("rid", str);
        List<b> listPollBatch = f9884a.pollBatch();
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

        public Cache(int i12) {
            this.capacity = i12;
        }

        @Override // java.util.concurrent.ConcurrentLinkedQueue, java.util.AbstractQueue, java.util.AbstractCollection, java.util.Collection, java.util.Queue
        public boolean add(T t7) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "501986027")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("501986027", new Object[]{this, t7})).booleanValue();
            }
            if (size() >= 500) {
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
