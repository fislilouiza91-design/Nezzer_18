package vc0;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatSeekBar;
import androidx.appcompat.widget.AppCompatTextView;
import com.alibaba.aliexpress.painter.widget.RemoteImageViewExt;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.media.video.controller.AEDetailVideoControllerView;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class a {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NonNull
    public final AppCompatImageView A;

    @NonNull
    public final AppCompatImageView B;

    @NonNull
    public final AppCompatSeekBar C;

    @NonNull
    public final AppCompatTextView D;

    @NonNull
    public final AppCompatTextView E;

    @NonNull
    public final AppCompatTextView F;

    @NonNull
    public final LinearLayout G;

    @NonNull
    public final AppCompatImageView a;

    @NonNull
    public final AppCompatImageView b;

    @NonNull
    public final LinearLayout c;

    @NonNull
    public final AppCompatSeekBar d;

    @NonNull
    public final AppCompatImageView e;

    @NonNull
    public final LinearLayout f;

    @NonNull
    public final ProgressBar g;

    @NonNull
    public final LinearLayout h;

    @NonNull
    public final AppCompatTextView i;

    @NonNull
    public final ProgressBar j;

    @NonNull
    public final LinearLayout k;

    @NonNull
    public final ProgressBar l;

    @NonNull
    public final AppCompatTextView m;

    @NonNull
    public final LinearLayout n;

    @NonNull
    public final LinearLayout o;

    @NonNull
    public final LinearLayout p;

    @NonNull
    public final RemoteImageViewExt q;

    @NonNull
    public final AppCompatTextView r;

    @NonNull
    public final LinearLayout s;

    @NonNull
    public final AppCompatTextView t;

    @NonNull
    public final AppCompatImageView u;

    @NonNull
    public final AppCompatTextView v;

    @NonNull
    public final LinearLayout w;

    @NonNull
    public final AppCompatImageView x;

    @NonNull
    public final AppCompatImageView y;

    @NonNull
    public final AppCompatTextView z;

    public a(@NonNull AppCompatImageView appCompatImageView, @NonNull AppCompatImageView appCompatImageView2, @NonNull LinearLayout linearLayout, @NonNull AppCompatSeekBar appCompatSeekBar, @NonNull AppCompatImageView appCompatImageView3, @NonNull LinearLayout linearLayout2, @NonNull ProgressBar progressBar, @NonNull LinearLayout linearLayout3, @NonNull AppCompatTextView appCompatTextView, @NonNull ProgressBar progressBar2, @NonNull LinearLayout linearLayout4, @NonNull ProgressBar progressBar3, @NonNull AppCompatTextView appCompatTextView2, @NonNull LinearLayout linearLayout5, @NonNull LinearLayout linearLayout6, @NonNull LinearLayout linearLayout7, @NonNull RemoteImageViewExt remoteImageViewExt, @NonNull AppCompatTextView appCompatTextView3, @NonNull LinearLayout linearLayout8, @NonNull AppCompatTextView appCompatTextView4, @NonNull AppCompatImageView appCompatImageView4, @NonNull AppCompatTextView appCompatTextView5, @NonNull LinearLayout linearLayout9, @NonNull AppCompatImageView appCompatImageView5, @NonNull AppCompatImageView appCompatImageView6, @NonNull AppCompatTextView appCompatTextView6, @NonNull AppCompatImageView appCompatImageView7, @NonNull AppCompatImageView appCompatImageView8, @NonNull AppCompatSeekBar appCompatSeekBar2, @NonNull AppCompatTextView appCompatTextView7, @NonNull AppCompatTextView appCompatTextView8, @NonNull AppCompatTextView appCompatTextView9, @NonNull LinearLayout linearLayout10) {
        this.a = appCompatImageView;
        this.b = appCompatImageView2;
        this.c = linearLayout;
        this.d = appCompatSeekBar;
        this.e = appCompatImageView3;
        this.f = linearLayout2;
        this.g = progressBar;
        this.h = linearLayout3;
        this.i = appCompatTextView;
        this.j = progressBar2;
        this.k = linearLayout4;
        this.l = progressBar3;
        this.m = appCompatTextView2;
        this.n = linearLayout5;
        this.o = linearLayout6;
        this.p = linearLayout7;
        this.q = remoteImageViewExt;
        this.r = appCompatTextView3;
        this.s = linearLayout8;
        this.t = appCompatTextView4;
        this.u = appCompatImageView4;
        this.v = appCompatTextView5;
        this.w = linearLayout9;
        this.x = appCompatImageView5;
        this.y = appCompatImageView6;
        this.z = appCompatTextView6;
        this.A = appCompatImageView7;
        this.B = appCompatImageView8;
        this.C = appCompatSeekBar2;
        this.D = appCompatTextView7;
        this.E = appCompatTextView8;
        this.F = appCompatTextView9;
        this.G = linearLayout10;
    }

    @NonNull
    public static a a(@NonNull LayoutInflater layoutInflater, @Nullable AEDetailVideoControllerView aEDetailVideoControllerView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-179063232")) {
            return (a) iSurgeon.surgeon$dispatch("-179063232", new Object[]{layoutInflater, aEDetailVideoControllerView, Boolean.TRUE});
        }
        View viewInflate = layoutInflater.inflate(2131558779, (ViewGroup) aEDetailVideoControllerView, false);
        aEDetailVideoControllerView.addView(viewInflate);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1018429159")) {
            return (a) iSurgeon2.surgeon$dispatch("-1018429159", new Object[]{viewInflate});
        }
        int i = 2131362285;
        AppCompatImageView appCompatImageViewFindViewById = viewInflate.findViewById(2131362285);
        if (appCompatImageViewFindViewById != null) {
            i = 2131362316;
            AppCompatImageView appCompatImageViewFindViewById2 = viewInflate.findViewById(2131362316);
            if (appCompatImageViewFindViewById2 != null) {
                i = 2131362317;
                LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(2131362317);
                if (linearLayout != null) {
                    i = 2131362374;
                    AppCompatSeekBar appCompatSeekBarFindViewById = viewInflate.findViewById(2131362374);
                    if (appCompatSeekBarFindViewById != null) {
                        i = 2131362699;
                        AppCompatImageView appCompatImageViewFindViewById3 = viewInflate.findViewById(2131362699);
                        if (appCompatImageViewFindViewById3 != null) {
                            i = 2131362703;
                            LinearLayout linearLayout2 = (LinearLayout) viewInflate.findViewById(2131362703);
                            if (linearLayout2 != null) {
                                i = 2131362704;
                                ProgressBar progressBar = (ProgressBar) viewInflate.findViewById(2131362704);
                                if (progressBar != null) {
                                    i = 2131362706;
                                    LinearLayout linearLayout3 = (LinearLayout) viewInflate.findViewById(2131362706);
                                    if (linearLayout3 != null) {
                                        i = 2131362707;
                                        AppCompatTextView appCompatTextViewFindViewById = viewInflate.findViewById(2131362707);
                                        if (appCompatTextViewFindViewById != null) {
                                            i = 2131362708;
                                            ProgressBar progressBar2 = (ProgressBar) viewInflate.findViewById(2131362708);
                                            if (progressBar2 != null) {
                                                i = 2131362710;
                                                LinearLayout linearLayout4 = (LinearLayout) viewInflate.findViewById(2131362710);
                                                if (linearLayout4 != null) {
                                                    i = 2131362711;
                                                    ProgressBar progressBar3 = (ProgressBar) viewInflate.findViewById(2131362711);
                                                    if (progressBar3 != null) {
                                                        i = 2131362797;
                                                        AppCompatTextView appCompatTextViewFindViewById2 = viewInflate.findViewById(2131362797);
                                                        if (appCompatTextViewFindViewById2 != null) {
                                                            i = 2131362866;
                                                            LinearLayout linearLayout5 = (LinearLayout) viewInflate.findViewById(2131362866);
                                                            if (linearLayout5 != null) {
                                                                i = 2131362955;
                                                                LinearLayout linearLayout6 = (LinearLayout) viewInflate.findViewById(2131362955);
                                                                if (linearLayout6 != null) {
                                                                    i = 2131362959;
                                                                    LinearLayout linearLayout7 = (LinearLayout) viewInflate.findViewById(2131362959);
                                                                    if (linearLayout7 != null) {
                                                                        i = 2131363002;
                                                                        RemoteImageViewExt remoteImageViewExtFindViewById = viewInflate.findViewById(2131363002);
                                                                        if (remoteImageViewExtFindViewById != null) {
                                                                            i = 2131363175;
                                                                            AppCompatTextView appCompatTextViewFindViewById3 = viewInflate.findViewById(2131363175);
                                                                            if (appCompatTextViewFindViewById3 != null) {
                                                                                i = 2131363262;
                                                                                LinearLayout linearLayout8 = (LinearLayout) viewInflate.findViewById(2131363262);
                                                                                if (linearLayout8 != null) {
                                                                                    i = 2131363266;
                                                                                    AppCompatTextView appCompatTextViewFindViewById4 = viewInflate.findViewById(2131363266);
                                                                                    if (appCompatTextViewFindViewById4 != null) {
                                                                                        i = 2131363661;
                                                                                        AppCompatImageView appCompatImageViewFindViewById4 = viewInflate.findViewById(2131363661);
                                                                                        if (appCompatImageViewFindViewById4 != null) {
                                                                                            i = 2131364909;
                                                                                            AppCompatTextView appCompatTextViewFindViewById5 = viewInflate.findViewById(2131364909);
                                                                                            if (appCompatTextViewFindViewById5 != null) {
                                                                                                i = 2131364911;
                                                                                                LinearLayout linearLayout9 = (LinearLayout) viewInflate.findViewById(2131364911);
                                                                                                if (linearLayout9 != null) {
                                                                                                    i = 2131365466;
                                                                                                    AppCompatImageView appCompatImageViewFindViewById5 = viewInflate.findViewById(2131365466);
                                                                                                    if (appCompatImageViewFindViewById5 != null) {
                                                                                                        i = 2131365467;
                                                                                                        AppCompatImageView appCompatImageViewFindViewById6 = viewInflate.findViewById(2131365467);
                                                                                                        if (appCompatImageViewFindViewById6 != null) {
                                                                                                            i = 2131365479;
                                                                                                            AppCompatTextView appCompatTextViewFindViewById6 = viewInflate.findViewById(2131365479);
                                                                                                            if (appCompatTextViewFindViewById6 != null) {
                                                                                                                i = 2131365781;
                                                                                                                AppCompatImageView appCompatImageViewFindViewById7 = viewInflate.findViewById(2131365781);
                                                                                                                if (appCompatImageViewFindViewById7 != null) {
                                                                                                                    i = 2131365794;
                                                                                                                    AppCompatImageView appCompatImageViewFindViewById8 = viewInflate.findViewById(2131365794);
                                                                                                                    if (appCompatImageViewFindViewById8 != null) {
                                                                                                                        i = 2131366286;
                                                                                                                        AppCompatSeekBar appCompatSeekBarFindViewById2 = viewInflate.findViewById(2131366286);
                                                                                                                        if (appCompatSeekBarFindViewById2 != null) {
                                                                                                                            i = 2131366360;
                                                                                                                            AppCompatTextView appCompatTextViewFindViewById7 = viewInflate.findViewById(2131366360);
                                                                                                                            if (appCompatTextViewFindViewById7 != null) {
                                                                                                                                i = 2131366800;
                                                                                                                                AppCompatTextView appCompatTextViewFindViewById8 = viewInflate.findViewById(2131366800);
                                                                                                                                if (appCompatTextViewFindViewById8 != null) {
                                                                                                                                    i = 2131366812;
                                                                                                                                    AppCompatTextView appCompatTextViewFindViewById9 = viewInflate.findViewById(2131366812);
                                                                                                                                    if (appCompatTextViewFindViewById9 != null) {
                                                                                                                                        i = 2131368554;
                                                                                                                                        LinearLayout linearLayout10 = (LinearLayout) viewInflate.findViewById(2131368554);
                                                                                                                                        if (linearLayout10 != null) {
                                                                                                                                            i = 2131368555;
                                                                                                                                            if (viewInflate.findViewById(2131368555) != null) {
                                                                                                                                                return new a(appCompatImageViewFindViewById, appCompatImageViewFindViewById2, linearLayout, appCompatSeekBarFindViewById, appCompatImageViewFindViewById3, linearLayout2, progressBar, linearLayout3, appCompatTextViewFindViewById, progressBar2, linearLayout4, progressBar3, appCompatTextViewFindViewById2, linearLayout5, linearLayout6, linearLayout7, remoteImageViewExtFindViewById, appCompatTextViewFindViewById3, linearLayout8, appCompatTextViewFindViewById4, appCompatImageViewFindViewById4, appCompatTextViewFindViewById5, linearLayout9, appCompatImageViewFindViewById5, appCompatImageViewFindViewById6, appCompatTextViewFindViewById6, appCompatImageViewFindViewById7, appCompatImageViewFindViewById8, appCompatSeekBarFindViewById2, appCompatTextViewFindViewById7, appCompatTextViewFindViewById8, appCompatTextViewFindViewById9, linearLayout10);
                                                                                                                                            }
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                }
                                                                                                                            }
                                                                                                                        }
                                                                                                                    }
                                                                                                                }
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
    }
}
