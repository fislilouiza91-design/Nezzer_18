package com.alibaba.aliexpresshd.home.ui;

import android.os.Build;
import android.os.Bundle;
import android.view.View;
import androidx.core.content.ContextCompat;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.aliexpresshd.home.splash.pojo.SplashScreen;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.framework.base.AEBasicActivity;
import com.aliexpress.module.home.service.IHomeService;
import com.aliexpress.service.nav.Nav;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\n\u0010\u0003¨\u0006\u000b"}, d2 = {"Lcom/alibaba/aliexpresshd/home/ui/PlaceholderActivity;", "Lcom/aliexpress/framework/base/AEBasicActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Lkotlin/l;", "onCreate", "(Landroid/os/Bundle;)V", "onBackPressed", "onDestroy", "home-entrance_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class PlaceholderActivity extends AEBasicActivity {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final kotlin.e f8492a = kotlin.f.b(new kv1.a<RemoteImageView>() { // from class: com.alibaba.aliexpresshd.home.ui.PlaceholderActivity$image$2
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        {
            super(0);
        }

        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final RemoteImageView m187invoke() {
            ISurgeon iSurgeon = $surgeonFlag;
            return InstrumentAPI.support(iSurgeon, "115213395") ? (RemoteImageView) iSurgeon.surgeon$dispatch("115213395", new Object[]{this}) : (RemoteImageView) this.this$0.findViewById(2131363901);
        }
    });

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public SplashScreen.Screen f8493b;

    public static void n(PlaceholderActivity placeholderActivity, View view) {
        String str;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1488230510")) {
            iSurgeon.surgeon$dispatch("-1488230510", new Object[]{placeholderActivity, view});
            return;
        }
        SplashScreen.Screen screen = placeholderActivity.f8493b;
        if (screen == null || (str = screen.destinationUrl) == null) {
            return;
        }
        Nav.d(placeholderActivity).z(str);
    }

    public void _$_clearFindViewByIdCache() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1429488099")) {
            iSurgeon.surgeon$dispatch("-1429488099", new Object[]{this});
        }
    }

    public /* bridge */ /* synthetic */ String getSPM_B() {
        return null;
    }

    public /* bridge */ /* synthetic */ boolean needContainerAutoSpmTrack() {
        return true;
    }

    public final RemoteImageView o() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "997157739")) {
            return (RemoteImageView) iSurgeon.surgeon$dispatch("997157739", new Object[]{this});
        }
        Object value = this.f8492a.getValue();
        kotlin.jvm.internal.i.e(value, "<get-image>(...)");
        return (RemoteImageView) value;
    }

    public void onBackPressed() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1236090144")) {
            iSurgeon.surgeon$dispatch("1236090144", new Object[]{this});
        } else if (com.alibaba.droid.ripper.c.getServiceInstance(IHomeService.class).isMainOpened()) {
            vm.e.a().c(new dh.m());
        } else {
            super.onBackPressed();
        }
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-129386111")) {
            iSurgeon.surgeon$dispatch("-129386111", new Object[]{this, savedInstanceState});
            return;
        }
        super.onCreate(savedInstanceState);
        setContentView(2131558512);
        ISurgeon iSurgeon2 = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon2, "-467048342")) {
            iSurgeon2.surgeon$dispatch("-467048342", new Object[]{this});
        } else {
            if (Build.VERSION.SDK_INT >= 23) {
                oi.d.e(getResources().getColor(2131101134), 0, this);
            } else {
                oi.d.e(getResources().getColor(2131099903), 112, this);
            }
            oi.d.g(this);
        }
        com.aliexpress.service.utils.k.e("1");
        SplashScreen splashScreenI = com.alibaba.aliexpresshd.home.splash.d.i();
        if ((splashScreenI == null ? null : splashScreenI.screens) != null && splashScreenI.screens.size() > 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            for (SplashScreen.Screen screen : splashScreenI.screens) {
                if (screen != null) {
                    ISurgeon iSurgeon3 = $surgeonFlag;
                    if (InstrumentAPI.support(iSurgeon3, "903360609") ? ((Boolean) iSurgeon3.surgeon$dispatch("903360609", new Object[]{this, screen, Long.valueOf(jCurrentTimeMillis)})).booleanValue() : jCurrentTimeMillis >= screen.startTime && jCurrentTimeMillis <= screen.endTime) {
                        String str = screen.splashType;
                        ISurgeon iSurgeon4 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon4, "-1917157482") ? ((Boolean) iSurgeon4.surgeon$dispatch("-1917157482", new Object[]{this, str})).booleanValue() : "fullScreen".equals(str)) {
                            this.f8493b = screen;
                            break;
                        }
                    } else {
                        continue;
                    }
                }
            }
        }
        o().setImageDrawable(ContextCompat.c.b(this, 2131230848));
        o().setOnClickListener(new be1.p(this, 1));
        SplashScreen.Screen screen2 = this.f8493b;
        String str2 = screen2 != null ? screen2.url : null;
        if (str2 == null) {
            return;
        }
        o().load(str2);
    }

    public void onDestroy() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "2082717953")) {
            iSurgeon.surgeon$dispatch("2082717953", new Object[]{this});
        } else {
            super.onDestroy();
        }
    }

    public /* bridge */ /* synthetic */ boolean skipViewPagerTrack() {
        return false;
    }
}
