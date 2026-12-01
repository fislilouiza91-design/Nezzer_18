package com.alibaba.global.payment.ui.pager;

import android.content.Context;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import androidx.viewpager.widget.ViewPager;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class PaymentLoopPaymentViewPager extends PaymentViewPagerFixed {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.alibaba.global.payment.ui.pager.a f11281a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f11282b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f11283c;
    ViewPager.h mOuterPageChangeListener;

    public class a implements ViewPager.h {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public float f11284a = -1.0f;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f11285b = -1.0f;

        public a() {
        }

        @Override // androidx.viewpager.widget.ViewPager.h
        public final void onPageScrollStateChanged(int i10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "820614139")) {
                iSurgeon.surgeon$dispatch("820614139", new Object[]{this, Integer.valueOf(i10)});
                return;
            }
            PaymentLoopPaymentViewPager paymentLoopPaymentViewPager = PaymentLoopPaymentViewPager.this;
            if (paymentLoopPaymentViewPager.f11281a != null) {
                int currentItem = PaymentLoopPaymentViewPager.super.getCurrentItem();
                int i11 = paymentLoopPaymentViewPager.f11281a.i(currentItem);
                if (paymentLoopPaymentViewPager.f11281a.getCount() > 1 && i10 == 0 && (currentItem == 0 || currentItem == paymentLoopPaymentViewPager.f11281a.getCount() - 1)) {
                    paymentLoopPaymentViewPager.setCurrentItem(i11, false);
                }
            }
            ViewPager.h hVar = paymentLoopPaymentViewPager.mOuterPageChangeListener;
            if (hVar != null) {
                hVar.onPageScrollStateChanged(i10);
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.h
        public final void onPageScrolled(int i10, float f10, int i11) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "15027098")) {
                iSurgeon.surgeon$dispatch("15027098", new Object[]{this, Integer.valueOf(i10), Float.valueOf(f10), Integer.valueOf(i11)});
                return;
            }
            PaymentLoopPaymentViewPager paymentLoopPaymentViewPager = PaymentLoopPaymentViewPager.this;
            if (paymentLoopPaymentViewPager.f11281a != null) {
                int i12 = paymentLoopPaymentViewPager.f11281a.i(i10);
                if (paymentLoopPaymentViewPager.f11281a.getCount() > 1 && f10 == 0.0f && this.f11284a == 0.0f && (i10 == 0 || i10 == paymentLoopPaymentViewPager.f11281a.getCount() - 1)) {
                    paymentLoopPaymentViewPager.setCurrentItem(i12, false);
                }
                i10 = i12;
            }
            this.f11284a = f10;
            if (paymentLoopPaymentViewPager.mOuterPageChangeListener != null) {
                if (i10 != paymentLoopPaymentViewPager.f11281a.f() - 1) {
                    paymentLoopPaymentViewPager.mOuterPageChangeListener.onPageScrolled(i10, f10, i11);
                } else if (f10 > 0.5d) {
                    paymentLoopPaymentViewPager.mOuterPageChangeListener.onPageScrolled(0, 0.0f, 0);
                } else {
                    paymentLoopPaymentViewPager.mOuterPageChangeListener.onPageScrolled(i10, 0.0f, 0);
                }
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.h
        public final void onPageSelected(int i10) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "2144870662")) {
                iSurgeon.surgeon$dispatch("2144870662", new Object[]{this, Integer.valueOf(i10)});
                return;
            }
            PaymentLoopPaymentViewPager paymentLoopPaymentViewPager = PaymentLoopPaymentViewPager.this;
            int i11 = paymentLoopPaymentViewPager.f11281a.i(i10);
            float f10 = i11;
            if (this.f11285b != f10) {
                this.f11285b = f10;
                ViewPager.h hVar = paymentLoopPaymentViewPager.mOuterPageChangeListener;
                if (hVar != null) {
                    hVar.onPageSelected(i11);
                }
            }
        }
    }

    public PaymentLoopPaymentViewPager(Context context) {
        super(context);
        this.f11282b = false;
        this.f11283c = new a();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-202331165")) {
            iSurgeon.surgeon$dispatch("-202331165", new Object[]{this});
        } else {
            super.setOnPageChangeListener(this.f11283c);
        }
    }

    public static int toRealPosition(int i10, int i11) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "511650628")) {
            return ((Integer) iSurgeon.surgeon$dispatch("511650628", new Object[]{Integer.valueOf(i10), Integer.valueOf(i11)})).intValue();
        }
        int i12 = i10 - 1;
        if (i12 < 0) {
            return i12 + i11;
        }
        return i11 != 0 ? i12 % i11 : i12;
    }

    @Override // androidx.viewpager.widget.ViewPager
    public androidx.viewpager.widget.a getAdapter() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-172493205")) {
            return (androidx.viewpager.widget.a) iSurgeon.surgeon$dispatch("-172493205", new Object[]{this});
        }
        com.alibaba.global.payment.ui.pager.a aVar = this.f11281a;
        return aVar != null ? aVar.e() : aVar;
    }

    @Override // androidx.viewpager.widget.ViewPager
    public int getCurrentItem() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-444618064")) {
            return ((Integer) iSurgeon.surgeon$dispatch("-444618064", new Object[]{this})).intValue();
        }
        com.alibaba.global.payment.ui.pager.a aVar = this.f11281a;
        if (aVar != null) {
            return aVar.i(super.getCurrentItem());
        }
        return 0;
    }

    public void notifyDataSetChanged() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-997069330")) {
            iSurgeon.surgeon$dispatch("-997069330", new Object[]{this});
            return;
        }
        com.alibaba.global.payment.ui.pager.a aVar = this.f11281a;
        if (aVar != null) {
            aVar.notifyDataSetChanged();
        }
    }

    @Override // com.alibaba.global.payment.ui.pager.PaymentViewPagerFixed, androidx.viewpager.widget.ViewPager, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1298496306")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1298496306", new Object[]{this, motionEvent})).booleanValue();
        }
        try {
            return super.onInterceptTouchEvent(motionEvent);
        } catch (IllegalArgumentException | IndexOutOfBoundsException unused) {
            return false;
        }
    }

    @Override // com.alibaba.global.payment.ui.pager.PaymentViewPagerFixed, androidx.viewpager.widget.ViewPager, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "698155442")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("698155442", new Object[]{this, motionEvent})).booleanValue();
        }
        try {
            return super.onTouchEvent(motionEvent);
        } catch (IllegalArgumentException | IndexOutOfBoundsException | Exception unused) {
            return false;
        }
    }

    @Override // androidx.viewpager.widget.ViewPager
    public void setAdapter(androidx.viewpager.widget.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1328319829")) {
            iSurgeon.surgeon$dispatch("1328319829", new Object[]{this, aVar});
            return;
        }
        Context context = getContext();
        com.alibaba.global.payment.ui.pager.a aVar2 = new com.alibaba.global.payment.ui.pager.a();
        new ArrayList();
        LayoutInflater.from(context);
        aVar2.f11329b = new SparseArray<>();
        aVar2.f11328a = aVar;
        this.f11281a = aVar2;
        aVar2.g(this.f11282b);
        super.setAdapter(this.f11281a);
        setCurrentItem(0, false);
    }

    public void setBoundaryCaching(boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1682113716")) {
            iSurgeon.surgeon$dispatch("1682113716", new Object[]{this, Boolean.valueOf(z10)});
            return;
        }
        this.f11282b = z10;
        com.alibaba.global.payment.ui.pager.a aVar = this.f11281a;
        if (aVar != null) {
            aVar.g(z10);
        }
    }

    @Override // androidx.viewpager.widget.ViewPager
    public void setCurrentItem(int i10, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "676013242")) {
            iSurgeon.surgeon$dispatch("676013242", new Object[]{this, Integer.valueOf(i10), Boolean.valueOf(z10)});
        } else {
            super.setCurrentItem(this.f11281a.h(i10), z10);
        }
    }

    @Override // androidx.viewpager.widget.ViewPager
    public void setOnPageChangeListener(ViewPager.h hVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1124649094")) {
            iSurgeon.surgeon$dispatch("1124649094", new Object[]{this, hVar});
        } else {
            this.mOuterPageChangeListener = hVar;
        }
    }

    @Override // androidx.viewpager.widget.ViewPager
    public void setCurrentItem(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "21805402")) {
            iSurgeon.surgeon$dispatch("21805402", new Object[]{this, Integer.valueOf(i10)});
        } else if (getCurrentItem() != i10) {
            setCurrentItem(i10, true);
        }
    }

    public PaymentLoopPaymentViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f11282b = false;
        this.f11283c = new a();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-202331165")) {
            iSurgeon.surgeon$dispatch("-202331165", new Object[]{this});
        } else {
            super.setOnPageChangeListener(this.f11283c);
        }
    }
}
