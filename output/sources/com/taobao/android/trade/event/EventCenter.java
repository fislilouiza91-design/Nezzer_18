package com.taobao.android.trade.event;

import android.os.Looper;
import android.util.Pair;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class EventCenter {
    static final EventCenterBuilder DEFAULT_BUILDER = new EventCenterBuilder();
    public static String TAG = "EventCenter";
    static volatile EventCenter defaultInstance;
    private final AsyncPoster asyncPoster;
    private final BackgroundPoster backgroundPoster;
    private final ThreadLocal<PostingThreadState> currentPostingThreadState;
    private final ExecutorService executorService;
    private final HandlerPoster mainThreadPoster;
    private final Map<Integer, CopyOnWriteArrayList<Subscription>> subscriptionsByEventId;

    /* JADX INFO: renamed from: com.taobao.android.trade.event.EventCenter$2, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] $SwitchMap$com$taobao$android$trade$event$ThreadMode;

        static {
            int[] iArr = new int[ThreadMode.values().length];
            $SwitchMap$com$taobao$android$trade$event$ThreadMode = iArr;
            try {
                iArr[ThreadMode.CurrentThread.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$taobao$android$trade$event$ThreadMode[ThreadMode.MainThread.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$taobao$android$trade$event$ThreadMode[ThreadMode.BackgroundThread.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$taobao$android$trade$event$ThreadMode[ThreadMode.AsyncThread.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public static final class PostingThreadState {
        boolean canceled;
        Object event;
        final List<Pair<Event, EventCallback>> eventQueue = new ArrayList();
        boolean isMainThread;
        boolean isPosting;
        Subscription subscription;
    }

    public EventCenter() {
        this(DEFAULT_BUILDER);
    }

    public static EventCenterBuilder builder() {
        return new EventCenterBuilder();
    }

    private CopyOnWriteArrayList<Subscription> findSubscriptionsById(int i12) {
        return this.subscriptionsByEventId.get(Integer.valueOf(i12));
    }

    public static EventCenter getDefault() {
        if (defaultInstance == null) {
            synchronized (EventCenter.class) {
                try {
                    if (defaultInstance == null) {
                        defaultInstance = new EventCenter();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return defaultInstance;
    }

    private void postSingleEvent(Event event, EventCallback eventCallback, PostingThreadState postingThreadState) {
        CopyOnWriteArrayList<Subscription> copyOnWriteArrayListFindSubscriptionsById;
        int eventId = event.getEventId();
        synchronized (this) {
            copyOnWriteArrayListFindSubscriptionsById = findSubscriptionsById(eventId);
        }
        if (copyOnWriteArrayListFindSubscriptionsById == null || copyOnWriteArrayListFindSubscriptionsById.isEmpty()) {
            return;
        }
        for (Subscription subscription : copyOnWriteArrayListFindSubscriptionsById) {
            postingThreadState.event = event;
            postingThreadState.subscription = subscription;
            try {
                postToSubscription(subscription, event, eventCallback, postingThreadState.isMainThread);
                boolean z12 = postingThreadState.canceled;
                postingThreadState.event = null;
                postingThreadState.subscription = null;
                postingThreadState.canceled = false;
                if (z12) {
                    return;
                }
            } catch (Throwable th2) {
                postingThreadState.event = null;
                postingThreadState.subscription = null;
                postingThreadState.canceled = false;
                throw th2;
            }
        }
    }

    private void postToSubscription(Subscription subscription, Event event, EventCallback eventCallback, boolean z12) {
        EventSubscriber subscriber = subscription.getSubscriber();
        if (subscriber == null) {
            return;
        }
        EventFilter filter = subscription.getFilter();
        if (filter == null || filter.filterEvent(event)) {
            int i12 = AnonymousClass2.$SwitchMap$com$taobao$android$trade$event$ThreadMode[subscriber.getThreadMode().ordinal()];
            if (i12 == 1) {
                invokeSubscriber(subscription, event, eventCallback);
                return;
            }
            if (i12 == 2) {
                if (z12) {
                    invokeSubscriber(subscription, event, eventCallback);
                    return;
                } else {
                    this.mainThreadPoster.enqueue(subscription, event, eventCallback);
                    return;
                }
            }
            if (i12 != 3) {
                if (i12 != 4) {
                    return;
                }
                this.asyncPoster.enqueue(subscription, event, eventCallback);
            } else if (z12) {
                this.backgroundPoster.enqueue(subscription, event, eventCallback);
            } else {
                invokeSubscriber(subscription, event, eventCallback);
            }
        }
    }

    public void cancelEventDelivery(Event event) {
        PostingThreadState postingThreadState = this.currentPostingThreadState.get();
        EventSubscriber subscriber = postingThreadState.subscription.getSubscriber();
        if (!postingThreadState.isPosting) {
            throw new EventCenterException("This method may only be called from inside event handling methods on the posting thread");
        }
        if (event == null) {
            throw new EventCenterException("Event may not be null");
        }
        if (postingThreadState.event != event) {
            throw new EventCenterException("Only the currently handled event may be aborted");
        }
        if (subscriber != null && subscriber.getThreadMode() != ThreadMode.CurrentThread) {
            throw new EventCenterException("Event handlers may only abort the incoming event");
        }
        postingThreadState.canceled = true;
    }

    public void destroy() {
        synchronized (this) {
            try {
                Iterator it = new ArrayList(this.subscriptionsByEventId.keySet()).iterator();
                while (it.hasNext()) {
                    unregister(((Integer) it.next()).intValue());
                }
                this.subscriptionsByEventId.clear();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public ExecutorService getExecutorService() {
        return this.executorService;
    }

    public void invokeSubscriber(PendingPost pendingPost) {
        Event event = pendingPost.event;
        Subscription subscription = pendingPost.subscription;
        EventCallback eventCallback = pendingPost.callback;
        PendingPost.releasePendingPost(pendingPost);
        if (subscription.active) {
            invokeSubscriber(subscription, event, eventCallback);
        }
    }

    public boolean isWatched(int i12) {
        return this.subscriptionsByEventId.containsKey(Integer.valueOf(i12));
    }

    public void postEvent(int i12) {
        postEvent(new SimpleEvent(i12), (EventCallback) null);
    }

    public void register(int i12, EventSubscriber eventSubscriber) {
        register(i12, eventSubscriber, (EventRegisterOption) null);
    }

    public void unregister(int i12) {
        unregister(i12, null);
    }

    public EventCenter(EventCenterBuilder eventCenterBuilder) {
        this.currentPostingThreadState = new ThreadLocal<PostingThreadState>() { // from class: com.taobao.android.trade.event.EventCenter.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.lang.ThreadLocal
            public PostingThreadState initialValue() {
                return new PostingThreadState();
            }
        };
        this.subscriptionsByEventId = new HashMap();
        this.mainThreadPoster = new HandlerPoster(this, Looper.getMainLooper(), 10);
        this.backgroundPoster = new BackgroundPoster(this);
        this.asyncPoster = new AsyncPoster(this);
        this.executorService = eventCenterBuilder.executorService;
    }

    public void postEvent(int i12, EventCallback eventCallback) {
        postEvent(new SimpleEvent(i12), eventCallback);
    }

    @Deprecated
    public void register(int i12, EventSubscriber eventSubscriber, EventFilter eventFilter) {
        if (eventSubscriber == null) {
            return;
        }
        synchronized (this) {
            try {
                CopyOnWriteArrayList<Subscription> copyOnWriteArrayListFindSubscriptionsById = findSubscriptionsById(i12);
                if (copyOnWriteArrayListFindSubscriptionsById == null) {
                    copyOnWriteArrayListFindSubscriptionsById = new CopyOnWriteArrayList<>();
                }
                Iterator<Subscription> it = copyOnWriteArrayListFindSubscriptionsById.iterator();
                while (it.hasNext()) {
                    if (it.next().getSubscriber() == eventSubscriber) {
                        return;
                    }
                }
                copyOnWriteArrayListFindSubscriptionsById.add(new Subscription(i12, eventSubscriber, eventFilter, false));
                this.subscriptionsByEventId.put(Integer.valueOf(i12), copyOnWriteArrayListFindSubscriptionsById);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void unregister(int i12, EventSubscriber eventSubscriber) {
        synchronized (this) {
            try {
                CopyOnWriteArrayList<Subscription> copyOnWriteArrayListFindSubscriptionsById = findSubscriptionsById(i12);
                if (copyOnWriteArrayListFindSubscriptionsById != null && !copyOnWriteArrayListFindSubscriptionsById.isEmpty()) {
                    if (eventSubscriber == null) {
                        this.subscriptionsByEventId.remove(Integer.valueOf(i12));
                        Iterator<Subscription> it = copyOnWriteArrayListFindSubscriptionsById.iterator();
                        while (it.hasNext()) {
                            it.next().active = false;
                        }
                        return;
                    }
                    int size = copyOnWriteArrayListFindSubscriptionsById.size();
                    int i13 = 0;
                    while (i13 < size) {
                        Subscription subscription = copyOnWriteArrayListFindSubscriptionsById.get(i13);
                        if (subscription.getSubscriber() == eventSubscriber) {
                            subscription.active = false;
                            copyOnWriteArrayListFindSubscriptionsById.remove(i13);
                            i13--;
                            size--;
                        }
                        i13++;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void postEvent(Event event) {
        postEvent(event, (EventCallback) null);
    }

    public void postEvent(Event event, EventCallback eventCallback) {
        if (event == null) {
            return;
        }
        PostingThreadState postingThreadState = this.currentPostingThreadState.get();
        List<Pair<Event, EventCallback>> list = postingThreadState.eventQueue;
        list.add(new Pair<>(event, eventCallback));
        if (postingThreadState.isPosting) {
            return;
        }
        postingThreadState.isMainThread = Looper.getMainLooper() == Looper.myLooper();
        postingThreadState.isPosting = true;
        if (!postingThreadState.canceled) {
            while (!list.isEmpty()) {
                try {
                    Pair<Event, EventCallback> pairRemove = list.remove(0);
                    postSingleEvent((Event) pairRemove.first, (EventCallback) pairRemove.second, postingThreadState);
                } catch (Throwable th2) {
                    postingThreadState.isPosting = false;
                    postingThreadState.isMainThread = false;
                    throw th2;
                }
            }
            postingThreadState.isPosting = false;
            postingThreadState.isMainThread = false;
            return;
        }
        throw new EventCenterException("Internal error. Abort state was not reset");
    }

    public void invokeSubscriber(Subscription subscription, Event event, EventCallback eventCallback) {
        EventSubscriber subscriber = subscription.getSubscriber();
        if (subscriber == null) {
            return;
        }
        try {
            EventResult eventResultHandleEvent = subscriber.handleEvent(event);
            if (eventCallback != null) {
                eventCallback.onEventComplete(eventResultHandleEvent, subscriber);
            }
        } catch (Throwable unused) {
            if (eventCallback != null) {
                eventCallback.onEventException(subscriber);
            }
        }
    }

    public void register(int i12, EventSubscriber eventSubscriber, EventRegisterOption eventRegisterOption) {
        if (eventSubscriber == null) {
            return;
        }
        synchronized (this) {
            try {
                CopyOnWriteArrayList<Subscription> copyOnWriteArrayListFindSubscriptionsById = findSubscriptionsById(i12);
                if (copyOnWriteArrayListFindSubscriptionsById == null) {
                    copyOnWriteArrayListFindSubscriptionsById = new CopyOnWriteArrayList<>();
                }
                Iterator<Subscription> it = copyOnWriteArrayListFindSubscriptionsById.iterator();
                while (it.hasNext()) {
                    if (it.next().getSubscriber() == eventSubscriber) {
                        return;
                    }
                }
                copyOnWriteArrayListFindSubscriptionsById.add(new Subscription(i12, eventSubscriber, eventRegisterOption != null ? eventRegisterOption.getEventFilter() : null, eventRegisterOption != null && eventRegisterOption.isUseWeakReference()));
                this.subscriptionsByEventId.put(Integer.valueOf(i12), copyOnWriteArrayListFindSubscriptionsById);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
