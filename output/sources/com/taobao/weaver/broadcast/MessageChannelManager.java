package com.taobao.weaver.broadcast;

import android.content.Context;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class MessageChannelManager {
    private static final String TAG = "MessageChannelManager";
    private static MessageChannelManager mInstance;
    private static final Object mLock = new Object();
    private Context context;
    private final HashMap<String, ArrayList<WeakReference<MessageChannel>>> mReceivers = new HashMap<>();

    private MessageChannelManager(Context context) {
        this.context = context;
    }

    public static MessageChannelManager getInstance(Context context) {
        if (mInstance == null) {
            synchronized (mLock) {
                try {
                    if (mInstance == null) {
                        mInstance = new MessageChannelManager(context.getApplicationContext());
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return mInstance;
    }

    public List<String> getAllChannel() {
        ArrayList arrayList;
        synchronized (this.mReceivers) {
            try {
                arrayList = new ArrayList(this.mReceivers.size());
                Iterator<Map.Entry<String, ArrayList<WeakReference<MessageChannel>>>> it = this.mReceivers.entrySet().iterator();
                while (it.hasNext()) {
                    arrayList.add(it.next().getKey());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return arrayList;
    }

    public void postMessage(MessageChannel messageChannel, Object obj) {
        synchronized (this.mReceivers) {
            try {
                if (messageChannel == null) {
                    return;
                }
                ArrayList<WeakReference<MessageChannel>> arrayList = this.mReceivers.get(messageChannel.getChannel());
                if (arrayList == null) {
                    return;
                }
                try {
                    Iterator<WeakReference<MessageChannel>> it = arrayList.iterator();
                    while (it.hasNext()) {
                        MessageChannel messageChannel2 = it.next().get();
                        if (messageChannel2 != null && messageChannel2 != messageChannel) {
                            messageChannel2.onMessage(obj);
                        }
                    }
                } catch (Exception e12) {
                    e12.getMessage();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void postMessageAll(String str, Object obj) {
        synchronized (this.mReceivers) {
            try {
                ArrayList<WeakReference<MessageChannel>> arrayList = this.mReceivers.get(str);
                if (arrayList == null) {
                    return;
                }
                try {
                    Iterator<WeakReference<MessageChannel>> it = arrayList.iterator();
                    while (it.hasNext()) {
                        MessageChannel messageChannel = it.next().get();
                        if (messageChannel != null) {
                            messageChannel.onMessage(obj);
                        }
                    }
                } catch (Exception e12) {
                    e12.getMessage();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void register(MessageChannel messageChannel) {
        synchronized (this.mReceivers) {
            try {
                if (messageChannel == null) {
                    return;
                }
                ArrayList<WeakReference<MessageChannel>> arrayList = this.mReceivers.get(messageChannel.getChannel());
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                    this.mReceivers.put(messageChannel.getChannel(), arrayList);
                }
                arrayList.add(new WeakReference<>(messageChannel));
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void unregister(MessageChannel messageChannel) {
        synchronized (this.mReceivers) {
            try {
                if (messageChannel == null) {
                    return;
                }
                ArrayList<WeakReference<MessageChannel>> arrayList = this.mReceivers.get(messageChannel.getChannel());
                if (arrayList == null) {
                    return;
                }
                Iterator<WeakReference<MessageChannel>> it = arrayList.iterator();
                while (it.hasNext()) {
                    MessageChannel messageChannel2 = it.next().get();
                    if (messageChannel2 == null || messageChannel2 == messageChannel) {
                        it.remove();
                    }
                }
                if (arrayList.size() == 0) {
                    this.mReceivers.remove(messageChannel.getChannel());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
