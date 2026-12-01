package com.taobao.android.abilitykit.utils;

import android.view.KeyEvent;
import android.view.Window;
import com.taobao.android.abilitykit.ability.pop.model.AKPopConfig;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.collections.y;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.m;
import kotlin.reflect.l;
import nv1.a;
import nv1.d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\u0018\u0000 \u00112\u00020\u0001:\u0004\u0012\u0011\u0013\u0014B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\nR\u0016\u0010\r\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0010¨\u0006\u0015"}, d2 = {"Lcom/taobao/android/abilitykit/utils/KeyHooker;", "", "Landroid/view/Window;", AKPopConfig.ATTACH_MODE_WINDOW, "Lcom/taobao/android/abilitykit/utils/KeyHooker$IKeyListener;", "listener", "<init>", "(Landroid/view/Window;Lcom/taobao/android/abilitykit/utils/KeyHooker$IKeyListener;)V", "Lkotlin/l;", "startListening", "()V", "stop", "", "isListening", "Z", "Landroid/view/Window;", "Lcom/taobao/android/abilitykit/utils/KeyHooker$IKeyListener;", "Companion", "CallbackType", "DispatchInvoker", "IKeyListener", "ability_kit_release"}, k = 1, mv = {1, 4, 0})
public final class KeyHooker {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Map<Integer, WeakReference<DispatchInvoker>> hookerMap = new LinkedHashMap();
    private boolean isListening;
    private final IKeyListener listener;
    private final Window window;

