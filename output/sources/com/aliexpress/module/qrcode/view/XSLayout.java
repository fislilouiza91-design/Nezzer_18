package com.aliexpress.module.qrcode.view;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.Handler;
import android.util.AttributeSet;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.alipay.mobile.common.rpc.RpcException;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import java.util.HashMap;
import java.util.Locale;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class XSLayout extends FrameLayout implements View.OnClickListener, View.OnTouchListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final int STATE_DRAG = 3;
    public static final int STATE_INIT = 1;
    public static final int STATE_OPEN = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f34911a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @State
    public int f34912b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @State
    public int f34913c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f34914d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f34915e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public b f34916f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f34917g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f34918h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f34919i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f34920j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Animator f34921k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Path f34922l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Paint f34923m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public RectF f34924n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final float[] f34925o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f34926p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final float f34927q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final long f34928r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final a f34929s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @Nullable
    public AnimatorSet f34930t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final Handler f34931u;

    public @interface State {
    }

    public class a extends hg1.e {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public a() {
        }

        @Override // hg1.e
        public final void a() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-584137796")) {
                iSurgeon.surgeon$dispatch("-584137796", new Object[]{this});
            } else {
                XSLayout.access$000(XSLayout.this);
            }
        }
    }

    public interface b {
        void onPullUp(float f12);
    }

    public interface c {
        void onStateChange(int i12);
    }

    public XSLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f34911a = 1;
        this.f34912b = 1;
        this.f34913c = 1;
        this.f34914d = -1;
        this.f34926p = false;
        this.f34928r = System.currentTimeMillis();
        this.f34929s = new a();
        this.f34931u = new Handler();
        this.f34919i = com.aliexpress.service.utils.a.a(context, 125.0f);
        this.f34920j = com.aliexpress.service.utils.a.a(context, 50.0f);
        float fA = com.aliexpress.service.utils.a.a(context, 16.0f);
        this.f34925o = new float[]{fA, fA, fA, fA, 0.0f, 0.0f, 0.0f, 0.0f};
        setOnClickListener(this);
        this.f34927q = ViewConfiguration.get(context).getScaledTouchSlop();
        Paint paint = new Paint(1);
        this.f34923m = paint;
        paint.setColor(-1);
        paint.setStyle(Paint.Style.FILL);
    }

    public static void access$000(XSLayout xSLayout) {
        xSLayout.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1896213919")) {
            iSurgeon.surgeon$dispatch("-1896213919", new Object[]{xSLayout});
            return;
        }
        HashMap map = new HashMap();
        Locale localeC = tg0.i.e().c();
        map.put(CommonConstant.ReqAccessTokenParam.LANGUAGE_LABEL, localeC == null ? "en" : localeC.getLanguage());
        map.put("country", localeC == null ? "US" : localeC.getCountry());
        ke.i.u("Page_CameraScan_insShake", map);
        xSLayout.f34930t = new AnimatorSet();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 100.0f);
        valueAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
        valueAnimatorOfFloat.setDuration(800L);
        valueAnimatorOfFloat.addUpdateListener(new w(xSLayout));
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(100.0f, 0.0f);
        valueAnimatorOfFloat2.setInterpolator(new AccelerateDecelerateInterpolator());
        valueAnimatorOfFloat2.setDuration(800L);
        valueAnimatorOfFloat2.addUpdateListener(new x(xSLayout));
        xSLayout.f34930t.playSequentially(valueAnimatorOfFloat, valueAnimatorOfFloat2);
        xSLayout.f34930t.start();
    }

    public final void a(float f12, @Nullable Integer num) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1637429922")) {
            iSurgeon.surgeon$dispatch("1637429922", new Object[]{this, Float.valueOf(f12), num});
            return;
        }
        Animator animator = this.f34921k;
        if (animator != null && animator.isRunning()) {
            this.f34921k.cancel();
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, (Property<XSLayout, Float>) View.TRANSLATION_Y, getTranslationY(), f12);
        objectAnimatorOfFloat.addListener(new u(this));
        objectAnimatorOfFloat.addListener(new v(this, num));
        objectAnimatorOfFloat.start();
        this.f34921k = objectAnimatorOfFloat;
    }

    public final void b(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1003649924")) {
            iSurgeon.surgeon$dispatch("1003649924", new Object[]{this, Integer.valueOf(i12)});
        } else {
            c(i12, true);
        }
    }

    public final void c(int i12, boolean z12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1048422352")) {
            iSurgeon.surgeon$dispatch("1048422352", new Object[]{this, Integer.valueOf(i12), Boolean.valueOf(z12)});
            return;
        }
        this.f34912b = i12;
        if (i12 != 3) {
            this.f34911a = i12;
        }
        if (z12) {
            if ((i12 == 0 || i12 == 1) && this.f34914d != i12) {
                this.f34914d = i12;
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("currentState", Integer.valueOf(i12));
                jSONObject.put("channelInstance", String.valueOf(this.f34928r));
                throw null;
            }
        }
    }

    public void cancelShake() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "288783739")) {
            iSurgeon.surgeon$dispatch("288783739", new Object[]{this});
        } else {
            this.f34931u.removeCallbacks(this.f34929s);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        Paint paint;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1798692640")) {
            iSurgeon.surgeon$dispatch("1798692640", new Object[]{this, canvas});
            return;
        }
        Path path = this.f34922l;
        if (path == null || (paint = this.f34923m) == null || (this instanceof XSLayoutV2) || (this instanceof HistoryLayout)) {
            super.dispatchDraw(canvas);
            return;
        }
        canvas.drawPath(path, paint);
        int iSave = canvas.save();
        canvas.clipPath(this.f34922l);
        super.dispatchDraw(canvas);
        canvas.restoreToCount(iSave);
    }

    public void fold() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "111008226")) {
            iSurgeon.surgeon$dispatch("111008226", new Object[]{this});
            return;
        }
        b(1);
        float f12 = this.f34917g;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "20339125")) {
            iSurgeon2.surgeon$dispatch("20339125", new Object[]{this, Float.valueOf(f12)});
        } else {
            a(f12, null);
        }
    }

    public long getChannelInstance() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1382958389") ? ((Long) iSurgeon.surgeon$dispatch("1382958389", new Object[]{this})).longValue() : this.f34928r;
    }

    public int getCurrentState() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "473014476") ? ((Integer) iSurgeon.surgeon$dispatch("473014476", new Object[]{this})).intValue() : this.f34911a;
    }

    public boolean isOpen() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1287695091")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1287695091", new Object[]{this})).booleanValue();
        }
        return this.f34912b == 0;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-208927500")) {
            iSurgeon.surgeon$dispatch("-208927500", new Object[]{this, view});
        }
    }

    public void onDestroy() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1636506836")) {
            iSurgeon.surgeon$dispatch("-1636506836", new Object[]{this});
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean zBooleanValue = true;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1750137506")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1750137506", new Object[]{this, motionEvent})).booleanValue();
        }
        cancelShake();
        AnimatorSet animatorSet = this.f34930t;
        if (animatorSet != null && animatorSet.isRunning()) {
            this.f34930t.cancel();
            this.f34930t = null;
        }
        if (this.f34926p) {
            return true;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-469882163")) {
            zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("-469882163", new Object[]{this, motionEvent})).booleanValue();
        } else {
            if (motionEvent.getAction() == 0) {
                this.f34915e = motionEvent.getY();
                this.f34913c = this.f34912b;
            } else if (motionEvent.getAction() == 2) {
                float y12 = motionEvent.getY() - this.f34915e;
                int i12 = this.f34913c;
                float f12 = this.f34927q;
                if ((i12 == 0 && y12 > 0.0f && y12 >= f12) || i12 == 0 || Math.abs(y12) < f12) {
                }
            }
            zBooleanValue = false;
        }
        this.f34926p = zBooleanValue;
        return zBooleanValue;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i12, int i13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "215802280")) {
            iSurgeon.surgeon$dispatch("215802280", new Object[]{this, Integer.valueOf(i12), Integer.valueOf(i13)});
            return;
        }
        super.onMeasure(i12, i13);
        if (this instanceof XSLayoutV2) {
            return;
        }
        if (this.f34918h != getMeasuredHeight()) {
            this.f34918h = getMeasuredHeight();
            int measuredHeight = getMeasuredHeight() - com.aliexpress.service.utils.a.a(getContext(), 125.0f);
            this.f34917g = measuredHeight;
            int i14 = this.f34912b;
            if (i14 == 0) {
                setTranslationY(0.0f);
            } else if (i14 == 1) {
                setTranslationY(measuredHeight);
            }
        }
        Path path = this.f34922l;
        if (path == null) {
            this.f34922l = new Path();
            this.f34924n = new RectF();
        } else {
            path.reset();
        }
        this.f34924n.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        this.f34922l.addRoundRect(this.f34924n, this.f34925o, Path.Direction.CW);
        this.f34922l.close();
    }

    public boolean onTouch(View view, MotionEvent motionEvent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1698080196")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1698080196", new Object[]{this, view, motionEvent})).booleanValue();
        }
        return true;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-443587518")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-443587518", new Object[]{this, motionEvent})).booleanValue();
        }
        super.onTouchEvent(motionEvent);
        return onTouch(motionEvent);
    }

    public void setAdvMoveListener(b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-43882107")) {
            iSurgeon.surgeon$dispatch("-43882107", new Object[]{this, bVar});
        } else {
            this.f34916f = bVar;
        }
    }

    public void setOnStateChangeListener(c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1755483535")) {
            iSurgeon.surgeon$dispatch("1755483535", new Object[]{this, cVar});
        } else if (cVar != null) {
            cVar.onStateChange(this.f34912b);
        }
    }

    public void setStateToInit() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1708094825")) {
            iSurgeon.surgeon$dispatch("1708094825", new Object[]{this});
        } else {
            c(1, false);
            a(this.f34917g, 1);
        }
    }

    public void setStateToNext() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1606836390")) {
            iSurgeon.surgeon$dispatch("1606836390", new Object[]{this});
        }
    }

    @Override // android.view.View
    public void setTranslationY(float f12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-509138877")) {
            iSurgeon.surgeon$dispatch("-509138877", new Object[]{this, Float.valueOf(f12)});
            return;
        }
        if (((int) getTranslationY()) == ((int) f12)) {
            return;
        }
        super.setTranslationY(f12);
        if (this.f34916f != null) {
            AnimatorSet animatorSet = this.f34930t;
            if (animatorSet == null || !animatorSet.isRunning()) {
                int i12 = this.f34917g;
                this.f34916f.onPullUp(((i12 - f12) * 1.0f) / i12);
            }
        }
    }

    public void waitToShake() {
        int i12;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-147936303")) {
            iSurgeon.surgeon$dispatch("-147936303", new Object[]{this});
            return;
        }
        try {
            i12 = Integer.parseInt(zf1.b.a("waitShakeTime", "6000"));
        } catch (Exception unused) {
            i12 = RpcException.ErrorCode.SERVER_SERVICENOTFOUND;
        }
        this.f34931u.postDelayed(this.f34929s, i12);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x008c  */
    /* JADX WARN: Code duplicated, block: B:26:0x0096  */
    /* JADX WARN: Code duplicated, block: B:27:0x009e  */
    /* JADX WARN: Code duplicated, block: B:29:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:31:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:32:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:34:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:35:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:36:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:38:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:40:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:41:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:42:0x00f6  */
    public boolean onTouch(MotionEvent motionEvent) {
        ISurgeon iSurgeon;
        float translationY;
        int i12;
        int translationY2;
        int iIntValue;
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1618532704")) {
            return ((Boolean) iSurgeon2.surgeon$dispatch("1618532704", new Object[]{this, motionEvent})).booleanValue();
        }
        if (motionEvent.getAction() == 0) {
            this.f34913c = this.f34912b;
        }
        b(3);
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f34915e = motionEvent.getY();
        } else if (actionMasked == 1) {
            iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "71033491")) {
                iSurgeon.surgeon$dispatch("71033491", new Object[]{this});
            } else {
                this.f34926p = false;
                translationY = getTranslationY();
                if (this.f34913c == 0) {
                    translationY2 = (int) getTranslationY();
                    if (translationY2 == 0) {
                        b(0);
                    } else if (translationY2 <= this.f34920j) {
                        a(0.0f, 0);
                        c(0, false);
                    } else {
                        a(this.f34917g, 1);
                        c(1, false);
                    }
                } else {
                    i12 = (int) (translationY - this.f34917g);
                    if (i12 < 0) {
                        b(1);
                    } else if (i12 <= (-this.f34919i)) {
                        c(0, false);
                        a(0.0f, 0);
                    } else {
                        c(1, false);
                        a(this.f34917g, 1);
                    }
                }
            }
        } else if (actionMasked == 2) {
            float y12 = motionEvent.getY();
            float translationY3 = getTranslationY() + ((int) ((y12 - this.f34915e) * 0.8f));
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "891712829")) {
                iIntValue = ((Integer) iSurgeon3.surgeon$dispatch("891712829", new Object[]{this, Float.valueOf(translationY3)})).intValue();
            } else {
                int translationY4 = (int) getTranslationY();
                float f12 = this.f34917g;
                if (translationY3 <= f12) {
                    f12 = translationY4;
                }
                iIntValue = (int) (f12 - translationY4);
            }
            float f13 = iIntValue;
            this.f34915e = y12 - f13;
            setTranslationY(getTranslationY() + f13);
        } else if (actionMasked == 3) {
            iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "71033491")) {
                iSurgeon.surgeon$dispatch("71033491", new Object[]{this});
            } else {
                this.f34926p = false;
                translationY = getTranslationY();
                if (this.f34913c == 0) {
                    translationY2 = (int) getTranslationY();
                    if (translationY2 == 0) {
                        b(0);
                    } else if (translationY2 <= this.f34920j) {
                        a(0.0f, 0);
                        c(0, false);
                    } else {
                        a(this.f34917g, 1);
                        c(1, false);
                    }
                } else {
                    i12 = (int) (translationY - this.f34917g);
                    if (i12 < 0) {
                        b(1);
                    } else if (i12 <= (-this.f34919i)) {
                        c(0, false);
                        a(0.0f, 0);
                    } else {
                        c(1, false);
                        a(this.f34917g, 1);
                    }
                }
            }
        }
        return true;
    }
}
