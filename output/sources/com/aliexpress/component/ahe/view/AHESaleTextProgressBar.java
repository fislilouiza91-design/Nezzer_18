package com.aliexpress.component.ahe.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import androidx.core.app.q;
import com.alibaba.aliexpress.painter.image.request.RequestParams;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Locale;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class AHESaleTextProgressBar extends View {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    public static final int LAYOUT_MODE_NORMAL = 0;
    public static final int LAYOUT_MODE_R2L = 1;
    public static final int STATUS_COMPLETE = 2;
    public static final int STATUS_ING = 1;
    public static final int STATUS_INIT = 0;
    public static final String TAG = "AHESaleTextProgressBar";
    public static final int VISIBLE = 0;
    public int A;
    public final a B;
    public int C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f25473a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f25474b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f25475c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f25476d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f25477e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f25478f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f25479g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f25480h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f25481i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f25482j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f25483k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f25484l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final float f25485m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public String f25486n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final boolean f25487o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Paint f25488p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final Paint f25489q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final Paint f25490r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final RectF f25491s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final Rect f25492t;
    public float totalAnimDuration;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f25493u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f25494v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f25495w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public Bitmap f25496x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public String f25497y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public Bitmap f25498z;

    public class a extends Handler {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: com.aliexpress.component.ahe.view.AHESaleTextProgressBar$a$a, reason: collision with other inner class name */
        public class RunnableC0216a implements Runnable {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public RunnableC0216a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "79804995")) {
                    iSurgeon.surgeon$dispatch("79804995", new Object[]{this});
                } else {
                    AHESaleTextProgressBar.this.d();
                }
            }
        }

        public a() {
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-758719467")) {
                iSurgeon.surgeon$dispatch("-758719467", new Object[]{this, message});
                return;
            }
            super.handleMessage(message);
            AHESaleTextProgressBar aHESaleTextProgressBar = AHESaleTextProgressBar.this;
            if (aHESaleTextProgressBar.C == 0 || message.arg1 > aHESaleTextProgressBar.C) {
                return;
            }
            aHESaleTextProgressBar.setProgress(message.arg1);
            aHESaleTextProgressBar.B.post(new RunnableC0216a());
        }
    }

    public AHESaleTextProgressBar(Context context) {
        this(context, null);
    }

    private void setRectF(int i12) {
        RectF rectF = this.f25491s;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-76693396")) {
            iSurgeon.surgeon$dispatch("-76693396", new Object[]{this, Integer.valueOf(i12)});
            return;
        }
        int i13 = this.f25473a;
        if (i13 == 0) {
            rectF.left = getPaddingLeft();
            rectF.top = getPaddingTop();
            rectF.right = i12 - getPaddingRight();
            rectF.bottom = this.f25493u - getPaddingBottom();
            return;
        }
        if (i13 == 1) {
            rectF.left = i12 - getPaddingRight();
            rectF.top = getPaddingTop();
            rectF.right = getPaddingLeft();
            rectF.bottom = this.f25493u - getPaddingBottom();
        }
    }

    public final void a(Canvas canvas, int i12, int i13, Paint paint) {
        RectF rectF = this.f25491s;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "334068056")) {
            iSurgeon.surgeon$dispatch("334068056", new Object[]{this, canvas, 0, Integer.valueOf(i12), Integer.valueOf(i13), paint});
            return;
        }
        paint.setColor(i13);
        canvas.save();
        int i14 = this.f25473a;
        if (i14 == 0) {
            rectF.left = 0;
            rectF.right = i12;
        } else if (i14 == 1) {
            rectF.left = getWidth();
            rectF.right = getWidth() - i12;
        }
        float f12 = this.f25494v;
        canvas.drawRoundRect(rectF, f12, f12, paint);
        canvas.restore();
    }

    public void animToProgress(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "340689029")) {
            iSurgeon.surgeon$dispatch("340689029", new Object[]{this, Integer.valueOf(i12)});
            return;
        }
        this.A = (int) (this.totalAnimDuration / i12);
        StringBuilder sbA = q.a(i12, " targetProgress = ", ", drawGap = ");
        sbA.append(this.A);
        ph.e.j("progressbar", sbA.toString());
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-2118934992")) {
            iSurgeon2.surgeon$dispatch("-2118934992", new Object[]{this, Integer.valueOf(i12)});
            return;
        }
        this.C = i12;
        if (i12 > this.f25481i) {
            d();
        }
    }

    public final void b(Canvas canvas, int i12, int i13, int i14, String str, Paint paint) {
        Rect rect = this.f25492t;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-296855581")) {
            iSurgeon.surgeon$dispatch("-296855581", new Object[]{this, canvas, Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14), str, paint});
            return;
        }
        paint.setColor(i12);
        canvas.save();
        int i15 = this.f25473a;
        if (i15 == 0) {
            canvas.clipRect(i13, 0, i14, getMeasuredHeight());
            canvas.drawText(str, this.f25494v, (rect.height() / 2) + (getHeight() / 2), paint);
        } else if (i15 == 1) {
            canvas.clipRect(getWidth() - i13, 0, getWidth() - i14, getMeasuredHeight());
            canvas.drawText(str, (getWidth() - rect.width()) - this.f25494v, (rect.height() / 2) + (getHeight() / 2), paint);
        }
        canvas.restore();
    }

    public final Bitmap c() {
        Bitmap bitmap;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2038982925")) {
            return (Bitmap) iSurgeon.surgeon$dispatch("-2038982925", new Object[]{this});
        }
        if (!TextUtils.isEmpty(this.f25497y) && (bitmap = this.f25498z) != null && !bitmap.isRecycled()) {
            return this.f25498z;
        }
        if (this.f25496x == null) {
            if (this.f25473a == 0) {
                this.f25496x = BitmapFactory.decodeResource(getResources(), 2131231854);
            } else {
                this.f25496x = BitmapFactory.decodeResource(getResources(), 2131231855);
            }
        }
        return this.f25496x;
    }

    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-10573954")) {
            iSurgeon.surgeon$dispatch("-10573954", new Object[]{this});
            return;
        }
        a aVar = this.B;
        Message messageObtainMessage = aVar.obtainMessage();
        int i12 = this.f25481i + 1;
        this.f25481i = i12;
        messageObtainMessage.arg1 = i12;
        aVar.sendMessageDelayed(messageObtainMessage, this.A);
    }

    public Bitmap getProgressBitmap(Bitmap bitmap, int i12, int i13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1898415573")) {
            return (Bitmap) iSurgeon.surgeon$dispatch("-1898415573", new Object[]{this, bitmap, Integer.valueOf(i12), Integer.valueOf(i13)});
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i12, i13, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint();
        new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight());
        Rect rect = new Rect(0, 0, bitmapCreateBitmap.getWidth(), bitmapCreateBitmap.getHeight());
        RectF rectF = new RectF(0.0f, 0.0f, bitmapCreateBitmap.getWidth(), bitmapCreateBitmap.getHeight());
        if (this.f25473a == 0) {
            new Rect(0, 0, bitmapCreateBitmap.getWidth(), bitmapCreateBitmap.getHeight());
            new RectF(0.0f, 0.0f, bitmapCreateBitmap.getWidth(), bitmapCreateBitmap.getHeight());
        } else {
            new Rect(0, 0, bitmapCreateBitmap.getWidth(), bitmapCreateBitmap.getHeight());
            new RectF(0.0f, 0.0f, bitmapCreateBitmap.getWidth(), bitmapCreateBitmap.getHeight());
        }
        paint.setAntiAlias(true);
        canvas.drawARGB(0, 0, 0, 0);
        paint.setColor(-12434878);
        float f12 = this.f25493u / 2;
        canvas.drawRoundRect(rectF, f12, f12, paint);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        canvas.drawBitmap(bitmap, (Rect) null, rect, paint);
        return bitmapCreateBitmap;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        Paint paint = this.f25490r;
        Paint paint2 = this.f25488p;
        Paint paint3 = this.f25489q;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1440640241")) {
            iSurgeon.surgeon$dispatch("1440640241", new Object[]{this, canvas});
            return;
        }
        super.onDraw(canvas);
        int i12 = this.f25481i;
        if (i12 <= 0) {
            this.f25495w = 0;
        } else if (i12 >= this.f25480h) {
            this.f25495w = 2;
        } else {
            this.f25495w = 1;
        }
        int width = (int) ((i12 / this.f25480h) * getWidth());
        if (width >= getWidth()) {
            width = getWidth();
        }
        int i13 = this.f25495w;
        if (i13 == 1) {
            a(canvas, getWidth(), this.f25483k, paint);
            ISurgeon iSurgeon2 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon2, "-376231793")) {
                iSurgeon2.surgeon$dispatch("-376231793", new Object[]{this, canvas, Integer.valueOf(width)});
            } else {
                a(canvas, width, this.f25482j, paint3);
            }
            try {
                Bitmap progressBitmap = getProgressBitmap(c(), width, this.f25493u);
                if (this.f25473a == 0) {
                    canvas.drawBitmap(progressBitmap, 0.0f, 0.0f, paint3);
                } else {
                    canvas.drawBitmap(progressBitmap, getWidth() - width, 0.0f, paint3);
                }
            } catch (OutOfMemoryError e12) {
                e12.printStackTrace();
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        } else if (i13 == 0) {
            a(canvas, getWidth(), this.f25483k, paint3);
        } else {
            a(canvas, getWidth(), this.f25483k, paint);
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-376231793")) {
                iSurgeon3.surgeon$dispatch("-376231793", new Object[]{this, canvas, Integer.valueOf(width)});
            } else {
                a(canvas, width, this.f25482j, paint3);
            }
            try {
                canvas.drawBitmap(getProgressBitmap(c(), width, this.f25493u), 0.0f, 0.0f, paint3);
            } catch (OutOfMemoryError e13) {
                e13.printStackTrace();
            } catch (Throwable th3) {
                th3.printStackTrace();
            }
        }
        ISurgeon iSurgeon4 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon4, "-642401985")) {
            iSurgeon4.surgeon$dispatch("-642401985", new Object[]{this, canvas});
            return;
        }
        if (this.f25487o) {
            int i14 = this.f25495w;
            if (i14 != 1) {
                if (i14 != 2) {
                    paint2.setColor(this.f25482j);
                } else {
                    paint2.setColor(-1);
                }
            }
            String str = this.f25486n;
            paint2.getTextBounds(str, 0, str.length(), this.f25492t);
            ISurgeon iSurgeon5 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon5, "-369764371")) {
                iSurgeon5.surgeon$dispatch("-369764371", new Object[]{this, canvas});
            } else {
                b(canvas, -1, this.f25494v, (int) ((this.f25481i / this.f25480h) * getWidth()), this.f25486n, this.f25488p);
            }
            ISurgeon iSurgeon6 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon6, "483049547")) {
                iSurgeon6.surgeon$dispatch("483049547", new Object[]{this, canvas});
            } else {
                b(canvas, this.f25476d, (int) ((this.f25481i / this.f25480h) * getWidth()), getWidth() + this.f25494v, this.f25486n, this.f25488p);
            }
        }
    }

    @Override // android.view.View
    public void onMeasure(int i12, int i13) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-336201068")) {
            iSurgeon.surgeon$dispatch("-336201068", new Object[]{this, Integer.valueOf(i12), Integer.valueOf(i13)});
            return;
        }
        int mode = View.MeasureSpec.getMode(i12);
        int size = View.MeasureSpec.getSize(i12);
        int mode2 = View.MeasureSpec.getMode(i13);
        int size2 = View.MeasureSpec.getSize(i13);
        int i14 = this.f25478f;
        if (mode != 1073741824) {
            size = this.f25479g + i14;
        }
        if (mode2 == 1073741824) {
            this.f25493u = size2;
        } else {
            this.f25493u = i14;
        }
        this.f25494v = this.f25493u / 2;
        setRectF(size);
        setMeasuredDimension(size, this.f25493u);
    }

    public void reset() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1321669276")) {
            iSurgeon.surgeon$dispatch("-1321669276", new Object[]{this});
            return;
        }
        this.f25481i = 0;
        this.f25495w = 0;
        invalidate();
    }

    public void setBgTextColor(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2077587333")) {
            iSurgeon.surgeon$dispatch("-2077587333", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.f25476d = i12;
        }
    }

    public void setMaxProgress(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1632456891")) {
            iSurgeon.surgeon$dispatch("1632456891", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.f25480h = i12;
        }
    }

    public void setProgress(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "911680511")) {
            iSurgeon.surgeon$dispatch("911680511", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.f25481i = i12;
            invalidate();
        }
    }

    public void setProgressBgColor(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1797133765")) {
            iSurgeon.surgeon$dispatch("-1797133765", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.f25483k = i12;
            this.f25490r.setColor(i12);
        }
    }

    public void setProgressColor(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1397536576")) {
            iSurgeon.surgeon$dispatch("-1397536576", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.f25482j = i12;
            this.f25489q.setColor(i12);
        }
    }

    public void setProgressImageUrl(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2049127322")) {
            iSurgeon.surgeon$dispatch("2049127322", new Object[]{this, str});
            return;
        }
        if (TextUtils.equals(str, this.f25497y)) {
            return;
        }
        this.f25497y = str;
        if (TextUtils.isEmpty(str)) {
            this.f25498z = null;
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "513607242")) {
            iSurgeon2.surgeon$dispatch("513607242", new Object[]{this, str});
        } else {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            te.g.n().q(new i(this, str), RequestParams.p().O0(str).e(true));
        }
    }

    public void setText(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-608371890")) {
            iSurgeon.surgeon$dispatch("-608371890", new Object[]{this, str});
        } else {
            this.f25486n = str;
        }
    }

    public void setTextColor(int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-277236800")) {
            iSurgeon.surgeon$dispatch("-277236800", new Object[]{this, Integer.valueOf(i12)});
        } else {
            this.f25484l = i12;
            this.f25488p.setColor(i12);
        }
    }

    public AHESaleTextProgressBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public AHESaleTextProgressBar(Context context, AttributeSet attributeSet, int i12) {
        super(context, attributeSet, i12);
        this.f25473a = 0;
        this.f25474b = Color.parseColor("#FF6600");
        this.f25475c = Color.parseColor("#F2F2F2");
        this.f25476d = Color.parseColor("#FF6600");
        this.f25477e = (int) TypedValue.applyDimension(2, 10.0f, getResources().getDisplayMetrics());
        this.f25478f = (int) TypedValue.applyDimension(1, 20.0f, getResources().getDisplayMetrics());
        this.f25479g = (int) TypedValue.applyDimension(1, 40.0f, getResources().getDisplayMetrics());
        this.f25480h = 100;
        this.f25481i = 0;
        this.f25486n = "";
        this.totalAnimDuration = 700.0f;
        this.A = 10;
        this.B = new a();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1650821994")) {
            iSurgeon.surgeon$dispatch("-1650821994", new Object[]{this, attributeSet, Integer.valueOf(i12)});
        } else {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, com.aliexpress.app.d.K3, i12, 0);
            for (int i13 = 0; i13 < typedArrayObtainStyledAttributes.getIndexCount(); i13++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i13);
                if (index == 1) {
                    this.f25480h = typedArrayObtainStyledAttributes.getInteger(index, this.f25480h);
                } else {
                    int i14 = this.f25474b;
                    if (index == 2) {
                        this.f25482j = typedArrayObtainStyledAttributes.getColor(index, i14);
                    } else if (index == 6) {
                        this.f25483k = typedArrayObtainStyledAttributes.getColor(index, this.f25475c);
                    } else if (index == 3) {
                        this.f25484l = typedArrayObtainStyledAttributes.getColor(index, i14);
                    } else if (index == 4) {
                        this.f25485m = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f25477e);
                    } else if (index == 5) {
                        this.f25487o = typedArrayObtainStyledAttributes.getInteger(index, 0) == 0;
                    } else if (index == 0) {
                        int integer = typedArrayObtainStyledAttributes.getInteger(index, this.f25481i);
                        if (integer <= 0) {
                            this.f25495w = 0;
                        } else {
                            int i15 = this.f25480h;
                            if (integer < i15) {
                                this.f25481i = integer;
                            } else {
                                this.f25481i = i15;
                            }
                        }
                    }
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "482459173")) {
            iSurgeon2.surgeon$dispatch("482459173", new Object[]{this});
        } else {
            int i16 = this.f25474b;
            this.f25482j = i16;
            this.f25483k = this.f25475c;
            this.f25484l = i16;
            this.f25485m = this.f25477e;
            this.f25487o = true;
            Paint paint = new Paint();
            this.f25488p = paint;
            paint.setTextSize(this.f25485m);
            this.f25488p.setAntiAlias(true);
            this.f25488p.setColor(this.f25484l);
            this.f25488p.setFakeBoldText(true);
            this.f25492t = new Rect();
            Paint paint2 = new Paint();
            this.f25489q = paint2;
            paint2.setColor(this.f25482j);
            this.f25489q.setStrokeWidth(this.f25493u);
            Paint paint3 = this.f25489q;
            Paint.Style style = Paint.Style.FILL;
            paint3.setStyle(style);
            this.f25489q.setAntiAlias(true);
            this.f25491s = new RectF();
            Paint paint4 = new Paint();
            this.f25490r = paint4;
            paint4.setColor(this.f25483k);
            this.f25490r.setStrokeWidth(this.f25493u);
            this.f25490r.setStyle(style);
            this.f25490r.setAntiAlias(true);
        }
        this.f25495w = 0;
        this.f25481i = 0;
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "-1248596937") ? ((Boolean) iSurgeon3.surgeon$dispatch("-1248596937", new Object[0])).booleanValue() : ((com.aidc.immortal.a.f8351a.getApplicationInfo().flags & 4194304) == 4194304) && (TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 1)) {
            this.f25473a = 1;
        } else {
            this.f25473a = 0;
        }
    }
}
