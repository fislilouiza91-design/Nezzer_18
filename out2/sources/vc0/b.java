package vc0;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatTextView;
import com.alibaba.aliexpress.painter.widget.RemoteImageViewExt;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.component.media.video.controller.TxVideoPlayerControllerView;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class b {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    @NonNull
    public final ImageView A;

    @NonNull
    public final SeekBar B;

    @NonNull
    public final TextView C;

    @NonNull
    public final TextView D;

    @NonNull
    public final TextView E;

    @NonNull
    public final ImageView a;

    @NonNull
    public final ImageView b;

    @NonNull
    public final LinearLayout c;

    @NonNull
    public final ImageView d;

    @NonNull
    public final LinearLayout e;

    @NonNull
    public final ProgressBar f;

    @NonNull
    public final LinearLayout g;

    @NonNull
    public final TextView h;

    @NonNull
    public final ProgressBar i;

    @NonNull
    public final LinearLayout j;

    @NonNull
    public final ProgressBar k;

    @NonNull
    public final TextView l;

    @NonNull
    public final LinearLayout m;

    @NonNull
    public final LinearLayout n;

    @NonNull
    public final LinearLayout o;

    @NonNull
    public final RemoteImageViewExt p;

    @NonNull
    public final TextView q;

    @NonNull
    public final LinearLayout r;

    @NonNull
    public final ImageView s;

    @NonNull
    public final TextView t;

    @NonNull
    public final AppCompatTextView u;

    @NonNull
    public final LinearLayout v;

    @NonNull
    public final TextView w;

    @NonNull
    public final ImageView x;

    @NonNull
    public final TextView y;

    @NonNull
    public final TextView z;

    public b(@NonNull ImageView imageView, @NonNull ImageView imageView2, @NonNull LinearLayout linearLayout, @NonNull ImageView imageView3, @NonNull LinearLayout linearLayout2, @NonNull ProgressBar progressBar, @NonNull LinearLayout linearLayout3, @NonNull TextView textView, @NonNull ProgressBar progressBar2, @NonNull LinearLayout linearLayout4, @NonNull ProgressBar progressBar3, @NonNull TextView textView2, @NonNull LinearLayout linearLayout5, @NonNull LinearLayout linearLayout6, @NonNull LinearLayout linearLayout7, @NonNull RemoteImageViewExt remoteImageViewExt, @NonNull TextView textView3, @NonNull LinearLayout linearLayout8, @NonNull ImageView imageView4, @NonNull TextView textView4, @NonNull AppCompatTextView appCompatTextView, @NonNull LinearLayout linearLayout9, @NonNull TextView textView5, @NonNull ImageView imageView5, @NonNull TextView textView6, @NonNull TextView textView7, @NonNull ImageView imageView6, @NonNull SeekBar seekBar, @NonNull TextView textView8, @NonNull TextView textView9, @NonNull TextView textView10) {
        this.a = imageView;
        this.b = imageView2;
        this.c = linearLayout;
        this.d = imageView3;
        this.e = linearLayout2;
        this.f = progressBar;
        this.g = linearLayout3;
        this.h = textView;
        this.i = progressBar2;
        this.j = linearLayout4;
        this.k = progressBar3;
        this.l = textView2;
        this.m = linearLayout5;
        this.n = linearLayout6;
        this.o = linearLayout7;
        this.p = remoteImageViewExt;
        this.q = textView3;
        this.r = linearLayout8;
        this.s = imageView4;
        this.t = textView4;
        this.u = appCompatTextView;
        this.v = linearLayout9;
        this.w = textView5;
        this.x = imageView5;
        this.y = textView6;
        this.z = textView7;
        this.A = imageView6;
        this.B = seekBar;
        this.C = textView8;
        this.D = textView9;
        this.E = textView10;
    }

    @NonNull
    public static b a(@NonNull LayoutInflater layoutInflater, @Nullable TxVideoPlayerControllerView txVideoPlayerControllerView) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "443194048")) {
            return (b) iSurgeon.surgeon$dispatch("443194048", new Object[]{layoutInflater, txVideoPlayerControllerView, Boolean.TRUE});
        }
        View viewInflate = layoutInflater.inflate(2131560864, (ViewGroup) txVideoPlayerControllerView, false);
        txVideoPlayerControllerView.addView(viewInflate);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1158381145")) {
            return (b) iSurgeon2.surgeon$dispatch("1158381145", new Object[]{viewInflate});
        }
        int i = 2131362285;
        ImageView imageView = (ImageView) viewInflate.findViewById(2131362285);
        if (imageView != null) {
            i = 2131362316;
            ImageView imageView2 = (ImageView) viewInflate.findViewById(2131362316);
            if (imageView2 != null) {
                i = 2131362317;
                LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(2131362317);
                if (linearLayout != null) {
                    i = 2131362699;
                    ImageView imageView3 = (ImageView) viewInflate.findViewById(2131362699);
                    if (imageView3 != null) {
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
                                    TextView textView = (TextView) viewInflate.findViewById(2131362707);
                                    if (textView != null) {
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
                                                    TextView textView2 = (TextView) viewInflate.findViewById(2131362797);
                                                    if (textView2 != null) {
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
                                                                        TextView textView3 = (TextView) viewInflate.findViewById(2131363175);
                                                                        if (textView3 != null) {
                                                                            i = 2131363262;
                                                                            LinearLayout linearLayout8 = (LinearLayout) viewInflate.findViewById(2131363262);
                                                                            if (linearLayout8 != null) {
                                                                                i = 2131363266;
                                                                                if (((TextView) viewInflate.findViewById(2131363266)) != null) {
                                                                                    i = 2131363661;
                                                                                    ImageView imageView4 = (ImageView) viewInflate.findViewById(2131363661);
                                                                                    if (imageView4 != null) {
                                                                                        i = 2131364535;
                                                                                        TextView textView4 = (TextView) viewInflate.findViewById(2131364535);
                                                                                        if (textView4 != null) {
                                                                                            i = 2131364909;
                                                                                            AppCompatTextView appCompatTextViewFindViewById = viewInflate.findViewById(2131364909);
                                                                                            if (appCompatTextViewFindViewById != null) {
                                                                                                i = 2131364911;
                                                                                                LinearLayout linearLayout9 = (LinearLayout) viewInflate.findViewById(2131364911);
                                                                                                if (linearLayout9 != null) {
                                                                                                    i = 2131365466;
                                                                                                    TextView textView5 = (TextView) viewInflate.findViewById(2131365466);
                                                                                                    if (textView5 != null) {
                                                                                                        i = 2131365467;
                                                                                                        ImageView imageView5 = (ImageView) viewInflate.findViewById(2131365467);
                                                                                                        if (imageView5 != null) {
                                                                                                            i = 2131365479;
                                                                                                            TextView textView6 = (TextView) viewInflate.findViewById(2131365479);
                                                                                                            if (textView6 != null) {
                                                                                                                i = 2131365781;
                                                                                                                TextView textView7 = (TextView) viewInflate.findViewById(2131365781);
                                                                                                                if (textView7 != null) {
                                                                                                                    i = 2131365794;
                                                                                                                    ImageView imageView6 = (ImageView) viewInflate.findViewById(2131365794);
                                                                                                                    if (imageView6 != null) {
                                                                                                                        i = 2131366286;
                                                                                                                        SeekBar seekBar = (SeekBar) viewInflate.findViewById(2131366286);
                                                                                                                        if (seekBar != null) {
                                                                                                                            i = 2131366360;
                                                                                                                            TextView textView8 = (TextView) viewInflate.findViewById(2131366360);
                                                                                                                            if (textView8 != null) {
                                                                                                                                i = 2131366800;
                                                                                                                                TextView textView9 = (TextView) viewInflate.findViewById(2131366800);
                                                                                                                                if (textView9 != null) {
                                                                                                                                    i = 2131366812;
                                                                                                                                    TextView textView10 = (TextView) viewInflate.findViewById(2131366812);
                                                                                                                                    if (textView10 != null) {
                                                                                                                                        return new b(imageView, imageView2, linearLayout, imageView3, linearLayout2, progressBar, linearLayout3, textView, progressBar2, linearLayout4, progressBar3, textView2, linearLayout5, linearLayout6, linearLayout7, remoteImageViewExtFindViewById, textView3, linearLayout8, imageView4, textView4, appCompatTextViewFindViewById, linearLayout9, textView5, imageView5, textView6, textView7, imageView6, seekBar, textView8, textView9, textView10);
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
