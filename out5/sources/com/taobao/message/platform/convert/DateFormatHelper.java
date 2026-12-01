package com.taobao.message.platform.convert;

import android.app.Application;
import android.taobao.windvane.extra.uc.v;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.kit.util.Env;
import com.taobao.message.kit.util.TimeStamp;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class DateFormatHelper {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long ONE_DAY = 86400000;
    public static final long ONE_HOUR = 3600000;
    public static final long ONE_MINUS = 60000;
    public static final long ONE_WEEK = 604800000;
    public static final long ONE_YEAR = 31536000000L;
    public static final String YESTERDAY = "Yesterday";
    final Map<String, SimpleDateFormat> mDateFormatMap = new HashMap();
    private DateFormatConvertor mConvertor = new DefaultConvertor();
    private final DateFormatConvertor mConversationConvertor = new DefaultConversationConvertor();

    public interface DateFormatConvertor {
        String convert(long j);
    }

    public class DefaultConversationConvertor implements DateFormatConvertor {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public DefaultConversationConvertor() {
        }

        @Override // com.taobao.message.platform.convert.DateFormatHelper.DateFormatConvertor
        public String convert(long j) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "669318102")) {
                return (String) iSurgeon.surgeon$dispatch("669318102", new Object[]{this, Long.valueOf(j)});
            }
            if (j == 0) {
                return null;
            }
            SimpleDateFormat dateFormat1 = DateFormatHelper.this.getDateFormat1();
            SimpleDateFormat dateFormat3 = DateFormatHelper.this.getDateFormat3();
            SimpleDateFormat dateFormat4 = DateFormatHelper.this.getDateFormat4();
            SimpleDateFormat dateFormat5 = DateFormatHelper.this.getDateFormat5();
            long currentTimeStamp = TimeStamp.getCurrentTimeStamp() + 1000;
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(j);
            long j2 = currentTimeStamp - j;
            if (j2 < 0) {
                return j2 > -60000 ? dateFormat3.format(calendar.getTime()) : dateFormat1.format(calendar.getTime());
            }
            long offset = currentTimeStamp - ((((long) TimeZone.getDefault().getOffset(currentTimeStamp)) + currentTimeStamp) % 86400000);
            if (j - offset >= 0) {
                return dateFormat3.format(calendar.getTime());
            }
            if (offset - j < 86400000) {
                Application application = Env.getApplication();
                return application != null ? application.getResources().getString(2131889111) : DateFormatHelper.YESTERDAY;
            }
            calendar.setTimeInMillis(currentTimeStamp);
            int i = calendar.get(1);
            calendar.clear();
            calendar.set(1, i);
            long timeInMillis = calendar.getTimeInMillis();
            calendar.setTimeInMillis(j);
            return j - timeInMillis >= 0 ? dateFormat5.format(calendar.getTime()) : dateFormat4.format(calendar.getTime());
        }
    }

    public class DefaultConvertor implements DateFormatConvertor {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public DefaultConvertor() {
        }

        @Override // com.taobao.message.platform.convert.DateFormatHelper.DateFormatConvertor
        public String convert(long j) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1267581991")) {
                return (String) iSurgeon.surgeon$dispatch("-1267581991", new Object[]{this, Long.valueOf(j)});
            }
            if (j == 0) {
                return null;
            }
            SimpleDateFormat dateFormat1 = DateFormatHelper.this.getDateFormat1();
            SimpleDateFormat dateFormat2 = DateFormatHelper.this.getDateFormat2();
            SimpleDateFormat dateFormat3 = DateFormatHelper.this.getDateFormat3();
            long currentTimeStamp = TimeStamp.getCurrentTimeStamp() + 1000;
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(j);
            if (currentTimeStamp - j < 0) {
                return dateFormat1.format(calendar.getTime());
            }
            long offset = currentTimeStamp - ((((long) TimeZone.getDefault().getOffset(currentTimeStamp)) + currentTimeStamp) % 86400000);
            if (j - offset >= 0) {
                return dateFormat3.format(calendar.getTime());
            }
            if (offset - j < 86400000) {
                return "Yesterday " + dateFormat3.format(calendar.getTime());
            }
            calendar.setTimeInMillis(currentTimeStamp);
            int i = calendar.get(1);
            calendar.clear();
            calendar.set(1, i);
            long timeInMillis = calendar.getTimeInMillis();
            calendar.setTimeInMillis(j);
            return j - timeInMillis >= 0 ? dateFormat2.format(calendar.getTime()) : dateFormat1.format(calendar.getTime());
        }
    }

    public static class SingletonHolder {
        private static DateFormatHelper instance = new DateFormatHelper();

        private SingletonHolder() {
        }
    }

    public static DateFormatHelper getInstance() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-494022165") ? (DateFormatHelper) iSurgeon.surgeon$dispatch("-494022165", new Object[0]) : SingletonHolder.instance;
    }

    public DateFormatConvertor getConversationConvertor() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-990464880") ? (DateFormatConvertor) iSurgeon.surgeon$dispatch("-990464880", new Object[]{this}) : this.mConversationConvertor;
    }

    public DateFormatConvertor getConvertor() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1825024083") ? (DateFormatConvertor) iSurgeon.surgeon$dispatch("1825024083", new Object[]{this}) : this.mConvertor;
    }

    public SimpleDateFormat getDateFormat(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-456447627")) {
            return (SimpleDateFormat) iSurgeon.surgeon$dispatch("-456447627", new Object[]{this, str});
        }
        Locale locale = Locale.getDefault();
        StringBuilder sbB = v.b(str, "_");
        sbB.append(locale.toString());
        String string = sbB.toString();
        SimpleDateFormat simpleDateFormat = this.mDateFormatMap.get(string);
        if (simpleDateFormat != null) {
            return simpleDateFormat;
        }
        SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat(str, locale);
        this.mDateFormatMap.put(string, simpleDateFormat2);
        return simpleDateFormat2;
    }

    public SimpleDateFormat getDateFormat1() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "29661530") ? (SimpleDateFormat) iSurgeon.surgeon$dispatch("29661530", new Object[]{this}) : getDateFormat("dd/MM/yyyy HH:mm");
    }

    public SimpleDateFormat getDateFormat2() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "380461467") ? (SimpleDateFormat) iSurgeon.surgeon$dispatch("380461467", new Object[]{this}) : getDateFormat("dd/MM HH:mm");
    }

    public SimpleDateFormat getDateFormat3() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "731261404") ? (SimpleDateFormat) iSurgeon.surgeon$dispatch("731261404", new Object[]{this}) : getDateFormat("HH:mm");
    }

    public SimpleDateFormat getDateFormat4() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1082061341") ? (SimpleDateFormat) iSurgeon.surgeon$dispatch("1082061341", new Object[]{this}) : getDateFormat("dd/MM/yyyy");
    }

    public SimpleDateFormat getDateFormat5() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1432861278") ? (SimpleDateFormat) iSurgeon.surgeon$dispatch("1432861278", new Object[]{this}) : getDateFormat("dd/MM");
    }

    public DateFormatConvertor getOfficialMessageConvertor() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1294854851") ? (DateFormatConvertor) iSurgeon.surgeon$dispatch("1294854851", new Object[]{this}) : this.mConversationConvertor;
    }

    public SimpleDateFormat getOfficialMessageDateTimeFormat() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1655087356") ? (SimpleDateFormat) iSurgeon.surgeon$dispatch("1655087356", new Object[]{this}) : getDateFormat("HH:mm yyyy-MM-dd");
    }

    public void setDateFormatCovertor(DateFormatConvertor dateFormatConvertor) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1792551392")) {
            iSurgeon.surgeon$dispatch("-1792551392", new Object[]{this, dateFormatConvertor});
        } else {
            this.mConvertor = dateFormatConvertor;
        }
    }
}
