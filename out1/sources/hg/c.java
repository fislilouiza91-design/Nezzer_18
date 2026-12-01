package hg;

import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatImageView;
import com.alibaba.aliexpresshd.home.splash.a0;
import com.alibaba.aliexpresshd.home.splash.i;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.service.utils.l;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class c extends androidx.viewpager.widget.a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f13783a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List<Bitmap> f13784b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final i f13785c;

    public class a implements View.OnClickListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f13786a;

        public a(int i10) {
            this.f13786a = i10;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1358003099")) {
                iSurgeon.surgeon$dispatch("-1358003099", new Object[]{this, view});
                return;
            }
            StringBuilder sb2 = new StringBuilder("instantiateItem, onClick, position: ");
            int i10 = this.f13786a;
            sb2.append(i10);
            l.e("AESplash.OnBoardingSplashViewPagerAdapter", sb2.toString(), new Object[0]);
            c cVar = c.this;
            i iVar = cVar.f13785c;
            if (iVar != null) {
                a0.f(iVar.f8389a, iVar.f8390b, iVar.f8391c, i10, i10 == cVar.f13783a - 1);
            }
        }
    }

    public c(int i10, List list, i iVar) {
        this.f13783a = i10;
        this.f13784b = list;
        this.f13785c = iVar;
    }

    @Override // androidx.viewpager.widget.a
    public final void destroyItem(@NonNull ViewGroup viewGroup, int i10, @NonNull Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "559801540")) {
            iSurgeon.surgeon$dispatch("559801540", new Object[]{this, viewGroup, Integer.valueOf(i10), obj});
        } else {
            viewGroup.removeView((View) obj);
        }
    }

    @Override // androidx.viewpager.widget.a
    public final int getCount() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2127989541") ? ((Integer) iSurgeon.surgeon$dispatch("-2127989541", new Object[]{this})).intValue() : this.f13783a;
    }

    @Override // androidx.viewpager.widget.a
    @NonNull
    public final Object instantiateItem(@NonNull ViewGroup viewGroup, int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-358689190")) {
            return iSurgeon.surgeon$dispatch("-358689190", new Object[]{this, viewGroup, Integer.valueOf(i10)});
        }
        AppCompatImageView appCompatImageView = new AppCompatImageView(viewGroup.getContext());
        appCompatImageView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        appCompatImageView.setAdjustViewBounds(true);
        appCompatImageView.setContentDescription(CodeInputView.EMPTY_TEXT);
        appCompatImageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        try {
            appCompatImageView.setImageBitmap(this.f13784b.get(i10));
        } catch (Exception e10) {
            l.b("AESplash.OnBoardingSplashViewPagerAdapter", androidx.appcompat.view.menu.c.a(i10, "instantiateItem, setImageBitmap error, position: "), e10, new Object[0]);
        }
        appCompatImageView.setOnClickListener(new a(i10));
        viewGroup.addView(appCompatImageView);
        return appCompatImageView;
    }

    @Override // androidx.viewpager.widget.a
    public final boolean isViewFromObject(@NonNull View view, @NonNull Object obj) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1694626249")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1694626249", new Object[]{this, view, obj})).booleanValue();
        }
        return view == obj;
    }
}
