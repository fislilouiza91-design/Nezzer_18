package android.support.v4.media;

import android.annotation.SuppressLint;
import android.content.ComponentName;
import android.content.Context;
import android.media.MediaDescription;
import android.media.browse.MediaBrowser;
import android.os.BadParcelableException;
import android.os.Binder;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Process;
import android.os.RemoteException;
import android.support.v4.media.session.IMediaSession;
import android.support.v4.media.session.MediaControllerCompat$MediaControllerImplApi21;
import android.support.v4.media.session.MediaSessionCompat;
import android.support.v4.os.ResultReceiver;
import android.text.TextUtils;
import android.view.KeyEvent;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.media.MediaBrowserServiceCompat;
import androidx.media.session.MediaButtonReceiver;
import com.alibaba.fastjson.parser.JSONToken;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public final class MediaBrowserCompat {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f156b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f157a;

    public static class CustomActionResultReceiver extends ResultReceiver {
        @Override // android.support.v4.os.ResultReceiver
        public final void onReceiveResult(int i10, Bundle bundle) {
        }
    }

    public static class ItemReceiver extends ResultReceiver {
        @Override // android.support.v4.os.ResultReceiver
        public final void onReceiveResult(int i10, Bundle bundle) {
            if (bundle != null) {
                MediaSessionCompat.a(bundle);
                try {
                    bundle.isEmpty();
                } catch (BadParcelableException unused) {
                    bundle = null;
                }
            }
            if (i10 != 0 || bundle == null || !bundle.containsKey(MediaBrowserServiceCompat.KEY_MEDIA_ITEM)) {
                throw null;
            }
            Parcelable parcelable = bundle.getParcelable(MediaBrowserServiceCompat.KEY_MEDIA_ITEM);
            if (parcelable != null && !(parcelable instanceof MediaItem)) {
                throw null;
            }
            throw null;
        }
    }

    public static class SearchResultReceiver extends ResultReceiver {
        @Override // android.support.v4.os.ResultReceiver
        public final void onReceiveResult(int i10, Bundle bundle) {
            if (bundle != null) {
                MediaSessionCompat.a(bundle);
                try {
                    bundle.isEmpty();
                } catch (BadParcelableException unused) {
                    bundle = null;
                }
            }
            if (i10 != 0 || bundle == null || !bundle.containsKey(MediaBrowserServiceCompat.KEY_SEARCH_RESULTS)) {
                throw null;
            }
            Parcelable[] parcelableArray = bundle.getParcelableArray(MediaBrowserServiceCompat.KEY_SEARCH_RESULTS);
            parcelableArray.getClass();
            ArrayList arrayList = new ArrayList(parcelableArray.length);
            for (Parcelable parcelable : parcelableArray) {
                arrayList.add((MediaItem) parcelable);
            }
            throw null;
        }
    }

    @RequiresApi(JSONToken.SET)
    public static class a {
        @DoNotInline
        public static MediaDescription a(MediaBrowser.MediaItem mediaItem) {
            return mediaItem.getDescription();
        }

        @DoNotInline
        public static int b(MediaBrowser.MediaItem mediaItem) {
            return mediaItem.getFlags();
        }
    }

    public static class b extends Handler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final WeakReference<g> f158a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public WeakReference<Messenger> f159b;

        public b(d dVar) {
            this.f158a = new WeakReference<>(dVar);
        }

        @Override // android.os.Handler
        public final void handleMessage(@NonNull Message message) {
            WeakReference<Messenger> weakReference = this.f159b;
            if (weakReference == null || weakReference.get() == null) {
                return;
            }
            WeakReference<g> weakReference2 = this.f158a;
            if (weakReference2.get() == null) {
                return;
            }
            Bundle data = message.getData();
            MediaSessionCompat.a(data);
            g gVar = weakReference2.get();
            Messenger messenger = this.f159b.get();
            try {
                int i10 = message.what;
                if (i10 == 1) {
                    MediaSessionCompat.a(data.getBundle("data_root_hints"));
                    data.getString("data_media_item_id");
                    gVar.b();
                    return;
                }
                if (i10 == 2) {
                    gVar.a();
                    return;
                }
                if (i10 != 3) {
                    message.toString();
                    return;
                }
                Bundle bundle = data.getBundle("data_options");
                MediaSessionCompat.a(bundle);
                MediaSessionCompat.a(data.getBundle("data_notify_children_changed_options"));
                String string = data.getString("data_media_item_id");
                data.getParcelableArrayList("data_media_item_list");
                gVar.c(messenger, string, bundle);
            } catch (BadParcelableException unused) {
                if (message.what == 1) {
                    gVar.a();
                }
            }
        }
    }

    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final a f160a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public d f161b;

        @RequiresApi(JSONToken.SET)
        public class a extends MediaBrowser.ConnectionCallback {
            public a() {
            }

            @Override // android.media.browse.MediaBrowser.ConnectionCallback
            public final void onConnected() {
                c cVar = c.this;
                d dVar = cVar.f161b;
                if (dVar != null) {
                    MediaBrowser mediaBrowser = dVar.f164b;
                    try {
                        Bundle extras = mediaBrowser.getExtras();
                        if (extras != null) {
                            extras.getInt("extra_service_version", 0);
                            IBinder iBinderA = androidx.core.app.j.a(extras, "extra_messenger");
                            if (iBinderA != null) {
                                h hVar = new h();
                                hVar.f171a = new Messenger(iBinderA);
                                hVar.f172b = dVar.f165c;
                                dVar.f168f = hVar;
                                b bVar = dVar.f166d;
                                Messenger messenger = new Messenger(bVar);
                                dVar.f169g = messenger;
                                bVar.getClass();
                                bVar.f159b = new WeakReference<>(messenger);
                                try {
                                    h hVar2 = dVar.f168f;
                                    Context context = dVar.f163a;
                                    Messenger messenger2 = dVar.f169g;
                                    hVar2.getClass();
                                    Bundle bundle = new Bundle();
                                    bundle.putString("data_package_name", context.getPackageName());
                                    bundle.putInt("data_calling_pid", Process.myPid());
                                    bundle.putBundle("data_root_hints", hVar2.f172b);
                                    hVar2.a(6, bundle, messenger2);
                                } catch (RemoteException unused) {
                                }
                            }
                            IMediaSession iMediaSessionAsInterface = IMediaSession.Stub.asInterface(androidx.core.app.j.a(extras, "extra_session_binder"));
                            if (iMediaSessionAsInterface != null) {
                                dVar.f170h = MediaSessionCompat.Token.fromToken(mediaBrowser.getSessionToken(), iMediaSessionAsInterface);
                            }
                        }
                    } catch (IllegalStateException unused2) {
                    }
                }
                MediaButtonReceiver.a aVar = (MediaButtonReceiver.a) cVar;
                d dVar2 = aVar.f3098f.f157a;
                if (dVar2.f170h == null) {
                    dVar2.f170h = MediaSessionCompat.Token.fromToken(dVar2.f164b.getSessionToken());
                }
                MediaSessionCompat.Token token = dVar2.f170h;
                new ConcurrentHashMap();
                if (token == null) {
                    throw new IllegalArgumentException("sessionToken must not be null");
                }
                MediaControllerCompat$MediaControllerImplApi21 mediaControllerCompat$MediaControllerImplApi21 = new MediaControllerCompat$MediaControllerImplApi21(aVar.f3095c, token);
                KeyEvent keyEvent = (KeyEvent) aVar.f3096d.getParcelableExtra("android.intent.extra.KEY_EVENT");
                if (keyEvent == null) {
                    throw new IllegalArgumentException("KeyEvent may not be null");
                }
                mediaControllerCompat$MediaControllerImplApi21.f182a.dispatchMediaButtonEvent(keyEvent);
                aVar.a();
            }

            @Override // android.media.browse.MediaBrowser.ConnectionCallback
            public final void onConnectionFailed() {
                c cVar = c.this;
                d dVar = cVar.f161b;
                ((MediaButtonReceiver.a) cVar).a();
            }

            @Override // android.media.browse.MediaBrowser.ConnectionCallback
            public final void onConnectionSuspended() {
                c cVar = c.this;
                d dVar = cVar.f161b;
                if (dVar != null) {
                    dVar.f168f = null;
                    dVar.f169g = null;
                    dVar.f170h = null;
                    b bVar = dVar.f166d;
                    bVar.getClass();
                    bVar.f159b = new WeakReference<>(null);
                }
                ((MediaButtonReceiver.a) cVar).a();
            }
        }
    }

    @RequiresApi(23)
    public static class e extends d {
    }

    @RequiresApi(26)
    public static class f extends e {
    }

    public interface g {
        void a();

        void b();

        void c(Messenger messenger, String str, Bundle bundle);
    }

    public static class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Messenger f171a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Bundle f172b;

        public final void a(int i10, Bundle bundle, Messenger messenger) throws RemoteException {
            Message messageObtain = Message.obtain();
            messageObtain.what = i10;
            messageObtain.arg1 = 1;
            messageObtain.setData(bundle);
            messageObtain.replyTo = messenger;
            this.f171a.send(messageObtain);
        }
    }

    public static class i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ArrayList f173a = new ArrayList();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final ArrayList f174b = new ArrayList();
    }

    public static abstract class j {

        @RequiresApi(JSONToken.SET)
        public class a extends MediaBrowser.SubscriptionCallback {
            public a() {
            }

            @Override // android.media.browse.MediaBrowser.SubscriptionCallback
            public final void onChildrenLoaded(@NonNull String str, List<MediaBrowser.MediaItem> list) {
                j jVar = j.this;
                jVar.getClass();
                MediaItem.fromMediaItemList(list);
                jVar.getClass();
            }

            @Override // android.media.browse.MediaBrowser.SubscriptionCallback
            public final void onError(@NonNull String str) {
                j.this.getClass();
            }
        }

        @RequiresApi(26)
        public class b extends a {
            public b() {
                super();
            }

            @Override // android.media.browse.MediaBrowser.SubscriptionCallback
            public final void onChildrenLoaded(@NonNull String str, @NonNull List<MediaBrowser.MediaItem> list, @NonNull Bundle bundle) {
                MediaSessionCompat.a(bundle);
                MediaItem.fromMediaItemList(list);
                j.this.getClass();
            }

            @Override // android.media.browse.MediaBrowser.SubscriptionCallback
            public final void onError(@NonNull String str, @NonNull Bundle bundle) {
                MediaSessionCompat.a(bundle);
                j.this.getClass();
            }
        }

        public j() {
            new Binder();
            if (Build.VERSION.SDK_INT >= 26) {
                new b();
            } else {
                new a();
            }
        }
    }

    public MediaBrowserCompat(Context context, ComponentName componentName, MediaButtonReceiver.a aVar) {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 26) {
            this.f157a = new f(context, componentName, aVar);
        } else if (i10 >= 23) {
            this.f157a = new e(context, componentName, aVar);
        } else {
            this.f157a = new d(context, componentName, aVar);
        }
    }

    @SuppressLint({"BanParcelableUsage"})
    public static class MediaItem implements Parcelable {
        public static final Parcelable.Creator<MediaItem> CREATOR = new a();
        public static final int FLAG_BROWSABLE = 1;
        public static final int FLAG_PLAYABLE = 2;
        private final MediaDescriptionCompat mDescription;
        private final int mFlags;

        public class a implements Parcelable.Creator<MediaItem> {
            @Override // android.os.Parcelable.Creator
            public final MediaItem createFromParcel(Parcel parcel) {
                return new MediaItem(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final MediaItem[] newArray(int i10) {
                return new MediaItem[i10];
            }
        }

        public MediaItem(@NonNull MediaDescriptionCompat mediaDescriptionCompat, int i10) {
            if (mediaDescriptionCompat == null) {
                throw new IllegalArgumentException("description cannot be null");
            }
            if (TextUtils.isEmpty(mediaDescriptionCompat.getMediaId())) {
                throw new IllegalArgumentException("description must have a non-empty media id");
            }
            this.mFlags = i10;
            this.mDescription = mediaDescriptionCompat;
        }

        public static MediaItem fromMediaItem(Object obj) {
            if (obj == null) {
                return null;
            }
            MediaBrowser.MediaItem mediaItem = (MediaBrowser.MediaItem) obj;
            return new MediaItem(MediaDescriptionCompat.fromMediaDescription(a.a(mediaItem)), a.b(mediaItem));
        }

        public static List<MediaItem> fromMediaItemList(List<?> list) {
            if (list == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList(list.size());
            Iterator<?> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(fromMediaItem(it.next()));
            }
            return arrayList;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @NonNull
        public MediaDescriptionCompat getDescription() {
            return this.mDescription;
        }

        public int getFlags() {
            return this.mFlags;
        }

        @Nullable
        public String getMediaId() {
            return this.mDescription.getMediaId();
        }

        public boolean isBrowsable() {
            return (this.mFlags & 1) != 0;
        }

        public boolean isPlayable() {
            return (this.mFlags & 2) != 0;
        }

        @NonNull
        public String toString() {
            return "MediaItem{mFlags=" + this.mFlags + ", mDescription=" + this.mDescription + '}';
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeInt(this.mFlags);
            this.mDescription.writeToParcel(parcel, i10);
        }

        public MediaItem(Parcel parcel) {
            this.mFlags = parcel.readInt();
            this.mDescription = MediaDescriptionCompat.CREATOR.createFromParcel(parcel);
        }
    }

    @RequiresApi(JSONToken.SET)
    public static class d implements g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Context f163a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final MediaBrowser f164b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Bundle f165c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final b f166d = new b(this);

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final androidx.collection.a<String, i> f167e = new androidx.collection.a<>();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public h f168f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public Messenger f169g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public MediaSessionCompat.Token f170h;

        public d(Context context, ComponentName componentName, MediaButtonReceiver.a aVar) {
            this.f163a = context;
            Bundle bundle = new Bundle();
            this.f165c = bundle;
            bundle.putInt("extra_client_version", 1);
            bundle.putInt("extra_calling_pid", Process.myPid());
            aVar.f161b = this;
            this.f164b = new MediaBrowser(context, componentName, aVar.f160a, bundle);
        }

        @Override // android.support.v4.media.MediaBrowserCompat.g
        public final void c(Messenger messenger, String str, Bundle bundle) {
            if (this.f169g != messenger) {
                return;
            }
            i iVar = this.f167e.get(str);
            if (iVar == null) {
                int i10 = MediaBrowserCompat.f156b;
                return;
            }
            int i11 = 0;
            while (true) {
                ArrayList arrayList = iVar.f174b;
                if (i11 >= arrayList.size()) {
                    return;
                }
                if (androidx.media.a.a((Bundle) arrayList.get(i11), bundle)) {
                    return;
                }
                i11++;
            }
        }

        @Override // android.support.v4.media.MediaBrowserCompat.g
        public final void a() {
        }

        @Override // android.support.v4.media.MediaBrowserCompat.g
        public final void b() {
        }
    }
}
