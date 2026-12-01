package com.ahe.android.hybridengine.widget.calander;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.Pair;
import androidx.appcompat.widget.ActivityChooserView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public static int a(int i10, int i11, int i12, int i13, int i14, int i15) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1994413307")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1994413307", new Object[]{Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14), Integer.valueOf(i15)})).intValue();
        }
        Calendar calendar = new Calendar();
        calendar.setYear(i10);
        calendar.setMonth(i11);
        calendar.setDay(i12);
        Calendar calendar2 = new Calendar();
        calendar2.setYear(i13);
        calendar2.setMonth(i14);
        calendar2.setDay(i15);
        return calendar.compareTo(calendar2);
    }

    public static int b(Calendar calendar, Calendar calendar2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "717330307")) {
            return ((Integer) iSurgeon.surgeon$dispatch("717330307", new Object[]{calendar, calendar2})).intValue();
        }
        if (calendar2 == null) {
            return ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED;
        }
        java.util.Calendar calendar3 = java.util.Calendar.getInstance();
        calendar3.set(calendar.getYear(), calendar.getMonth() - 1, calendar.getDay(), 12, 0, 0);
        long timeInMillis = calendar3.getTimeInMillis();
        calendar3.set(calendar2.getYear(), calendar2.getMonth() - 1, calendar2.getDay(), 12, 0, 0);
        return (int) ((timeInMillis - calendar3.getTimeInMillis()) / 86400000);
    }

    public static int c(float f10, Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "28756357") ? ((Integer) iSurgeon.surgeon$dispatch("28756357", new Object[]{context, Float.valueOf(f10)})).intValue() : (int) ((f10 * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    @SuppressLint({"SimpleDateFormat"})
    public static int d(String str, Date date) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1758240030") ? ((Integer) iSurgeon.surgeon$dispatch("-1758240030", new Object[]{str, date})).intValue() : Integer.parseInt(new SimpleDateFormat(str).format(date));
    }

    public static Calendar e(int i10, d dVar) {
        boolean zBooleanValue;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1435214283")) {
            return (Calendar) iSurgeon.surgeon$dispatch("1435214283", new Object[]{Integer.valueOf(i10), dVar});
        }
        Calendar calendar = new Calendar();
        calendar.setYear(dVar.o() + (((dVar.q() + i10) - 1) / 12));
        calendar.setMonth((((dVar.q() + i10) - 1) % 12) + 1);
        if (dVar.h() != 0) {
            int iF = f(calendar.getYear(), calendar.getMonth());
            Calendar calendar2 = dVar.D;
            if (calendar2 == null || calendar2.getDay() == 0) {
                iF = 1;
            } else if (iF >= calendar2.getDay()) {
                iF = calendar2.getDay();
            }
            calendar.setDay(iF);
        } else {
            calendar.setDay(1);
        }
        if (!m(calendar, dVar)) {
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "217020842")) {
                zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("217020842", new Object[]{calendar, dVar})).booleanValue();
            } else {
                java.util.Calendar calendar3 = java.util.Calendar.getInstance();
                calendar3.set(dVar.o(), dVar.q() - 1, dVar.p(), 12, 0);
                long timeInMillis = calendar3.getTimeInMillis();
                calendar3.set(calendar.getYear(), calendar.getMonth() - 1, calendar.getDay(), 12, 0);
                zBooleanValue = calendar3.getTimeInMillis() < timeInMillis;
            }
            calendar = zBooleanValue ? dVar.n() : dVar.j();
        }
        calendar.setCurrentMonth(calendar.getYear() == dVar.e().getYear() && calendar.getMonth() == dVar.e().getMonth());
        calendar.setCurrentDay(calendar.equals(dVar.e()));
        return calendar;
    }

    public static int f(int i10, int i11) {
        boolean zBooleanValue = true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1843388691")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-1843388691", new Object[]{Integer.valueOf(i10), Integer.valueOf(i11)})).intValue();
        }
        int i12 = (i11 == 1 || i11 == 3 || i11 == 5 || i11 == 7 || i11 == 8 || i11 == 10 || i11 == 12) ? 31 : 0;
        if (i11 == 4 || i11 == 6 || i11 == 9 || i11 == 11) {
            i12 = 30;
        }
        if (i11 != 2) {
            return i12;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-419213900")) {
            zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("-419213900", new Object[]{Integer.valueOf(i10)})).booleanValue();
        } else if ((i10 % 4 != 0 || i10 % 100 == 0) && i10 % 400 != 0) {
            zBooleanValue = false;
        }
        return zBooleanValue ? 29 : 28;
    }

    public static int g(int i10, int i11, int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1914156676") ? ((Integer) iSurgeon.surgeon$dispatch("1914156676", new Object[]{Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12)})).intValue() : h(i10, i11, f(i10, i11), i12);
    }

    public static int h(int i10, int i11, int i12, int i13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-790655355")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-790655355", new Object[]{Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13)})).intValue();
        }
        java.util.Calendar calendar = java.util.Calendar.getInstance();
        calendar.set(i10, i11 - 1, i12);
        int i14 = calendar.get(7);
        if (i13 == 1) {
            return 7 - i14;
        }
        if (i13 == 2) {
            if (i14 == 1) {
                return 0;
            }
            return 8 - i14;
        }
        if (i14 == 7) {
            return 6;
        }
        return 6 - i14;
    }

    public static int i(int i10, int i11, int i12, int i13, int i14) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1656638954")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1656638954", new Object[]{Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14)})).intValue();
        }
        if (i14 == 0) {
            return i12 * 6;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-916392321")) {
            return ((Integer) iSurgeon2.surgeon$dispatch("-916392321", new Object[]{Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13)})).intValue();
        }
        java.util.Calendar.getInstance().set(i10, i11 - 1, 1, 12, 0, 0);
        int iJ = j(i10, i11, i13);
        int iF = f(i10, i11);
        return (((iJ + iF) + h(i10, i11, iF, i13)) / 7) * i12;
    }

    public static int j(int i10, int i11, int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1251763622")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1251763622", new Object[]{Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12)})).intValue();
        }
        java.util.Calendar calendar = java.util.Calendar.getInstance();
        calendar.set(i10, i11 - 1, 1, 12, 0, 0);
        int i13 = calendar.get(7);
        if (i12 == 1) {
            return i13 - 1;
        }
        if (i12 == 2) {
            if (i13 == 1) {
                return 6;
            }
            return i13 - i12;
        }
        if (i13 == 7) {
            return 0;
        }
        return i13;
    }

    public static Calendar k(Calendar calendar, d dVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2141890071")) {
            return (Calendar) iSurgeon.surgeon$dispatch("-2141890071", new Object[]{calendar, dVar});
        }
        if (m(dVar.e(), dVar) && dVar.h() != 2) {
            return dVar.a();
        }
        if (m(calendar, dVar)) {
            return calendar;
        }
        return dVar.n().isSameMonth(calendar) ? dVar.n() : dVar.j();
    }

    public static List<Calendar> l(int i10, int i11, Calendar calendar, int i12) {
        int iF;
        int i13;
        int i14;
        int i15;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2056724815")) {
            return (List) iSurgeon.surgeon$dispatch("2056724815", new Object[]{Integer.valueOf(i10), Integer.valueOf(i11), calendar, Integer.valueOf(i12)});
        }
        int i16 = i11 - 1;
        java.util.Calendar.getInstance().set(i10, i16, 1);
        int iJ = j(i10, i11, i12);
        int iF2 = f(i10, i11);
        ArrayList arrayList = new ArrayList();
        int i17 = 12;
        if (i11 == 1) {
            i13 = i10 - 1;
            int i18 = i11 + 1;
            iF = iJ == 0 ? 0 : f(i13, 12);
            i14 = i18;
            i15 = i10;
        } else if (i11 == 12) {
            i15 = i10 + 1;
            iF = iJ == 0 ? 0 : f(i10, i16);
            i14 = 1;
            i17 = i16;
            i13 = i10;
        } else {
            int i19 = i11 + 1;
            i17 = i16;
            iF = iJ == 0 ? 0 : f(i10, i16);
            i13 = i10;
            i14 = i19;
            i15 = i13;
        }
        int i20 = 1;
        for (int i21 = 0; i21 < 42; i21++) {
            Calendar calendar2 = new Calendar();
            if (i21 < iJ) {
                calendar2.setYear(i13);
                calendar2.setMonth(i17);
                calendar2.setDay((iF - iJ) + i21 + 1);
            } else if (i21 >= iF2 + iJ) {
                calendar2.setYear(i15);
                calendar2.setMonth(i14);
                calendar2.setDay(i20);
                i20++;
            } else {
                calendar2.setYear(i10);
                calendar2.setMonth(i11);
                calendar2.setCurrentMonth(true);
                calendar2.setDay((i21 - iJ) + 1);
            }
            if (calendar2.equals(calendar)) {
                calendar2.setCurrentDay(true);
            }
            arrayList.add(calendar2);
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x007a  */
    public static boolean m(Calendar calendar, d dVar) {
        boolean zBooleanValue;
        boolean zBooleanValue2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1485830834")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1485830834", new Object[]{calendar, dVar})).booleanValue();
        }
        int iO = dVar.o();
        int iQ = dVar.q();
        int iP = dVar.p();
        int iK = dVar.k();
        int iM = dVar.m();
        int iL = dVar.l();
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-779853297")) {
            zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("-779853297", new Object[]{calendar, Integer.valueOf(iO), Integer.valueOf(iQ), Integer.valueOf(iP), Integer.valueOf(iK), Integer.valueOf(iM), Integer.valueOf(iL)})).booleanValue();
        } else if (calendar == null) {
            zBooleanValue = false;
        } else {
            java.util.Calendar calendar2 = java.util.Calendar.getInstance();
            calendar2.set(iO, iQ - 1, iP);
            long timeInMillis = calendar2.getTimeInMillis();
            calendar2.set(iK, iM - 1, iL);
            long timeInMillis2 = calendar2.getTimeInMillis();
            calendar2.set(calendar.getYear(), calendar.getMonth() - 1, calendar.getDay());
            long timeInMillis3 = calendar2.getTimeInMillis();
            if (timeInMillis3 < timeInMillis || timeInMillis3 > timeInMillis2) {
                zBooleanValue = false;
            } else {
                zBooleanValue = true;
            }
        }
        if (zBooleanValue) {
            List<Pair<Calendar, Calendar>> listI = dVar.i();
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-1225318416")) {
                zBooleanValue2 = ((Boolean) iSurgeon3.surgeon$dispatch("-1225318416", new Object[]{calendar, listI})).booleanValue();
            } else if (listI == null) {
                zBooleanValue2 = false;
            } else {
                for (Pair<Calendar, Calendar> pair : listI) {
                    if (calendar.compareTo((Calendar) pair.first) >= 0 && calendar.compareTo((Calendar) pair.second) <= 0) {
                        zBooleanValue2 = true;
                    }
                }
                zBooleanValue2 = false;
            }
            if (!zBooleanValue2) {
                return true;
            }
        }
        return false;
    }

    public static boolean n(List<Pair<Calendar, Calendar>> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1121026606")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1121026606", new Object[]{list})).booleanValue();
        }
        if (list == null) {
            return false;
        }
        for (Pair<Calendar, Calendar> pair : list) {
            if (((Calendar) pair.second).compareTo((Calendar) pair.first) < 0) {
                return false;
            }
        }
        return true;
    }
}
