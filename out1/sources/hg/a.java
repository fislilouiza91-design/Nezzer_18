package hg;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.viewpager.widget.ViewPager;
import com.alibaba.aliexpresshd.home.splash.i0;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.utils.l;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a extends androidx.viewpager.widget.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ViewPager f13767a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f13768b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List<nf1.c> f13769c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List<Bitmap> f13770d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f13771e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final i0 f13772f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f13773g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Handler f13774h = new Handler();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f13775i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ViewGroup f13776j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f13777k = false;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f13778l = false;

    /* JADX INFO: renamed from: hg.a$a, reason: collision with other inner class name */
    public class RunnableC0131a implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public RunnableC0131a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            a aVar = a.this;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1899039598")) {
                iSurgeon.surgeon$dispatch("-1899039598", new Object[]{this});
                return;
            }
            try {
                a.e(aVar, this);
            } catch (Exception e10) {
                l.b("AESplash.AnimationListSplashViewPagerAdapter", "startGifAnimation, gifOnComplete error, position: " + aVar.f13775i, e10, new Object[0]);
            }
        }
    }

    public class b extends t2.c.a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ RunnableC0131a f13780b;

        public b(RunnableC0131a runnableC0131a) {
            this.f13780b = runnableC0131a;
        }

        @Override // t2.c.a
        public final void a(Drawable drawable) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-869227654")) {
                iSurgeon.surgeon$dispatch("-869227654", new Object[]{this, drawable});
                return;
            }
            a aVar = a.this;
            Handler handler = aVar.f13774h;
            RunnableC0131a runnableC0131a = this.f13780b;
            handler.removeCallbacks(runnableC0131a);
            a.e(aVar, runnableC0131a);
        }
    }

    public a(ViewPager viewPager, int i10, List list, List list2, boolean z10, i0 i0Var, long j10) {
        this.f13767a = viewPager;
        this.f13768b = i10;
        this.f13769c = list;
        this.f13770d = list2;
        this.f13771e = z10;
        this.f13772f = i0Var;
        this.f13773g = (long) (j10 * 1.2d);
    }

    public static void e(a aVar, RunnableC0131a runnableC0131a) {
        aVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-174027758")) {
            iSurgeon.surgeon$dispatch("-174027758", new Object[]{aVar, runnableC0131a});
            return;
        }
        int i10 = aVar.f13775i;
        List<nf1.c> list = aVar.f13769c;
        nf1.c cVar = list.get(i10);
        if (cVar != null && cVar.b) {
            cVar.stop();
            aVar.f13777k = false;
        }
        int i11 = aVar.f13768b;
        i0 i0Var = aVar.f13772f;
        if (i0Var != null) {
            if (aVar.f13778l) {
                aVar.f13778l = false;
                i0Var.b();
                return;
            } else {
                int i12 = aVar.f13775i;
                i0Var.a(i12, i12 == i11 + (-1));
            }
        }
        int i13 = aVar.f13775i;
        if (i13 < i11 - 1) {
            nf1.c cVar2 = list.get(i13 + 1);
            aVar.f13767a.setCurrentItem(aVar.f13775i + 1);
            aVar.f13774h.postDelayed(runnableC0131a, aVar.f13773g);
            cVar2.start();
            aVar.f13777k = true;
            aVar.f13775i++;
        }
    }

    public static void f(a aVar, hg.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1587224933")) {
            iSurgeon.surgeon$dispatch("-1587224933", new Object[]{aVar, bVar});
            return;
        }
        int i10 = aVar.f13768b;
        i0 i0Var = aVar.f13772f;
        if (i0Var != null) {
            int i11 = aVar.f13775i;
            i0Var.a(i11, i11 == i10 + (-1));
        }
        int i12 = aVar.f13775i;
        if (i12 < i10 - 1) {
            aVar.f13767a.setCurrentItem(i12 + 1);
            aVar.f13774h.postDelayed(bVar, aVar.f13773g);
            aVar.f13775i++;
        }
    }

    @Override // androidx.viewpager.widget.a
    public final void destroyItem(@NonNull ViewGroup viewGroup, int i10, @NonNull Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "37518333")) {
            iSurgeon.surgeon$dispatch("37518333", new Object[]{this, viewGroup, Integer.valueOf(i10), obj});
        } else {
            this.f13774h.removeCallbacksAndMessages(null);
            viewGroup.removeView((View) obj);
        }
    }

    public final int g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "145490049") ? ((Integer) iSurgeon.surgeon$dispatch("145490049", new Object[]{this})).intValue() : this.f13775i;
    }

    @Override // androidx.viewpager.widget.a
    public final int getCount() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "435443668") ? ((Integer) iSurgeon.surgeon$dispatch("435443668", new Object[]{this})).intValue() : this.f13768b;
    }

    public final void h() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "772445841")) {
            iSurgeon.surgeon$dispatch("772445841", new Object[]{this});
            return;
        }
        this.f13778l = true;
        if (this.f13777k) {
            return;
        }
        this.f13778l = false;
        this.f13772f.b();
    }

    public final void i(nf1.c cVar, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1718932954")) {
            iSurgeon.surgeon$dispatch("-1718932954", new Object[]{this, cVar, Integer.valueOf(i10)});
            return;
        }
        RunnableC0131a runnableC0131a = new RunnableC0131a();
        cVar.b(new b(runnableC0131a));
        cVar.setLoopCount(1);
        if (i10 != 0 || cVar.b) {
            return;
        }
        this.f13767a.setCurrentItem(0);
        this.f13774h.postDelayed(runnableC0131a, this.f13773g);
        cVar.start();
        this.f13777k = true;
    }

    @Override // androidx.viewpager.widget.a
    @NonNull
    public final Object instantiateItem(@NonNull ViewGroup viewGroup, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "968804481")) {
            return iSurgeon.surgeon$dispatch("968804481", new Object[]{this, viewGroup, Integer.valueOf(i10)});
        }
        if (this.f13776j == null) {
            this.f13776j = viewGroup;
        }
        AppCompatImageView appCompatImageView = new AppCompatImageView(viewGroup.getContext());
        appCompatImageView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        appCompatImageView.setAdjustViewBounds(true);
        appCompatImageView.setContentDescription(CodeInputView.EMPTY_TEXT);
        appCompatImageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        try {
            if (this.f13771e) {
                Bitmap bitmap = this.f13770d.get(i10);
                if (bitmap != null) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-1439830786")) {
                        iSurgeon2.surgeon$dispatch("-1439830786", new Object[]{this, Integer.valueOf(i10)});
                    } else {
                        hg.b bVar = new hg.b(this);
                        if (i10 == 0) {
                            this.f13767a.setCurrentItem(0);
                            this.f13774h.postDelayed(bVar, this.f13773g);
                        }
                    }
                    appCompatImageView.setImageBitmap(bitmap);
                }
            } else {
                nf1.c cVar = this.f13769c.get(i10);
                if (cVar != null) {
                    i(cVar, i10);
                    appCompatImageView.setImageDrawable(cVar);
                }
            }
        } catch (Exception e10) {
            l.b("AESplash.AnimationListSplashViewPagerAdapter", androidx.appcompat.view.menu.c.a(i10, "instantiateItem, setGifDrawable error, position: "), e10, new Object[0]);
        }
        viewGroup.addView(appCompatImageView);
        return appCompatImageView;
    }

    @Override // androidx.viewpager.widget.a
    public final boolean isViewFromObject(@NonNull View view, @NonNull Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2093420400")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("2093420400", new Object[]{this, view, obj})).booleanValue();
        }
        return view == obj;
    }
}
