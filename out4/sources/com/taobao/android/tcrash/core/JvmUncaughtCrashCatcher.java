package com.taobao.android.tcrash.core;

import android.os.Looper;
import androidx.annotation.NonNull;
import com.taobao.android.tcrash.JvmUncaughtCrashListener;
import com.taobao.android.tcrash.OnFileCreatedListener;
import com.taobao.android.tcrash.UncaughtCrashHeader;
import com.taobao.android.tcrash.config.Constants;
import com.taobao.android.tcrash.config.TCrashEnv;
import com.taobao.android.tcrash.core.ignores.UncaughtExceptionIgnore;
import com.taobao.android.tcrash.log.Logger;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class JvmUncaughtCrashCatcher implements Catcher {
    private static final String TAG = "JavaUncaughtCatcher";
    private final TCrashEnv mEnv;
    private final JvmUncaughtCrashHeader mHeader;
    private TCrashJvmFileBuilder mJvmFileBuilder;
    private OnCompletedListener mOnCompletedListener;
    private final List<JvmUncaughtCrashListener> mListeners = new ArrayList();
    private final List<OnFileCreatedListener> mFileCreatedListeners = new ArrayList();
    private final List<UncaughtExceptionIgnore> mIgnores = new ArrayList();
    private final ExceptionCatcher mCatcher = new ExceptionCatcher(new Interceptor());

    public static class ExceptionCatcher implements Thread.UncaughtExceptionHandler, Catcher {
        private final Thread.UncaughtExceptionHandler mDefaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
        private final UncaughtInterceptor mInterceptor;

        public interface UncaughtInterceptor {
            boolean intercept(Thread thread, Throwable th);
        }

        public ExceptionCatcher(UncaughtInterceptor uncaughtInterceptor) {
            this.mInterceptor = uncaughtInterceptor;
        }

        @Override // com.taobao.android.tcrash.core.Catcher
        public void disable() {
            Thread.setDefaultUncaughtExceptionHandler(this.mDefaultUncaughtExceptionHandler);
        }

        @Override // com.taobao.android.tcrash.core.Catcher
        public void enable() {
            Thread.setDefaultUncaughtExceptionHandler(this);
        }

        @Override // java.lang.Thread.UncaughtExceptionHandler
        public void uncaughtException(@NonNull Thread thread, @NonNull Throwable th) {
            Thread.UncaughtExceptionHandler uncaughtExceptionHandler;
            if (this.mInterceptor.intercept(thread, th) || (uncaughtExceptionHandler = this.mDefaultUncaughtExceptionHandler) == null) {
                return;
            }
            uncaughtExceptionHandler.uncaughtException(thread, th);
        }
    }

    public class Interceptor implements ExceptionCatcher.UncaughtInterceptor {
        private Interceptor() {
        }

        private File buildCrashFile(Thread thread, Throwable th, Map<String, Object> map) {
            TCrashJvmFileBuilder defaultJvmFileBuilder = JvmUncaughtCrashCatcher.this.mJvmFileBuilder;
            if (defaultJvmFileBuilder == null) {
                defaultJvmFileBuilder = new DefaultJvmFileBuilder(JvmUncaughtCrashCatcher.this.mEnv);
            }
            return defaultJvmFileBuilder.build(thread, th, map);
        }

        private void dispatchFileCreated(String str) {
            synchronized (JvmUncaughtCrashCatcher.this.mFileCreatedListeners) {
                try {
                    Iterator it = JvmUncaughtCrashCatcher.this.mFileCreatedListeners.iterator();
                    while (it.hasNext()) {
                        try {
                            ((OnFileCreatedListener) it.next()).onFileCreated(str);
                        } catch (Throwable th) {
                            Logger.printThrowable(th);
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        private boolean isIgnore(Thread thread, Throwable th) {
            if (Looper.getMainLooper().getThread() == thread) {
                return false;
            }
            synchronized (JvmUncaughtCrashCatcher.this.mIgnores) {
                try {
                    Iterator it = JvmUncaughtCrashCatcher.this.mIgnores.iterator();
                    while (it.hasNext()) {
                        try {
                            if (((UncaughtExceptionIgnore) it.next()).uncaughtExceptionIgnore(thread, th)) {
                                return true;
                            }
                        } catch (Throwable th2) {
                            Logger.printThrowable(th2);
                        }
                    }
                    return false;
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }

        private Map<String, Object> makeExtraCrashContent(Thread thread, Throwable th) {
            HashMap map = new HashMap();
            synchronized (JvmUncaughtCrashCatcher.this.mListeners) {
                try {
                    Iterator it = JvmUncaughtCrashCatcher.this.mListeners.iterator();
                    while (it.hasNext()) {
                        try {
                            Map<String, Object> mapOnJvmUncaughtCrash = ((JvmUncaughtCrashListener) it.next()).onJvmUncaughtCrash(thread, th);
                            if (mapOnJvmUncaughtCrash != null) {
                                map.putAll(mapOnJvmUncaughtCrash);
                            }
                        } catch (Throwable th2) {
                            Logger.printThrowable(th2);
                        }
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
            return map;
        }

        @Override // com.taobao.android.tcrash.core.JvmUncaughtCrashCatcher.ExceptionCatcher.UncaughtInterceptor
        public boolean intercept(Thread thread, Throwable th) {
            boolean zIsIgnore = isIgnore(thread, th);
            Map<String, Object> mapMakeExtraCrashContent = makeExtraCrashContent(thread, th);
            if (zIsIgnore) {
                mapMakeExtraCrashContent.put(Constants.REPORT_IGNORE, "true");
            }
            String absolutePath = buildCrashFile(thread, th, mapMakeExtraCrashContent).getAbsolutePath();
            dispatchFileCreated(absolutePath);
            OnCompletedListener onCompletedListener = JvmUncaughtCrashCatcher.this.mOnCompletedListener;
            if (onCompletedListener != null) {
                try {
                    onCompletedListener.onCompleted(absolutePath);
                    return zIsIgnore;
                } catch (Throwable th2) {
                    Logger.printThrowable(th2);
                }
            }
            return zIsIgnore;
        }
    }

    public JvmUncaughtCrashCatcher(TCrashEnv tCrashEnv) {
        this.mEnv = tCrashEnv;
        JvmUncaughtCrashHeader jvmUncaughtCrashHeader = new JvmUncaughtCrashHeader();
        this.mHeader = jvmUncaughtCrashHeader;
        addJvmUncaughtCrashListener(jvmUncaughtCrashHeader);
    }

    public JvmUncaughtCrashCatcher addFileCreatedListener(OnFileCreatedListener onFileCreatedListener) {
        if (onFileCreatedListener == null) {
            Logger.throwException(new IllegalArgumentException("listener is null"));
            return this;
        }
        synchronized (this.mFileCreatedListeners) {
            try {
                if (this.mFileCreatedListeners.contains(onFileCreatedListener)) {
                    Logger.e(TAG, onFileCreatedListener.getClass().getSimpleName(), "already added");
                    return this;
                }
                this.mFileCreatedListeners.add(onFileCreatedListener);
                return this;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public JvmUncaughtCrashCatcher addIgnore(UncaughtExceptionIgnore uncaughtExceptionIgnore) {
        if (uncaughtExceptionIgnore == null) {
            Logger.throwException(new IllegalArgumentException("ignore is null"));
            return this;
        }
        synchronized (this.mIgnores) {
            try {
                if (this.mIgnores.contains(uncaughtExceptionIgnore)) {
                    Logger.e(TAG, uncaughtExceptionIgnore.getClass().getSimpleName(), "already added");
                    return this;
                }
                this.mIgnores.add(uncaughtExceptionIgnore);
                return this;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public JvmUncaughtCrashCatcher addJvmUncaughtCrashListener(JvmUncaughtCrashListener jvmUncaughtCrashListener) {
        if (jvmUncaughtCrashListener == null) {
            Logger.throwException(new IllegalArgumentException("listener is null"));
            return this;
        }
        synchronized (this.mListeners) {
            try {
                if (this.mListeners.contains(jvmUncaughtCrashListener)) {
                    Logger.e(TAG, jvmUncaughtCrashListener.getClass().getSimpleName(), "already added");
                    return this;
                }
                this.mListeners.add(jvmUncaughtCrashListener);
                return this;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.taobao.android.tcrash.core.Catcher
    public void disable() {
        this.mCatcher.disable();
    }

    @Override // com.taobao.android.tcrash.core.Catcher
    public void enable() {
        this.mCatcher.enable();
    }

    public UncaughtCrashHeader getUncaughtCrashHeader() {
        return this.mHeader;
    }

    public JvmUncaughtCrashCatcher redirectJvmFileBuilder(TCrashJvmFileBuilder tCrashJvmFileBuilder) {
        this.mJvmFileBuilder = tCrashJvmFileBuilder;
        return this;
    }

    public JvmUncaughtCrashCatcher removeFileCreatedListener(OnFileCreatedListener onFileCreatedListener) {
        if (onFileCreatedListener == null) {
            Logger.throwException(new IllegalArgumentException("listener is null"));
            return this;
        }
        synchronized (this.mFileCreatedListeners) {
            this.mFileCreatedListeners.remove(onFileCreatedListener);
        }
        return this;
    }

    public JvmUncaughtCrashCatcher removeIgnore(UncaughtExceptionIgnore uncaughtExceptionIgnore) {
        if (uncaughtExceptionIgnore == null) {
            Logger.throwException(new IllegalArgumentException("ignore is null"));
            return this;
        }
        synchronized (this.mIgnores) {
            this.mIgnores.remove(uncaughtExceptionIgnore);
        }
        return this;
    }

    public JvmUncaughtCrashCatcher removeJvmUncaughtCrashListener(JvmUncaughtCrashListener jvmUncaughtCrashListener) {
        if (jvmUncaughtCrashListener == null) {
            Logger.throwException(new IllegalArgumentException("listener is null"));
            return this;
        }
        synchronized (this.mListeners) {
            this.mListeners.remove(jvmUncaughtCrashListener);
        }
        return this;
    }

    public JvmUncaughtCrashCatcher setOnCompletedListener(OnCompletedListener onCompletedListener) {
        this.mOnCompletedListener = onCompletedListener;
        return this;
    }
}
