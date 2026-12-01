package cz1;

import android.taobao.windvane.extra.uc.v;
import android.util.Log;
import com.taobao.tao.log.TLogConstant;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.logging.Handler;
import java.util.logging.Level;
import java.util.logging.LogRecord;
import java.util.logging.Logger;
import kotlin.text.w;
import kotlin.text.x;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public final class e extends Handler {
    public static final e a = new e();

    @Override // java.util.logging.Handler
    public final void publish(@NotNull LogRecord record) {
        int i;
        int iMin;
        kotlin.jvm.internal.i.f(record, "record");
        CopyOnWriteArraySet<Logger> copyOnWriteArraySet = d.a;
        String loggerName = record.getLoggerName();
        kotlin.jvm.internal.i.e(loggerName, "record.loggerName");
        int iIntValue = record.getLevel().intValue();
        Level level = Level.INFO;
        if (iIntValue > level.intValue()) {
            i = 5;
        } else {
            i = record.getLevel().intValue() == level.intValue() ? 4 : 3;
        }
        String message = record.getMessage();
        kotlin.jvm.internal.i.e(message, "record.message");
        Throwable thrown = record.getThrown();
        String strC0 = d.b.get(loggerName);
        if (strC0 == null) {
            strC0 = x.c0(23, loggerName);
        }
        if (Log.isLoggable(strC0, i)) {
            if (thrown != null) {
                StringBuilder sbB = v.b(message, "\n");
                sbB.append(Log.getStackTraceString(thrown));
                message = sbB.toString();
            }
            int length = message.length();
            int i2 = 0;
            while (i2 < length) {
                int iB = w.B(message, '\n', i2, 4);
                if (iB == -1) {
                    iB = length;
                }
                while (true) {
                    iMin = Math.min(iB, i2 + TLogConstant.DEFAULT_STATISTICS_RATE);
                    kotlin.jvm.internal.i.e(message.substring(i2, iMin), "(this as java.lang.Strin…ing(startIndex, endIndex)");
                    if (iMin >= iB) {
                        break;
                    } else {
                        i2 = iMin;
                    }
                }
                i2 = iMin + 1;
            }
        }
    }

    @Override // java.util.logging.Handler
    public final void close() {
    }

    @Override // java.util.logging.Handler
    public final void flush() {
    }
}
