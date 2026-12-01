package com.ahe.android.hybridengine.widget;

import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.ahe.android.annotation.WidgetNode;
import com.ahe.android.hybridengine.widget.calander.Calendar;
import com.ahe.android.hybridengine.widget.calander.CalendarView;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class AHECalendarViewWidgetNode extends AHEWidgetNode {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final long AHECALENDARVIEW_BEGINDATE = -1860805752639688564L;
    public static final long AHECALENDARVIEW_CALENDARITEMHEIGHT = -1496427289189049292L;
    public static final long AHECALENDARVIEW_CALENDARVIEW = 116344237634520001L;
    public static final long AHECALENDARVIEW_DAYTEXTSIZE = -8982072168126024311L;
    public static final long AHECALENDARVIEW_DISABLEDDATES = 2788104028282969654L;
    public static final long AHECALENDARVIEW_ENDDATE = 4804791552104474556L;
    public static final long AHECALENDARVIEW_ONCHANGE = 5288679823228297259L;
    public static final long AHECALENDARVIEW_SELECTEDDATE = 792202854466360275L;
    public static final long AHECALENDARVIEW_SELECTTEXTCOLOR = 2053814541299040819L;
    private String beginDate;
    private int calendarItemHeight;
    private int dayTextSize;
    private JSONArray disabledDates;
    private String endDate;
    private CalendarView mCalendarView;
    private TextView mTvCurMonth;
    private int selectTextColor;
    private String selectedDate;

    @WidgetNode(id = AHECalendarViewWidgetNode.AHECALENDARVIEW_CALENDARVIEW)
    public static class Builder implements u {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // com.ahe.android.hybridengine.widget.u
        public AHEWidgetNode build(Object obj) {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "1435809058") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("1435809058", new Object[]{this, obj}) : new AHECalendarViewWidgetNode();
        }
    }

    public class a implements View.OnClickListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-340577385")) {
                iSurgeon.surgeon$dispatch("-340577385", new Object[]{this, view});
            } else {
                AHECalendarViewWidgetNode.this.mCalendarView.scrollToPre(true);
            }
        }
    }

    public class b implements View.OnClickListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1944286070")) {
                iSurgeon.surgeon$dispatch("1944286070", new Object[]{this, view});
            } else {
                AHECalendarViewWidgetNode.this.mCalendarView.scrollToNext(true);
            }
        }
    }

    public class c implements CalendarView.b {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public c() {
        }

        public final void a(int i10, int i11) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-217329739")) {
                iSurgeon.surgeon$dispatch("-217329739", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11)});
                return;
            }
            AHECalendarViewWidgetNode.this.mTvCurMonth.setText(i10 + "年" + i11 + "月");
        }
    }

    public class d implements CalendarView.a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public d() {
        }

        public final void a(Calendar calendar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "534641957")) {
                iSurgeon.surgeon$dispatch("534641957", new Object[]{this, calendar});
            }
        }

        public final void b(@NonNull Calendar calendar, boolean z10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "896362955")) {
                iSurgeon.surgeon$dispatch("896362955", new Object[]{this, calendar, Boolean.valueOf(z10)});
                return;
            }
            if (z10) {
                try {
                    String str = new SimpleDateFormat("yyyy-MM-dd").format(new SimpleDateFormat("yyyy-M-d").parse(calendar.getYear() + "-" + calendar.getMonth() + "-" + calendar.getDay()));
                    com.ahe.android.hybridengine.widget.calander.a aVar = new com.ahe.android.hybridengine.widget.calander.a(5288679823228297259L);
                    aVar.f5709d = null;
                    aVar.f(str);
                    AHECalendarViewWidgetNode.this.postEvent(aVar);
                } catch (ParseException e10) {
                    b5.a.c("AHECalendarView select date出错");
                    e10.printStackTrace();
                }
            }
        }
    }

    private boolean isDateFormatLegal(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "352456699")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("352456699", new Object[]{this, str})).booleanValue();
        }
        return !TextUtils.isEmpty(str) && Pattern.matches("(\\d{4})-((0[1-9])|(1[0-2]))-(([0-2][1-9])|3[0-1]|([1-2]0))", str);
    }

    private Calendar parseDate(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1609317293")) {
            return (Calendar) iSurgeon.surgeon$dispatch("-1609317293", new Object[]{this, str});
        }
        if (!isDateFormatLegal(str)) {
            return null;
        }
        int i10 = Integer.parseInt(str.substring(0, 4));
        int i11 = Integer.parseInt(str.substring(5, 7));
        int i12 = Integer.parseInt(str.substring(8, 10));
        Calendar calendar = new Calendar();
        calendar.setYear(i10);
        calendar.setMonth(i11);
        calendar.setDay(i12);
        return calendar;
    }

    private List<Pair<Calendar, Calendar>> parseDisableRanges(JSONArray jSONArray) {
        Calendar date;
        Calendar date2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-87670441")) {
            return (List) iSurgeon.surgeon$dispatch("-87670441", new Object[]{this, jSONArray});
        }
        if (jSONArray == null || jSONArray.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < jSONArray.size(); i10++) {
            String string = jSONArray.getString(i10);
            if (!TextUtils.isEmpty(string)) {
                String[] strArrSplit = string.split(",");
                if (strArrSplit.length == 2 && (date = parseDate(strArrSplit[0])) != null && (date2 = parseDate(strArrSplit[1])) != null) {
                    arrayList.add(new Pair(date, date2));
                }
            }
        }
        return arrayList;
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode, com.ahe.android.hybridengine.widget.u
    public AHEWidgetNode build(Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1500044171") ? (AHEWidgetNode) iSurgeon.surgeon$dispatch("1500044171", new Object[]{this, obj}) : new AHECalendarViewWidgetNode();
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onClone(AHEWidgetNode aHEWidgetNode, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-357660585")) {
            iSurgeon.surgeon$dispatch("-357660585", new Object[]{this, aHEWidgetNode, Boolean.valueOf(z10)});
            return;
        }
        if (aHEWidgetNode == null || !(aHEWidgetNode instanceof AHECalendarViewWidgetNode)) {
            return;
        }
        super.onClone(aHEWidgetNode, z10);
        AHECalendarViewWidgetNode aHECalendarViewWidgetNode = (AHECalendarViewWidgetNode) aHEWidgetNode;
        this.calendarItemHeight = aHECalendarViewWidgetNode.calendarItemHeight;
        this.beginDate = aHECalendarViewWidgetNode.beginDate;
        this.dayTextSize = aHECalendarViewWidgetNode.dayTextSize;
        this.endDate = aHECalendarViewWidgetNode.endDate;
        this.selectTextColor = aHECalendarViewWidgetNode.selectTextColor;
        this.selectedDate = aHECalendarViewWidgetNode.selectedDate;
        this.disabledDates = aHECalendarViewWidgetNode.disabledDates;
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public View onCreateView(Context context) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1587679511")) {
            return (View) iSurgeon.surgeon$dispatch("1587679511", new Object[]{this, context});
        }
        View viewA = n6.b.a(2131559039, context);
        this.mCalendarView = (CalendarView) viewA.findViewById(2131362592);
        this.mTvCurMonth = (TextView) viewA.findViewById(2131367253);
        ImageView imageView = (ImageView) viewA.findViewById(2131364281);
        ImageView imageView2 = (ImageView) viewA.findViewById(2131364369);
        imageView.setOnClickListener(new a());
        imageView2.setOnClickListener(new b());
        int i10 = this.dayTextSize;
        if (i10 != 0) {
            this.mCalendarView.setDayTextSize(i10);
        }
        this.mCalendarView.setCalendarItemHeight(this.calendarItemHeight);
        this.mCalendarView.setOnMonthChangeListener(new c());
        viewA.setTag(2131362096, this.mCalendarView);
        return viewA;
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onMeasure(int i10, int i11) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "198868760")) {
            iSurgeon.surgeon$dispatch("198868760", new Object[]{this, Integer.valueOf(i10), Integer.valueOf(i11)});
            return;
        }
        if (View.MeasureSpec.getMode(i10) == 1073741824 && View.MeasureSpec.getMode(i11) == 1073741824) {
            super.onMeasure(i10, i11);
            return;
        }
        int iC = com.ahe.android.hybridengine.widget.calander.b.c(50.0f, getAHERuntimeContext().q());
        int iC2 = this.calendarItemHeight;
        if (iC2 <= 0) {
            iC2 = com.ahe.android.hybridengine.widget.calander.b.c(56.0f, getAHERuntimeContext().q());
        }
        setMeasuredDimension(i10, iC + (iC2 * 6) + com.ahe.android.hybridengine.widget.calander.b.c(40.0f, getAHERuntimeContext().q()));
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onRenderView(Context context, View view) {
        int i10;
        int i11;
        int day;
        int i12;
        int i13;
        int day2;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-338847805")) {
            iSurgeon.surgeon$dispatch("-338847805", new Object[]{this, context, view});
            return;
        }
        super.onRenderView(context, view);
        if (view == null) {
            return;
        }
        if (this.mCalendarView == null) {
            Object tag = view.getTag(2131362096);
            if (tag instanceof CalendarView) {
                this.mCalendarView = (CalendarView) tag;
            }
        }
        this.mCalendarView.setOnCalendarSelectListener(new d());
        Calendar date = parseDate(this.beginDate);
        Calendar date2 = parseDate(this.endDate);
        List<Pair<Calendar, Calendar>> disableRanges = parseDisableRanges(this.disabledDates);
        if (date != null) {
            int year = date.getYear();
            int month = date.getMonth();
            day = date.getDay();
            i10 = year;
            i11 = month;
        } else {
            i10 = 1971;
            i11 = 1;
            day = 1;
        }
        if (date2 != null) {
            int year2 = date2.getYear();
            int month2 = date2.getMonth();
            i12 = year2;
            day2 = date2.getDay();
            i13 = month2;
        } else {
            i12 = 2055;
            i13 = 12;
            day2 = -1;
        }
        int i14 = day;
        int i15 = i11;
        int i16 = i10;
        this.mCalendarView.setRange(i16, i15, i14, i12, i13, day2, disableRanges);
        Calendar date3 = parseDate(this.selectedDate);
        if (date3 == null || !this.mCalendarView.isInRange(date3)) {
            this.mCalendarView.scrollToCalendar(i16, i15, i14, false, false, false);
        } else {
            this.mCalendarView.scrollToCalendar(date3.getYear(), date3.getMonth(), date3.getDay());
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onSetIntAttribute(long j10, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "310033798")) {
            iSurgeon.surgeon$dispatch("310033798", new Object[]{this, Long.valueOf(j10), Integer.valueOf(i10)});
            return;
        }
        if (j10 == AHECALENDARVIEW_CALENDARITEMHEIGHT) {
            this.calendarItemHeight = i10;
            return;
        }
        if (j10 == AHECALENDARVIEW_DAYTEXTSIZE) {
            this.dayTextSize = i10;
        } else if (j10 == AHECALENDARVIEW_SELECTTEXTCOLOR) {
            this.selectTextColor = i10;
        } else {
            super.onSetIntAttribute(j10, i10);
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onSetListAttribute(long j10, JSONArray jSONArray) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "569100692")) {
            iSurgeon.surgeon$dispatch("569100692", new Object[]{this, Long.valueOf(j10), jSONArray});
        } else if (j10 == AHECALENDARVIEW_DISABLEDDATES) {
            this.disabledDates = jSONArray;
        } else {
            super.onSetListAttribute(j10, jSONArray);
        }
    }

    @Override // com.ahe.android.hybridengine.widget.AHEWidgetNode
    public void onSetStringAttribute(long j10, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1678351779")) {
            iSurgeon.surgeon$dispatch("1678351779", new Object[]{this, Long.valueOf(j10), str});
            return;
        }
        if (j10 == AHECALENDARVIEW_BEGINDATE) {
            this.beginDate = str;
            return;
        }
        if (j10 == AHECALENDARVIEW_ENDDATE) {
            this.endDate = str;
        } else if (j10 == AHECALENDARVIEW_SELECTEDDATE) {
            this.selectedDate = str;
        } else {
            super.onSetStringAttribute(j10, str);
        }
    }
}
