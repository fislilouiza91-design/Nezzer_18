package i6;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import androidx.annotation.Nullable;
import com.ahe.android.hybridengine.widget.AHEWidgetNode;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    public class a implements ValueAnimator.AnimatorUpdateListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ float f13975a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ float f13976b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ View f13977c;

        public a(View view, float f10, float f11) {
            this.f13975a = f10;
            this.f13976b = f11;
            this.f13977c = view;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "354140752")) {
                iSurgeon.surgeon$dispatch("354140752", new Object[]{this, valueAnimator});
                return;
            }
            try {
                float f10 = this.f13975a;
                this.f13977c.setAlpha(((this.f13976b - f10) * ((Float) valueAnimator.getAnimatedValue()).floatValue()) + f10);
            } catch (Exception unused) {
            }
        }
    }

    public class b implements Animator.AnimatorListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ View f13978a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ float f13979b;

        public b(View view, float f10) {
            this.f13978a = view;
            this.f13979b = f10;
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1634133391")) {
                iSurgeon.surgeon$dispatch("-1634133391", new Object[]{this, animator});
            } else {
                this.f13978a.setAlpha(this.f13979b);
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1633066590")) {
                iSurgeon.surgeon$dispatch("1633066590", new Object[]{this, animator});
            } else {
                this.f13978a.setAlpha(this.f13979b);
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(Animator animator) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "679442224")) {
                iSurgeon.surgeon$dispatch("679442224", new Object[]{this, animator});
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "269528119")) {
                iSurgeon.surgeon$dispatch("269528119", new Object[]{this, animator});
            }
        }
    }

    /* JADX INFO: renamed from: i6.c$c, reason: collision with other inner class name */
    public class C0138c implements ValueAnimator.AnimatorUpdateListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f13980a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f13981b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ View f13982c;

        public C0138c(int i10, int i11, View view) {
            this.f13980a = i10;
            this.f13981b = i11;
            this.f13982c = view;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            int i10 = this.f13981b;
            int i11 = this.f13980a;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "394815502")) {
                iSurgeon.surgeon$dispatch("394815502", new Object[]{this, valueAnimator});
                return;
            }
            try {
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (fFloatValue == 0.0f) {
                    return;
                }
                int iRed = Color.red(i11);
                int iGreen = Color.green(i11);
                int iBlue = Color.blue(i11);
                int iAlpha = Color.alpha(i11);
                this.f13982c.setBackgroundColor(Color.argb((int) (((Color.alpha(i10) - iAlpha) * fFloatValue) + iAlpha), (int) (((Color.red(i10) - iRed) * fFloatValue) + iRed), (int) (((Color.green(i10) - iGreen) * fFloatValue) + iGreen), (int) (((Color.blue(i10) - iBlue) * fFloatValue) + iBlue)));
            } catch (Exception unused) {
            }
        }
    }

    public class d implements Animator.AnimatorListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ View f13983a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f13984b;

        public d(View view, int i10) {
            this.f13983a = view;
            this.f13984b = i10;
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "632247795")) {
                iSurgeon.surgeon$dispatch("632247795", new Object[]{this, animator});
            } else {
                this.f13983a.setBackgroundColor(this.f13984b);
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-722738660")) {
                iSurgeon.surgeon$dispatch("-722738660", new Object[]{this, animator});
            } else {
                this.f13983a.setBackgroundColor(this.f13984b);
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(Animator animator) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1349143886")) {
                iSurgeon.surgeon$dispatch("-1349143886", new Object[]{this, animator});
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-211552139")) {
                iSurgeon.surgeon$dispatch("-211552139", new Object[]{this, animator});
            }
        }
    }

    public static class e {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f13985a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f13986b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f13987c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f13988d;

        public e(int i10, int i11, long j10, long j11) {
            this.f13985a = i10;
            this.f13986b = j10;
            this.f13987c = j11;
            this.f13988d = i11;
        }

        public final String toString() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1680762149")) {
                return (String) iSurgeon.surgeon$dispatch("1680762149", new Object[]{this});
            }
            StringBuilder sb2 = new StringBuilder("TransitionProp{prop=");
            sb2.append(this.f13985a);
            sb2.append(", delayInMs=");
            sb2.append(this.f13986b);
            sb2.append(", durationInMs=");
            sb2.append(this.f13987c);
            sb2.append(", func=");
            return android.taobao.windvane.webview.c.a(sb2, this.f13988d, '}');
        }
    }

    public static ValueAnimator a(e eVar) {
        TimeInterpolator timeInterpolatorB;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1584278161")) {
            return (ValueAnimator) iSurgeon.surgeon$dispatch("1584278161", new Object[]{eVar});
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(eVar.f13987c);
        valueAnimatorOfFloat.setStartDelay(eVar.f13986b);
        ISurgeon iSurgeon2 = $surgeonFlag;
        boolean zSupport = InstrumentAPI.support(iSurgeon2, "1067429571");
        int i10 = eVar.f13988d;
        if (zSupport) {
            timeInterpolatorB = (Interpolator) iSurgeon2.surgeon$dispatch("1067429571", new Object[]{Integer.valueOf(i10)});
        } else if (i10 == 1) {
            timeInterpolatorB = w1.a.b(0.42f, 0.0f, 1.0f, 1.0f);
        } else if (i10 == 2) {
            timeInterpolatorB = w1.a.b(0.0f, 0.0f, 0.58f, 1.0f);
        } else if (i10 != 3) {
            timeInterpolatorB = i10 != 4 ? new LinearInterpolator() : w1.a.b(0.25f, 0.1f, 0.25f, 1.0f);
        } else {
            timeInterpolatorB = w1.a.b(0.42f, 0.0f, 0.58f, 1.0f);
        }
        valueAnimatorOfFloat.setInterpolator(timeInterpolatorB);
        return valueAnimatorOfFloat;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:22:0x008b  */
    /* JADX WARN: Code duplicated, block: B:45:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:64:0x0118  */
    @Nullable
    public static List b(@Nullable String str) {
        int iIntValue;
        byte b10;
        int iIntValue2;
        float f10;
        long jLongValue;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "588299629")) {
            return (List) iSurgeon.surgeon$dispatch("588299629", new Object[]{str, null, null, null, null});
        }
        boolean zIsEmpty = TextUtils.isEmpty(str);
        boolean zIsEmpty2 = TextUtils.isEmpty(null);
        if (!zIsEmpty || !zIsEmpty2) {
            if (!zIsEmpty) {
                String[] strArrSplit = str.split(",");
                LinkedList linkedList = new LinkedList();
                for (String str2 : strArrSplit) {
                    String[] strArrSplit2 = str2.trim().split("\\s");
                    if (strArrSplit2.length != 3) {
                        throw new IllegalArgumentException("split by space array's length != 3");
                    }
                    String strTrim = strArrSplit2[0].trim();
                    String strTrim2 = strArrSplit2[1].trim();
                    String strTrim3 = strArrSplit2[2].trim();
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "261614415")) {
                        iIntValue = ((Integer) iSurgeon2.surgeon$dispatch("261614415", new Object[]{strTrim})).intValue();
                    } else {
                        if (strTrim == null) {
                            throw new IllegalArgumentException(android.taobao.windvane.embed.a.c("Invalid Transition prop: ", strTrim));
                        }
                        switch (strTrim) {
                            case "opacity":
                                iIntValue = 1;
                                break;
                            case "background-color":
                                iIntValue = 2;
                                break;
                            case "transform":
                                iIntValue = 0;
                                break;
                            default:
                                throw new IllegalArgumentException("Invalid Transition prop: ".concat(strTrim));
                        }
                    }
                    ISurgeon iSurgeon3 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon3, "-208549106")) {
                        iIntValue2 = ((Integer) iSurgeon3.surgeon$dispatch("-208549106", new Object[]{strTrim3})).intValue();
                    } else if (strTrim3 == null) {
                        iIntValue2 = 0;
                    } else {
                        switch (strTrim3) {
                            case "ease-in":
                                b10 = 0;
                                break;
                            case "linear":
                                b10 = 4;
                                break;
                            case "ease-out":
                                b10 = 1;
                                break;
                            case "ease-in-out":
                                b10 = 2;
                                break;
                            case "ease":
                                b10 = 3;
                                break;
                            default:
                                b10 = -1;
                                break;
                        }
                        if (b10 == 0) {
                            iIntValue2 = 1;
                        } else if (b10 == 1) {
                            iIntValue2 = 2;
                        } else if (b10 == 2) {
                            iIntValue2 = 3;
                        } else if (b10 != 3) {
                            iIntValue2 = 0;
                        } else {
                            iIntValue2 = 4;
                        }
                    }
                    ISurgeon iSurgeon4 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon4, "399196466")) {
                        jLongValue = ((Long) iSurgeon4.surgeon$dispatch("399196466", new Object[]{strTrim2})).longValue();
                    } else {
                        if (strTrim2.endsWith("ms")) {
                            f10 = Float.parseFloat(strTrim2.substring(0, strTrim2.length() - 2));
                        } else {
                            if (!strTrim2.endsWith("s")) {
                                throw new IllegalArgumentException("Invalid transition time: ".concat(strTrim2));
                            }
                            f10 = Float.parseFloat(strTrim2.substring(0, strTrim2.length() - 1)) * 1000.0f;
                        }
                        jLongValue = (long) f10;
                    }
                    linkedList.add(new e(iIntValue, iIntValue2, 0L, jLongValue));
                }
                return linkedList;
            }
            if (!TextUtils.isEmpty(null)) {
                throw null;
            }
        }
        return null;
    }

    public static List<Animator> c(List<e> list, View view, float f10, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1793208780")) {
            return (List) iSurgeon.surgeon$dispatch("1793208780", new Object[]{list, view, Float.valueOf(f10), Integer.valueOf(i10)});
        }
        ArrayList arrayList = new ArrayList();
        if (list != null && list.size() > 0) {
            boolean z10 = false;
            loop0: while (true) {
                boolean z11 = false;
                for (e eVar : list) {
                    int i11 = eVar.f13985a;
                    if (i11 != 1) {
                        if (i11 == 2 && !z11) {
                            int color = view.getBackground() instanceof ColorDrawable ? ((ColorDrawable) view.getBackground()).getColor() : AHEWidgetNode.MEASURED_SIZE_MASK;
                            if (i10 != color) {
                                ValueAnimator valueAnimatorA = a(eVar);
                                valueAnimatorA.addUpdateListener(new C0138c(color, i10, view));
                                valueAnimatorA.addListener(new d(view, i10));
                                arrayList.add(valueAnimatorA);
                                z11 = true;
                            }
                        }
                    } else if (!z10) {
                        float alpha = view.getAlpha();
                        if (Float.compare(alpha, f10) == 0) {
                            z10 = false;
                        } else {
                            ValueAnimator valueAnimatorA2 = a(eVar);
                            valueAnimatorA2.addUpdateListener(new a(view, alpha, f10));
                            valueAnimatorA2.addListener(new b(view, f10));
                            arrayList.add(valueAnimatorA2);
                            z10 = true;
                        }
                    }
                }
                break loop0;
            }
        }
        return arrayList;
    }
}