    @Metadata(bv = {1, 0, 2}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bb\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/taobao/android/abilitykit/utils/KeyHooker$CallbackType;", "Landroid/view/Window$Callback;", "ability_kit_release"}, k = 1, mv = {1, 1, 9})
    public interface CallbackType extends Window.Callback {
    }

    @Metadata(bv = {1, 0, 2}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R&\u0010\u0003\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u0004X\u0082\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/taobao/android/abilitykit/utils/KeyHooker$Companion;", "", "()V", "hookerMap", "", "", "Ljava/lang/ref/WeakReference;", "Lcom/taobao/android/abilitykit/utils/KeyHooker$DispatchInvoker;", "getHookerMap", "()Ljava/util/Map;", "ability_kit_release"}, k = 1, mv = {1, 1, 9})
    public static final class Companion {
        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Map<Integer, WeakReference<DispatchInvoker>> getHookerMap() {
            return KeyHooker.hookerMap;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\"\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R+\u0010\f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00048F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/taobao/android/abilitykit/utils/KeyHooker$DispatchInvoker;", "Ljava/lang/reflect/InvocationHandler;", "<init>", "()V", "", "<set-?>", "windowHash$delegate", "Lnv1/d;", "getWindowHash", "()I", "setWindowHash", "(I)V", "windowHash", "Ljava/util/ArrayList;", "Lcom/taobao/android/abilitykit/utils/KeyHooker$IKeyListener;", "listeners", "Ljava/util/ArrayList;", "getListeners", "()Ljava/util/ArrayList;", "ability_kit_release"}, k = 1, mv = {1, 4, 0})
    public static abstract class DispatchInvoker implements InvocationHandler {
        static final /* synthetic */ l[] $$delegatedProperties;

        /* JADX INFO: renamed from: windowHash$delegate, reason: from kotlin metadata */
        @NotNull
        private final d windowHash = new a();

        @NotNull
        private final ArrayList<IKeyListener> listeners = new ArrayList<>(1);

        static {
            m mVar = kotlin.jvm.internal.l.a;
            $$delegatedProperties = new l[]{mVar.mutableProperty1(new MutablePropertyReference1Impl(mVar.getOrCreateKotlinClass(DispatchInvoker.class), "windowHash", "getWindowHash()I"))};
        }

        @NotNull
        public final ArrayList<IKeyListener> getListeners() {
            return this.listeners;
        }

        public final int getWindowHash() {
            return ((Number) this.windowHash.b(this, $$delegatedProperties[0])).intValue();
        }

        public final void setWindowHash(int i) {
            this.windowHash.a(this, $$delegatedProperties[0], Integer.valueOf(i));
        }
    }

    @Metadata(bv = {1, 0, 2}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/taobao/android/abilitykit/utils/KeyHooker$IKeyListener;", "", "dispatchKeyEvent", "", "e", "Landroid/view/KeyEvent;", "ability_kit_release"}, k = 1, mv = {1, 1, 9})
    public interface IKeyListener {
        boolean dispatchKeyEvent(@NotNull KeyEvent e);
    }

    public KeyHooker(@NotNull Window window, @NotNull IKeyListener iKeyListener) {
        i.g(window, AKPopConfig.ATTACH_MODE_WINDOW);
        i.g(iKeyListener, "listener");
        this.window = window;
        this.listener = iKeyListener;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.TypeCastException */
    public final void startListening() throws TypeCastException {
        if (this.isListening) {
            return;
        }
        final Window.Callback callback = this.window.getCallback();
        Companion companion = INSTANCE;
        WeakReference weakReference = (WeakReference) companion.getHookerMap().get(Integer.valueOf(this.window.hashCode()));
        DispatchInvoker dispatchInvoker = weakReference != null ? (DispatchInvoker) weakReference.get() : null;
        if (dispatchInvoker == null) {
            dispatchInvoker = new DispatchInvoker() { // from class: com.taobao.android.abilitykit.utils.KeyHooker.startListening.1
                @Override // java.lang.reflect.InvocationHandler
                @Nullable
                public Object invoke(@NotNull Object proxy, @NotNull Method method, @Nullable Object[] args) throws Throwable {
                    i.g(proxy, "proxy");
                    i.g(method, "method");
                    if (i.a(method.getName(), "dispatchKeyEvent")) {
                        Object obj = args != null ? args[0] : null;
                        KeyEvent keyEvent = (KeyEvent) (obj instanceof KeyEvent ? obj : null);
                        if (keyEvent != null) {
                            Iterator it = y.X(getListeners()).iterator();
                            while (it.hasNext()) {
                                if (((IKeyListener) it.next()).dispatchKeyEvent(keyEvent)) {
                                    return Boolean.TRUE;
                                }
                            }
                        }
                    } else if (i.a(method.getName(), "onDetachedFromWindow")) {
                        KeyHooker.INSTANCE.getHookerMap().remove(Integer.valueOf(getWindowHash()));
                    }
                    return args != null ? method.invoke(callback, Arrays.copyOf(args, args.length)) : method.invoke(callback, new Object[0]);
                }
            };
            dispatchInvoker.setWindowHash(this.window.hashCode());
        }
        dispatchInvoker.getListeners().add(this.listener);
        if (!(callback instanceof CallbackType)) {
            Object objNewProxyInstance = Proxy.newProxyInstance(KeyHooker.class.getClassLoader(), new Class[]{CallbackType.class}, dispatchInvoker);
            Window window = this.window;
            if (objNewProxyInstance == null) {
                throw new TypeCastException("null cannot be cast to non-null type android.view.Window.Callback");
            }
            window.setCallback((Window.Callback) objNewProxyInstance);
            companion.getHookerMap().put(Integer.valueOf(dispatchInvoker.getWindowHash()), new WeakReference(dispatchInvoker));
        }
        this.isListening = true;
    }

    public final void stop() {
        WeakReference weakReference;
        DispatchInvoker dispatchInvoker;
        ArrayList<IKeyListener> listeners;
        if (!this.isListening || (weakReference = (WeakReference) INSTANCE.getHookerMap().get(Integer.valueOf(this.window.hashCode()))) == null || (dispatchInvoker = (DispatchInvoker) weakReference.get()) == null || (listeners = dispatchInvoker.getListeners()) == null) {
            return;
        }
        listeners.remove(this.listener);
    }
}
