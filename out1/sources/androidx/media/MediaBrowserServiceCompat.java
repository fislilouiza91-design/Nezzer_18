package androidx.media;

import android.annotation.SuppressLint;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.media.browse.MediaBrowser;
import android.media.session.MediaSessionManager;
import android.os.Binder;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.Parcel;
import android.os.RemoteException;
import android.service.media.MediaBrowserService;
import android.support.v4.media.MediaBrowserCompat;
import android.support.v4.media.session.IMediaSession;
import android.support.v4.media.session.MediaSessionCompat;
import android.support.v4.os.ResultReceiver;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.appcompat.widget.ActivityChooserView;
import androidx.core.util.Pair;
import com.alibaba.fastjson.parser.JSONToken;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public abstract class MediaBrowserServiceCompat extends Service {

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static final String KEY_MEDIA_ITEM = "media_item";

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static final String KEY_SEARCH_RESULTS = "search_results";

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static final int RESULT_ERROR = -1;
    static final int RESULT_FLAG_ON_LOAD_ITEM_NOT_IMPLEMENTED = 2;
    static final int RESULT_FLAG_ON_SEARCH_NOT_IMPLEMENTED = 4;
    static final int RESULT_FLAG_OPTION_NOT_HANDLED = 1;

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static final int RESULT_OK = 0;

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static final int RESULT_PROGRESS_UPDATE = 1;
    public static final String SERVICE_INTERFACE = "android.media.browse.MediaBrowserService";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public h f3007a;
    f mCurConnection;
    MediaSessionCompat.Token mSession;
    static final String TAG = "MBServiceCompat";
    static final boolean DEBUG = Log.isLoggable(TAG, 3);
    final f mConnectionFromFwk = new f("android.media.session.MediaController", -1, -1, null, null);
    final ArrayList<f> mPendingConnections = new ArrayList<>();
    final androidx.collection.a<IBinder, f> mConnections = new androidx.collection.a<>();
    final p mHandler = new p(this);

    public class a extends l<List<MediaBrowserCompat.MediaItem>> {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ f f3008e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ String f3009f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ Bundle f3010g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ Bundle f3011h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, f fVar, String str2, Bundle bundle, Bundle bundle2) {
            super(str);
            this.f3008e = fVar;
            this.f3009f = str2;
            this.f3010g = bundle;
            this.f3011h = bundle2;
        }

        @Override // androidx.media.MediaBrowserServiceCompat.l
        public final void c() {
            MediaBrowserServiceCompat mediaBrowserServiceCompat = MediaBrowserServiceCompat.this;
            androidx.collection.a<IBinder, f> aVar = mediaBrowserServiceCompat.mConnections;
            f fVar = this.f3008e;
            if (aVar.get(fVar.f3021f.f3041a.getBinder()) != fVar) {
                String str = MediaBrowserServiceCompat.SERVICE_INTERFACE;
                return;
            }
            int i10 = this.f3038d & 1;
            Bundle bundle = this.f3010g;
            try {
                fVar.f3021f.a(this.f3009f, i10 != 0 ? mediaBrowserServiceCompat.applyOptions(null, bundle) : null, bundle, this.f3011h);
            } catch (RemoteException unused) {
            }
        }
    }

    public class b extends l<MediaBrowserCompat.MediaItem> {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ ResultReceiver f3013e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, ResultReceiver resultReceiver) {
            super(str);
            this.f3013e = resultReceiver;
        }

        @Override // androidx.media.MediaBrowserServiceCompat.l
        public final void c() {
            int i10 = this.f3038d & 2;
            ResultReceiver resultReceiver = this.f3013e;
            if (i10 != 0) {
                resultReceiver.send(-1, null);
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putParcelable(MediaBrowserServiceCompat.KEY_MEDIA_ITEM, null);
            resultReceiver.send(0, bundle);
        }
    }

    public class c extends l<List<MediaBrowserCompat.MediaItem>> {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ ResultReceiver f3014e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str, ResultReceiver resultReceiver) {
            super(str);
            this.f3014e = resultReceiver;
        }

        @Override // androidx.media.MediaBrowserServiceCompat.l
        public final void c() {
            this.f3014e.send(-1, null);
        }
    }

    public class d extends l<Bundle> {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ ResultReceiver f3015e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(String str, ResultReceiver resultReceiver) {
            super(str);
            this.f3015e = resultReceiver;
        }

        @Override // androidx.media.MediaBrowserServiceCompat.l
        public final void b() {
            this.f3015e.send(-1, null);
        }

        @Override // androidx.media.MediaBrowserServiceCompat.l
        public final void c() {
            this.f3015e.send(0, null);
        }
    }

    public static final class e {
    }

    public class f implements IBinder.DeathRecipient {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f3016a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f3017b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f3018c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final s f3019d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final Bundle f3020e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final o f3021f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final HashMap<String, List<Pair<IBinder, Bundle>>> f3022g = new HashMap<>();

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                f fVar = f.this;
                MediaBrowserServiceCompat.this.mConnections.remove(fVar.f3021f.f3041a.getBinder());
            }
        }

        public f(String str, int i10, int i11, Bundle bundle, o oVar) {
            this.f3016a = str;
            this.f3017b = i10;
            this.f3018c = i11;
            s sVar = new s();
            if (str == null) {
                throw new NullPointerException("package shouldn't be null");
            }
            if (TextUtils.isEmpty(str)) {
                throw new IllegalArgumentException("packageName should be nonempty");
            }
            if (Build.VERSION.SDK_INT >= 28) {
                t tVar = new t(str, i10, i11);
                a10.d.d(i10, i11, str);
                sVar.f3094a = tVar;
            } else {
                sVar.f3094a = new u(str, i10, i11);
            }
            this.f3019d = sVar;
            this.f3020e = bundle;
            this.f3021f = oVar;
        }

        @Override // android.os.IBinder.DeathRecipient
        public final void binderDied() {
            MediaBrowserServiceCompat.this.mHandler.post(new a());
        }
    }

    public interface g {
        s a();

        Bundle b();

        void onCreate();
    }

    @RequiresApi(JSONToken.SET)
    public class h implements g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ArrayList f3025a = new ArrayList();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public a f3026b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Messenger f3027c;

        @RequiresApi(JSONToken.SET)
        public class a extends MediaBrowserService {
            public a(Context context) {
                attachBaseContext(context);
            }

            @Override // android.service.media.MediaBrowserService
            @SuppressLint({"SyntheticAccessor"})
            public final MediaBrowserService.BrowserRoot onGetRoot(String str, int i10, Bundle bundle) {
                int i11;
                MediaSessionCompat.a(bundle);
                Bundle bundle2 = bundle == null ? null : new Bundle(bundle);
                h hVar = h.this;
                MediaBrowserServiceCompat mediaBrowserServiceCompat = MediaBrowserServiceCompat.this;
                if (bundle2 == null || bundle2.getInt("extra_client_version", 0) == 0) {
                    i11 = -1;
                } else {
                    bundle2.remove("extra_client_version");
                    hVar.f3027c = new Messenger(mediaBrowserServiceCompat.mHandler);
                    Bundle bundle3 = new Bundle();
                    bundle3.putInt("extra_service_version", 2);
                    androidx.core.app.j.b(bundle3, "extra_messenger", hVar.f3027c.getBinder());
                    MediaSessionCompat.Token token = mediaBrowserServiceCompat.mSession;
                    if (token != null) {
                        IMediaSession extraBinder = token.getExtraBinder();
                        androidx.core.app.j.b(bundle3, "extra_session_binder", extraBinder == null ? null : extraBinder.asBinder());
                    } else {
                        hVar.f3025a.add(bundle3);
                    }
                    int i12 = bundle2.getInt("extra_calling_pid", -1);
                    bundle2.remove("extra_calling_pid");
                    i11 = i12;
                }
                mediaBrowserServiceCompat.mCurConnection = MediaBrowserServiceCompat.this.new f(str, i11, i10, bundle2, null);
                mediaBrowserServiceCompat.onGetRoot(str, i10, bundle2);
                mediaBrowserServiceCompat.mCurConnection = null;
                return null;
            }

            @Override // android.service.media.MediaBrowserService
            public final void onLoadChildren(String str, MediaBrowserService.Result<List<MediaBrowser.MediaItem>> result) {
                m mVar = new m(result);
                h hVar = h.this;
                hVar.getClass();
                androidx.media.c cVar = new androidx.media.c(str, mVar);
                MediaBrowserServiceCompat mediaBrowserServiceCompat = MediaBrowserServiceCompat.this;
                mediaBrowserServiceCompat.mCurConnection = mediaBrowserServiceCompat.mConnectionFromFwk;
                mediaBrowserServiceCompat.onLoadChildren(str, cVar);
                mediaBrowserServiceCompat.mCurConnection = null;
            }
        }

        public h() {
        }

        @Override // androidx.media.MediaBrowserServiceCompat.g
        public s a() {
            f fVar = MediaBrowserServiceCompat.this.mCurConnection;
            if (fVar != null) {
                return fVar.f3019d;
            }
            throw new IllegalStateException("This should be called inside of onGetRoot, onLoadChildren, onLoadItem, onSearch, or onCustomAction methods");
        }

        @Override // androidx.media.MediaBrowserServiceCompat.g
        public Bundle b() {
            if (this.f3027c == null) {
                return null;
            }
            MediaBrowserServiceCompat mediaBrowserServiceCompat = MediaBrowserServiceCompat.this;
            f fVar = mediaBrowserServiceCompat.mCurConnection;
            if (fVar == null) {
                throw new IllegalStateException("This should be called inside of onGetRoot, onLoadChildren, onLoadItem, onSearch, or onCustomAction methods");
            }
            if (fVar.f3020e == null) {
                return null;
            }
            return new Bundle(mediaBrowserServiceCompat.mCurConnection.f3020e);
        }

        public final void c(f fVar, String str, Bundle bundle) {
            int i10;
            int i11;
            List<Pair<IBinder, Bundle>> list = fVar.f3022g.get(str);
            if (list != null) {
                for (Pair<IBinder, Bundle> pair : list) {
                    Bundle bundle2 = pair.f1869b;
                    int i12 = bundle == null ? -1 : bundle.getInt("android.media.browse.extra.PAGE", -1);
                    int i13 = bundle2 == null ? -1 : bundle2.getInt("android.media.browse.extra.PAGE", -1);
                    int i14 = bundle == null ? -1 : bundle.getInt("android.media.browse.extra.PAGE_SIZE", -1);
                    int i15 = bundle2 == null ? -1 : bundle2.getInt("android.media.browse.extra.PAGE_SIZE", -1);
                    int i16 = ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED;
                    int i17 = 0;
                    if (i12 == -1 || i14 == -1) {
                        i10 = 0;
                        i11 = ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED;
                    } else {
                        i10 = i12 * i14;
                        i11 = (i14 + i10) - 1;
                    }
                    if (i13 != -1 && i15 != -1) {
                        i17 = i15 * i13;
                        i16 = (i15 + i17) - 1;
                    }
                    if (i11 >= i17 && i16 >= i10) {
                        MediaBrowserServiceCompat.this.performLoadChildren(str, fVar, pair.f1869b, bundle);
                    }
                }
            }
        }

        public void d(Bundle bundle, String str) {
            this.f3026b.notifyChildrenChanged(str);
        }

        @Override // androidx.media.MediaBrowserServiceCompat.g
        public void onCreate() {
            a aVar = new a(MediaBrowserServiceCompat.this);
            this.f3026b = aVar;
            aVar.onCreate();
        }
    }

    @RequiresApi(23)
    public class i extends h {

        public class a extends h.a {
            public a(Context context) {
                super(context);
            }

            @Override // android.service.media.MediaBrowserService
            public final void onLoadItem(String str, MediaBrowserService.Result<MediaBrowser.MediaItem> result) {
                m mVar = new m(result);
                i iVar = i.this;
                iVar.getClass();
                androidx.media.f fVar = new androidx.media.f(str, mVar);
                MediaBrowserServiceCompat mediaBrowserServiceCompat = MediaBrowserServiceCompat.this;
                mediaBrowserServiceCompat.mCurConnection = mediaBrowserServiceCompat.mConnectionFromFwk;
                mediaBrowserServiceCompat.onLoadItem(str, fVar);
                mediaBrowserServiceCompat.mCurConnection = null;
            }
        }

        public i() {
            super();
        }

        @Override // androidx.media.MediaBrowserServiceCompat.h, androidx.media.MediaBrowserServiceCompat.g
        public void onCreate() {
            a aVar = new a(MediaBrowserServiceCompat.this);
            this.f3026b = aVar;
            aVar.onCreate();
        }
    }

    @RequiresApi(26)
    public class j extends i {

        public class a extends i.a {
            public a(Context context) {
                super(context);
            }

            @Override // android.service.media.MediaBrowserService
            public final void onLoadChildren(String str, MediaBrowserService.Result<List<MediaBrowser.MediaItem>> result, Bundle bundle) {
                MediaSessionCompat.a(bundle);
                j jVar = j.this;
                MediaBrowserServiceCompat mediaBrowserServiceCompat = MediaBrowserServiceCompat.this;
                f fVar = mediaBrowserServiceCompat.mConnectionFromFwk;
                androidx.media.i iVar = new androidx.media.i(jVar, str, new m(result), bundle);
                mediaBrowserServiceCompat.mCurConnection = fVar;
                mediaBrowserServiceCompat.onLoadChildren(str, iVar, bundle);
                mediaBrowserServiceCompat.mCurConnection = null;
                MediaBrowserServiceCompat.this.mCurConnection = null;
            }
        }

        public j() {
            super();
        }

        @Override // androidx.media.MediaBrowserServiceCompat.h, androidx.media.MediaBrowserServiceCompat.g
        public final Bundle b() {
            MediaBrowserServiceCompat mediaBrowserServiceCompat = MediaBrowserServiceCompat.this;
            f fVar = mediaBrowserServiceCompat.mCurConnection;
            if (fVar == null) {
                throw new IllegalStateException("This should be called inside of onGetRoot, onLoadChildren, onLoadItem, onSearch, or onCustomAction methods");
            }
            if (fVar == mediaBrowserServiceCompat.mConnectionFromFwk) {
                return this.f3026b.getBrowserRootHints();
            }
            if (fVar.f3020e == null) {
                return null;
            }
            return new Bundle(mediaBrowserServiceCompat.mCurConnection.f3020e);
        }

        @Override // androidx.media.MediaBrowserServiceCompat.h
        public final void d(Bundle bundle, String str) {
            if (bundle != null) {
                this.f3026b.notifyChildrenChanged(str, bundle);
            } else {
                super.d(bundle, str);
            }
        }

        @Override // androidx.media.MediaBrowserServiceCompat.i, androidx.media.MediaBrowserServiceCompat.h, androidx.media.MediaBrowserServiceCompat.g
        public final void onCreate() {
            a aVar = new a(MediaBrowserServiceCompat.this);
            this.f3026b = aVar;
            aVar.onCreate();
        }
    }

    @RequiresApi(28)
    public class k extends j {
        public k() {
            super();
        }

        @Override // androidx.media.MediaBrowserServiceCompat.h, androidx.media.MediaBrowserServiceCompat.g
        public final s a() {
            MediaBrowserServiceCompat mediaBrowserServiceCompat = MediaBrowserServiceCompat.this;
            f fVar = mediaBrowserServiceCompat.mCurConnection;
            if (fVar == null) {
                throw new IllegalStateException("This should be called inside of onGetRoot, onLoadChildren, onLoadItem, onSearch, or onCustomAction methods");
            }
            if (fVar != mediaBrowserServiceCompat.mConnectionFromFwk) {
                return fVar.f3019d;
            }
            MediaSessionManager.RemoteUserInfo remoteUserInfoA = a10.c.a(this.f3026b);
            s sVar = new s();
            String strA = a10.e.a(remoteUserInfoA);
            if (strA == null) {
                throw new NullPointerException("package shouldn't be null");
            }
            if (TextUtils.isEmpty(strA)) {
                throw new IllegalArgumentException("packageName should be nonempty");
            }
            sVar.f3094a = new t(a10.e.a(remoteUserInfoA), remoteUserInfoA.getPid(), remoteUserInfoA.getUid());
            return sVar;
        }
    }

    public static class l<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f3035a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f3036b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f3037c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f3038d;

        public l(String str) {
            this.f3035a = str;
        }

        public final boolean a() {
            return this.f3036b || this.f3037c;
        }

        public void b() {
            throw new UnsupportedOperationException("It is not supported to send an error for " + ((Object) this.f3035a));
        }

        public void c() {
            throw null;
        }

        public final void d() {
            if (this.f3036b || this.f3037c) {
                throw new IllegalStateException("sendResult() called when either sendResult() or sendError() had already been called for: " + ((Object) this.f3035a));
            }
            this.f3036b = true;
            c();
        }
    }

    @RequiresApi(JSONToken.SET)
    public static class m<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final MediaBrowserService.Result f3039a;

        public m(MediaBrowserService.Result result) {
            this.f3039a = result;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void a(T t7) {
            boolean z10 = t7 instanceof List;
            ArrayList arrayList = null;
            MediaBrowserService.Result result = this.f3039a;
            if (!z10) {
                if (!(t7 instanceof Parcel)) {
                    result.sendResult(null);
                    return;
                }
                Parcel parcel = (Parcel) t7;
                parcel.setDataPosition(0);
                result.sendResult(MediaBrowser.MediaItem.CREATOR.createFromParcel(parcel));
                parcel.recycle();
                return;
            }
            List<Parcel> list = (List) t7;
            if (list != null) {
                arrayList = new ArrayList(list.size());
                for (Parcel parcel2 : list) {
                    parcel2.setDataPosition(0);
                    arrayList.add((MediaBrowser.MediaItem) MediaBrowser.MediaItem.CREATOR.createFromParcel(parcel2));
                    parcel2.recycle();
                }
            }
            result.sendResult(arrayList);
        }
    }

    public class n {
        public n() {
        }
    }

    public static class o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Messenger f3041a;

        public o(Messenger messenger) {
            this.f3041a = messenger;
        }

        public final void a(String str, List<MediaBrowserCompat.MediaItem> list, Bundle bundle, Bundle bundle2) throws RemoteException {
            Bundle bundle3 = new Bundle();
            bundle3.putString("data_media_item_id", str);
            bundle3.putBundle("data_options", bundle);
            bundle3.putBundle("data_notify_children_changed_options", bundle2);
            if (list != null) {
                bundle3.putParcelableArrayList("data_media_item_list", list instanceof ArrayList ? (ArrayList) list : new ArrayList<>(list));
            }
            b(3, bundle3);
        }

        public final void b(int i10, Bundle bundle) throws RemoteException {
            Message messageObtain = Message.obtain();
            messageObtain.what = i10;
            messageObtain.arg1 = 2;
            messageObtain.setData(bundle);
            this.f3041a.send(messageObtain);
        }
    }

    public final class p extends Handler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final n f3042a;

        public p(MediaBrowserServiceCompat mediaBrowserServiceCompat) {
            this.f3042a = mediaBrowserServiceCompat.new n();
        }

        public final void a(Runnable runnable) {
            if (Thread.currentThread() == getLooper().getThread()) {
                runnable.run();
            } else {
                post(runnable);
            }
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            Bundle data = message.getData();
            int i10 = message.what;
            n nVar = this.f3042a;
            switch (i10) {
                case 1:
                    Bundle bundle = data.getBundle("data_root_hints");
                    MediaSessionCompat.a(bundle);
                    String string = data.getString("data_package_name");
                    int i11 = data.getInt("data_calling_pid");
                    int i12 = data.getInt("data_calling_uid");
                    o oVar = new o(message.replyTo);
                    MediaBrowserServiceCompat mediaBrowserServiceCompat = MediaBrowserServiceCompat.this;
                    if (mediaBrowserServiceCompat.isValidPackage(string, i12)) {
                        mediaBrowserServiceCompat.mHandler.a(new androidx.media.j(i11, i12, bundle, nVar, oVar, string));
                        return;
                    }
                    throw new IllegalArgumentException("Package/uid mismatch: uid=" + i12 + " package=" + string);
                case 2:
                    MediaBrowserServiceCompat.this.mHandler.a(new androidx.media.k(nVar, new o(message.replyTo)));
                    return;
                case 3:
                    Bundle bundle2 = data.getBundle("data_options");
                    MediaSessionCompat.a(bundle2);
                    MediaBrowserServiceCompat.this.mHandler.a(new androidx.media.l(nVar, new o(message.replyTo), data.getString("data_media_item_id"), androidx.core.app.j.a(data, "data_callback_token"), bundle2));
                    return;
                case 4:
                    MediaBrowserServiceCompat.this.mHandler.a(new androidx.media.m(nVar, new o(message.replyTo), data.getString("data_media_item_id"), androidx.core.app.j.a(data, "data_callback_token")));
                    return;
                case 5:
                    String string2 = data.getString("data_media_item_id");
                    ResultReceiver resultReceiver = (ResultReceiver) data.getParcelable("data_result_receiver");
                    o oVar2 = new o(message.replyTo);
                    nVar.getClass();
                    if (TextUtils.isEmpty(string2) || resultReceiver == null) {
                        return;
                    }
                    MediaBrowserServiceCompat.this.mHandler.a(new androidx.media.n(nVar, oVar2, string2, resultReceiver));
                    return;
                case 6:
                    Bundle bundle3 = data.getBundle("data_root_hints");
                    MediaSessionCompat.a(bundle3);
                    o oVar3 = new o(message.replyTo);
                    String string3 = data.getString("data_package_name");
                    MediaBrowserServiceCompat.this.mHandler.a(new androidx.media.o(data.getInt("data_calling_uid"), data.getInt("data_calling_pid"), bundle3, nVar, oVar3, string3));
                    return;
                case 7:
                    MediaBrowserServiceCompat.this.mHandler.a(new androidx.media.p(nVar, new o(message.replyTo)));
                    return;
                case 8:
                    Bundle bundle4 = data.getBundle("data_search_extras");
                    MediaSessionCompat.a(bundle4);
                    String string4 = data.getString("data_search_query");
                    ResultReceiver resultReceiver2 = (ResultReceiver) data.getParcelable("data_result_receiver");
                    o oVar4 = new o(message.replyTo);
                    nVar.getClass();
                    if (TextUtils.isEmpty(string4) || resultReceiver2 == null) {
                        return;
                    }
                    MediaBrowserServiceCompat.this.mHandler.a(new q(nVar, oVar4, string4, bundle4, resultReceiver2));
                    return;
                case 9:
                    Bundle bundle5 = data.getBundle("data_custom_action_extras");
                    MediaSessionCompat.a(bundle5);
                    String string5 = data.getString("data_custom_action");
                    ResultReceiver resultReceiver3 = (ResultReceiver) data.getParcelable("data_result_receiver");
                    o oVar5 = new o(message.replyTo);
                    nVar.getClass();
                    if (TextUtils.isEmpty(string5) || resultReceiver3 == null) {
                        return;
                    }
                    MediaBrowserServiceCompat.this.mHandler.a(new r(nVar, oVar5, string5, bundle5, resultReceiver3));
                    return;
                default:
                    message.toString();
                    return;
            }
        }

        @Override // android.os.Handler
        public final boolean sendMessageAtTime(Message message, long j10) {
            Bundle data = message.getData();
            data.setClassLoader(MediaBrowserCompat.class.getClassLoader());
            data.putInt("data_calling_uid", Binder.getCallingUid());
            int callingPid = Binder.getCallingPid();
            if (callingPid > 0) {
                data.putInt("data_calling_pid", callingPid);
            } else if (!data.containsKey("data_calling_pid")) {
                data.putInt("data_calling_pid", -1);
            }
            return super.sendMessageAtTime(message, j10);
        }
    }

    public void addSubscription(String str, f fVar, IBinder iBinder, Bundle bundle) {
        List<Pair<IBinder, Bundle>> arrayList = fVar.f3022g.get(str);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
        }
        for (Pair<IBinder, Bundle> pair : arrayList) {
            if (iBinder == pair.f1868a && androidx.media.a.a(bundle, pair.f1869b)) {
                return;
            }
        }
        arrayList.add(new Pair<>(iBinder, bundle));
        fVar.f3022g.put(str, arrayList);
        performLoadChildren(str, fVar, bundle, null);
        this.mCurConnection = fVar;
        onSubscribe(str, bundle);
        this.mCurConnection = null;
    }

    public List<MediaBrowserCompat.MediaItem> applyOptions(List<MediaBrowserCompat.MediaItem> list, Bundle bundle) {
        if (list == null) {
            return null;
        }
        int i10 = bundle.getInt("android.media.browse.extra.PAGE", -1);
        int i11 = bundle.getInt("android.media.browse.extra.PAGE_SIZE", -1);
        if (i10 == -1 && i11 == -1) {
            return list;
        }
        int i12 = i11 * i10;
        int size = i12 + i11;
        if (i10 < 0 || i11 < 1 || i12 >= list.size()) {
            return Collections.EMPTY_LIST;
        }
        if (size > list.size()) {
            size = list.size();
        }
        return list.subList(i12, size);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public void attachToBaseContext(Context context) {
        attachBaseContext(context);
    }

    @Override // android.app.Service
    public void dump(FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
    }

    public final Bundle getBrowserRootHints() {
        return this.f3007a.b();
    }

    @NonNull
    public final s getCurrentBrowserInfo() {
        return this.f3007a.a();
    }

    @Nullable
    public MediaSessionCompat.Token getSessionToken() {
        return this.mSession;
    }

    public boolean isValidPackage(String str, int i10) {
        if (str == null) {
            return false;
        }
        for (String str2 : getPackageManager().getPackagesForUid(i10)) {
            if (str2.equals(str)) {
                return true;
            }
        }
        return false;
    }

    public void notifyChildrenChanged(@NonNull String str) {
        if (str == null) {
            throw new IllegalArgumentException("parentId cannot be null in notifyChildrenChanged");
        }
        h hVar = this.f3007a;
        hVar.d(null, str);
        MediaBrowserServiceCompat.this.mHandler.post(new androidx.media.d(hVar, str, null));
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.f3007a.f3026b.onBind(intent);
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 28) {
            this.f3007a = new k();
        } else if (i10 >= 26) {
            this.f3007a = new j();
        } else if (i10 >= 23) {
            this.f3007a = new i();
        } else {
            this.f3007a = new h();
        }
        this.f3007a.onCreate();
    }

    public void onCustomAction(@NonNull String str, Bundle bundle, @NonNull l<Bundle> lVar) {
        if (lVar.f3036b || lVar.f3037c) {
            throw new IllegalStateException("sendError() called when either sendResult() or sendError() had already been called for: " + ((Object) lVar.f3035a));
        }
        lVar.f3037c = true;
        lVar.b();
    }

    @Nullable
    public abstract e onGetRoot(@NonNull String str, int i10, @Nullable Bundle bundle);

    public abstract void onLoadChildren(@NonNull String str, @NonNull l<List<MediaBrowserCompat.MediaItem>> lVar);

    public void onLoadChildren(@NonNull String str, @NonNull l<List<MediaBrowserCompat.MediaItem>> lVar, @NonNull Bundle bundle) {
        lVar.f3038d = 1;
        onLoadChildren(str, lVar);
    }

    public void onLoadItem(String str, @NonNull l<MediaBrowserCompat.MediaItem> lVar) {
        lVar.f3038d = 2;
        lVar.d();
    }

    public void onSearch(@NonNull String str, Bundle bundle, @NonNull l<List<MediaBrowserCompat.MediaItem>> lVar) {
        lVar.f3038d = 4;
        lVar.d();
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public void onSubscribe(String str, Bundle bundle) {
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public void onUnsubscribe(String str) {
    }

    public void performCustomAction(String str, Bundle bundle, f fVar, ResultReceiver resultReceiver) {
        d dVar = new d(str, resultReceiver);
        this.mCurConnection = fVar;
        onCustomAction(str, bundle, dVar);
        this.mCurConnection = null;
        if (dVar.a()) {
            return;
        }
        throw new IllegalStateException("onCustomAction must call detach() or sendResult() or sendError() before returning for action=" + str + " extras=" + bundle);
    }

    public void performLoadChildren(String str, f fVar, Bundle bundle, Bundle bundle2) {
        a aVar = new a(str, fVar, str, bundle, bundle2);
        this.mCurConnection = fVar;
        if (bundle == null) {
            onLoadChildren(str, aVar);
        } else {
            onLoadChildren(str, aVar, bundle);
        }
        this.mCurConnection = null;
        if (aVar.a()) {
            return;
        }
        throw new IllegalStateException(b.b.a(fVar.f3016a, " id=", str, new StringBuilder("onLoadChildren must call detach() or sendResult() before returning for package=")));
    }

    public void performLoadItem(String str, f fVar, ResultReceiver resultReceiver) {
        b bVar = new b(str, resultReceiver);
        this.mCurConnection = fVar;
        onLoadItem(str, bVar);
        this.mCurConnection = null;
        if (!bVar.a()) {
            throw new IllegalStateException(android.taobao.windvane.embed.a.c("onLoadItem must call detach() or sendResult() before returning for id=", str));
        }
    }

    public void performSearch(String str, Bundle bundle, f fVar, ResultReceiver resultReceiver) {
        c cVar = new c(str, resultReceiver);
        this.mCurConnection = fVar;
        onSearch(str, bundle, cVar);
        this.mCurConnection = null;
        if (!cVar.a()) {
            throw new IllegalStateException(android.taobao.windvane.embed.a.c("onSearch must call detach() or sendResult() before returning for query=", str));
        }
    }

    public boolean removeSubscription(String str, f fVar, IBinder iBinder) {
        boolean z10 = false;
        try {
            if (iBinder != null) {
                List<Pair<IBinder, Bundle>> list = fVar.f3022g.get(str);
                if (list != null) {
                    Iterator<Pair<IBinder, Bundle>> it = list.iterator();
                    while (it.hasNext()) {
                        if (iBinder == it.next().f1868a) {
                            it.remove();
                            z10 = true;
                        }
                    }
                    if (list.size() == 0) {
                        fVar.f3022g.remove(str);
                    }
                }
            } else if (fVar.f3022g.remove(str) != null) {
                z10 = true;
            }
            this.mCurConnection = fVar;
            onUnsubscribe(str);
            this.mCurConnection = null;
            return z10;
        } catch (Throwable th2) {
            this.mCurConnection = fVar;
            onUnsubscribe(str);
            this.mCurConnection = null;
            throw th2;
        }
    }

    public void setSessionToken(MediaSessionCompat.Token token) {
        if (token == null) {
            throw new IllegalArgumentException("Session token may not be null");
        }
        if (this.mSession != null) {
            throw new IllegalStateException("The session token has already been set");
        }
        this.mSession = token;
        h hVar = this.f3007a;
        MediaBrowserServiceCompat.this.mHandler.a(new androidx.media.b(hVar, token));
    }

    public void notifyChildrenChanged(@NonNull String str, @NonNull Bundle bundle) {
        if (str == null) {
            throw new IllegalArgumentException("parentId cannot be null in notifyChildrenChanged");
        }
        if (bundle != null) {
            h hVar = this.f3007a;
            hVar.d(bundle, str);
            MediaBrowserServiceCompat.this.mHandler.post(new androidx.media.d(hVar, str, bundle));
            return;
        }
        throw new IllegalArgumentException("options cannot be null in notifyChildrenChanged");
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public void notifyChildrenChanged(@NonNull s sVar, @NonNull String str, @NonNull Bundle bundle) {
        if (sVar == null) {
            throw new IllegalArgumentException("remoteUserInfo cannot be null in notifyChildrenChanged");
        }
        if (str == null) {
            throw new IllegalArgumentException("parentId cannot be null in notifyChildrenChanged");
        }
        if (bundle != null) {
            h hVar = this.f3007a;
            MediaBrowserServiceCompat.this.mHandler.post(new androidx.media.e(hVar, sVar, str, bundle));
            return;
        }
        throw new IllegalArgumentException("options cannot be null in notifyChildrenChanged");
    }
}
