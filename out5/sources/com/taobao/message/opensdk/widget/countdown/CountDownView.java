package com.taobao.message.opensdk.widget.countdown;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.d;
import com.google.android.material.textview.MaterialTextView;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class CountDownView extends MaterialTextView {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private static final int[] FINISHED_STATE_SET;
    private static final Class<?>[] TIME_CONVERTER_CONSTRUCTOR_SIGNATURE;
    private static final int[] WARNING_STATE_SET;
    private TimeConverter mConverter;
    private final ViewCountDownTimer mCountDownTimer;
    private boolean mFinished;
    private boolean mStarted;
    private boolean mWarning;
    private long mWarningThreshold;

    public static class ViewCountDownTimer extends CountDownTimer {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;
        private final WeakReference<CountDownView> mView;

        public ViewCountDownTimer(CountDownView countDownView, long j, long j2) {
            super(j, j2);
            this.mView = new WeakReference<>(countDownView);
        }

        @Override // com.taobao.message.opensdk.widget.countdown.CountDownTimer
        public void onFinish() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1223896932")) {
                iSurgeon.surgeon$dispatch("-1223896932", new Object[]{this});
                return;
            }
            CountDownView countDownView = this.mView.get();
            if (countDownView != null) {
                countDownView.onFinish();
            }
        }

        @Override // com.taobao.message.opensdk.widget.countdown.CountDownTimer
        public void onTick(long j) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1461312306")) {
                iSurgeon.surgeon$dispatch("1461312306", new Object[]{this, Long.valueOf(j)});
                return;
            }
            CountDownView countDownView = this.mView.get();
            if (countDownView != null) {
                countDownView.onTick(j);
            }
        }
    }

    static {
        Class<?> cls = Integer.TYPE;
        TIME_CONVERTER_CONSTRUCTOR_SIGNATURE = new Class[]{Context.class, AttributeSet.class, cls, cls};
        FINISHED_STATE_SET = new int[]{2130970315};
        WARNING_STATE_SET = new int[]{2130970321};
    }

    public CountDownView(@NonNull Context context) {
        this(context, null);
    }

    private void createConverter(Context context, String str, AttributeSet attributeSet, int i, int i2) {
        Constructor constructor;
        Object[] objArr;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-319778267")) {
            iSurgeon.surgeon$dispatch("-319778267", new Object[]{this, context, str, attributeSet, Integer.valueOf(i), Integer.valueOf(i2)});
            return;
        }
        if (str != null) {
            String strTrim = str.trim();
            if (strTrim.isEmpty()) {
                return;
            }
            String fullClassName = getFullClassName(context, strTrim);
            try {
                Class<? extends U> clsAsSubclass = Class.forName(fullClassName, false, isInEditMode() ? getClass().getClassLoader() : context.getClassLoader()).asSubclass(TimeConverter.class);
                try {
                    constructor = clsAsSubclass.getConstructor(TIME_CONVERTER_CONSTRUCTOR_SIGNATURE);
                    objArr = new Object[]{context, attributeSet, Integer.valueOf(i), Integer.valueOf(i2)};
                } catch (NoSuchMethodException e) {
                    try {
                        constructor = clsAsSubclass.getConstructor(new Class[0]);
                        objArr = null;
                    } catch (NoSuchMethodException e2) {
                        e2.initCause(e);
                        throw new IllegalStateException(attributeSet.getPositionDescription() + ": Error creating TimeConverter " + fullClassName, e2);
                    }
                }
                constructor.setAccessible(true);
                setConverter((TimeConverter) constructor.newInstance(objArr));
            } catch (ClassCastException e3) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Class is not a TimeConverter " + fullClassName, e3);
            } catch (ClassNotFoundException e4) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Unable to find TimeConverter " + fullClassName, e4);
            } catch (IllegalAccessException e5) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Cannot access non-public constructor " + fullClassName, e5);
            } catch (InstantiationException e6) {
                e = e6;
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Could not instantiate the TimeConverter: " + fullClassName, e);
            } catch (InvocationTargetException e7) {
                e = e7;
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Could not instantiate the TimeConverter: " + fullClassName, e);
            }
        }
    }

    private String getFullClassName(Context context, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1390926413")) {
            return (String) iSurgeon.surgeon$dispatch("1390926413", new Object[]{this, context, str});
        }
        if (str.charAt(0) == '.') {
            return context.getPackageName() + str;
        }
        if (str.contains(".")) {
            return str;
        }
        return RecyclerView.class.getPackage().getName() + '.' + str;
    }

    private void setFinished(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1119708581")) {
            iSurgeon.surgeon$dispatch("-1119708581", new Object[]{this, Boolean.valueOf(z)});
        } else if (this.mFinished != z) {
            this.mFinished = z;
            refreshDrawableState();
        }
    }

    private void setWarning(boolean z, boolean z2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2117172099")) {
            iSurgeon.surgeon$dispatch("2117172099", new Object[]{this, Boolean.valueOf(z), Boolean.valueOf(z2)});
        } else if (this.mWarning != z) {
            this.mWarning = z;
            if (z2) {
                refreshDrawableState();
            }
        }
    }

    private void startInner() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-777628343")) {
            iSurgeon.surgeon$dispatch("-777628343", new Object[]{this});
        } else if (isAttachedToWindow()) {
            this.mCountDownTimer.start();
        }
    }

    private void stopInner() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1509484263")) {
            iSurgeon.surgeon$dispatch("-1509484263", new Object[]{this});
        } else {
            this.mCountDownTimer.cancel();
        }
    }

    public TimeConverter getConverter() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1642674126") ? (TimeConverter) iSurgeon.surgeon$dispatch("1642674126", new Object[]{this}) : this.mConverter;
    }

    public boolean isFinished() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1360440411") ? ((Boolean) iSurgeon.surgeon$dispatch("-1360440411", new Object[]{this})).booleanValue() : this.mFinished;
    }

    public boolean isWarning() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-934372161") ? ((Boolean) iSurgeon.surgeon$dispatch("-934372161", new Object[]{this})).booleanValue() : this.mWarning;
    }

    public void onAttachedToWindow() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1863607793")) {
            iSurgeon.surgeon$dispatch("-1863607793", new Object[]{this});
            return;
        }
        super/*android.widget.TextView*/.onAttachedToWindow();
        if (this.mStarted) {
            startInner();
        }
    }

    public int[] onCreateDrawableState(int i) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "409729142")) {
            return (int[]) iSurgeon.surgeon$dispatch("409729142", new Object[]{this, Integer.valueOf(i)});
        }
        int[] iArrOnCreateDrawableState = super/*android.widget.TextView*/.onCreateDrawableState(i + 1);
        if (isFinished()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, FINISHED_STATE_SET);
            return iArrOnCreateDrawableState;
        }
        if (isWarning()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, WARNING_STATE_SET);
        }
        return iArrOnCreateDrawableState;
    }

    public void onDetachedFromWindow() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-835278478")) {
            iSurgeon.surgeon$dispatch("-835278478", new Object[]{this});
            return;
        }
        super/*android.widget.TextView*/.onDetachedFromWindow();
        if (this.mStarted) {
            stopInner();
        }
    }

    public void onFinish() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "398254667")) {
            iSurgeon.surgeon$dispatch("398254667", new Object[]{this});
        } else {
            this.mStarted = false;
            onTick(0L);
        }
    }

    public void onTick(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-564570205")) {
            iSurgeon.surgeon$dispatch("-564570205", new Object[]{this, Long.valueOf(j)});
            return;
        }
        if (j <= 0) {
            setWarning(false, false);
            setFinished(true);
        } else {
            long j2 = this.mWarningThreshold;
            if (j2 > 0 && j <= j2) {
                setWarning(true, true);
            }
        }
        TimeConverter timeConverter = this.mConverter;
        if (timeConverter != null) {
            setText(timeConverter.converter(j, this.mWarning, this.mFinished));
        } else {
            setText(String.valueOf(j));
        }
    }

    public void onVisibilityAggregated(boolean z) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1351441843")) {
            iSurgeon.surgeon$dispatch("-1351441843", new Object[]{this, Boolean.valueOf(z)});
            return;
        }
        super/*android.widget.TextView*/.onVisibilityAggregated(z);
        if (this.mStarted) {
            if (z) {
                startInner();
            } else {
                stopInner();
            }
        }
    }

    public void setConverter(TimeConverter timeConverter) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1347892556")) {
            iSurgeon.surgeon$dispatch("1347892556", new Object[]{this, timeConverter});
        } else {
            this.mConverter = timeConverter;
        }
    }

    public void setEndTime(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "813968909")) {
            iSurgeon.surgeon$dispatch("813968909", new Object[]{this, Long.valueOf(j)});
        } else {
            setMillisInFuture(j - System.currentTimeMillis());
        }
    }

    public void setMillisInFuture(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2064025593")) {
            iSurgeon.surgeon$dispatch("-2064025593", new Object[]{this, Long.valueOf(j)});
        } else {
            this.mCountDownTimer.setMillisInFuture(j);
        }
    }

    public void setWarningThreshold(long j) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-883093112")) {
            iSurgeon.surgeon$dispatch("-883093112", new Object[]{this, Long.valueOf(j)});
        } else {
            this.mWarningThreshold = j;
        }
    }

    public void start() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2142542187")) {
            iSurgeon.surgeon$dispatch("2142542187", new Object[]{this});
        } else {
            if (this.mStarted) {
                return;
            }
            setWarning(false, false);
            setFinished(false);
            this.mStarted = true;
            startInner();
        }
    }

    public void stop() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1883026331")) {
            iSurgeon.surgeon$dispatch("1883026331", new Object[]{this});
        } else if (this.mStarted) {
            this.mStarted = false;
            stopInner();
        }
    }

    public static abstract class TimeConverter {
        private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
        private static final String DEFAULT_TIME_FORMAT = "%dd: %02dh: %02dm: %02ds";
        protected String timeFormat;

        public TimeConverter() {
            this.timeFormat = DEFAULT_TIME_FORMAT;
        }

        public abstract CharSequence converter(long j, boolean z, boolean z2);

        public void setTimeFormat(String str) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1624640000")) {
                iSurgeon.surgeon$dispatch("1624640000", new Object[]{this, str});
            } else {
                this.timeFormat = str;
            }
        }

        public TimeConverter(@NonNull Context context, @Nullable AttributeSet attributeSet, int i, int i2) {
            this.timeFormat = DEFAULT_TIME_FORMAT;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, d.o0, i, i2);
            if (typedArrayObtainStyledAttributes.hasValue(5)) {
                this.timeFormat = typedArrayObtainStyledAttributes.getString(5);
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public CountDownView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.textViewStyle);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CountDownView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, d.o0, i, 0);
        long j = typedArrayObtainStyledAttributes.getInt(3, 0);
        long j2 = typedArrayObtainStyledAttributes.getInt(2, 1000);
        if (typedArrayObtainStyledAttributes.hasValue(4)) {
            createConverter(getContext(), typedArrayObtainStyledAttributes.getString(4), attributeSet, i, 0);
        } else {
            this.mConverter = new DefaultTimeConverter(getContext(), attributeSet, i, 0);
        }
        this.mWarningThreshold = typedArrayObtainStyledAttributes.getInt(6, 0);
        typedArrayObtainStyledAttributes.recycle();
        this.mCountDownTimer = new ViewCountDownTimer(this, j, Math.max(1L, j2));
        onTick(j);
    }
}
