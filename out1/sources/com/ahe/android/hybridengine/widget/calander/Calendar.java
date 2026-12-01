package com.ahe.android.hybridengine.widget.calander;

import com.alibaba.aliexpresshd.home.splash.pojo.SplashScreen;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.io.Serializable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class Calendar implements Serializable, Comparable<Calendar> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final long serialVersionUID = 141315161718191143L;
    private int day;
    private boolean isCurrentDay;
    private boolean isCurrentMonth;
    private boolean isLeapYear;
    private boolean isWeekend;
    private int leapMonth;
    private int month;
    private int week;
    private int year;

    public final int differ(Calendar calendar) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-326215868") ? ((Integer) iSurgeon.surgeon$dispatch("-326215868", new Object[]{this, calendar})).intValue() : b.b(this, calendar);
    }

    public boolean equals(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-9983611")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-9983611", new Object[]{this, obj})).booleanValue();
        }
        if (obj != null && (obj instanceof Calendar)) {
            Calendar calendar = (Calendar) obj;
            if (calendar.getYear() == this.year && calendar.getMonth() == this.month && calendar.getDay() == this.day) {
                return true;
            }
        }
        return super.equals(obj);
    }

    public int getDay() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-549716271") ? ((Integer) iSurgeon.surgeon$dispatch("-549716271", new Object[]{this})).intValue() : this.day;
    }

    public int getLeapMonth() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2069309749") ? ((Integer) iSurgeon.surgeon$dispatch("2069309749", new Object[]{this})).intValue() : this.leapMonth;
    }

    public int getMonth() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2101295149") ? ((Integer) iSurgeon.surgeon$dispatch("2101295149", new Object[]{this})).intValue() : this.month;
    }

    public long getTimeInMillis() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-474379316")) {
            return ((Long) iSurgeon.surgeon$dispatch("-474379316", new Object[]{this})).longValue();
        }
        java.util.Calendar calendar = java.util.Calendar.getInstance();
        calendar.set(1, this.year);
        calendar.set(2, this.month - 1);
        calendar.set(5, this.day);
        return calendar.getTimeInMillis();
    }

    public int getWeek() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-80594161") ? ((Integer) iSurgeon.surgeon$dispatch("-80594161", new Object[]{this})).intValue() : this.week;
    }

    public int getYear() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1690927654") ? ((Integer) iSurgeon.surgeon$dispatch("1690927654", new Object[]{this})).intValue() : this.year;
    }

    public boolean isAvailable() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1290532309")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1290532309", new Object[]{this})).booleanValue();
        }
        int i10 = this.year;
        boolean z10 = i10 > 0;
        int i11 = this.month;
        boolean z11 = z10 & (i11 > 0);
        int i12 = this.day;
        return (i10 <= 2099) & z11 & (i12 > 0) & (i12 <= 31) & (i11 <= 12) & (i10 >= 1900);
    }

    public boolean isCurrentDay() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1427016069") ? ((Boolean) iSurgeon.surgeon$dispatch("-1427016069", new Object[]{this})).booleanValue() : this.isCurrentDay;
    }

    public boolean isCurrentMonth() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "829762967") ? ((Boolean) iSurgeon.surgeon$dispatch("829762967", new Object[]{this})).booleanValue() : this.isCurrentMonth;
    }

    public boolean isLeapYear() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "873928729") ? ((Boolean) iSurgeon.surgeon$dispatch("873928729", new Object[]{this})).booleanValue() : this.isLeapYear;
    }

    public boolean isSameMonth(Calendar calendar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-615303791")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-615303791", new Object[]{this, calendar})).booleanValue();
        }
        return calendar != null && this.year == calendar.getYear() && this.month == calendar.getMonth();
    }

    public boolean isWeekend() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-771875187") ? ((Boolean) iSurgeon.surgeon$dispatch("-771875187", new Object[]{this})).booleanValue() : this.isWeekend;
    }

    public void setCurrentDay(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1029651315")) {
            iSurgeon.surgeon$dispatch("1029651315", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            this.isCurrentDay = z10;
        }
    }

    public void setCurrentMonth(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2084097449")) {
            iSurgeon.surgeon$dispatch("-2084097449", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            this.isCurrentMonth = z10;
        }
    }

    public void setDay(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2075499865")) {
            iSurgeon.surgeon$dispatch("2075499865", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.day = i10;
        }
    }

    public void setLeapMonth(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2107320203")) {
            iSurgeon.surgeon$dispatch("-2107320203", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.leapMonth = i10;
        }
    }

    public void setLeapYear(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1757963029")) {
            iSurgeon.surgeon$dispatch("1757963029", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            this.isLeapYear = z10;
        }
    }

    public void setMonth(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2030304643")) {
            iSurgeon.surgeon$dispatch("-2030304643", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.month = i10;
        }
    }

    public void setWeek(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1707998323")) {
            iSurgeon.surgeon$dispatch("1707998323", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.week = i10;
        }
    }

    public void setWeekend(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-83881739")) {
            iSurgeon.surgeon$dispatch("-83881739", new Object[]{this, Boolean.valueOf(z10)});
        } else {
            this.isWeekend = z10;
        }
    }

    public void setYear(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "790599740")) {
            iSurgeon.surgeon$dispatch("790599740", new Object[]{this, Integer.valueOf(i10)});
        } else {
            this.year = i10;
        }
    }

    public String toString() {
        Object objValueOf;
        Object objValueOf2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "802184264")) {
            return (String) iSurgeon.surgeon$dispatch("802184264", new Object[]{this});
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.year);
        sb2.append(CodeInputView.EMPTY_TEXT);
        int i10 = this.month;
        if (i10 < 10) {
            objValueOf = SplashScreen.track.spmD + this.month;
        } else {
            objValueOf = Integer.valueOf(i10);
        }
        sb2.append(objValueOf);
        sb2.append(CodeInputView.EMPTY_TEXT);
        int i11 = this.day;
        if (i11 < 10) {
            objValueOf2 = SplashScreen.track.spmD + this.day;
        } else {
            objValueOf2 = Integer.valueOf(i11);
        }
        sb2.append(objValueOf2);
        return sb2.toString();
    }

    @Override // java.lang.Comparable
    public int compareTo(Calendar calendar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-189499440")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-189499440", new Object[]{this, calendar})).intValue();
        }
        if (calendar == null) {
            return 1;
        }
        return toString().compareTo(calendar.toString());
    }
}
