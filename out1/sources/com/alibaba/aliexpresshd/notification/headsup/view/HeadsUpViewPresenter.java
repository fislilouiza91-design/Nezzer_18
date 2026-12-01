package com.alibaba.aliexpresshd.notification.headsup.view;

import android.animation.ObjectAnimator;
import android.content.pm.PackageManager;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.aliexpress.painter.image.request.RequestParams;
import com.alibaba.aliexpress.painter.image.scale.PainterScaleType;
import com.alibaba.aliexpresshd.data.model.AgooPushMessage;
import com.alibaba.aliexpresshd.data.model.AgooPushMessageBody;
import com.alibaba.aliexpresshd.data.model.AgooPushMessageBodyContent;
import com.alibaba.aliexpresshd.notification.headsup.c;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.AEApp;
import eu0.i;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;
import te.g;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class HeadsUpViewPresenter {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final AEApp f8611a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public c f8612b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public com.alibaba.aliexpresshd.notification.headsup.b f8613c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HeadsUpSwipeContainer f8614d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final View f8615e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ImageView f8616f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final View f8617g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final View f8618h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final View f8619i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final View f8620j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ImageView f8621k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @Nullable
    public a f8622l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @Nullable
    public pg.a f8623m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @Nullable
    public ObjectAnimator f8624n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f8625o = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f8626p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f8627q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public WeakReference<Drawable> f8628r;

    @Retention(RetentionPolicy.SOURCE)
    public @interface HeadsUpDismissType {
    }

    public class a implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ boolean f8629a;

        public a(boolean z10) {
            this.f8629a = z10;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "115852296")) {
                iSurgeon.surgeon$dispatch("115852296", new Object[]{this});
                return;
            }
            HeadsUpViewPresenter headsUpViewPresenter = HeadsUpViewPresenter.this;
            headsUpViewPresenter.f8622l = null;
            headsUpViewPresenter.e(100, this.f8629a);
            headsUpViewPresenter.f8625o = 3;
        }
    }

    public HeadsUpViewPresenter(@NonNull AEApp aEApp) {
        View viewInflate;
        String str;
        this.f8611a = aEApp;
        if (Build.VERSION.SDK_INT == 23 && (str = Build.MODEL) != null && str.startsWith("SM-")) {
            viewInflate = LayoutInflater.from(aEApp).inflate(2131559669, (ViewGroup) null);
            sf.a.a("push_flow_headsUp", "Build view fro sam 6.x");
        } else {
            viewInflate = LayoutInflater.from(aEApp).inflate(2131559668, (ViewGroup) null);
            sf.a.a("push_flow_headsUp", "Build view normal");
        }
        this.f8615e = viewInflate.findViewById(2131362901);
        this.f8616f = (ImageView) viewInflate.findViewById(2131362241);
        this.f8617g = viewInflate.findViewById(2131363754);
        this.f8618h = viewInflate.findViewById(2131363045);
        this.f8619i = viewInflate.findViewById(2131366812);
        this.f8620j = viewInflate.findViewById(2131362924);
        this.f8621k = (ImageView) viewInflate.findViewById(2131362331);
        HeadsUpSwipeContainer headsUpSwipeContainer = (HeadsUpSwipeContainer) viewInflate;
        this.f8614d = headsUpSwipeContainer;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-42473421")) {
            iSurgeon.surgeon$dispatch("-42473421", new Object[]{this});
        } else {
            headsUpSwipeContainer.setOnDismissListener(new com.alibaba.aliexpresshd.notification.headsup.view.a(this));
            headsUpSwipeContainer.setOnStateChangedListener(new b(this));
        }
    }

    public static void a(HeadsUpViewPresenter headsUpViewPresenter, int i10) {
        headsUpViewPresenter.getClass();
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1757046752")) {
            iSurgeon.surgeon$dispatch("1757046752", new Object[]{headsUpViewPresenter, Integer.valueOf(i10)});
            return;
        }
        View view = headsUpViewPresenter.f8615e;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "translationY", -view.getHeight(), 0.0f);
        objectAnimatorOfFloat.setDuration(300L);
        objectAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
        objectAnimatorOfFloat.addListener(new pg.b(headsUpViewPresenter, i10));
        objectAnimatorOfFloat.start();
        headsUpViewPresenter.f8624n = objectAnimatorOfFloat;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:51:0x00d9  */
    public final void b(@NonNull AgooPushMessage agooPushMessage) {
        Drawable drawableLoadIcon;
        byte b10;
        boolean zBooleanValue;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "756733636")) {
            iSurgeon.surgeon$dispatch("756733636", new Object[]{this, agooPushMessage});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-698258960")) {
            iSurgeon2.surgeon$dispatch("-698258960", new Object[]{this});
        } else {
            ISurgeon iSurgeon3 = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon3, "-1882102954")) {
                drawableLoadIcon = (Drawable) iSurgeon3.surgeon$dispatch("-1882102954", new Object[]{this});
            } else {
                WeakReference<Drawable> weakReference = this.f8628r;
                if (weakReference == null || (drawableLoadIcon = weakReference.get()) == null) {
                    ISurgeon iSurgeon4 = $surgeonFlag;
                    boolean zSupport = InstrumentAPI.support(iSurgeon4, "110938183");
                    AEApp aEApp = this.f8611a;
                    if (zSupport) {
                        drawableLoadIcon = (Drawable) iSurgeon4.surgeon$dispatch("110938183", new Object[]{aEApp});
                    } else {
                        try {
                            drawableLoadIcon = aEApp.getPackageManager().getApplicationInfo(aEApp.getPackageName(), 0).loadIcon(aEApp.getPackageManager());
                        } catch (PackageManager.NameNotFoundException e10) {
                            i.a("HeadsUpViewPresenter_getApplicationIcon", e10);
                            e10.printStackTrace();
                            drawableLoadIcon = null;
                        }
                    }
                    if (drawableLoadIcon != null) {
                        this.f8628r = new WeakReference<>(drawableLoadIcon);
                    }
                }
            }
            ImageView imageView = this.f8616f;
            if (drawableLoadIcon != null) {
                imageView.setVisibility(0);
                imageView.setImageDrawable(drawableLoadIcon);
            } else {
                imageView.setVisibility(8);
            }
        }
        AgooPushMessageBody body = agooPushMessage.getBody();
        if (body == null) {
            f();
            return;
        }
        String templateType = body.getTemplateType();
        if (TextUtils.isEmpty(templateType)) {
            i(body);
            return;
        }
        switch (templateType) {
            case "1":
                b10 = 2;
                break;
            case "2":
                b10 = 0;
                break;
            case "3":
                b10 = 1;
                break;
            default:
                b10 = -1;
                break;
        }
        if (b10 != 0 && b10 != 1) {
            i(body);
            return;
        }
        ISurgeon iSurgeon5 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon5, "1192378638")) {
            zBooleanValue = ((Boolean) iSurgeon5.surgeon$dispatch("1192378638", new Object[]{this, body})).booleanValue();
        } else {
            AgooPushMessageBodyContent content = body.getContent();
            zBooleanValue = content == null ? false : !TextUtils.isEmpty(g(content));
        }
        if (!zBooleanValue) {
            i(body);
            return;
        }
        ISurgeon iSurgeon6 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon6, "86681433")) {
            iSurgeon6.surgeon$dispatch("86681433", new Object[]{this, body});
            return;
        }
        AgooPushMessageBodyContent content2 = body.getContent();
        if (content2 == null) {
            f();
            return;
        }
        o(content2.getTitle());
        m(content2.getBody());
        h(g(content2));
    }

    public final HeadsUpSwipeContainer c() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-510375312") ? (HeadsUpSwipeContainer) iSurgeon.surgeon$dispatch("-510375312", new Object[]{this}) : this.f8614d;
    }

    public final void d() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-754127322")) {
            iSurgeon.surgeon$dispatch("-754127322", new Object[]{this});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-1903064722")) {
            iSurgeon2.surgeon$dispatch("-1903064722", new Object[]{this, Boolean.FALSE});
        } else {
            e(1000, false);
        }
    }

    public final void e(int i10, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1134565205")) {
            iSurgeon.surgeon$dispatch("1134565205", new Object[]{this, Boolean.valueOf(z10), Integer.valueOf(i10)});
            return;
        }
        s();
        if (!z10) {
            c cVar = this.f8612b;
            if (cVar != null) {
                cVar.a(i10, this.f8614d);
                return;
            }
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "351927739")) {
            iSurgeon2.surgeon$dispatch("351927739", new Object[]{this, Integer.valueOf(i10)});
            return;
        }
        View view = this.f8615e;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "translationY", 0.0f, -view.getHeight());
        objectAnimatorOfFloat.setDuration(300L);
        objectAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
        objectAnimatorOfFloat.addListener(new pg.c(this, i10));
        objectAnimatorOfFloat.start();
        this.f8624n = objectAnimatorOfFloat;
    }

    public final void f() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "504748785")) {
            iSurgeon.surgeon$dispatch("504748785", new Object[]{this});
            return;
        }
        this.f8619i.setVisibility(8);
        this.f8620j.setVisibility(8);
        this.f8621k.setVisibility(8);
    }

    @Nullable
    public final String g(@NonNull AgooPushMessageBodyContent agooPushMessageBodyContent) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "977883475")) {
            return (String) iSurgeon.surgeon$dispatch("977883475", new Object[]{this, agooPushMessageBodyContent});
        }
        JSONArray images = agooPushMessageBodyContent.getImages();
        if (images == null || images.isEmpty()) {
            return null;
        }
        Object obj = images.get(0);
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    public final void h(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-475030085")) {
            iSurgeon.surgeon$dispatch("-475030085", new Object[]{this, str});
            return;
        }
        boolean zIsEmpty = TextUtils.isEmpty(str);
        ImageView imageView = this.f8621k;
        if (zIsEmpty) {
            imageView.setVisibility(8);
        } else {
            imageView.setVisibility(0);
            g.n().q(imageView, RequestParams.p().w0(PainterScaleType.FIT_CENTER).O0(str));
        }
    }

    public final void i(@NonNull AgooPushMessageBody agooPushMessageBody) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2128686362")) {
            iSurgeon.surgeon$dispatch("-2128686362", new Object[]{this, agooPushMessageBody});
            return;
        }
        sf.a.a("push_flow_headsUp", "setContentWithSystemStyle");
        o(agooPushMessageBody.getTitle());
        m(agooPushMessageBody.getText());
        h(agooPushMessageBody.getImg());
    }

    public final void j(com.alibaba.aliexpresshd.notification.headsup.a aVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1065249908")) {
            iSurgeon.surgeon$dispatch("-1065249908", new Object[]{this, aVar});
        } else {
            this.f8615e.setOnClickListener(aVar);
        }
    }

    public final void k(@Nullable c cVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2124113471")) {
            iSurgeon.surgeon$dispatch("-2124113471", new Object[]{this, cVar});
        } else {
            this.f8612b = cVar;
        }
    }

    public final void l(@Nullable com.alibaba.aliexpresshd.notification.headsup.b bVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1463859739")) {
            iSurgeon.surgeon$dispatch("-1463859739", new Object[]{this, bVar});
        } else {
            this.f8613c = bVar;
        }
    }

    public final void m(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-510566962")) {
            iSurgeon.surgeon$dispatch("-510566962", new Object[]{this, str});
            return;
        }
        boolean zIsEmpty = TextUtils.isEmpty(str);
        View view = this.f8620j;
        if (zIsEmpty) {
            view.setVisibility(8);
        } else {
            view.setVisibility(0);
            n(view, str);
        }
    }

    public final void n(View view, String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1170187689")) {
            iSurgeon.surgeon$dispatch("1170187689", new Object[]{this, view, str});
            return;
        }
        if (view == null || str == null) {
            return;
        }
        if (view instanceof TextView) {
            ((TextView) view).setText(str);
        } else if (view instanceof CustomTextView) {
            ((CustomTextView) view).setText(str);
        }
    }

    public final void o(String str) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-582856804")) {
            iSurgeon.surgeon$dispatch("-582856804", new Object[]{this, str});
            return;
        }
        boolean zIsEmpty = TextUtils.isEmpty(str);
        View view = this.f8619i;
        if (zIsEmpty) {
            view.setVisibility(8);
        } else {
            view.setVisibility(0);
            n(view, str);
        }
    }

    public final void p(int i10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1622934532")) {
            iSurgeon.surgeon$dispatch("-1622934532", new Object[]{this, Integer.valueOf(i10), Boolean.TRUE});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-478224653")) {
            iSurgeon2.surgeon$dispatch("-478224653", new Object[]{this});
        } else {
            s();
            this.f8614d.resetChild();
            this.f8625o = 0;
        }
        pg.a aVar = new pg.a(this, i10);
        this.f8623m = aVar;
        View view = this.f8615e;
        view.getViewTreeObserver().addOnPreDrawListener(aVar);
        view.invalidate();
    }

    public final void q(int i10, boolean z10) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2122705046")) {
            iSurgeon.surgeon$dispatch("2122705046", new Object[]{this, Integer.valueOf(i10), Boolean.valueOf(z10)});
            return;
        }
        r();
        if (i10 <= 0) {
            return;
        }
        this.f8625o = 1;
        this.f8626p = i10;
        this.f8627q = z10;
        a aVar = new a(z10);
        this.f8622l = aVar;
        this.f8615e.postDelayed(aVar, i10);
    }

    public final void r() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-767687413")) {
            iSurgeon.surgeon$dispatch("-767687413", new Object[]{this});
            return;
        }
        a aVar = this.f8622l;
        if (aVar != null) {
            this.f8615e.removeCallbacks(aVar);
            this.f8622l = null;
        }
    }

    public final void s() {
        View view;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-384833767")) {
            iSurgeon.surgeon$dispatch("-384833767", new Object[]{this});
            return;
        }
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "1611134474")) {
            iSurgeon2.surgeon$dispatch("1611134474", new Object[]{this});
        } else if (this.f8623m != null && (view = this.f8615e) != null) {
            view.getViewTreeObserver().removeOnPreDrawListener(this.f8623m);
            this.f8623m = null;
        }
        ISurgeon iSurgeon3 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon3, "1025020926")) {
            iSurgeon3.surgeon$dispatch("1025020926", new Object[]{this});
        } else {
            ObjectAnimator objectAnimator = this.f8624n;
            if (objectAnimator != null) {
                if (objectAnimator.isStarted()) {
                    objectAnimator.removeAllListeners();
                    objectAnimator.cancel();
                }
                this.f8624n = null;
            }
        }
        r();
    }
}
