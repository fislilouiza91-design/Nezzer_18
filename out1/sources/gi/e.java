package gi;

import com.alibaba.analytics.core.selfmonitor.exception.ExceptionEventBuilder;
import com.alibaba.appmonitor.event.DurationEvent;
import com.alibaba.appmonitor.event.EventType;
import com.alibaba.mtl.appmonitor.Transaction;
import com.alibaba.mtl.appmonitor.model.DimensionValueSet;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class e {
    public static void a(Transaction transaction) {
        DurationEvent durationEvent;
        if (transaction == null || transaction.dimensionValues == null) {
            return;
        }
        com.alibaba.appmonitor.event.a aVarJ = com.alibaba.appmonitor.event.a.j();
        String str = transaction.transactionId;
        Integer num = transaction.eventId;
        String str2 = transaction.module;
        String str3 = transaction.monitorPoint;
        DimensionValueSet dimensionValueSetAddValues = DimensionValueSet.create().addValues(transaction.dimensionValues);
        aVarJ.getClass();
        synchronized (DurationEvent.class) {
            try {
                durationEvent = (DurationEvent) aVarJ.f9304a.get(str);
                if (durationEvent == null) {
                    durationEvent = (DurationEvent) ii.a.f14043b.c(DurationEvent.class, num, str2, str3);
                    aVarJ.f9304a.put(str, durationEvent);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        durationEvent.commitDimensionValue(dimensionValueSetAddValues);
    }

    public static void b(Transaction transaction, String str) {
        try {
            if (a.f13613c && transaction != null) {
                ph.e.f("TransactionDelegate", "statEvent begin. module: ", transaction.module, " monitorPoint: ", transaction.monitorPoint, " measureName: ", str);
                EventType eventType = EventType.STAT;
                if (eventType.isOpen()) {
                    if (a.c() || com.alibaba.appmonitor.sample.a.d().f(eventType, transaction.module, transaction.monitorPoint, null)) {
                        com.alibaba.appmonitor.event.a.j().c(transaction.transactionId, transaction.eventId, transaction.module, transaction.monitorPoint, str);
                        a(transaction);
                    }
                }
            }
        } catch (Throwable th2) {
            ExceptionEventBuilder.a(ExceptionEventBuilder.ExceptionType.AP, th2);
        }
    }

    public static void c(Transaction transaction, String str) {
        try {
            if (a.f13613c && transaction != null) {
                ph.e.f("TransactionDelegate", "statEvent end. module: ", transaction.module, " monitorPoint: ", transaction.monitorPoint, " measureName: ", str);
                EventType eventType = EventType.STAT;
                if (eventType.isOpen()) {
                    if (a.c() || com.alibaba.appmonitor.sample.a.d().f(eventType, transaction.module, transaction.monitorPoint, null)) {
                        a(transaction);
                        com.alibaba.appmonitor.event.a.j().g(transaction.transactionId, str, false);
                    }
                }
            }
        } catch (Throwable th2) {
            ExceptionEventBuilder.a(ExceptionEventBuilder.ExceptionType.AP, th2);
        }
    }
}
