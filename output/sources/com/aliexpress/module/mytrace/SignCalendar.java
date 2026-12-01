package com.aliexpress.module.mytrace;

import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.ViewFlipper;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alibaba.wireless.security.SecExceptionCode;
import java.lang.reflect.Array;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class SignCalendar extends ViewFlipper implements GestureDetector.OnGestureListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public GestureDetector f32828a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Animation f32829b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Animation f32830c;
    public LinearLayout currentCalendar;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Animation f32831d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Animation f32832e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f32833f;
    public int fatherHeight;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f32834g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String[][] f32835h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public b f32836i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public c f32837j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String[] f32838k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f32839l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f32840m;
    public Map<String, Integer> marksMap;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Date f32841n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Date f32842o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public LinearLayout f32843p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public LinearLayout f32844q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f32845r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Map<String, Integer> f32846s;
    public int selectColNow;
    public int selectRowNow;
    public LinearLayout signInWhichCalendar;
    public int signInWhichMonth;
    public int simpleCalendarRow;
    public static final int COLOR_CALENDAR_RED = Color.parseColor("#FFFF4747");
    public static final int COLOR_SELECT_TEXT = Color.parseColor("#FFFFFFFF");
    public static final int COLOR_BG_WEEK_TITLE = Color.parseColor("#FFFfffff");
    public static final int COLOR_TX_WEEK_TITLE = Color.parseColor("#FF999999");
    public static final int BEFORE_TODAY_BACKGROUND = Color.parseColor("#FFE4E4E4");
    public static final int COLOR_TX_THIS_MONTH_DAY = Color.parseColor("#ff000000");
    public static final int COLOR_TX_OTHER_MONTH_DAY = Color.parseColor("#ffCCCCCC");
    public static final int COLOR_HAVE_ZUJI = Color.parseColor("#ff000000");
    public static final int COLOR_TX_THIS_DAY = Color.parseColor("#ffFF4747");
    public static final int COLOR_BG_THIS_DAY = Color.parseColor("#ffcccccc");
    public static final int COLOR_BG_CALENDAR = Color.parseColor("#ffffffff");

    public class a implements View.OnClickListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int i12 = 0;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "85735205")) {
                iSurgeon.surgeon$dispatch("85735205", new Object[]{this, view});
                return;
            }
            ViewGroup viewGroup = (ViewGroup) view.getParent();
            int i13 = 0;
            while (true) {
                if (i13 >= viewGroup.getChildCount()) {
                    i13 = 0;
                    break;
                } else if (view.equals(viewGroup.getChildAt(i13))) {
                    break;
                } else {
                    i13++;
                }
            }
            ViewGroup viewGroup2 = (ViewGroup) viewGroup.getParent();
            for (int i14 = 0; i14 < viewGroup2.getChildCount(); i14++) {
                if (viewGroup.equals(viewGroup2.getChildAt(i14))) {
                    i12 = i14;
                    break;
                }
            }
            SignCalendar signCalendar = SignCalendar.this;
            if (signCalendar.f32836i != null) {
                signCalendar.f32836i.a(i12, i13, signCalendar.f32835h[i12][i13]);
            }
        }
    }

    public interface b {
        void a(int i12, int i13, String str);
    }

    public interface c {
        void a();
    }

    public SignCalendar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f32833f = 6;
        this.f32834g = 7;
        this.f32835h = (String[][]) Array.newInstance((Class<?>) String.class, 6, 7);
        this.f32838k = new String[]{"日", "一", "二", "三", "四", "五", "六"};
        this.f32841n = new Date();
        this.simpleCalendarRow = 0;
        this.fatherHeight = 0;
        this.selectRowNow = -1;
        this.selectColNow = -1;
        this.signInWhichMonth = -1;
        this.f32845r = true;
        this.marksMap = new HashMap();
        this.f32846s = new HashMap();
        e();
    }

    public static String a(int i12, int i13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-410048512")) {
            return (String) iSurgeon.surgeon$dispatch("-410048512", new Object[]{Integer.valueOf(i12), Integer.valueOf(i13)});
        }
        if (i13 == 2) {
            if (i12 < 10) {
                return androidx.appcompat.view.menu.c.a(i12, "0");
            }
        } else if (i13 == 4) {
            if (i12 < 10) {
                return androidx.appcompat.view.menu.c.a(i12, "000");
            }
            if (i12 < 100 && i12 > 10) {
                return androidx.appcompat.view.menu.c.a(i12, "00");
            }
            if (i12 < 1000 && i12 > 100) {
                return androidx.appcompat.view.menu.c.a(i12, "0");
            }
        }
        return androidx.appcompat.view.menu.c.a(i12, "");
    }

    public void addMark(Date date, int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1627190951")) {
            iSurgeon.surgeon$dispatch("1627190951", new Object[]{this, date, Integer.valueOf(i12)});
        } else {
            addMark(c(date), i12);
        }
    }

    public void addMarks(Date[] dateArr, int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "757413545")) {
            iSurgeon.surgeon$dispatch("757413545", new Object[]{this, dateArr, Integer.valueOf(i12)});
            return;
        }
        for (Date date : dateArr) {
            this.marksMap.put(c(date), Integer.valueOf(i12));
        }
        f();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void b(LinearLayout linearLayout) {
        int i12;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "105990471")) {
            iSurgeon.surgeon$dispatch("105990471", new Object[]{this, linearLayout});
            return;
        }
        LinearLayout linearLayout2 = new LinearLayout(getContext());
        linearLayout2.setBackgroundColor(COLOR_BG_WEEK_TITLE);
        linearLayout2.setOrientation(0);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2, 0.5f);
        getResources().getDimension(2131165945);
        linearLayout2.setLayoutParams(layoutParams);
        linearLayout.addView(linearLayout2);
        int i13 = 0;
        while (true) {
            i12 = this.f32834g;
            if (i13 >= i12) {
                break;
            }
            TextView textView = new TextView(getContext());
            textView.setGravity(17);
            textView.setPadding(0, 10, 0, 10);
            textView.setText(this.f32838k[i13]);
            textView.setTextColor(COLOR_TX_WEEK_TITLE);
            textView.setLayoutParams(new LinearLayout.LayoutParams(0, -1, 1.0f));
            linearLayout2.addView(textView);
            i13++;
        }
        LinearLayout linearLayout3 = new LinearLayout(getContext());
        linearLayout3.setOrientation(1);
        linearLayout3.setLayoutParams(new LinearLayout.LayoutParams(-1, 0, 7.0f));
        linearLayout.addView(linearLayout3);
        for (int i14 = 0; i14 < this.f32833f; i14++) {
            LinearLayout linearLayout4 = new LinearLayout(getContext());
            linearLayout4.setOrientation(0);
            linearLayout4.setLayoutParams(new LinearLayout.LayoutParams(-1, 0, 1.0f));
            linearLayout3.addView(linearLayout4);
            for (int i15 = 0; i15 < i12; i15++) {
                RelativeLayout relativeLayout = new RelativeLayout(getContext());
                relativeLayout.setLayoutParams(new LinearLayout.LayoutParams(0, -1, 1.0f));
                relativeLayout.setClickable(false);
                linearLayout4.addView(relativeLayout);
                relativeLayout.setOnClickListener(new a());
            }
        }
    }

    public final String c(Date date) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2026652971")) {
            return (String) iSurgeon.surgeon$dispatch("-2026652971", new Object[]{this, date});
        }
        return a(date.getYear() + SecExceptionCode.SEC_ERROR_AVMP, 4) + "-" + a(date.getMonth() + 1, 2) + "-" + a(date.getDate(), 2);
    }

    public void changeMonth(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1867189541")) {
            iSurgeon.surgeon$dispatch("-1867189541", new Object[]{this, Boolean.valueOf(z12)});
        } else if (isCurrentMonth()) {
            lastMonth(z12);
        } else {
            if (isCurrentMonth()) {
                return;
            }
            nextMonth(z12);
        }
    }

    public void clearAll() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1574767347")) {
            iSurgeon.surgeon$dispatch("-1574767347", new Object[]{this});
        } else {
            this.marksMap.clear();
            this.f32846s.clear();
        }
    }

    public void clearSelectLastTime() {
        int i12;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1151054589")) {
            iSurgeon.surgeon$dispatch("1151054589", new Object[]{this});
            return;
        }
        int i13 = this.selectRowNow;
        if (i13 < 0 || (i12 = this.selectColNow) < 0 || this.signInWhichCalendar == null) {
            return;
        }
        RelativeLayout currentSignDateView = getCurrentSignDateView(i13, i12);
        int childCount = currentSignDateView.getChildCount();
        for (int i14 = 0; i14 < childCount; i14++) {
            if (currentSignDateView.getChildAt(i14) instanceof TextView) {
                TextView textView = (TextView) currentSignDateView.getChildAt(i14);
                textView.setBackgroundResource(2131231386);
                if (Integer.parseInt(textView.getText().toString()) == this.f32841n.getDate() && isCurrentMonth()) {
                    textView.setTextColor(COLOR_CALENDAR_RED);
                } else {
                    textView.setTextColor(COLOR_TX_THIS_MONTH_DAY);
                }
            }
            if (currentSignDateView.getChildAt(i14) instanceof ImageView) {
                ImageView imageView = (ImageView) currentSignDateView.getChildAt(i14);
                imageView.setBackgroundResource(2131231570);
                imageView.setImageResource(2131231570);
            }
        }
    }

    public void clickOneDay(int i12, int i13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-410916949")) {
            iSurgeon.surgeon$dispatch("-410916949", new Object[]{this, Integer.valueOf(i12), Integer.valueOf(i13)});
            return;
        }
        clearSelectLastTime();
        RelativeLayout dateView = getDateView(i12, i13);
        int childCount = dateView.getChildCount();
        for (int i14 = 0; i14 < childCount; i14++) {
            if (dateView.getChildAt(i14) instanceof TextView) {
                TextView textView = (TextView) dateView.getChildAt(i14);
                textView.setBackgroundResource(2131231384);
                textView.setTextColor(COLOR_SELECT_TEXT);
                this.selectRowNow = i12;
                this.selectColNow = i13;
                this.signInWhichCalendar = this.currentCalendar;
                this.signInWhichMonth = getCalendarMonth();
            }
            if (dateView.getChildAt(i14) instanceof ImageView) {
                ImageView imageView = (ImageView) dateView.getChildAt(i14);
                imageView.setBackgroundColor(2131231571);
                imageView.setImageResource(2131231571);
            }
        }
    }

    public final int d(int i12, int i13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2069183282")) {
            return ((Integer) iSurgeon.surgeon$dispatch("2069183282", new Object[]{this, Integer.valueOf(i12), Integer.valueOf(i13)})).intValue();
        }
        Calendar calendar = Calendar.getInstance();
        calendar.clear();
        calendar.set(1, i12 + SecExceptionCode.SEC_ERROR_AVMP);
        calendar.set(2, i13);
        return calendar.getActualMaximum(5);
    }

    public int days(String str, String str2) {
        long time;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1583449073")) {
            return ((Integer) iSurgeon.surgeon$dispatch("1583449073", new Object[]{this, str, str2})).intValue();
        }
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
        long time2 = 0;
        try {
            time = simpleDateFormat.parse(str2).getTime();
            try {
                time2 = simpleDateFormat.parse(str).getTime();
            } catch (ParseException e12) {
                e = e12;
                e.printStackTrace();
            }
        } catch (ParseException e13) {
            e = e13;
            time = 0;
        }
        return (int) ((time - time2) / 86400000);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1939760411")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1939760411", new Object[]{this, motionEvent})).booleanValue();
        }
        GestureDetector gestureDetector = this.f32828a;
        if (gestureDetector == null || !gestureDetector.onTouchEvent(motionEvent)) {
            return super.dispatchTouchEvent(motionEvent);
        }
        return true;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void e() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "767926417")) {
            iSurgeon.surgeon$dispatch("767926417", new Object[]{this});
            return;
        }
        setBackgroundColor(COLOR_BG_CALENDAR);
        this.f32828a = new GestureDetector(getContext(), this);
        this.f32829b = AnimationUtils.loadAnimation(getContext(), 2130772148);
        this.f32830c = AnimationUtils.loadAnimation(getContext(), 2130772149);
        this.f32831d = AnimationUtils.loadAnimation(getContext(), 2130772150);
        this.f32832e = AnimationUtils.loadAnimation(getContext(), 2130772151);
        LinearLayout linearLayout = new LinearLayout(getContext());
        this.f32843p = linearLayout;
        linearLayout.setOrientation(1);
        this.f32843p.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        LinearLayout linearLayout2 = new LinearLayout(getContext());
        this.f32844q = linearLayout2;
        linearLayout2.setOrientation(1);
        this.f32844q.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        LinearLayout linearLayout3 = this.f32843p;
        this.currentCalendar = linearLayout3;
        this.signInWhichCalendar = linearLayout3;
        addView(linearLayout3);
        addView(this.f32844q);
        b(this.f32843p);
        b(this.f32844q);
        this.f32839l = this.f32841n.getYear() + SecExceptionCode.SEC_ERROR_AVMP;
        this.f32840m = this.f32841n.getMonth();
        this.f32842o = new Date(this.f32839l - 1900, this.f32840m, 1);
        this.signInWhichMonth = getCalendarMonth();
        f();
    }

    /* JADX WARN: Type inference failed for: r10v43 */
    /* JADX WARN: Type inference failed for: r10v44, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r10v49 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void f() {
        TextView textView;
        boolean z12;
        boolean z13;
        int i12;
        int year;
        char c12;
        TextView textView2;
        ?? r12;
        int i13 = 0;
        int i14 = 1;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1754370939")) {
            iSurgeon.surgeon$dispatch("1754370939", new Object[]{this});
            return;
        }
        int day = this.f32842o.getDay();
        int iD = d(this.f32842o.getYear(), this.f32842o.getMonth());
        int i15 = 0;
        int i16 = 1;
        int i17 = 1;
        while (i15 < this.f32833f) {
            int i18 = 0;
            while (i18 < this.f32834g) {
                String[][] strArr = this.f32835h;
                int month = 11;
                if (i15 == 0 && i18 == 0 && day != 0) {
                    if (this.f32842o.getMonth() == 0) {
                        year = this.f32842o.getYear() - i14;
                    } else {
                        year = this.f32842o.getYear();
                        month = this.f32842o.getMonth() - i14;
                    }
                    int iD2 = (d(year, month) - day) + 1;
                    int i19 = 0;
                    while (i19 < day) {
                        int i22 = iD2 + i19;
                        RelativeLayout dateView = getDateView(i13, i19);
                        dateView.setGravity(17);
                        if (dateView.getChildCount() > 0) {
                            textView2 = (TextView) dateView.getChildAt(i13);
                            c12 = 0;
                        } else {
                            c12 = 0;
                            int i23 = (int) (((double) (this.fatherHeight / 6)) * 0.9d);
                            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(i23, i23);
                            textView2 = new TextView(getContext());
                            layoutParams.addRule(13);
                            textView2.setLayoutParams(layoutParams);
                            textView2.setGravity(17);
                            textView2.setBackgroundResource(2131231386);
                            dateView.addView(textView2);
                        }
                        textView2.setText(Integer.toString(i22));
                        textView2.setTextColor(COLOR_TX_OTHER_MONTH_DAY);
                        strArr[c12][i19] = c(new Date(year, month, i22));
                        if (this.f32846s.get(strArr[c12][i19]) != null) {
                            textView2.setBackgroundResource(this.f32846s.get(strArr[c12][i19]).intValue());
                            r12 = 0;
                        } else {
                            r12 = 0;
                            textView2.setBackgroundColor(0);
                        }
                        g(dateView, r12, i19, r12);
                        i19++;
                        i13 = 0;
                    }
                    i18 = day - 1;
                } else {
                    RelativeLayout dateView2 = getDateView(i15, i18);
                    dateView2.setGravity(17);
                    if (dateView2.getChildCount() > 0) {
                        textView = (TextView) dateView2.getChildAt(0);
                    } else {
                        int i24 = dateView2.getLayoutParams().height;
                        int i25 = (int) (((double) (this.fatherHeight / 6)) * 0.9d);
                        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(i25, i25);
                        textView = new TextView(getContext());
                        layoutParams2.addRule(13);
                        textView.setLayoutParams(layoutParams2);
                        textView.setGravity(17);
                        textView.setBackgroundResource(2131231386);
                        dateView2.addView(textView);
                    }
                    if (i16 <= iD) {
                        strArr[i15][i18] = c(new Date(this.f32842o.getYear(), this.f32842o.getMonth(), i16));
                        textView.setText(Integer.toString(i16));
                        if (this.f32841n.getDate() == i16 && this.f32841n.getMonth() == this.f32842o.getMonth() && this.f32841n.getYear() == this.f32842o.getYear()) {
                            int i26 = this.selectRowNow;
                            if (i26 < 0 || (i12 = this.selectColNow) < 0 || (i26 == i15 && i12 == i18)) {
                                this.selectRowNow = i15;
                                this.selectColNow = i18;
                                textView.setBackgroundResource(2131231384);
                                textView.setTextColor(COLOR_SELECT_TEXT);
                            } else {
                                textView.setTextColor(COLOR_CALENDAR_RED);
                            }
                            this.simpleCalendarRow = i15;
                            z13 = true;
                        } else {
                            if (this.selectRowNow == i15 && this.selectColNow == i18 && this.currentCalendar == this.signInWhichCalendar) {
                                textView.setBackgroundResource(2131231384);
                                textView.setTextColor(COLOR_SELECT_TEXT);
                            } else {
                                textView.setTextColor(COLOR_TX_THIS_MONTH_DAY);
                            }
                            z13 = false;
                        }
                        this.f32846s.get(strArr[i15][i18]);
                        g(dateView2, i15, i18, z13);
                        i16++;
                    } else {
                        if (this.f32842o.getMonth() == 11) {
                            strArr[i15][i18] = c(new Date(this.f32842o.getYear() + 1, 0, i17));
                        } else {
                            strArr[i15][i18] = c(new Date(this.f32842o.getYear(), this.f32842o.getMonth() + 1, i17));
                        }
                        textView.setText(Integer.toString(i17));
                        textView.setTextColor(COLOR_TX_OTHER_MONTH_DAY);
                        if (this.f32846s.get(strArr[i15][i18]) != null) {
                            z12 = false;
                        } else {
                            z12 = false;
                            textView.setBackgroundColor(0);
                        }
                        g(dateView2, i15, i18, z12);
                        i17++;
                    }
                    i18++;
                    i13 = 0;
                    i14 = 1;
                }
                i18++;
                i13 = 0;
                i14 = 1;
            }
            i15++;
            i13 = 0;
            i14 = 1;
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void g(RelativeLayout relativeLayout, int i12, int i13, boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "442994593")) {
            iSurgeon.surgeon$dispatch("442994593", new Object[]{this, relativeLayout, Integer.valueOf(i12), Integer.valueOf(i13), Boolean.valueOf(z12)});
            return;
        }
        int childCount = relativeLayout.getChildCount();
        if (this.marksMap.get(this.f32835h[i12][i13]) != null) {
            for (int i14 = 0; i14 < childCount; i14++) {
                if ((relativeLayout.getChildAt(i14) instanceof TextView) && this.selectRowNow == i12 && this.selectColNow == i13) {
                    ((TextView) relativeLayout.getChildAt(i14)).setTextColor(COLOR_SELECT_TEXT);
                }
            }
            int i15 = relativeLayout.getChildAt(0).getLayoutParams().height / 5;
            if (i15 == 0) {
                i15 = 26;
            }
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams.setMargins(0, 0, 0, i15);
            layoutParams.addRule(12);
            layoutParams.addRule(14);
            ImageView imageView = new ImageView(getContext());
            if (this.selectRowNow == i12 && this.selectColNow == i13) {
                imageView.setImageResource(2131231571);
                imageView.setBackgroundResource(2131231571);
            } else {
                imageView.setImageResource(2131231570);
                imageView.setBackgroundResource(2131231570);
            }
            imageView.setLayoutParams(layoutParams);
            relativeLayout.addView(imageView);
        }
    }

    public int getCalendarMonth() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2015792152") ? ((Integer) iSurgeon.surgeon$dispatch("-2015792152", new Object[]{this})).intValue() : this.f32842o.getMonth() + 1;
    }

    public int getCalendarYear() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1905564917") ? ((Integer) iSurgeon.surgeon$dispatch("-1905564917", new Object[]{this})).intValue() : this.f32842o.getYear() + SecExceptionCode.SEC_ERROR_AVMP;
    }

    public RelativeLayout getCurrentSignDateView(int i12, int i13) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "944655358") ? (RelativeLayout) iSurgeon.surgeon$dispatch("944655358", new Object[]{this, Integer.valueOf(i12), Integer.valueOf(i13)}) : (RelativeLayout) ((LinearLayout) ((LinearLayout) this.signInWhichCalendar.getChildAt(1)).getChildAt(i12)).getChildAt(i13);
    }

    public String getDate(int i12, int i13) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1039490811") ? (String) iSurgeon.surgeon$dispatch("1039490811", new Object[]{this, Integer.valueOf(i12), Integer.valueOf(i13)}) : this.f32835h[i12][i13];
    }

    public RelativeLayout getDateView(int i12, int i13) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1590576720") ? (RelativeLayout) iSurgeon.surgeon$dispatch("-1590576720", new Object[]{this, Integer.valueOf(i12), Integer.valueOf(i13)}) : (RelativeLayout) ((LinearLayout) ((LinearLayout) this.currentCalendar.getChildAt(1)).getChildAt(i12)).getChildAt(i13);
    }

    public Map<String, Integer> getDayBgColorMap() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1089236174") ? (Map) iSurgeon.surgeon$dispatch("-1089236174", new Object[]{this}) : this.f32846s;
    }

    public b getOnCalendarClickListener() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "2006087693") ? (b) iSurgeon.surgeon$dispatch("2006087693", new Object[]{this}) : this.f32836i;
    }

    public c getOnCalendarDateChangedListener() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "557381517") ? (c) iSurgeon.surgeon$dispatch("557381517", new Object[]{this}) : this.f32837j;
    }

    public Date getThisday() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1462420094") ? (Date) iSurgeon.surgeon$dispatch("1462420094", new Object[]{this}) : this.f32841n;
    }

    public boolean hasMarked(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1312161615")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1312161615", new Object[]{this, str})).booleanValue();
        }
        return this.marksMap.get(str) != null;
    }

    public int howManyDaysToToday(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "311999294") ? ((Integer) iSurgeon.surgeon$dispatch("311999294", new Object[]{this, str})).intValue() : days(str, c(this.f32841n));
    }

    public boolean isCurrentMonth() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1472106444")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1472106444", new Object[]{this})).booleanValue();
        }
        return this.f32841n.getMonth() + 1 == getCalendarMonth();
    }

    public boolean isSameMonth(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1654546855")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1654546855", new Object[]{this, str})).booleanValue();
        }
        return getCalendarMonth() == Integer.parseInt(str.substring(5, 7));
    }

    public boolean isSignInThisCld() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1555525564")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1555525564", new Object[]{this})).booleanValue();
        }
        return this.signInWhichCalendar == this.currentCalendar;
    }

    public synchronized void lastMonth(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1330449995")) {
            iSurgeon.surgeon$dispatch("-1330449995", new Object[]{this, Boolean.valueOf(z12)});
            return;
        }
        LinearLayout linearLayout = this.currentCalendar;
        LinearLayout linearLayout2 = this.f32843p;
        if (linearLayout == linearLayout2) {
            this.currentCalendar = this.f32844q;
        } else {
            this.currentCalendar = linearLayout2;
        }
        if (z12) {
            setInAnimation(this.f32831d);
            setOutAnimation(this.f32832e);
        } else {
            setInAnimation(null);
            setOutAnimation(null);
        }
        int i12 = this.f32840m;
        if (i12 == 0) {
            this.f32839l--;
            this.f32840m = 11;
        } else {
            this.f32840m = i12 - 1;
        }
        this.f32842o = new Date(this.f32839l - 1900, this.f32840m, 1);
        f();
        showPrevious();
        c cVar = this.f32837j;
        if (cVar != null) {
            cVar.a();
        }
    }

    public synchronized void nextMonth(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1795747336")) {
            iSurgeon.surgeon$dispatch("-1795747336", new Object[]{this, Boolean.valueOf(z12)});
            return;
        }
        LinearLayout linearLayout = this.currentCalendar;
        LinearLayout linearLayout2 = this.f32843p;
        if (linearLayout == linearLayout2) {
            this.currentCalendar = this.f32844q;
        } else {
            this.currentCalendar = linearLayout2;
        }
        if (z12) {
            setInAnimation(this.f32829b);
            setOutAnimation(this.f32830c);
        } else {
            setInAnimation(null);
            setOutAnimation(null);
        }
        int i12 = this.f32840m;
        if (i12 == 11) {
            this.f32839l++;
            this.f32840m = 0;
        } else {
            this.f32840m = i12 + 1;
        }
        this.f32842o = new Date(this.f32839l - 1900, this.f32840m, 1);
        f();
        showNext();
        c cVar = this.f32837j;
        if (cVar != null) {
            cVar.a();
        }
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent motionEvent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2127652857")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("2127652857", new Object[]{this, motionEvent})).booleanValue();
        }
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f12, float f13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "807891034")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("807891034", new Object[]{this, motionEvent, motionEvent2, Float.valueOf(f12), Float.valueOf(f13)})).booleanValue();
        }
        if (!this.f32845r) {
            return false;
        }
        if (motionEvent.getX() - motionEvent2.getX() > 20.0f) {
            if (isCurrentMonth()) {
                return false;
            }
            nextMonth(true);
        } else {
            if (motionEvent.getX() - motionEvent2.getX() >= -20.0f || !isCurrentMonth()) {
                return false;
            }
            lastMonth(true);
        }
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public void onLongPress(MotionEvent motionEvent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2000587882")) {
            iSurgeon.surgeon$dispatch("-2000587882", new Object[]{this, motionEvent});
        }
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f12, float f13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1091450813")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1091450813", new Object[]{this, motionEvent, motionEvent2, Float.valueOf(f12), Float.valueOf(f13)})).booleanValue();
        }
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public void onShowPress(MotionEvent motionEvent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1976031273")) {
            iSurgeon.surgeon$dispatch("-1976031273", new Object[]{this, motionEvent});
        }
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent motionEvent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1328471595")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1328471595", new Object[]{this, motionEvent})).booleanValue();
        }
        return false;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1820805856") ? ((Boolean) iSurgeon.surgeon$dispatch("1820805856", new Object[]{this, motionEvent})).booleanValue() : this.f32828a.onTouchEvent(motionEvent);
    }

    public void removeAllBgColor() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "663779616")) {
            iSurgeon.surgeon$dispatch("663779616", new Object[]{this});
        } else {
            this.f32846s.clear();
            f();
        }
    }

    public void removeAllMarks() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1745462984")) {
            iSurgeon.surgeon$dispatch("-1745462984", new Object[]{this});
        } else {
            this.marksMap.clear();
            f();
        }
    }

    public void removeCalendarDayBgColor(Date date) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2012675938")) {
            iSurgeon.surgeon$dispatch("-2012675938", new Object[]{this, date});
        } else {
            removeCalendarDayBgColor(c(date));
        }
    }

    public void removeMark(Date date) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "139415409")) {
            iSurgeon.surgeon$dispatch("139415409", new Object[]{this, date});
        } else {
            removeMark(c(date));
        }
    }

    public void setCalendarDayBgColor(Date date, int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "247956827")) {
            iSurgeon.surgeon$dispatch("247956827", new Object[]{this, date, Integer.valueOf(i12)});
        } else {
            setCalendarDayBgColor(c(date), i12);
        }
    }

    public void setCalendarDaysBgColor(List<String> list, int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "326043672")) {
            iSurgeon.surgeon$dispatch("326043672", new Object[]{this, list, Integer.valueOf(i12)});
            return;
        }
        for (int i13 = 0; i13 < list.size(); i13++) {
            this.f32846s.put(list.get(i13), Integer.valueOf(i12));
        }
        f();
    }

    public void setDayBgColorMap(Map<String, Integer> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-123884644")) {
            iSurgeon.surgeon$dispatch("-123884644", new Object[]{this, map});
        } else {
            this.f32846s = map;
        }
    }

    public void setFlingAble(boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1965360103")) {
            iSurgeon.surgeon$dispatch("1965360103", new Object[]{this, Boolean.valueOf(z12)});
        } else {
            this.f32845r = z12;
        }
    }

    public void setOnCalendarClickListener(b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1347168269")) {
            iSurgeon.surgeon$dispatch("-1347168269", new Object[]{this, bVar});
        } else {
            this.f32836i = bVar;
        }
    }

    public void setOnCalendarDateChangedListener(c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1150888137")) {
            iSurgeon.surgeon$dispatch("-1150888137", new Object[]{this, cVar});
        } else {
            this.f32837j = cVar;
        }
    }

    public void setThisday(Date date) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1309915770")) {
            iSurgeon.surgeon$dispatch("-1309915770", new Object[]{this, date});
        } else {
            this.f32841n = date;
        }
    }

    public void showCalendar(int i12, int i13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2072191814")) {
            iSurgeon.surgeon$dispatch("2072191814", new Object[]{this, Integer.valueOf(i12), Integer.valueOf(i13)});
            return;
        }
        this.f32839l = i12;
        this.f32840m = i13 - 1;
        this.f32842o = new Date(this.f32839l - 1900, this.f32840m, 1);
        f();
    }

    public void simpleCalendarChangeRow(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1147182540")) {
            iSurgeon.surgeon$dispatch("-1147182540", new Object[]{this, Integer.valueOf(i12)});
            return;
        }
        if (this.f32843p.getChildAt(1) instanceof LinearLayout) {
            LinearLayout linearLayout = (LinearLayout) this.currentCalendar.getChildAt(1);
            int childCount = linearLayout.getChildCount();
            for (int i13 = 0; i13 < childCount; i13++) {
                LinearLayout linearLayout2 = (LinearLayout) linearLayout.getChildAt(i13);
                if (i13 == i12) {
                    linearLayout2.setVisibility(0);
                } else {
                    linearLayout2.setVisibility(8);
                }
            }
        }
        if (this.f32844q.getChildAt(1) instanceof LinearLayout) {
            LinearLayout linearLayout3 = (LinearLayout) this.f32844q.getChildAt(1);
            int childCount2 = linearLayout3.getChildCount();
            for (int i14 = 0; i14 < childCount2; i14++) {
                LinearLayout linearLayout4 = (LinearLayout) linearLayout3.getChildAt(i14);
                if (i14 == i12) {
                    linearLayout4.setVisibility(0);
                } else {
                    linearLayout4.setVisibility(8);
                }
            }
        }
    }

    public void addMark(String str, int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1500674206")) {
            iSurgeon.surgeon$dispatch("1500674206", new Object[]{this, str, Integer.valueOf(i12)});
        } else {
            this.marksMap.put(str, Integer.valueOf(i12));
            f();
        }
    }

    public void removeCalendarDayBgColor(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1223736135")) {
            iSurgeon.surgeon$dispatch("1223736135", new Object[]{this, str});
        } else {
            this.f32846s.remove(str);
            f();
        }
    }

    public void removeMark(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-790716070")) {
            iSurgeon.surgeon$dispatch("-790716070", new Object[]{this, str});
        } else {
            this.marksMap.remove(str);
            f();
        }
    }

    public void setCalendarDayBgColor(String str, int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1093391790")) {
            iSurgeon.surgeon$dispatch("-1093391790", new Object[]{this, str, Integer.valueOf(i12)});
        } else {
            this.f32846s.put(str, Integer.valueOf(i12));
            f();
        }
    }

    public void addMarks(List<String> list, int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "957649750")) {
            iSurgeon.surgeon$dispatch("957649750", new Object[]{this, list, Integer.valueOf(i12)});
            return;
        }
        for (int i13 = 0; i13 < list.size(); i13++) {
            this.marksMap.put(list.get(i13), Integer.valueOf(i12));
        }
        f();
    }

    public void setCalendarDayBgColor(String[] strArr, int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-352639733")) {
            iSurgeon.surgeon$dispatch("-352639733", new Object[]{this, strArr, Integer.valueOf(i12)});
            return;
        }
        for (String str : strArr) {
            this.f32846s.put(str, Integer.valueOf(i12));
        }
        f();
    }

    public void showCalendar() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2022423450")) {
            iSurgeon.surgeon$dispatch("-2022423450", new Object[]{this});
            return;
        }
        Date date = new Date();
        this.f32839l = date.getYear() + SecExceptionCode.SEC_ERROR_AVMP;
        this.f32840m = date.getMonth();
        this.f32842o = new Date(this.f32839l - 1900, this.f32840m, 1);
        f();
    }

    public SignCalendar(Context context) {
        super(context);
        this.f32833f = 6;
        this.f32834g = 7;
        this.f32835h = (String[][]) Array.newInstance((Class<?>) String.class, 6, 7);
        this.f32838k = new String[]{"日", "一", "二", "三", "四", "五", "六"};
        this.f32841n = new Date();
        this.simpleCalendarRow = 0;
        this.fatherHeight = 0;
        this.selectRowNow = -1;
        this.selectColNow = -1;
        this.signInWhichMonth = -1;
        this.f32845r = true;
        this.marksMap = new HashMap();
        this.f32846s = new HashMap();
        e();
    }

    public SignCalendar(Context context, List<String> list, Boolean bool, int i12) {
        super(context);
        this.f32833f = 6;
        this.f32834g = 7;
        this.f32835h = (String[][]) Array.newInstance((Class<?>) String.class, 6, 7);
        this.f32838k = new String[]{"日", "一", "二", "三", "四", "五", "六"};
        this.f32841n = new Date();
        this.simpleCalendarRow = 0;
        this.fatherHeight = 0;
        this.selectRowNow = -1;
        this.selectColNow = -1;
        this.signInWhichMonth = -1;
        this.f32845r = true;
        this.marksMap = new HashMap();
        this.f32846s = new HashMap();
        this.fatherHeight = i12;
        for (int i13 = 0; i13 < list.size(); i13++) {
            try {
                this.marksMap.put(new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date(Long.parseLong(list.get(i13)))), 0);
            } catch (Exception e12) {
                ph.e.i("SignCalendar", a8.a.a("", e12));
            }
        }
        e();
        this.f32843p.getChildAt(0).setVisibility(8);
        this.f32844q.getChildAt(0).setVisibility(8);
        if (bool.booleanValue()) {
            simpleCalendarChangeRow(this.simpleCalendarRow);
        }
    }
}
