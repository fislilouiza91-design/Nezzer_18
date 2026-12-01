package com.aliexpress.common.track;

import android.app.Activity;
import android.content.Intent;
import android.view.MenuItem;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.w;
import androidx.lifecycle.x;
import com.alibaba.aliexpress.masonry.track.visibility.VisibilityLifecycle;
import com.alibaba.aliexpress.masonry.track.visibility.c;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.aliexpress.module.launcher.BaseInitApplication;
import com.aliexpress.service.utils.l;
import com.taobao.statistic.CT;
import java.util.HashMap;
import java.util.Map;
import ke.e;
import ke.f;
import ke.i;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public final class PageSpmTrackerManager {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public static volatile boolean a;

    @NotNull
    public static final Companion b = new Companion();

    public static final class Companion {
        private static transient /* synthetic */ ISurgeon $surgeonFlag;

        public static final class a implements c {
            private static transient /* synthetic */ ISurgeon $surgeonFlag;
            public final /* synthetic */ Fragment a;

            public a(Fragment fragment) {
                this.a = fragment;
            }

            public final void onInVisible(@Nullable le.a aVar) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "136226544")) {
                    iSurgeon.surgeon$dispatch("136226544", new Object[]{this, aVar});
                    return;
                }
                e eVar = this.a;
                f fVar = (f) eVar;
                if (!fVar.needTrack() || fVar.skipViewPagerTrack()) {
                    return;
                }
                FragmentActivity activity = eVar.getActivity();
                HashMap map = i.a;
                if (activity != null && fVar.getSpmTracker() != null) {
                    i.P(activity, fVar);
                }
                i.A(eVar, false);
            }

            public final void onVisible(@Nullable le.a aVar) {
                Map kvMap;
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "618282987")) {
                    iSurgeon.surgeon$dispatch("618282987", new Object[]{this, aVar});
                    return;
                }
                f fVar = this.a;
                f fVar2 = fVar;
                if (!fVar2.needTrack() || fVar2.skipViewPagerTrack()) {
                    return;
                }
                e eVar = (e) fVar;
                i.Q(eVar);
                try {
                    kvMap = fVar.getKvMap();
                } catch (Exception e) {
                    l.c("PageSpmTrackerManager", a8.a.a("getKvMap has exception", e), new Object[0]);
                    kvMap = null;
                }
                i.z(eVar, false, kvMap);
            }

            public final void onVisibleChanged(@Nullable le.a aVar, @NotNull VisibilityLifecycle.VisibleState visibleState) {
                ISurgeon iSurgeon = $surgeonFlag;
                if (InstrumentAPI.support(iSurgeon, "-482598690")) {
                    iSurgeon.surgeon$dispatch("-482598690", new Object[]{this, aVar, visibleState});
                } else {
                    kotlin.jvm.internal.i.f(visibleState, "p1");
                }
            }
        }

        public static final void a(Activity activity) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-180902751")) {
                iSurgeon.surgeon$dispatch("-180902751", new Object[]{PageSpmTrackerManager.b, activity});
            } else if ((activity instanceof le.a) && (activity instanceof f)) {
                ((le.a) activity).getVisibilityLifecycle().b(new b(activity, (f) activity));
            }
        }

        @JvmStatic
        public final void b(@NotNull final Fragment fragment) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-836466648")) {
                iSurgeon.surgeon$dispatch("-836466648", new Object[]{this, fragment});
            } else {
                ((le.a) fragment).getVisibilityLifecycle().b(new a(fragment));
                fragment.getLifecycle().a(new w() { // from class: com.aliexpress.common.track.PageSpmTrackerManager$Companion$bindFragment$2
                    private static transient /* synthetic */ ISurgeon $surgeonFlag;

                    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
                    public final void onCreate(@NotNull x source) {
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "-104557732")) {
                            iSurgeon2.surgeon$dispatch("-104557732", new Object[]{this, source});
                        } else {
                            kotlin.jvm.internal.i.f(source, "source");
                            i.Q(fragment);
                        }
                    }

                    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                    public final void onDestroy(@NotNull x source) {
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "-595292022")) {
                            iSurgeon2.surgeon$dispatch("-595292022", new Object[]{this, source});
                        } else {
                            kotlin.jvm.internal.i.f(source, "source");
                        }
                    }

                    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
                    public final void onPause(@NotNull x source) {
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "-404680826")) {
                            iSurgeon2.surgeon$dispatch("-404680826", new Object[]{this, source});
                        } else {
                            kotlin.jvm.internal.i.f(source, "source");
                        }
                    }

                    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
                    public final void onResume(@NotNull x source) {
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "-1014575667")) {
                            iSurgeon2.surgeon$dispatch("-1014575667", new Object[]{this, source});
                        } else {
                            kotlin.jvm.internal.i.f(source, "source");
                        }
                    }

                    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
                    public final void onStop(@NotNull x source) {
                        ISurgeon iSurgeon2 = $surgeonFlag;
                        if (InstrumentAPI.support(iSurgeon2, "-968724510")) {
                            iSurgeon2.surgeon$dispatch("-968724510", new Object[]{this, source});
                        } else {
                            kotlin.jvm.internal.i.f(source, "source");
                        }
                    }
                });
            }
        }

        @JvmStatic
        public final void c(@NotNull BaseInitApplication baseInitApplication) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "40160914")) {
                iSurgeon.surgeon$dispatch("40160914", new Object[]{this, baseInitApplication});
                return;
            }
            kotlin.jvm.internal.i.f(baseInitApplication, "application");
            if (PageSpmTrackerManager.a) {
                return;
            }
            PageSpmTrackerManager.a = true;
            baseInitApplication.registerActivityLifecycleCallbacks(new com.aliexpress.common.track.a());
        }

        @JvmStatic
        public final void d(@Nullable Intent intent, @NotNull f fVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "42255103")) {
                iSurgeon.surgeon$dispatch("42255103", new Object[]{this, intent, fVar});
                return;
            }
            if (intent != null) {
                try {
                    if (intent.getBooleanExtra("ignoreSpm", false)) {
                        return;
                    }
                    i.r(intent, fVar);
                } catch (Exception e) {
                    l.d("PageSpmTrackerManager", e, new Object[0]);
                }
            }
        }

        @JvmStatic
        public final void e(@NotNull MenuItem menuItem, @NotNull f fVar) {
            ISurgeon iSurgeon = $surgeonFlag;
            if (InstrumentAPI.support(iSurgeon, "-1094904975")) {
                iSurgeon.surgeon$dispatch("-1094904975", new Object[]{this, menuItem, fVar});
                return;
            }
            kotlin.jvm.internal.i.f(menuItem, "item");
            HashMap map = new HashMap();
            try {
                map.put("MenuItem", String.valueOf(menuItem.getTitle()));
                i.C(fVar.getPage(), CT.MenuItem, "OptionsMenu", map);
            } catch (Exception e) {
                l.d("PageSpmTrackerManager", e, new Object[0]);
            }
        }
    }

    @JvmStatic
    public static final void a(@NotNull Fragment fragment) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1832091728")) {
            iSurgeon.surgeon$dispatch("-1832091728", new Object[]{fragment});
        } else {
            b.b(fragment);
        }
    }

    @JvmStatic
    public static final void b(@Nullable Intent intent, @NotNull f fVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1258866823")) {
            iSurgeon.surgeon$dispatch("1258866823", new Object[]{intent, fVar});
        } else {
            b.d(intent, fVar);
        }
    }

    @JvmStatic
    public static final void c(@NotNull MenuItem menuItem, @NotNull f fVar) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-706426119")) {
            iSurgeon.surgeon$dispatch("-706426119", new Object[]{menuItem, fVar});
        } else {
            b.e(menuItem, fVar);
        }
    }
}
