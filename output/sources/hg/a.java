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
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.utils.l;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class a extends androidx.viewpager.widget.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ViewPager f54964a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f54965b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List<nf1.c> f54966c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List<Bitmap> f54967d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f54968e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final i0 f54969f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f54970g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Handler f54971h = new Handler();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f54972i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ViewGroup f54973j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f54974k = false;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f54975l = false;

    /* JADX INFO: renamed from: hg.a$a, reason: collision with other inner class name */
    public class RunnableC0600a implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public RunnableC0600a() {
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
            } catch (Exception e12) {
                l.b("AESplash.AnimationListSplashViewPagerAdapter", "startGifAnimation, gifOnComplete error, position: " + aVar.f54972i, e12, new Object[0]);
            }
        }
    }

    public class b extends t2.c.a {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ RunnableC0600a f54977b;

        public b(RunnableC0600a runnableC0600a) {
            this.f54977b = runnableC0600a;
        }

        @Override // t2.c.a
        public final void a(Drawable drawable) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-869227654")) {
                iSurgeon.surgeon$dispatch("-869227654", new Object[]{this, drawable});
                return;
            }
            a aVar = a.this;
            Handler handler = aVar.f54971h;
            RunnableC0600a runnableC0600a = this.f54977b;
            handler.removeCallbacks(runnableC0600a);
            a.e(aVar, runnableC0600a);
        }
    }

    public a(ViewPager viewPager, int i12, List list, List list2, boolean z12, i0 i0Var, long j12) {
        this.f54964a = viewPager;
        this.f54965b = i12;
        this.f54966c = list;
        this.f54967d = list2;
        this.f54968e = z12;
        this.f54969f = i0Var;
        this.f54970g = (long) (j12 * 1.2d);
    }

    public static void e(a aVar, RunnableC0600a runnableC0600a) {
        aVar.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-174027758")) {
            iSurgeon.surgeon$dispatch("-174027758", new Object[]{aVar, runnableC0600a});
            return;
        }
        int i12 = aVar.f54972i;
        List<nf1.c> list = aVar.f54966c;
        nf1.c cVar = list.get(i12);
        if (cVar != null && cVar.f62896b) {
            cVar.stop();
            aVar.f54974k = false;
        }
        int i13 = aVar.f54965b;
        i0 i0Var = aVar.f54969f;
        if (i0Var != null) {
            if (aVar.f54975l) {
                aVar.f54975l = false;
                i0Var.b();
                return;
            } else {
                int i14 = aVar.f54972i;
                i0Var.a(i14, i14 == i13 + (-1));
            }
        }
        int i15 = aVar.f54972i;
        if (i15 < i13 - 1) {
            nf1.c cVar2 = list.get(i15 + 1);
            aVar.f54964a.setCurrentItem(aVar.f54972i + 1);
            aVar.f54971h.postDelayed(runnableC0600a, aVar.f54970g);
            cVar2.start();
            aVar.f54974k = true;
            aVar.f54972i++;
        }
    }

    public static void f(a aVar, hg.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1587224933")) {
            iSurgeon.surgeon$dispatch("-1587224933", new Object[]{aVar, bVar});
            return;
        }
        int i12 = aVar.f54965b;
        i0 i0Var = aVar.f54969f;
        if (i0Var != null) {
            int i13 = aVar.f54972i;
            i0Var.a(i13, i13 == i12 + (-1));
        }
        int i14 = aVar.f54972i;
        if (i14 < i12 - 1) {
            aVar.f54964a.setCurrentItem(i14 + 1);
            aVar.f54971h.postDelayed(bVar, aVar.f54970g);
            aVar.f54972i++;
        }
    }

    @Override // androidx.viewpager.widget.a
    public final void destroyItem(@NonNull ViewGroup viewGroup, int i12, @NonNull Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "37518333")) {
            iSurgeon.surgeon$dispatch("37518333", new Object[]{this, viewGroup, Integer.valueOf(i12), obj});
        } else {
            this.f54971h.removeCallbacksAndMessages(null);
            viewGroup.removeView((View) obj);
        }
    }

    public final int g() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "145490049") ? ((Integer) iSurgeon.surgeon$dispatch("145490049", new Object[]{this})).intValue() : this.f54972i;
    }

    @Override // androidx.viewpager.widget.a
    public final int getCount() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "435443668") ? ((Integer) iSurgeon.surgeon$dispatch("435443668", new Object[]{this})).intValue() : this.f54965b;
    }

    public final void h() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "772445841")) {
            iSurgeon.surgeon$dispatch("772445841", new Object[]{this});
            return;
        }
        this.f54975l = true;
        if (this.f54974k) {
            return;
        }
        this.f54975l = false;
        this.f54969f.b();
    }

    public final void i(nf1.c cVar, int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1718932954")) {
            iSurgeon.surgeon$dispatch("-1718932954", new Object[]{this, cVar, Integer.valueOf(i12)});
            return;
        }
        RunnableC0600a runnableC0600a = new RunnableC0600a();
        cVar.b(new b(runnableC0600a));
        cVar.setLoopCount(1);
        if (i12 != 0 || cVar.f62896b) {
            return;
        }
        this.f54964a.setCurrentItem(0);
        this.f54971h.postDelayed(runnableC0600a, this.f54970g);
        cVar.start();
        this.f54974k = true;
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
    @Override // androidx.viewpager.widget.a
    @NonNull
    public final Object instantiateItem(@NonNull ViewGroup viewGroup, int i12) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "968804481")) {
            return iSurgeon.surgeon$dispatch("968804481", new Object[]{this, viewGroup, Integer.valueOf(i12)});
        }
        if (this.f54973j == null) {
            this.f54973j = viewGroup;
        }
        AppCompatImageView appCompatImageView = new AppCompatImageView(viewGroup.getContext());
        appCompatImageView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        appCompatImageView.setAdjustViewBounds(true);
        appCompatImageView.setContentDescription("");
        appCompatImageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        try {
            if (this.f54968e) {
                Bitmap bitmap = this.f54967d.get(i12);
                if (bitmap != null) {
                    ISurgeon iSurgeon2 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon2, "-1439830786")) {
                        iSurgeon2.surgeon$dispatch("-1439830786", new Object[]{this, Integer.valueOf(i12)});
                    } else {
                        hg.b bVar = new hg.b(this);
                        if (i12 == 0) {
                            this.f54964a.setCurrentItem(0);
                            this.f54971h.postDelayed(bVar, this.f54970g);
                        }
                    }
                    appCompatImageView.setImageBitmap(bitmap);
                }
            } else {
                nf1.c cVar = this.f54966c.get(i12);
                if (cVar != null) {
                    i(cVar, i12);
                    appCompatImageView.setImageDrawable(cVar);
                }
            }
        } catch (Exception e12) {
            l.b("AESplash.AnimationListSplashViewPagerAdapter", androidx.appcompat.view.menu.c.a(i12, "instantiateItem, setGifDrawable error, position: "), e12, new Object[0]);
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
