package com.aliexpress.component.media.old_version;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.MediaPlayer;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.widget.ImageView;
import android.widget.MediaController;
import android.widget.Toast;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.android.placeorder.types.ordertotal.OrderTotalData;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.framework.base.AEBasicActivity;
import com.aliexpress.service.utils.l;
import java.util.HashMap;
import java.util.Map;
import ke.i;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class VideoPlayActivity extends AEBasicActivity implements MediaPlayer.OnPreparedListener, MediaPlayer.OnCompletionListener, MediaPlayer.OnErrorListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static com.alibaba.felin.optional.dialog.b o;
    public Bundle a;
    public String b;
    public String c;
    public String d;
    public View e;
    public RemoteImageView f;
    public ImageView g;
    public ImageView h;
    public long i;
    public VideoTextureView k;
    public MediaController l;
    public NetworkChangeReceiver m;
    public String n;
    public final Handler j = new Handler(new a());
    Runnable runnableHiddenCloseButton = new e();

    public class NetworkChangeReceiver extends BroadcastReceiver {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public class a implements DialogInterface.OnClickListener {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public a() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-806180810")) {
                    iSurgeon.surgeon$dispatch("-806180810", new Object[]{this, dialogInterface, Integer.valueOf(i)});
                    return;
                }
                NetworkChangeReceiver networkChangeReceiver = NetworkChangeReceiver.this;
                if (VideoPlayActivity.this.k.isPlaying()) {
                    return;
                }
                VideoPlayActivity.this.k.start();
            }
        }

        public class b implements DialogInterface.OnClickListener {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public b() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1164758647")) {
                    iSurgeon.surgeon$dispatch("1164758647", new Object[]{this, dialogInterface, Integer.valueOf(i)});
                    return;
                }
                dialogInterface.dismiss();
                NetworkChangeReceiver networkChangeReceiver = NetworkChangeReceiver.this;
                if (VideoPlayActivity.this.k.isPlaying()) {
                    VideoPlayActivity.this.k.pause();
                }
            }
        }

        public class c implements DialogInterface.OnClickListener {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-1159269192")) {
                    iSurgeon.surgeon$dispatch("-1159269192", new Object[]{this, dialogInterface, Integer.valueOf(i)});
                } else {
                    dialogInterface.dismiss();
                }
            }
        }

        public NetworkChangeReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-282838316")) {
                iSurgeon.surgeon$dispatch("-282838316", new Object[]{this, context, intent});
                return;
            }
            try {
                NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
                if (activeNetworkInfo == null || !activeNetworkInfo.isConnectedOrConnecting()) {
                    if (VideoPlayActivity.this.k.isPlaying()) {
                        VideoPlayActivity.this.k.pause();
                    }
                    if (VideoPlayActivity.o != null) {
                        VideoPlayActivity.o.b();
                    }
                    AEBasicActivity aEBasicActivity = VideoPlayActivity.this;
                    VideoPlayActivity.access$800(aEBasicActivity, aEBasicActivity.getString(2131889843), null, null, VideoPlayActivity.this.getString(2131889876), new c());
                } else if (activeNetworkInfo.getType() != 1 && TextUtils.isEmpty(VideoPlayActivity.this.n)) {
                    if (VideoPlayActivity.this.k.isPlaying()) {
                        VideoPlayActivity.this.k.pause();
                    }
                    if (VideoPlayActivity.o != null) {
                        VideoPlayActivity.o.b();
                    }
                    AEBasicActivity aEBasicActivity2 = VideoPlayActivity.this;
                    VideoPlayActivity.access$800(aEBasicActivity2, aEBasicActivity2.getString(2131887110), VideoPlayActivity.this.getString(2131890257), new a(), VideoPlayActivity.this.getString(2131887146), new b());
                }
                l.a("ConnectionChangeReceiver", "onReceive", new Object[0]);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public class a implements Handler.Callback {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "502650705")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("502650705", new Object[]{this, message})).booleanValue();
            }
            return true;
        }
    }

    public class b implements View.OnTouchListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public b() {
        }

        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "82372017")) {
                return ((Boolean) iSurgeon.surgeon$dispatch("82372017", new Object[]{this, view, motionEvent})).booleanValue();
            }
            VideoPlayActivity videoPlayActivity = VideoPlayActivity.this;
            videoPlayActivity.j.removeCallbacks(videoPlayActivity.runnableHiddenCloseButton);
            if (videoPlayActivity.h.getVisibility() == 0) {
                videoPlayActivity.h.setVisibility(8);
            } else {
                videoPlayActivity.h.setVisibility(0);
                videoPlayActivity.j.postDelayed(videoPlayActivity.runnableHiddenCloseButton, OrderTotalData.PriceReminder.DEFAULT_DURATION_MS);
            }
            return false;
        }
    }

    public class c implements View.OnClickListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1821109504")) {
                iSurgeon.surgeon$dispatch("-1821109504", new Object[]{this, view});
                return;
            }
            HashMap map = new HashMap();
            VideoPlayActivity videoPlayActivity = VideoPlayActivity.this;
            if (videoPlayActivity.d != null) {
                map.put("productId", videoPlayActivity.d);
            }
            i.F(videoPlayActivity.getPage(), "videoDetailClose", map);
            videoPlayActivity.finish();
        }
    }

    public class d implements View.OnClickListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public class a implements Animation.AnimationListener {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;
            public final /* synthetic */ View a;

            public a(View view) {
                this.a = view;
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationEnd(Animation animation) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1750667339")) {
                    iSurgeon.surgeon$dispatch("1750667339", new Object[]{this, animation});
                } else {
                    this.a.setVisibility(8);
                }
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationRepeat(Animation animation) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-169785527")) {
                    iSurgeon.surgeon$dispatch("-169785527", new Object[]{this, animation});
                }
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationStart(Animation animation) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1554300132")) {
                    iSurgeon.surgeon$dispatch("1554300132", new Object[]{this, animation});
                }
            }
        }

        public d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "463753951")) {
                iSurgeon.surgeon$dispatch("463753951", new Object[]{this, view});
                return;
            }
            AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.1f);
            alphaAnimation.setDuration(1000L);
            view.startAnimation(alphaAnimation);
            alphaAnimation.setAnimationListener(new a(view));
            VideoPlayActivity videoPlayActivity = VideoPlayActivity.this;
            videoPlayActivity.k.setVideoPath(videoPlayActivity.b);
            videoPlayActivity.i = System.currentTimeMillis();
            videoPlayActivity.k.requestFocus();
        }
    }

    public class e implements Runnable {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public e() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            VideoPlayActivity videoPlayActivity = VideoPlayActivity.this;
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1610207566")) {
                iSurgeon.surgeon$dispatch("-1610207566", new Object[]{this});
                return;
            }
            try {
                if (videoPlayActivity.h != null) {
                    videoPlayActivity.h.setVisibility(8);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public static void access$800(Context context, String str, String str2, DialogInterface.OnClickListener onClickListener, String str3, DialogInterface.OnClickListener onClickListener2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "11763993")) {
            iSurgeon.surgeon$dispatch("11763993", new Object[]{context, str, str2, onClickListener, str3, onClickListener2});
            return;
        }
        com.alibaba.felin.optional.dialog.b bVar = new com.alibaba.felin.optional.dialog.b(context);
        o = bVar;
        bVar.a.j = str;
        if (!TextUtils.isEmpty(str2)) {
            o.e(str2, onClickListener);
        }
        if (!TextUtils.isEmpty(str3)) {
            o.g(str3, onClickListener2);
        }
        o.a.x = true;
        if (!(context instanceof Activity) || ((Activity) context).isFinishing()) {
            return;
        }
        o.i();
    }

    public Map<String, String> getKvMap() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1300621544")) {
            return (Map) iSurgeon.surgeon$dispatch("-1300621544", new Object[]{this});
        }
        if (TextUtils.isEmpty(this.d)) {
            return null;
        }
        HashMap map = new HashMap();
        map.put("productId", this.d);
        return map;
    }

    public String getPage() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1119719705") ? (String) iSurgeon.surgeon$dispatch("1119719705", new Object[]{this}) : "PlayVideo";
    }

    public /* bridge */ /* synthetic */ String getSPM_B() {
        return null;
    }

    public /* bridge */ /* synthetic */ boolean needContainerAutoSpmTrack() {
        return true;
    }

    public boolean needSpmTrack() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1218848753")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1218848753", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public boolean needTrack() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1824172197")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1824172197", new Object[]{this})).booleanValue();
        }
        return true;
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public void onCompletion(MediaPlayer mediaPlayer) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1275898076")) {
            iSurgeon.surgeon$dispatch("-1275898076", new Object[]{this, mediaPlayer});
            return;
        }
        try {
            l.a(((AEBasicActivity) this).TAG, "onCompletion called", new Object[0]);
            mediaPlayer.seekTo(0);
            this.g.setVisibility(0);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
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
    public void onCreate(Bundle bundle) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1274610513")) {
            iSurgeon.surgeon$dispatch("1274610513", new Object[]{this, bundle});
            return;
        }
        super.onCreate(bundle);
        getWindow().setFormat(-3);
        getWindow().setFlags(1024, 1024);
        if (getIntent() != null && getIntent().getExtras() != null) {
            Bundle extras = getIntent().getExtras();
            this.a = extras;
            this.b = extras.getString("videoUrl");
            this.c = this.a.getString("coverUrl");
            this.d = this.a.getString("productId");
            this.n = this.a.getString("useMobileNet");
        }
        setContentView(2131558477);
        this.k = (VideoTextureView) findViewById(2131368536);
        this.e = findViewById(2131364734);
        this.f = (RemoteImageView) findViewById(2131365885);
        this.g = (ImageView) findViewById(2131364457);
        ImageView imageView = (ImageView) findViewById(2131364455);
        this.h = imageView;
        imageView.setVisibility(8);
        if (TextUtils.isEmpty(this.c)) {
            this.f.setVisibility(8);
            this.e.setVisibility(0);
        } else {
            this.f.load(this.c);
            this.f.setVisibility(0);
            this.e.setVisibility(8);
        }
        try {
            MediaController mediaController = new MediaController(this);
            this.l = mediaController;
            mediaController.setVisibility(0);
            this.k.setMediaController(this.l);
            this.k.setOnPreparedListener(this);
            this.k.setOnCompletionListener(this);
            this.k.setOnErrorListener(this);
            this.k.requestFocus();
            this.k.setOnTouchListener(new b());
            this.h.setOnClickListener(new c());
            this.g.setOnClickListener(new d());
            if (com.alibaba.aliexpress.painter.util.c.f(this)) {
                this.k.setVideoPath(this.b);
                this.i = System.currentTimeMillis();
                this.g.setVisibility(8);
            } else {
                this.g.setVisibility(0);
            }
            this.m = new NetworkChangeReceiver();
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
            registerReceiver(this.m, intentFilter);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public void onDestroy() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "160489169")) {
            iSurgeon.surgeon$dispatch("160489169", new Object[]{this});
            return;
        }
        super.onDestroy();
        try {
            if (this.k.canPause()) {
                this.k.pause();
            }
            unregisterReceiver(this.m);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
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
    @Override // android.media.MediaPlayer.OnErrorListener
    public boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2107470904")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-2107470904", new Object[]{this, mediaPlayer, Integer.valueOf(i), Integer.valueOf(i2)})).booleanValue();
        }
        Toast.makeText((Context) this, 2131890696, 0).show();
        HashMap map = new HashMap();
        map.put("videoUrl", this.b);
        map.put("country", tg0.e.q().g());
        map.put("deviceId", ne.a.c(this));
        i.u("EVENT_VIDEO_ERROR", map);
        return true;
    }

    public void onPause() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "579548373")) {
            iSurgeon.surgeon$dispatch("579548373", new Object[]{this});
            return;
        }
        super.onPause();
        try {
            VideoTextureView videoTextureView = this.k;
            if (videoTextureView == null || !videoTextureView.isPlaying()) {
                return;
            }
            this.k.pause();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // android.media.MediaPlayer.OnPreparedListener
    public void onPrepared(MediaPlayer mediaPlayer) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "273593669")) {
            iSurgeon.surgeon$dispatch("273593669", new Object[]{this, mediaPlayer});
            return;
        }
        try {
            this.e.setVisibility(8);
            this.f.setVisibility(8);
            this.g.setVisibility(8);
            this.h.setVisibility(8);
            long jCurrentTimeMillis = System.currentTimeMillis() - this.i;
            this.k.seekTo(0);
            this.k.start();
            HashMap map = new HashMap();
            map.put("videoUrl", this.b);
            map.put("country", tg0.e.q().g());
            map.put("speed", jCurrentTimeMillis + InitSecurityBridge.BLANK_STRING);
            i.u("EVENT_VIDEO_LOAD", map);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public void onResume() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1861050414")) {
            iSurgeon.surgeon$dispatch("-1861050414", new Object[]{this});
        } else {
            super.onResume();
        }
    }

    public /* bridge */ /* synthetic */ boolean skipViewPagerTrack() {
        return false;
    }
}
