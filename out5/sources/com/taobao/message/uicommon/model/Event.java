package com.taobao.message.uicommon.model;

import android.content.Context;
import android.view.View;
import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.lang.ref.WeakReference;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class Event<T> {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public Object arg0;
    public Object arg1;
    public Object arg2;
    public Context context;
    public Object ext;
    public int key;
    private final WeakReference<View> mView;
    public MessageVO messageVO;
    public String name;
    public T object;
    public int position;
    public String source;
    public Map<String, String> trackData;

    public Event() {
        this((View) null);
    }

    public View getView() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1063258701")) {
            return (View) iSurgeon.surgeon$dispatch("1063258701", new Object[]{this});
        }
        WeakReference<View> weakReference = this.mView;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public Event(@Nullable View view) {
        this.mView = view == null ? null : new WeakReference<>(view);
    }

    public Event(int i) {
        this((View) null, i);
    }

    public Event(@Nullable View view, int i) {
        this.mView = view == null ? null : new WeakReference<>(view);
        this.key = i;
    }

    public Event(String str) {
        this((View) null, str);
    }

    public Event(@Nullable View view, String str) {
        this.mView = view == null ? null : new WeakReference<>(view);
        this.name = str;
    }

    public Event(String str, T t) {
        this(str, t, (Object) null);
    }

    public Event(String str, T t, Object obj) {
        this((View) null, str, t, obj);
    }

    public Event(@Nullable View view, String str, T t) {
        this(view, str, t, (Object) null);
    }

    public Event(@Nullable View view, String str, T t, Object obj) {
        this.mView = view == null ? null : new WeakReference<>(view);
        this.name = str;
        this.object = t;
        this.arg0 = obj;
    }

    public Event(String str, T t, int i) {
        this((View) null, str, t, i);
    }

    public Event(@Nullable View view, String str, T t, int i) {
        this.mView = view == null ? null : new WeakReference<>(view);
        this.name = str;
        this.object = t;
        this.position = i;
    }

    public Event(int i, T t, Object obj) {
        this((View) null, i, t, obj);
    }

    public Event(@Nullable View view, int i, T t, Object obj) {
        this.mView = view == null ? null : new WeakReference<>(view);
        this.key = i;
        this.object = t;
        this.arg0 = obj;
    }
}
