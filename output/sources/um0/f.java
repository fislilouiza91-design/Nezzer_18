package um0;

import android.animation.ValueAnimator;
import com.aliexpress.module.coinsdk.service.account.CoinEntryViewType;
import com.aliexpress.module.cointask.account.model.CoinAccountModel;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o f70772a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CoinEntryViewType f70773b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ValueAnimator f70774c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Long f70775d;

    public f(o oVar, CoinEntryViewType coinEntryViewType) {
        this.f70772a = oVar;
        this.f70773b = coinEntryViewType;
    }

    /* JADX WARN: Code duplicated, block: B:4:0x0009  */
    public final void a(CoinAccountModel coinAccountModel, boolean z12) {
        String strTrim;
        String str = coinAccountModel.iconUrl;
        o oVar = this.f70772a;
        int i12 = o.f70817m;
        if (str == null) {
            strTrim = null;
        } else {
            strTrim = str.trim();
            if (strTrim.length() == 0) {
                strTrim = null;
            }
        }
        oVar.f70826i = strTrim;
        oVar.a();
        boolean zEquals = Boolean.TRUE.equals(coinAccountModel.showRedDot);
        oVar.f70828k = zEquals;
        oVar.f70821d.setVisibility((oVar.f70827j && zEquals) ? 0 : 8);
        m.a aVarA = m.a(this.f70773b, coinAccountModel);
        if (!aVarA.f70807a) {
            b();
            this.f70775d = null;
            oVar.f70819b.setVisibility(8);
            oVar.d(24.0f);
            oVar.setBackground(null);
            oVar.setPadding(0, 0, 0, 0);
            oVar.setMinimumWidth(0);
            oVar.setMinimumHeight(0);
            return;
        }
        boolean z13 = aVarA.f70808b;
        Long l12 = aVarA.f70809c;
        if (!z13 || !z12) {
            b();
            this.f70775d = l12;
            oVar.c(coinAccountModel.amountText);
            return;
        }
        Long l13 = this.f70775d;
        if (l13 == null || l13.equals(l12) || !oVar.isAttachedToWindow()) {
            b();
            this.f70775d = l12;
            oVar.c(coinAccountModel.amountText);
            return;
        }
        final long jLongValue = this.f70775d.longValue();
        final long jLongValue2 = l12.longValue();
        final String str2 = coinAccountModel.amountText;
        b();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f70774c = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(300L);
        this.f70774c.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: um0.e
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                f fVar = this.f70768a;
                fVar.getClass();
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                o oVar2 = fVar.f70772a;
                if (fFloatValue >= 1.0f) {
                    oVar2.c(str2);
                    return;
                }
                long j12 = jLongValue2;
                long j13 = jLongValue;
                oVar2.c(String.valueOf(j13 + ((long) Math.round((j12 - j13) * fFloatValue))));
            }
        });
        this.f70775d = l12;
        this.f70774c.start();
    }

    public final void b() {
        ValueAnimator valueAnimator = this.f70774c;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.f70774c = null;
        }
    }

    public final void c(Long l12, String str) {
        if (this.f70773b != CoinEntryViewType.ICON_ROLLING_NUMBER || l12 == null) {
            return;
        }
        b();
        this.f70775d = l12;
        if (str == null || str.length() == 0) {
            str = String.valueOf(l12);
        }
        this.f70772a.c(str);
    }
}
