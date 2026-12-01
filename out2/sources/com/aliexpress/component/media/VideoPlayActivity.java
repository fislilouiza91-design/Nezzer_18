package com.aliexpress.component.media;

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
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.fragment.app.g0;
import com.alibaba.aliexpress.painter.util.c;
import com.alibaba.aliexpress.painter.widget.RemoteImageViewExt;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.app.init.tasks.InitSecurityBridge;
import com.aliexpress.component.media.video.AEVideoPlayerView;
import com.aliexpress.component.media.video.controller.TxVideoPlayerControllerView;
import com.aliexpress.component.media.video.manager.AEVideoPlayerManager;
import com.aliexpress.component.photopickerv2.bean.ImageSet;
import com.aliexpress.framework.base.AEBasicActivity;
import com.aliexpress.service.utils.l;
import java.util.HashMap;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.i;
import ne.a;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tg0.e;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\f\u0018\u0000 %2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0002&'B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\fH\u0017¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\fH\u0017¢\u0006\u0004\b\u0010\u0010\u000fJ'\u0010\u0015\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0011H\u0017¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u001d\u0010\u001d\u001a\u0010\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u001f\u0010\u0018J\u000f\u0010 \u001a\u00020\tH\u0016¢\u0006\u0004\b \u0010\u0006J\u000f\u0010!\u001a\u00020\tH\u0016¢\u0006\u0004\b!\u0010\u0006J\u000f\u0010\"\u001a\u00020\tH\u0014¢\u0006\u0004\b\"\u0010\u0006J\u000f\u0010#\u001a\u00020\tH\u0016¢\u0006\u0004\b#\u0010\u0006J\u000f\u0010$\u001a\u00020\tH\u0016¢\u0006\u0004\b$\u0010\u0006¨\u0006("}, d2 = {"Lcom/aliexpress/component/media/VideoPlayActivity;", "Lcom/aliexpress/framework/base/AEBasicActivity;", "Landroid/media/MediaPlayer$OnPreparedListener;", "Landroid/media/MediaPlayer$OnCompletionListener;", "Landroid/media/MediaPlayer$OnErrorListener;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Lkotlin/l;", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/media/MediaPlayer;", "mediaPlayer", "onCompletion", "(Landroid/media/MediaPlayer;)V", "onPrepared", InitSecurityBridge.BLANK_STRING, "what", "extra", InitSecurityBridge.BLANK_STRING, "onError", "(Landroid/media/MediaPlayer;II)Z", "needTrack", "()Z", InitSecurityBridge.BLANK_STRING, "getPage", "()Ljava/lang/String;", InitSecurityBridge.BLANK_STRING, "getKvMap", "()Ljava/util/Map;", "needSpmTrack", "onPause", "onResume", "onStop", "onBackPressed", "onDestroy", "Companion", "a", "NetworkChangeReceiver", "component-media_release"}, k = 1, mv = {1, 4, 0})
public final class VideoPlayActivity extends AEBasicActivity implements MediaPlayer.OnPreparedListener, MediaPlayer.OnCompletionListener, MediaPlayer.OnErrorListener {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion();
    public static com.alibaba.felin.optional.dialog.b k;
    public String a;
    public String b;
    public String c;
    public ImageView d;
    public long e;
    public AEVideoPlayerView f;
    public TxVideoPlayerControllerView g;
    public NetworkChangeReceiver h;
    public String i;
    public String j;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0080\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/aliexpress/component/media/VideoPlayActivity$NetworkChangeReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "(Lcom/aliexpress/component/media/VideoPlayActivity;)V", "Landroid/content/Context;", "context", "Landroid/content/Intent;", "intent", "Lkotlin/l;", "onReceive", "(Landroid/content/Context;Landroid/content/Intent;)V", "component-media_release"}, k = 1, mv = {1, 4, 0})
    public final class NetworkChangeReceiver extends BroadcastReceiver {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public static final class a implements DialogInterface.OnClickListener {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public a() {
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.TypeCastException */
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) throws TypeCastException {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-544518524")) {
                    iSurgeon.surgeon$dispatch("-544518524", new Object[]{this, dialogInterface, Integer.valueOf(i)});
                    return;
                }
                NetworkChangeReceiver networkChangeReceiver = NetworkChangeReceiver.this;
                AEVideoPlayerView aEVideoPlayerView = VideoPlayActivity.this.f;
                if (aEVideoPlayerView == null) {
                    i.m();
                    throw null;
                }
                if (aEVideoPlayerView.isPlaying()) {
                    return;
                }
                AEVideoPlayerView aEVideoPlayerView2 = VideoPlayActivity.this.f;
                if (aEVideoPlayerView2 != null) {
                    aEVideoPlayerView2.start();
                } else {
                    i.m();
                    throw null;
                }
            }
        }

        public static final class b implements DialogInterface.OnClickListener {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;

            public b() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "1426420933")) {
                    iSurgeon.surgeon$dispatch("1426420933", new Object[]{this, dialogInterface, Integer.valueOf(i)});
                    return;
                }
                dialogInterface.dismiss();
                NetworkChangeReceiver networkChangeReceiver = NetworkChangeReceiver.this;
                AEVideoPlayerView aEVideoPlayerView = VideoPlayActivity.this.f;
                if (aEVideoPlayerView == null) {
                    i.m();
                    throw null;
                }
                if (aEVideoPlayerView.isPlaying()) {
                    AEVideoPlayerView aEVideoPlayerView2 = VideoPlayActivity.this.f;
                    if (aEVideoPlayerView2 != null) {
                        aEVideoPlayerView2.pause();
                    } else {
                        i.m();
                        throw null;
                    }
                }
            }
        }

        public static final class c implements DialogInterface.OnClickListener {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;
            public static final c a = new c();

            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-897606906")) {
                    iSurgeon.surgeon$dispatch("-897606906", new Object[]{this, dialogInterface, Integer.valueOf(i)});
                } else {
                    dialogInterface.dismiss();
                }
            }
        }

        public NetworkChangeReceiver() {
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.TypeCastException */
        @Override // android.content.BroadcastReceiver
        public void onReceive(@NotNull Context context, @NotNull Intent intent) throws TypeCastException {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1811943142")) {
                iSurgeon.surgeon$dispatch("1811943142", new Object[]{this, context, intent});
                return;
            }
            i.g(context, "context");
            i.g(intent, "intent");
            try {
                Object systemService = context.getSystemService("connectivity");
                if (systemService == null) {
                    throw new TypeCastException("null cannot be cast to non-null type android.net.ConnectivityManager");
                }
                NetworkInfo activeNetworkInfo = ((ConnectivityManager) systemService).getActiveNetworkInfo();
                if (activeNetworkInfo == null || !activeNetworkInfo.isConnectedOrConnecting()) {
                    AEVideoPlayerView aEVideoPlayerView = VideoPlayActivity.this.f;
                    if (aEVideoPlayerView == null) {
                        i.m();
                        throw null;
                    }
                    if (aEVideoPlayerView.isPlaying()) {
                        AEVideoPlayerView aEVideoPlayerView2 = VideoPlayActivity.this.f;
                        if (aEVideoPlayerView2 == null) {
                            i.m();
                            throw null;
                        }
                        aEVideoPlayerView2.pause();
                    }
                    if (VideoPlayActivity.k != null) {
                        com.alibaba.felin.optional.dialog.b bVar = VideoPlayActivity.k;
                        if (bVar == null) {
                            i.m();
                            throw null;
                        }
                        bVar.b();
                    }
                    Companion companion = VideoPlayActivity.INSTANCE;
                    AEBasicActivity aEBasicActivity = VideoPlayActivity.this;
                    String string = aEBasicActivity.getString(2131889843);
                    i.b(string, "getString(R.string.no_network_tip)");
                    String string2 = VideoPlayActivity.this.getString(2131889876);
                    i.b(string2, "getString(R.string.ok)");
                    Companion.a(companion, aEBasicActivity, string, null, null, string2, c.a);
                } else if (activeNetworkInfo.getType() != 1 && TextUtils.isEmpty(VideoPlayActivity.this.i)) {
                    AEVideoPlayerView aEVideoPlayerView3 = VideoPlayActivity.this.f;
                    if (aEVideoPlayerView3 == null) {
                        i.m();
                        throw null;
                    }
                    if (aEVideoPlayerView3.isPlaying()) {
                        AEVideoPlayerView aEVideoPlayerView4 = VideoPlayActivity.this.f;
                        if (aEVideoPlayerView4 == null) {
                            i.m();
                            throw null;
                        }
                        aEVideoPlayerView4.pause();
                    }
                    if (VideoPlayActivity.k != null) {
                        com.alibaba.felin.optional.dialog.b bVar2 = VideoPlayActivity.k;
                        if (bVar2 == null) {
                            i.m();
                            throw null;
                        }
                        bVar2.b();
                    }
                    Companion companion2 = VideoPlayActivity.INSTANCE;
                    AEBasicActivity aEBasicActivity2 = VideoPlayActivity.this;
                    String string3 = aEBasicActivity2.getString(2131887110);
                    i.b(string3, "getString(R.string.c_media_not_wifi_warning)");
                    String string4 = VideoPlayActivity.this.getString(2131890257);
                    a aVar = new a();
                    String string5 = VideoPlayActivity.this.getString(2131887146);
                    i.b(string5, "getString(R.string.cancel)");
                    Companion.a(companion2, aEBasicActivity2, string3, string4, aVar, string5, new b());
                }
                l.a("ConnectionChangeReceiver", "onReceive", new Object[0]);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.aliexpress.component.media.VideoPlayActivity$a, reason: from kotlin metadata */
    public static final class Companion {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public static final void a(Companion companion, Context context, String str, String str2, NetworkChangeReceiver.a aVar, String str3, DialogInterface.OnClickListener onClickListener) {
            companion.getClass();
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "361674767")) {
                iSurgeon.surgeon$dispatch("361674767", new Object[]{companion, context, str, str2, aVar, str3, onClickListener});
                return;
            }
            VideoPlayActivity.k = new com.alibaba.felin.optional.dialog.b(context);
            com.alibaba.felin.optional.dialog.b bVar = VideoPlayActivity.k;
            if (bVar == null) {
                i.m();
                throw null;
            }
            bVar.a.j = str;
            if (!TextUtils.isEmpty(str2)) {
                com.alibaba.felin.optional.dialog.b bVar2 = VideoPlayActivity.k;
                if (bVar2 == null) {
                    i.m();
                    throw null;
                }
                if (str2 == null) {
                    i.m();
                    throw null;
                }
                bVar2.e(str2, aVar);
            }
            if (!TextUtils.isEmpty(str3)) {
                com.alibaba.felin.optional.dialog.b bVar3 = VideoPlayActivity.k;
                if (bVar3 == null) {
                    i.m();
                    throw null;
                }
                bVar3.g(str3, onClickListener);
            }
            com.alibaba.felin.optional.dialog.b bVar4 = VideoPlayActivity.k;
            if (bVar4 == null) {
                i.m();
                throw null;
            }
            bVar4.a.x = true;
            if (!(context instanceof Activity) || ((Activity) context).isFinishing()) {
                return;
            }
            com.alibaba.felin.optional.dialog.b bVar5 = VideoPlayActivity.k;
            if (bVar5 != null) {
                bVar5.i();
            } else {
                i.m();
                throw null;
            }
        }
    }

    public static final class b implements View.OnClickListener {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "1824522076")) {
                iSurgeon.surgeon$dispatch("1824522076", new Object[]{this, view});
                return;
            }
            VideoPlayActivity videoPlayActivity = VideoPlayActivity.this;
            AEVideoPlayerView aEVideoPlayerView = videoPlayActivity.f;
            if (aEVideoPlayerView != null) {
                aEVideoPlayerView.release();
            }
            HashMap map = new HashMap();
            if (videoPlayActivity.c != null) {
                String str = videoPlayActivity.c;
                if (str == null) {
                    i.m();
                    throw null;
                }
                map.put("productId", str);
            }
            ke.i.F(videoPlayActivity.getPage(), "videoDetailClose", map);
            videoPlayActivity.finish();
        }
    }

    @Nullable
    public Map<String, String> getKvMap() {
        HashMap map;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2070633046")) {
            return (Map) iSurgeon.surgeon$dispatch("-2070633046", new Object[]{this});
        }
        if (TextUtils.isEmpty(this.c)) {
            map = null;
        } else {
            map = new HashMap();
            String str = this.c;
            if (str == null) {
                str = ImageSet.ID_ALL_MEDIA;
            }
            map.put("productId", str);
        }
        if (!TextUtils.isEmpty(this.j)) {
            if (map == null) {
                map = new HashMap();
            }
            String str2 = this.j;
            if (str2 == null) {
                str2 = InitSecurityBridge.BLANK_STRING;
            }
            map.put("source", str2);
        }
        return map;
    }

    @NotNull
    public String getPage() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-126958805")) {
            return (String) iSurgeon.surgeon$dispatch("-126958805", new Object[]{this});
        }
        return !TextUtils.isEmpty(this.j) ? "VideoViewer" : "PlayVideo";
    }

    public /* bridge */ /* synthetic */ String getSPM_B() {
        return null;
    }

    public /* bridge */ /* synthetic */ boolean needContainerAutoSpmTrack() {
        return true;
    }

    public boolean needSpmTrack() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-174824189")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-174824189", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public boolean needTrack() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1359774601")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1359774601", new Object[]{this})).booleanValue();
        }
        return true;
    }

    public void onBackPressed() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-309307362")) {
            iSurgeon.surgeon$dispatch("-309307362", new Object[]{this});
        } else {
            super.onBackPressed();
            AEVideoPlayerManager.e.b();
        }
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    @Deprecated(message = "Controller does this")
    public void onCompletion(@NotNull MediaPlayer mediaPlayer) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "532250322")) {
            iSurgeon.surgeon$dispatch("532250322", new Object[]{this, mediaPlayer});
            return;
        }
        i.g(mediaPlayer, "mediaPlayer");
        try {
            l.a(((AEBasicActivity) this).TAG, "onCompletion called", new Object[0]);
            mediaPlayer.seekTo(0);
        } catch (Exception e) {
            e.printStackTrace();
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
    public void onCreate(@Nullable Bundle savedInstanceState) {
        Bundle extras;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "57327615")) {
            iSurgeon.surgeon$dispatch("57327615", new Object[]{this, savedInstanceState});
            return;
        }
        super.onCreate(savedInstanceState);
        getWindow().setFormat(-3);
        getWindow().setFlags(1024, 1024);
        Intent intent = getIntent();
        if (intent != null && (extras = intent.getExtras()) != null) {
            this.a = extras.getString("videoUrl");
            this.b = extras.getString("coverUrl");
            this.c = extras.getString("productId");
            this.i = extras.getString("useMobileNet");
            this.j = extras.getString("source");
        }
        setContentView(2131558478);
        this.f = (AEVideoPlayerView) findViewById(2131368536);
        ImageView imageView = (ImageView) findViewById(2131364455);
        this.d = imageView;
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        try {
            this.g = new TxVideoPlayerControllerView(this);
            if (!TextUtils.isEmpty(this.j)) {
                TxVideoPlayerControllerView txVideoPlayerControllerView = this.g;
                if (!g0.b(txVideoPlayerControllerView)) {
                    txVideoPlayerControllerView = null;
                }
                if (txVideoPlayerControllerView != null) {
                    txVideoPlayerControllerView.setFullScreenButtonVisible(false);
                }
            }
            TxVideoPlayerControllerView txVideoPlayerControllerView2 = this.g;
            RemoteImageViewExt remoteImageViewExtFindViewById = txVideoPlayerControllerView2 != null ? txVideoPlayerControllerView2.findViewById(2131363002) : null;
            if (!TextUtils.isEmpty(this.b) && remoteImageViewExtFindViewById != null) {
                remoteImageViewExtFindViewById.load(this.b);
                remoteImageViewExtFindViewById.setVisibility(0);
            } else if (remoteImageViewExtFindViewById != null) {
                remoteImageViewExtFindViewById.setVisibility(8);
            }
            TxVideoPlayerControllerView txVideoPlayerControllerView3 = this.g;
            if (txVideoPlayerControllerView3 != null) {
                txVideoPlayerControllerView3.setVisibility(0);
            }
            AEVideoPlayerView aEVideoPlayerView = this.f;
            if (aEVideoPlayerView == null) {
                i.m();
                throw null;
            }
            aEVideoPlayerView.setMController(this.g);
            AEVideoPlayerView aEVideoPlayerView2 = this.f;
            if (aEVideoPlayerView2 == null) {
                i.m();
                throw null;
            }
            aEVideoPlayerView2.requestFocus();
            ImageView imageView2 = this.d;
            if (imageView2 == null) {
                i.m();
                throw null;
            }
            imageView2.setOnClickListener(new b());
            AEVideoPlayerView aEVideoPlayerView3 = this.f;
            if (aEVideoPlayerView3 != null) {
                String str = this.a;
                if (str == null) {
                    i.m();
                    throw null;
                }
                aEVideoPlayerView3.setUp(str, null);
            }
            if (c.f(this)) {
                AEVideoPlayerView aEVideoPlayerView4 = this.f;
                if (aEVideoPlayerView4 == null) {
                    i.m();
                    throw null;
                }
                String str2 = this.a;
                if (str2 == null) {
                    i.m();
                    throw null;
                }
                aEVideoPlayerView4.setUp(str2, null);
                this.e = System.currentTimeMillis();
            }
            this.h = new NetworkChangeReceiver();
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
            registerReceiver(this.h, intentFilter);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void onDestroy() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-950531329")) {
            iSurgeon.surgeon$dispatch("-950531329", new Object[]{this});
            return;
        }
        super.onDestroy();
        try {
            AEVideoPlayerView aEVideoPlayerView = this.f;
            if (aEVideoPlayerView != null) {
                aEVideoPlayerView.release();
            }
            unregisterReceiver(this.h);
        } catch (Exception e) {
            e.printStackTrace();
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
    @Deprecated(message = "Controller does this")
    public boolean onError(@NotNull MediaPlayer mediaPlayer, int what, int extra) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1827720486")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1827720486", new Object[]{this, mediaPlayer, Integer.valueOf(what), Integer.valueOf(extra)})).booleanValue();
        }
        i.g(mediaPlayer, "mediaPlayer");
        Toast.makeText((Context) this, 2131890696, 0).show();
        HashMap map = new HashMap();
        String str = this.a;
        if (str == null) {
            str = "unknown resource";
        }
        map.put("videoUrl", str);
        e eVarQ = e.q();
        i.b(eVarQ, "CountryManager.getInstance()");
        String strG = eVarQ.g();
        i.b(strG, "CountryManager.getInstance().countryCode");
        map.put("country", strG);
        String strC = a.c(this);
        i.b(strC, "WdmDeviceIdUtils.getWdmDeviceId(this)");
        map.put("deviceId", strC);
        ke.i.u("EVENT_VIDEO_ERROR", map);
        return true;
    }

    public void onPause() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1995150467")) {
            iSurgeon.surgeon$dispatch("1995150467", new Object[]{this});
            return;
        }
        super.onPause();
        try {
            AEVideoPlayerView aEVideoPlayerView = this.f;
            if (aEVideoPlayerView != null) {
                aEVideoPlayerView.pause();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // android.media.MediaPlayer.OnPreparedListener
    @Deprecated(message = "Controller does this")
    public void onPrepared(@NotNull MediaPlayer mediaPlayer) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "355922035")) {
            iSurgeon.surgeon$dispatch("355922035", new Object[]{this, mediaPlayer});
            return;
        }
        i.g(mediaPlayer, "mediaPlayer");
        try {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.e;
            HashMap map = new HashMap();
            String str = this.a;
            if (str == null) {
                str = "unknown resource";
            }
            map.put("videoUrl", str);
            e eVarQ = e.q();
            i.b(eVarQ, "CountryManager.getInstance()");
            String strG = eVarQ.g();
            i.b(strG, "CountryManager.getInstance().countryCode");
            map.put("country", strG);
            map.put("speed", String.valueOf(jCurrentTimeMillis) + InitSecurityBridge.BLANK_STRING);
            ke.i.u("EVENT_VIDEO_LOAD", map);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void onResume() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-927058460")) {
            iSurgeon.surgeon$dispatch("-927058460", new Object[]{this});
        } else {
            super.onResume();
        }
    }

    public void onStop() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "355641583")) {
            iSurgeon.surgeon$dispatch("355641583", new Object[]{this});
        } else {
            super/*com.aliexpress.framework.base.BaseSupervisorActivity*/.onStop();
            AEVideoPlayerManager.e.c();
        }
    }

    public /* bridge */ /* synthetic */ boolean skipViewPagerTrack() {
        return false;
    }
}
