package com.aliexpress.android.aeflash.monitor.ui;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.View;
import android.widget.ImageView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.aeflash.utils.ViewUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.jvm.internal.i;
import kotlin.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class ImageViewAnalyzer extends g {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NotNull
    public final String h = "ImageViewAnalyzer";
    public final int i = 4;
    public final int j = 70;
    public int k = 4;
    public int l = 70;
    public final int m = com.aliexpress.android.aeflash.utils.a.a.a();

    @NotNull
    public final ArrayList n = new ArrayList();

    @NotNull
    public final HashMap<String, Boolean> o = new HashMap<>();

    @NotNull
    public final String p = "1111111111111111111111111111111111111111111111111";
    public final int q = 3;

    public static final void s(ImageViewAnalyzer imageViewAnalyzer, final View view, Drawable drawable) {
        String string;
        Bitmap bitmapE;
        boolean zBooleanValue = false;
        imageViewAnalyzer.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1549159917")) {
            iSurgeon.surgeon$dispatch("1549159917", new Object[]{imageViewAnalyzer, view, drawable});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1570772583")) {
            string = (String) iSurgeon2.surgeon$dispatch("-1570772583", new Object[]{imageViewAnalyzer, view});
        } else {
            int[] iArrA = ViewUtils.a.a(view, view.getRootView());
            StringBuilder sb = new StringBuilder();
            sb.append(iArrA[0]);
            sb.append(iArrA[1]);
            sb.append(view.getWidth());
            sb.append(view.getHeight());
            string = sb.toString();
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "885992219")) {
            zBooleanValue = ((Boolean) iSurgeon3.surgeon$dispatch("885992219", new Object[]{imageViewAnalyzer, drawable})).booleanValue();
        } else if (drawable != null && (bitmapE = com.aliexpress.android.aeflash.utils.b.e(drawable)) != null) {
            com.aliexpress.android.aeflash.utils.d dVar = com.aliexpress.android.aeflash.utils.d.a;
            final String strA = dVar.a(bitmapE);
            final int iB = dVar.b(strA, imageViewAnalyzer.p);
            com.aliexpress.android.aeflash.utils.b.c(new kv1.a<l>() { // from class: com.aliexpress.android.aeflash.monitor.ui.ImageViewAnalyzer$bitmapIsValid$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m190invoke();
                    return l.a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m190invoke() {
                    ISurgeon iSurgeon4 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon4, "-870047216")) {
                        iSurgeon4.surgeon$dispatch("-870047216", new Object[]{this});
                        return;
                    }
                    com.aliexpress.android.aeflash.utils.e.a.a("SREFlash", "Hash is " + strA + " and distance is " + iB);
                }
            });
            bv.a.C0008a c0008aA = com.aliexpress.android.aeflash.config.c.a.a();
            Integer numB = c0008aA == null ? null : c0008aA.b();
            int i = imageViewAnalyzer.q;
            int iIntValue = numB == null ? i : numB.intValue();
            if (iIntValue > 0) {
                i = iIntValue;
            }
            if (iB > i) {
                zBooleanValue = true;
            }
        }
        HashMap<String, Boolean> map = imageViewAnalyzer.o;
        Boolean bool = map.get(string);
        boolean zBooleanValue2 = bool == null ? zBooleanValue : bool.booleanValue();
        if (!zBooleanValue2 && zBooleanValue) {
            zBooleanValue2 = true;
        }
        map.put(string, Boolean.valueOf(zBooleanValue2));
        if (zBooleanValue2) {
            imageViewAnalyzer.m(imageViewAnalyzer.e() + 1);
        } else {
            com.aliexpress.android.aeflash.utils.b.c(new kv1.a<l>() { // from class: com.aliexpress.android.aeflash.monitor.ui.ImageViewAnalyzer$analysisBitmap$1
                private static transient /* synthetic */ ISurgeon $surgeonFlag;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m188invoke();
                    return l.a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m188invoke() {
                    ISurgeon iSurgeon4 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon4, "1659971776")) {
                        iSurgeon4.surgeon$dispatch("1659971776", new Object[]{this});
                    } else {
                        final View view2 = view;
                        com.aliexpress.android.aeflash.utils.b.d(new kv1.a<l>() { // from class: com.aliexpress.android.aeflash.monitor.ui.ImageViewAnalyzer$analysisBitmap$1.1
                            private static transient /* synthetic */ ISurgeon $surgeonFlag;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            public /* bridge */ /* synthetic */ Object invoke() {
                                m189invoke();
                                return l.a;
                            }

                            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                            public final void m189invoke() {
                                ISurgeon iSurgeon5 = $surgeonFlag;
                                if (InstrumentAPI.support(iSurgeon5, "1554986259")) {
                                    iSurgeon5.surgeon$dispatch("1554986259", new Object[]{this});
                                } else {
                                    view2.setBackgroundColor(-7829368);
                                }
                            }
                        });
                    }
                }
            });
            imageViewAnalyzer.i(imageViewAnalyzer.a() + 1);
        }
    }

    @Override // com.aliexpress.android.aeflash.monitor.ui.g
    public final void p(@NotNull final View view) {
        boolean zBooleanValue;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "715977978")) {
            iSurgeon.surgeon$dispatch("715977978", new Object[]{this, view});
            return;
        }
        i.f(view, "view");
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1962046594")) {
            zBooleanValue = ((Boolean) iSurgeon2.surgeon$dispatch("1962046594", new Object[]{this, view})).booleanValue();
        } else {
            int height = view.getHeight() * view.getWidth();
            int i = this.m;
            zBooleanValue = height < i * i;
        }
        if (zBooleanValue) {
            return;
        }
        super.p(view);
        final Drawable drawable = ((ImageView) view).getDrawable();
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "166244050")) {
            drawable = (Drawable) iSurgeon3.surgeon$dispatch("166244050", new Object[]{this, drawable});
        } else if (Build.VERSION.SDK_INT >= 23 && a.a(drawable)) {
            drawable = b.a(drawable).getDrawable();
        }
        final long jLongValue = ((Number) com.aliexpress.android.aeflash.utils.i.a.a(new kv1.a<l>() { // from class: com.aliexpress.android.aeflash.monitor.ui.ImageViewAnalyzer$analysis$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m186invoke();
                return l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m186invoke() {
                ISurgeon iSurgeon4 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon4, "1818403247")) {
                    iSurgeon4.surgeon$dispatch("1818403247", new Object[]{this});
                } else {
                    ImageViewAnalyzer.s(this.this$0, view, drawable);
                }
            }
        }).component2()).longValue();
        com.aliexpress.android.aeflash.utils.b.c(new kv1.a<l>() { // from class: com.aliexpress.android.aeflash.monitor.ui.ImageViewAnalyzer$analysis$2
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m187invoke();
                return l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m187invoke() {
                ISurgeon iSurgeon4 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon4, "1947485966")) {
                    iSurgeon4.surgeon$dispatch("1947485966", new Object[]{this});
                } else {
                    com.aliexpress.android.aeflash.utils.e.a.a(this.this$0.h, i.l(Long.valueOf(jLongValue), "imageViewAnalyzer cost time is "));
                }
            }
        });
    }

    @Override // com.aliexpress.android.aeflash.monitor.ui.g
    public final boolean q(@NotNull View view) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "37779352")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("37779352", new Object[]{this, view})).booleanValue();
        }
        i.f(view, "view");
        return view instanceof ImageView;
    }

    @Override // com.aliexpress.android.aeflash.monitor.ui.g
    @NotNull
    public final f r() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1201712092")) {
            return (f) iSurgeon.surgeon$dispatch("1201712092", new Object[]{this});
        }
        n(this.o.size());
        com.aliexpress.android.aeflash.config.c cVar = com.aliexpress.android.aeflash.config.c.a;
        bv.a.C0008a c0008aA = cVar.a();
        Integer numA = c0008aA == null ? null : c0008aA.a();
        this.k = numA == null ? this.i : numA.intValue();
        com.aliexpress.android.aeflash.utils.b.c(new kv1.a<l>() { // from class: com.aliexpress.android.aeflash.monitor.ui.ImageViewAnalyzer$result$1
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m191invoke();
                return l.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m191invoke() {
                ISurgeon iSurgeon2 = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon2, "1215103246")) {
                    iSurgeon2.surgeon$dispatch("1215103246", new Object[]{this});
                    return;
                }
                com.aliexpress.android.aeflash.utils.e eVar = com.aliexpress.android.aeflash.utils.e.a;
                eVar.b(this.this$0.h, "ImageView Analyzer viewCount " + this.this$0.f() + ", validViewCount " + this.this$0.e());
                ImageViewAnalyzer imageViewAnalyzer = this.this$0;
                eVar.b(imageViewAnalyzer.h, i.l(Integer.valueOf(imageViewAnalyzer.k), "ImageView Analyzer viewCount fixCount "));
            }
        });
        bv.a.C0008a c0008aA2 = cVar.a();
        Integer numC = c0008aA2 != null ? c0008aA2.c() : null;
        this.l = numC == null ? this.j : numC.intValue();
        if ((e() * 1.0f) / f() < ((100 - this.l) * 1.0f) / 100) {
            StringBuilder sb = new StringBuilder();
            Iterator it = this.n.iterator();
            while (it.hasNext()) {
                sb.append((String) it.next());
                sb.append(" ");
            }
            sb.append("the images not show!(imageCount:" + f() + ";validImageCount:" + e() + ')');
            StringBuilder sb2 = new StringBuilder();
            sb2.append(this.l);
            sb2.append(" %以上的图片空白 ");
            sb2.append((Object) sb);
            k(sb2.toString());
            d().add(UIAnalyzerError.JUST_30_PER_RENDER);
            j(true);
        }
        return this;
    }
}
